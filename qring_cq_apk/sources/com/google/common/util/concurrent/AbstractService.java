package com.google.common.util.concurrent;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenerCallQueue;
import com.google.common.util.concurrent.Monitor;
import com.google.common.util.concurrent.Service;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.ForOverride;
import com.google.errorprone.annotations.concurrent.GuardedBy;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public abstract class AbstractService implements Service {
    public static final ListenerCallQueue.Event h = new ListenerCallQueue.Event<Service.Listener>() { // from class: com.google.common.util.concurrent.AbstractService.1
        public String toString() {
            return "starting()";
        }

        @Override // com.google.common.util.concurrent.ListenerCallQueue.Event
        public void call(Service.Listener listener) {
            listener.starting();
        }
    };
    public static final ListenerCallQueue.Event i = new ListenerCallQueue.Event<Service.Listener>() { // from class: com.google.common.util.concurrent.AbstractService.2
        public String toString() {
            return "running()";
        }

        @Override // com.google.common.util.concurrent.ListenerCallQueue.Event
        public void call(Service.Listener listener) {
            listener.running();
        }
    };
    public static final ListenerCallQueue.Event j;
    public static final ListenerCallQueue.Event k;
    public static final ListenerCallQueue.Event l;
    public static final ListenerCallQueue.Event m;
    public static final ListenerCallQueue.Event n;
    public static final ListenerCallQueue.Event o;
    public final Monitor a = new Monitor();
    public final Monitor.Guard b = new IsStartableGuard();
    public final Monitor.Guard c = new IsStoppableGuard();
    public final Monitor.Guard d = new HasReachedRunningGuard();
    public final Monitor.Guard e = new IsStoppedGuard();
    public final ListenerCallQueue f = new ListenerCallQueue();
    public volatile StateSnapshot g = new StateSnapshot(Service.State.NEW);

    /* JADX INFO: renamed from: com.google.common.util.concurrent.AbstractService$6, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass6 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Service.State.values().length];
            a = iArr;
            try {
                iArr[Service.State.NEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Service.State.STARTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Service.State.RUNNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[Service.State.STOPPING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[Service.State.TERMINATED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[Service.State.FAILED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public final class HasReachedRunningGuard extends Monitor.Guard {
        public HasReachedRunningGuard() {
            super(AbstractService.this.a);
        }

        @Override // com.google.common.util.concurrent.Monitor.Guard
        public boolean isSatisfied() {
            return AbstractService.this.state().compareTo(Service.State.RUNNING) >= 0;
        }
    }

    public final class IsStartableGuard extends Monitor.Guard {
        public IsStartableGuard() {
            super(AbstractService.this.a);
        }

        @Override // com.google.common.util.concurrent.Monitor.Guard
        public boolean isSatisfied() {
            return AbstractService.this.state() == Service.State.NEW;
        }
    }

    public final class IsStoppableGuard extends Monitor.Guard {
        public IsStoppableGuard() {
            super(AbstractService.this.a);
        }

        @Override // com.google.common.util.concurrent.Monitor.Guard
        public boolean isSatisfied() {
            return AbstractService.this.state().compareTo(Service.State.RUNNING) <= 0;
        }
    }

    public final class IsStoppedGuard extends Monitor.Guard {
        public IsStoppedGuard() {
            super(AbstractService.this.a);
        }

        @Override // com.google.common.util.concurrent.Monitor.Guard
        public boolean isSatisfied() {
            return AbstractService.this.state().compareTo(Service.State.TERMINATED) >= 0;
        }
    }

    public static final class StateSnapshot {
        public final Service.State a;
        public final boolean b;
        public final Throwable c;

        public StateSnapshot(Service.State state) {
            this(state, false, null);
        }

        public Service.State externalState() {
            return (this.b && this.a == Service.State.STARTING) ? Service.State.STOPPING : this.a;
        }

        public Throwable failureCause() {
            Service.State state = this.a;
            Preconditions.checkState(state == Service.State.FAILED, "failureCause() is only valid if the service has failed, service is %s", state);
            Throwable th = this.c;
            Objects.requireNonNull(th);
            return th;
        }

        public StateSnapshot(Service.State state, boolean z, @CheckForNull Throwable th) {
            Preconditions.checkArgument(!z || state == Service.State.STARTING, "shutdownWhenStartupFinishes can only be set if state is STARTING. Got %s instead.", state);
            Preconditions.checkArgument((th != null) == (state == Service.State.FAILED), "A failure cause should be set if and only if the state is failed.  Got %s and %s instead.", state, th);
            this.a = state;
            this.b = z;
            this.c = th;
        }
    }

    static {
        Service.State state = Service.State.STARTING;
        j = stoppingEvent(state);
        Service.State state2 = Service.State.RUNNING;
        k = stoppingEvent(state2);
        l = terminatedEvent(Service.State.NEW);
        m = terminatedEvent(state);
        n = terminatedEvent(state2);
        o = terminatedEvent(Service.State.STOPPING);
    }

    @GuardedBy("monitor")
    private void checkCurrentState(Service.State state) {
        Service.State state2 = state();
        if (state2 != state) {
            if (state2 == Service.State.FAILED) {
                String strValueOf = String.valueOf(this);
                String strValueOf2 = String.valueOf(state);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 56 + strValueOf2.length());
                sb.append("Expected the service ");
                sb.append(strValueOf);
                sb.append(" to be ");
                sb.append(strValueOf2);
                sb.append(", but the service has FAILED");
                throw new IllegalStateException(sb.toString(), failureCause());
            }
            String strValueOf3 = String.valueOf(this);
            String strValueOf4 = String.valueOf(state);
            String strValueOf5 = String.valueOf(state2);
            StringBuilder sb2 = new StringBuilder(strValueOf3.length() + 38 + strValueOf4.length() + strValueOf5.length());
            sb2.append("Expected the service ");
            sb2.append(strValueOf3);
            sb2.append(" to be ");
            sb2.append(strValueOf4);
            sb2.append(", but was ");
            sb2.append(strValueOf5);
            throw new IllegalStateException(sb2.toString());
        }
    }

    private void dispatchListenerEvents() {
        if (this.a.isOccupiedByCurrentThread()) {
            return;
        }
        this.f.dispatch();
    }

    private void enqueueFailedEvent(final Service.State state, final Throwable th) {
        this.f.enqueue(new ListenerCallQueue.Event<Service.Listener>(this) { // from class: com.google.common.util.concurrent.AbstractService.5
            public String toString() {
                String strValueOf = String.valueOf(state);
                String strValueOf2 = String.valueOf(th);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 27 + strValueOf2.length());
                sb.append("failed({from = ");
                sb.append(strValueOf);
                sb.append(", cause = ");
                sb.append(strValueOf2);
                sb.append("})");
                return sb.toString();
            }

            @Override // com.google.common.util.concurrent.ListenerCallQueue.Event
            public void call(Service.Listener listener) {
                listener.failed(state, th);
            }
        });
    }

    private void enqueueRunningEvent() {
        this.f.enqueue(i);
    }

    private void enqueueStartingEvent() {
        this.f.enqueue(h);
    }

    private void enqueueStoppingEvent(Service.State state) {
        if (state == Service.State.STARTING) {
            this.f.enqueue(j);
        } else {
            if (state != Service.State.RUNNING) {
                throw new AssertionError();
            }
            this.f.enqueue(k);
        }
    }

    private void enqueueTerminatedEvent(Service.State state) {
        switch (AnonymousClass6.a[state.ordinal()]) {
            case 1:
                this.f.enqueue(l);
                return;
            case 2:
                this.f.enqueue(m);
                return;
            case 3:
                this.f.enqueue(n);
                return;
            case 4:
                this.f.enqueue(o);
                return;
            case 5:
            case 6:
                throw new AssertionError();
            default:
                return;
        }
    }

    private static ListenerCallQueue.Event<Service.Listener> stoppingEvent(final Service.State state) {
        return new ListenerCallQueue.Event<Service.Listener>() { // from class: com.google.common.util.concurrent.AbstractService.4
            public String toString() {
                String strValueOf = String.valueOf(state);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 19);
                sb.append("stopping({from = ");
                sb.append(strValueOf);
                sb.append("})");
                return sb.toString();
            }

            @Override // com.google.common.util.concurrent.ListenerCallQueue.Event
            public void call(Service.Listener listener) {
                listener.stopping(state);
            }
        };
    }

    private static ListenerCallQueue.Event<Service.Listener> terminatedEvent(final Service.State state) {
        return new ListenerCallQueue.Event<Service.Listener>() { // from class: com.google.common.util.concurrent.AbstractService.3
            public String toString() {
                String strValueOf = String.valueOf(state);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 21);
                sb.append("terminated({from = ");
                sb.append(strValueOf);
                sb.append("})");
                return sb.toString();
            }

            @Override // com.google.common.util.concurrent.ListenerCallQueue.Event
            public void call(Service.Listener listener) {
                listener.terminated(state);
            }
        };
    }

    @Override // com.google.common.util.concurrent.Service
    public final void addListener(Service.Listener listener, Executor executor) {
        this.f.addListener(listener, executor);
    }

    @Override // com.google.common.util.concurrent.Service
    public final void awaitRunning() {
        this.a.enterWhenUninterruptibly(this.d);
        try {
            checkCurrentState(Service.State.RUNNING);
        } finally {
            this.a.leave();
        }
    }

    @Override // com.google.common.util.concurrent.Service
    public final void awaitTerminated() {
        this.a.enterWhenUninterruptibly(this.e);
        try {
            checkCurrentState(Service.State.TERMINATED);
        } finally {
            this.a.leave();
        }
    }

    @Beta
    @ForOverride
    public void doCancelStart() {
    }

    @ForOverride
    public abstract void doStart();

    @ForOverride
    public abstract void doStop();

    @Override // com.google.common.util.concurrent.Service
    public final Throwable failureCause() {
        return this.g.failureCause();
    }

    @Override // com.google.common.util.concurrent.Service
    public final boolean isRunning() {
        return state() == Service.State.RUNNING;
    }

    public final void notifyFailed(Throwable th) {
        Preconditions.checkNotNull(th);
        this.a.enter();
        try {
            Service.State state = state();
            int i2 = AnonymousClass6.a[state.ordinal()];
            if (i2 != 1) {
                if (i2 == 2 || i2 == 3 || i2 == 4) {
                    this.g = new StateSnapshot(Service.State.FAILED, false, th);
                    enqueueFailedEvent(state, th);
                } else if (i2 != 5) {
                }
                return;
            }
            String strValueOf = String.valueOf(state);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 22);
            sb.append("Failed while in state:");
            sb.append(strValueOf);
            throw new IllegalStateException(sb.toString(), th);
        } finally {
            this.a.leave();
            dispatchListenerEvents();
        }
    }

    public final void notifyStarted() {
        this.a.enter();
        try {
            if (this.g.a != Service.State.STARTING) {
                String strValueOf = String.valueOf(this.g.a);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 43);
                sb.append("Cannot notifyStarted() when the service is ");
                sb.append(strValueOf);
                IllegalStateException illegalStateException = new IllegalStateException(sb.toString());
                notifyFailed(illegalStateException);
                throw illegalStateException;
            }
            if (this.g.b) {
                this.g = new StateSnapshot(Service.State.STOPPING);
                doStop();
            } else {
                this.g = new StateSnapshot(Service.State.RUNNING);
                enqueueRunningEvent();
            }
            this.a.leave();
            dispatchListenerEvents();
        } catch (Throwable th) {
            this.a.leave();
            dispatchListenerEvents();
            throw th;
        }
    }

    public final void notifyStopped() {
        this.a.enter();
        try {
            Service.State state = state();
            switch (AnonymousClass6.a[state.ordinal()]) {
                case 1:
                case 5:
                case 6:
                    String strValueOf = String.valueOf(state);
                    StringBuilder sb = new StringBuilder(strValueOf.length() + 43);
                    sb.append("Cannot notifyStopped() when the service is ");
                    sb.append(strValueOf);
                    throw new IllegalStateException(sb.toString());
                case 2:
                case 3:
                case 4:
                    this.g = new StateSnapshot(Service.State.TERMINATED);
                    enqueueTerminatedEvent(state);
                    break;
            }
        } finally {
            this.a.leave();
            dispatchListenerEvents();
        }
    }

    @Override // com.google.common.util.concurrent.Service
    @CanIgnoreReturnValue
    public final Service startAsync() {
        if (this.a.enterIf(this.b)) {
            try {
                this.g = new StateSnapshot(Service.State.STARTING);
                enqueueStartingEvent();
                doStart();
            } finally {
                try {
                } finally {
                }
            }
            return this;
        }
        String strValueOf = String.valueOf(this);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 33);
        sb.append("Service ");
        sb.append(strValueOf);
        sb.append(" has already been started");
        throw new IllegalStateException(sb.toString());
    }

    @Override // com.google.common.util.concurrent.Service
    public final Service.State state() {
        return this.g.externalState();
    }

    @Override // com.google.common.util.concurrent.Service
    @CanIgnoreReturnValue
    public final Service stopAsync() {
        if (this.a.enterIf(this.c)) {
            try {
                Service.State state = state();
                switch (AnonymousClass6.a[state.ordinal()]) {
                    case 1:
                        this.g = new StateSnapshot(Service.State.TERMINATED);
                        enqueueTerminatedEvent(Service.State.NEW);
                        break;
                    case 2:
                        Service.State state2 = Service.State.STARTING;
                        this.g = new StateSnapshot(state2, true, null);
                        enqueueStoppingEvent(state2);
                        doCancelStart();
                        break;
                    case 3:
                        this.g = new StateSnapshot(Service.State.STOPPING);
                        enqueueStoppingEvent(Service.State.RUNNING);
                        doStop();
                        break;
                    case 4:
                    case 5:
                    case 6:
                        String strValueOf = String.valueOf(state);
                        StringBuilder sb = new StringBuilder(strValueOf.length() + 45);
                        sb.append("isStoppable is incorrectly implemented, saw: ");
                        sb.append(strValueOf);
                        throw new AssertionError(sb.toString());
                }
            } finally {
                try {
                } finally {
                }
            }
        }
        return this;
    }

    public String toString() {
        String simpleName = getClass().getSimpleName();
        String strValueOf = String.valueOf(state());
        StringBuilder sb = new StringBuilder(simpleName.length() + 3 + strValueOf.length());
        sb.append(simpleName);
        sb.append(" [");
        sb.append(strValueOf);
        sb.append("]");
        return sb.toString();
    }

    @Override // com.google.common.util.concurrent.Service
    public final void awaitRunning(long j2, TimeUnit timeUnit) throws TimeoutException {
        if (this.a.enterWhenUninterruptibly(this.d, j2, timeUnit)) {
            try {
                checkCurrentState(Service.State.RUNNING);
            } finally {
                this.a.leave();
            }
        } else {
            String strValueOf = String.valueOf(this);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 50);
            sb.append("Timed out waiting for ");
            sb.append(strValueOf);
            sb.append(" to reach the RUNNING state.");
            throw new TimeoutException(sb.toString());
        }
    }

    @Override // com.google.common.util.concurrent.Service
    public final void awaitTerminated(long j2, TimeUnit timeUnit) throws TimeoutException {
        if (this.a.enterWhenUninterruptibly(this.e, j2, timeUnit)) {
            try {
                checkCurrentState(Service.State.TERMINATED);
                return;
            } finally {
                this.a.leave();
            }
        }
        String strValueOf = String.valueOf(this);
        String strValueOf2 = String.valueOf(state());
        StringBuilder sb = new StringBuilder(strValueOf.length() + 65 + strValueOf2.length());
        sb.append("Timed out waiting for ");
        sb.append(strValueOf);
        sb.append(" to reach a terminal state. Current state: ");
        sb.append(strValueOf2);
        throw new TimeoutException(sb.toString());
    }
}
