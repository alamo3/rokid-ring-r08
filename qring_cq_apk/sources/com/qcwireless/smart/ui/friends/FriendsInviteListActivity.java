package com.qcwireless.smart.ui.friends;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.ActivityHelper;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityLoverCommonListBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.friends.FriendsInviteListActivity;
import com.qcwireless.smart.ui.friends.adapter.InviteFriendListAdapter;
import com.qcwireless.smart.ui.friends.event.RefreshFriendEvent;
import com.qcwireless.smart.ui.friends.model.InviteUserModel;
import com.qcwireless.smart.ui.friends.vm.LoverInviteVM;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnLoadMoreListener;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\u0012\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0014J\b\u0010\u0014\u001a\u00020\u0010H\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/qcwireless/smart/ui/friends/FriendsInviteListActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "()V", "binding", "Lcom/qcwireless/smart/databinding/ActivityLoverCommonListBinding;", "mAdapter", "Lcom/qcwireless/smart/ui/friends/adapter/InviteFriendListAdapter;", "mViewModel", "Lcom/qcwireless/smart/ui/friends/vm/LoverInviteVM;", "getMViewModel", "()Lcom/qcwireless/smart/ui/friends/vm/LoverInviteVM;", "mViewModel$delegate", "Lkotlin/Lazy;", "isFullScreen", "", "observer", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "setupViews", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFriendsInviteListActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FriendsInviteListActivity.kt\ncom/qcwireless/smart/ui/friends/FriendsInviteListActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,141:1\n54#2,3:142\n16#3,9:145\n25#3,2:155\n86#3,38:157\n27#3:195\n1#4:154\n*S KotlinDebug\n*F\n+ 1 FriendsInviteListActivity.kt\ncom/qcwireless/smart/ui/friends/FriendsInviteListActivity\n*L\n26#1:142,3\n78#1:145,9\n78#1:155,2\n78#1:157,38\n78#1:195\n78#1:154\n*E\n"})
public final class FriendsInviteListActivity extends BaseActivity {
    private ActivityLoverCommonListBinding binding;
    private InviteFriendListAdapter mAdapter;

    /* JADX INFO: renamed from: mViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mViewModel;

    public FriendsInviteListActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.mViewModel = LazyKt.lazy(new Function0<LoverInviteVM>() { // from class: com.qcwireless.smart.ui.friends.FriendsInviteListActivity$special$$inlined$viewModel$default$1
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
        LoverInviteVM mViewModel = getMViewModel();
        MutableLiveData<Integer> agreeLD = mViewModel.getAgreeLD();
        final Function1<Integer, Unit> function1 = new Function1<Integer, Unit>() { // from class: com.qcwireless.smart.ui.friends.FriendsInviteListActivity$observer$1$1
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
                    EventBus.getDefault().post(new RefreshFriendEvent());
                    this.this$0.finish();
                    return;
                }
                if ((num != null && num.intValue() == 50012) || (num != null && num.intValue() == 70002)) {
                    String string = this.this$0.getString(R.string.qc_text_272);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    GlobalKt.showToast$default(string, 0, 1, null);
                    return;
                }
                if (num != null && num.intValue() == 70004) {
                    String string2 = this.this$0.getString(R.string.lover_text_25);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    GlobalKt.showToast$default(string2, 0, 1, null);
                    return;
                }
                if (num != null && num.intValue() == 70001) {
                    String string3 = this.this$0.getString(R.string.lover_text_26);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    GlobalKt.showToast$default(string3, 0, 1, null);
                } else {
                    if (num != null && num.intValue() == 10404) {
                        String string4 = this.this$0.getString(R.string.qc_req_no_data);
                        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                        GlobalKt.showToast$default(string4, 0, 1, null);
                        return;
                    }
                    GlobalKt.showToast$default(this.this$0.getString(R.string.lover_text_40) + "[" + num + "]", 0, 1, null);
                }
            }
        };
        agreeLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.f6.g1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FriendsInviteListActivity.observer$lambda$7$lambda$5(function1, obj);
            }
        });
        MutableLiveData<List<InviteUserModel>> inviteListLD = mViewModel.getInviteListLD();
        final Function1<List<InviteUserModel>, Unit> function12 = new Function1<List<InviteUserModel>, Unit>() { // from class: com.qcwireless.smart.ui.friends.FriendsInviteListActivity$observer$1$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<InviteUserModel> list) {
                invoke2(list);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<InviteUserModel> list) {
                this.this$0.dismissLoadingDialog();
                InviteFriendListAdapter inviteFriendListAdapter = null;
                if (list.isEmpty()) {
                    ActivityLoverCommonListBinding activityLoverCommonListBinding = this.this$0.binding;
                    if (activityLoverCommonListBinding == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityLoverCommonListBinding = null;
                    }
                    ViewKt.visible(activityLoverCommonListBinding.b);
                } else {
                    ActivityLoverCommonListBinding activityLoverCommonListBinding2 = this.this$0.binding;
                    if (activityLoverCommonListBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityLoverCommonListBinding2 = null;
                    }
                    ViewKt.gone(activityLoverCommonListBinding2.b);
                }
                InviteFriendListAdapter inviteFriendListAdapter2 = this.this$0.mAdapter;
                if (inviteFriendListAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                } else {
                    inviteFriendListAdapter = inviteFriendListAdapter2;
                }
                inviteFriendListAdapter.setList(list);
            }
        };
        inviteListLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.f6.h1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FriendsInviteListActivity.observer$lambda$7$lambda$6(function12, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$7$lambda$5(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$7$lambda$6(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$4$lambda$0(FriendsInviteListActivity this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        InviteFriendListAdapter inviteFriendListAdapter = this$0.mAdapter;
        InviteFriendListAdapter inviteFriendListAdapter2 = null;
        if (inviteFriendListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            inviteFriendListAdapter = null;
        }
        InviteUserModel inviteUserModel = inviteFriendListAdapter.getData().get(i);
        int id = view.getId();
        if (id == R.id.tv_agreement) {
            this$0.showLoadingDialog();
            this$0.getMViewModel().agreementOrRefuse(inviteUserModel.getFriendUid(), true);
        } else if (id == R.id.tv_cancel) {
            this$0.getMViewModel().agreementOrRefuse(inviteUserModel.getFriendUid(), false);
            InviteFriendListAdapter inviteFriendListAdapter3 = this$0.mAdapter;
            if (inviteFriendListAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            } else {
                inviteFriendListAdapter2 = inviteFriendListAdapter3;
            }
            inviteFriendListAdapter2.removeAt(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$4$lambda$1(FriendsInviteListActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Pair pair = new Pair("invite_type", 1);
        ArrayList<Pair> arrayList = new ArrayList();
        arrayList.add(pair);
        Intent intent = new Intent(this$0, (Class<?>) InviterUserActivity.class);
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

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
    public boolean isFullScreen() {
        return false;
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        Activity activity = ActivityHelper.a.topActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentManager supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("invite_friend");
        if (fragmentFindFragmentByTag != null && (fragmentFindFragmentByTag instanceof DialogFragment)) {
            ((DialogFragment) fragmentFindFragmentByTag).dismiss();
        }
        super.onCreate(savedInstanceState);
        ActivityLoverCommonListBinding activityLoverCommonListBindingInflate = ActivityLoverCommonListBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityLoverCommonListBindingInflate, "inflate(...)");
        this.binding = activityLoverCommonListBindingInflate;
        UserConfig.Companion companion = UserConfig.INSTANCE;
        if (!companion.getInstance().isLogin() || !companion.getInstance().getSupportFriends()) {
            finish();
        }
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
        InviteFriendListAdapter inviteFriendListAdapter = null;
        if (activityLoverCommonListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLoverCommonListBinding = null;
        }
        activityLoverCommonListBinding.f.h.setText(getString(R.string.friends_text_43));
        observer();
        ActivityLoverCommonListBinding activityLoverCommonListBinding2 = this.binding;
        if (activityLoverCommonListBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLoverCommonListBinding2 = null;
        }
        ViewKt.visible(activityLoverCommonListBinding2.h);
        this.mAdapter = new InviteFriendListAdapter();
        activityLoverCommonListBinding2.d.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView = activityLoverCommonListBinding2.d;
        InviteFriendListAdapter inviteFriendListAdapter2 = this.mAdapter;
        if (inviteFriendListAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            inviteFriendListAdapter2 = null;
        }
        recyclerView.setAdapter(inviteFriendListAdapter2);
        InviteFriendListAdapter inviteFriendListAdapter3 = this.mAdapter;
        if (inviteFriendListAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            inviteFriendListAdapter3 = null;
        }
        inviteFriendListAdapter3.addChildClickViewIds(R.id.tv_cancel);
        InviteFriendListAdapter inviteFriendListAdapter4 = this.mAdapter;
        if (inviteFriendListAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            inviteFriendListAdapter4 = null;
        }
        inviteFriendListAdapter4.addChildClickViewIds(R.id.tv_agreement);
        InviteFriendListAdapter inviteFriendListAdapter5 = this.mAdapter;
        if (inviteFriendListAdapter5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        } else {
            inviteFriendListAdapter = inviteFriendListAdapter5;
        }
        inviteFriendListAdapter.setOnItemChildClickListener(new OnItemChildClickListener() { // from class: com.realsil.sdk.bbpro.f6.c1
            @Override // com.chad.library.adapter.base.listener.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                FriendsInviteListActivity.setupViews$lambda$4$lambda$0(this.a, baseQuickAdapter, view, i);
            }
        });
        activityLoverCommonListBinding2.h.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.f6.d1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FriendsInviteListActivity.setupViews$lambda$4$lambda$1(this.a, view);
            }
        });
        getMViewModel().myInvitationList();
        activityLoverCommonListBinding2.e.setEnableRefresh(false);
        activityLoverCommonListBinding2.e.setEnableLoadMore(false);
        activityLoverCommonListBinding2.e.setOnRefreshListener(new OnRefreshListener() { // from class: com.realsil.sdk.bbpro.f6.e1
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                Intrinsics.checkNotNullParameter(refreshLayout, "it");
            }
        });
        activityLoverCommonListBinding2.e.setOnLoadMoreListener(new OnLoadMoreListener() { // from class: com.realsil.sdk.bbpro.f6.f1
            @Override // com.scwang.smart.refresh.layout.listener.OnLoadMoreListener
            public final void onLoadMore(RefreshLayout refreshLayout) {
                Intrinsics.checkNotNullParameter(refreshLayout, "it");
            }
        });
    }
}
