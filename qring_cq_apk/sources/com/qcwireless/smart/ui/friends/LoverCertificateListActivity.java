package com.qcwireless.smart.ui.friends;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.ConnectionResult;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.CommonDialog;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityLoverCommonListBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.friends.LoverCertificateListActivity;
import com.qcwireless.smart.ui.friends.adapter.LoverCertificateAdapter;
import com.qcwireless.smart.ui.friends.model.LoveCertificateModel;
import com.qcwireless.smart.ui.friends.vm.LoverInviteVM;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnLoadMoreListener;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0005¢\u0006\u0002\u0010\u0002J\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\u0012\u0010\u0016\u001a\u00020\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0014J\b\u0010\u0019\u001a\u00020\u0015H\u0014J\b\u0010\u001a\u001a\u00020\u0015H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/qcwireless/smart/ui/friends/LoverCertificateListActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "()V", "binding", "Lcom/qcwireless/smart/databinding/ActivityLoverCommonListBinding;", "mAdapter", "Lcom/qcwireless/smart/ui/friends/adapter/LoverCertificateAdapter;", "mViewModel", "Lcom/qcwireless/smart/ui/friends/vm/LoverInviteVM;", "getMViewModel", "()Lcom/qcwireless/smart/ui/friends/vm/LoverInviteVM;", "mViewModel$delegate", "Lkotlin/Lazy;", "togetherDays", "", "getLoveCertificateData", "", "Lcom/qcwireless/smart/ui/friends/model/LoveCertificateModel;", "isFullScreen", "", "observer", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "setupViews", "showHelpDialog", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLoverCertificateListActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoverCertificateListActivity.kt\ncom/qcwireless/smart/ui/friends/LoverCertificateListActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,152:1\n54#2,3:153\n*S KotlinDebug\n*F\n+ 1 LoverCertificateListActivity.kt\ncom/qcwireless/smart/ui/friends/LoverCertificateListActivity\n*L\n18#1:153,3\n*E\n"})
public final class LoverCertificateListActivity extends BaseActivity {

    @NotNull
    public static final String TOGETHER_DAYS = "together_days";
    private ActivityLoverCommonListBinding binding;
    private LoverCertificateAdapter mAdapter;

    /* JADX INFO: renamed from: mViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mViewModel;
    private int togetherDays;

    public LoverCertificateListActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.mViewModel = LazyKt.lazy(new Function0<LoverInviteVM>() { // from class: com.qcwireless.smart.ui.friends.LoverCertificateListActivity$special$$inlined$viewModel$default$1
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
    }

    private final LoverInviteVM getMViewModel() {
        return (LoverInviteVM) this.mViewModel.getValue();
    }

    private final void observer() {
        getMViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1$lambda$0(LoverCertificateListActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showHelpDialog();
    }

    private final void showHelpDialog() {
        CommonDialog.Builder builder = new CommonDialog.Builder();
        String string = getString(R.string.friends_text_23);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        CommonDialog.Builder builderHideCancelButton = builder.setConfirmMessage(string).setCancelMessage("").hideCancelButton(true);
        String string2 = getString(R.string.lover_text_12);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        CommonDialog.Builder title = builderHideCancelButton.setTitle(string2);
        String string3 = getString(R.string.lover_text_13);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        final CommonDialog commonDialogBuild = title.setContent(string3).build();
        commonDialogBuild.show(getSupportFragmentManager(), "dialog_level_help");
        commonDialogBuild.setOnConfirmListener(new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.friends.LoverCertificateListActivity.showHelpDialog.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                invoke2(view);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull View it) {
                Intrinsics.checkNotNullParameter(it, "it");
                commonDialogBuild.dismiss();
            }
        });
    }

    @NotNull
    public final List<LoveCertificateModel> getLoveCertificateData() {
        String string = getString(R.string.lover_text_1);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LoveCertificateModel loveCertificateModel = new LoveCertificateModel(1, string, R.mipmap.ic_lovel_bg_1, this.togetherDays >= 1);
        String string2 = getString(R.string.lover_text_2);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        LoveCertificateModel loveCertificateModel2 = new LoveCertificateModel(20, string2, R.mipmap.ic_lovel_bg_2, this.togetherDays >= 20);
        String string3 = getString(R.string.lover_text_3);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        LoveCertificateModel loveCertificateModel3 = new LoveCertificateModel(50, string3, R.mipmap.ic_lovel_bg_3, this.togetherDays >= 50);
        String string4 = getString(R.string.lover_text_4);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        LoveCertificateModel loveCertificateModel4 = new LoveCertificateModel(100, string4, R.mipmap.ic_lovel_bg_4, this.togetherDays >= 100);
        String string5 = getString(R.string.lover_text_5);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        LoveCertificateModel loveCertificateModel5 = new LoveCertificateModel(200, string5, R.mipmap.ic_lovel_bg_5, this.togetherDays >= 200);
        String string6 = getString(R.string.lover_text_6);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        LoveCertificateModel loveCertificateModel6 = new LoveCertificateModel(500, string6, R.mipmap.ic_lovel_bg_6, this.togetherDays >= 500);
        String string7 = getString(R.string.lover_text_7);
        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
        LoveCertificateModel loveCertificateModel7 = new LoveCertificateModel(1000, string7, R.mipmap.ic_lovel_bg_7, this.togetherDays >= 1000);
        String string8 = getString(R.string.lover_text_8);
        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
        LoveCertificateModel loveCertificateModel8 = new LoveCertificateModel(ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED, string8, R.mipmap.ic_lovel_bg_8, this.togetherDays >= 1500);
        String string9 = getString(R.string.lover_text_9);
        Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
        LoveCertificateModel loveCertificateModel9 = new LoveCertificateModel(2000, string9, R.mipmap.ic_lovel_bg_9, this.togetherDays >= 2000);
        String string10 = getString(R.string.lover_text_10);
        Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
        return CollectionsKt.listOf((Object[]) new LoveCertificateModel[]{loveCertificateModel, loveCertificateModel2, loveCertificateModel3, loveCertificateModel4, loveCertificateModel5, loveCertificateModel6, loveCertificateModel7, loveCertificateModel8, loveCertificateModel9, new LoveCertificateModel(2500, string10, R.mipmap.ic_lovel_bg_10, this.togetherDays >= 2500)});
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
    public boolean isFullScreen() {
        return false;
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityLoverCommonListBinding activityLoverCommonListBindingInflate = ActivityLoverCommonListBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityLoverCommonListBindingInflate, "inflate(...)");
        this.binding = activityLoverCommonListBindingInflate;
        this.togetherDays = getIntent().getIntExtra(TOGETHER_DAYS, 0);
        ActivityLoverCommonListBinding activityLoverCommonListBinding = this.binding;
        if (activityLoverCommonListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLoverCommonListBinding = null;
        }
        ConstraintLayout root = activityLoverCommonListBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        ActivityLoverCommonListBinding activityLoverCommonListBinding = this.binding;
        LoverCertificateAdapter loverCertificateAdapter = null;
        if (activityLoverCommonListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLoverCommonListBinding = null;
        }
        activityLoverCommonListBinding.f.h.setText(getString(R.string.lover_text_11));
        ActivityLoverCommonListBinding activityLoverCommonListBinding2 = this.binding;
        if (activityLoverCommonListBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLoverCommonListBinding2 = null;
        }
        ImageView imageView = activityLoverCommonListBinding2.f.f;
        ViewKt.visible(imageView);
        imageView.setImageResource(R.mipmap.ic_certificate_help);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.f6.n1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoverCertificateListActivity.setupViews$lambda$1$lambda$0(this.a, view);
            }
        });
        observer();
        ActivityLoverCommonListBinding activityLoverCommonListBinding3 = this.binding;
        if (activityLoverCommonListBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLoverCommonListBinding3 = null;
        }
        this.mAdapter = new LoverCertificateAdapter();
        activityLoverCommonListBinding3.d.setLayoutManager(new GridLayoutManager(this, 2));
        RecyclerView recyclerView = activityLoverCommonListBinding3.d;
        LoverCertificateAdapter loverCertificateAdapter2 = this.mAdapter;
        if (loverCertificateAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            loverCertificateAdapter2 = null;
        }
        recyclerView.setAdapter(loverCertificateAdapter2);
        LoverCertificateAdapter loverCertificateAdapter3 = this.mAdapter;
        if (loverCertificateAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        } else {
            loverCertificateAdapter = loverCertificateAdapter3;
        }
        loverCertificateAdapter.setList(getLoveCertificateData());
        activityLoverCommonListBinding3.e.setEnableRefresh(false);
        activityLoverCommonListBinding3.e.setEnableLoadMore(false);
        activityLoverCommonListBinding3.e.setOnRefreshListener(new OnRefreshListener() { // from class: com.realsil.sdk.bbpro.f6.o1
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                Intrinsics.checkNotNullParameter(refreshLayout, "it");
            }
        });
        activityLoverCommonListBinding3.e.setOnLoadMoreListener(new OnLoadMoreListener() { // from class: com.realsil.sdk.bbpro.f6.p1
            @Override // com.scwang.smart.refresh.layout.listener.OnLoadMoreListener
            public final void onLoadMore(RefreshLayout refreshLayout) {
                Intrinsics.checkNotNullParameter(refreshLayout, "it");
            }
        });
    }
}
