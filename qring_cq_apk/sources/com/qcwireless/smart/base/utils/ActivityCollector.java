package com.qcwireless.smart.base.utils;

import android.app.Activity;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Stack;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\n\u001a\u00020\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\tJ\u0015\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\n\u0010\rJ\r\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u0003J\r\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u0003R \u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/qcwireless/smart/base/utils/ActivityCollector;", "", "<init>", "()V", "Ljava/lang/ref/WeakReference;", "Landroid/app/Activity;", "task", "", "pushTask", "(Ljava/lang/ref/WeakReference;)V", "removeTask", "", "taskIndex", "(I)V", "removeToTop", "removeAll", "Ljava/util/Stack;", "b", "Ljava/util/Stack;", "activitys", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ActivityCollector {
    public static final ActivityCollector a = new ActivityCollector();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Stack activitys = new Stack();

    private ActivityCollector() {
    }

    public final void pushTask(@Nullable WeakReference<Activity> task) {
        activitys.push(task);
    }

    public final void removeAll() {
        Iterator it = activitys.iterator();
        while (it.hasNext()) {
            Activity activity = (Activity) ((WeakReference) it.next()).get();
            if (activity != null && !activity.isFinishing()) {
                activity.finish();
            }
        }
    }

    public final void removeTask(@Nullable WeakReference<Activity> task) {
        activitys.remove(task);
    }

    public final void removeToTop() {
        int size = activitys.size() - 1;
        if (1 > size) {
            return;
        }
        while (true) {
            Activity activity = (Activity) ((WeakReference) activitys.get(size)).get();
            if (activity != null && !activity.isFinishing()) {
                activity.finish();
            }
            if (size == 1) {
                return;
            } else {
                size--;
            }
        }
    }

    public final void removeTask(int taskIndex) {
        Stack stack = activitys;
        if (stack.size() > taskIndex) {
            stack.remove(taskIndex);
        }
    }
}
