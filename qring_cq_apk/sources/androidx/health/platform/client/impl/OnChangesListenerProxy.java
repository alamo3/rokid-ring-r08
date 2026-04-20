package androidx.health.platform.client.impl;

import androidx.health.platform.client.changes.ChangesEvent;
import androidx.health.platform.client.proto.ChangeProto;
import androidx.health.platform.client.service.IOnChangesListener;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/health/platform/client/impl/OnChangesListenerProxy;", "Landroidx/health/platform/client/service/IOnChangesListener$Stub;", "Lkotlin/Function1;", "Landroidx/health/platform/client/proto/ChangeProto$ChangesEvent;", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Landroidx/health/platform/client/changes/ChangesEvent;", "changesEvent", "onChanges", "(Landroidx/health/platform/client/changes/ChangesEvent;)V", "c", "Lkotlin/jvm/functions/Function1;", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class OnChangesListenerProxy extends IOnChangesListener.Stub {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Function1 listener;

    public OnChangesListenerProxy(@NotNull Function1<? super ChangeProto.ChangesEvent, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    @Override // androidx.health.platform.client.service.IOnChangesListener.Stub, androidx.health.platform.client.service.IOnChangesListener
    public void onChanges(@NotNull ChangesEvent changesEvent) {
        Intrinsics.checkNotNullParameter(changesEvent, "changesEvent");
        this.listener.invoke(changesEvent.getProto());
    }
}
