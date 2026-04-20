package com.qcwireless.smart.ui.friends;

import android.os.Bundle;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityLoverCommonListBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.friends.LoverStepListActivity;
import com.qcwireless.smart.ui.friends.adapter.LoverStepAdapter;
import com.qcwireless.smart.ui.friends.model.FriendStepModel;
import com.qcwireless.smart.ui.friends.vm.LoverInviteVM;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnLoadMoreListener;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0002J\u0012\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0014J\b\u0010\u0017\u001a\u00020\u0013H\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/qcwireless/smart/ui/friends/LoverStepListActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "()V", "binding", "Lcom/qcwireless/smart/databinding/ActivityLoverCommonListBinding;", "mAdapter", "Lcom/qcwireless/smart/ui/friends/adapter/LoverStepAdapter;", "mViewModel", "Lcom/qcwireless/smart/ui/friends/vm/LoverInviteVM;", "getMViewModel", "()Lcom/qcwireless/smart/ui/friends/vm/LoverInviteVM;", "mViewModel$delegate", "Lkotlin/Lazy;", "nickName", "", "uid", "isFullScreen", "", "observer", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "setupViews", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLoverStepListActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoverStepListActivity.kt\ncom/qcwireless/smart/ui/friends/LoverStepListActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,79:1\n54#2,3:80\n*S KotlinDebug\n*F\n+ 1 LoverStepListActivity.kt\ncom/qcwireless/smart/ui/friends/LoverStepListActivity\n*L\n15#1:80,3\n*E\n"})
public final class LoverStepListActivity extends BaseActivity {

    @NotNull
    public static final String NICK_NAME = "nick_name";

    @NotNull
    public static final String USER_ID = "user_id";
    private ActivityLoverCommonListBinding binding;
    private LoverStepAdapter mAdapter;

    /* JADX INFO: renamed from: mViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mViewModel;

    @NotNull
    private String nickName;

    @NotNull
    private String uid;

    public LoverStepListActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.mViewModel = LazyKt.lazy(new Function0<LoverInviteVM>() { // from class: com.qcwireless.smart.ui.friends.LoverStepListActivity$special$$inlined$viewModel$default$1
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
        this.uid = "";
        this.nickName = "";
    }

    private final LoverInviteVM getMViewModel() {
        return (LoverInviteVM) this.mViewModel.getValue();
    }

    private final void observer() {
        LoverInviteVM mViewModel = getMViewModel();
        MutableLiveData<List<FriendStepModel>> dataHistoryLD = mViewModel.getDataHistoryLD();
        final Function1<List<FriendStepModel>, Unit> function1 = new Function1<List<FriendStepModel>, Unit>() { // from class: com.qcwireless.smart.ui.friends.LoverStepListActivity$observer$1$1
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
                LoverStepAdapter loverStepAdapter = this.this$0.mAdapter;
                if (loverStepAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    loverStepAdapter = null;
                }
                loverStepAdapter.setList(list);
            }
        };
        dataHistoryLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.f6.x2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LoverStepListActivity.observer$lambda$5$lambda$3(function1, obj);
            }
        });
        MutableLiveData<String> failLD = mViewModel.getFailLD();
        final Function1<String, Unit> function12 = new Function1<String, Unit>() { // from class: com.qcwireless.smart.ui.friends.LoverStepListActivity$observer$1$2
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
        failLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.f6.y2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LoverStepListActivity.observer$lambda$5$lambda$4(function12, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$5$lambda$3(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$5$lambda$4(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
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
        String stringExtra = getIntent().getStringExtra("user_id");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.uid = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("nick_name");
        this.nickName = stringExtra2 != null ? stringExtra2 : "";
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
        LoverStepAdapter loverStepAdapter = null;
        if (activityLoverCommonListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLoverCommonListBinding = null;
        }
        activityLoverCommonListBinding.f.h.setText(getString(R.string.lover_text_16));
        observer();
        ActivityLoverCommonListBinding activityLoverCommonListBinding2 = this.binding;
        if (activityLoverCommonListBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLoverCommonListBinding2 = null;
        }
        this.mAdapter = new LoverStepAdapter();
        ViewKt.visible(activityLoverCommonListBinding2.g);
        TextView textView = activityLoverCommonListBinding2.g;
        StringCompanionObject stringCompanionObject = StringCompanionObject.a;
        String string = getString(R.string.lover_text_18);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{this.nickName}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(str);
        activityLoverCommonListBinding2.d.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView = activityLoverCommonListBinding2.d;
        LoverStepAdapter loverStepAdapter2 = this.mAdapter;
        if (loverStepAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        } else {
            loverStepAdapter = loverStepAdapter2;
        }
        recyclerView.setAdapter(loverStepAdapter);
        getMViewModel().loverDataHistory(this.uid);
        activityLoverCommonListBinding2.e.setEnableRefresh(false);
        activityLoverCommonListBinding2.e.setEnableLoadMore(false);
        activityLoverCommonListBinding2.e.setOnRefreshListener(new OnRefreshListener() { // from class: com.realsil.sdk.bbpro.f6.v2
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                Intrinsics.checkNotNullParameter(refreshLayout, "it");
            }
        });
        activityLoverCommonListBinding2.e.setOnLoadMoreListener(new OnLoadMoreListener() { // from class: com.realsil.sdk.bbpro.f6.w2
            @Override // com.scwang.smart.refresh.layout.listener.OnLoadMoreListener
            public final void onLoadMore(RefreshLayout refreshLayout) {
                Intrinsics.checkNotNullParameter(refreshLayout, "it");
            }
        });
    }
}
