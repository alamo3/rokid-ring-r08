package com.qcwireless.smart.base.utils;

import android.app.Activity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\tJ\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u0003J1\u0010\u0011\u001a\u00020\u00042\"\u0010\u0010\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u000f0\u000e\"\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0003R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/qcwireless/smart/base/utils/ActivityHelper;", "", "<init>", "()V", "", "finishAllActivity", "Landroid/app/Activity;", "activity", "addActivity", "(Landroid/app/Activity;)V", "removeActivity", "topActivity", "()Landroid/app/Activity;", "exitApp", "", "Ljava/lang/Class;", "clazz", "finish", "([Ljava/lang/Class;)V", "finishAllActivitiesExceptNewest", "", "b", "Ljava/util/List;", "activities", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nActivityHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityHelper.kt\ncom/qcwireless/smart/base/utils/ActivityHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,64:1\n1863#2,2:65\n*S KotlinDebug\n*F\n+ 1 ActivityHelper.kt\ncom/qcwireless/smart/base/utils/ActivityHelper\n*L\n41#1:65,2\n*E\n"})
public final class ActivityHelper {
    public static final ActivityHelper a = new ActivityHelper();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final List activities = new ArrayList();

    private ActivityHelper() {
    }

    private final void finishAllActivity() {
        Iterator it = activities.iterator();
        while (it.hasNext()) {
            ((Activity) it.next()).finish();
        }
    }

    public final void addActivity(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        activities.add(activity);
    }

    public final void exitApp() {
        finishAllActivity();
        System.exit(0);
    }

    public final void finish(@NotNull Class<? extends Activity>... clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        for (Activity activity : activities) {
            if (ArraysKt.contains(clazz, activity.getClass())) {
                activity.finish();
            }
        }
    }

    public final void finishAllActivitiesExceptNewest() {
        List<Activity> list = activities;
        if (list.isEmpty()) {
            return;
        }
        Activity activity = (Activity) CollectionsKt.last(list);
        for (Activity activity2 : list) {
            if (!Intrinsics.areEqual(activity2, activity)) {
                activity2.finish();
            }
        }
        List list2 = activities;
        list2.clear();
        list2.add(activity);
    }

    public final void removeActivity(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        activities.remove(activity);
    }

    @NotNull
    public final Activity topActivity() {
        List list = activities;
        if (list.isEmpty()) {
            throw new RuntimeException("List is empty.");
        }
        return (Activity) list.get(list.size() - 1);
    }
}
