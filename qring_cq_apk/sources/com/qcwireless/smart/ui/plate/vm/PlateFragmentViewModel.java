package com.qcwireless.smart.ui.plate.vm;

import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/qcwireless/smart/ui/plate/vm/PlateFragmentViewModel;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "Lcom/qcwireless/smart/ui/base/repository/watchface/WatchFaceRepository;", "watchFaceRepository", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/watchface/WatchFaceRepository;)V", "a", "Lcom/qcwireless/smart/ui/base/repository/watchface/WatchFaceRepository;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PlateFragmentViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final WatchFaceRepository watchFaceRepository;

    public PlateFragmentViewModel(@NotNull WatchFaceRepository watchFaceRepository) {
        Intrinsics.checkNotNullParameter(watchFaceRepository, "watchFaceRepository");
        this.watchFaceRepository = watchFaceRepository;
    }
}
