package com.qcwireless.smart.ui.mine.ucenter;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.utils.widget.ImageFilterView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.elvishew.xlog.XLog;
import com.google.firebase.messaging.Constants;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.XXPermissions;
import com.oudmon.ble.base.communication.LargeDataHandler;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.BottomBirthdayDialog;
import com.qcwireless.smart.base.dialog.BottomDialog;
import com.qcwireless.smart.base.dialog.BottomHeightWeightDialog;
import com.qcwireless.smart.base.dialog.BottomListDialog;
import com.qcwireless.smart.base.dialog.EditTextDialog;
import com.qcwireless.smart.base.dialog.bean.ListDataBean;
import com.qcwireless.smart.base.event.LoginOutEvent;
import com.qcwireless.smart.base.event.RefreshEvent;
import com.qcwireless.smart.base.permission.PermissionUtilKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.MetricUtilsKt;
import com.qcwireless.smart.base.utils.QcDateUtil;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityUserProfileBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.bean.device.DeviceSetting;
import com.qcwireless.smart.ui.base.bean.event.HealthItemRefreshEvent;
import com.qcwireless.smart.ui.base.ext.StringExtKt;
import com.qcwireless.smart.ui.base.imagepicker.ImagePicker;
import com.qcwireless.smart.ui.base.imagepicker.cropper.CropImage;
import com.qcwireless.smart.ui.base.imagepicker.cropper.CropImageView;
import com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository;
import com.qcwireless.smart.ui.base.repository.entity.UserEntity;
import com.qcwireless.smart.ui.base.util.NetWorkUtils;
import com.qcwireless.smart.ui.base.view.QSettingItem;
import com.qcwireless.smart.ui.friends.event.ChangeAccountUpCidEvent;
import com.qcwireless.smart.ui.friends.ext.ImageExtKt;
import com.qcwireless.smart.ui.mine.MineFragment;
import com.qcwireless.smart.ui.mine.login.LoginActivity;
import com.qcwireless.smart.ui.mine.register.RegisterActivity;
import com.qcwireless.smart.ui.mine.ucenter.UserProfileActivity;
import com.qcwireless.smart.ui.mine.ucenter.UserProfileViewModel;
import java.io.File;
import java.io.Serializable;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001_B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0019\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0010\u0010\u0003J\r\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0003J\r\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0003J\r\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0003J\r\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0003J\u0015\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0019\u0010\u0003J\r\u0010\u001a\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u0003J)\u0010 \u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0014¢\u0006\u0004\b \u0010!R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\u001b\u0010+\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00101\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u0010.R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00109\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010=\u001a\u00020:8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010A\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010E\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR+\u0010N\u001a\u00020F2\u0006\u0010G\u001a\u00020F8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\"\u0010V\u001a\u00020O8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\"\u0010^\u001a\u00020W8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]¨\u0006`"}, d2 = {"Lcom/qcwireless/smart/ui/mine/ucenter/UserProfileActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "showExitDialog", "refreshHeightAndWeight", "showPictureSelectorDialog", "toCustomCamera", "toAlbum", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "onResume", "onStop", "showHeightDialog", "showWeightDialog", "showBirthdayDialog", "showGenderDialog", "", "text", "setNickNameDialog", "(Ljava/lang/String;)V", "onPause", "showLogOffDialog", "", "requestCode", "resultCode", "Landroid/content/Intent;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "onActivityResult", "(IILandroid/content/Intent;)V", "Lcom/qcwireless/smart/databinding/ActivityUserProfileBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityUserProfileBinding;", "binding", "Lcom/qcwireless/smart/ui/mine/ucenter/UserProfileViewModel;", "b", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/mine/ucenter/UserProfileViewModel;", "viewModel", "Lcom/qcwireless/smart/base/dialog/BottomHeightWeightDialog;", "c", "Lcom/qcwireless/smart/base/dialog/BottomHeightWeightDialog;", "bottomDialog", "d", "heightDialog", "Lcom/qcwireless/smart/base/dialog/BottomBirthdayDialog;", "e", "Lcom/qcwireless/smart/base/dialog/BottomBirthdayDialog;", "birthdayDialog", "Lcom/qcwireless/smart/base/dialog/BottomListDialog;", "f", "Lcom/qcwireless/smart/base/dialog/BottomListDialog;", "genderDialog", "Lcom/qcwireless/smart/base/dialog/EditTextDialog;", "g", "Lcom/qcwireless/smart/base/dialog/EditTextDialog;", "nickNameDialog", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "h", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "deviceSetting", "Lcom/qcwireless/smart/ui/base/imagepicker/ImagePicker;", "i", "Lcom/qcwireless/smart/ui/base/imagepicker/ImagePicker;", "imagePicker", "", "<set-?>", "j", "Lkotlin/properties/ReadWriteProperty;", "getMetric", "()Z", "setMetric", "(Z)V", "metric", "Lcom/qcwireless/smart/ui/base/repository/entity/UserEntity;", "k", "Lcom/qcwireless/smart/ui/base/repository/entity/UserEntity;", "getUserEntity", "()Lcom/qcwireless/smart/ui/base/repository/entity/UserEntity;", "setUserEntity", "(Lcom/qcwireless/smart/ui/base/repository/entity/UserEntity;)V", "userEntity", "Lcom/qcwireless/smart/ui/base/imagepicker/ImagePicker$Callback;", "l", "Lcom/qcwireless/smart/ui/base/imagepicker/ImagePicker$Callback;", "getCallback", "()Lcom/qcwireless/smart/ui/base/imagepicker/ImagePicker$Callback;", "setCallback", "(Lcom/qcwireless/smart/ui/base/imagepicker/ImagePicker$Callback;)V", "callback", "CameraPermissionCallback", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUserProfileActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserProfileActivity.kt\ncom/qcwireless/smart/ui/mine/ucenter/UserProfileActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,641:1\n54#2,3:642\n16#3,9:645\n25#3,2:655\n86#3,38:657\n27#3:695\n16#3,9:696\n25#3,2:706\n86#3,38:708\n27#3:746\n1#4:654\n1#4:705\n*S KotlinDebug\n*F\n+ 1 UserProfileActivity.kt\ncom/qcwireless/smart/ui/mine/ucenter/UserProfileActivity\n*L\n69#1:642,3\n150#1:645,9\n150#1:655,2\n150#1:657,38\n150#1:695\n153#1:696,9\n153#1:706,2\n153#1:708,38\n153#1:746\n150#1:654\n153#1:705\n*E\n"})
public final class UserProfileActivity extends BaseActivity {
    public static final /* synthetic */ KProperty[] m = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(UserProfileActivity.class, "metric", "getMetric()Z", 0))};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityUserProfileBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public BottomHeightWeightDialog bottomDialog;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public BottomHeightWeightDialog heightDialog;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public BottomBirthdayDialog birthdayDialog;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public BottomListDialog genderDialog;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public EditTextDialog nickNameDialog;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public DeviceSetting deviceSetting;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final ImagePicker imagePicker;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final ReadWriteProperty metric;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public UserEntity userEntity;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public ImagePicker.Callback callback;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0016J\u001e\u0010\n\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000b\u001a\u00020\tH\u0016¨\u0006\f"}, d2 = {"Lcom/qcwireless/smart/ui/mine/ucenter/UserProfileActivity$CameraPermissionCallback;", "Lcom/hjq/permissions/OnPermissionCallback;", "(Lcom/qcwireless/smart/ui/mine/ucenter/UserProfileActivity;)V", "onDenied", "", "permissions", "", "", "never", "", "onGranted", "all", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class CameraPermissionCallback implements OnPermissionCallback {
        public CameraPermissionCallback() {
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onDenied(@NotNull List<String> permissions, boolean never) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            super.onDenied(permissions, never);
            if (never) {
                XXPermissions.startPermissionActivity((Activity) UserProfileActivity.this, permissions);
            }
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onGranted(@NotNull List<String> permissions, boolean all) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            if (all) {
                UserProfileActivity.this.toCustomCamera();
                return;
            }
            String string = UserProfileActivity.this.getString(R.string.qc_text_77);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.mine.ucenter.UserProfileActivity$onStop$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.mine.ucenter.UserProfileActivity$onStop$1", f = "UserProfileActivity.kt", i = {}, l = {332, 333}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return UserProfileActivity.this.new AnonymousClass1(continuation);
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
            final UserProfileActivity userProfileActivity = UserProfileActivity.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.mine.ucenter.UserProfileActivity.onStop.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((DeviceSetting) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@Nullable DeviceSetting deviceSetting, @NotNull Continuation<? super Unit> continuation) {
                    if (deviceSetting != null) {
                        if (userProfileActivity.getMetric()) {
                            deviceSetting.setMetricUnit(0);
                        } else {
                            deviceSetting.setMetricUnit(1);
                        }
                        userProfileActivity.getViewModel().execUnit(deviceSetting);
                        EventBus.getDefault().post(new RefreshEvent(MineFragment.class));
                        EventBus.getDefault().post(new HealthItemRefreshEvent());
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
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.mine.ucenter.UserProfileActivity$setupViews$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.mine.ucenter.UserProfileActivity$setupViews$3", f = "UserProfileActivity.kt", i = {}, l = {271, 272}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return UserProfileActivity.this.new AnonymousClass3(continuation);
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
            final UserProfileActivity userProfileActivity = UserProfileActivity.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.mine.ucenter.UserProfileActivity.setupViews.3.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((DeviceSetting) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@Nullable DeviceSetting deviceSetting, @NotNull Continuation<? super Unit> continuation) {
                    if (deviceSetting != null) {
                        userProfileActivity.deviceSetting = deviceSetting;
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
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    public UserProfileActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<UserProfileViewModel>() { // from class: com.qcwireless.smart.ui.mine.ucenter.UserProfileActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.mine.ucenter.UserProfileViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final UserProfileViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(UserProfileViewModel.class), qualifier, b);
            }
        });
        this.imagePicker = new ImagePicker();
        this.metric = Delegates.a.notNull();
        this.userEntity = UserEntity.INSTANCE.getDefaultUserEntity();
        this.callback = new ImagePicker.Callback() { // from class: com.qcwireless.smart.ui.mine.ucenter.UserProfileActivity$callback$1
            @Override // com.qcwireless.smart.ui.base.imagepicker.ImagePicker.Callback
            public void cropConfig(@NotNull CropImage.ActivityBuilder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                builder.setMultiTouchEnabled(false).setGuidelines(CropImageView.Guidelines.OFF).setCropShape(CropImageView.CropShape.OVAL).setRequestedSize(200, 200).setAspectRatio(1, 1);
            }

            @Override // com.qcwireless.smart.ui.base.imagepicker.ImagePicker.Callback
            public void onCropImage(@Nullable Uri imageUri) {
                if (imageUri != null) {
                    this.a.getUserEntity().setLocalAvatarUrl(String.valueOf(imageUri.getPath()));
                    this.a.getViewModel().saveUserEntity(this.a.getUserEntity());
                    File file = new File(String.valueOf(imageUri.getPath()));
                    UserConfig.Companion companion = UserConfig.INSTANCE;
                    companion.getInstance().setLastUserPhotoModifyTime(new DateUtil().getUnixTimestamp());
                    companion.getInstance().save();
                    this.a.getViewModel().upPhotoImage(file);
                }
                RequestBuilder requestBuilderCenterCrop = Glide.with((FragmentActivity) this.a).load(imageUri).centerCrop();
                ActivityUserProfileBinding activityUserProfileBinding = this.a.binding;
                if (activityUserProfileBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityUserProfileBinding = null;
                }
                requestBuilderCenterCrop.into(activityUserProfileBinding.g);
            }

            @Override // com.qcwireless.smart.ui.base.imagepicker.ImagePicker.Callback
            public void onPickImage(@Nullable Uri imageUri) {
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getMetric() {
        return ((Boolean) this.metric.getValue(this, m[0])).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UserProfileViewModel getViewModel() {
        return (UserProfileViewModel) this.viewModel.getValue();
    }

    private final void refreshHeightAndWeight() {
        ActivityUserProfileBinding activityUserProfileBinding = null;
        if (getMetric()) {
            ActivityUserProfileBinding activityUserProfileBinding2 = this.binding;
            if (activityUserProfileBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityUserProfileBinding2 = null;
            }
            activityUserProfileBinding2.t.setRightText(((int) this.userEntity.getWeight()) + "kg");
            ActivityUserProfileBinding activityUserProfileBinding3 = this.binding;
            if (activityUserProfileBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityUserProfileBinding = activityUserProfileBinding3;
            }
            activityUserProfileBinding.r.setRightText(((int) this.userEntity.getHeight()) + "cm");
            return;
        }
        int iCmToIn = MetricUtilsKt.cmToIn((int) this.userEntity.getHeight());
        String str = (iCmToIn / 12) + "ft" + (iCmToIn % 12) + "in";
        ActivityUserProfileBinding activityUserProfileBinding4 = this.binding;
        if (activityUserProfileBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityUserProfileBinding4 = null;
        }
        activityUserProfileBinding4.r.setRightText(str);
        ActivityUserProfileBinding activityUserProfileBinding5 = this.binding;
        if (activityUserProfileBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityUserProfileBinding = activityUserProfileBinding5;
        }
        activityUserProfileBinding.t.setRightText(this.userEntity.getWeightLbs() + "lbs");
    }

    private final void setMetric(boolean z) {
        this.metric.setValue(this, m[0], Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setNickNameDialog$lambda$13(UserProfileActivity this$0, String str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(str);
        if (str.length() > 0) {
            ActivityUserProfileBinding activityUserProfileBinding = this$0.binding;
            if (activityUserProfileBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityUserProfileBinding = null;
            }
            activityUserProfileBinding.s.setRightText(str);
            this$0.userEntity.setNickName(str);
            XLog.i(str);
            EventBus.getDefault().post(new RefreshEvent(MineFragment.class));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$5$lambda$0(UserProfileActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showPictureSelectorDialog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$5$lambda$1(UserProfileActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showExitDialog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$5$lambda$2(UserProfileActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ArrayList<Pair> arrayList = new ArrayList();
        Intent intent = new Intent(this$0, (Class<?>) LoginActivity.class);
        for (Pair pair : arrayList) {
            if (pair != null) {
                String str = (String) pair.getFirst();
                Object second = pair.getSecond();
                if (second instanceof Integer) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).intValue()), "putExtra(...)");
                } else if (second instanceof Byte) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).byteValue()), "putExtra(...)");
                } else if (second instanceof Character) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Character) second).charValue()), "putExtra(...)");
                } else if (second instanceof Short) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).shortValue()), "putExtra(...)");
                } else if (second instanceof Boolean) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Boolean) second).booleanValue()), "putExtra(...)");
                } else if (second instanceof Long) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).longValue()), "putExtra(...)");
                } else if (second instanceof Float) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).floatValue()), "putExtra(...)");
                } else if (second instanceof Double) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).doubleValue()), "putExtra(...)");
                } else if (second instanceof String) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (String) second), "putExtra(...)");
                } else if (second instanceof CharSequence) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (CharSequence) second), "putExtra(...)");
                } else if (second instanceof Parcelable) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Parcelable) second), "putExtra(...)");
                } else if (second instanceof Object[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Serializable) second), "putExtra(...)");
                } else if (second instanceof ArrayList) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Serializable) second), "putExtra(...)");
                } else if (second instanceof Serializable) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Serializable) second), "putExtra(...)");
                } else if (second instanceof boolean[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (boolean[]) second), "putExtra(...)");
                } else if (second instanceof byte[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (byte[]) second), "putExtra(...)");
                } else if (second instanceof short[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (short[]) second), "putExtra(...)");
                } else if (second instanceof char[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (char[]) second), "putExtra(...)");
                } else if (second instanceof int[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (int[]) second), "putExtra(...)");
                } else if (second instanceof long[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (long[]) second), "putExtra(...)");
                } else if (second instanceof float[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (float[]) second), "putExtra(...)");
                } else if (second instanceof double[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (double[]) second), "putExtra(...)");
                } else if (second instanceof Bundle) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Bundle) second), "putExtra(...)");
                } else if (second instanceof Intent) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Parcelable) second), "putExtra(...)");
                } else {
                    Unit unit = Unit.a;
                }
            }
        }
        this$0.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$5$lambda$3(UserProfileActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ArrayList<Pair> arrayList = new ArrayList();
        Intent intent = new Intent(this$0, (Class<?>) RegisterActivity.class);
        for (Pair pair : arrayList) {
            if (pair != null) {
                String str = (String) pair.getFirst();
                Object second = pair.getSecond();
                if (second instanceof Integer) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).intValue()), "putExtra(...)");
                } else if (second instanceof Byte) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).byteValue()), "putExtra(...)");
                } else if (second instanceof Character) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Character) second).charValue()), "putExtra(...)");
                } else if (second instanceof Short) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).shortValue()), "putExtra(...)");
                } else if (second instanceof Boolean) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Boolean) second).booleanValue()), "putExtra(...)");
                } else if (second instanceof Long) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).longValue()), "putExtra(...)");
                } else if (second instanceof Float) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).floatValue()), "putExtra(...)");
                } else if (second instanceof Double) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).doubleValue()), "putExtra(...)");
                } else if (second instanceof String) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (String) second), "putExtra(...)");
                } else if (second instanceof CharSequence) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (CharSequence) second), "putExtra(...)");
                } else if (second instanceof Parcelable) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Parcelable) second), "putExtra(...)");
                } else if (second instanceof Object[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Serializable) second), "putExtra(...)");
                } else if (second instanceof ArrayList) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Serializable) second), "putExtra(...)");
                } else if (second instanceof Serializable) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Serializable) second), "putExtra(...)");
                } else if (second instanceof boolean[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (boolean[]) second), "putExtra(...)");
                } else if (second instanceof byte[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (byte[]) second), "putExtra(...)");
                } else if (second instanceof short[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (short[]) second), "putExtra(...)");
                } else if (second instanceof char[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (char[]) second), "putExtra(...)");
                } else if (second instanceof int[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (int[]) second), "putExtra(...)");
                } else if (second instanceof long[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (long[]) second), "putExtra(...)");
                } else if (second instanceof float[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (float[]) second), "putExtra(...)");
                } else if (second instanceof double[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (double[]) second), "putExtra(...)");
                } else if (second instanceof Bundle) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Bundle) second), "putExtra(...)");
                } else if (second instanceof Intent) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Parcelable) second), "putExtra(...)");
                } else {
                    Unit unit = Unit.a;
                }
            }
        }
        this$0.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$5$lambda$4(UserProfileActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getViewModel().saveUserEntity(this$0.userEntity);
        this$0.getViewModel().updateUserProfile(this$0.userEntity);
        UserConfig.Companion companion = UserConfig.INSTANCE;
        companion.getInstance().setMetric(this$0.getMetric());
        companion.getInstance().save();
        DeviceSetting deviceSetting = null;
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new UserProfileActivity$setupViews$1$11$1(this$0, null), 3, null);
        int ageByBirthday = DateUtil.getAgeByBirthday(DateUtil.String2Date("yyyy-MM-dd", this$0.userEntity.getBirthday() + "-01"));
        LargeDataHandler.getInstance().setDeviceNickName(this$0.userEntity.getNickName());
        UserProfileViewModel viewModel = this$0.getViewModel();
        DeviceSetting deviceSetting2 = this$0.deviceSetting;
        if (deviceSetting2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting2 = null;
        }
        int gender = this$0.userEntity.getGender() - 1;
        int height = (int) this$0.userEntity.getHeight();
        int weight = (int) this$0.userEntity.getWeight();
        DeviceSetting deviceSetting3 = this$0.deviceSetting;
        if (deviceSetting3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting3 = null;
        }
        int warmingHeart = deviceSetting3.getWarmingHeart();
        DeviceSetting deviceSetting4 = this$0.deviceSetting;
        if (deviceSetting4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
        } else {
            deviceSetting = deviceSetting4;
        }
        viewModel.execUserInfoToDevice(deviceSetting2, gender, ageByBirthday, height, weight, warmingHeart, deviceSetting.getOpen());
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$6(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showBirthdayDialog$lambda$11(UserProfileActivity this$0, int i, int i2) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DateUtil dateUtil = new DateUtil(i, i2, 1);
        ActivityUserProfileBinding activityUserProfileBinding = null;
        if (dateUtil.getUnixTimestamp() > new DateUtil().getUnixTimestamp()) {
            String string = this$0.getString(R.string.qc_text_229);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
            return;
        }
        ActivityUserProfileBinding activityUserProfileBinding2 = this$0.binding;
        if (activityUserProfileBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityUserProfileBinding = activityUserProfileBinding2;
        }
        activityUserProfileBinding.p.setRightText(QcDateUtil.INSTANCE.getGetInstance().localDateNoDayFormat(dateUtil));
        UserEntity userEntity = this$0.userEntity;
        String yyyyMMDate = dateUtil.getYyyyMMDate();
        Intrinsics.checkNotNullExpressionValue(yyyyMMDate, "getYyyyMMDate(...)");
        userEntity.setBirthday(yyyyMMDate);
    }

    private final void showExitDialog() {
        BottomDialog.Builder builder = new BottomDialog.Builder(getActivity());
        builder.setContentView(R.layout.layout_dialog_exit);
        final BottomDialog bottomDialogCreate = builder.create();
        bottomDialogCreate.show();
        View contentView = bottomDialogCreate.getContentView();
        Intrinsics.checkNotNullExpressionValue(contentView, "getContentView(...)");
        TextView textView = (TextView) contentView.findViewById(R.id.tv_cancel);
        TextView textView2 = (TextView) contentView.findViewById(R.id.tv_confirm);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.d8.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                bottomDialogCreate.dismiss();
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.d8.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserProfileActivity.showExitDialog$lambda$8(this.a, bottomDialogCreate, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showExitDialog$lambda$8(UserProfileActivity this$0, BottomDialog bottomDialog, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        UserEntity.INSTANCE.getDefaultUserEntity();
        UserConfig.Companion companion = UserConfig.INSTANCE;
        companion.getInstance().setLoginStatus(false);
        EventBus.getDefault().post(new ChangeAccountUpCidEvent(true, String.valueOf(companion.getInstance().getUid())));
        companion.getInstance().setUid(0L);
        companion.getInstance().setContactId("");
        companion.getInstance().save();
        EventBus.getDefault().post(new LoginOutEvent());
        EventBus.getDefault().post(new RefreshEvent(MineFragment.class));
        this$0.finish();
        bottomDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showGenderDialog$lambda$12(UserProfileActivity this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ActivityUserProfileBinding activityUserProfileBinding = null;
        if (i == 0) {
            ActivityUserProfileBinding activityUserProfileBinding2 = this$0.binding;
            if (activityUserProfileBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityUserProfileBinding = activityUserProfileBinding2;
            }
            activityUserProfileBinding.q.setRightText(this$0.getString(R.string.qc_text_152));
            this$0.userEntity.setGender(1);
            return;
        }
        if (i == 1) {
            this$0.userEntity.setGender(2);
            ActivityUserProfileBinding activityUserProfileBinding3 = this$0.binding;
            if (activityUserProfileBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityUserProfileBinding = activityUserProfileBinding3;
            }
            activityUserProfileBinding.q.setRightText(this$0.getString(R.string.qc_text_153));
            return;
        }
        if (i != 2) {
            return;
        }
        this$0.userEntity.setGender(3);
        ActivityUserProfileBinding activityUserProfileBinding4 = this$0.binding;
        if (activityUserProfileBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityUserProfileBinding = activityUserProfileBinding4;
        }
        activityUserProfileBinding.q.setRightText(this$0.getString(R.string.qc_text_6666039));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showHeightDialog$lambda$9(UserProfileActivity this$0, int i, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!z2) {
            this$0.setMetric(z);
        } else {
            this$0.userEntity.setHeight(i);
            this$0.refreshHeightAndWeight();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showLogOffDialog$lambda$14(Ref.ObjectRef bottomDialog, View view) {
        Intrinsics.checkNotNullParameter(bottomDialog, "$bottomDialog");
        ((BottomDialog) bottomDialog.element).dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showLogOffDialog$lambda$15(UserProfileActivity this$0, Ref.ObjectRef bottomDialog, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(bottomDialog, "$bottomDialog");
        this$0.showLoadingDialog();
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new UserProfileActivity$showLogOffDialog$2$1(this$0, null), 3, null);
        ((BottomDialog) bottomDialog.element).dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.qcwireless.smart.base.dialog.BottomDialog] */
    private final void showPictureSelectorDialog() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        BottomDialog.Builder builder = new BottomDialog.Builder(getActivity());
        builder.setContentView(R.layout.layout_dialog_photo);
        ?? Create = builder.create();
        objectRef.element = Create;
        Create.show();
        View contentView = ((BottomDialog) objectRef.element).getContentView();
        Intrinsics.checkNotNullExpressionValue(contentView, "getContentView(...)");
        TextView textView = (TextView) contentView.findViewById(R.id.tv_take_photo);
        TextView textView2 = (TextView) contentView.findViewById(R.id.tv_take_picture);
        ((TextView) contentView.findViewById(R.id.tv_cancel)).setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.d8.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserProfileActivity.showPictureSelectorDialog$lambda$16(objectRef, view);
            }
        });
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.d8.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserProfileActivity.showPictureSelectorDialog$lambda$17(this.a, objectRef, view);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.d8.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserProfileActivity.showPictureSelectorDialog$lambda$18(this.a, objectRef, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showPictureSelectorDialog$lambda$16(Ref.ObjectRef bottomDialog, View view) {
        Intrinsics.checkNotNullParameter(bottomDialog, "$bottomDialog");
        ((BottomDialog) bottomDialog.element).dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showPictureSelectorDialog$lambda$17(UserProfileActivity this$0, Ref.ObjectRef bottomDialog, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(bottomDialog, "$bottomDialog");
        Activity activity = this$0.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        PermissionUtilKt.requestCameraPermission((FragmentActivity) activity, this$0.new CameraPermissionCallback());
        ((BottomDialog) bottomDialog.element).dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showPictureSelectorDialog$lambda$18(UserProfileActivity this$0, Ref.ObjectRef bottomDialog, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(bottomDialog, "$bottomDialog");
        this$0.toAlbum();
        ((BottomDialog) bottomDialog.element).dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showWeightDialog$lambda$10(UserProfileActivity this$0, int i, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!z2) {
            this$0.setMetric(z);
            return;
        }
        XLog.i(Integer.valueOf(i));
        if (z) {
            this$0.userEntity.setWeight(i);
            this$0.userEntity.setWeightLbs(MetricUtilsKt.kgToLbs(i));
            XLog.i(Float.valueOf(MetricUtilsKt.kgToLbs(i)));
        } else {
            this$0.userEntity.setWeightLbs(i);
            this$0.userEntity.setWeight(MetricUtilsKt.lbsToKg(i));
            XLog.i(Float.valueOf(MetricUtilsKt.lbsToKg(i)));
        }
        this$0.refreshHeightAndWeight();
    }

    private final void toAlbum() {
        this.imagePicker.startGallery(this, this.callback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void toCustomCamera() {
        this.imagePicker.startCamera(this, this.callback);
    }

    @NotNull
    public final ImagePicker.Callback getCallback() {
        return this.callback;
    }

    @NotNull
    public final UserEntity getUserEntity() {
        return this.userEntity;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        this.imagePicker.onActivityResult(this, requestCode, resultCode, data);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityUserProfileBinding activityUserProfileBindingInflate = ActivityUserProfileBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityUserProfileBindingInflate, "inflate(...)");
        this.binding = activityUserProfileBindingInflate;
        if (activityUserProfileBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityUserProfileBindingInflate = null;
        }
        ConstraintLayout root = activityUserProfileBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        XLog.i("onPause");
        try {
            BottomHeightWeightDialog bottomHeightWeightDialog = this.heightDialog;
            EditTextDialog editTextDialog = null;
            if (bottomHeightWeightDialog == null) {
                Intrinsics.throwUninitializedPropertyAccessException("heightDialog");
                bottomHeightWeightDialog = null;
            }
            bottomHeightWeightDialog.dismiss();
            BottomHeightWeightDialog bottomHeightWeightDialog2 = this.bottomDialog;
            if (bottomHeightWeightDialog2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomDialog");
                bottomHeightWeightDialog2 = null;
            }
            bottomHeightWeightDialog2.dismiss();
            BottomBirthdayDialog bottomBirthdayDialog = this.birthdayDialog;
            if (bottomBirthdayDialog == null) {
                Intrinsics.throwUninitializedPropertyAccessException("birthdayDialog");
                bottomBirthdayDialog = null;
            }
            bottomBirthdayDialog.dismiss();
            BottomListDialog bottomListDialog = this.genderDialog;
            if (bottomListDialog == null) {
                Intrinsics.throwUninitializedPropertyAccessException("genderDialog");
                bottomListDialog = null;
            }
            bottomListDialog.dismiss();
            EditTextDialog editTextDialog2 = this.nickNameDialog;
            if (editTextDialog2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nickNameDialog");
            } else {
                editTextDialog = editTextDialog2;
            }
            editTextDialog.dismiss();
        } catch (Exception unused) {
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ActivityUserProfileBinding activityUserProfileBinding = null;
        if (UserConfig.INSTANCE.getInstance().getLoginStatus()) {
            ActivityUserProfileBinding activityUserProfileBinding2 = this.binding;
            if (activityUserProfileBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityUserProfileBinding2 = null;
            }
            ViewKt.visible(activityUserProfileBinding2.e);
            ActivityUserProfileBinding activityUserProfileBinding3 = this.binding;
            if (activityUserProfileBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityUserProfileBinding3 = null;
            }
            ViewKt.visible(activityUserProfileBinding3.b);
            ActivityUserProfileBinding activityUserProfileBinding4 = this.binding;
            if (activityUserProfileBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityUserProfileBinding4 = null;
            }
            ViewKt.visible(activityUserProfileBinding4.u);
            ActivityUserProfileBinding activityUserProfileBinding5 = this.binding;
            if (activityUserProfileBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityUserProfileBinding5 = null;
            }
            ViewKt.visible(activityUserProfileBinding5.o);
            ActivityUserProfileBinding activityUserProfileBinding6 = this.binding;
            if (activityUserProfileBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityUserProfileBinding6 = null;
            }
            ViewKt.gone(activityUserProfileBinding6.c);
            ActivityUserProfileBinding activityUserProfileBinding7 = this.binding;
            if (activityUserProfileBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityUserProfileBinding = activityUserProfileBinding7;
            }
            ViewKt.gone(activityUserProfileBinding.d);
        } else {
            ActivityUserProfileBinding activityUserProfileBinding8 = this.binding;
            if (activityUserProfileBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityUserProfileBinding8 = null;
            }
            ViewKt.gone(activityUserProfileBinding8.e);
            ActivityUserProfileBinding activityUserProfileBinding9 = this.binding;
            if (activityUserProfileBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityUserProfileBinding9 = null;
            }
            ViewKt.gone(activityUserProfileBinding9.b);
            ActivityUserProfileBinding activityUserProfileBinding10 = this.binding;
            if (activityUserProfileBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityUserProfileBinding10 = null;
            }
            ViewKt.gone(activityUserProfileBinding10.u);
            ActivityUserProfileBinding activityUserProfileBinding11 = this.binding;
            if (activityUserProfileBinding11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityUserProfileBinding11 = null;
            }
            ViewKt.gone(activityUserProfileBinding11.o);
            ActivityUserProfileBinding activityUserProfileBinding12 = this.binding;
            if (activityUserProfileBinding12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityUserProfileBinding12 = null;
            }
            ViewKt.visible(activityUserProfileBinding12.c);
            ActivityUserProfileBinding activityUserProfileBinding13 = this.binding;
            if (activityUserProfileBinding13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityUserProfileBinding = activityUserProfileBinding13;
            }
            ViewKt.visible(activityUserProfileBinding.d);
        }
        getViewModel().queryUserByUidUI();
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new AnonymousClass1(null), 3, null);
    }

    public final void setCallback(@NotNull ImagePicker.Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "<set-?>");
        this.callback = callback;
    }

    public final void setNickNameDialog(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        EditTextDialog editTextDialog = new EditTextDialog(this, text);
        this.nickNameDialog = editTextDialog;
        editTextDialog.setOnTextConfirmListener(new EditTextDialog.OnTextConfirmListener() { // from class: com.realsil.sdk.bbpro.d8.k
            @Override // com.qcwireless.smart.base.dialog.EditTextDialog.OnTextConfirmListener
            public final void OnConfirm(String str) {
                UserProfileActivity.setNickNameDialog$lambda$13(this.a, str);
            }
        });
        EditTextDialog editTextDialog2 = this.nickNameDialog;
        if (editTextDialog2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nickNameDialog");
            editTextDialog2 = null;
        }
        editTextDialog2.show();
    }

    public final void setUserEntity(@NotNull UserEntity userEntity) {
        Intrinsics.checkNotNullParameter(userEntity, "<set-?>");
        this.userEntity = userEntity;
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        showLoadingDialogTimeout(1000);
        getViewModel().queryUserByUidUI();
        getViewModel().initDialogData();
        setMetric(UserConfig.INSTANCE.getInstance().getMetric());
        ActivityUserProfileBinding activityUserProfileBinding = this.binding;
        if (activityUserProfileBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityUserProfileBinding = null;
        }
        activityUserProfileBinding.k.h.setText(getString(R.string.qc_text_151));
        ViewKt.visible(activityUserProfileBinding.k.g);
        activityUserProfileBinding.k.g.setText(getString(R.string.qc_text_79));
        activityUserProfileBinding.e.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.d8.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserProfileActivity.setupViews$lambda$5$lambda$0(this.a, view);
            }
        });
        activityUserProfileBinding.r.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.mine.ucenter.UserProfileActivity$setupViews$1$2
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                this.a.showHeightDialog();
            }
        });
        activityUserProfileBinding.t.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.mine.ucenter.UserProfileActivity$setupViews$1$3
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                this.a.showWeightDialog();
            }
        });
        activityUserProfileBinding.p.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.mine.ucenter.UserProfileActivity$setupViews$1$4
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) throws ParseException {
                this.a.showBirthdayDialog();
            }
        });
        activityUserProfileBinding.q.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.mine.ucenter.UserProfileActivity$setupViews$1$5
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                this.a.showGenderDialog();
            }
        });
        activityUserProfileBinding.u.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.mine.ucenter.UserProfileActivity$setupViews$1$6
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                if (NetWorkUtils.INSTANCE.isNetworkAvailable(this.a)) {
                    this.a.showLogOffDialog();
                    return;
                }
                String string = this.a.getString(R.string.qc_text_223);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                GlobalKt.showToast$default(string, 0, 1, null);
            }
        });
        activityUserProfileBinding.s.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.mine.ucenter.UserProfileActivity$setupViews$1$7
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                UserProfileActivity userProfileActivity = this.a;
                String nickName = userProfileActivity.getUserEntity().getNickName();
                if (nickName.length() == 0) {
                    UserConfig.Companion companion = UserConfig.INSTANCE;
                    nickName = companion.getInstance().getLoginStatus() ? StringExtKt.emailPreName(companion.getInstance().getUserEmail()) : "";
                }
                userProfileActivity.setNickNameDialog(nickName);
            }
        });
        activityUserProfileBinding.b.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.d8.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserProfileActivity.setupViews$lambda$5$lambda$1(this.a, view);
            }
        });
        activityUserProfileBinding.c.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.d8.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserProfileActivity.setupViews$lambda$5$lambda$2(this.a, view);
            }
        });
        activityUserProfileBinding.d.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.d8.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserProfileActivity.setupViews$lambda$5$lambda$3(this.a, view);
            }
        });
        activityUserProfileBinding.k.g.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.d8.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserProfileActivity.setupViews$lambda$5$lambda$4(this.a, view);
            }
        });
        LiveData<UserProfileViewModel.ProfileUI> uiState = getViewModel().getUiState();
        final Function1<UserProfileViewModel.ProfileUI, Unit> function1 = new Function1<UserProfileViewModel.ProfileUI, Unit>() { // from class: com.qcwireless.smart.ui.mine.ucenter.UserProfileActivity.setupViews.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(UserProfileViewModel.ProfileUI profileUI) throws ParseException {
                invoke2(profileUI);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(UserProfileViewModel.ProfileUI profileUI) throws ParseException {
                ActivityUserProfileBinding activityUserProfileBinding2 = UserProfileActivity.this.binding;
                if (activityUserProfileBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityUserProfileBinding2 = null;
                }
                UserProfileActivity userProfileActivity = UserProfileActivity.this;
                userProfileActivity.setUserEntity(profileUI.getEntity());
                UserConfig.Companion companion = UserConfig.INSTANCE;
                if (companion.getInstance().getLoginStatus()) {
                    activityUserProfileBinding2.n.setText(companion.getInstance().getUserEmail());
                    QSettingItem qSettingItem = activityUserProfileBinding2.s;
                    String nick = profileUI.getNick();
                    if (nick.length() == 0) {
                        nick = StringExtKt.emailPreName(companion.getInstance().getUserEmail());
                    }
                    qSettingItem.setRightText(nick);
                } else {
                    activityUserProfileBinding2.s.setRightText("");
                    activityUserProfileBinding2.n.setText("");
                }
                if (userProfileActivity.getUserEntity().getGender() == 0) {
                    userProfileActivity.getUserEntity().setGender(1);
                }
                XLog.i(Integer.valueOf(profileUI.getGender()));
                int gender = profileUI.getGender();
                if (gender == 1) {
                    activityUserProfileBinding2.q.setRightText(userProfileActivity.getString(R.string.qc_text_152));
                } else if (gender == 2) {
                    activityUserProfileBinding2.q.setRightText(userProfileActivity.getString(R.string.qc_text_153));
                } else if (gender == 3) {
                    activityUserProfileBinding2.q.setRightText(userProfileActivity.getString(R.string.qc_text_6666039));
                }
                XLog.i("头像：" + profileUI.getEntity().getAvatarUrl());
                if (profileUI.getEntity().getAvatarUrl().length() > 0) {
                    ImageFilterView ivAvatar = activityUserProfileBinding2.g;
                    Intrinsics.checkNotNullExpressionValue(ivAvatar, "ivAvatar");
                    String avatarUrl = profileUI.getEntity().getAvatarUrl();
                    Boolean bool = Boolean.TRUE;
                    ImageExtKt.displayImage(ivAvatar, avatarUrl, (254 & 2) != 0 ? false : false, (254 & 4) != 0 ? null : null, (254 & 8) != 0 ? null : null, (254 & 16) != 0 ? null : null, (254 & 32) != 0 ? null : bool, (254 & 64) != 0 ? null : bool, (254 & 128) == 0 ? null : null);
                } else {
                    ImageFilterView ivAvatar2 = activityUserProfileBinding2.g;
                    Intrinsics.checkNotNullExpressionValue(ivAvatar2, "ivAvatar");
                    String localAvatarUrl = profileUI.getEntity().getLocalAvatarUrl();
                    Boolean bool2 = Boolean.TRUE;
                    ImageExtKt.displayImage(ivAvatar2, localAvatarUrl, (254 & 2) != 0 ? false : false, (254 & 4) != 0 ? null : null, (254 & 8) != 0 ? null : null, (254 & 16) != 0 ? null : null, (254 & 32) != 0 ? null : bool2, (254 & 64) != 0 ? null : bool2, (254 & 128) == 0 ? null : null);
                }
                String birthday = profileUI.getBirthday();
                if (birthday.length() == 0) {
                    birthday = new DateUtil().getYyyyMMDate();
                    Intrinsics.checkNotNullExpressionValue(birthday, "getYyyyMMDate(...)");
                }
                DateUtil dateUtil = DateUtil.parse(birthday, DateUtil.DateFormater.yyyyMM);
                QSettingItem qSettingItem2 = activityUserProfileBinding2.p;
                QcDateUtil getInstance = QcDateUtil.INSTANCE.getGetInstance();
                Intrinsics.checkNotNull(dateUtil);
                qSettingItem2.setRightText(getInstance.localDateNoDayFormat(dateUtil));
                if (userProfileActivity.getMetric()) {
                    activityUserProfileBinding2.t.setRightText(profileUI.getWeight() + "kg");
                    activityUserProfileBinding2.r.setRightText(profileUI.getHeight() + "cm");
                    return;
                }
                int iCmToIn = MetricUtilsKt.cmToIn(profileUI.getHeight());
                activityUserProfileBinding2.r.setRightText((iCmToIn / 12) + "ft" + (iCmToIn % 12) + "in");
                activityUserProfileBinding2.t.setRightText(profileUI.getWeightLbs() + "lbs");
                userProfileActivity.getUserEntity().setWeightLbs(profileUI.getWeightLbs());
            }
        };
        uiState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.d8.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                UserProfileActivity.setupViews$lambda$6(function1, obj);
            }
        });
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new AnonymousClass3(null), 3, null);
    }

    public final void showBirthdayDialog() throws ParseException {
        String birthday = this.userEntity.getBirthday();
        if (birthday.length() == 0) {
            birthday = new DateUtil().getY_M_D();
            Intrinsics.checkNotNullExpressionValue(birthday, "getY_M_D(...)");
        }
        DateUtil dateUtil = DateUtil.parse(birthday, DateUtil.DateFormater.yyyyMM);
        BottomBirthdayDialog bottomBirthdayDialogCreate = new BottomBirthdayDialog.Builder(getActivity()).create();
        Intrinsics.checkNotNullExpressionValue(bottomBirthdayDialogCreate, "create(...)");
        this.birthdayDialog = bottomBirthdayDialogCreate;
        BottomBirthdayDialog bottomBirthdayDialog = null;
        if (bottomBirthdayDialogCreate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("birthdayDialog");
            bottomBirthdayDialogCreate = null;
        }
        bottomBirthdayDialogCreate.initData(this);
        BottomBirthdayDialog bottomBirthdayDialog2 = this.birthdayDialog;
        if (bottomBirthdayDialog2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("birthdayDialog");
            bottomBirthdayDialog2 = null;
        }
        bottomBirthdayDialog2.setDialogTitle(getString(R.string.qc_text_144));
        BottomBirthdayDialog bottomBirthdayDialog3 = this.birthdayDialog;
        if (bottomBirthdayDialog3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("birthdayDialog");
            bottomBirthdayDialog3 = null;
        }
        bottomBirthdayDialog3.setListener(new BottomBirthdayDialog.DialogSaveClickListener() { // from class: com.realsil.sdk.bbpro.d8.r
            @Override // com.qcwireless.smart.base.dialog.BottomBirthdayDialog.DialogSaveClickListener
            public final void itemClick(int i, int i2) {
                UserProfileActivity.showBirthdayDialog$lambda$11(this.a, i, i2);
            }
        });
        BottomBirthdayDialog bottomBirthdayDialog4 = this.birthdayDialog;
        if (bottomBirthdayDialog4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("birthdayDialog");
            bottomBirthdayDialog4 = null;
        }
        bottomBirthdayDialog4.setCurrItem(dateUtil.getYear(), dateUtil.getMonth());
        BottomBirthdayDialog bottomBirthdayDialog5 = this.birthdayDialog;
        if (bottomBirthdayDialog5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("birthdayDialog");
        } else {
            bottomBirthdayDialog = bottomBirthdayDialog5;
        }
        bottomBirthdayDialog.show();
    }

    public final void showGenderDialog() {
        int gender = this.userEntity.getGender();
        getViewModel().getGenderList().clear();
        getViewModel().getGenderList().add(0, new ListDataBean(GlobalKt.getString(R.string.qc_text_152), gender == 1));
        getViewModel().getGenderList().add(1, new ListDataBean(GlobalKt.getString(R.string.qc_text_153), gender == 2));
        BottomListDialog bottomListDialogCreate = new BottomListDialog.Builder(getActivity()).create();
        Intrinsics.checkNotNullExpressionValue(bottomListDialogCreate, "create(...)");
        this.genderDialog = bottomListDialogCreate;
        BottomListDialog bottomListDialog = null;
        if (bottomListDialogCreate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genderDialog");
            bottomListDialogCreate = null;
        }
        bottomListDialogCreate.show();
        BottomListDialog bottomListDialog2 = this.genderDialog;
        if (bottomListDialog2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genderDialog");
            bottomListDialog2 = null;
        }
        bottomListDialog2.initView();
        BottomListDialog bottomListDialog3 = this.genderDialog;
        if (bottomListDialog3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genderDialog");
            bottomListDialog3 = null;
        }
        bottomListDialog3.setSubTitle(getString(R.string.qc_text_154));
        BottomListDialog bottomListDialog4 = this.genderDialog;
        if (bottomListDialog4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genderDialog");
            bottomListDialog4 = null;
        }
        bottomListDialog4.setData(getViewModel().getGenderList());
        BottomListDialog bottomListDialog5 = this.genderDialog;
        if (bottomListDialog5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genderDialog");
        } else {
            bottomListDialog = bottomListDialog5;
        }
        bottomListDialog.setListener(new BottomListDialog.DialogItemClickListener() { // from class: com.realsil.sdk.bbpro.d8.c
            @Override // com.qcwireless.smart.base.dialog.BottomListDialog.DialogItemClickListener
            public final void onSelected(int i) {
                UserProfileActivity.showGenderDialog$lambda$12(this.a, i);
            }
        });
    }

    public final void showHeightDialog() {
        BottomHeightWeightDialog bottomHeightWeightDialog;
        BottomHeightWeightDialog bottomHeightWeightDialogCreate = new BottomHeightWeightDialog.Builder(getActivity()).create();
        Intrinsics.checkNotNullExpressionValue(bottomHeightWeightDialogCreate, "create(...)");
        this.heightDialog = bottomHeightWeightDialogCreate;
        BottomHeightWeightDialog bottomHeightWeightDialog2 = null;
        if (bottomHeightWeightDialogCreate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("heightDialog");
            bottomHeightWeightDialog = null;
        } else {
            bottomHeightWeightDialog = bottomHeightWeightDialogCreate;
        }
        bottomHeightWeightDialog.initData(this, getViewModel().getMHeightList(), getViewModel().getIHeightList(), getMetric(), true);
        BottomHeightWeightDialog bottomHeightWeightDialog3 = this.heightDialog;
        if (bottomHeightWeightDialog3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("heightDialog");
            bottomHeightWeightDialog3 = null;
        }
        bottomHeightWeightDialog3.setDialogTitle(getString(R.string.qc_text_145));
        BottomHeightWeightDialog bottomHeightWeightDialog4 = this.heightDialog;
        if (bottomHeightWeightDialog4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("heightDialog");
            bottomHeightWeightDialog4 = null;
        }
        bottomHeightWeightDialog4.setListener(new BottomHeightWeightDialog.DialogSaveClickListener() { // from class: com.realsil.sdk.bbpro.d8.o
            @Override // com.qcwireless.smart.base.dialog.BottomHeightWeightDialog.DialogSaveClickListener
            public final void itemClick(int i, boolean z, boolean z2) {
                UserProfileActivity.showHeightDialog$lambda$9(this.a, i, z, z2);
            }
        });
        BottomHeightWeightDialog bottomHeightWeightDialog5 = this.heightDialog;
        if (bottomHeightWeightDialog5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("heightDialog");
            bottomHeightWeightDialog5 = null;
        }
        bottomHeightWeightDialog5.setCurrItem((int) this.userEntity.getHeight(), getMetric());
        BottomHeightWeightDialog bottomHeightWeightDialog6 = this.heightDialog;
        if (bottomHeightWeightDialog6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("heightDialog");
        } else {
            bottomHeightWeightDialog2 = bottomHeightWeightDialog6;
        }
        bottomHeightWeightDialog2.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.qcwireless.smart.base.dialog.BottomDialog] */
    public final void showLogOffDialog() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        BottomDialog.Builder builder = new BottomDialog.Builder(getActivity());
        builder.setContentView(R.layout.layout_dialog_log_off);
        ?? Create = builder.create();
        objectRef.element = Create;
        Create.show();
        View contentView = ((BottomDialog) objectRef.element).getContentView();
        Intrinsics.checkNotNullExpressionValue(contentView, "getContentView(...)");
        TextView textView = (TextView) contentView.findViewById(R.id.tv_dialog_cancel);
        TextView textView2 = (TextView) contentView.findViewById(R.id.tv_dialog_confirm);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.d8.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserProfileActivity.showLogOffDialog$lambda$14(objectRef, view);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.d8.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserProfileActivity.showLogOffDialog$lambda$15(this.a, objectRef, view);
            }
        });
    }

    public final void showWeightDialog() {
        BottomHeightWeightDialog bottomHeightWeightDialog;
        BottomHeightWeightDialog bottomHeightWeightDialogCreate = new BottomHeightWeightDialog.Builder(getActivity()).create();
        Intrinsics.checkNotNullExpressionValue(bottomHeightWeightDialogCreate, "create(...)");
        this.bottomDialog = bottomHeightWeightDialogCreate;
        BottomHeightWeightDialog bottomHeightWeightDialog2 = null;
        if (bottomHeightWeightDialogCreate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomDialog");
            bottomHeightWeightDialog = null;
        } else {
            bottomHeightWeightDialog = bottomHeightWeightDialogCreate;
        }
        bottomHeightWeightDialog.initData(this, getViewModel().getMWeightList(), getViewModel().getIWeightList(), getMetric(), false);
        BottomHeightWeightDialog bottomHeightWeightDialog3 = this.bottomDialog;
        if (bottomHeightWeightDialog3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomDialog");
            bottomHeightWeightDialog3 = null;
        }
        bottomHeightWeightDialog3.setDialogTitle(getString(R.string.qc_text_146));
        BottomHeightWeightDialog bottomHeightWeightDialog4 = this.bottomDialog;
        if (bottomHeightWeightDialog4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomDialog");
            bottomHeightWeightDialog4 = null;
        }
        bottomHeightWeightDialog4.setListener(new BottomHeightWeightDialog.DialogSaveClickListener() { // from class: com.realsil.sdk.bbpro.d8.j
            @Override // com.qcwireless.smart.base.dialog.BottomHeightWeightDialog.DialogSaveClickListener
            public final void itemClick(int i, boolean z, boolean z2) {
                UserProfileActivity.showWeightDialog$lambda$10(this.a, i, z, z2);
            }
        });
        if (getMetric()) {
            BottomHeightWeightDialog bottomHeightWeightDialog5 = this.bottomDialog;
            if (bottomHeightWeightDialog5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomDialog");
                bottomHeightWeightDialog5 = null;
            }
            bottomHeightWeightDialog5.setCurrItem((int) this.userEntity.getWeight(), getMetric());
        } else {
            BottomHeightWeightDialog bottomHeightWeightDialog6 = this.bottomDialog;
            if (bottomHeightWeightDialog6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomDialog");
                bottomHeightWeightDialog6 = null;
            }
            bottomHeightWeightDialog6.setCurrItem(this.userEntity.getWeightLbs(), getMetric());
        }
        BottomHeightWeightDialog bottomHeightWeightDialog7 = this.bottomDialog;
        if (bottomHeightWeightDialog7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomDialog");
        } else {
            bottomHeightWeightDialog2 = bottomHeightWeightDialog7;
        }
        bottomHeightWeightDialog2.show();
    }
}
