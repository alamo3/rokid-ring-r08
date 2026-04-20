package com.qcwireless.smart.ui.friends;

import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityLoverCommonListBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.friends.FriendStepListActivity;
import com.qcwireless.smart.ui.friends.adapter.FriendStepAdapter;
import com.qcwireless.smart.ui.friends.model.FriendStepModel;
import com.qcwireless.smart.ui.friends.vm.LoverInviteVM;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnLoadMoreListener;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\u0012\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0014J\b\u0010\u0016\u001a\u00020\u0012H\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/qcwireless/smart/ui/friends/FriendStepListActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "()V", "binding", "Lcom/qcwireless/smart/databinding/ActivityLoverCommonListBinding;", "mAdapter", "Lcom/qcwireless/smart/ui/friends/adapter/FriendStepAdapter;", "mViewModel", "Lcom/qcwireless/smart/ui/friends/vm/LoverInviteVM;", "getMViewModel", "()Lcom/qcwireless/smart/ui/friends/vm/LoverInviteVM;", "mViewModel$delegate", "Lkotlin/Lazy;", "uid", "", "isFullScreen", "", "observer", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "setupViews", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFriendStepListActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FriendStepListActivity.kt\ncom/qcwireless/smart/ui/friends/FriendStepListActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,81:1\n54#2,3:82\n*S KotlinDebug\n*F\n+ 1 FriendStepListActivity.kt\ncom/qcwireless/smart/ui/friends/FriendStepListActivity\n*L\n16#1:82,3\n*E\n"})
public final class FriendStepListActivity extends BaseActivity {

    @NotNull
    public static final String USER_ID = "user_id";
    private ActivityLoverCommonListBinding binding;
    private FriendStepAdapter mAdapter;

    /* JADX INFO: renamed from: mViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mViewModel;

    @NotNull
    private String uid;

    public FriendStepListActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.mViewModel = LazyKt.lazy(new Function0<LoverInviteVM>() { // from class: com.qcwireless.smart.ui.friends.FriendStepListActivity$special$$inlined$viewModel$default$1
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
    }

    private final LoverInviteVM getMViewModel() {
        return (LoverInviteVM) this.mViewModel.getValue();
    }

    private final void observer() {
        LoverInviteVM mViewModel = getMViewModel();
        MutableLiveData<List<FriendStepModel>> dataHistoryLD = mViewModel.getDataHistoryLD();
        final Function1<List<FriendStepModel>, Unit> function1 = new Function1<List<FriendStepModel>, Unit>() { // from class: com.qcwireless.smart.ui.friends.FriendStepListActivity$observer$1$1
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
                FriendStepAdapter friendStepAdapter = this.this$0.mAdapter;
                ActivityLoverCommonListBinding activityLoverCommonListBinding = null;
                if (friendStepAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    friendStepAdapter = null;
                }
                friendStepAdapter.setList(list);
                if (list.isEmpty()) {
                    ActivityLoverCommonListBinding activityLoverCommonListBinding2 = this.this$0.binding;
                    if (activityLoverCommonListBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityLoverCommonListBinding = activityLoverCommonListBinding2;
                    }
                    ViewKt.visible(activityLoverCommonListBinding.b);
                    return;
                }
                ActivityLoverCommonListBinding activityLoverCommonListBinding3 = this.this$0.binding;
                if (activityLoverCommonListBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityLoverCommonListBinding = activityLoverCommonListBinding3;
                }
                ViewKt.gone(activityLoverCommonListBinding.b);
            }
        };
        dataHistoryLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.f6.p0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FriendStepListActivity.observer$lambda$5$lambda$3(function1, obj);
            }
        });
        MutableLiveData<String> failLD = mViewModel.getFailLD();
        final Function1<String, Unit> function12 = new Function1<String, Unit>() { // from class: com.qcwireless.smart.ui.friends.FriendStepListActivity$observer$1$2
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
        failLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.f6.q0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FriendStepListActivity.observer$lambda$5$lambda$4(function12, obj);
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
        FriendStepAdapter friendStepAdapter = null;
        if (activityLoverCommonListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLoverCommonListBinding = null;
        }
        activityLoverCommonListBinding.f.h.setText(getString(R.string.friends_text_42));
        observer();
        ActivityLoverCommonListBinding activityLoverCommonListBinding2 = this.binding;
        if (activityLoverCommonListBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLoverCommonListBinding2 = null;
        }
        activityLoverCommonListBinding2.c.setImageResource(R.mipmap.ic_common_no_data);
        activityLoverCommonListBinding2.i.setText(getString(R.string.lover_text_38));
        this.mAdapter = new FriendStepAdapter();
        activityLoverCommonListBinding2.d.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView = activityLoverCommonListBinding2.d;
        FriendStepAdapter friendStepAdapter2 = this.mAdapter;
        if (friendStepAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        } else {
            friendStepAdapter = friendStepAdapter2;
        }
        recyclerView.setAdapter(friendStepAdapter);
        getMViewModel().familyDataHistory(this.uid);
        activityLoverCommonListBinding2.e.setEnableRefresh(false);
        activityLoverCommonListBinding2.e.setEnableLoadMore(false);
        activityLoverCommonListBinding2.e.setOnRefreshListener(new OnRefreshListener() { // from class: com.realsil.sdk.bbpro.f6.n0
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                Intrinsics.checkNotNullParameter(refreshLayout, "it");
            }
        });
        activityLoverCommonListBinding2.e.setOnLoadMoreListener(new OnLoadMoreListener() { // from class: com.realsil.sdk.bbpro.f6.o0
            @Override // com.scwang.smart.refresh.layout.listener.OnLoadMoreListener
            public final void onLoadMore(RefreshLayout refreshLayout) {
                Intrinsics.checkNotNullParameter(refreshLayout, "it");
            }
        });
    }
}
