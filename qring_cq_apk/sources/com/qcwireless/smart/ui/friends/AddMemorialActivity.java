package com.qcwireless.smart.ui.friends;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.BottomYMDDialog;
import com.qcwireless.smart.base.dialog.CommonDialog;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.MoshiUtils;
import com.qcwireless.smart.base.utils.MoshiUtilsKt;
import com.qcwireless.smart.base.utils.QcDateUtil;
import com.qcwireless.smart.base.utils.TypeToken;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityAddMemorialBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.view.QSwitchCompat;
import com.qcwireless.smart.ui.friends.AddMemorialActivity;
import com.qcwireless.smart.ui.friends.event.RefreshMemorialEvent;
import com.qcwireless.smart.ui.friends.model.MemorialModel;
import com.qcwireless.smart.ui.friends.vm.LoverSpaceVM;
import com.squareup.moshi.JsonAdapter;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 $2\u00020\u0001:\u0001$B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001b\u001a\u00020\u000bH\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0002J\u0012\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0014J\u0006\u0010!\u001a\u00020\u001dJ\b\u0010\"\u001a\u00020\u001dH\u0014J\u0006\u0010#\u001a\u00020\u001dR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000eR\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0011R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u001a\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/qcwireless/smart/ui/friends/AddMemorialActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "()V", "binding", "Lcom/qcwireless/smart/databinding/ActivityAddMemorialBinding;", "coupleUid", "", "eventId", "", "Ljava/lang/Integer;", "isEdit", "", "()Z", "setEdit", "(Z)V", "loverUid", "", "Ljava/lang/Long;", "mModel", "Lcom/qcwireless/smart/ui/friends/model/MemorialModel;", "mViewModel", "Lcom/qcwireless/smart/ui/friends/vm/LoverSpaceVM;", "getMViewModel", "()Lcom/qcwireless/smart/ui/friends/vm/LoverSpaceVM;", "mViewModel$delegate", "Lkotlin/Lazy;", "startTimeStamp", "isFullScreen", "observer", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "saveConfirm", "setupViews", "showDateDialog", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAddMemorialActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddMemorialActivity.kt\ncom/qcwireless/smart/ui/friends/AddMemorialActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n+ 4 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n*L\n1#1,206:1\n54#2,3:207\n99#3:210\n33#4:211\n85#4:212\n*S KotlinDebug\n*F\n+ 1 AddMemorialActivity.kt\ncom/qcwireless/smart/ui/friends/AddMemorialActivity\n*L\n26#1:207,3\n79#1:210\n79#1:211\n79#1:212\n*E\n"})
public final class AddMemorialActivity extends BaseActivity {

    @NotNull
    public static final String COUPLE_UID = "couple_uid";

    @NotNull
    public static final String DATA_JSON = "data_json";

    @NotNull
    public static final String LOVER_UID = "lover_uid";
    private ActivityAddMemorialBinding binding;

    @NotNull
    private String coupleUid;

    @Nullable
    private Integer eventId;
    private boolean isEdit;

    @Nullable
    private Long loverUid;

    @Nullable
    private MemorialModel mModel;

    /* JADX INFO: renamed from: mViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mViewModel;
    private long startTimeStamp;

    public AddMemorialActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.mViewModel = LazyKt.lazy(new Function0<LoverSpaceVM>() { // from class: com.qcwireless.smart.ui.friends.AddMemorialActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.friends.vm.LoverSpaceVM] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final LoverSpaceVM invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(LoverSpaceVM.class), qualifier, b);
            }
        });
        this.coupleUid = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LoverSpaceVM getMViewModel() {
        return (LoverSpaceVM) this.mViewModel.getValue();
    }

    private final void observer() {
        MutableLiveData<Boolean> deleteMemorialLD = getMViewModel().getDeleteMemorialLD();
        final Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() { // from class: com.qcwireless.smart.ui.friends.AddMemorialActivity$observer$1$1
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
                Intent intent = new Intent();
                intent.putExtra("data_json", "");
                this.this$0.setResult(-1, intent);
                this.this$0.finish();
                EventBus.getDefault().post(new RefreshMemorialEvent());
            }
        };
        deleteMemorialLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.f6.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AddMemorialActivity.observer$lambda$11$lambda$10(function1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$11$lambda$10(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$2(AddMemorialActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.saveConfirm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$7$lambda$3(AddMemorialActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showDateDialog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$7$lambda$4(CompoundButton compoundButton, boolean z) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$7$lambda$5(AddMemorialActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.saveConfirm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$7$lambda$6(final AddMemorialActivity this$0, View view) {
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
        String string4 = this$0.getString(R.string.lover_text_22);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        CommonDialog commonDialogBuild = title.setContent(string4).build();
        commonDialogBuild.show(this$0.getSupportFragmentManager(), "dialog_cancel_delete");
        commonDialogBuild.setOnConfirmListener(new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.friends.AddMemorialActivity$setupViews$1$4$1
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
                Intrinsics.checkNotNullParameter(it, "it");
                this.this$0.getMViewModel().deleteMemorialDayEvent(String.valueOf(this.this$0.eventId));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDateDialog$lambda$9(AddMemorialActivity this$0, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DateUtil dateUtil = new DateUtil(i, i2, i3);
        ActivityAddMemorialBinding activityAddMemorialBinding = null;
        if (dateUtil.getUnixTimestamp() > new DateUtil().getUnixTimestamp()) {
            String string = this$0.getString(R.string.qc_text_229);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
        } else {
            this$0.startTimeStamp = dateUtil.getTimestamp();
            ActivityAddMemorialBinding activityAddMemorialBinding2 = this$0.binding;
            if (activityAddMemorialBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityAddMemorialBinding = activityAddMemorialBinding2;
            }
            activityAddMemorialBinding.k.setText(QcDateUtil.INSTANCE.getGetInstance().localDateFormat(dateUtil));
        }
    }

    /* JADX INFO: renamed from: isEdit, reason: from getter */
    public final boolean getIsEdit() {
        return this.isEdit;
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
    public boolean isFullScreen() {
        return false;
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityAddMemorialBinding activityAddMemorialBindingInflate = ActivityAddMemorialBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityAddMemorialBindingInflate, "inflate(...)");
        this.binding = activityAddMemorialBindingInflate;
        ActivityAddMemorialBinding activityAddMemorialBinding = null;
        if (activityAddMemorialBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAddMemorialBindingInflate = null;
        }
        ConstraintLayout root = activityAddMemorialBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
        String stringExtra = getIntent().getStringExtra("data_json");
        if (stringExtra == null) {
            stringExtra = "";
        }
        String stringExtra2 = getIntent().getStringExtra("couple_uid");
        this.coupleUid = stringExtra2 != null ? stringExtra2 : "";
        this.loverUid = Long.valueOf(getIntent().getLongExtra("lover_uid", 0L));
        this.isEdit = stringExtra.length() > 0;
        MutableLiveData<Boolean> addMemorialLD = getMViewModel().getAddMemorialLD();
        final Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() { // from class: com.qcwireless.smart.ui.friends.AddMemorialActivity$onCreate$1$1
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
                Intrinsics.checkNotNull(bool);
                if (bool.booleanValue()) {
                    String string = this.this$0.getString(R.string.lover_text_21);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    ActivityAddMemorialBinding activityAddMemorialBinding2 = null;
                    GlobalKt.showToast$default(string, 0, 1, null);
                    String str = this.this$0.coupleUid.length() > 0 ? this.this$0.coupleUid : null;
                    ActivityAddMemorialBinding activityAddMemorialBinding3 = this.this$0.binding;
                    if (activityAddMemorialBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityAddMemorialBinding3 = null;
                    }
                    String string2 = activityAddMemorialBinding3.e.getText().toString();
                    Integer num = this.this$0.eventId != null ? this.this$0.eventId : 0;
                    long j = this.this$0.startTimeStamp;
                    ActivityAddMemorialBinding activityAddMemorialBinding4 = this.this$0.binding;
                    if (activityAddMemorialBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityAddMemorialBinding2 = activityAddMemorialBinding4;
                    }
                    MemorialModel memorialModel = new MemorialModel(str, string2, num, j, this.this$0.loverUid, 0L, activityAddMemorialBinding2.h.isChecked(), String.valueOf(UserConfig.INSTANCE.getInstance().getUid()));
                    Intent intent = new Intent();
                    intent.putExtra("data_json", MoshiUtilsKt.toJson(memorialModel));
                    this.this$0.setResult(-1, intent);
                    this.this$0.finish();
                    EventBus.getDefault().post(new RefreshMemorialEvent());
                }
            }
        };
        addMemorialLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.f6.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AddMemorialActivity.onCreate$lambda$1$lambda$0(function1, obj);
            }
        });
        if (!this.isEdit) {
            ActivityAddMemorialBinding activityAddMemorialBinding2 = this.binding;
            if (activityAddMemorialBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityAddMemorialBinding2 = null;
            }
            activityAddMemorialBinding2.i.h.setText(getString(R.string.friends_text_52));
            ActivityAddMemorialBinding activityAddMemorialBinding3 = this.binding;
            if (activityAddMemorialBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityAddMemorialBinding3 = null;
            }
            ViewKt.visible(activityAddMemorialBinding3.j);
            ActivityAddMemorialBinding activityAddMemorialBinding4 = this.binding;
            if (activityAddMemorialBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityAddMemorialBinding = activityAddMemorialBinding4;
            }
            ViewKt.gone(activityAddMemorialBinding.b);
            return;
        }
        JsonAdapter jsonAdapterAdapter = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<MemorialModel>() { // from class: com.qcwireless.smart.ui.friends.AddMemorialActivity$onCreate$$inlined$fromJson$1
        }.getType());
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
        this.mModel = (MemorialModel) jsonAdapterAdapter.fromJson(stringExtra);
        ActivityAddMemorialBinding activityAddMemorialBinding5 = this.binding;
        if (activityAddMemorialBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAddMemorialBinding5 = null;
        }
        activityAddMemorialBinding5.i.h.setText(getString(R.string.friends_text_72));
        ActivityAddMemorialBinding activityAddMemorialBinding6 = this.binding;
        if (activityAddMemorialBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAddMemorialBinding6 = null;
        }
        ViewKt.visible(activityAddMemorialBinding6.i.g);
        ActivityAddMemorialBinding activityAddMemorialBinding7 = this.binding;
        if (activityAddMemorialBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAddMemorialBinding7 = null;
        }
        activityAddMemorialBinding7.i.g.setText(getString(R.string.friends_text_57));
        ActivityAddMemorialBinding activityAddMemorialBinding8 = this.binding;
        if (activityAddMemorialBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAddMemorialBinding8 = null;
        }
        activityAddMemorialBinding8.i.g.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.f6.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddMemorialActivity.onCreate$lambda$2(this.a, view);
            }
        });
        ActivityAddMemorialBinding activityAddMemorialBinding9 = this.binding;
        if (activityAddMemorialBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAddMemorialBinding9 = null;
        }
        EditText editText = activityAddMemorialBinding9.e;
        MemorialModel memorialModel = this.mModel;
        editText.setText(memorialModel != null ? memorialModel.getEventData() : null);
        MemorialModel memorialModel2 = this.mModel;
        this.startTimeStamp = memorialModel2 != null ? memorialModel2.getEventDate() : 0L;
        MemorialModel memorialModel3 = this.mModel;
        this.eventId = memorialModel3 != null ? memorialModel3.getEventId() : null;
        ActivityAddMemorialBinding activityAddMemorialBinding10 = this.binding;
        if (activityAddMemorialBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAddMemorialBinding10 = null;
        }
        TextView textView = activityAddMemorialBinding10.k;
        MemorialModel memorialModel4 = this.mModel;
        textView.setText(new DateUtil(memorialModel4 != null ? memorialModel4.getEventDate() : 0L, false).getY_M_D());
        ActivityAddMemorialBinding activityAddMemorialBinding11 = this.binding;
        if (activityAddMemorialBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAddMemorialBinding11 = null;
        }
        QSwitchCompat qSwitchCompat = activityAddMemorialBinding11.h;
        MemorialModel memorialModel5 = this.mModel;
        qSwitchCompat.setChecked(memorialModel5 != null && memorialModel5.getPinToTop());
        ActivityAddMemorialBinding activityAddMemorialBinding12 = this.binding;
        if (activityAddMemorialBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAddMemorialBinding12 = null;
        }
        ViewKt.gone(activityAddMemorialBinding12.j);
        ActivityAddMemorialBinding activityAddMemorialBinding13 = this.binding;
        if (activityAddMemorialBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityAddMemorialBinding = activityAddMemorialBinding13;
        }
        ViewKt.visible(activityAddMemorialBinding.b);
    }

    public final void saveConfirm() {
        ActivityAddMemorialBinding activityAddMemorialBinding = this.binding;
        if (activityAddMemorialBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAddMemorialBinding = null;
        }
        String string = activityAddMemorialBinding.e.getText().toString();
        if (StringsKt.trim((CharSequence) string).toString().length() == 0) {
            String string2 = getString(R.string.friends_text_62);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            GlobalKt.showToast$default(string2, 0, 1, null);
        } else {
            if (this.startTimeStamp == 0) {
                String string3 = getString(R.string.friends_text_63);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                GlobalKt.showToast$default(string3, 0, 1, null);
                return;
            }
            boolean zIsChecked = activityAddMemorialBinding.h.isChecked();
            LoverSpaceVM mViewModel = getMViewModel();
            String str = this.coupleUid.length() > 0 ? this.coupleUid : null;
            int i = this.eventId;
            if (i == null) {
                i = 0;
            }
            mViewModel.addOrUpdateLoverEvent(new MemorialModel(str, string, i, this.startTimeStamp, this.loverUid, 0L, zIsChecked, String.valueOf(UserConfig.INSTANCE.getInstance().getUid())));
        }
    }

    public final void setEdit(boolean z) {
        this.isEdit = z;
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        observer();
        ActivityAddMemorialBinding activityAddMemorialBinding = this.binding;
        if (activityAddMemorialBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAddMemorialBinding = null;
        }
        activityAddMemorialBinding.c.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.f6.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddMemorialActivity.setupViews$lambda$7$lambda$3(this.a, view);
            }
        });
        activityAddMemorialBinding.h.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.realsil.sdk.bbpro.f6.f
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                AddMemorialActivity.setupViews$lambda$7$lambda$4(compoundButton, z);
            }
        });
        activityAddMemorialBinding.j.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.f6.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddMemorialActivity.setupViews$lambda$7$lambda$5(this.a, view);
            }
        });
        activityAddMemorialBinding.b.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.f6.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddMemorialActivity.setupViews$lambda$7$lambda$6(this.a, view);
            }
        });
    }

    public final void showDateDialog() {
        DateUtil dateUtil = new DateUtil();
        BottomYMDDialog bottomYMDDialogCreate = new BottomYMDDialog.Builder(getActivity()).create();
        bottomYMDDialogCreate.initData(this);
        bottomYMDDialogCreate.setDialogTitle(getString(R.string.friends_text_61));
        bottomYMDDialogCreate.setListener(new BottomYMDDialog.DialogSaveClickListener() { // from class: com.realsil.sdk.bbpro.f6.c
            @Override // com.qcwireless.smart.base.dialog.BottomYMDDialog.DialogSaveClickListener
            public final void itemClick(int i, int i2, int i3) {
                AddMemorialActivity.showDateDialog$lambda$9(this.a, i, i2, i3);
            }
        });
        bottomYMDDialogCreate.setCurrItem(dateUtil.getYear(), dateUtil.getMonth(), dateUtil.getDay());
        bottomYMDDialogCreate.show();
    }
}
