package com.qcwireless.smart.ui.friends;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.CommonDialog;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.MoshiUtils;
import com.qcwireless.smart.base.utils.TypeToken;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.databinding.ActivityLoverDeleteBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.ext.StringExtKt;
import com.qcwireless.smart.ui.friends.DeleteLoverActivity;
import com.qcwireless.smart.ui.friends.event.RefreshLoverSpaceEvent;
import com.qcwireless.smart.ui.friends.model.LoverSpaceModel;
import com.qcwireless.smart.ui.friends.vm.LoverSpaceVM;
import com.squareup.moshi.JsonAdapter;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\u0012\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0014J\b\u0010\u001e\u001a\u00020\u001aH\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006 "}, d2 = {"Lcom/qcwireless/smart/ui/friends/DeleteLoverActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "()V", "binding", "Lcom/qcwireless/smart/databinding/ActivityLoverDeleteBinding;", "loverSpaceData", "Lcom/qcwireless/smart/ui/friends/model/LoverSpaceModel;", "getLoverSpaceData", "()Lcom/qcwireless/smart/ui/friends/model/LoverSpaceModel;", "setLoverSpaceData", "(Lcom/qcwireless/smart/ui/friends/model/LoverSpaceModel;)V", "mViewModel", "Lcom/qcwireless/smart/ui/friends/vm/LoverSpaceVM;", "getMViewModel", "()Lcom/qcwireless/smart/ui/friends/vm/LoverSpaceVM;", "mViewModel$delegate", "Lkotlin/Lazy;", "mineName", "", "getMineName", "()Ljava/lang/String;", "setMineName", "(Ljava/lang/String;)V", "isFullScreen", "", "observer", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "setupViews", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeleteLoverActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeleteLoverActivity.kt\ncom/qcwireless/smart/ui/friends/DeleteLoverActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n+ 4 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n*L\n1#1,112:1\n54#2,3:113\n99#3:116\n33#4:117\n85#4:118\n*S KotlinDebug\n*F\n+ 1 DeleteLoverActivity.kt\ncom/qcwireless/smart/ui/friends/DeleteLoverActivity\n*L\n21#1:113,3\n42#1:116\n42#1:117\n42#1:118\n*E\n"})
public final class DeleteLoverActivity extends BaseActivity {

    @NotNull
    public static final String HAS_LOVER = "has_lover";

    @NotNull
    public static final String LOVER_DATA = "lover_data";

    @NotNull
    public static final String MINE_NAME = "mine_name";
    private ActivityLoverDeleteBinding binding;

    @Nullable
    private LoverSpaceModel loverSpaceData;

    /* JADX INFO: renamed from: mViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mViewModel;

    @NotNull
    private String mineName;

    public DeleteLoverActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.mViewModel = LazyKt.lazy(new Function0<LoverSpaceVM>() { // from class: com.qcwireless.smart.ui.friends.DeleteLoverActivity$special$$inlined$viewModel$default$1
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
        this.mineName = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LoverSpaceVM getMViewModel() {
        return (LoverSpaceVM) this.mViewModel.getValue();
    }

    private final void observer() {
        MutableLiveData<Integer> deleteLoverLD = getMViewModel().getDeleteLoverLD();
        final Function1<Integer, Unit> function1 = new Function1<Integer, Unit>() { // from class: com.qcwireless.smart.ui.friends.DeleteLoverActivity$observer$1$1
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
                    EventBus.getDefault().post(new RefreshLoverSpaceEvent());
                    String string = this.this$0.getString(R.string.friends_text_48);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    GlobalKt.showToast$default(string, 0, 1, null);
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
        deleteLoverLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.f6.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DeleteLoverActivity.observer$lambda$4$lambda$3(function1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$4$lambda$3(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$2$lambda$1(final DeleteLoverActivity this$0, View view) {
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
        String string4 = this$0.getString(R.string.friends_text_66);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        CommonDialog commonDialogBuild = title.setContent(string4).build();
        commonDialogBuild.show(this$0.getSupportFragmentManager(), "dialog_cancel_lover");
        commonDialogBuild.setOnConfirmListener(new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.friends.DeleteLoverActivity$setupViews$1$1$1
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
                String uniqueId;
                Intrinsics.checkNotNullParameter(it, "it");
                LoverSpaceVM mViewModel = this.this$0.getMViewModel();
                LoverSpaceModel loverSpaceData = this.this$0.getLoverSpaceData();
                if (loverSpaceData == null || (uniqueId = loverSpaceData.getUniqueId()) == null) {
                    uniqueId = "";
                }
                mViewModel.deleteLover(uniqueId);
            }
        });
    }

    @Nullable
    public final LoverSpaceModel getLoverSpaceData() {
        return this.loverSpaceData;
    }

    @NotNull
    public final String getMineName() {
        return this.mineName;
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
    public boolean isFullScreen() {
        return false;
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        String strEmailPreName;
        super.onCreate(savedInstanceState);
        ActivityLoverDeleteBinding activityLoverDeleteBindingInflate = ActivityLoverDeleteBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityLoverDeleteBindingInflate, "inflate(...)");
        this.binding = activityLoverDeleteBindingInflate;
        if (activityLoverDeleteBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLoverDeleteBindingInflate = null;
        }
        ConstraintLayout root = activityLoverDeleteBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
        String stringExtra = getIntent().getStringExtra("lover_data");
        if (stringExtra == null) {
            stringExtra = "";
        }
        String stringExtra2 = getIntent().getStringExtra("mine_name");
        this.mineName = stringExtra2 != null ? stringExtra2 : "";
        if (stringExtra.length() > 0) {
            JsonAdapter jsonAdapterAdapter = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<LoverSpaceModel>() { // from class: com.qcwireless.smart.ui.friends.DeleteLoverActivity$onCreate$$inlined$fromJson$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
            this.loverSpaceData = (LoverSpaceModel) jsonAdapterAdapter.fromJson(stringExtra);
            ActivityLoverDeleteBinding activityLoverDeleteBinding = this.binding;
            if (activityLoverDeleteBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLoverDeleteBinding = null;
            }
            TextView textView = activityLoverDeleteBinding.g;
            LoverSpaceModel loverSpaceModel = this.loverSpaceData;
            String nick = loverSpaceModel != null ? loverSpaceModel.getNick() : null;
            if (nick == null || nick.length() == 0) {
                LoverSpaceModel loverSpaceModel2 = this.loverSpaceData;
                strEmailPreName = StringExtKt.emailPreName(loverSpaceModel2 != null ? loverSpaceModel2.getEmail() : null);
            } else {
                LoverSpaceModel loverSpaceModel3 = this.loverSpaceData;
                strEmailPreName = loverSpaceModel3 != null ? loverSpaceModel3.getNick() : null;
            }
            textView.setText(strEmailPreName);
            activityLoverDeleteBinding.k.setText(this.mineName.length() == 0 ? StringExtKt.emailPreName(UserConfig.INSTANCE.getInstance().getUserEmail()) : this.mineName);
            TextView textView2 = activityLoverDeleteBinding.j;
            LoverSpaceModel loverSpaceModel4 = this.loverSpaceData;
            String email = loverSpaceModel4 != null ? loverSpaceModel4.getEmail() : null;
            textView2.setText(email + "&" + UserConfig.INSTANCE.getInstance().getUserEmail());
        }
    }

    public final void setLoverSpaceData(@Nullable LoverSpaceModel loverSpaceModel) {
        this.loverSpaceData = loverSpaceModel;
    }

    public final void setMineName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mineName = str;
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        observer();
        ActivityLoverDeleteBinding activityLoverDeleteBinding = this.binding;
        ActivityLoverDeleteBinding activityLoverDeleteBinding2 = null;
        if (activityLoverDeleteBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLoverDeleteBinding = null;
        }
        activityLoverDeleteBinding.d.h.setText(getString(R.string.friends_text_64));
        ActivityLoverDeleteBinding activityLoverDeleteBinding3 = this.binding;
        if (activityLoverDeleteBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityLoverDeleteBinding2 = activityLoverDeleteBinding3;
        }
        activityLoverDeleteBinding2.f.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.f6.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeleteLoverActivity.setupViews$lambda$2$lambda$1(this.a, view);
            }
        });
        String string = getString(UserConfig.INSTANCE.getInstance().getIsBindBand() ? R.string.lover_text_47 : R.string.lover_text_46);
        Intrinsics.checkNotNull(string);
        TextView textView = activityLoverDeleteBinding2.i;
        String string2 = getString(R.string.friends_text_65);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String str = String.format(string2, Arrays.copyOf(new Object[]{string}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(str);
    }
}
