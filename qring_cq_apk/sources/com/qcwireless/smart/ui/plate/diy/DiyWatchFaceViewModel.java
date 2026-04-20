package com.qcwireless.smart.ui.plate.diy;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.blankj.utilcode.util.ToastUtils;
import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.LargeDataHandler;
import com.oudmon.ble.base.communication.bigData.CustomWatchFaceEntity;
import com.oudmon.ble.base.communication.file.FileHandle;
import com.oudmon.ble.base.communication.file.SimpleCallback;
import com.oudmon.ble.base.communication.req.DisplayTimeReq;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.DisplayTimeRsp;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.bean.response.device.CustomDialResp;
import com.qcwireless.smart.ui.base.repository.entity.CustomFaceEntity;
import com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository;
import com.qcwireless.smart.ui.base.repository.watchface.WatchFaceState;
import com.qcwireless.smart.ui.plate.bean.DiyWatchFaceSettingBean;
import com.qcwireless.smart.ui.plate.bean.WatchFaceTag;
import com.qcwireless.smart.ui.plate.diy.DiyWatchFaceViewModel;
import com.qcwireless.smart.ui.plate.util.ImageUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0002XYB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010!\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b!\u0010 J\u001d\u0010\"\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u0006¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b'\u0010 J\r\u0010(\u001a\u00020\u0010¢\u0006\u0004\b(\u0010)J\u001d\u0010+\u001a\u00020\u00102\u0006\u0010*\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b+\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00100\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\b.\u0010/R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u001d018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001a\u00107\u001a\b\u0012\u0004\u0012\u000205018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00103R \u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020908018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00103R\u001d\u0010B\u001a\b\u0012\u0004\u0012\u00020=0<8\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u001d\u0010E\u001a\b\u0012\u0004\u0012\u00020=0<8\u0006¢\u0006\f\n\u0004\bC\u0010?\u001a\u0004\bD\u0010AR\u0018\u0010I\u001a\u00060FR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\"\u0010O\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010\u001cR\u0017\u0010S\u001a\b\u0012\u0004\u0012\u00020\u001d0P8F¢\u0006\u0006\u001a\u0004\bQ\u0010RR\u0017\u0010U\u001a\b\u0012\u0004\u0012\u0002050P8F¢\u0006\u0006\u001a\u0004\bT\u0010RR\u001d\u0010W\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000209080P8F¢\u0006\u0006\u001a\u0004\bV\u0010R¨\u0006Z"}, d2 = {"Lcom/qcwireless/smart/ui/plate/diy/DiyWatchFaceViewModel;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "Lcom/qcwireless/smart/ui/base/repository/watchface/WatchFaceRepository;", "watchFaceRepository", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/watchface/WatchFaceRepository;)V", "Landroid/graphics/Bitmap;", "sourceImg", "", ToastUtils.MODE.LIGHT, "corner", "makeRectWithCornerAndLight", "(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "", "hwVersion", "width", "", "customDeviceWatchFace", "(Ljava/lang/String;I)V", "", "imageArray", "customToDevice", "([B)V", "type", "total", "initNeedle", "(II)V", "initData", "(I)V", "Lcom/qcwireless/smart/ui/plate/bean/DiyWatchFaceSettingBean;", "watchFaceSettingBean", "saveImageAndSendToDevice", "(Lcom/qcwireless/smart/ui/plate/bean/DiyWatchFaceSettingBean;)V", "saveLightAndDataType", "makeRoundAndLight", "(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;", "bitmap", "makeRoundCorner", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "saveSetting", "customizePicFromLocal", "()V", "mac", "queryDiySetting", "a", "Lcom/qcwireless/smart/ui/base/repository/watchface/WatchFaceRepository;", "b", "Ljava/lang/String;", "FILE_NAME", "Landroidx/lifecycle/MutableLiveData;", "c", "Landroidx/lifecycle/MutableLiveData;", "_uiState", "Lcom/qcwireless/smart/ui/plate/diy/DiyWatchFaceViewModel$ProgressUI;", "d", "_uiProgressState", "", "Lcom/qcwireless/smart/ui/base/repository/entity/CustomFaceEntity;", "e", "_localPics", "", "Lcom/qcwireless/smart/ui/plate/bean/WatchFaceTag;", "f", "Ljava/util/List;", "getTagList", "()Ljava/util/List;", "tagList", "g", "getNeedleList", "needleList", "Lcom/qcwireless/smart/ui/plate/diy/DiyWatchFaceViewModel$Callback;", "h", "Lcom/qcwireless/smart/ui/plate/diy/DiyWatchFaceViewModel$Callback;", "callback", "i", "I", "getZoom", "()I", "setZoom", "zoom", "Landroidx/lifecycle/LiveData;", "getUiState", "()Landroidx/lifecycle/LiveData;", "uiState", "getUiProgressState", "uiProgressState", "getLocalPics", "localPics", "Callback", "ProgressUI", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DiyWatchFaceViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final WatchFaceRepository watchFaceRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String FILE_NAME;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final MutableLiveData _uiState;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final MutableLiveData _uiProgressState;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final MutableLiveData _localPics;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final List tagList;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final List needleList;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final Callback callback;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public int zoom;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/qcwireless/smart/ui/plate/diy/DiyWatchFaceViewModel$Callback;", "Lcom/oudmon/ble/base/communication/file/SimpleCallback;", "(Lcom/qcwireless/smart/ui/plate/diy/DiyWatchFaceViewModel;)V", "onComplete", "", "onProgress", "percent", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class Callback extends SimpleCallback {
        public Callback() {
        }

        @Override // com.oudmon.ble.base.communication.file.SimpleCallback, com.oudmon.ble.base.communication.file.ICallback
        public void onComplete() {
            if (FileHandle.getInstance().getCurrFileType() == 2) {
                DiyWatchFaceViewModel.this._uiProgressState.postValue(new ProgressUI(100, true));
                QCApplication.INSTANCE.getGetInstance().setUpdating(0);
            }
        }

        @Override // com.oudmon.ble.base.communication.file.SimpleCallback, com.oudmon.ble.base.communication.file.ICallback
        public void onProgress(int percent) {
            if (FileHandle.getInstance().getCurrFileType() == 2) {
                DiyWatchFaceViewModel.this._uiProgressState.postValue(new ProgressUI(percent, false));
                QCApplication.INSTANCE.getGetInstance().setUpdating(3);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\tJ\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\t\"\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/qcwireless/smart/ui/plate/diy/DiyWatchFaceViewModel$ProgressUI;", "", "", "progress", "", "success", "<init>", "(IZ)V", "component1", "()I", "component2", "()Z", "copy", "(IZ)Lcom/qcwireless/smart/ui/plate/diy/DiyWatchFaceViewModel$ProgressUI;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getProgress", "setProgress", "(I)V", "b", "Z", "getSuccess", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class ProgressUI {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public int progress;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean success;

        public ProgressUI(int i, boolean z) {
            this.progress = i;
            this.success = z;
        }

        public static /* synthetic */ ProgressUI copy$default(ProgressUI progressUI, int i, boolean z, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = progressUI.progress;
            }
            if ((i2 & 2) != 0) {
                z = progressUI.success;
            }
            return progressUI.copy(i, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getProgress() {
            return this.progress;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getSuccess() {
            return this.success;
        }

        @NotNull
        public final ProgressUI copy(int progress, boolean success) {
            return new ProgressUI(progress, success);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProgressUI)) {
                return false;
            }
            ProgressUI progressUI = (ProgressUI) other;
            return this.progress == progressUI.progress && this.success == progressUI.success;
        }

        public final int getProgress() {
            return this.progress;
        }

        public final boolean getSuccess() {
            return this.success;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v3 */
        public int hashCode() {
            int iHashCode = Integer.hashCode(this.progress) * 31;
            boolean z = this.success;
            ?? r1 = z;
            if (z) {
                r1 = 1;
            }
            return iHashCode + r1;
        }

        public final void setProgress(int i) {
            this.progress = i;
        }

        @NotNull
        public String toString() {
            return "ProgressUI(progress=" + this.progress + ", success=" + this.success + ")";
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.plate.diy.DiyWatchFaceViewModel$customDeviceWatchFace$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.plate.diy.DiyWatchFaceViewModel$customDeviceWatchFace$1", f = "DiyWatchFaceViewModel.kt", i = {}, l = {368, 368}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $hwVersion;
        final /* synthetic */ int $width;
        int I$0;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, int i, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$hwVersion = str;
            this.$width = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return DiyWatchFaceViewModel.this.new AnonymousClass1(this.$hwVersion, this.$width, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            final DiyWatchFaceViewModel diyWatchFaceViewModel;
            final int i;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                WatchFaceRepository watchFaceRepository = DiyWatchFaceViewModel.this.watchFaceRepository;
                String str = this.$hwVersion;
                DiyWatchFaceViewModel diyWatchFaceViewModel2 = DiyWatchFaceViewModel.this;
                int i3 = this.$width;
                this.L$0 = diyWatchFaceViewModel2;
                this.I$0 = i3;
                this.label = 1;
                obj = watchFaceRepository.getCustomWatchFaceParams(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                diyWatchFaceViewModel = diyWatchFaceViewModel2;
                i = i3;
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.a;
                }
                i = this.I$0;
                diyWatchFaceViewModel = (DiyWatchFaceViewModel) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.plate.diy.DiyWatchFaceViewModel$customDeviceWatchFace$1$1$1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((WatchFaceState<CustomDialResp>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull WatchFaceState<CustomDialResp> watchFaceState, @NotNull Continuation<? super Unit> continuation) {
                    DiyWatchFaceSettingBean diyWatchFaceSettingBean;
                    if (watchFaceState.isSuccess() != null) {
                        CustomDialResp customDialRespIsSuccess = watchFaceState.isSuccess();
                        DiyWatchFaceSettingBean diyWatchFaceSettingBean2 = new DiyWatchFaceSettingBean(0, 0, 0, 0, 0, 0, null, null, null, 0, 0, null, null, 0, 0, 0, 0, null, null, 0, 0, 0, 0, null, null, 0, 0, 0, 0, null, null, null, null, 0, 0, 0, 0, null, null, 0, -1, 255, null);
                        diyWatchFaceViewModel.setZoom((customDialRespIsSuccess.getWidth() < 360 || i > 720) ? 2 : 1);
                        if (diyWatchFaceViewModel.getZoom() == 1) {
                            diyWatchFaceSettingBean = diyWatchFaceSettingBean2;
                            diyWatchFaceSettingBean.setRadius(customDialRespIsSuccess.getRadius());
                        } else {
                            diyWatchFaceSettingBean = diyWatchFaceSettingBean2;
                            if (diyWatchFaceViewModel.getZoom() == 2) {
                                diyWatchFaceSettingBean.setRadius(customDialRespIsSuccess.getRadius() * 2);
                            }
                        }
                        diyWatchFaceSettingBean.setRoom(diyWatchFaceViewModel.getZoom());
                        List<CustomDialResp.ElementUI> elements = customDialRespIsSuccess.getElements();
                        if (elements != null) {
                            diyWatchFaceViewModel.watchFaceRepository.downloadCustomImage(watchFaceState.isSuccess().getBgImage(), elements, customDialRespIsSuccess.getWidth(), customDialRespIsSuccess.getHeight());
                            DiyWatchFaceViewModel diyWatchFaceViewModel3 = diyWatchFaceViewModel;
                            for (CustomDialResp.ElementUI elementUI : elements) {
                                int type = elementUI.getType();
                                if (type == 1) {
                                    diyWatchFaceSettingBean.setHourLeft(elementUI.getX() * diyWatchFaceViewModel3.getZoom());
                                    diyWatchFaceSettingBean.setHourTop(elementUI.getY() * diyWatchFaceViewModel3.getZoom());
                                    diyWatchFaceSettingBean.setHourImageUrl(elementUI.getImageUrl());
                                    diyWatchFaceSettingBean.setHourWidth(elementUI.getW());
                                    diyWatchFaceSettingBean.setHourHeight(elementUI.getH());
                                } else if (type == 2) {
                                    diyWatchFaceSettingBean.setBatteryLeft(elementUI.getX() * diyWatchFaceViewModel3.getZoom());
                                    diyWatchFaceSettingBean.setBatteryTop(elementUI.getY() * diyWatchFaceViewModel3.getZoom());
                                    diyWatchFaceSettingBean.setBatteryImageUrl(elementUI.getImageUrl());
                                    diyWatchFaceSettingBean.setBatteryWidth(elementUI.getW());
                                    diyWatchFaceSettingBean.setBatteryHeight(elementUI.getH());
                                } else if (type == 3) {
                                    diyWatchFaceSettingBean.setDataLeft(elementUI.getX() * diyWatchFaceViewModel3.getZoom());
                                    diyWatchFaceSettingBean.setDataTop(elementUI.getY() * diyWatchFaceViewModel3.getZoom());
                                    diyWatchFaceSettingBean.setDataImageUrl(elementUI.getImageUrl());
                                    diyWatchFaceSettingBean.setStepIconUrl(elementUI.getImageUrl());
                                    diyWatchFaceSettingBean.setDataWidth(elementUI.getW());
                                    diyWatchFaceSettingBean.setDataHeight(elementUI.getH());
                                } else if (type != 401) {
                                    switch (type) {
                                        case 301:
                                            diyWatchFaceSettingBean.setCalorieIconUrl(elementUI.getImageUrl());
                                            break;
                                        case 302:
                                            diyWatchFaceSettingBean.setWeatherIconUrl(elementUI.getImageUrl());
                                            break;
                                        case 303:
                                            diyWatchFaceSettingBean.setHeartIconUrl(elementUI.getImageUrl());
                                            break;
                                    }
                                } else {
                                    diyWatchFaceSettingBean.setNeedleBg(elementUI.getImageUrl());
                                }
                            }
                        }
                        diyWatchFaceSettingBean.setWatchScreenType(customDialRespIsSuccess.getDisplay());
                        diyWatchFaceSettingBean.setWatchWidth(customDialRespIsSuccess.getWidth() * diyWatchFaceViewModel.getZoom());
                        diyWatchFaceSettingBean.setWatchHeight(customDialRespIsSuccess.getHeight() * diyWatchFaceViewModel.getZoom());
                        diyWatchFaceSettingBean.setImageUrl(customDialRespIsSuccess.getBgImage());
                        diyWatchFaceViewModel._uiState.postValue(diyWatchFaceSettingBean);
                    }
                    return Unit.a;
                }
            };
            this.L$0 = null;
            this.label = 2;
            if (((Flow) obj).collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.plate.diy.DiyWatchFaceViewModel$customizePicFromLocal$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.plate.diy.DiyWatchFaceViewModel$customizePicFromLocal$1", f = "DiyWatchFaceViewModel.kt", i = {}, l = {443, 444}, m = "invokeSuspend", n = {}, s = {})
    public static final class C10801 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C10801(Continuation<? super C10801> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return DiyWatchFaceViewModel.this.new C10801(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                WatchFaceRepository watchFaceRepository = DiyWatchFaceViewModel.this.watchFaceRepository;
                String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                this.label = 1;
                obj = watchFaceRepository.getCustomizeParamsFromLocal(deviceAddressNoClear, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.a;
                }
                ResultKt.throwOnFailure(obj);
            }
            final DiyWatchFaceViewModel diyWatchFaceViewModel = DiyWatchFaceViewModel.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.plate.diy.DiyWatchFaceViewModel.customizePicFromLocal.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((List<CustomFaceEntity>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@Nullable List<CustomFaceEntity> list, @NotNull Continuation<? super Unit> continuation) {
                    diyWatchFaceViewModel._localPics.postValue(list);
                    return Unit.a;
                }
            };
            this.label = 2;
            if (((Flow) obj).collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C10801) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.plate.diy.DiyWatchFaceViewModel$queryDiySetting$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.plate.diy.DiyWatchFaceViewModel$queryDiySetting$1", f = "DiyWatchFaceViewModel.kt", i = {}, l = {484, 484}, m = "invokeSuspend", n = {}, s = {})
    public static final class C10811 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mac;
        final /* synthetic */ int $width;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10811(String str, int i, Continuation<? super C10811> continuation) {
            super(2, continuation);
            this.$mac = str;
            this.$width = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return DiyWatchFaceViewModel.this.new C10811(this.$mac, this.$width, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FileHandle.getInstance().registerCallback(DiyWatchFaceViewModel.this.callback);
                WatchFaceRepository watchFaceRepository = DiyWatchFaceViewModel.this.watchFaceRepository;
                String str = this.$mac;
                this.label = 1;
                obj = watchFaceRepository.getWatchFaceSetting(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.a;
                }
                ResultKt.throwOnFailure(obj);
            }
            final DiyWatchFaceViewModel diyWatchFaceViewModel = DiyWatchFaceViewModel.this;
            final int i2 = this.$width;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.plate.diy.DiyWatchFaceViewModel.queryDiySetting.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((DiyWatchFaceSettingBean) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@Nullable DiyWatchFaceSettingBean diyWatchFaceSettingBean, @NotNull Continuation<? super Unit> continuation) {
                    if (diyWatchFaceSettingBean != null) {
                        if (TextUtils.isEmpty(diyWatchFaceSettingBean.getHourImageUrl()) || diyWatchFaceSettingBean.getHourWidth() == 0 || diyWatchFaceSettingBean.getRadius() == -1 || !QCApplication.INSTANCE.getGetInstance().getPingHwServer()) {
                            diyWatchFaceViewModel.customDeviceWatchFace(UserConfig.INSTANCE.getInstance().getHwVersion(), i2);
                        } else {
                            diyWatchFaceViewModel._uiState.postValue(diyWatchFaceSettingBean);
                        }
                    }
                    return Unit.a;
                }
            };
            this.label = 2;
            if (((Flow) obj).collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C10811) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    public DiyWatchFaceViewModel(@NotNull WatchFaceRepository watchFaceRepository) {
        Intrinsics.checkNotNullParameter(watchFaceRepository, "watchFaceRepository");
        this.watchFaceRepository = watchFaceRepository;
        this.FILE_NAME = "time2_bg_img.ui";
        this._uiState = new MutableLiveData();
        this._uiProgressState = new MutableLiveData();
        this._localPics = new MutableLiveData();
        this.tagList = new ArrayList();
        this.needleList = new ArrayList();
        this.callback = new Callback();
        this.zoom = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void customDeviceWatchFace(String hwVersion, int width) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new AnonymousClass1(hwVersion, width, null), 3, null);
    }

    private final void customToDevice(byte[] imageArray) {
        FileHandle.getInstance().registerCallback(this.callback);
        FileHandle.getInstance().setCurrFileType(2);
        if (FileHandle.getInstance().checkData(imageArray)) {
            FileHandle.getInstance().cmdFileInit(this.FILE_NAME);
        }
    }

    private final Bitmap makeRectWithCornerAndLight(Bitmap sourceImg, int light, int corner) {
        int width = sourceImg.getWidth() * sourceImg.getHeight();
        int[] iArr = new int[width];
        sourceImg.getPixels(iArr, 0, sourceImg.getWidth(), 0, 0, sourceImg.getWidth(), sourceImg.getHeight());
        for (int i = 0; i < width; i++) {
            int i2 = iArr[i];
            iArr[i] = (i2 & (-16777216)) | (((i2 & 255) * light) / 100) | (((((i2 >> 8) & 255) * light) / 100) << 8) | (((((i2 >> 16) & 255) * light) / 100) << 16);
        }
        int width2 = sourceImg.getWidth();
        int height = sourceImg.getHeight();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr, width2, height, config);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        int width3 = bitmapCreateBitmap.getWidth();
        int height2 = bitmapCreateBitmap.getHeight();
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(width3, height2, config);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap2, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap2);
        Paint paint = new Paint();
        Rect rect = new Rect(0, 0, width3, height2);
        RectF rectF = new RectF(rect);
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        float f = corner;
        canvas.drawRoundRect(rectF, f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmapCreateBitmap, rect, rect, paint);
        return bitmapCreateBitmap2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void saveLightAndDataType$lambda$0(DisplayTimeRsp displayTimeRsp) {
    }

    public final void customizePicFromLocal() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C10801(null), 3, null);
    }

    @NotNull
    public final LiveData<List<CustomFaceEntity>> getLocalPics() {
        return this._localPics;
    }

    @NotNull
    public final List<WatchFaceTag> getNeedleList() {
        return this.needleList;
    }

    @NotNull
    public final List<WatchFaceTag> getTagList() {
        return this.tagList;
    }

    @NotNull
    public final LiveData<ProgressUI> getUiProgressState() {
        return this._uiProgressState;
    }

    @NotNull
    public final LiveData<DiyWatchFaceSettingBean> getUiState() {
        return this._uiState;
    }

    public final int getZoom() {
        return this.zoom;
    }

    public final void initData(int type) {
        this.tagList.clear();
        if (type == 1) {
            this.tagList.add(new WatchFaceTag(GlobalKt.getString(R.string.qc_text_131), true));
            this.tagList.add(new WatchFaceTag(GlobalKt.getString(R.string.qc_text_171), false));
            this.tagList.add(new WatchFaceTag(GlobalKt.getString(R.string.qc_text_17), false));
            this.tagList.add(new WatchFaceTag(GlobalKt.getString(R.string.qc_text_85), false));
            return;
        }
        if (type == 2) {
            this.tagList.add(new WatchFaceTag(GlobalKt.getString(R.string.qc_text_131), false));
            this.tagList.add(new WatchFaceTag(GlobalKt.getString(R.string.qc_text_171), true));
            this.tagList.add(new WatchFaceTag(GlobalKt.getString(R.string.qc_text_17), false));
            this.tagList.add(new WatchFaceTag(GlobalKt.getString(R.string.qc_text_85), false));
            return;
        }
        if (type == 3) {
            this.tagList.add(new WatchFaceTag(GlobalKt.getString(R.string.qc_text_131), false));
            this.tagList.add(new WatchFaceTag(GlobalKt.getString(R.string.qc_text_171), false));
            this.tagList.add(new WatchFaceTag(GlobalKt.getString(R.string.qc_text_17), true));
            this.tagList.add(new WatchFaceTag(GlobalKt.getString(R.string.qc_text_85), false));
            return;
        }
        if (type != 4) {
            this.tagList.add(new WatchFaceTag(GlobalKt.getString(R.string.qc_text_131), false));
            this.tagList.add(new WatchFaceTag(GlobalKt.getString(R.string.qc_text_171), false));
            this.tagList.add(new WatchFaceTag(GlobalKt.getString(R.string.qc_text_17), false));
            this.tagList.add(new WatchFaceTag(GlobalKt.getString(R.string.qc_text_85), false));
            return;
        }
        this.tagList.add(new WatchFaceTag(GlobalKt.getString(R.string.qc_text_131), false));
        this.tagList.add(new WatchFaceTag(GlobalKt.getString(R.string.qc_text_171), false));
        this.tagList.add(new WatchFaceTag(GlobalKt.getString(R.string.qc_text_17), false));
        this.tagList.add(new WatchFaceTag(GlobalKt.getString(R.string.qc_text_85), true));
    }

    public final void initNeedle(int type, int total) {
        this.needleList.clear();
        if (total == 1) {
            if (type == 1) {
                this.needleList.add(new WatchFaceTag(GlobalKt.getString(R.string.qc_text_4512), true));
                return;
            } else {
                this.needleList.add(new WatchFaceTag(GlobalKt.getString(R.string.qc_text_4512), false));
                return;
            }
        }
        if (1 > total) {
            return;
        }
        int i = 1;
        while (true) {
            if (type == 1) {
                this.needleList.add(new WatchFaceTag(GlobalKt.getString(R.string.qc_text_4512), true));
            } else {
                this.needleList.add(new WatchFaceTag(GlobalKt.getString(R.string.qc_text_4512), false));
                if (type == i) {
                    List list = this.needleList;
                    StringCompanionObject stringCompanionObject = StringCompanionObject.a;
                    String str = String.format(GlobalKt.getString(R.string.qc_text_4511), Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    list.add(new WatchFaceTag(str, true));
                } else {
                    List list2 = this.needleList;
                    StringCompanionObject stringCompanionObject2 = StringCompanionObject.a;
                    String str2 = String.format(GlobalKt.getString(R.string.qc_text_4511), Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    list2.add(new WatchFaceTag(str2, false));
                }
            }
            if (i == total) {
                return;
            } else {
                i++;
            }
        }
    }

    @NotNull
    public final Bitmap makeRoundAndLight(@NotNull Bitmap sourceImg, int light) {
        int i;
        int i2;
        int i3;
        float f;
        int i4;
        Intrinsics.checkNotNullParameter(sourceImg, "sourceImg");
        int width = sourceImg.getWidth() * sourceImg.getHeight();
        int[] iArr = new int[width];
        sourceImg.getPixels(iArr, 0, sourceImg.getWidth(), 0, 0, sourceImg.getWidth(), sourceImg.getHeight());
        for (int i5 = 0; i5 < width; i5++) {
            int i6 = iArr[i5];
            iArr[i5] = (i6 & (-16777216)) | (((i6 & 255) * light) / 100) | (((((i6 >> 8) & 255) * light) / 100) << 8) | (((((i6 >> 16) & 255) * light) / 100) << 16);
        }
        int width2 = sourceImg.getWidth();
        int height = sourceImg.getHeight();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr, width2, height, config);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        int width3 = bitmapCreateBitmap.getWidth();
        int height2 = bitmapCreateBitmap.getHeight();
        float f2 = height2 / 2;
        if (width3 > height2) {
            i = (width3 - height2) / 2;
            i3 = height2;
            i2 = i + height2;
            f = f2;
            i4 = 0;
        } else if (height2 > width3) {
            i4 = (height2 - width3) / 2;
            f = width3 / 2;
            i2 = width3;
            i3 = i4 + width3;
            i = 0;
        } else {
            i = 0;
            i2 = width3;
            i3 = height2;
            f = f2;
            i4 = 0;
        }
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(width3, height2, config);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap2, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap2);
        Paint paint = new Paint();
        Rect rect = new Rect(i, i4, i2, i3);
        RectF rectF = new RectF(rect);
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        canvas.drawRoundRect(rectF, f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmapCreateBitmap, rect, rect, paint);
        return bitmapCreateBitmap2;
    }

    @NotNull
    public final Bitmap makeRoundCorner(@NotNull Bitmap bitmap) {
        int i;
        int i2;
        float f;
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f2 = height / 2;
        if (width > height) {
            i4 = (width - height) / 2;
            i2 = height;
            i = i4 + height;
            f = f2;
            i3 = 0;
        } else if (height > width) {
            i3 = (height - width) / 2;
            f = width / 2;
            i = width;
            i2 = i3 + width;
            i4 = 0;
        } else {
            i = width;
            i2 = height;
            f = f2;
            i3 = 0;
            i4 = 0;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        Rect rect = new Rect(i4, i3, i, i2);
        RectF rectF = new RectF(rect);
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        canvas.drawRoundRect(rectF, f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        return bitmapCreateBitmap;
    }

    public final void queryDiySetting(@NotNull String mac, int width) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        launchOnUI(new C10811(mac, width, null));
    }

    public final void saveImageAndSendToDevice(@NotNull DiyWatchFaceSettingBean watchFaceSettingBean) {
        Intrinsics.checkNotNullParameter(watchFaceSettingBean, "watchFaceSettingBean");
        saveLightAndDataType(watchFaceSettingBean);
        this.watchFaceRepository.saveWatchFaceSetting(watchFaceSettingBean);
        if (TextUtils.isEmpty(watchFaceSettingBean.getLocalImageUrl())) {
            return;
        }
        Bitmap bitmapScaleBitmap = ImageUtils.scaleBitmap(BitmapFactory.decodeFile(watchFaceSettingBean.getLocalImageUrl()), watchFaceSettingBean.getWatchWidth(), watchFaceSettingBean.getWatchHeight());
        int picLight = watchFaceSettingBean.getPicLight();
        if (picLight >= 90) {
            picLight = 90;
        }
        if (bitmapScaleBitmap != null) {
            byte[] rgb565ByteArray = ImageUtils.getRgb565ByteArray(watchFaceSettingBean.getWatchScreenType() == 2 ? makeRoundAndLight(bitmapScaleBitmap, picLight) : makeRectWithCornerAndLight(bitmapScaleBitmap, picLight, watchFaceSettingBean.getRadius()), watchFaceSettingBean.getWatchWidth() / this.zoom, watchFaceSettingBean.getWatchHeight() / this.zoom);
            Intrinsics.checkNotNullExpressionValue(rgb565ByteArray, "getRgb565ByteArray(...)");
            customToDevice(rgb565ByteArray);
        }
    }

    public final void saveLightAndDataType(@NotNull DiyWatchFaceSettingBean watchFaceSettingBean) {
        Intrinsics.checkNotNullParameter(watchFaceSettingBean, "watchFaceSettingBean");
        this.watchFaceRepository.saveWatchFaceSetting(watchFaceSettingBean);
        CommandHandle.getInstance().executeReqCmd(DisplayTimeReq.getWriteInstance(0, watchFaceSettingBean.getDataType(), 100 - watchFaceSettingBean.getPicLight(), watchFaceSettingBean.getTotalNeedle(), watchFaceSettingBean.getCurrNeed()), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.k8.a
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                DiyWatchFaceViewModel.saveLightAndDataType$lambda$0((DisplayTimeRsp) baseRspCmd);
            }
        });
    }

    public final void saveSetting(@NotNull DiyWatchFaceSettingBean watchFaceSettingBean) {
        Intrinsics.checkNotNullParameter(watchFaceSettingBean, "watchFaceSettingBean");
        CustomWatchFaceEntity customWatchFaceEntity = new CustomWatchFaceEntity();
        ArrayList arrayList = new ArrayList();
        CustomWatchFaceEntity.CustomElement customElement = new CustomWatchFaceEntity.CustomElement();
        customElement.setType(1);
        int hourLeft = watchFaceSettingBean.getHourLeft() / this.zoom;
        int hourTop = watchFaceSettingBean.getHourTop() / this.zoom;
        if (hourLeft < watchFaceSettingBean.getToDevicePx()) {
            hourLeft = watchFaceSettingBean.getToDevicePx();
            watchFaceSettingBean.setHourLeft(this.zoom * hourLeft);
        }
        if (hourTop < watchFaceSettingBean.getToDevicePx()) {
            hourTop = watchFaceSettingBean.getToDevicePx();
            watchFaceSettingBean.setHourTop(this.zoom * hourTop);
        }
        customElement.setX(hourLeft);
        customElement.setY(hourTop);
        customElement.setR(Color.red(watchFaceSettingBean.getTextColor()));
        customElement.setG(Color.green(watchFaceSettingBean.getTextColor()));
        customElement.setB(Color.blue(watchFaceSettingBean.getTextColor()));
        arrayList.add(customElement);
        CustomWatchFaceEntity.CustomElement customElement2 = new CustomWatchFaceEntity.CustomElement();
        customElement2.setType(2);
        int batteryLeft = watchFaceSettingBean.getBatteryLeft() / this.zoom;
        int batteryTop = watchFaceSettingBean.getBatteryTop() / this.zoom;
        if (batteryLeft < watchFaceSettingBean.getToDevicePx()) {
            batteryLeft = watchFaceSettingBean.getToDevicePx();
            watchFaceSettingBean.setBatteryLeft(this.zoom * batteryLeft);
        }
        if (batteryTop < watchFaceSettingBean.getToDevicePx()) {
            batteryTop = watchFaceSettingBean.getToDevicePx();
            watchFaceSettingBean.setBatteryHeight(this.zoom * batteryTop);
        }
        customElement2.setX(batteryLeft);
        customElement2.setY(batteryTop);
        customElement2.setR(Color.red(watchFaceSettingBean.getTextColor()));
        customElement2.setG(Color.green(watchFaceSettingBean.getTextColor()));
        customElement2.setB(Color.blue(watchFaceSettingBean.getTextColor()));
        arrayList.add(customElement2);
        CustomWatchFaceEntity.CustomElement customElement3 = new CustomWatchFaceEntity.CustomElement();
        customElement3.setType(3);
        int dataLeft = watchFaceSettingBean.getDataLeft() / this.zoom;
        int dataTop = watchFaceSettingBean.getDataTop() / this.zoom;
        if (dataLeft < watchFaceSettingBean.getToDevicePx()) {
            dataLeft = watchFaceSettingBean.getToDevicePx();
            watchFaceSettingBean.setDataLeft(this.zoom * dataLeft);
        }
        if (dataTop < watchFaceSettingBean.getToDevicePx()) {
            dataTop = watchFaceSettingBean.getToDevicePx();
            watchFaceSettingBean.setDataHeight(this.zoom * dataTop);
        }
        customElement3.setX(dataLeft);
        customElement3.setY(dataTop);
        customElement3.setR(Color.red(watchFaceSettingBean.getTextColor()));
        customElement3.setG(Color.green(watchFaceSettingBean.getTextColor()));
        customElement3.setB(Color.blue(watchFaceSettingBean.getTextColor()));
        arrayList.add(customElement3);
        customWatchFaceEntity.setData(arrayList);
        LargeDataHandler.getInstance().writeCustomWatch(customWatchFaceEntity);
        XLog.i(watchFaceSettingBean);
        this.watchFaceRepository.saveWatchFaceSetting(watchFaceSettingBean);
    }

    public final void setZoom(int i) {
        this.zoom = i;
    }
}
