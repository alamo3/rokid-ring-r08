package com.qcwireless.smart.ui.mine.ucenter;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.elvishew.xlog.XLog;
import com.google.android.gms.common.internal.ImagesContract;
import com.liulishuo.okdownload.DownloadTask;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.LargeDataHandler;
import com.oudmon.ble.base.communication.req.TimeFormatReq;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.TimeFormatRsp;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.bean.ListDataBean;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.FileUtils;
import com.qcwireless.smart.base.utils.MoshiUtilsKt;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.bean.device.DevicePictureBean;
import com.qcwireless.smart.ui.base.bean.device.DeviceSetting;
import com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository;
import com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity;
import com.qcwireless.smart.ui.base.repository.entity.UserEntity;
import com.qcwireless.smart.ui.base.repository.mine.NetState;
import com.qcwireless.smart.ui.base.repository.mine.UserProfileRepository;
import com.qcwireless.smart.ui.mine.ucenter.UserProfileViewModel;
import java.io.File;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010!\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0003\u007f\u0080\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u000f¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u001bJ\u001d\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\b¢\u0006\u0004\b#\u0010\u0011J\r\u0010$\u001a\u00020\u000f¢\u0006\u0004\b$\u0010\u0019J\r\u0010%\u001a\u00020\u000f¢\u0006\u0004\b%\u0010\u0019J-\u0010*\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u00122\u0006\u0010'\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\u0012¢\u0006\u0004\b*\u0010+J\u0015\u0010.\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/J\u0015\u00100\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b0\u0010/J\u0015\u00103\u001a\u00020\u000f2\u0006\u00102\u001a\u000201¢\u0006\u0004\b3\u00104JG\u0010*\u001a\u00020\u000f2\u0006\u00105\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\u00122\u0006\u0010'\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\u00122\b\b\u0002\u00106\u001a\u00020\u00122\u0006\u00107\u001a\u00020\u0012¢\u0006\u0004\b*\u00108J\u0015\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010?\u001a\u00020\u00128\u0002X\u0082D¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010A\u001a\u00020\u00128\u0002X\u0082D¢\u0006\u0006\n\u0004\b@\u0010>R(\u0010I\u001a\b\u0012\u0004\u0012\u00020\b0B8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR(\u0010M\u001a\b\u0012\u0004\u0012\u00020\b0B8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010D\u001a\u0004\bK\u0010F\"\u0004\bL\u0010HR(\u0010Q\u001a\b\u0012\u0004\u0012\u00020\b0B8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010D\u001a\u0004\bO\u0010F\"\u0004\bP\u0010HR(\u0010U\u001a\b\u0012\u0004\u0012\u00020\b0B8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010D\u001a\u0004\bS\u0010F\"\u0004\bT\u0010HR(\u0010Z\u001a\b\u0012\u0004\u0012\u00020V0B8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010D\u001a\u0004\bX\u0010F\"\u0004\bY\u0010HR\"\u0010`\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010>\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R(\u0010d\u001a\b\u0012\u0004\u0012\u00020V0B8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\ba\u0010D\u001a\u0004\bb\u0010F\"\u0004\bc\u0010HR(\u0010h\u001a\b\u0012\u0004\u0012\u00020V0B8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\be\u0010D\u001a\u0004\bf\u0010F\"\u0004\bg\u0010HR(\u0010l\u001a\b\u0012\u0004\u0012\u00020V0B8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010D\u001a\u0004\bj\u0010F\"\u0004\bk\u0010HR\u001a\u0010q\u001a\b\u0012\u0004\u0012\u00020n0m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010pR\u001a\u0010s\u001a\b\u0012\u0004\u0012\u00020\u00140m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010pR\u001a\u0010v\u001a\b\u0012\u0004\u0012\u00020t0m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010pR\u0017\u0010z\u001a\b\u0012\u0004\u0012\u00020n0w8F¢\u0006\u0006\u001a\u0004\bx\u0010yR\u0017\u0010|\u001a\b\u0012\u0004\u0012\u00020\u00140w8F¢\u0006\u0006\u001a\u0004\b{\u0010yR\u0017\u0010~\u001a\b\u0012\u0004\u0012\u00020t0w8F¢\u0006\u0006\u001a\u0004\b}\u0010y¨\u0006\u0081\u0001"}, d2 = {"Lcom/qcwireless/smart/ui/mine/ucenter/UserProfileViewModel;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "Lcom/qcwireless/smart/ui/base/repository/mine/UserProfileRepository;", "userProfileRepository", "Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;", "deviceSettingRepository", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/mine/UserProfileRepository;Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;)V", "", ImagesContract.URL, "fileName", "Lcom/liulishuo/okdownload/DownloadTask;", "createGlideTask", "(Ljava/lang/String;Ljava/lang/String;)Lcom/liulishuo/okdownload/DownloadTask;", "mac", "", "initData", "(Ljava/lang/String;)V", "", "type", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "setting", "execUnit", "(ILcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;)V", "initDialogData", "()V", "it", "(Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;)V", "saveDeviceSetting", "(Ljava/lang/String;Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;)V", "", "uid", "queryUserByUid", "(J)V", "hardwareVersion", "devicePicture", "queryUserByUidUI", "queryUserByUidUILoginSuccess", "boy", "age", "height", "weight", "execUserInfoToDevice", "(IIII)V", "Lcom/qcwireless/smart/ui/base/repository/entity/UserEntity;", "entity", "saveUserEntity", "(Lcom/qcwireless/smart/ui/base/repository/entity/UserEntity;)V", "updateUserProfile", "Ljava/io/File;", "file", "upPhotoImage", "(Ljava/io/File;)V", "deviceSetting", "heartWearing", "wearingOpen", "(Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;IIIIII)V", "a", "Lcom/qcwireless/smart/ui/base/repository/mine/UserProfileRepository;", "b", "Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;", "c", "I", "minHeightImperial", "d", "maxHeightImperial", "", "e", "Ljava/util/List;", "getIHeightList", "()Ljava/util/List;", "setIHeightList", "(Ljava/util/List;)V", "iHeightList", "f", "getMHeightList", "setMHeightList", "mHeightList", "g", "getMWeightList", "setMWeightList", "mWeightList", "h", "getIWeightList", "setIWeightList", "iWeightList", "Lcom/qcwireless/smart/base/dialog/bean/ListDataBean;", "i", "getGenderList", "setGenderList", "genderList", "j", "getNoLoginId", "()I", "setNoLoginId", "(I)V", "noLoginId", "k", "getWeatherUnitList", "setWeatherUnitList", "weatherUnitList", "l", "getUnitList", "setUnitList", "unitList", "m", "getTimeList", "setTimeList", "timeList", "Landroidx/lifecycle/MutableLiveData;", "Lcom/qcwireless/smart/ui/mine/ucenter/UserProfileViewModel$ProfileUI;", "n", "Landroidx/lifecycle/MutableLiveData;", "_uiState", "o", "_uiDeviceSettingState", "Lcom/qcwireless/smart/ui/mine/ucenter/UserProfileViewModel$DevicePictureUI;", "p", "_picUiState", "Landroidx/lifecycle/LiveData;", "getUiState", "()Landroidx/lifecycle/LiveData;", "uiState", "getUiDeviceSettingState", "uiDeviceSettingState", "getPicUiState", "picUiState", "DevicePictureUI", "ProfileUI", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class UserProfileViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final UserProfileRepository userProfileRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final DeviceSettingRepository deviceSettingRepository;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int minHeightImperial;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final int maxHeightImperial;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public List iHeightList;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public List mHeightList;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public List mWeightList;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public List iWeightList;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public List genderList;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public int noLoginId;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public List weatherUnitList;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public List unitList;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public List timeList;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final MutableLiveData _uiState;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final MutableLiveData _uiDeviceSettingState;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final MutableLiveData _picUiState;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\b¨\u0006\u0019"}, d2 = {"Lcom/qcwireless/smart/ui/mine/ucenter/UserProfileViewModel$DevicePictureUI;", "", "", ImagesContract.URL, "localUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/qcwireless/smart/ui/mine/ucenter/UserProfileViewModel$DevicePictureUI;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getUrl", "b", "getLocalUrl", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class DevicePictureUI {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String url;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String localUrl;

        public DevicePictureUI(@NotNull String url, @NotNull String localUrl) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(localUrl, "localUrl");
            this.url = url;
            this.localUrl = localUrl;
        }

        public static /* synthetic */ DevicePictureUI copy$default(DevicePictureUI devicePictureUI, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = devicePictureUI.url;
            }
            if ((i & 2) != 0) {
                str2 = devicePictureUI.localUrl;
            }
            return devicePictureUI.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLocalUrl() {
            return this.localUrl;
        }

        @NotNull
        public final DevicePictureUI copy(@NotNull String url, @NotNull String localUrl) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(localUrl, "localUrl");
            return new DevicePictureUI(url, localUrl);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DevicePictureUI)) {
                return false;
            }
            DevicePictureUI devicePictureUI = (DevicePictureUI) other;
            return Intrinsics.areEqual(this.url, devicePictureUI.url) && Intrinsics.areEqual(this.localUrl, devicePictureUI.localUrl);
        }

        @NotNull
        public final String getLocalUrl() {
            return this.localUrl;
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return (this.url.hashCode() * 31) + this.localUrl.hashCode();
        }

        @NotNull
        public String toString() {
            return "DevicePictureUI(url=" + this.url + ", localUrl=" + this.localUrl + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0011J\u0010\u0010\u0015\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0011J\u0010\u0010\u0016\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JV\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u000fJ\u0010\u0010\u001b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0011J\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b'\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b)\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b*\u0010$\u001a\u0004\b+\u0010\u0011R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b,\u0010$\u001a\u0004\b-\u0010\u0011R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u0010\u0017¨\u00061"}, d2 = {"Lcom/qcwireless/smart/ui/mine/ucenter/UserProfileViewModel$ProfileUI;", "", "", "nick", "", "gender", "birthday", "height", "weight", "weightLbs", "Lcom/qcwireless/smart/ui/base/repository/entity/UserEntity;", "entity", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIILcom/qcwireless/smart/ui/base/repository/entity/UserEntity;)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "component4", "component5", "component6", "component7", "()Lcom/qcwireless/smart/ui/base/repository/entity/UserEntity;", "copy", "(Ljava/lang/String;ILjava/lang/String;IIILcom/qcwireless/smart/ui/base/repository/entity/UserEntity;)Lcom/qcwireless/smart/ui/mine/ucenter/UserProfileViewModel$ProfileUI;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getNick", "b", "I", "getGender", "c", "getBirthday", "d", "getHeight", "e", "getWeight", "f", "getWeightLbs", "g", "Lcom/qcwireless/smart/ui/base/repository/entity/UserEntity;", "getEntity", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class ProfileUI {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String nick;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final int gender;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String birthday;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final int height;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final int weight;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final int weightLbs;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final UserEntity entity;

        public ProfileUI(@NotNull String nick, int i, @NotNull String birthday, int i2, int i3, int i4, @NotNull UserEntity entity) {
            Intrinsics.checkNotNullParameter(nick, "nick");
            Intrinsics.checkNotNullParameter(birthday, "birthday");
            Intrinsics.checkNotNullParameter(entity, "entity");
            this.nick = nick;
            this.gender = i;
            this.birthday = birthday;
            this.height = i2;
            this.weight = i3;
            this.weightLbs = i4;
            this.entity = entity;
        }

        public static /* synthetic */ ProfileUI copy$default(ProfileUI profileUI, String str, int i, String str2, int i2, int i3, int i4, UserEntity userEntity, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                str = profileUI.nick;
            }
            if ((i5 & 2) != 0) {
                i = profileUI.gender;
            }
            int i6 = i;
            if ((i5 & 4) != 0) {
                str2 = profileUI.birthday;
            }
            String str3 = str2;
            if ((i5 & 8) != 0) {
                i2 = profileUI.height;
            }
            int i7 = i2;
            if ((i5 & 16) != 0) {
                i3 = profileUI.weight;
            }
            int i8 = i3;
            if ((i5 & 32) != 0) {
                i4 = profileUI.weightLbs;
            }
            int i9 = i4;
            if ((i5 & 64) != 0) {
                userEntity = profileUI.entity;
            }
            return profileUI.copy(str, i6, str3, i7, i8, i9, userEntity);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getNick() {
            return this.nick;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getGender() {
            return this.gender;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getBirthday() {
            return this.birthday;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getHeight() {
            return this.height;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getWeight() {
            return this.weight;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getWeightLbs() {
            return this.weightLbs;
        }

        @NotNull
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final UserEntity getEntity() {
            return this.entity;
        }

        @NotNull
        public final ProfileUI copy(@NotNull String nick, int gender, @NotNull String birthday, int height, int weight, int weightLbs, @NotNull UserEntity entity) {
            Intrinsics.checkNotNullParameter(nick, "nick");
            Intrinsics.checkNotNullParameter(birthday, "birthday");
            Intrinsics.checkNotNullParameter(entity, "entity");
            return new ProfileUI(nick, gender, birthday, height, weight, weightLbs, entity);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProfileUI)) {
                return false;
            }
            ProfileUI profileUI = (ProfileUI) other;
            return Intrinsics.areEqual(this.nick, profileUI.nick) && this.gender == profileUI.gender && Intrinsics.areEqual(this.birthday, profileUI.birthday) && this.height == profileUI.height && this.weight == profileUI.weight && this.weightLbs == profileUI.weightLbs && Intrinsics.areEqual(this.entity, profileUI.entity);
        }

        @NotNull
        public final String getBirthday() {
            return this.birthday;
        }

        @NotNull
        public final UserEntity getEntity() {
            return this.entity;
        }

        public final int getGender() {
            return this.gender;
        }

        public final int getHeight() {
            return this.height;
        }

        @NotNull
        public final String getNick() {
            return this.nick;
        }

        public final int getWeight() {
            return this.weight;
        }

        public final int getWeightLbs() {
            return this.weightLbs;
        }

        public int hashCode() {
            return (((((((((((this.nick.hashCode() * 31) + Integer.hashCode(this.gender)) * 31) + this.birthday.hashCode()) * 31) + Integer.hashCode(this.height)) * 31) + Integer.hashCode(this.weight)) * 31) + Integer.hashCode(this.weightLbs)) * 31) + this.entity.hashCode();
        }

        @NotNull
        public String toString() {
            return "ProfileUI(nick=" + this.nick + ", gender=" + this.gender + ", birthday=" + this.birthday + ", height=" + this.height + ", weight=" + this.weight + ", weightLbs=" + this.weightLbs + ", entity=" + this.entity + ")";
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.mine.ucenter.UserProfileViewModel$devicePicture$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.mine.ucenter.UserProfileViewModel$devicePicture$1", f = "UserProfileViewModel.kt", i = {}, l = {218, 219}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $hardwareVersion;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$hardwareVersion = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return UserProfileViewModel.this.new AnonymousClass1(this.$hardwareVersion, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DeviceSettingRepository deviceSettingRepository = UserProfileViewModel.this.deviceSettingRepository;
                String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                this.label = 1;
                obj = deviceSettingRepository.getDevicePictureFromLocal(deviceAddressNoClear, this);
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
            C03461 c03461 = new C03461(UserProfileViewModel.this, this.$hardwareVersion);
            this.label = 2;
            if (((Flow) obj).collect(c03461, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.mine.ucenter.UserProfileViewModel$devicePicture$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/qcwireless/smart/ui/base/bean/device/DevicePictureBean;", "emit", "(Lcom/qcwireless/smart/ui/base/bean/device/DevicePictureBean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        public static final class C03461<T> implements FlowCollector {
            public final /* synthetic */ UserProfileViewModel a;
            public final /* synthetic */ String b;

            public C03461(UserProfileViewModel userProfileViewModel, String str) {
                this.a = userProfileViewModel;
                this.b = str;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @org.jetbrains.annotations.Nullable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object emit(@org.jetbrains.annotations.Nullable com.qcwireless.smart.ui.base.bean.device.DevicePictureBean r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r7) throws java.lang.Throwable {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof com.qcwireless.smart.ui.mine.ucenter.UserProfileViewModel$devicePicture$1$1$emit$1
                    if (r0 == 0) goto L13
                    r0 = r7
                    com.qcwireless.smart.ui.mine.ucenter.UserProfileViewModel$devicePicture$1$1$emit$1 r0 = (com.qcwireless.smart.ui.mine.ucenter.UserProfileViewModel$devicePicture$1$1$emit$1) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.label = r1
                    goto L18
                L13:
                    com.qcwireless.smart.ui.mine.ucenter.UserProfileViewModel$devicePicture$1$1$emit$1 r0 = new com.qcwireless.smart.ui.mine.ucenter.UserProfileViewModel$devicePicture$1$1$emit$1
                    r0.<init>(r5, r7)
                L18:
                    java.lang.Object r7 = r0.result
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.label
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L3c
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L76
                L2c:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L34:
                    java.lang.Object r6 = r0.L$0
                    com.qcwireless.smart.ui.mine.ucenter.UserProfileViewModel$devicePicture$1$1 r6 = (com.qcwireless.smart.ui.mine.ucenter.UserProfileViewModel.AnonymousClass1.C03461) r6
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L5f
                L3c:
                    kotlin.ResultKt.throwOnFailure(r7)
                    if (r6 == 0) goto L8f
                    java.lang.String r7 = r6.getLocalUrl()
                    int r7 = r7.length()
                    if (r7 != 0) goto L79
                    com.qcwireless.smart.ui.mine.ucenter.UserProfileViewModel r6 = r5.a
                    com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository r6 = com.qcwireless.smart.ui.mine.ucenter.UserProfileViewModel.access$getDeviceSettingRepository$p(r6)
                    java.lang.String r7 = r5.b
                    r0.L$0 = r5
                    r0.label = r4
                    java.lang.Object r7 = r6.getDevicePictureFromServer(r7, r0)
                    if (r7 != r1) goto L5e
                    return r1
                L5e:
                    r6 = r5
                L5f:
                    kotlinx.coroutines.flow.Flow r7 = (kotlinx.coroutines.flow.Flow) r7
                    com.qcwireless.smart.ui.mine.ucenter.UserProfileViewModel$devicePicture$1$1$1 r2 = new com.qcwireless.smart.ui.mine.ucenter.UserProfileViewModel$devicePicture$1$1$1
                    java.lang.String r4 = r6.b
                    com.qcwireless.smart.ui.mine.ucenter.UserProfileViewModel r6 = r6.a
                    r2.<init>()
                    r6 = 0
                    r0.L$0 = r6
                    r0.label = r3
                    java.lang.Object r6 = r7.collect(r2, r0)
                    if (r6 != r1) goto L76
                    return r1
                L76:
                    kotlin.Unit r6 = kotlin.Unit.a
                    return r6
                L79:
                    com.qcwireless.smart.ui.mine.ucenter.UserProfileViewModel r7 = r5.a
                    androidx.lifecycle.MutableLiveData r7 = com.qcwireless.smart.ui.mine.ucenter.UserProfileViewModel.access$get_picUiState$p(r7)
                    com.qcwireless.smart.ui.mine.ucenter.UserProfileViewModel$DevicePictureUI r0 = new com.qcwireless.smart.ui.mine.ucenter.UserProfileViewModel$DevicePictureUI
                    java.lang.String r1 = r6.getPictureUrl()
                    java.lang.String r6 = r6.getLocalUrl()
                    r0.<init>(r1, r6)
                    r7.postValue(r0)
                L8f:
                    kotlin.Unit r6 = kotlin.Unit.a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.mine.ucenter.UserProfileViewModel.AnonymousClass1.C03461.emit(com.qcwireless.smart.ui.base.bean.device.DevicePictureBean, kotlin.coroutines.Continuation):java.lang.Object");
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((DevicePictureBean) obj, (Continuation<? super Unit>) continuation);
            }
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.mine.ucenter.UserProfileViewModel$execUnit$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/qcwireless/smart/ui/mine/ucenter/UserProfileViewModel;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class C10701 extends Lambda implements Function1<UserProfileViewModel, Unit> {
        final /* synthetic */ DeviceSetting $setting;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10701(DeviceSetting deviceSetting) {
            super(1);
            this.$setting = deviceSetting;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(TimeFormatRsp timeFormatRsp) {
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(UserProfileViewModel userProfileViewModel) {
            invoke2(userProfileViewModel);
            return Unit.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull UserProfileViewModel ktxRunOnBgSingle) {
            Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
            UserProfileRepository getInstance = UserProfileRepository.INSTANCE.getGetInstance();
            UserConfig.Companion companion = UserConfig.INSTANCE;
            UserEntity userEntityQueryUserByUid = getInstance.queryUserByUid(companion.getInstance().getUid());
            if (userEntityQueryUserByUid == null) {
                userEntityQueryUserByUid = UserEntity.INSTANCE.getDefaultUserEntity();
            }
            CommandHandle.getInstance().executeReqCmd(TimeFormatReq.getWriteInstance(this.$setting.getTimeFormat() == 0, this.$setting.getMetricUnit(), userEntityQueryUserByUid.getGender() - 1, userEntityQueryUserByUid.getAge(), (int) userEntityQueryUserByUid.getHeight(), (int) userEntityQueryUserByUid.getWeight(), 120, 90, this.$setting.getWarmingHeart(), this.$setting.getOpen()), new ICommandResponse() { // from class: com.qcwireless.smart.ui.mine.ucenter.b
                @Override // com.oudmon.ble.base.communication.ICommandResponse
                public final void onDataResponse(BaseRspCmd baseRspCmd) {
                    UserProfileViewModel.C10701.invoke$lambda$0((TimeFormatRsp) baseRspCmd);
                }
            });
            ktxRunOnBgSingle.deviceSettingRepository.saveDeviceSetting(new DeviceSettingEntity(companion.getInstance().getDeviceAddressNoClear(), "com.qcwxkjvip.WatchSetting", MoshiUtilsKt.toJson(this.$setting)));
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.mine.ucenter.UserProfileViewModel$execUnit$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/qcwireless/smart/ui/mine/ucenter/UserProfileViewModel;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class AnonymousClass2 extends Lambda implements Function1<UserProfileViewModel, Unit> {
        final /* synthetic */ DeviceSetting $setting;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(DeviceSetting deviceSetting) {
            super(1);
            this.$setting = deviceSetting;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(TimeFormatRsp timeFormatRsp) {
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(UserProfileViewModel userProfileViewModel) {
            invoke2(userProfileViewModel);
            return Unit.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull UserProfileViewModel ktxRunOnBgSingle) {
            Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
            UserProfileRepository getInstance = UserProfileRepository.INSTANCE.getGetInstance();
            UserConfig.Companion companion = UserConfig.INSTANCE;
            UserEntity userEntityQueryUserByUid = getInstance.queryUserByUid(companion.getInstance().getUid());
            if (userEntityQueryUserByUid == null) {
                userEntityQueryUserByUid = UserEntity.INSTANCE.getDefaultUserEntity();
            }
            CommandHandle.getInstance().executeReqCmd(TimeFormatReq.getWriteInstance(this.$setting.getTimeFormat() == 0, this.$setting.getMetricUnit(), userEntityQueryUserByUid.getGender() - 1, userEntityQueryUserByUid.getAge(), (int) userEntityQueryUserByUid.getHeight(), (int) userEntityQueryUserByUid.getWeight(), 120, 90, this.$setting.getWarmingHeart(), this.$setting.getOpen()), new ICommandResponse() { // from class: com.qcwireless.smart.ui.mine.ucenter.c
                @Override // com.oudmon.ble.base.communication.ICommandResponse
                public final void onDataResponse(BaseRspCmd baseRspCmd) {
                    UserProfileViewModel.AnonymousClass2.invoke$lambda$0((TimeFormatRsp) baseRspCmd);
                }
            });
            ktxRunOnBgSingle.deviceSettingRepository.saveDeviceSetting(new DeviceSettingEntity(companion.getInstance().getDeviceAddressNoClear(), "com.qcwxkjvip.WatchSetting", MoshiUtilsKt.toJson(this.$setting)));
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.mine.ucenter.UserProfileViewModel$execUserInfoToDevice$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.mine.ucenter.UserProfileViewModel$execUserInfoToDevice$1", f = "UserProfileViewModel.kt", i = {}, l = {343, 344}, m = "invokeSuspend", n = {}, s = {})
    public static final class C10711 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $age;
        final /* synthetic */ int $boy;
        final /* synthetic */ int $height;
        final /* synthetic */ int $weight;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.mine.ucenter.UserProfileViewModel$execUserInfoToDevice$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "emit", "(Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        public static final class C03491<T> implements FlowCollector {
            public final /* synthetic */ int a;
            public final /* synthetic */ int b;
            public final /* synthetic */ int c;
            public final /* synthetic */ int d;

            public C03491(int i, int i2, int i3, int i4) {
                this.a = i;
                this.b = i2;
                this.c = i3;
                this.d = i4;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void emit$lambda$0(TimeFormatRsp timeFormatRsp) {
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((DeviceSetting) obj, (Continuation<? super Unit>) continuation);
            }

            @Nullable
            public final Object emit(@Nullable DeviceSetting deviceSetting, @NotNull Continuation<? super Unit> continuation) {
                if (deviceSetting != null) {
                    CommandHandle.getInstance().executeReqCmd(TimeFormatReq.getWriteInstance(deviceSetting.getTimeFormat() == 0, deviceSetting.getMetricUnit(), this.a, this.b, this.c, this.d, 120, 90, deviceSetting.getWarmingHeart(), deviceSetting.getOpen()), new ICommandResponse() { // from class: com.qcwireless.smart.ui.mine.ucenter.d
                        @Override // com.oudmon.ble.base.communication.ICommandResponse
                        public final void onDataResponse(BaseRspCmd baseRspCmd) {
                            UserProfileViewModel.C10711.C03491.emit$lambda$0((TimeFormatRsp) baseRspCmd);
                        }
                    });
                }
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10711(int i, int i2, int i3, int i4, Continuation<? super C10711> continuation) {
            super(2, continuation);
            this.$boy = i;
            this.$age = i2;
            this.$height = i3;
            this.$weight = i4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C10711(this.$boy, this.$age, this.$height, this.$weight, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DeviceSettingRepository getInstance = DeviceSettingRepository.INSTANCE.getGetInstance();
                String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                this.label = 1;
                obj = getInstance.getDeviceSetting(deviceAddressNoClear, this);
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
            C03491 c03491 = new C03491(this.$boy, this.$age, this.$height, this.$weight);
            this.label = 2;
            if (((Flow) obj).collect(c03491, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C10711) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.mine.ucenter.UserProfileViewModel$initData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.mine.ucenter.UserProfileViewModel$initData$1", f = "UserProfileViewModel.kt", i = {}, l = {79, 79}, m = "invokeSuspend", n = {}, s = {})
    public static final class C10721 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mac;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10721(String str, Continuation<? super C10721> continuation) {
            super(2, continuation);
            this.$mac = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return UserProfileViewModel.this.new C10721(this.$mac, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                UserProfileViewModel.this.getUnitList().clear();
                UserProfileViewModel.this.getTimeList().clear();
                UserProfileViewModel.this.getWeatherUnitList().clear();
                DeviceSettingRepository deviceSettingRepository = UserProfileViewModel.this.deviceSettingRepository;
                String str = this.$mac;
                this.label = 1;
                obj = deviceSettingRepository.getDeviceSetting(str, this);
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
            final UserProfileViewModel userProfileViewModel = UserProfileViewModel.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.mine.ucenter.UserProfileViewModel.initData.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((DeviceSetting) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@Nullable DeviceSetting deviceSetting, @NotNull Continuation<? super Unit> continuation) {
                    userProfileViewModel._uiDeviceSettingState.postValue(deviceSetting);
                    if (deviceSetting != null) {
                        userProfileViewModel.initDialogData(deviceSetting);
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
            return ((C10721) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.mine.ucenter.UserProfileViewModel$upPhotoImage$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.mine.ucenter.UserProfileViewModel$upPhotoImage$1", f = "UserProfileViewModel.kt", i = {}, l = {376, 376}, m = "invokeSuspend", n = {}, s = {})
    public static final class C10771 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ File $file;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10771(File file, Continuation<? super C10771> continuation) {
            super(2, continuation);
            this.$file = file;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return UserProfileViewModel.this.new C10771(this.$file, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                UserProfileRepository userProfileRepository = UserProfileViewModel.this.userProfileRepository;
                File file = this.$file;
                this.label = 1;
                obj = userProfileRepository.upPhotoImage(file, this);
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
            final UserProfileViewModel userProfileViewModel = UserProfileViewModel.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.mine.ucenter.UserProfileViewModel.upPhotoImage.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<String>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<String> netState, @NotNull Continuation<? super Unit> continuation) {
                    UserEntity userEntityQueryUserByUid = userProfileViewModel.userProfileRepository.queryUserByUid(UserConfig.INSTANCE.getInstance().getUid());
                    if (userEntityQueryUserByUid != null) {
                        userEntityQueryUserByUid.setAvatarUrl(String.valueOf(netState.isSuccess()));
                        XLog.d("avatarUrl:" + userEntityQueryUserByUid.getAvatarUrl());
                        userProfileViewModel.userProfileRepository.insertUser(userEntityQueryUserByUid);
                        userProfileViewModel._uiState.postValue(new ProfileUI(userEntityQueryUserByUid.getNickName(), userEntityQueryUserByUid.getGender(), userEntityQueryUserByUid.getBirthday(), (int) userEntityQueryUserByUid.getHeight(), (int) userEntityQueryUserByUid.getWeight(), userEntityQueryUserByUid.getWeightLbs(), userEntityQueryUserByUid));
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
            return ((C10771) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.mine.ucenter.UserProfileViewModel$updateUserProfile$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.mine.ucenter.UserProfileViewModel$updateUserProfile$1", f = "UserProfileViewModel.kt", i = {}, l = {367, 367}, m = "invokeSuspend", n = {}, s = {})
    public static final class C10781 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ UserEntity $entity;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10781(UserEntity userEntity, Continuation<? super C10781> continuation) {
            super(2, continuation);
            this.$entity = userEntity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return UserProfileViewModel.this.new C10781(this.$entity, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                UserProfileRepository userProfileRepository = UserProfileViewModel.this.userProfileRepository;
                UserEntity userEntity = this.$entity;
                this.label = 1;
                obj = userProfileRepository.updateUserProfileToServer(userEntity, this);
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
            C03521 c03521 = new FlowCollector() { // from class: com.qcwireless.smart.ui.mine.ucenter.UserProfileViewModel.updateUserProfile.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<Integer>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<Integer> netState, @NotNull Continuation<? super Unit> continuation) {
                    XLog.i(netState);
                    return Unit.a;
                }
            };
            this.label = 2;
            if (((Flow) obj).collect(c03521, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C10781) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    public UserProfileViewModel(@NotNull UserProfileRepository userProfileRepository, @NotNull DeviceSettingRepository deviceSettingRepository) {
        Intrinsics.checkNotNullParameter(userProfileRepository, "userProfileRepository");
        Intrinsics.checkNotNullParameter(deviceSettingRepository, "deviceSettingRepository");
        this.userProfileRepository = userProfileRepository;
        this.deviceSettingRepository = deviceSettingRepository;
        this.minHeightImperial = 13;
        this.maxHeightImperial = 100;
        this.iHeightList = new ArrayList();
        this.mHeightList = new ArrayList();
        this.mWeightList = new ArrayList();
        this.iWeightList = new ArrayList();
        this.genderList = new ArrayList();
        this.noLoginId = 968888;
        this.weatherUnitList = new ArrayList();
        this.unitList = new ArrayList();
        this.timeList = new ArrayList();
        this._uiState = new MutableLiveData();
        this._uiDeviceSettingState = new MutableLiveData();
        this._picUiState = new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DownloadTask createGlideTask(String url, String fileName) {
        DownloadTask downloadTaskBuild = new DownloadTask.Builder(url, FileUtils.a.getGuideDirFile()).setFilename(fileName).setMinIntervalMillisCallbackProcess(64).setPassIfAlreadyCompleted(false).build();
        Intrinsics.checkNotNullExpressionValue(downloadTaskBuild, "build(...)");
        return downloadTaskBuild;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void execUserInfoToDevice$lambda$0(TimeFormatRsp timeFormatRsp) {
    }

    public final void devicePicture(@NotNull String hardwareVersion) {
        Intrinsics.checkNotNullParameter(hardwareVersion, "hardwareVersion");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new AnonymousClass1(hardwareVersion, null), 3, null);
    }

    public final void execUnit(int type, @NotNull DeviceSetting setting) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        ThreadExtKt.ktxRunOnBgSingle(this, new C10701(setting));
    }

    public final void execUserInfoToDevice(int boy, int age, int height, int weight) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C10711(boy, age, height, weight, null), 3, null);
    }

    @NotNull
    public final List<ListDataBean> getGenderList() {
        return this.genderList;
    }

    @NotNull
    public final List<String> getIHeightList() {
        return this.iHeightList;
    }

    @NotNull
    public final List<String> getIWeightList() {
        return this.iWeightList;
    }

    @NotNull
    public final List<String> getMHeightList() {
        return this.mHeightList;
    }

    @NotNull
    public final List<String> getMWeightList() {
        return this.mWeightList;
    }

    public final int getNoLoginId() {
        return this.noLoginId;
    }

    @NotNull
    public final LiveData<DevicePictureUI> getPicUiState() {
        return this._picUiState;
    }

    @NotNull
    public final List<ListDataBean> getTimeList() {
        return this.timeList;
    }

    @NotNull
    public final LiveData<DeviceSetting> getUiDeviceSettingState() {
        return this._uiDeviceSettingState;
    }

    @NotNull
    public final LiveData<ProfileUI> getUiState() {
        return this._uiState;
    }

    @NotNull
    public final List<ListDataBean> getUnitList() {
        return this.unitList;
    }

    @NotNull
    public final List<ListDataBean> getWeatherUnitList() {
        return this.weatherUnitList;
    }

    public final void initData(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        XLog.i(mac);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C10721(mac, null), 3, null);
    }

    public final void initDialogData() {
        int i = 33;
        while (true) {
            int i2 = i + 1;
            this.mHeightList.add(String.valueOf(i));
            if (i2 > 255) {
                break;
            } else {
                i = i2;
            }
        }
        int i3 = this.minHeightImperial;
        int i4 = this.maxHeightImperial;
        if (i3 <= i4) {
            while (true) {
                List list = this.iHeightList;
                StringCompanionObject stringCompanionObject = StringCompanionObject.a;
                String str = String.format("%d'%d''", Arrays.copyOf(new Object[]{Integer.valueOf(i3 / 12), Integer.valueOf(i3 % 12)}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                list.add(str);
                if (i3 == i4) {
                    break;
                } else {
                    i3++;
                }
            }
        }
        int i5 = 30;
        while (true) {
            int i6 = i5 + 1;
            this.mWeightList.add(String.valueOf(i5));
            if (i6 > 255) {
                break;
            } else {
                i5 = i6;
            }
        }
        int i7 = 60;
        while (true) {
            int i8 = i7 + 1;
            this.iWeightList.add(String.valueOf(i7));
            if (i8 > 562) {
                return;
            } else {
                i7 = i8;
            }
        }
    }

    public final void queryUserByUid(final long uid) {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<UserProfileViewModel, Unit>() { // from class: com.qcwireless.smart.ui.mine.ucenter.UserProfileViewModel.queryUserByUid.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(UserProfileViewModel userProfileViewModel) {
                invoke2(userProfileViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull UserProfileViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                UserEntity userEntityQueryUserByUid = ktxRunOnBgSingle.userProfileRepository.queryUserByUid(uid);
                XLog.i(userEntityQueryUserByUid);
                if (userEntityQueryUserByUid != null) {
                    ktxRunOnBgSingle._uiState.postValue(new ProfileUI(userEntityQueryUserByUid.getNickName(), userEntityQueryUserByUid.getGender(), userEntityQueryUserByUid.getBirthday(), (int) userEntityQueryUserByUid.getHeight(), (int) userEntityQueryUserByUid.getWeight(), userEntityQueryUserByUid.getWeightLbs(), userEntityQueryUserByUid));
                } else {
                    UserEntity defaultUserEntity = UserEntity.INSTANCE.getDefaultUserEntity();
                    ktxRunOnBgSingle._uiState.postValue(new ProfileUI(defaultUserEntity.getNickName(), defaultUserEntity.getGender(), defaultUserEntity.getBirthday(), (int) defaultUserEntity.getHeight(), (int) defaultUserEntity.getWeight(), defaultUserEntity.getWeightLbs(), defaultUserEntity));
                }
            }
        });
    }

    public final void queryUserByUidUI() {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<UserProfileViewModel, Unit>() { // from class: com.qcwireless.smart.ui.mine.ucenter.UserProfileViewModel.queryUserByUidUI.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(UserProfileViewModel userProfileViewModel) {
                invoke2(userProfileViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull UserProfileViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                UserEntity userEntityQueryUserByUid = ktxRunOnBgSingle.userProfileRepository.queryUserByUid(UserConfig.INSTANCE.getInstance().getUid());
                if (userEntityQueryUserByUid != null) {
                    ktxRunOnBgSingle._uiState.postValue(new ProfileUI(userEntityQueryUserByUid.getNickName(), userEntityQueryUserByUid.getGender(), userEntityQueryUserByUid.getBirthday(), (int) userEntityQueryUserByUid.getHeight(), (int) userEntityQueryUserByUid.getWeight(), userEntityQueryUserByUid.getWeightLbs(), userEntityQueryUserByUid));
                } else {
                    UserEntity defaultUserEntity = UserEntity.INSTANCE.getDefaultUserEntity();
                    ktxRunOnBgSingle._uiState.postValue(new ProfileUI(defaultUserEntity.getNickName(), defaultUserEntity.getGender(), defaultUserEntity.getBirthday(), (int) defaultUserEntity.getHeight(), (int) defaultUserEntity.getWeight(), defaultUserEntity.getWeightLbs(), defaultUserEntity));
                }
            }
        });
    }

    public final void queryUserByUidUILoginSuccess() {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<UserProfileViewModel, Unit>() { // from class: com.qcwireless.smart.ui.mine.ucenter.UserProfileViewModel.queryUserByUidUILoginSuccess.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(UserProfileViewModel userProfileViewModel) {
                invoke2(userProfileViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull UserProfileViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                UserEntity userEntityQueryUserByUid = ktxRunOnBgSingle.userProfileRepository.queryUserByUid(UserConfig.INSTANCE.getInstance().getUid());
                if (userEntityQueryUserByUid == null) {
                    LargeDataHandler.getInstance().setDeviceNickName("");
                    ktxRunOnBgSingle.execUserInfoToDevice(0, 26, 175, 60);
                    return;
                }
                int ageByBirthday = DateUtil.getAgeByBirthday(DateUtil.String2Date("yyyy-MM-dd", userEntityQueryUserByUid.getBirthday() + "-01"));
                if (userEntityQueryUserByUid.getNickName().length() > 0) {
                    LargeDataHandler.getInstance().setDeviceNickName(userEntityQueryUserByUid.getNickName());
                }
                ktxRunOnBgSingle.execUserInfoToDevice(userEntityQueryUserByUid.getGender() - 1, ageByBirthday, (int) userEntityQueryUserByUid.getHeight(), (int) userEntityQueryUserByUid.getWeight());
            }
        });
    }

    public final void saveDeviceSetting(@NotNull String mac, @NotNull DeviceSetting setting) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(setting, "setting");
        this.deviceSettingRepository.saveDeviceSetting(new DeviceSettingEntity(mac, "com.qcwxkjvip.WatchSetting", MoshiUtilsKt.toJson(setting)));
    }

    public final void saveUserEntity(@NotNull final UserEntity entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<UserProfileViewModel, Unit>() { // from class: com.qcwireless.smart.ui.mine.ucenter.UserProfileViewModel.saveUserEntity.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(UserProfileViewModel userProfileViewModel) {
                invoke2(userProfileViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull UserProfileViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.userProfileRepository.insertUser(entity);
            }
        });
    }

    public final void setGenderList(@NotNull List<ListDataBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.genderList = list;
    }

    public final void setIHeightList(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.iHeightList = list;
    }

    public final void setIWeightList(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.iWeightList = list;
    }

    public final void setMHeightList(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.mHeightList = list;
    }

    public final void setMWeightList(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.mWeightList = list;
    }

    public final void setNoLoginId(int i) {
        this.noLoginId = i;
    }

    public final void setTimeList(@NotNull List<ListDataBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.timeList = list;
    }

    public final void setUnitList(@NotNull List<ListDataBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.unitList = list;
    }

    public final void setWeatherUnitList(@NotNull List<ListDataBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.weatherUnitList = list;
    }

    public final void upPhotoImage(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C10771(file, null), 3, null);
    }

    public final void updateUserProfile(@NotNull UserEntity entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        if (UserConfig.INSTANCE.getInstance().getLoginStatus()) {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C10781(entity, null), 3, null);
        }
    }

    public final void execUnit(@NotNull DeviceSetting setting) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        ThreadExtKt.ktxRunOnBgSingle(this, new AnonymousClass2(setting));
    }

    public final void execUserInfoToDevice(@NotNull DeviceSetting deviceSetting, int boy, int age, int height, int weight, int heartWearing, int wearingOpen) {
        Intrinsics.checkNotNullParameter(deviceSetting, "deviceSetting");
        CommandHandle.getInstance().executeReqCmd(TimeFormatReq.getWriteInstance(deviceSetting.getTimeFormat() == 0, deviceSetting.getMetricUnit(), boy, age, height, weight, 120, 90, heartWearing, wearingOpen), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.d8.u
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                UserProfileViewModel.execUserInfoToDevice$lambda$0((TimeFormatRsp) baseRspCmd);
            }
        });
    }

    public final void initDialogData(@NotNull DeviceSetting it) {
        Intrinsics.checkNotNullParameter(it, "it");
        this.unitList.clear();
        this.weatherUnitList.clear();
        this.timeList.clear();
        if (it.getMetricUnit() == 0) {
            this.unitList.add(new ListDataBean(GlobalKt.getString(R.string.qc_text_35), true));
            this.unitList.add(new ListDataBean(GlobalKt.getString(R.string.qc_text_36), false));
        } else {
            this.unitList.add(new ListDataBean(GlobalKt.getString(R.string.qc_text_35), false));
            this.unitList.add(new ListDataBean(GlobalKt.getString(R.string.qc_text_36), true));
        }
        if (it.getWeatherFormat() == 0) {
            this.weatherUnitList.add(new ListDataBean(GlobalKt.getString(R.string.qc_text_27), true));
            this.weatherUnitList.add(new ListDataBean(GlobalKt.getString(R.string.qc_text_28), false));
        } else {
            this.weatherUnitList.add(new ListDataBean(GlobalKt.getString(R.string.qc_text_27), false));
            this.weatherUnitList.add(new ListDataBean(GlobalKt.getString(R.string.qc_text_28), true));
        }
        if (it.getTimeFormat() == 0) {
            this.timeList.add(new ListDataBean(GlobalKt.getString(R.string.qc_text_26), true));
            this.timeList.add(new ListDataBean(GlobalKt.getString(R.string.qc_text_25), false));
        } else {
            this.timeList.add(new ListDataBean(GlobalKt.getString(R.string.qc_text_26), false));
            this.timeList.add(new ListDataBean(GlobalKt.getString(R.string.qc_text_25), true));
        }
    }
}
