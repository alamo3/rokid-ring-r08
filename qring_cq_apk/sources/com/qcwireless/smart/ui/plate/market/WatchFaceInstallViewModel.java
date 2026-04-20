package com.qcwireless.smart.ui.plate.market;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.androidnetworking.AndroidNetworking;
import com.androidnetworking.common.Priority;
import com.androidnetworking.error.ANError;
import com.androidnetworking.interfaces.DownloadListener;
import com.androidnetworking.interfaces.DownloadProgressListener;
import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.communication.file.FileHandle;
import com.oudmon.ble.base.communication.file.PlateEntity;
import com.oudmon.ble.base.communication.file.SimpleCallback;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.FileUtils;
import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.repository.dao.QcDatabase;
import com.qcwireless.smart.ui.base.repository.dao.QcWatchFaceDao;
import com.qcwireless.smart.ui.base.repository.entity.WatchFace;
import com.qcwireless.smart.ui.base.repository.watchface.ListenerBean;
import com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository;
import com.qcwireless.smart.ui.plate.bean.MarketWatchFaceBean;
import com.qcwireless.smart.ui.plate.market.WatchFaceInstallViewModel;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u000212B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001e\u001a\u00060\u001bR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u0019R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020&0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0019R\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00170)8F¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001f0)8F¢\u0006\u0006\u001a\u0004\b-\u0010+R\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020&0)8F¢\u0006\u0006\u001a\u0004\b/\u0010+¨\u00063"}, d2 = {"Lcom/qcwireless/smart/ui/plate/market/WatchFaceInstallViewModel;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "Lcom/qcwireless/smart/ui/base/repository/watchface/WatchFaceRepository;", "watchFaceRepository", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/watchface/WatchFaceRepository;)V", "", "cleanWatchFaceCallback", "()V", "", "name", "queryByName", "(Ljava/lang/String;)V", "binPath", "execWatchFaceToDevice", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/qcwireless/smart/ui/plate/bean/MarketWatchFaceBean;", "item", "downloadWatchFaceNotExists", "(Lcom/qcwireless/smart/ui/plate/bean/MarketWatchFaceBean;)V", "a", "Lcom/qcwireless/smart/ui/base/repository/watchface/WatchFaceRepository;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/qcwireless/smart/ui/base/repository/entity/WatchFace;", "b", "Landroidx/lifecycle/MutableLiveData;", "_marketUI", "Lcom/qcwireless/smart/ui/plate/market/WatchFaceInstallViewModel$Callback;", "c", "Lcom/qcwireless/smart/ui/plate/market/WatchFaceInstallViewModel$Callback;", "callback", "Lcom/qcwireless/smart/ui/plate/market/WatchFaceInstallViewModel$ProgressUI;", "d", "_progressValue", "Lcom/qcwireless/smart/ui/base/repository/dao/QcWatchFaceDao;", "e", "Lcom/qcwireless/smart/ui/base/repository/dao/QcWatchFaceDao;", "watchFaceDao", "Lcom/qcwireless/smart/ui/base/repository/watchface/ListenerBean;", "f", "_fileDownloadSuccess", "Landroidx/lifecycle/LiveData;", "getMarketUI", "()Landroidx/lifecycle/LiveData;", "marketUI", "getProgressValue", "progressValue", "getFileDownloadSuccess", "fileDownloadSuccess", "Callback", "ProgressUI", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class WatchFaceInstallViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final WatchFaceRepository watchFaceRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final MutableLiveData _marketUI;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Callback callback;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final MutableLiveData _progressValue;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final QcWatchFaceDao watchFaceDao;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final MutableLiveData _fileDownloadSuccess;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0016\u0010\t\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\bH\u0016¨\u0006\u000f"}, d2 = {"Lcom/qcwireless/smart/ui/plate/market/WatchFaceInstallViewModel$Callback;", "Lcom/oudmon/ble/base/communication/file/SimpleCallback;", "(Lcom/qcwireless/smart/ui/plate/market/WatchFaceInstallViewModel;)V", "onComplete", "", "onDeletePlate", "onProgress", "percent", "", "onUpdatePlate", "array", "", "Lcom/oudmon/ble/base/communication/file/PlateEntity;", "onUpdatePlateError", "code", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class Callback extends SimpleCallback {
        public Callback() {
        }

        @Override // com.oudmon.ble.base.communication.file.SimpleCallback, com.oudmon.ble.base.communication.file.ICallback
        public void onComplete() {
            if (FileHandle.getInstance().getCurrFileType() == 1) {
                WatchFaceInstallViewModel.this._progressValue.postValue(new ProgressUI(100, true, false, false, false));
            }
        }

        @Override // com.oudmon.ble.base.communication.file.SimpleCallback, com.oudmon.ble.base.communication.file.ICallback
        public void onDeletePlate() {
            super.onDeletePlate();
            WatchFaceInstallViewModel.this._progressValue.postValue(new ProgressUI(100, false, false, true, false));
        }

        @Override // com.oudmon.ble.base.communication.file.SimpleCallback, com.oudmon.ble.base.communication.file.ICallback
        public void onProgress(int percent) {
            if (FileHandle.getInstance().getCurrFileType() == 1) {
                WatchFaceInstallViewModel.this._progressValue.postValue(new ProgressUI(percent, false, true, false, false));
            }
        }

        @Override // com.oudmon.ble.base.communication.file.SimpleCallback, com.oudmon.ble.base.communication.file.ICallback
        public void onUpdatePlate(@NotNull List<PlateEntity> array) {
            Intrinsics.checkNotNullParameter(array, "array");
        }

        @Override // com.oudmon.ble.base.communication.file.SimpleCallback, com.oudmon.ble.base.communication.file.ICallback
        public void onUpdatePlateError(int code) {
            super.onUpdatePlateError(code);
            WatchFaceInstallViewModel.this._progressValue.postValue(new ProgressUI(100, false, false, false, true));
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJB\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\fJ\u001a\u0010\u0019\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\f\"\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b\u0006\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b\u0007\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b&\u0010\u000e¨\u0006'"}, d2 = {"Lcom/qcwireless/smart/ui/plate/market/WatchFaceInstallViewModel$ProgressUI;", "", "", "progress", "", "success", "isRunning", "isDelete", "error", "<init>", "(IZZZZ)V", "component1", "()I", "component2", "()Z", "component3", "component4", "component5", "copy", "(IZZZZ)Lcom/qcwireless/smart/ui/plate/market/WatchFaceInstallViewModel$ProgressUI;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getProgress", "setProgress", "(I)V", "b", "Z", "getSuccess", "c", "d", "e", "getError", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class ProgressUI {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public int progress;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean success;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean isRunning;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean isDelete;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean error;

        public ProgressUI(int i, boolean z, boolean z2, boolean z3, boolean z4) {
            this.progress = i;
            this.success = z;
            this.isRunning = z2;
            this.isDelete = z3;
            this.error = z4;
        }

        public static /* synthetic */ ProgressUI copy$default(ProgressUI progressUI, int i, boolean z, boolean z2, boolean z3, boolean z4, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = progressUI.progress;
            }
            if ((i2 & 2) != 0) {
                z = progressUI.success;
            }
            boolean z5 = z;
            if ((i2 & 4) != 0) {
                z2 = progressUI.isRunning;
            }
            boolean z6 = z2;
            if ((i2 & 8) != 0) {
                z3 = progressUI.isDelete;
            }
            boolean z7 = z3;
            if ((i2 & 16) != 0) {
                z4 = progressUI.error;
            }
            return progressUI.copy(i, z5, z6, z7, z4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getProgress() {
            return this.progress;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getSuccess() {
            return this.success;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIsRunning() {
            return this.isRunning;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getIsDelete() {
            return this.isDelete;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getError() {
            return this.error;
        }

        @NotNull
        public final ProgressUI copy(int progress, boolean success, boolean isRunning, boolean isDelete, boolean error) {
            return new ProgressUI(progress, success, isRunning, isDelete, error);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProgressUI)) {
                return false;
            }
            ProgressUI progressUI = (ProgressUI) other;
            return this.progress == progressUI.progress && this.success == progressUI.success && this.isRunning == progressUI.isRunning && this.isDelete == progressUI.isDelete && this.error == progressUI.error;
        }

        public final boolean getError() {
            return this.error;
        }

        public final int getProgress() {
            return this.progress;
        }

        public final boolean getSuccess() {
            return this.success;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v12 */
        /* JADX WARN: Type inference failed for: r1v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v5, types: [int] */
        /* JADX WARN: Type inference failed for: r1v7 */
        /* JADX WARN: Type inference failed for: r1v8 */
        /* JADX WARN: Type inference failed for: r1v9 */
        /* JADX WARN: Type inference failed for: r2v0 */
        /* JADX WARN: Type inference failed for: r2v1, types: [int] */
        /* JADX WARN: Type inference failed for: r2v2 */
        public int hashCode() {
            int iHashCode = Integer.hashCode(this.progress) * 31;
            boolean z = this.success;
            ?? r1 = z;
            if (z) {
                r1 = 1;
            }
            int i = (iHashCode + r1) * 31;
            boolean z2 = this.isRunning;
            ?? r12 = z2;
            if (z2) {
                r12 = 1;
            }
            int i2 = (i + r12) * 31;
            boolean z3 = this.isDelete;
            ?? r13 = z3;
            if (z3) {
                r13 = 1;
            }
            int i3 = (i2 + r13) * 31;
            boolean z4 = this.error;
            return i3 + (z4 ? 1 : z4);
        }

        public final boolean isDelete() {
            return this.isDelete;
        }

        public final boolean isRunning() {
            return this.isRunning;
        }

        public final void setProgress(int i) {
            this.progress = i;
        }

        @NotNull
        public String toString() {
            return "ProgressUI(progress=" + this.progress + ", success=" + this.success + ", isRunning=" + this.isRunning + ", isDelete=" + this.isDelete + ", error=" + this.error + ")";
        }
    }

    public WatchFaceInstallViewModel(@NotNull WatchFaceRepository watchFaceRepository) {
        Intrinsics.checkNotNullParameter(watchFaceRepository, "watchFaceRepository");
        this.watchFaceRepository = watchFaceRepository;
        this._marketUI = new MutableLiveData();
        this.callback = new Callback();
        this._progressValue = new MutableLiveData();
        this.watchFaceDao = QcDatabase.INSTANCE.getDatabase(QCApplication.INSTANCE.getCONTEXT()).qcWatchFaceDao();
        this._fileDownloadSuccess = new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void downloadWatchFaceNotExists$lambda$0(WatchFaceInstallViewModel this$0, long j, long j2) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0._fileDownloadSuccess.postValue(new ListenerBean(false, "", (int) ((j * ((long) 100)) / j2)));
    }

    public final void cleanWatchFaceCallback() {
        FileHandle.getInstance().clearCallback();
    }

    public final void downloadWatchFaceNotExists(@NotNull MarketWatchFaceBean item) {
        Intrinsics.checkNotNullParameter(item, "item");
        FileUtils fileUtils = FileUtils.a;
        final File watchFaceDirFile = fileUtils.getWatchFaceDirFile();
        final String name = item.getWatchFace().getName();
        if (fileUtils.fileExists(watchFaceDirFile.getAbsolutePath() + "/" + name)) {
            fileUtils.deleteFile(watchFaceDirFile.getAbsolutePath() + "/" + name);
        }
        AndroidNetworking.download(item.getWatchFace().getBinUrl(), watchFaceDirFile.toString(), "temp_" + name).setTag((Object) name).setPriority(Priority.MEDIUM).build().setDownloadProgressListener(new DownloadProgressListener() { // from class: com.realsil.sdk.bbpro.l8.d
            @Override // com.androidnetworking.interfaces.DownloadProgressListener
            public final void onProgress(long j, long j2) {
                WatchFaceInstallViewModel.downloadWatchFaceNotExists$lambda$0(this.a, j, j2);
            }
        }).startDownload(new DownloadListener() { // from class: com.qcwireless.smart.ui.plate.market.WatchFaceInstallViewModel.downloadWatchFaceNotExists.2
            @Override // com.androidnetworking.interfaces.DownloadListener
            public void onDownloadComplete() {
                XLog.i("temp_" + name);
                final String str = name;
                final WatchFaceInstallViewModel watchFaceInstallViewModel = this;
                final File file = watchFaceDirFile;
                ThreadExtKt.ktxRunOnBgSingle(this, new Function1<AnonymousClass2, Unit>() { // from class: com.qcwireless.smart.ui.plate.market.WatchFaceInstallViewModel$downloadWatchFaceNotExists$2$onDownloadComplete$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(WatchFaceInstallViewModel.AnonymousClass2 anonymousClass2) {
                        invoke2(anonymousClass2);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull WatchFaceInstallViewModel.AnonymousClass2 ktxRunOnBgSingle) {
                        Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                        String strSubstringAfter$default = StringsKt.substringAfter$default(str, "temp_", (String) null, 2, (Object) null);
                        com.blankj.utilcode.util.FileUtils.rename(FileUtils.a.getWatchFaceDirFile().getAbsolutePath() + "/temp_" + str, strSubstringAfter$default);
                        WatchFace watchFaceQueryWatchFaceByName = watchFaceInstallViewModel.watchFaceDao.queryWatchFaceByName(strSubstringAfter$default, UserConfig.INSTANCE.getInstance().getHwVersion());
                        if (watchFaceQueryWatchFaceByName != null) {
                            watchFaceQueryWatchFaceByName.setLocalBinUrl(file.getAbsolutePath() + "/" + strSubstringAfter$default);
                            watchFaceInstallViewModel.watchFaceDao.insert(watchFaceQueryWatchFaceByName);
                            watchFaceInstallViewModel._fileDownloadSuccess.postValue(new ListenerBean(true, strSubstringAfter$default, 100));
                        }
                    }
                });
            }

            @Override // com.androidnetworking.interfaces.DownloadListener
            public void onError(@Nullable ANError anError) {
                this._fileDownloadSuccess.postValue(new ListenerBean(false, StringsKt.substringAfter$default(name, "temp_", (String) null, 2, (Object) null), -1));
            }
        });
    }

    public final void execWatchFaceToDevice(@NotNull String name, @NotNull String binPath) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(binPath, "binPath");
        FileHandle.getInstance().setCurrFileType(1);
        FileHandle.getInstance().removeCallback(this.callback);
        FileHandle.getInstance().registerCallback(this.callback);
        FileHandle.getInstance().initRegister();
        if (FileHandle.getInstance().executeFilePrepare(binPath)) {
            FileHandle.getInstance().executeFileInit(name, 54);
        } else {
            this._progressValue.postValue(new ProgressUI(100, false, false, false, true));
        }
    }

    @NotNull
    public final LiveData<ListenerBean> getFileDownloadSuccess() {
        return this._fileDownloadSuccess;
    }

    @NotNull
    public final LiveData<WatchFace> getMarketUI() {
        return this._marketUI;
    }

    @NotNull
    public final LiveData<ProgressUI> getProgressValue() {
        return this._progressValue;
    }

    public final void queryByName(@NotNull final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<WatchFaceInstallViewModel, Unit>() { // from class: com.qcwireless.smart.ui.plate.market.WatchFaceInstallViewModel.queryByName.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(WatchFaceInstallViewModel watchFaceInstallViewModel) {
                invoke2(watchFaceInstallViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull WatchFaceInstallViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle._marketUI.postValue(ktxRunOnBgSingle.watchFaceRepository.queryByName(name));
            }
        });
    }
}
