package com.qcwireless.smart.ui.friends;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.utils.widget.ImageFilterView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.elvishew.xlog.Logger;
import com.elvishew.xlog.XLog;
import com.google.android.gms.common.Scopes;
import com.google.firebase.messaging.Constants;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.BottomDialog;
import com.qcwireless.smart.base.dialog.CommonDialog;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.MetricUtilsKt;
import com.qcwireless.smart.base.utils.MoshiUtils;
import com.qcwireless.smart.base.utils.TypeToken;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityFriendsHomeBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.ext.StringExtKt;
import com.qcwireless.smart.ui.base.imagepicker.ImagePicker;
import com.qcwireless.smart.ui.base.imagepicker.cropper.CropImage;
import com.qcwireless.smart.ui.base.imagepicker.cropper.CropImageView;
import com.qcwireless.smart.ui.base.view.QDateSwitchView;
import com.qcwireless.smart.ui.device.week.adapter.WeekDayAdapter;
import com.qcwireless.smart.ui.friends.FriendHomeActivity;
import com.qcwireless.smart.ui.friends.LoverHealthActivity;
import com.qcwireless.smart.ui.friends.adapter.WeekDaySelectAdapter;
import com.qcwireless.smart.ui.friends.event.RefreshFriendBgEvent;
import com.qcwireless.smart.ui.friends.event.RefreshFriendEvent;
import com.qcwireless.smart.ui.friends.event.RefreshLikeEvent;
import com.qcwireless.smart.ui.friends.ext.ImageExtKt;
import com.qcwireless.smart.ui.friends.model.FriendStepModel;
import com.qcwireless.smart.ui.friends.model.FriendUserModel;
import com.qcwireless.smart.ui.friends.util.ShareImageGenerator;
import com.qcwireless.smart.ui.friends.vm.LoverInviteVM;
import com.qcwireless.smart.ui.home.healthy.bean.LunchSleepBean;
import com.qcwireless.smart.ui.home.healthy.bean.LunchSleepData;
import com.qcwireless.smart.ui.home.healthy.bean.SleepData;
import com.qcwireless.smart.ui.home.step.bean.WeekDayTag;
import com.squareup.moshi.JsonAdapter;
import java.io.File;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 <2\u00020\u0001:\u0001<B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010$\u001a\u00020%H\u0002J\b\u0010&\u001a\u00020\u0010H\u0016J\b\u0010'\u001a\u00020%H\u0002J\"\u0010(\u001a\u00020%2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020*2\b\u0010,\u001a\u0004\u0018\u00010-H\u0014J\u0012\u0010.\u001a\u00020%2\b\u0010/\u001a\u0004\u0018\u000100H\u0014J\b\u00101\u001a\u00020%H\u0014J\b\u00102\u001a\u00020%H\u0014J0\u00103\u001a\u00020%2\u0006\u00104\u001a\u00020#2\u0006\u00105\u001a\u00020#2\u0006\u00106\u001a\u00020*2\u0006\u00107\u001a\u00020*2\u0006\u00108\u001a\u00020#H\u0002J\b\u00109\u001a\u00020%H\u0002J\b\u0010:\u001a\u00020%H\u0002J\b\u0010;\u001a\u00020%H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001bR\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lcom/qcwireless/smart/ui/friends/FriendHomeActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "()V", "binding", "Lcom/qcwireless/smart/databinding/ActivityFriendsHomeBinding;", "callback", "Lcom/qcwireless/smart/ui/base/imagepicker/ImagePicker$Callback;", "getCallback", "()Lcom/qcwireless/smart/ui/base/imagepicker/ImagePicker$Callback;", "setCallback", "(Lcom/qcwireless/smart/ui/base/imagepicker/ImagePicker$Callback;)V", "date", "Lcom/oudmon/qc_utils/date/DateUtil;", "imagePicker", "Lcom/qcwireless/smart/ui/base/imagepicker/ImagePicker;", "isLike", "", "()Z", "setLike", "(Z)V", "isMine", "setMine", "mModel", "Lcom/qcwireless/smart/ui/friends/model/FriendStepModel;", "mViewModel", "Lcom/qcwireless/smart/ui/friends/vm/LoverInviteVM;", "getMViewModel", "()Lcom/qcwireless/smart/ui/friends/vm/LoverInviteVM;", "mViewModel$delegate", "Lkotlin/Lazy;", "shareJob", "Lkotlinx/coroutines/Job;", "tagAdapter", "Lcom/qcwireless/smart/ui/friends/adapter/WeekDaySelectAdapter;", "uid", "", "initView", "", "isFullScreen", "observer", "onActivityResult", "requestCode", "", "resultCode", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Landroid/content/Intent;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onPause", "setupViews", "shareStepImage", "name", Scopes.EMAIL, "ranking", "step", "bgUrl", "showPictureSelectorDialog", "toAlbum", "toCustomCamera", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFriendHomeActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FriendHomeActivity.kt\ncom/qcwireless/smart/ui/friends/FriendHomeActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n+ 4 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n+ 5 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,751:1\n54#2,3:752\n99#3:755\n33#4:756\n85#4:757\n16#5,9:758\n25#5,2:768\n86#5,38:770\n27#5:808\n1#6:767\n*S KotlinDebug\n*F\n+ 1 FriendHomeActivity.kt\ncom/qcwireless/smart/ui/friends/FriendHomeActivity\n*L\n64#1:752,3\n86#1:755\n86#1:756\n86#1:757\n739#1:758,9\n739#1:768,2\n739#1:770,38\n739#1:808\n739#1:767\n*E\n"})
public final class FriendHomeActivity extends BaseActivity {

    @NotNull
    public static final String DATA_MODEL = "data_model";
    private ActivityFriendsHomeBinding binding;

    @NotNull
    private ImagePicker.Callback callback;

    @NotNull
    private DateUtil date;

    @NotNull
    private final ImagePicker imagePicker = new ImagePicker();
    private boolean isLike;
    private boolean isMine;

    @Nullable
    private FriendStepModel mModel;

    /* JADX INFO: renamed from: mViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mViewModel;

    @Nullable
    private Job shareJob;
    private WeekDaySelectAdapter tagAdapter;

    @Nullable
    private String uid;

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.FriendHomeActivity$shareStepImage$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.FriendHomeActivity$shareStepImage$1", f = "FriendHomeActivity.kt", i = {}, l = {340}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $bgUrl;
        final /* synthetic */ String $email;
        final /* synthetic */ String $name;
        final /* synthetic */ int $ranking;
        final /* synthetic */ int $step;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, String str2, int i, int i2, String str3, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$name = str;
            this.$email = str2;
            this.$ranking = i;
            this.$step = i2;
            this.$bgUrl = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return FriendHomeActivity.this.new AnonymousClass1(this.$name, this.$email, this.$ranking, this.$step, this.$bgUrl, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Unit unit;
            Unit unit2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ShareImageGenerator shareImageGenerator = ShareImageGenerator.INSTANCE;
                FriendHomeActivity friendHomeActivity = FriendHomeActivity.this;
                String str = this.$name;
                String str2 = this.$email;
                int i2 = this.$ranking;
                int i3 = this.$step;
                String str3 = this.$bgUrl;
                this.label = 1;
                obj = shareImageGenerator.generateShareImageNet(friendHomeActivity, str, str2, i2, i3, str3, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Bitmap bitmap = (Bitmap) obj;
            if (bitmap != null) {
                FriendHomeActivity friendHomeActivity2 = FriendHomeActivity.this;
                Uri uriSaveBitmapToFile = ShareImageGenerator.INSTANCE.saveBitmapToFile(friendHomeActivity2, bitmap);
                if (uriSaveBitmapToFile != null) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("image/png");
                    intent.putExtra("android.intent.extra.STREAM", uriSaveBitmapToFile);
                    intent.addFlags(1);
                    friendHomeActivity2.startActivity(Intent.createChooser(intent, friendHomeActivity2.getString(R.string.friends_text_69)));
                    unit2 = Unit.a;
                } else {
                    unit2 = null;
                }
                if (unit2 == null) {
                    String string = friendHomeActivity2.getString(R.string.friends_text_70);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    GlobalKt.showToast$default(string, 0, 1, null);
                }
                unit = Unit.a;
            } else {
                unit = null;
            }
            if (unit == null) {
                String string2 = FriendHomeActivity.this.getString(R.string.friends_text_70);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                GlobalKt.showToast$default(string2, 0, 1, null);
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    public FriendHomeActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.mViewModel = LazyKt.lazy(new Function0<LoverInviteVM>() { // from class: com.qcwireless.smart.ui.friends.FriendHomeActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.friends.vm.LoverInviteVM] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final LoverInviteVM invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(LoverInviteVM.class), qualifier, b);
            }
        });
        this.date = new DateUtil();
        this.callback = new ImagePicker.Callback() { // from class: com.qcwireless.smart.ui.friends.FriendHomeActivity$callback$1
            @Override // com.qcwireless.smart.ui.base.imagepicker.ImagePicker.Callback
            public void cropConfig(@NotNull CropImage.ActivityBuilder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                super.cropConfig(builder);
                builder.setMultiTouchEnabled(false).setGuidelines(CropImageView.Guidelines.OFF).setCropShape(CropImageView.CropShape.RECTANGLE).setAspectRatio(1, 1);
            }

            @Override // com.qcwireless.smart.ui.base.imagepicker.ImagePicker.Callback
            public void onCropImage(@Nullable Uri imageUri) {
                if (imageUri != null) {
                    XLog.i("开始上传图片：" + imageUri.getPath());
                    ActivityFriendsHomeBinding activityFriendsHomeBinding = this.this$0.binding;
                    if (activityFriendsHomeBinding == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityFriendsHomeBinding = null;
                    }
                    ImageView imageView = activityFriendsHomeBinding.m;
                    String path = imageUri.getPath();
                    int i = R.color.bg_friend_user_home_default;
                    Intrinsics.checkNotNull(imageView);
                    ImageExtKt.displayImage(imageView, path, (254 & 2) != 0 ? false : false, (254 & 4) != 0 ? null : null, (254 & 8) != 0 ? null : Integer.valueOf(i), (254 & 16) != 0 ? null : Integer.valueOf(i), (254 & 32) != 0 ? null : null, (254 & 64) != 0 ? null : null, (254 & 128) == 0 ? null : null);
                    ActivityFriendsHomeBinding activityFriendsHomeBinding2 = this.this$0.binding;
                    if (activityFriendsHomeBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityFriendsHomeBinding2 = null;
                    }
                    ViewKt.gone(activityFriendsHomeBinding2.G);
                    ActivityFriendsHomeBinding activityFriendsHomeBinding3 = this.this$0.binding;
                    if (activityFriendsHomeBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityFriendsHomeBinding3 = null;
                    }
                    ViewKt.gone(activityFriendsHomeBinding3.H);
                    String path2 = imageUri.getPath();
                    if (path2 == null || path2.length() == 0) {
                        String string = this.this$0.getString(R.string.friends_text_60);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        GlobalKt.showToast$default(string, 0, 1, null);
                    } else {
                        LoverInviteVM mViewModel = this.this$0.getMViewModel();
                        String path3 = imageUri.getPath();
                        Intrinsics.checkNotNull(path3);
                        mViewModel.uploadBgImage(new File(path3));
                    }
                }
            }

            @Override // com.qcwireless.smart.ui.base.imagepicker.ImagePicker.Callback
            public void onPickImage(@Nullable Uri imageUri) {
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LoverInviteVM getMViewModel() {
        return (LoverInviteVM) this.mViewModel.getValue();
    }

    private final void initView() {
        String strEmailPreName;
        FriendUserModel friendUserModel;
        String uid;
        String email;
        final ActivityFriendsHomeBinding activityFriendsHomeBinding = this.binding;
        ActivityFriendsHomeBinding activityFriendsHomeBinding2 = null;
        if (activityFriendsHomeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFriendsHomeBinding = null;
        }
        int whatDayRing = DateUtil.getWhatDayRing(new DateUtil().getUnixTimestamp());
        LoverInviteVM mViewModel = getMViewModel();
        DateUtil dateUtilFirstDayOfWeekRing = DateUtil.firstDayOfWeekRing(this.date);
        Intrinsics.checkNotNullExpressionValue(dateUtilFirstDayOfWeekRing, "firstDayOfWeekRing(...)");
        mViewModel.queryTagData(dateUtilFirstDayOfWeekRing, whatDayRing);
        this.tagAdapter = new WeekDaySelectAdapter(this, getMViewModel().getWeekTagList());
        boolean z = false;
        activityFriendsHomeBinding.n.showCalendarView(false);
        FriendStepModel friendStepModel = this.mModel;
        String nickname = friendStepModel != null ? friendStepModel.getNickname() : null;
        if (nickname == null || nickname.length() == 0) {
            FriendStepModel friendStepModel2 = this.mModel;
            strEmailPreName = StringExtKt.emailPreName(friendStepModel2 != null ? friendStepModel2.getEmail() : null);
        } else {
            FriendStepModel friendStepModel3 = this.mModel;
            strEmailPreName = friendStepModel3 != null ? friendStepModel3.getNickname() : null;
        }
        if (this.isMine) {
            ViewKt.gone(activityFriendsHomeBinding.v);
            ActivityFriendsHomeBinding activityFriendsHomeBinding3 = this.binding;
            if (activityFriendsHomeBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityFriendsHomeBinding3 = null;
            }
            activityFriendsHomeBinding3.p.h.setText(getString(R.string.friends_text_46));
            ActivityFriendsHomeBinding activityFriendsHomeBinding4 = this.binding;
            if (activityFriendsHomeBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityFriendsHomeBinding4 = null;
            }
            activityFriendsHomeBinding4.F.setText(strEmailPreName);
            ActivityFriendsHomeBinding activityFriendsHomeBinding5 = this.binding;
            if (activityFriendsHomeBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityFriendsHomeBinding5 = null;
            }
            ImageView imageView = activityFriendsHomeBinding5.p.f;
            ViewKt.visible(imageView);
            imageView.setImageResource(R.mipmap.ic_share);
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.f6.v
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FriendHomeActivity.initView$lambda$7$lambda$1$lambda$0(this.a, view);
                }
            });
            activityFriendsHomeBinding.m.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.f6.w
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FriendHomeActivity.initView$lambda$7$lambda$2(this.a, view);
                }
            });
        } else {
            ViewKt.gone(activityFriendsHomeBinding.G);
            ViewKt.gone(activityFriendsHomeBinding.H);
            ViewKt.visible(activityFriendsHomeBinding.v);
            ActivityFriendsHomeBinding activityFriendsHomeBinding6 = this.binding;
            if (activityFriendsHomeBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityFriendsHomeBinding6 = null;
            }
            activityFriendsHomeBinding6.p.h.setText(strEmailPreName);
            ActivityFriendsHomeBinding activityFriendsHomeBinding7 = this.binding;
            if (activityFriendsHomeBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityFriendsHomeBinding7 = null;
            }
            activityFriendsHomeBinding7.F.setText(strEmailPreName);
            FriendStepModel friendStepModel4 = this.mModel;
            this.isLike = friendStepModel4 != null && friendStepModel4.getLike() == 1;
            activityFriendsHomeBinding.i.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.f6.x
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FriendHomeActivity.initView$lambda$7$lambda$3(this.a, activityFriendsHomeBinding, view);
                }
            });
        }
        FriendStepModel friendStepModel5 = this.mModel;
        String str = "";
        if (friendStepModel5 != null) {
            String str2 = strEmailPreName == null ? "" : strEmailPreName;
            String avatar = friendStepModel5.getAvatar();
            friendUserModel = new FriendUserModel("", 0, 175.0d, str2, avatar == null ? "" : avatar, 0L, friendStepModel5.getBgUrl(), 50.0d);
        } else {
            friendUserModel = null;
        }
        LoverInviteVM mViewModel2 = getMViewModel();
        FriendStepModel friendStepModel6 = this.mModel;
        if (friendStepModel6 == null || (uid = friendStepModel6.getUid()) == null) {
            uid = "";
        }
        FriendStepModel friendStepModel7 = this.mModel;
        if (friendStepModel7 != null && (email = friendStepModel7.getEmail()) != null) {
            str = email;
        }
        mViewModel2.familyUserInfo(uid, str, friendUserModel);
        TextView textView = activityFriendsHomeBinding.M;
        FriendStepModel friendStepModel8 = this.mModel;
        textView.setText(String.valueOf(friendStepModel8 != null ? Integer.valueOf(friendStepModel8.getStep()) : null));
        TextView textView2 = activityFriendsHomeBinding.A;
        FriendStepModel friendStepModel9 = this.mModel;
        textView2.setText(String.valueOf(friendStepModel9 != null ? Integer.valueOf(friendStepModel9.getLikeNumber()) : null));
        ImageView imageView2 = activityFriendsHomeBinding.i;
        FriendStepModel friendStepModel10 = this.mModel;
        if (friendStepModel10 != null && friendStepModel10.getLike() == 1) {
            z = true;
        }
        imageView2.setSelected(z);
        ActivityFriendsHomeBinding activityFriendsHomeBinding8 = this.binding;
        if (activityFriendsHomeBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFriendsHomeBinding8 = null;
        }
        TextView textView3 = activityFriendsHomeBinding8.q;
        FriendStepModel friendStepModel11 = this.mModel;
        textView3.setText(friendStepModel11 != null ? friendStepModel11.getEmail() : null);
        activityFriendsHomeBinding.N.setText(new DateUtil().getMMddDate());
        FriendStepModel friendStepModel12 = this.mModel;
        String bgUrl = friendStepModel12 != null ? friendStepModel12.getBgUrl() : null;
        if (bgUrl == null || bgUrl.length() == 0) {
            if (this.isMine) {
                ActivityFriendsHomeBinding activityFriendsHomeBinding9 = this.binding;
                if (activityFriendsHomeBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityFriendsHomeBinding9 = null;
                }
                ViewKt.visible(activityFriendsHomeBinding9.G);
                ActivityFriendsHomeBinding activityFriendsHomeBinding10 = this.binding;
                if (activityFriendsHomeBinding10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityFriendsHomeBinding10 = null;
                }
                ViewKt.visible(activityFriendsHomeBinding10.H);
                ActivityFriendsHomeBinding activityFriendsHomeBinding11 = this.binding;
                if (activityFriendsHomeBinding11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityFriendsHomeBinding11 = null;
                }
                activityFriendsHomeBinding11.m.setImageResource(R.color.bg_friend_user_home_default);
            } else {
                ActivityFriendsHomeBinding activityFriendsHomeBinding12 = this.binding;
                if (activityFriendsHomeBinding12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityFriendsHomeBinding12 = null;
                }
                activityFriendsHomeBinding12.m.setImageResource(R.mipmap.bg_friend_default);
            }
        } else if (this.isMine) {
            ActivityFriendsHomeBinding activityFriendsHomeBinding13 = this.binding;
            if (activityFriendsHomeBinding13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityFriendsHomeBinding13 = null;
            }
            ImageView imageView3 = activityFriendsHomeBinding13.m;
            FriendStepModel friendStepModel13 = this.mModel;
            String bgUrl2 = friendStepModel13 != null ? friendStepModel13.getBgUrl() : null;
            int i = R.color.bg_friend_user_home_default;
            Intrinsics.checkNotNull(imageView3);
            Integer numValueOf = Integer.valueOf(i);
            Integer numValueOf2 = Integer.valueOf(i);
            Boolean bool = Boolean.TRUE;
            ImageExtKt.displayImage(imageView3, bgUrl2, (254 & 2) != 0 ? false : false, (254 & 4) != 0 ? null : null, (254 & 8) != 0 ? null : numValueOf, (254 & 16) != 0 ? null : numValueOf2, (254 & 32) != 0 ? null : bool, (254 & 64) != 0 ? null : bool, (254 & 128) == 0 ? null : null);
        } else {
            ActivityFriendsHomeBinding activityFriendsHomeBinding14 = this.binding;
            if (activityFriendsHomeBinding14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityFriendsHomeBinding14 = null;
            }
            ImageView imageView4 = activityFriendsHomeBinding14.m;
            FriendStepModel friendStepModel14 = this.mModel;
            String bgUrl3 = friendStepModel14 != null ? friendStepModel14.getBgUrl() : null;
            int i2 = R.mipmap.bg_friend_default;
            int i3 = R.color.bg_friend_user_home_default;
            Intrinsics.checkNotNull(imageView4);
            Integer numValueOf3 = Integer.valueOf(i3);
            Integer numValueOf4 = Integer.valueOf(i2);
            Boolean bool2 = Boolean.TRUE;
            ImageExtKt.displayImage(imageView4, bgUrl3, (254 & 2) != 0 ? false : false, (254 & 4) != 0 ? null : null, (254 & 8) != 0 ? null : numValueOf3, (254 & 16) != 0 ? null : numValueOf4, (254 & 32) != 0 ? null : bool2, (254 & 64) != 0 ? null : bool2, (254 & 128) == 0 ? null : null);
        }
        activityFriendsHomeBinding.N.setText(new DateUtil().getMMddDate());
        WeekDaySelectAdapter weekDaySelectAdapter = this.tagAdapter;
        if (weekDaySelectAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagAdapter");
            weekDaySelectAdapter = null;
        }
        weekDaySelectAdapter.setSelectMode(WeekDayAdapter.SelectMode.SINGLE_SELECT);
        RecyclerView recyclerView = activityFriendsHomeBinding.Q;
        WeekDaySelectAdapter weekDaySelectAdapter2 = this.tagAdapter;
        if (weekDaySelectAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagAdapter");
            weekDaySelectAdapter2 = null;
        }
        recyclerView.setAdapter(weekDaySelectAdapter2);
        activityFriendsHomeBinding.Q.setLayoutManager(new GridLayoutManager(getActivity(), 7));
        LoverHealthActivity.RecyclerViewSwipeListener recyclerViewSwipeListener = new LoverHealthActivity.RecyclerViewSwipeListener(this, new LoverHealthActivity.MyTouchListener() { // from class: com.qcwireless.smart.ui.friends.FriendHomeActivity$initView$1$touch$1
            @Override // com.qcwireless.smart.ui.friends.LoverHealthActivity.MyTouchListener
            public void touchDirection(int direction) {
                ActivityFriendsHomeBinding activityFriendsHomeBinding15 = null;
                if (DateUtil.firstDayOfWeekRing(this.this$0.date).getUnixTimestamp() + ((long) 604800) > new DateUtil().getUnixTimestamp() && direction == 2) {
                    String string = this.this$0.getString(R.string.qc_text_229);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    GlobalKt.showToast$default(string, 0, 1, null);
                    return;
                }
                DateUtil dateUtil = this.this$0.date;
                if (direction == 1) {
                    dateUtil.addDay(-7);
                    this.this$0.getMViewModel().queryTagData(dateUtil, DateUtil.getWhatDayRing(dateUtil.getUnixTimestamp()));
                } else {
                    dateUtil.addDay(7);
                    if (dateUtil.getZeroTime() > new DateUtil().getUnixTimestamp()) {
                        this.this$0.getMViewModel().queryTagData(new DateUtil(), DateUtil.getWhatDayRing(new DateUtil().getUnixTimestamp()));
                        this.this$0.date = new DateUtil();
                        ActivityFriendsHomeBinding activityFriendsHomeBinding16 = this.this$0.binding;
                        if (activityFriendsHomeBinding16 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityFriendsHomeBinding15 = activityFriendsHomeBinding16;
                        }
                        activityFriendsHomeBinding15.n.setDateUtil(this.this$0.date);
                        XLog.i(this.this$0.date.getY_M_D());
                        LoverInviteVM mViewModel3 = this.this$0.getMViewModel();
                        String y_m_d = this.this$0.date.getY_M_D();
                        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                        mViewModel3.queryStepDetailByDate(y_m_d);
                        return;
                    }
                    this.this$0.getMViewModel().queryTagData(dateUtil, DateUtil.getWhatDayRing(dateUtil.getUnixTimestamp()));
                }
                this.this$0.date = dateUtil;
                ActivityFriendsHomeBinding activityFriendsHomeBinding17 = this.this$0.binding;
                if (activityFriendsHomeBinding17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityFriendsHomeBinding15 = activityFriendsHomeBinding17;
                }
                activityFriendsHomeBinding15.n.setDateUtil(dateUtil);
                XLog.i(dateUtil.getY_M_D());
                LoverInviteVM mViewModel4 = this.this$0.getMViewModel();
                String y_m_d2 = dateUtil.getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d2, "getY_M_D(...)");
                mViewModel4.queryStepDetailByDate(y_m_d2);
            }
        });
        ActivityFriendsHomeBinding activityFriendsHomeBinding15 = this.binding;
        if (activityFriendsHomeBinding15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityFriendsHomeBinding2 = activityFriendsHomeBinding15;
        }
        activityFriendsHomeBinding2.Q.addOnItemTouchListener(recyclerViewSwipeListener);
        activityFriendsHomeBinding.n.setDateUtil(new DateUtil());
        activityFriendsHomeBinding.n.setDateListener(new QDateSwitchView.QDateBefore() { // from class: com.qcwireless.smart.ui.friends.FriendHomeActivity$initView$1$5
            @Override // com.qcwireless.smart.ui.base.view.QDateSwitchView.QDateBefore
            public void clickBefore(boolean z2, @NotNull DateUtil dateUtil) {
                Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
                activityFriendsHomeBinding.n.setDateUtil(dateUtil);
                LoverInviteVM mViewModel3 = this.getMViewModel();
                String y_m_d = dateUtil.getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                mViewModel3.queryStepDetailByDate(y_m_d);
                this.date = dateUtil;
                XLog.i(this.date.getY_M_D());
                XLog.i(DateUtil.firstDayOfWeekRing(this.date).getY_M_D());
                int whatDayRing2 = DateUtil.getWhatDayRing(this.date.getUnixTimestamp());
                LoverInviteVM mViewModel4 = this.getMViewModel();
                DateUtil dateUtilFirstDayOfWeekRing2 = DateUtil.firstDayOfWeekRing(this.date);
                Intrinsics.checkNotNullExpressionValue(dateUtilFirstDayOfWeekRing2, "firstDayOfWeekRing(...)");
                mViewModel4.queryTagData(dateUtilFirstDayOfWeekRing2, whatDayRing2);
            }
        });
        activityFriendsHomeBinding.n.setCalendarClick(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.f6.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FriendHomeActivity.initView$lambda$7$lambda$5(view);
            }
        });
        if (this.uid != null) {
            LoverInviteVM mViewModel3 = getMViewModel();
            String str3 = this.uid;
            Intrinsics.checkNotNull(str3);
            mViewModel3.loverDataHistory(str3);
        }
        observer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$7$lambda$1$lambda$0(FriendHomeActivity this$0, View view) {
        String bgUrl;
        String email;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FriendStepModel friendStepModel = this$0.mModel;
        String nickname = friendStepModel != null ? friendStepModel.getNickname() : null;
        if (nickname == null || nickname.length() == 0) {
            FriendStepModel friendStepModel2 = this$0.mModel;
            strEmailPreName = StringExtKt.emailPreName(friendStepModel2 != null ? friendStepModel2.getEmail() : null);
        } else {
            FriendStepModel friendStepModel3 = this$0.mModel;
            if (friendStepModel3 != null) {
                strEmailPreName = friendStepModel3.getNickname();
            }
        }
        String str = strEmailPreName == null ? "" : strEmailPreName;
        FriendStepModel friendStepModel4 = this$0.mModel;
        String str2 = (friendStepModel4 == null || (email = friendStepModel4.getEmail()) == null) ? "" : email;
        FriendStepModel friendStepModel5 = this$0.mModel;
        int ranking = friendStepModel5 != null ? friendStepModel5.getRanking() : 0;
        FriendStepModel friendStepModel6 = this$0.mModel;
        int step = friendStepModel6 != null ? friendStepModel6.getStep() : 0;
        FriendStepModel friendStepModel7 = this$0.mModel;
        this$0.shareStepImage(str, str2, ranking, step, (friendStepModel7 == null || (bgUrl = friendStepModel7.getBgUrl()) == null) ? "" : bgUrl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$7$lambda$2(FriendHomeActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showPictureSelectorDialog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$7$lambda$3(FriendHomeActivity this$0, ActivityFriendsHomeBinding this_run, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        if (this$0.mModel != null) {
            if (this$0.isLike) {
                this$0.isLike = false;
                this_run.i.setSelected(false);
                FriendStepModel friendStepModel = this$0.mModel;
                Intrinsics.checkNotNull(friendStepModel);
                friendStepModel.setLikeNumber(friendStepModel.getLikeNumber() - 1);
                this_run.A.setText(String.valueOf(friendStepModel.getLikeNumber()));
                return;
            }
            this$0.isLike = true;
            this_run.i.setSelected(true);
            FriendStepModel friendStepModel2 = this$0.mModel;
            Intrinsics.checkNotNull(friendStepModel2);
            friendStepModel2.setLikeNumber(friendStepModel2.getLikeNumber() + 1);
            this_run.A.setText(String.valueOf(friendStepModel2.getLikeNumber()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$7$lambda$5(View view) {
    }

    private final void observer() {
        LoverInviteVM mViewModel = getMViewModel();
        MutableLiveData<FriendUserModel> familyUserInfLD = mViewModel.getFamilyUserInfLD();
        final Function1<FriendUserModel, Unit> function1 = new Function1<FriendUserModel, Unit>() { // from class: com.qcwireless.smart.ui.friends.FriendHomeActivity$observer$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(FriendUserModel friendUserModel) {
                invoke2(friendUserModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(FriendUserModel friendUserModel) {
                this.this$0.dismissLoadingDialog();
                XLog.tag("bgUrlTest").i("it.portraitUrl:" + friendUserModel.getPortraitUrl());
                Logger.Builder builderTag = XLog.tag("bgUrlTest");
                FriendStepModel friendStepModel = this.this$0.mModel;
                ActivityFriendsHomeBinding activityFriendsHomeBinding = null;
                builderTag.i("it.avatar:" + (friendStepModel != null ? friendStepModel.getAvatar() : null));
                String portraitUrl = friendUserModel.getPortraitUrl();
                if (portraitUrl == null || portraitUrl.length() == 0) {
                    ActivityFriendsHomeBinding activityFriendsHomeBinding2 = this.this$0.binding;
                    if (activityFriendsHomeBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityFriendsHomeBinding2 = null;
                    }
                    activityFriendsHomeBinding2.d.setImageResource(R.mipmap.ic_avatar_default);
                } else {
                    ActivityFriendsHomeBinding activityFriendsHomeBinding3 = this.this$0.binding;
                    if (activityFriendsHomeBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityFriendsHomeBinding3 = null;
                    }
                    ImageFilterView imageFilterView = activityFriendsHomeBinding3.d;
                    String portraitUrl2 = friendUserModel.getPortraitUrl();
                    int i = R.mipmap.ic_avatar_default;
                    Intrinsics.checkNotNull(imageFilterView);
                    Integer numValueOf = Integer.valueOf(i);
                    Integer numValueOf2 = Integer.valueOf(i);
                    Boolean bool = Boolean.TRUE;
                    ImageExtKt.displayImage(imageFilterView, portraitUrl2, (254 & 2) != 0 ? false : false, (254 & 4) != 0 ? null : null, (254 & 8) != 0 ? null : numValueOf, (254 & 16) != 0 ? null : numValueOf2, (254 & 32) != 0 ? null : bool, (254 & 64) != 0 ? null : bool, (254 & 128) == 0 ? null : null);
                }
                String nickname = friendUserModel.getNickname();
                String nickname2 = (nickname == null || nickname.length() == 0) ? "" : friendUserModel.getNickname();
                if (nickname2.length() > 0) {
                    ActivityFriendsHomeBinding activityFriendsHomeBinding4 = this.this$0.binding;
                    if (activityFriendsHomeBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityFriendsHomeBinding4 = null;
                    }
                    activityFriendsHomeBinding4.F.setText(nickname2);
                }
                String bgUrl = friendUserModel.getBgUrl();
                FriendStepModel friendStepModel2 = this.this$0.mModel;
                if (Intrinsics.areEqual(bgUrl, friendStepModel2 != null ? friendStepModel2.getBgUrl() : null)) {
                    return;
                }
                String bgUrl2 = friendUserModel.getBgUrl();
                if (bgUrl2 == null || bgUrl2.length() == 0) {
                    if (!this.this$0.getIsMine()) {
                        ActivityFriendsHomeBinding activityFriendsHomeBinding5 = this.this$0.binding;
                        if (activityFriendsHomeBinding5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityFriendsHomeBinding = activityFriendsHomeBinding5;
                        }
                        activityFriendsHomeBinding.m.setImageResource(R.mipmap.bg_friend_default);
                        return;
                    }
                    ActivityFriendsHomeBinding activityFriendsHomeBinding6 = this.this$0.binding;
                    if (activityFriendsHomeBinding6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityFriendsHomeBinding6 = null;
                    }
                    ViewKt.visible(activityFriendsHomeBinding6.G);
                    ActivityFriendsHomeBinding activityFriendsHomeBinding7 = this.this$0.binding;
                    if (activityFriendsHomeBinding7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityFriendsHomeBinding7 = null;
                    }
                    ViewKt.visible(activityFriendsHomeBinding7.H);
                    ActivityFriendsHomeBinding activityFriendsHomeBinding8 = this.this$0.binding;
                    if (activityFriendsHomeBinding8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityFriendsHomeBinding = activityFriendsHomeBinding8;
                    }
                    activityFriendsHomeBinding.m.setImageResource(R.color.bg_friend_user_home_default);
                    return;
                }
                ActivityFriendsHomeBinding activityFriendsHomeBinding9 = this.this$0.binding;
                if (activityFriendsHomeBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityFriendsHomeBinding9 = null;
                }
                ViewKt.gone(activityFriendsHomeBinding9.G);
                ActivityFriendsHomeBinding activityFriendsHomeBinding10 = this.this$0.binding;
                if (activityFriendsHomeBinding10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityFriendsHomeBinding10 = null;
                }
                ViewKt.gone(activityFriendsHomeBinding10.H);
                if (this.this$0.getIsMine()) {
                    ActivityFriendsHomeBinding activityFriendsHomeBinding11 = this.this$0.binding;
                    if (activityFriendsHomeBinding11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityFriendsHomeBinding = activityFriendsHomeBinding11;
                    }
                    ImageView imageView = activityFriendsHomeBinding.m;
                    String bgUrl3 = friendUserModel.getBgUrl();
                    int i2 = R.color.bg_friend_user_home_default;
                    Intrinsics.checkNotNull(imageView);
                    Integer numValueOf3 = Integer.valueOf(i2);
                    Integer numValueOf4 = Integer.valueOf(i2);
                    Boolean bool2 = Boolean.TRUE;
                    ImageExtKt.displayImage(imageView, bgUrl3, (254 & 2) != 0 ? false : false, (254 & 4) != 0 ? null : null, (254 & 8) != 0 ? null : numValueOf3, (254 & 16) != 0 ? null : numValueOf4, (254 & 32) != 0 ? null : bool2, (254 & 64) != 0 ? null : bool2, (254 & 128) == 0 ? null : null);
                    return;
                }
                ActivityFriendsHomeBinding activityFriendsHomeBinding12 = this.this$0.binding;
                if (activityFriendsHomeBinding12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityFriendsHomeBinding = activityFriendsHomeBinding12;
                }
                ImageView imageView2 = activityFriendsHomeBinding.m;
                String bgUrl4 = friendUserModel.getBgUrl();
                int i3 = R.mipmap.bg_friend_default;
                int i4 = R.color.bg_friend_user_home_default;
                Intrinsics.checkNotNull(imageView2);
                Integer numValueOf5 = Integer.valueOf(i4);
                Integer numValueOf6 = Integer.valueOf(i3);
                Boolean bool3 = Boolean.TRUE;
                ImageExtKt.displayImage(imageView2, bgUrl4, (254 & 2) != 0 ? false : false, (254 & 4) != 0 ? null : null, (254 & 8) != 0 ? null : numValueOf5, (254 & 16) != 0 ? null : numValueOf6, (254 & 32) != 0 ? null : bool3, (254 & 64) != 0 ? null : bool3, (254 & 128) == 0 ? null : null);
            }
        };
        familyUserInfLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.f6.c0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FriendHomeActivity.observer$lambda$21$lambda$9(function1, obj);
            }
        });
        MutableLiveData<Boolean> uploadImgLD = mViewModel.getUploadImgLD();
        final Function1<Boolean, Unit> function12 = new Function1<Boolean, Unit>() { // from class: com.qcwireless.smart.ui.friends.FriendHomeActivity$observer$1$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke2(bool);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                this.this$0.dismissLoadingDialog();
                ActivityFriendsHomeBinding activityFriendsHomeBinding = this.this$0.binding;
                ActivityFriendsHomeBinding activityFriendsHomeBinding2 = null;
                if (activityFriendsHomeBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityFriendsHomeBinding = null;
                }
                ViewKt.gone(activityFriendsHomeBinding.G);
                ActivityFriendsHomeBinding activityFriendsHomeBinding3 = this.this$0.binding;
                if (activityFriendsHomeBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityFriendsHomeBinding2 = activityFriendsHomeBinding3;
                }
                ViewKt.gone(activityFriendsHomeBinding2.H);
                EventBus.getDefault().post(new RefreshFriendBgEvent());
            }
        };
        uploadImgLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.f6.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FriendHomeActivity.observer$lambda$21$lambda$10(function12, obj);
            }
        });
        MutableLiveData<String> failLD = mViewModel.getFailLD();
        final Function1<String, Unit> function13 = new Function1<String, Unit>() { // from class: com.qcwireless.smart.ui.friends.FriendHomeActivity$observer$1$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                this.this$0.dismissLoadingDialog();
            }
        };
        failLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.f6.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FriendHomeActivity.observer$lambda$21$lambda$11(function13, obj);
            }
        });
        MutableLiveData<List<FriendStepModel>> likeMeListLD = mViewModel.getLikeMeListLD();
        final Function1<List<FriendStepModel>, Unit> function14 = new Function1<List<FriendStepModel>, Unit>() { // from class: com.qcwireless.smart.ui.friends.FriendHomeActivity$observer$1$4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<FriendStepModel> list) {
                invoke2(list);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<FriendStepModel> list) {
                this.this$0.dismissLoadingDialog();
                ActivityFriendsHomeBinding activityFriendsHomeBinding = this.this$0.binding;
                if (activityFriendsHomeBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityFriendsHomeBinding = null;
                }
                activityFriendsHomeBinding.A.setText(String.valueOf(list.size()));
            }
        };
        likeMeListLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.f6.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FriendHomeActivity.observer$lambda$21$lambda$12(function14, obj);
            }
        });
        MutableLiveData<Integer> deleteFriendLD = mViewModel.getDeleteFriendLD();
        final Function1<Integer, Unit> function15 = new Function1<Integer, Unit>() { // from class: com.qcwireless.smart.ui.friends.FriendHomeActivity$observer$1$5
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke2(num);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer num) {
                this.this$0.dismissLoadingDialog();
                if (num != null && num.intValue() == 0) {
                    String string = this.this$0.getString(R.string.friends_text_48);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    GlobalKt.showToast$default(string, 0, 1, null);
                    EventBus.getDefault().post(new RefreshFriendEvent());
                    this.this$0.finish();
                    return;
                }
                if (num != null && num.intValue() == 70002) {
                    String string2 = this.this$0.getString(R.string.lover_text_26_1);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    GlobalKt.showToast$default(string2, 0, 1, null);
                    return;
                }
                if (num != null && num.intValue() == 50012) {
                    String string3 = this.this$0.getString(R.string.qc_text_272);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    GlobalKt.showToast$default(string3, 0, 1, null);
                } else {
                    if (num != null && num.intValue() == 10404) {
                        String string4 = this.this$0.getString(R.string.qc_req_no_data);
                        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                        GlobalKt.showToast$default(string4, 0, 1, null);
                        return;
                    }
                    GlobalKt.showToast$default(this.this$0.getString(R.string.qc_req_fail) + "[" + num + "]", 0, 1, null);
                }
            }
        };
        deleteFriendLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.f6.o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FriendHomeActivity.observer$lambda$21$lambda$13(function15, obj);
            }
        });
        LiveData<FriendStepModel> uiState = getMViewModel().getUiState();
        final Function1<FriendStepModel, Unit> function16 = new Function1<FriendStepModel, Unit>() { // from class: com.qcwireless.smart.ui.friends.FriendHomeActivity$observer$1$6
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(FriendStepModel friendStepModel) {
                invoke2(friendStepModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(FriendStepModel friendStepModel) {
                SleepData sleepData;
                ActivityFriendsHomeBinding activityFriendsHomeBinding = this.this$0.binding;
                LunchSleepData lunchSleepData = null;
                if (activityFriendsHomeBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityFriendsHomeBinding = null;
                }
                FriendHomeActivity friendHomeActivity = this.this$0;
                if (friendStepModel != null) {
                    activityFriendsHomeBinding.P.setText(friendStepModel.getStep() == 0 ? "--" : String.valueOf(friendStepModel.getStep()));
                    activityFriendsHomeBinding.t.setText(friendStepModel.getCalories() == 0 ? "--" : String.valueOf(friendStepModel.getCalories() / 1000));
                    if (!UserConfig.INSTANCE.getInstance().getMetric()) {
                        activityFriendsHomeBinding.w.setText(String.valueOf(new BigDecimal(String.valueOf(MetricUtilsKt.kmToIn((friendStepModel.getDistance() * 1.0f) / 1000))).setScale(2, RoundingMode.HALF_UP)));
                    } else if (friendStepModel.getDistance() == 0) {
                        activityFriendsHomeBinding.w.setText("--");
                    } else {
                        activityFriendsHomeBinding.w.setText(String.valueOf(new BigDecimal(String.valueOf((friendStepModel.getDistance() * 1.0f) / 1000)).setScale(2, RoundingMode.HALF_UP)));
                    }
                    String sleep = friendStepModel.getSleep();
                    if (sleep == null || sleep.length() == 0) {
                        sleepData = null;
                    } else {
                        String sleep2 = friendStepModel.getSleep();
                        JsonAdapter jsonAdapterAdapter = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<SleepData>() { // from class: com.qcwireless.smart.ui.friends.FriendHomeActivity$observer$1$6$invoke$lambda$1$$inlined$fromJson$1
                        }.getType());
                        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
                        sleepData = (SleepData) jsonAdapterAdapter.fromJson(sleep2);
                    }
                    String lunchSleep = friendStepModel.getLunchSleep();
                    if (lunchSleep != null && lunchSleep.length() != 0) {
                        String lunchSleep2 = friendStepModel.getLunchSleep();
                        JsonAdapter jsonAdapterAdapter2 = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<LunchSleepData>() { // from class: com.qcwireless.smart.ui.friends.FriendHomeActivity$observer$1$6$invoke$lambda$1$$inlined$fromJson$2
                        }.getType());
                        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "adapter(...)");
                        lunchSleepData = (LunchSleepData) jsonAdapterAdapter2.fromJson(lunchSleep2);
                    }
                    Log.d("FriendsTest", "lunchSleepData:" + lunchSleepData);
                    if (sleepData == null) {
                        activityFriendsHomeBinding.J.setText("--");
                        activityFriendsHomeBinding.K.setText("--");
                    } else {
                        String string = friendHomeActivity.getString(R.string.qc_text_8052);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        String str = String.format(string, Arrays.copyOf(new Object[]{String.valueOf(sleepData.getMin() / 60), String.valueOf(sleepData.getMin() % 60)}, 2));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        activityFriendsHomeBinding.J.setText(str);
                        activityFriendsHomeBinding.K.setText(new DateUtil(sleepData.getSt(), true).getHHmmDate() + "~" + new DateUtil(sleepData.getEt(), true).getHHmmDate());
                    }
                    if (lunchSleepData == null) {
                        ViewKt.gone(activityFriendsHomeBinding.C);
                        ViewKt.gone(activityFriendsHomeBinding.D);
                        ViewKt.gone(activityFriendsHomeBinding.B);
                        activityFriendsHomeBinding.C.setText("--");
                        activityFriendsHomeBinding.D.setText("--");
                    } else {
                        ViewKt.visible(activityFriendsHomeBinding.C);
                        ViewKt.visible(activityFriendsHomeBinding.D);
                        ViewKt.visible(activityFriendsHomeBinding.B);
                        activityFriendsHomeBinding.C.setText(lunchSleepData.getLunchMin() + friendHomeActivity.getString(R.string.qc_text_8087));
                        Log.d("FriendsTest", "lunchSleepData.lunchList:" + lunchSleepData.getLunchList());
                        String str2 = "";
                        if (lunchSleepData.getLunchList().isEmpty()) {
                            str2 = ((Object) "") + new DateUtil(lunchSleepData.getSt(), true).getHHmmDate() + "~" + new DateUtil(lunchSleepData.getEt(), true).getHHmmDate();
                            Log.d("FriendsTest", "lunchSleepData.lunchSleepRange:" + ((Object) str2));
                        } else {
                            int i = 0;
                            for (Object obj : lunchSleepData.getLunchList()) {
                                int i2 = i + 1;
                                if (i < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                LunchSleepBean lunchSleepBean = (LunchSleepBean) obj;
                                if (i != 0) {
                                    str2 = ((Object) str2) + "\n";
                                }
                                str2 = ((Object) str2) + new DateUtil(lunchSleepBean.getSt(), true).getHHmmDate() + "~" + new DateUtil(lunchSleepBean.getEt(), true).getHHmmDate();
                                i = i2;
                            }
                        }
                        if (str2.length() == 0) {
                            str2 = "--";
                        }
                        activityFriendsHomeBinding.D.setText(str2);
                    }
                    activityFriendsHomeBinding.z.setText(friendStepModel.getHeartRate() == 0 ? "--" : String.valueOf(friendStepModel.getHeartRate()));
                    activityFriendsHomeBinding.s.setText(friendStepModel.getBloodOxygen() != 0 ? String.valueOf(friendStepModel.getBloodOxygen()) : "--");
                } else {
                    activityFriendsHomeBinding.P.setText("--");
                    activityFriendsHomeBinding.t.setText("--");
                    activityFriendsHomeBinding.w.setText("--");
                    activityFriendsHomeBinding.J.setText("--");
                    activityFriendsHomeBinding.K.setText("--");
                    activityFriendsHomeBinding.C.setText("--");
                    activityFriendsHomeBinding.D.setText("--");
                    ViewKt.gone(activityFriendsHomeBinding.B);
                    ViewKt.gone(activityFriendsHomeBinding.C);
                    ViewKt.gone(activityFriendsHomeBinding.D);
                    activityFriendsHomeBinding.z.setText("--");
                    activityFriendsHomeBinding.s.setText("--");
                }
                if (UserConfig.INSTANCE.getInstance().getMetric()) {
                    activityFriendsHomeBinding.x.setText(friendHomeActivity.getString(R.string.qc_text_88));
                } else {
                    activityFriendsHomeBinding.x.setText(friendHomeActivity.getString(R.string.qc_text_358));
                }
            }
        };
        uiState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.f6.p
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FriendHomeActivity.observer$lambda$21$lambda$14(function16, obj);
            }
        });
        final ActivityFriendsHomeBinding activityFriendsHomeBinding = this.binding;
        WeekDaySelectAdapter weekDaySelectAdapter = null;
        if (activityFriendsHomeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFriendsHomeBinding = null;
        }
        LiveData<Integer> tagState = getMViewModel().getTagState();
        final Function1<Integer, Unit> function17 = new Function1<Integer, Unit>() { // from class: com.qcwireless.smart.ui.friends.FriendHomeActivity$observer$1$7$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke2(num);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer num) {
                WeekDaySelectAdapter weekDaySelectAdapter2 = this.this$0.tagAdapter;
                if (weekDaySelectAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tagAdapter");
                    weekDaySelectAdapter2 = null;
                }
                weekDaySelectAdapter2.notifyDataSetChanged();
            }
        };
        tagState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.f6.q
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FriendHomeActivity.observer$lambda$21$lambda$17$lambda$15(function17, obj);
            }
        });
        WeekDaySelectAdapter weekDaySelectAdapter2 = this.tagAdapter;
        if (weekDaySelectAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagAdapter");
            weekDaySelectAdapter2 = null;
        }
        weekDaySelectAdapter2.setOnItemSingleSelectListener(new WeekDayAdapter.OnItemSingleSelectListener() { // from class: com.realsil.sdk.bbpro.f6.r
            @Override // com.qcwireless.smart.ui.device.week.adapter.WeekDayAdapter.OnItemSingleSelectListener
            public final void onSelected(int i, boolean z) {
                FriendHomeActivity.observer$lambda$21$lambda$17$lambda$16(this.a, activityFriendsHomeBinding, i, z);
            }
        });
        final ActivityFriendsHomeBinding activityFriendsHomeBinding2 = this.binding;
        if (activityFriendsHomeBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFriendsHomeBinding2 = null;
        }
        LiveData<Integer> tagState2 = getMViewModel().getTagState();
        final Function1<Integer, Unit> function18 = new Function1<Integer, Unit>() { // from class: com.qcwireless.smart.ui.friends.FriendHomeActivity$observer$1$8$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke2(num);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer num) {
                WeekDaySelectAdapter weekDaySelectAdapter3 = this.this$0.tagAdapter;
                if (weekDaySelectAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tagAdapter");
                    weekDaySelectAdapter3 = null;
                }
                weekDaySelectAdapter3.notifyDataSetChanged();
            }
        };
        tagState2.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.f6.s
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FriendHomeActivity.observer$lambda$21$lambda$20$lambda$18(function18, obj);
            }
        });
        WeekDaySelectAdapter weekDaySelectAdapter3 = this.tagAdapter;
        if (weekDaySelectAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagAdapter");
        } else {
            weekDaySelectAdapter = weekDaySelectAdapter3;
        }
        weekDaySelectAdapter.setOnItemSingleSelectListener(new WeekDayAdapter.OnItemSingleSelectListener() { // from class: com.realsil.sdk.bbpro.f6.t
            @Override // com.qcwireless.smart.ui.device.week.adapter.WeekDayAdapter.OnItemSingleSelectListener
            public final void onSelected(int i, boolean z) {
                FriendHomeActivity.observer$lambda$21$lambda$20$lambda$19(this.a, activityFriendsHomeBinding2, i, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$21$lambda$10(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$21$lambda$11(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$21$lambda$12(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$21$lambda$13(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$21$lambda$14(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$21$lambda$17$lambda$15(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$21$lambda$17$lambda$16(final FriendHomeActivity this$0, ActivityFriendsHomeBinding this_run, int i, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        DateUtil dateUtil = this$0.getMViewModel().getWeekTagList().get(i).getDateUtil();
        if (dateUtil.getUnixTimestamp() > new DateUtil().getUnixTimestamp()) {
            ThreadExtKt.ktxRunOnUi(this_run, new Function1<ActivityFriendsHomeBinding, Unit>() { // from class: com.qcwireless.smart.ui.friends.FriendHomeActivity$observer$1$7$2$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActivityFriendsHomeBinding activityFriendsHomeBinding) {
                    invoke2(activityFriendsHomeBinding);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull ActivityFriendsHomeBinding ktxRunOnUi) {
                    Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                    String string = this.this$0.getString(R.string.qc_text_229);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    GlobalKt.showToast$default(string, 0, 1, null);
                }
            });
            return;
        }
        Intrinsics.checkNotNull(dateUtil);
        this$0.date = dateUtil;
        Iterator<WeekDayTag> it = this$0.getMViewModel().getWeekTagList().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            int i3 = i2 + 1;
            it.next().setCheck(i2 == i);
            i2 = i3;
        }
        WeekDaySelectAdapter weekDaySelectAdapter = this$0.tagAdapter;
        ActivityFriendsHomeBinding activityFriendsHomeBinding = null;
        if (weekDaySelectAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagAdapter");
            weekDaySelectAdapter = null;
        }
        weekDaySelectAdapter.notifyDataSetChanged();
        ActivityFriendsHomeBinding activityFriendsHomeBinding2 = this$0.binding;
        if (activityFriendsHomeBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityFriendsHomeBinding = activityFriendsHomeBinding2;
        }
        activityFriendsHomeBinding.n.setDateUtil(this$0.date);
        XLog.i(this$0.date.getY_M_D());
        LoverInviteVM mViewModel = this$0.getMViewModel();
        String y_m_d = this$0.date.getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        mViewModel.queryStepDetailByDate(y_m_d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$21$lambda$20$lambda$18(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$21$lambda$20$lambda$19(final FriendHomeActivity this$0, ActivityFriendsHomeBinding this_run, int i, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        DateUtil dateUtil = this$0.getMViewModel().getWeekTagList().get(i).getDateUtil();
        if (dateUtil.getUnixTimestamp() > new DateUtil().getUnixTimestamp()) {
            ThreadExtKt.ktxRunOnUi(this_run, new Function1<ActivityFriendsHomeBinding, Unit>() { // from class: com.qcwireless.smart.ui.friends.FriendHomeActivity$observer$1$8$2$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActivityFriendsHomeBinding activityFriendsHomeBinding) {
                    invoke2(activityFriendsHomeBinding);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull ActivityFriendsHomeBinding ktxRunOnUi) {
                    Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                    String string = this.this$0.getString(R.string.qc_text_229);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    GlobalKt.showToast$default(string, 0, 1, null);
                }
            });
            return;
        }
        Intrinsics.checkNotNull(dateUtil);
        this$0.date = dateUtil;
        Iterator<WeekDayTag> it = this$0.getMViewModel().getWeekTagList().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            int i3 = i2 + 1;
            it.next().setCheck(i2 == i);
            i2 = i3;
        }
        WeekDaySelectAdapter weekDaySelectAdapter = this$0.tagAdapter;
        ActivityFriendsHomeBinding activityFriendsHomeBinding = null;
        if (weekDaySelectAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagAdapter");
            weekDaySelectAdapter = null;
        }
        weekDaySelectAdapter.notifyDataSetChanged();
        ActivityFriendsHomeBinding activityFriendsHomeBinding2 = this$0.binding;
        if (activityFriendsHomeBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityFriendsHomeBinding = activityFriendsHomeBinding2;
        }
        activityFriendsHomeBinding.n.setDateUtil(this$0.date);
        XLog.i(this$0.date.getY_M_D());
        LoverInviteVM mViewModel = this$0.getMViewModel();
        String y_m_d = this$0.date.getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        mViewModel.queryStepDetailByDate(y_m_d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$21$lambda$9(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$25(final FriendHomeActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        CommonDialog.Builder builder = new CommonDialog.Builder();
        String string = this$0.getString(R.string.friends_text_38);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        CommonDialog.Builder confirmMessage = builder.setConfirmMessage(string);
        String string2 = this$0.getString(R.string.friends_text_39);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        CommonDialog.Builder cancelMessage = confirmMessage.setCancelMessage(string2);
        String string3 = this$0.getString(R.string.friends_text_40);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        CommonDialog.Builder title = cancelMessage.setTitle(string3);
        String string4 = this$0.getString(R.string.friends_text_41);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        CommonDialog commonDialogBuild = title.setContent(string4).build();
        commonDialogBuild.show(this$0.getSupportFragmentManager(), "dialog_cancel_friends");
        commonDialogBuild.setOnConfirmListener(new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.friends.FriendHomeActivity$setupViews$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view2) {
                invoke2(view2);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull View it) {
                String uid;
                Intrinsics.checkNotNullParameter(it, "it");
                LoverInviteVM mViewModel = this.this$0.getMViewModel();
                FriendStepModel friendStepModel = this.this$0.mModel;
                if (friendStepModel == null || (uid = friendStepModel.getUid()) == null) {
                    uid = "";
                }
                mViewModel.deleteFriend(uid);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$27$lambda$26(FriendHomeActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FriendStepModel friendStepModel = this$0.mModel;
        Pair pair = new Pair("user_id", String.valueOf(friendStepModel != null ? friendStepModel.getUid() : null));
        ArrayList<Pair> arrayList = new ArrayList();
        arrayList.add(pair);
        Intent intent = new Intent(this$0, (Class<?>) FriendStepListActivity.class);
        for (Pair pair2 : arrayList) {
            if (pair2 != null) {
                String str = (String) pair2.getFirst();
                Object second = pair2.getSecond();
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

    private final void shareStepImage(String name, String email, int ranking, int step, String bgUrl) {
        Job job = this.shareJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass1(name, email, ranking, step, bgUrl, null), 3, null);
        jobLaunch$default.invokeOnCompletion(new Function1<Throwable, Unit>() { // from class: com.qcwireless.smart.ui.friends.FriendHomeActivity$shareStepImage$2$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable Throwable th) {
                if (th instanceof CancellationException) {
                    Log.d("ShareImage", "分享任务已取消");
                }
            }
        });
        this.shareJob = jobLaunch$default;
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
        ((TextView) contentView.findViewById(R.id.tv_cancel)).setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.f6.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FriendHomeActivity.showPictureSelectorDialog$lambda$22(objectRef, view);
            }
        });
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.f6.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FriendHomeActivity.showPictureSelectorDialog$lambda$23(this.a, objectRef, view);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.f6.b0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FriendHomeActivity.showPictureSelectorDialog$lambda$24(this.a, objectRef, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showPictureSelectorDialog$lambda$22(Ref.ObjectRef bottomDialog, View view) {
        Intrinsics.checkNotNullParameter(bottomDialog, "$bottomDialog");
        ((BottomDialog) bottomDialog.element).dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showPictureSelectorDialog$lambda$23(FriendHomeActivity this$0, Ref.ObjectRef bottomDialog, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(bottomDialog, "$bottomDialog");
        this$0.toCustomCamera();
        ((BottomDialog) bottomDialog.element).dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showPictureSelectorDialog$lambda$24(FriendHomeActivity this$0, Ref.ObjectRef bottomDialog, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(bottomDialog, "$bottomDialog");
        this$0.toAlbum();
        ((BottomDialog) bottomDialog.element).dismiss();
    }

    private final void toAlbum() {
        this.imagePicker.startGallery(this, this.callback);
    }

    private final void toCustomCamera() {
        this.imagePicker.startCamera(this, this.callback);
    }

    @NotNull
    public final ImagePicker.Callback getCallback() {
        return this.callback;
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
    public boolean isFullScreen() {
        return false;
    }

    /* JADX INFO: renamed from: isLike, reason: from getter */
    public final boolean getIsLike() {
        return this.isLike;
    }

    /* JADX INFO: renamed from: isMine, reason: from getter */
    public final boolean getIsMine() {
        return this.isMine;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        this.imagePicker.onActivityResult(this, requestCode, resultCode, data);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityFriendsHomeBinding activityFriendsHomeBindingInflate = ActivityFriendsHomeBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityFriendsHomeBindingInflate, "inflate(...)");
        this.binding = activityFriendsHomeBindingInflate;
        String stringExtra = getIntent().getStringExtra(DATA_MODEL);
        if (stringExtra == null) {
            stringExtra = "";
        }
        JsonAdapter jsonAdapterAdapter = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<FriendStepModel>() { // from class: com.qcwireless.smart.ui.friends.FriendHomeActivity$onCreate$$inlined$fromJson$1
        }.getType());
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
        FriendStepModel friendStepModel = (FriendStepModel) jsonAdapterAdapter.fromJson(stringExtra);
        this.mModel = friendStepModel;
        this.isMine = Intrinsics.areEqual(friendStepModel != null ? friendStepModel.getUid() : null, String.valueOf(UserConfig.INSTANCE.getInstance().getUid()));
        XLog.tag("bgUrlTest").i("mModel==" + this.mModel);
        ActivityFriendsHomeBinding activityFriendsHomeBinding = this.binding;
        if (activityFriendsHomeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFriendsHomeBinding = null;
        }
        ConstraintLayout root = activityFriendsHomeBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
        FriendStepModel friendStepModel2 = this.mModel;
        this.uid = friendStepModel2 != null ? friendStepModel2.getUid() : null;
        initView();
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        boolean z = this.isLike;
        FriendStepModel friendStepModel = this.mModel;
        boolean z2 = false;
        if (friendStepModel != null && friendStepModel.getLike() == 1) {
            z2 = true;
        }
        if (z != z2) {
            EventBus eventBus = EventBus.getDefault();
            boolean z3 = this.isLike;
            FriendStepModel friendStepModel2 = this.mModel;
            eventBus.post(new RefreshLikeEvent(z3, String.valueOf(friendStepModel2 != null ? friendStepModel2.getUid() : null)));
        }
    }

    public final void setCallback(@NotNull ImagePicker.Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "<set-?>");
        this.callback = callback;
    }

    public final void setLike(boolean z) {
        this.isLike = z;
    }

    public final void setMine(boolean z) {
        this.isMine = z;
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        ActivityFriendsHomeBinding activityFriendsHomeBinding = this.binding;
        ActivityFriendsHomeBinding activityFriendsHomeBinding2 = null;
        if (activityFriendsHomeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFriendsHomeBinding = null;
        }
        activityFriendsHomeBinding.v.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.f6.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FriendHomeActivity.setupViews$lambda$25(this.a, view);
            }
        });
        ActivityFriendsHomeBinding activityFriendsHomeBinding3 = this.binding;
        if (activityFriendsHomeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityFriendsHomeBinding2 = activityFriendsHomeBinding3;
        }
        activityFriendsHomeBinding2.N.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.f6.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FriendHomeActivity.setupViews$lambda$27$lambda$26(this.a, view);
            }
        });
    }
}
