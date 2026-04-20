package com.qcwireless.smart.ui.friends;

import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityLikeFriendsListBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.friends.LikeFriendsListActivity;
import com.qcwireless.smart.ui.friends.adapter.FriendLikesAdapter;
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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\u0012\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0014J\b\u0010\u0014\u001a\u00020\u0010H\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/qcwireless/smart/ui/friends/LikeFriendsListActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "()V", "binding", "Lcom/qcwireless/smart/databinding/ActivityLikeFriendsListBinding;", "mAdapter", "Lcom/qcwireless/smart/ui/friends/adapter/FriendLikesAdapter;", "mViewModel", "Lcom/qcwireless/smart/ui/friends/vm/LoverInviteVM;", "getMViewModel", "()Lcom/qcwireless/smart/ui/friends/vm/LoverInviteVM;", "mViewModel$delegate", "Lkotlin/Lazy;", "isFullScreen", "", "observer", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "setupViews", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLikeFriendsListActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LikeFriendsListActivity.kt\ncom/qcwireless/smart/ui/friends/LikeFriendsListActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,77:1\n54#2,3:78\n*S KotlinDebug\n*F\n+ 1 LikeFriendsListActivity.kt\ncom/qcwireless/smart/ui/friends/LikeFriendsListActivity\n*L\n16#1:78,3\n*E\n"})
public final class LikeFriendsListActivity extends BaseActivity {
    private ActivityLikeFriendsListBinding binding;
    private FriendLikesAdapter mAdapter;

    /* JADX INFO: renamed from: mViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mViewModel;

    public LikeFriendsListActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.mViewModel = LazyKt.lazy(new Function0<LoverInviteVM>() { // from class: com.qcwireless.smart.ui.friends.LikeFriendsListActivity$special$$inlined$viewModel$default$1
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
        MutableLiveData<List<FriendStepModel>> likeMeListLD = getMViewModel().getLikeMeListLD();
        final Function1<List<FriendStepModel>, Unit> function1 = new Function1<List<FriendStepModel>, Unit>() { // from class: com.qcwireless.smart.ui.friends.LikeFriendsListActivity$observer$1$1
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
                FriendLikesAdapter friendLikesAdapter = this.this$0.mAdapter;
                ActivityLikeFriendsListBinding activityLikeFriendsListBinding = null;
                if (friendLikesAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    friendLikesAdapter = null;
                }
                friendLikesAdapter.setList(list);
                if (list.isEmpty()) {
                    ActivityLikeFriendsListBinding activityLikeFriendsListBinding2 = this.this$0.binding;
                    if (activityLikeFriendsListBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityLikeFriendsListBinding2 = null;
                    }
                    ViewKt.visible(activityLikeFriendsListBinding2.b);
                    ActivityLikeFriendsListBinding activityLikeFriendsListBinding3 = this.this$0.binding;
                    if (activityLikeFriendsListBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityLikeFriendsListBinding = activityLikeFriendsListBinding3;
                    }
                    ViewKt.gone(activityLikeFriendsListBinding.e);
                    return;
                }
                ActivityLikeFriendsListBinding activityLikeFriendsListBinding4 = this.this$0.binding;
                if (activityLikeFriendsListBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityLikeFriendsListBinding4 = null;
                }
                ViewKt.gone(activityLikeFriendsListBinding4.b);
                ActivityLikeFriendsListBinding activityLikeFriendsListBinding5 = this.this$0.binding;
                if (activityLikeFriendsListBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityLikeFriendsListBinding5 = null;
                }
                activityLikeFriendsListBinding5.e.setBackgroundResource(R.drawable.bg_rect_ffffff_corner_12);
                ActivityLikeFriendsListBinding activityLikeFriendsListBinding6 = this.this$0.binding;
                if (activityLikeFriendsListBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityLikeFriendsListBinding = activityLikeFriendsListBinding6;
                }
                ViewKt.visible(activityLikeFriendsListBinding.e);
            }
        };
        likeMeListLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.f6.k1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LikeFriendsListActivity.observer$lambda$4$lambda$3(function1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$4$lambda$3(Function1 tmp0, Object obj) {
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
        ActivityLikeFriendsListBinding activityLikeFriendsListBindingInflate = ActivityLikeFriendsListBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityLikeFriendsListBindingInflate, "inflate(...)");
        this.binding = activityLikeFriendsListBindingInflate;
        if (activityLikeFriendsListBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLikeFriendsListBindingInflate = null;
        }
        ConstraintLayout root = activityLikeFriendsListBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        ActivityLikeFriendsListBinding activityLikeFriendsListBinding = this.binding;
        FriendLikesAdapter friendLikesAdapter = null;
        if (activityLikeFriendsListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLikeFriendsListBinding = null;
        }
        activityLikeFriendsListBinding.f.h.setText(getString(R.string.friends_text_47));
        observer();
        ActivityLikeFriendsListBinding activityLikeFriendsListBinding2 = this.binding;
        if (activityLikeFriendsListBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLikeFriendsListBinding2 = null;
        }
        this.mAdapter = new FriendLikesAdapter();
        activityLikeFriendsListBinding2.d.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView = activityLikeFriendsListBinding2.d;
        FriendLikesAdapter friendLikesAdapter2 = this.mAdapter;
        if (friendLikesAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        } else {
            friendLikesAdapter = friendLikesAdapter2;
        }
        recyclerView.setAdapter(friendLikesAdapter);
        getMViewModel().likeMeList();
        activityLikeFriendsListBinding2.e.setEnableRefresh(false);
        activityLikeFriendsListBinding2.e.setEnableLoadMore(false);
        activityLikeFriendsListBinding2.e.setOnRefreshListener(new OnRefreshListener() { // from class: com.realsil.sdk.bbpro.f6.l1
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                Intrinsics.checkNotNullParameter(refreshLayout, "it");
            }
        });
        activityLikeFriendsListBinding2.e.setOnLoadMoreListener(new OnLoadMoreListener() { // from class: com.realsil.sdk.bbpro.f6.m1
            @Override // com.scwang.smart.refresh.layout.listener.OnLoadMoreListener
            public final void onLoadMore(RefreshLayout refreshLayout) {
                Intrinsics.checkNotNullParameter(refreshLayout, "it");
            }
        });
    }
}
