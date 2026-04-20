package com.qcwireless.smart.ui.friends;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.elvishew.xlog.XLog;
import com.google.android.gms.common.Scopes;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.event.HomeFriendsRefreshEvent;
import com.qcwireless.smart.base.event.LoginOutEvent;
import com.qcwireless.smart.base.event.LoginSuccessEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.MoshiUtilsKt;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.FragmentFriendsBinding;
import com.qcwireless.smart.ui.base.BaseFragment;
import com.qcwireless.smart.ui.base.util.NetWorkUtils;
import com.qcwireless.smart.ui.friends.FriendsFragment;
import com.qcwireless.smart.ui.friends.adapter.RankingStepAdapter;
import com.qcwireless.smart.ui.friends.event.LifeEventBus;
import com.qcwireless.smart.ui.friends.event.RefreshFriendBgEvent;
import com.qcwireless.smart.ui.friends.event.RefreshFriendEvent;
import com.qcwireless.smart.ui.friends.event.RefreshLikeEvent;
import com.qcwireless.smart.ui.friends.ext.ImageExtKt;
import com.qcwireless.smart.ui.friends.model.FriendStepModel;
import com.qcwireless.smart.ui.friends.util.ShareImageGenerator;
import com.qcwireless.smart.ui.friends.vm.FriendsRankingVM;
import com.qcwireless.smart.ui.mine.login.LoginActivity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 &2\u00020\u0001:\u0001&B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000f\u001a\u00020\u0010J\b\u0010\u0011\u001a\u00020\u0010H\u0016J&\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u00102\b\b\u0002\u0010\u001b\u001a\u00020\u001cJ0\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u001fH\u0002J0\u0010%\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u001fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/qcwireless/smart/ui/friends/FriendsFragment;", "Lcom/qcwireless/smart/ui/base/BaseFragment;", "()V", "binding", "Lcom/qcwireless/smart/databinding/FragmentFriendsBinding;", "mAdapter", "Lcom/qcwireless/smart/ui/friends/adapter/RankingStepAdapter;", "mViewModel", "Lcom/qcwireless/smart/ui/friends/vm/FriendsRankingVM;", "getMViewModel", "()Lcom/qcwireless/smart/ui/friends/vm/FriendsRankingVM;", "mViewModel$delegate", "Lkotlin/Lazy;", "shareJob", "Lkotlinx/coroutines/Job;", "cleanGlideCache", "", "loadDataOnce", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "refreshShowView", "firstTime", "", "shareStepImage", "name", "", Scopes.EMAIL, "ranking", "", "step", "bgUrl", "showShare", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFriendsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FriendsFragment.kt\ncom/qcwireless/smart/ui/friends/FriendsFragment\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 LifeEventBus.kt\ncom/qcwireless/smart/ui/friends/event/LifeEventBusKt\n+ 4 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,387:1\n54#2,3:388\n18#3:391\n18#3:392\n18#3:393\n18#3:394\n18#3:395\n18#3:396\n29#4,9:397\n38#4,2:407\n86#4,38:409\n40#4:447\n29#4,9:448\n38#4,2:458\n86#4,38:460\n40#4:498\n29#4,9:499\n38#4,2:509\n86#4,38:511\n40#4:549\n29#4,9:550\n38#4,2:560\n86#4,38:562\n40#4:600\n29#4,9:601\n38#4,2:611\n86#4,38:613\n40#4:651\n29#4,9:652\n38#4,2:662\n86#4,38:664\n40#4:702\n1#5:406\n1#5:457\n1#5:508\n1#5:559\n1#5:610\n1#5:661\n*S KotlinDebug\n*F\n+ 1 FriendsFragment.kt\ncom/qcwireless/smart/ui/friends/FriendsFragment\n*L\n50#1:388,3\n101#1:391\n104#1:392\n107#1:393\n111#1:394\n254#1:395\n257#1:396\n79#1:397,9\n79#1:407,2\n79#1:409,38\n79#1:447\n130#1:448,9\n130#1:458,2\n130#1:460,38\n130#1:498\n142#1:499,9\n142#1:509,2\n142#1:511,38\n142#1:549\n184#1:550,9\n184#1:560,2\n184#1:562,38\n184#1:600\n191#1:601,9\n191#1:611,2\n191#1:613,38\n191#1:651\n201#1:652,9\n201#1:662,2\n201#1:664,38\n201#1:702\n79#1:406\n130#1:457\n142#1:508\n184#1:559\n191#1:610\n201#1:661\n*E\n"})
public final class FriendsFragment extends BaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private FragmentFriendsBinding binding;
    private RankingStepAdapter mAdapter;

    /* JADX INFO: renamed from: mViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mViewModel;

    @Nullable
    private Job shareJob;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/friends/FriendsFragment$Companion;", "", "()V", "newInstance", "Lcom/qcwireless/smart/ui/friends/FriendsFragment;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FriendsFragment newInstance() {
            return new FriendsFragment();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.FriendsFragment$shareStepImage$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.FriendsFragment$shareStepImage$1", f = "FriendsFragment.kt", i = {}, l = {320}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07521 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $bgUrl;
        final /* synthetic */ String $email;
        final /* synthetic */ String $name;
        final /* synthetic */ int $ranking;
        final /* synthetic */ int $step;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07521(String str, String str2, int i, int i2, String str3, Continuation<? super C07521> continuation) {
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
            return FriendsFragment.this.new C07521(this.$name, this.$email, this.$ranking, this.$step, this.$bgUrl, continuation);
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
                Activity activity = FriendsFragment.this.getActivity();
                String str = this.$name;
                String str2 = this.$email;
                int i2 = this.$ranking;
                int i3 = this.$step;
                String str3 = this.$bgUrl;
                this.label = 1;
                obj = shareImageGenerator.generateShareImageNet(activity, str, str2, i2, i3, str3, this);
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
                FriendsFragment friendsFragment = FriendsFragment.this;
                Uri uriSaveBitmapToFile = ShareImageGenerator.INSTANCE.saveBitmapToFile(friendsFragment.getActivity(), bitmap);
                if (uriSaveBitmapToFile != null) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("image/png");
                    intent.putExtra("android.intent.extra.STREAM", uriSaveBitmapToFile);
                    intent.addFlags(1);
                    friendsFragment.startActivity(Intent.createChooser(intent, friendsFragment.getString(R.string.friends_text_69)));
                    unit2 = Unit.a;
                } else {
                    unit2 = null;
                }
                if (unit2 == null) {
                    String string = friendsFragment.getString(R.string.friends_text_70);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    GlobalKt.showToast$default(string, 0, 1, null);
                }
                unit = Unit.a;
            } else {
                unit = null;
            }
            if (unit == null) {
                String string2 = FriendsFragment.this.getString(R.string.friends_text_70);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                GlobalKt.showToast$default(string2, 0, 1, null);
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C07521) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    public FriendsFragment() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.mViewModel = LazyKt.lazy(new Function0<FriendsRankingVM>() { // from class: com.qcwireless.smart.ui.friends.FriendsFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.friends.vm.FriendsRankingVM] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final FriendsRankingVM invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(FriendsRankingVM.class), qualifier, b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FriendsRankingVM getMViewModel() {
        return (FriendsRankingVM) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$1$lambda$0(FriendsFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            ArrayList<Pair> arrayList = new ArrayList();
            Intent intent = new Intent(activity, (Class<?>) LoginActivity.class);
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
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$10$lambda$6(FriendsFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            ArrayList<Pair> arrayList = new ArrayList();
            Intent intent = new Intent(activity, (Class<?>) LikeFriendsListActivity.class);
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
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$10$lambda$7(FriendsFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        RankingStepAdapter rankingStepAdapter = this$0.mAdapter;
        if (rankingStepAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            rankingStepAdapter = null;
        }
        FriendStepModel item = rankingStepAdapter.getItem(i);
        if (view.getId() == R.id.iv_like || view.getId() != R.id.tv_like_num || !Intrinsics.areEqual(item.getUid(), String.valueOf(UserConfig.INSTANCE.getInstance().getUid())) || (activity = this$0.getActivity()) == null) {
            return;
        }
        ArrayList<Pair> arrayList = new ArrayList();
        Intent intent = new Intent(activity, (Class<?>) LikeFriendsListActivity.class);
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
    public static final void loadDataOnce$lambda$10$lambda$8(FriendsFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        RankingStepAdapter rankingStepAdapter = this$0.mAdapter;
        if (rankingStepAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            rankingStepAdapter = null;
        }
        Pair pair = new Pair(FriendHomeActivity.DATA_MODEL, MoshiUtilsKt.toJson(rankingStepAdapter.getItem(i)));
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            ArrayList<Pair> arrayList = new ArrayList();
            arrayList.add(pair);
            Intent intent = new Intent(activity, (Class<?>) FriendHomeActivity.class);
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
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$10$lambda$9(FriendsFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.getMViewModel().getMineStepModelLD().getValue() != null) {
            FriendStepModel value = this$0.getMViewModel().getMineStepModelLD().getValue();
            Intrinsics.checkNotNull(value);
            Pair pair = new Pair(FriendHomeActivity.DATA_MODEL, MoshiUtilsKt.toJson(value));
            FragmentActivity activity = this$0.getActivity();
            if (activity != null) {
                ArrayList<Pair> arrayList = new ArrayList();
                arrayList.add(pair);
                Intent intent = new Intent(activity, (Class<?>) FriendHomeActivity.class);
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
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$15$lambda$11(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$15$lambda$12(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$15$lambda$13(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$15$lambda$14(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$3$lambda$2(FriendsFragment this$0, View view) {
        String bgUrl;
        String email;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.getMViewModel().getMineStepModelLD().getValue() != null) {
            FriendStepModel value = this$0.getMViewModel().getMineStepModelLD().getValue();
            String email2 = null;
            String nickname = value != null ? value.getNickname() : null;
            if (nickname == null || nickname.length() == 0) {
                if (value != null) {
                    email2 = value.getEmail();
                }
            } else if (value != null) {
                email2 = value.getNickname();
            }
            this$0.shareStepImage(email2 == null ? "" : email2, (value == null || (email = value.getEmail()) == null) ? "" : email, value != null ? value.getRanking() : 0, value != null ? value.getStep() : 0, (value == null || (bgUrl = value.getBgUrl()) == null) ? "" : bgUrl);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$5$lambda$4(FriendsFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            ArrayList<Pair> arrayList = new ArrayList();
            Intent intent = new Intent(activity, (Class<?>) FriendsInviteListActivity.class);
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
    }

    public static /* synthetic */ void refreshShowView$default(FriendsFragment friendsFragment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        friendsFragment.refreshShowView(z);
    }

    private final void shareStepImage(String name, String email, int ranking, int step, String bgUrl) {
        Job job = this.shareJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C07521(name, email, ranking, step, bgUrl, null), 3, null);
        jobLaunch$default.invokeOnCompletion(new Function1<Throwable, Unit>() { // from class: com.qcwireless.smart.ui.friends.FriendsFragment$shareStepImage$2$1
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

    private final void showShare(String name, String email, int ranking, int step, String bgUrl) throws ExecutionException, InterruptedException {
        Uri uriGenerateAndSaveShareImage = ShareImageGenerator.INSTANCE.generateAndSaveShareImage(getActivity(), name, email, ranking, step, bgUrl);
        if (uriGenerateAndSaveShareImage == null) {
            String string = getString(R.string.friends_text_70);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
            return;
        }
        XLog.i("图片已保存:" + uriGenerateAndSaveShareImage + ".path");
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("image/png");
        intent.putExtra("android.intent.extra.STREAM", uriGenerateAndSaveShareImage);
        intent.addFlags(1);
        startActivity(Intent.createChooser(intent, getString(R.string.friends_text_69)));
    }

    public final void cleanGlideCache() {
        Glide.get(getActivity()).clearMemory();
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<FriendsFragment, Unit>() { // from class: com.qcwireless.smart.ui.friends.FriendsFragment.cleanGlideCache.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(FriendsFragment friendsFragment) {
                invoke2(friendsFragment);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull FriendsFragment ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                Glide.get(ktxRunOnBgSingle.getActivity()).clearDiskCache();
                XLog.i("Glide 缓存清除成功");
            }
        });
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment
    public void loadDataOnce() {
        super.loadDataOnce();
        FragmentFriendsBinding fragmentFriendsBinding = this.binding;
        RankingStepAdapter rankingStepAdapter = null;
        if (fragmentFriendsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentFriendsBinding = null;
        }
        refreshShowView(true);
        fragmentFriendsBinding.n.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.f6.r0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FriendsFragment.loadDataOnce$lambda$1$lambda$0(this.a, view);
            }
        });
        FragmentFriendsBinding fragmentFriendsBinding2 = this.binding;
        if (fragmentFriendsBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentFriendsBinding2 = null;
        }
        fragmentFriendsBinding2.l.h.setText(getString(R.string.friends_text_2));
        FragmentFriendsBinding fragmentFriendsBinding3 = this.binding;
        if (fragmentFriendsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentFriendsBinding3 = null;
        }
        ViewKt.gone(fragmentFriendsBinding3.l.d);
        FragmentFriendsBinding fragmentFriendsBinding4 = this.binding;
        if (fragmentFriendsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentFriendsBinding4 = null;
        }
        ImageView imageView = fragmentFriendsBinding4.l.c;
        ViewKt.visible(imageView);
        imageView.setImageResource(R.mipmap.ic_share);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.f6.u0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FriendsFragment.loadDataOnce$lambda$3$lambda$2(this.a, view);
            }
        });
        new LifeEventBus(this, HomeFriendsRefreshEvent.class, new Function1<HomeFriendsRefreshEvent, Unit>() { // from class: com.qcwireless.smart.ui.friends.FriendsFragment.loadDataOnce.3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HomeFriendsRefreshEvent homeFriendsRefreshEvent) {
                invoke2(homeFriendsRefreshEvent);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull HomeFriendsRefreshEvent it) {
                Intrinsics.checkNotNullParameter(it, "it");
                FriendsFragment.refreshShowView$default(FriendsFragment.this, false, 1, null);
            }
        });
        new LifeEventBus(this, LoginOutEvent.class, new Function1<LoginOutEvent, Unit>() { // from class: com.qcwireless.smart.ui.friends.FriendsFragment.loadDataOnce.4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LoginOutEvent loginOutEvent) {
                invoke2(loginOutEvent);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull LoginOutEvent it) {
                Intrinsics.checkNotNullParameter(it, "it");
                FriendsFragment.refreshShowView$default(FriendsFragment.this, false, 1, null);
            }
        });
        new LifeEventBus(this, LoginSuccessEvent.class, new Function1<LoginSuccessEvent, Unit>() { // from class: com.qcwireless.smart.ui.friends.FriendsFragment.loadDataOnce.5
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LoginSuccessEvent loginSuccessEvent) {
                invoke2(loginSuccessEvent);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull LoginSuccessEvent it) {
                Intrinsics.checkNotNullParameter(it, "it");
                FriendsFragment.refreshShowView$default(FriendsFragment.this, false, 1, null);
            }
        });
        new LifeEventBus(this, RefreshFriendBgEvent.class, new Function1<RefreshFriendBgEvent, Unit>() { // from class: com.qcwireless.smart.ui.friends.FriendsFragment.loadDataOnce.6
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(RefreshFriendBgEvent refreshFriendBgEvent) {
                invoke2(refreshFriendBgEvent);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull RefreshFriendBgEvent it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (FriendsFragment.this.getMViewModel().getFirstStepModelLD().getValue() != null) {
                    FriendStepModel value = FriendsFragment.this.getMViewModel().getFirstStepModelLD().getValue();
                    Intrinsics.checkNotNull(value);
                    if (Intrinsics.areEqual(value.getUid(), String.valueOf(UserConfig.INSTANCE.getInstance().getUid()))) {
                        FriendStepModel value2 = FriendsFragment.this.getMViewModel().getFirstStepModelLD().getValue();
                        Intrinsics.checkNotNull(value2);
                        String bgUrl = value2.getBgUrl();
                        if (bgUrl == null || bgUrl.length() == 0) {
                            return;
                        }
                        FragmentFriendsBinding fragmentFriendsBinding5 = FriendsFragment.this.binding;
                        if (fragmentFriendsBinding5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            fragmentFriendsBinding5 = null;
                        }
                        ImageView ivTopBg = fragmentFriendsBinding5.j;
                        Intrinsics.checkNotNullExpressionValue(ivTopBg, "ivTopBg");
                        FriendStepModel value3 = FriendsFragment.this.getMViewModel().getFirstStepModelLD().getValue();
                        Intrinsics.checkNotNull(value3);
                        String bgUrl2 = value3.getBgUrl();
                        Boolean bool = Boolean.TRUE;
                        ImageExtKt.displayImage(ivTopBg, bgUrl2, (254 & 2) != 0 ? false : false, (254 & 4) != 0 ? null : null, (254 & 8) != 0 ? null : null, (254 & 16) != 0 ? null : null, (254 & 32) != 0 ? null : bool, (254 & 64) != 0 ? null : bool, (254 & 128) == 0 ? null : null);
                    }
                }
            }
        });
        FragmentFriendsBinding fragmentFriendsBinding5 = this.binding;
        if (fragmentFriendsBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentFriendsBinding5 = null;
        }
        ImageView imageView2 = fragmentFriendsBinding5.l.f;
        ViewKt.visible(imageView2);
        imageView2.setImageResource(R.mipmap.ic_lover_invite_list);
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.f6.v0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FriendsFragment.loadDataOnce$lambda$5$lambda$4(this.a, view);
            }
        });
        FragmentFriendsBinding fragmentFriendsBinding6 = this.binding;
        if (fragmentFriendsBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentFriendsBinding6 = null;
        }
        this.mAdapter = new RankingStepAdapter();
        fragmentFriendsBinding6.k.setLayoutManager(new LinearLayoutManager(getActivity()));
        RecyclerView recyclerView = fragmentFriendsBinding6.k;
        RankingStepAdapter rankingStepAdapter2 = this.mAdapter;
        if (rankingStepAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            rankingStepAdapter2 = null;
        }
        recyclerView.setAdapter(rankingStepAdapter2);
        RankingStepAdapter rankingStepAdapter3 = this.mAdapter;
        if (rankingStepAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            rankingStepAdapter3 = null;
        }
        rankingStepAdapter3.addChildClickViewIds(R.id.tv_like_num);
        fragmentFriendsBinding6.m.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.f6.w0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FriendsFragment.loadDataOnce$lambda$10$lambda$6(this.a, view);
            }
        });
        RankingStepAdapter rankingStepAdapter4 = this.mAdapter;
        if (rankingStepAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            rankingStepAdapter4 = null;
        }
        rankingStepAdapter4.setOnLikeClickListener(new Function3<RankingStepAdapter, View, Integer, Unit>() { // from class: com.qcwireless.smart.ui.friends.FriendsFragment$loadDataOnce$8$2
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(RankingStepAdapter rankingStepAdapter5, View view, Integer num) {
                invoke(rankingStepAdapter5, view, num.intValue());
                return Unit.a;
            }

            public final void invoke(@NotNull RankingStepAdapter adapter, @NotNull View view, int i) {
                Intrinsics.checkNotNullParameter(adapter, "adapter");
                Intrinsics.checkNotNullParameter(view, "view");
                RankingStepAdapter rankingStepAdapter5 = this.this$0.mAdapter;
                RankingStepAdapter rankingStepAdapter6 = null;
                if (rankingStepAdapter5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    rankingStepAdapter5 = null;
                }
                FriendStepModel item = rankingStepAdapter5.getItem(i);
                if (!Intrinsics.areEqual(item.getUid(), String.valueOf(UserConfig.INSTANCE.getInstance().getUid()))) {
                    if (item.getLike() == 0) {
                        item.setLikeNumber(item.getLikeNumber() + 1);
                        item.setLike(1);
                        this.this$0.getMViewModel().likeFriend(item.getUid(), String.valueOf(new DateUtil().getUnixTimestamp()));
                        RankingStepAdapter rankingStepAdapter7 = this.this$0.mAdapter;
                        if (rankingStepAdapter7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        } else {
                            rankingStepAdapter6 = rankingStepAdapter7;
                        }
                        rankingStepAdapter6.notifyItemChanged(i, RankingStepAdapter.LIKE_CLICK);
                        return;
                    }
                    item.setLikeNumber(item.getLikeNumber() - 1);
                    item.setLike(0);
                    this.this$0.getMViewModel().unlikeFriend(item.getUid(), String.valueOf(new DateUtil().getUnixTimestamp()));
                    RankingStepAdapter rankingStepAdapter8 = this.this$0.mAdapter;
                    if (rankingStepAdapter8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    } else {
                        rankingStepAdapter6 = rankingStepAdapter8;
                    }
                    rankingStepAdapter6.notifyItemChanged(i, RankingStepAdapter.LIKE_CLICK);
                    return;
                }
                FriendsFragment friendsFragment = this.this$0;
                FragmentActivity activity = friendsFragment.getActivity();
                if (activity != null) {
                    ArrayList<Pair> arrayList = new ArrayList();
                    Intent intent = new Intent(activity, (Class<?>) LikeFriendsListActivity.class);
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
                    friendsFragment.startActivity(intent);
                }
            }
        });
        RankingStepAdapter rankingStepAdapter5 = this.mAdapter;
        if (rankingStepAdapter5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            rankingStepAdapter5 = null;
        }
        rankingStepAdapter5.setOnItemChildClickListener(new OnItemChildClickListener() { // from class: com.realsil.sdk.bbpro.f6.x0
            @Override // com.chad.library.adapter.base.listener.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                FriendsFragment.loadDataOnce$lambda$10$lambda$7(this.a, baseQuickAdapter, view, i);
            }
        });
        RankingStepAdapter rankingStepAdapter6 = this.mAdapter;
        if (rankingStepAdapter6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        } else {
            rankingStepAdapter = rankingStepAdapter6;
        }
        rankingStepAdapter.setOnItemClickListener(new OnItemClickListener() { // from class: com.realsil.sdk.bbpro.f6.y0
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                FriendsFragment.loadDataOnce$lambda$10$lambda$8(this.a, baseQuickAdapter, view, i);
            }
        });
        fragmentFriendsBinding6.e.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.f6.z0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FriendsFragment.loadDataOnce$lambda$10$lambda$9(this.a, view);
            }
        });
        FriendsRankingVM mViewModel = getMViewModel();
        MutableLiveData<List<FriendStepModel>> rankingListLD = mViewModel.getRankingListLD();
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        final Function1<List<? extends FriendStepModel>, Unit> function1 = new Function1<List<? extends FriendStepModel>, Unit>() { // from class: com.qcwireless.smart.ui.friends.FriendsFragment$loadDataOnce$9$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends FriendStepModel> list) {
                invoke2((List<FriendStepModel>) list);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<FriendStepModel> list) {
                this.this$0.dismissLoadingDialog();
                RankingStepAdapter rankingStepAdapter7 = this.this$0.mAdapter;
                if (rankingStepAdapter7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    rankingStepAdapter7 = null;
                }
                rankingStepAdapter7.setList(list);
            }
        };
        rankingListLD.observe((FragmentActivity) activity, new Observer() { // from class: com.realsil.sdk.bbpro.f6.a1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FriendsFragment.loadDataOnce$lambda$15$lambda$11(function1, obj);
            }
        });
        MutableLiveData<FriendStepModel> mineStepModelLD = mViewModel.getMineStepModelLD();
        Activity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        final Function1<FriendStepModel, Unit> function12 = new Function1<FriendStepModel, Unit>() { // from class: com.qcwireless.smart.ui.friends.FriendsFragment$loadDataOnce$9$2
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
                FragmentFriendsBinding fragmentFriendsBinding7 = this.this$0.binding;
                FragmentFriendsBinding fragmentFriendsBinding8 = null;
                if (fragmentFriendsBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentFriendsBinding7 = null;
                }
                fragmentFriendsBinding7.q.setText(String.valueOf(friendStepModel.getRanking()));
                FragmentFriendsBinding fragmentFriendsBinding9 = this.this$0.binding;
                if (fragmentFriendsBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentFriendsBinding9 = null;
                }
                TextView textView = fragmentFriendsBinding9.o;
                String nickname = friendStepModel.getNickname();
                textView.setText((nickname == null || nickname.length() == 0) ? friendStepModel.getEmail() : friendStepModel.getNickname());
                FragmentFriendsBinding fragmentFriendsBinding10 = this.this$0.binding;
                if (fragmentFriendsBinding10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentFriendsBinding10 = null;
                }
                fragmentFriendsBinding10.r.setText(String.valueOf(friendStepModel.getStep()));
                FragmentFriendsBinding fragmentFriendsBinding11 = this.this$0.binding;
                if (fragmentFriendsBinding11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    fragmentFriendsBinding8 = fragmentFriendsBinding11;
                }
                fragmentFriendsBinding8.m.setText(String.valueOf(friendStepModel.getLikeNumber()));
            }
        };
        mineStepModelLD.observe((FragmentActivity) activity2, new Observer() { // from class: com.realsil.sdk.bbpro.f6.b1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FriendsFragment.loadDataOnce$lambda$15$lambda$12(function12, obj);
            }
        });
        MutableLiveData<FriendStepModel> firstStepModelLD = mViewModel.getFirstStepModelLD();
        Activity activity3 = getActivity();
        Intrinsics.checkNotNull(activity3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        final Function1<FriendStepModel, Unit> function13 = new Function1<FriendStepModel, Unit>() { // from class: com.qcwireless.smart.ui.friends.FriendsFragment$loadDataOnce$9$3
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
                String bgUrl = friendStepModel.getBgUrl();
                if (bgUrl == null || bgUrl.length() == 0) {
                    return;
                }
                FragmentFriendsBinding fragmentFriendsBinding7 = this.this$0.binding;
                if (fragmentFriendsBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentFriendsBinding7 = null;
                }
                ImageView ivTopBg = fragmentFriendsBinding7.j;
                Intrinsics.checkNotNullExpressionValue(ivTopBg, "ivTopBg");
                String bgUrl2 = friendStepModel.getBgUrl();
                Boolean bool = Boolean.TRUE;
                ImageExtKt.displayImage(ivTopBg, bgUrl2, (254 & 2) != 0 ? false : false, (254 & 4) != 0 ? null : null, (254 & 8) != 0 ? null : null, (254 & 16) != 0 ? null : null, (254 & 32) != 0 ? null : bool, (254 & 64) != 0 ? null : bool, (254 & 128) == 0 ? null : null);
            }
        };
        firstStepModelLD.observe((FragmentActivity) activity3, new Observer() { // from class: com.realsil.sdk.bbpro.f6.s0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FriendsFragment.loadDataOnce$lambda$15$lambda$13(function13, obj);
            }
        });
        MutableLiveData<List<FriendStepModel>> likeMeListLD = mViewModel.getLikeMeListLD();
        Activity activity4 = getActivity();
        Intrinsics.checkNotNull(activity4, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        final Function1<List<? extends FriendStepModel>, Unit> function14 = new Function1<List<? extends FriendStepModel>, Unit>() { // from class: com.qcwireless.smart.ui.friends.FriendsFragment$loadDataOnce$9$4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends FriendStepModel> list) {
                invoke2((List<FriendStepModel>) list);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<FriendStepModel> list) {
                FragmentFriendsBinding fragmentFriendsBinding7 = this.this$0.binding;
                RankingStepAdapter rankingStepAdapter7 = null;
                if (fragmentFriendsBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentFriendsBinding7 = null;
                }
                fragmentFriendsBinding7.m.setText(String.valueOf(list.size()));
                Intrinsics.checkNotNull(list);
                int i = 0;
                FriendStepModel friendStepModel = null;
                int i2 = -1;
                for (Object obj : list) {
                    int i3 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    FriendStepModel friendStepModel2 = (FriendStepModel) obj;
                    if (Intrinsics.areEqual(friendStepModel2.getUid(), String.valueOf(UserConfig.INSTANCE.getInstance().getUid()))) {
                        i2 = i;
                        friendStepModel = friendStepModel2;
                    }
                    i = i3;
                }
                if (i2 != -1) {
                    if (friendStepModel != null) {
                        friendStepModel.setLikeNumber(list.size());
                    }
                    RankingStepAdapter rankingStepAdapter8 = this.this$0.mAdapter;
                    if (rankingStepAdapter8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    } else {
                        rankingStepAdapter7 = rankingStepAdapter8;
                    }
                    rankingStepAdapter7.notifyItemChanged(i2, RankingStepAdapter.LIKE_CLICK);
                }
            }
        };
        likeMeListLD.observe((FragmentActivity) activity4, new Observer() { // from class: com.realsil.sdk.bbpro.f6.t0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FriendsFragment.loadDataOnce$lambda$15$lambda$14(function14, obj);
            }
        });
        new LifeEventBus(this, RefreshFriendEvent.class, new Function1<RefreshFriendEvent, Unit>() { // from class: com.qcwireless.smart.ui.friends.FriendsFragment.loadDataOnce.10
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(RefreshFriendEvent refreshFriendEvent) {
                invoke2(refreshFriendEvent);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull RefreshFriendEvent it) {
                Intrinsics.checkNotNullParameter(it, "it");
                FriendsFragment.this.getMViewModel().familyDataList();
            }
        });
        new LifeEventBus(this, RefreshLikeEvent.class, new Function1<RefreshLikeEvent, Unit>() { // from class: com.qcwireless.smart.ui.friends.FriendsFragment.loadDataOnce.11
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(RefreshLikeEvent refreshLikeEvent) {
                invoke2(refreshLikeEvent);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull RefreshLikeEvent it) {
                Intrinsics.checkNotNullParameter(it, "it");
                RankingStepAdapter rankingStepAdapter7 = FriendsFragment.this.mAdapter;
                RankingStepAdapter rankingStepAdapter8 = null;
                if (rankingStepAdapter7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    rankingStepAdapter7 = null;
                }
                int i = 0;
                int i2 = -1;
                for (Object obj : rankingStepAdapter7.getData()) {
                    int i3 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    if (Intrinsics.areEqual(((FriendStepModel) obj).getUid(), it.getUid())) {
                        i2 = i;
                    }
                    i = i3;
                }
                if (i2 != -1) {
                    RankingStepAdapter rankingStepAdapter9 = FriendsFragment.this.mAdapter;
                    if (rankingStepAdapter9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        rankingStepAdapter9 = null;
                    }
                    FriendStepModel item = rankingStepAdapter9.getItem(i2);
                    if (it.isLike()) {
                        item.setLikeNumber(item.getLikeNumber() + 1);
                        item.setLike(1);
                        FriendsFragment.this.getMViewModel().likeFriend(it.getUid(), String.valueOf(new DateUtil().getUnixTimestamp()));
                        RankingStepAdapter rankingStepAdapter10 = FriendsFragment.this.mAdapter;
                        if (rankingStepAdapter10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        } else {
                            rankingStepAdapter8 = rankingStepAdapter10;
                        }
                        rankingStepAdapter8.notifyItemChanged(i2, RankingStepAdapter.LIKE_CLICK);
                        return;
                    }
                    item.setLikeNumber(item.getLikeNumber() - 1);
                    item.setLike(0);
                    FriendsFragment.this.getMViewModel().unlikeFriend(it.getUid(), String.valueOf(new DateUtil().getUnixTimestamp()));
                    RankingStepAdapter rankingStepAdapter11 = FriendsFragment.this.mAdapter;
                    if (rankingStepAdapter11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    } else {
                        rankingStepAdapter8 = rankingStepAdapter11;
                    }
                    rankingStepAdapter8.notifyItemChanged(i2, RankingStepAdapter.LIKE_CLICK);
                }
            }
        });
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentFriendsBinding fragmentFriendsBindingInflate = FragmentFriendsBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(fragmentFriendsBindingInflate, "inflate(...)");
        this.binding = fragmentFriendsBindingInflate;
        if (fragmentFriendsBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentFriendsBindingInflate = null;
        }
        return fragmentFriendsBindingInflate.getRoot();
    }

    public final void refreshShowView(boolean firstTime) {
        FragmentFriendsBinding fragmentFriendsBinding = this.binding;
        if (fragmentFriendsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentFriendsBinding = null;
        }
        if (!UserConfig.INSTANCE.getInstance().getLoginStatus()) {
            ViewKt.gone(fragmentFriendsBinding.d);
            ViewKt.visible(fragmentFriendsBinding.f);
            return;
        }
        ViewKt.visible(fragmentFriendsBinding.d);
        ViewKt.gone(fragmentFriendsBinding.f);
        getMViewModel().familyDataList();
        if (NetWorkUtils.INSTANCE.isNetworkAvailable(getActivity())) {
            return;
        }
        String string = getString(R.string.qc_text_223);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        GlobalKt.showToast$default(string, 0, 1, null);
    }
}
