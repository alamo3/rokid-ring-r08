package androidx.work.impl.constraints.trackers;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.Logger;
import androidx.work.impl.constraints.ConstraintListener;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public abstract class ConstraintTracker<T> {
    public static final String f = Logger.tagWithPrefix("ConstraintTracker");
    public final TaskExecutor a;
    public final Context b;
    public final Object c = new Object();
    public final Set d = new LinkedHashSet();
    public Object e;

    public ConstraintTracker(@NonNull Context context, @NonNull TaskExecutor taskExecutor) {
        this.b = context.getApplicationContext();
        this.a = taskExecutor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void addListener(ConstraintListener<T> constraintListener) {
        synchronized (this.c) {
            try {
                if (this.d.add(constraintListener)) {
                    if (this.d.size() == 1) {
                        this.e = getInitialState();
                        Logger.get().debug(f, String.format("%s: initial state = %s", getClass().getSimpleName(), this.e), new Throwable[0]);
                        startTracking();
                    }
                    constraintListener.onConstraintChanged(this.e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract T getInitialState();

    public void removeListener(ConstraintListener<T> constraintListener) {
        synchronized (this.c) {
            try {
                if (this.d.remove(constraintListener) && this.d.isEmpty()) {
                    stopTracking();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setState(T t) {
        synchronized (this.c) {
            try {
                Object obj = this.e;
                if (obj != t && (obj == null || !obj.equals(t))) {
                    this.e = t;
                    final ArrayList arrayList = new ArrayList(this.d);
                    this.a.getMainThreadExecutor().execute(new Runnable() { // from class: androidx.work.impl.constraints.trackers.ConstraintTracker.1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.lang.Runnable
                        public void run() {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                ((ConstraintListener) it.next()).onConstraintChanged(ConstraintTracker.this.e);
                            }
                        }
                    });
                }
            } finally {
            }
        }
    }

    public abstract void startTracking();

    public abstract void stopTracking();
}
