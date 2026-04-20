package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Function;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicates;
import com.google.common.base.Stopwatch;
import com.google.common.collect.Collections2;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.ImmutableSetMultimap;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.MultimapBuilder;
import com.google.common.collect.Multimaps;
import com.google.common.collect.Multiset;
import com.google.common.collect.Ordering;
import com.google.common.collect.SetMultimap;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.util.concurrent.ListenerCallQueue;
import com.google.common.util.concurrent.Monitor;
import com.google.common.util.concurrent.Service;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.concurrent.GuardedBy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public final class ServiceManager implements ServiceManagerBridge {
    public static final Logger c = Logger.getLogger(ServiceManager.class.getName());
    public static final ListenerCallQueue.Event d = new ListenerCallQueue.Event<Listener>() { // from class: com.google.common.util.concurrent.ServiceManager.1
        public String toString() {
            return "healthy()";
        }

        @Override // com.google.common.util.concurrent.ListenerCallQueue.Event
        public void call(Listener listener) {
            listener.healthy();
        }
    };
    public static final ListenerCallQueue.Event e = new ListenerCallQueue.Event<Listener>() { // from class: com.google.common.util.concurrent.ServiceManager.2
        public String toString() {
            return "stopped()";
        }

        @Override // com.google.common.util.concurrent.ListenerCallQueue.Event
        public void call(Listener listener) {
            listener.stopped();
        }
    };
    public final ServiceManagerState a;
    public final ImmutableList b;

    public static final class EmptyServiceManagerWarning extends Throwable {
        private EmptyServiceManagerWarning() {
        }
    }

    public static abstract class Listener {
        public void failure(Service service) {
        }

        public void healthy() {
        }

        public void stopped() {
        }
    }

    public static final class NoOpService extends AbstractService {
        private NoOpService() {
        }

        @Override // com.google.common.util.concurrent.AbstractService
        public void doStart() {
            notifyStarted();
        }

        @Override // com.google.common.util.concurrent.AbstractService
        public void doStop() {
            notifyStopped();
        }
    }

    public static final class ServiceListener extends Service.Listener {
        public final Service a;
        public final WeakReference b;

        public ServiceListener(Service service, WeakReference<ServiceManagerState> weakReference) {
            this.a = service;
            this.b = weakReference;
        }

        @Override // com.google.common.util.concurrent.Service.Listener
        public void failed(Service.State state, Throwable th) {
            ServiceManagerState serviceManagerState = (ServiceManagerState) this.b.get();
            if (serviceManagerState != null) {
                if (!(this.a instanceof NoOpService)) {
                    Logger logger = ServiceManager.c;
                    Level level = Level.SEVERE;
                    String strValueOf = String.valueOf(this.a);
                    String strValueOf2 = String.valueOf(state);
                    StringBuilder sb = new StringBuilder(strValueOf.length() + 34 + strValueOf2.length());
                    sb.append("Service ");
                    sb.append(strValueOf);
                    sb.append(" has failed in the ");
                    sb.append(strValueOf2);
                    sb.append(" state.");
                    logger.log(level, sb.toString(), th);
                }
                serviceManagerState.transitionService(this.a, state, Service.State.FAILED);
            }
        }

        @Override // com.google.common.util.concurrent.Service.Listener
        public void running() {
            ServiceManagerState serviceManagerState = (ServiceManagerState) this.b.get();
            if (serviceManagerState != null) {
                serviceManagerState.transitionService(this.a, Service.State.STARTING, Service.State.RUNNING);
            }
        }

        @Override // com.google.common.util.concurrent.Service.Listener
        public void starting() {
            ServiceManagerState serviceManagerState = (ServiceManagerState) this.b.get();
            if (serviceManagerState != null) {
                serviceManagerState.transitionService(this.a, Service.State.NEW, Service.State.STARTING);
                if (this.a instanceof NoOpService) {
                    return;
                }
                ServiceManager.c.log(Level.FINE, "Starting {0}.", this.a);
            }
        }

        @Override // com.google.common.util.concurrent.Service.Listener
        public void stopping(Service.State state) {
            ServiceManagerState serviceManagerState = (ServiceManagerState) this.b.get();
            if (serviceManagerState != null) {
                serviceManagerState.transitionService(this.a, state, Service.State.STOPPING);
            }
        }

        @Override // com.google.common.util.concurrent.Service.Listener
        public void terminated(Service.State state) {
            ServiceManagerState serviceManagerState = (ServiceManagerState) this.b.get();
            if (serviceManagerState != null) {
                if (!(this.a instanceof NoOpService)) {
                    ServiceManager.c.log(Level.FINE, "Service {0} has terminated. Previous state was: {1}", new Object[]{this.a, state});
                }
                serviceManagerState.transitionService(this.a, state, Service.State.TERMINATED);
            }
        }
    }

    public ServiceManager(Iterable<? extends Service> iterable) {
        ImmutableList immutableListCopyOf = ImmutableList.copyOf(iterable);
        if (immutableListCopyOf.isEmpty()) {
            c.log(Level.WARNING, "ServiceManager configured with no services.  Is your application configured properly?", (Throwable) new EmptyServiceManagerWarning());
            immutableListCopyOf = ImmutableList.of(new NoOpService());
        }
        ServiceManagerState serviceManagerState = new ServiceManagerState(immutableListCopyOf);
        this.a = serviceManagerState;
        this.b = immutableListCopyOf;
        WeakReference weakReference = new WeakReference(serviceManagerState);
        UnmodifiableIterator it = immutableListCopyOf.iterator();
        while (it.hasNext()) {
            Service service = (Service) it.next();
            service.addListener(new ServiceListener(service, weakReference), MoreExecutors.directExecutor());
            Preconditions.checkArgument(service.state() == Service.State.NEW, "Can only manage NEW services, %s", service);
        }
        this.a.markReady();
    }

    public void addListener(Listener listener, Executor executor) {
        this.a.addListener(listener, executor);
    }

    public void awaitHealthy() {
        this.a.awaitHealthy();
    }

    public void awaitStopped() {
        this.a.awaitStopped();
    }

    public boolean isHealthy() {
        UnmodifiableIterator it = this.b.iterator();
        while (it.hasNext()) {
            if (!((Service) it.next()).isRunning()) {
                return false;
            }
        }
        return true;
    }

    @CanIgnoreReturnValue
    public ServiceManager startAsync() {
        UnmodifiableIterator it = this.b.iterator();
        while (it.hasNext()) {
            Preconditions.checkState(((Service) it.next()).state() == Service.State.NEW, "Not all services are NEW, cannot start %s", this);
        }
        UnmodifiableIterator it2 = this.b.iterator();
        while (it2.hasNext()) {
            Service service = (Service) it2.next();
            try {
                this.a.tryStartTiming(service);
                service.startAsync();
            } catch (IllegalStateException e2) {
                Logger logger = c;
                Level level = Level.WARNING;
                String strValueOf = String.valueOf(service);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 24);
                sb.append("Unable to start Service ");
                sb.append(strValueOf);
                logger.log(level, sb.toString(), (Throwable) e2);
            }
        }
        return this;
    }

    public ImmutableMap<Service, Long> startupTimes() {
        return this.a.startupTimes();
    }

    @CanIgnoreReturnValue
    public ServiceManager stopAsync() {
        UnmodifiableIterator it = this.b.iterator();
        while (it.hasNext()) {
            ((Service) it.next()).stopAsync();
        }
        return this;
    }

    public String toString() {
        return MoreObjects.toStringHelper((Class<?>) ServiceManager.class).add("services", Collections2.filter(this.b, Predicates.not(Predicates.instanceOf(NoOpService.class)))).toString();
    }

    public static final class ServiceManagerState {
        public final Monitor a = new Monitor();
        public final SetMultimap b;
        public final Multiset c;
        public final Map d;
        public boolean e;
        public boolean f;
        public final int g;
        public final Monitor.Guard h;
        public final Monitor.Guard i;
        public final ListenerCallQueue j;

        public final class AwaitHealthGuard extends Monitor.Guard {
            public AwaitHealthGuard() {
                super(ServiceManagerState.this.a);
            }

            @Override // com.google.common.util.concurrent.Monitor.Guard
            @GuardedBy("ServiceManagerState.this.monitor")
            public boolean isSatisfied() {
                int iCount = ServiceManagerState.this.c.count(Service.State.RUNNING);
                ServiceManagerState serviceManagerState = ServiceManagerState.this;
                return iCount == serviceManagerState.g || serviceManagerState.c.contains(Service.State.STOPPING) || ServiceManagerState.this.c.contains(Service.State.TERMINATED) || ServiceManagerState.this.c.contains(Service.State.FAILED);
            }
        }

        public final class StoppedGuard extends Monitor.Guard {
            public StoppedGuard() {
                super(ServiceManagerState.this.a);
            }

            @Override // com.google.common.util.concurrent.Monitor.Guard
            @GuardedBy("ServiceManagerState.this.monitor")
            public boolean isSatisfied() {
                return ServiceManagerState.this.c.count(Service.State.TERMINATED) + ServiceManagerState.this.c.count(Service.State.FAILED) == ServiceManagerState.this.g;
            }
        }

        public ServiceManagerState(ImmutableCollection<Service> immutableCollection) {
            SetMultimap setMultimapBuild = MultimapBuilder.enumKeys(Service.State.class).linkedHashSetValues().build();
            this.b = setMultimapBuild;
            this.c = setMultimapBuild.keys();
            this.d = Maps.newIdentityHashMap();
            this.h = new AwaitHealthGuard();
            this.i = new StoppedGuard();
            this.j = new ListenerCallQueue();
            this.g = immutableCollection.size();
            setMultimapBuild.putAll(Service.State.NEW, immutableCollection);
        }

        public void addListener(Listener listener, Executor executor) {
            this.j.addListener(listener, executor);
        }

        public void awaitHealthy() {
            this.a.enterWhenUninterruptibly(this.h);
            try {
                checkHealthy();
            } finally {
                this.a.leave();
            }
        }

        public void awaitStopped() {
            this.a.enterWhenUninterruptibly(this.i);
            this.a.leave();
        }

        @GuardedBy("monitor")
        public void checkHealthy() {
            Multiset multiset = this.c;
            Service.State state = Service.State.RUNNING;
            if (multiset.count(state) == this.g) {
                return;
            }
            String strValueOf = String.valueOf(Multimaps.filterKeys(this.b, Predicates.not(Predicates.equalTo(state))));
            StringBuilder sb = new StringBuilder(strValueOf.length() + 79);
            sb.append("Expected to be healthy after starting. The following services are not running: ");
            sb.append(strValueOf);
            throw new IllegalStateException(sb.toString());
        }

        public void dispatchListenerEvents() {
            Preconditions.checkState(!this.a.isOccupiedByCurrentThread(), "It is incorrect to execute listeners with the monitor held.");
            this.j.dispatch();
        }

        public void enqueueFailedEvent(final Service service) {
            this.j.enqueue(new ListenerCallQueue.Event<Listener>(this) { // from class: com.google.common.util.concurrent.ServiceManager.ServiceManagerState.2
                public String toString() {
                    String strValueOf = String.valueOf(service);
                    StringBuilder sb = new StringBuilder(strValueOf.length() + 18);
                    sb.append("failed({service=");
                    sb.append(strValueOf);
                    sb.append("})");
                    return sb.toString();
                }

                @Override // com.google.common.util.concurrent.ListenerCallQueue.Event
                public void call(Listener listener) {
                    listener.failure(service);
                }
            });
        }

        public void enqueueHealthyEvent() {
            this.j.enqueue(ServiceManager.d);
        }

        public void enqueueStoppedEvent() {
            this.j.enqueue(ServiceManager.e);
        }

        public void markReady() {
            this.a.enter();
            try {
                if (!this.f) {
                    this.e = true;
                    return;
                }
                ArrayList arrayListNewArrayList = Lists.newArrayList();
                UnmodifiableIterator<Service> it = servicesByState().values().iterator();
                while (it.hasNext()) {
                    Service next = it.next();
                    if (next.state() != Service.State.NEW) {
                        arrayListNewArrayList.add(next);
                    }
                }
                String strValueOf = String.valueOf(arrayListNewArrayList);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 89);
                sb.append("Services started transitioning asynchronously before the ServiceManager was constructed: ");
                sb.append(strValueOf);
                throw new IllegalArgumentException(sb.toString());
            } finally {
                this.a.leave();
            }
        }

        public ImmutableSetMultimap<Service.State, Service> servicesByState() {
            ImmutableSetMultimap.Builder builder = ImmutableSetMultimap.builder();
            this.a.enter();
            try {
                for (Map.Entry entry : this.b.entries()) {
                    if (!(entry.getValue() instanceof NoOpService)) {
                        builder.put(entry);
                    }
                }
                this.a.leave();
                return builder.build();
            } catch (Throwable th) {
                this.a.leave();
                throw th;
            }
        }

        public ImmutableMap<Service, Long> startupTimes() {
            this.a.enter();
            try {
                ArrayList arrayListNewArrayListWithCapacity = Lists.newArrayListWithCapacity(this.d.size());
                for (Map.Entry entry : this.d.entrySet()) {
                    Service service = (Service) entry.getKey();
                    Stopwatch stopwatch = (Stopwatch) entry.getValue();
                    if (!stopwatch.isRunning() && !(service instanceof NoOpService)) {
                        arrayListNewArrayListWithCapacity.add(Maps.immutableEntry(service, Long.valueOf(stopwatch.elapsed(TimeUnit.MILLISECONDS))));
                    }
                }
                this.a.leave();
                Collections.sort(arrayListNewArrayListWithCapacity, Ordering.natural().onResultOf(new Function<Map.Entry<Service, Long>, Long>(this) { // from class: com.google.common.util.concurrent.ServiceManager.ServiceManagerState.1
                    @Override // com.google.common.base.Function
                    public Long apply(Map.Entry<Service, Long> entry2) {
                        return entry2.getValue();
                    }
                }));
                return ImmutableMap.copyOf(arrayListNewArrayListWithCapacity);
            } catch (Throwable th) {
                this.a.leave();
                throw th;
            }
        }

        public void transitionService(Service service, Service.State state, Service.State state2) {
            Preconditions.checkNotNull(service);
            Preconditions.checkArgument(state != state2);
            this.a.enter();
            try {
                this.f = true;
                if (!this.e) {
                    this.a.leave();
                    dispatchListenerEvents();
                    return;
                }
                Preconditions.checkState(this.b.remove(state, service), "Service %s not at the expected location in the state map %s", service, state);
                Preconditions.checkState(this.b.put(state2, service), "Service %s in the state map unexpectedly at %s", service, state2);
                Stopwatch stopwatchCreateStarted = (Stopwatch) this.d.get(service);
                if (stopwatchCreateStarted == null) {
                    stopwatchCreateStarted = Stopwatch.createStarted();
                    this.d.put(service, stopwatchCreateStarted);
                }
                Service.State state3 = Service.State.RUNNING;
                if (state2.compareTo(state3) >= 0 && stopwatchCreateStarted.isRunning()) {
                    stopwatchCreateStarted.stop();
                    if (!(service instanceof NoOpService)) {
                        ServiceManager.c.log(Level.FINE, "Started {0} in {1}.", new Object[]{service, stopwatchCreateStarted});
                    }
                }
                Service.State state4 = Service.State.FAILED;
                if (state2 == state4) {
                    enqueueFailedEvent(service);
                }
                if (this.c.count(state3) == this.g) {
                    enqueueHealthyEvent();
                } else if (this.c.count(Service.State.TERMINATED) + this.c.count(state4) == this.g) {
                    enqueueStoppedEvent();
                }
                this.a.leave();
                dispatchListenerEvents();
            } catch (Throwable th) {
                this.a.leave();
                dispatchListenerEvents();
                throw th;
            }
        }

        public void tryStartTiming(Service service) {
            this.a.enter();
            try {
                if (((Stopwatch) this.d.get(service)) == null) {
                    this.d.put(service, Stopwatch.createStarted());
                }
            } finally {
                this.a.leave();
            }
        }

        public void awaitStopped(long j, TimeUnit timeUnit) throws TimeoutException {
            this.a.enter();
            try {
                if (this.a.waitForUninterruptibly(this.i, j, timeUnit)) {
                    return;
                }
                String strValueOf = String.valueOf(Multimaps.filterKeys(this.b, Predicates.not(Predicates.in(EnumSet.of(Service.State.TERMINATED, Service.State.FAILED)))));
                StringBuilder sb = new StringBuilder(strValueOf.length() + 83);
                sb.append("Timeout waiting for the services to stop. The following services have not stopped: ");
                sb.append(strValueOf);
                throw new TimeoutException(sb.toString());
            } finally {
                this.a.leave();
            }
        }

        public void awaitHealthy(long j, TimeUnit timeUnit) throws TimeoutException {
            this.a.enter();
            try {
                if (this.a.waitForUninterruptibly(this.h, j, timeUnit)) {
                    checkHealthy();
                    return;
                }
                String strValueOf = String.valueOf(Multimaps.filterKeys(this.b, Predicates.in(ImmutableSet.of(Service.State.NEW, Service.State.STARTING))));
                StringBuilder sb = new StringBuilder(strValueOf.length() + 93);
                sb.append("Timeout waiting for the services to become healthy. The following services have not started: ");
                sb.append(strValueOf);
                throw new TimeoutException(sb.toString());
            } finally {
                this.a.leave();
            }
        }
    }

    public void awaitHealthy(long j, TimeUnit timeUnit) throws TimeoutException {
        this.a.awaitHealthy(j, timeUnit);
    }

    public void awaitStopped(long j, TimeUnit timeUnit) throws TimeoutException {
        this.a.awaitStopped(j, timeUnit);
    }

    @Override // com.google.common.util.concurrent.ServiceManagerBridge
    public ImmutableSetMultimap<Service.State, Service> servicesByState() {
        return this.a.servicesByState();
    }
}
