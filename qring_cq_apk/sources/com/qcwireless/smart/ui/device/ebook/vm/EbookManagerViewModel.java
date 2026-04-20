package com.qcwireless.smart.ui.device.ebook.vm;

import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.repository.device.EbookRepository;
import com.qcwireless.smart.ui.device.ebook.bean.Ebook;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R(\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/qcwireless/smart/ui/device/ebook/vm/EbookManagerViewModel;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "Lcom/qcwireless/smart/ui/base/repository/device/EbookRepository;", "ebookRepository", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/device/EbookRepository;)V", "a", "Lcom/qcwireless/smart/ui/base/repository/device/EbookRepository;", "", "Lcom/qcwireless/smart/ui/device/ebook/bean/Ebook;", "b", "Ljava/util/List;", "getDeviceEbookList", "()Ljava/util/List;", "setDeviceEbookList", "(Ljava/util/List;)V", "deviceEbookList", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class EbookManagerViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public EbookRepository ebookRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public List deviceEbookList;

    public EbookManagerViewModel(@NotNull EbookRepository ebookRepository) {
        Intrinsics.checkNotNullParameter(ebookRepository, "ebookRepository");
        this.ebookRepository = ebookRepository;
        this.deviceEbookList = new ArrayList();
    }

    @NotNull
    public final List<Ebook> getDeviceEbookList() {
        return this.deviceEbookList;
    }

    public final void setDeviceEbookList(@NotNull List<Ebook> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.deviceEbookList = list;
    }
}
