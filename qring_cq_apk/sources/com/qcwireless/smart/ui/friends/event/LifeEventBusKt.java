package com.qcwireless.smart.ui.friends.event;

import androidx.lifecycle.LifecycleOwner;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u001a8\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\u00020\u00042\u0014\b\b\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00070\u0006H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\b"}, d2 = {"lifeEventBus", "Lcom/qcwireless/smart/ui/friends/event/LifeEventBus;", "T", "", "Landroidx/lifecycle/LifecycleOwner;", "eventHandler", "Lkotlin/Function1;", "", "app_QRingRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class LifeEventBusKt {
    public static final /* synthetic */ <T> LifeEventBus<T> lifeEventBus(LifecycleOwner lifecycleOwner, Function1<? super T, Unit> eventHandler) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<this>");
        Intrinsics.checkNotNullParameter(eventHandler, "eventHandler");
        Intrinsics.reifiedOperationMarker(4, "T");
        return new LifeEventBus<>(lifecycleOwner, Object.class, eventHandler);
    }
}
