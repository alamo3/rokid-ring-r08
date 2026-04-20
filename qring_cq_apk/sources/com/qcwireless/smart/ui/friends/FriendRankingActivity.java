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
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.elvishew.xlog.Logger;
import com.elvishew.xlog.XLog;
import com.google.android.gms.common.Scopes;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.MoshiUtils;
import com.qcwireless.smart.base.utils.MoshiUtilsKt;
import com.qcwireless.smart.base.utils.TypeToken;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityFriendsRankingBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.ext.StringExtKt;
import com.qcwireless.smart.ui.base.util.NetWorkUtils;
import com.qcwireless.smart.ui.friends.FriendRankingActivity;
import com.qcwireless.smart.ui.friends.adapter.RankingStepAdapter;
import com.qcwireless.smart.ui.friends.bean.FriendsViewBean;
import com.qcwireless.smart.ui.friends.event.LifeEventBus;
import com.qcwireless.smart.ui.friends.event.RefreshFriendBgEvent;
import com.qcwireless.smart.ui.friends.event.RefreshFriendEvent;
import com.qcwireless.smart.ui.friends.event.RefreshLikeEvent;
import com.qcwireless.smart.ui.friends.ext.ImageExtKt;
import com.qcwireless.smart.ui.friends.model.FriendStepModel;
import com.qcwireless.smart.ui.friends.util.ShareImageGenerator;
import com.qcwireless.smart.ui.friends.vm.FriendsRankingVM;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Types;
import java.io.Serializable;
import java.lang.reflect.ParameterizedType;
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
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 %2\u00020\u0001:\u0001%B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0016\u001a\u00020\u0017J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u0012\u0010\u001a\u001a\u00020\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0014J\b\u0010\u001d\u001a\u00020\u0017H\u0014J0\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J0\u0010$\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0003\u001a\u00020\u0004H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/qcwireless/smart/ui/friends/FriendRankingActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "()V", "bgUrl", "", "binding", "Lcom/qcwireless/smart/databinding/ActivityFriendsRankingBinding;", "mAdapter", "Lcom/qcwireless/smart/ui/friends/adapter/RankingStepAdapter;", "mViewModel", "Lcom/qcwireless/smart/ui/friends/vm/FriendsRankingVM;", "getMViewModel", "()Lcom/qcwireless/smart/ui/friends/vm/FriendsRankingVM;", "mViewModel$delegate", "Lkotlin/Lazy;", "mineRank", "Lcom/qcwireless/smart/ui/friends/bean/FriendsViewBean;", "rankList", "", "Lcom/qcwireless/smart/ui/friends/model/FriendStepModel;", "shareJob", "Lkotlinx/coroutines/Job;", "cleanGlideCache", "", "isFullScreen", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "setupViews", "shareStepImage", "name", Scopes.EMAIL, "ranking", "", "step", "showShare", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFriendRankingActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FriendRankingActivity.kt\ncom/qcwireless/smart/ui/friends/FriendRankingActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n+ 4 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n+ 5 LifeEventBus.kt\ncom/qcwireless/smart/ui/friends/event/LifeEventBusKt\n+ 6 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,387:1\n54#2,3:388\n42#3,2:391\n33#3:394\n85#3:395\n99#4:393\n18#5:396\n18#5:397\n18#5:398\n16#6,9:399\n25#6,2:409\n86#6,38:411\n27#6:449\n16#6,9:450\n25#6,2:460\n86#6,38:462\n27#6:500\n16#6,9:501\n25#6,2:511\n86#6,38:513\n27#6:551\n16#6,9:552\n25#6,2:562\n86#6,38:564\n27#6:602\n16#6,9:603\n25#6,2:613\n86#6,38:615\n27#6:653\n1#7:408\n1#7:459\n1#7:510\n1#7:561\n1#7:612\n*S KotlinDebug\n*F\n+ 1 FriendRankingActivity.kt\ncom/qcwireless/smart/ui/friends/FriendRankingActivity\n*L\n48#1:388,3\n71#1:391,2\n74#1:394\n74#1:395\n74#1:393\n120#1:396\n278#1:397\n281#1:398\n144#1:399,9\n144#1:409,2\n144#1:411,38\n144#1:449\n157#1:450,9\n157#1:460,2\n157#1:462,38\n157#1:500\n199#1:501,9\n199#1:511,2\n199#1:513,38\n199#1:551\n206#1:552,9\n206#1:562,2\n206#1:564,38\n206#1:602\n216#1:603,9\n216#1:613,2\n216#1:615,38\n216#1:653\n144#1:408\n157#1:459\n199#1:510\n206#1:561\n216#1:612\n*E\n"})
public final class FriendRankingActivity extends BaseActivity {

    @NotNull
    public static final String MINE_RANK = "mine_rank";

    @NotNull
    public static final String RANK_LIST = "rank_list";

    @Nullable
    private String bgUrl;
    private ActivityFriendsRankingBinding binding;
    private RankingStepAdapter mAdapter;

    /* JADX INFO: renamed from: mViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mViewModel;

    @Nullable
    private FriendsViewBean mineRank;

    @NotNull
    private List<FriendStepModel> rankList;

    @Nullable
    private Job shareJob;

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.friends.FriendRankingActivity$shareStepImage$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.friends.FriendRankingActivity$shareStepImage$1", f = "FriendRankingActivity.kt", i = {}, l = {325}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07511 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $bgUrl;
        final /* synthetic */ String $email;
        final /* synthetic */ String $name;
        final /* synthetic */ int $ranking;
        final /* synthetic */ int $step;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07511(String str, String str2, int i, int i2, String str3, Continuation<? super C07511> continuation) {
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
            return FriendRankingActivity.this.new C07511(this.$name, this.$email, this.$ranking, this.$step, this.$bgUrl, continuation);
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
                FriendRankingActivity friendRankingActivity = FriendRankingActivity.this;
                String str = this.$name;
                String str2 = this.$email;
                int i2 = this.$ranking;
                int i3 = this.$step;
                String str3 = this.$bgUrl;
                this.label = 1;
                obj = shareImageGenerator.generateShareImageNet(friendRankingActivity, str, str2, i2, i3, str3, this);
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
                FriendRankingActivity friendRankingActivity2 = FriendRankingActivity.this;
                Uri uriSaveBitmapToFile = ShareImageGenerator.INSTANCE.saveBitmapToFile(friendRankingActivity2, bitmap);
                if (uriSaveBitmapToFile != null) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("image/png");
                    intent.putExtra("android.intent.extra.STREAM", uriSaveBitmapToFile);
                    intent.addFlags(1);
                    friendRankingActivity2.startActivity(Intent.createChooser(intent, friendRankingActivity2.getString(R.string.friends_text_69)));
                    unit2 = Unit.a;
                } else {
                    unit2 = null;
                }
                if (unit2 == null) {
                    String string = friendRankingActivity2.getString(R.string.friends_text_70);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    GlobalKt.showToast$default(string, 0, 1, null);
                }
                unit = Unit.a;
            } else {
                unit = null;
            }
            if (unit == null) {
                String string2 = FriendRankingActivity.this.getString(R.string.friends_text_70);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                GlobalKt.showToast$default(string2, 0, 1, null);
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C07511) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    public FriendRankingActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.mViewModel = LazyKt.lazy(new Function0<FriendsRankingVM>() { // from class: com.qcwireless.smart.ui.friends.FriendRankingActivity$special$$inlined$viewModel$default$1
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
        this.rankList = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FriendsRankingVM getMViewModel() {
        return (FriendsRankingVM) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1$lambda$0(FriendRankingActivity this$0, View view) {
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
    public static final void setupViews$lambda$13$lambda$10(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$13$lambda$11(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$13$lambda$12(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$13$lambda$9(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$3$lambda$2(FriendRankingActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ArrayList<Pair> arrayList = new ArrayList();
        Intent intent = new Intent(this$0, (Class<?>) FriendsInviteListActivity.class);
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
    public static final void setupViews$lambda$8$lambda$4(FriendRankingActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ArrayList<Pair> arrayList = new ArrayList();
        Intent intent = new Intent(this$0, (Class<?>) LikeFriendsListActivity.class);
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
    public static final void setupViews$lambda$8$lambda$5(FriendRankingActivity this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        RankingStepAdapter rankingStepAdapter = this$0.mAdapter;
        if (rankingStepAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            rankingStepAdapter = null;
        }
        FriendStepModel item = rankingStepAdapter.getItem(i);
        if (view.getId() != R.id.iv_like && view.getId() == R.id.tv_like_num && Intrinsics.areEqual(item.getUid(), String.valueOf(UserConfig.INSTANCE.getInstance().getUid()))) {
            ArrayList<Pair> arrayList = new ArrayList();
            Intent intent = new Intent(this$0, (Class<?>) LikeFriendsListActivity.class);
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
    public static final void setupViews$lambda$8$lambda$6(FriendRankingActivity this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        RankingStepAdapter rankingStepAdapter = this$0.mAdapter;
        if (rankingStepAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            rankingStepAdapter = null;
        }
        Pair pair = new Pair(FriendHomeActivity.DATA_MODEL, MoshiUtilsKt.toJson(rankingStepAdapter.getItem(i)));
        ArrayList<Pair> arrayList = new ArrayList();
        arrayList.add(pair);
        Intent intent = new Intent(this$0, (Class<?>) FriendHomeActivity.class);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$8$lambda$7(FriendRankingActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.getMViewModel().getMineStepModelLD().getValue() != null) {
            FriendStepModel value = this$0.getMViewModel().getMineStepModelLD().getValue();
            Intrinsics.checkNotNull(value);
            Pair pair = new Pair(FriendHomeActivity.DATA_MODEL, MoshiUtilsKt.toJson(value));
            ArrayList<Pair> arrayList = new ArrayList();
            arrayList.add(pair);
            Intent intent = new Intent(this$0, (Class<?>) FriendHomeActivity.class);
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

    private final void shareStepImage(String name, String email, int ranking, int step, String bgUrl) {
        Job job = this.shareJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C07511(name, email, ranking, step, bgUrl, null), 3, null);
        jobLaunch$default.invokeOnCompletion(new Function1<Throwable, Unit>() { // from class: com.qcwireless.smart.ui.friends.FriendRankingActivity$shareStepImage$2$1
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
        Uri uriGenerateAndSaveShareImage = ShareImageGenerator.INSTANCE.generateAndSaveShareImage(this, name, email, ranking, step, bgUrl);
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
        Glide.get(this).clearMemory();
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<FriendRankingActivity, Unit>() { // from class: com.qcwireless.smart.ui.friends.FriendRankingActivity.cleanGlideCache.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(FriendRankingActivity friendRankingActivity) {
                invoke2(friendRankingActivity);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull FriendRankingActivity ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                Glide.get(FriendRankingActivity.this).clearDiskCache();
                XLog.i("Glide 缓存清除成功");
            }
        });
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
    public boolean isFullScreen() {
        return false;
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityFriendsRankingBinding activityFriendsRankingBindingInflate = ActivityFriendsRankingBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityFriendsRankingBindingInflate, "inflate(...)");
        this.binding = activityFriendsRankingBindingInflate;
        if (activityFriendsRankingBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFriendsRankingBindingInflate = null;
        }
        ConstraintLayout root = activityFriendsRankingBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
        String stringExtra = getIntent().getStringExtra(RANK_LIST);
        if (stringExtra == null) {
            stringExtra = "";
        }
        String stringExtra2 = getIntent().getStringExtra(MINE_RANK);
        String str = stringExtra2 != null ? stringExtra2 : "";
        try {
            if (stringExtra.length() > 0) {
                MoshiUtils moshiUtils = MoshiUtils.a;
                ParameterizedType parameterizedTypeNewParameterizedType = Types.newParameterizedType(List.class, FriendStepModel.class);
                Intrinsics.checkNotNullExpressionValue(parameterizedTypeNewParameterizedType, "newParameterizedType(...)");
                List<FriendStepModel> arrayList = (List) moshiUtils.fromJson(stringExtra, parameterizedTypeNewParameterizedType);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                this.rankList = arrayList;
            }
            if (str.length() > 0) {
                JsonAdapter jsonAdapterAdapter = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<FriendsViewBean>() { // from class: com.qcwireless.smart.ui.friends.FriendRankingActivity$onCreate$$inlined$fromJson$1
                }.getType());
                Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
                this.mineRank = (FriendsViewBean) jsonAdapterAdapter.fromJson(str);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        getMViewModel().familyDataListByLocation(this.rankList, this.mineRank);
        getMViewModel().familyDataList();
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        ActivityFriendsRankingBinding activityFriendsRankingBinding = this.binding;
        RankingStepAdapter rankingStepAdapter = null;
        if (activityFriendsRankingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFriendsRankingBinding = null;
        }
        activityFriendsRankingBinding.j.h.setText(getString(R.string.friends_text_2));
        ActivityFriendsRankingBinding activityFriendsRankingBinding2 = this.binding;
        if (activityFriendsRankingBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFriendsRankingBinding2 = null;
        }
        ImageView imageView = activityFriendsRankingBinding2.j.c;
        ViewKt.visible(imageView);
        imageView.setImageResource(R.mipmap.ic_share);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.f6.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FriendRankingActivity.setupViews$lambda$1$lambda$0(this.a, view);
            }
        });
        if (!NetWorkUtils.INSTANCE.isNetworkAvailable(this)) {
            String string = getString(R.string.qc_text_223);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
            return;
        }
        new LifeEventBus(this, RefreshFriendBgEvent.class, new Function1<RefreshFriendBgEvent, Unit>() { // from class: com.qcwireless.smart.ui.friends.FriendRankingActivity.setupViews.2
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
                if (FriendRankingActivity.this.getMViewModel().getFirstStepModelLD().getValue() != null) {
                    FriendStepModel value = FriendRankingActivity.this.getMViewModel().getFirstStepModelLD().getValue();
                    Intrinsics.checkNotNull(value);
                    if (Intrinsics.areEqual(value.getUid(), String.valueOf(UserConfig.INSTANCE.getInstance().getUid()))) {
                        FriendStepModel value2 = FriendRankingActivity.this.getMViewModel().getFirstStepModelLD().getValue();
                        Intrinsics.checkNotNull(value2);
                        String bgUrl = value2.getBgUrl();
                        ActivityFriendsRankingBinding activityFriendsRankingBinding3 = null;
                        if (bgUrl == null || bgUrl.length() == 0) {
                            ActivityFriendsRankingBinding activityFriendsRankingBinding4 = FriendRankingActivity.this.binding;
                            if (activityFriendsRankingBinding4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                            } else {
                                activityFriendsRankingBinding3 = activityFriendsRankingBinding4;
                            }
                            activityFriendsRankingBinding3.h.setImageResource(R.mipmap.bg_friend_default);
                            return;
                        }
                        ActivityFriendsRankingBinding activityFriendsRankingBinding5 = FriendRankingActivity.this.binding;
                        if (activityFriendsRankingBinding5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityFriendsRankingBinding3 = activityFriendsRankingBinding5;
                        }
                        ImageView imageView2 = activityFriendsRankingBinding3.h;
                        FriendStepModel value3 = FriendRankingActivity.this.getMViewModel().getFirstStepModelLD().getValue();
                        Intrinsics.checkNotNull(value3);
                        String bgUrl2 = value3.getBgUrl();
                        int i = R.mipmap.bg_friend_default;
                        Intrinsics.checkNotNull(imageView2);
                        Integer numValueOf = Integer.valueOf(i);
                        Boolean bool = Boolean.TRUE;
                        ImageExtKt.displayImage(imageView2, bgUrl2, (254 & 2) != 0 ? false : false, (254 & 4) != 0 ? null : null, (254 & 8) != 0 ? null : null, (254 & 16) != 0 ? null : numValueOf, (254 & 32) != 0 ? null : bool, (254 & 64) != 0 ? null : bool, (254 & 128) == 0 ? null : null);
                    }
                }
            }
        });
        ActivityFriendsRankingBinding activityFriendsRankingBinding3 = this.binding;
        if (activityFriendsRankingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFriendsRankingBinding3 = null;
        }
        ImageView imageView2 = activityFriendsRankingBinding3.j.f;
        ViewKt.visible(imageView2);
        imageView2.setImageResource(R.mipmap.ic_friends_invite_list);
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.f6.e0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FriendRankingActivity.setupViews$lambda$3$lambda$2(this.a, view);
            }
        });
        ActivityFriendsRankingBinding activityFriendsRankingBinding4 = this.binding;
        if (activityFriendsRankingBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFriendsRankingBinding4 = null;
        }
        this.mAdapter = new RankingStepAdapter();
        activityFriendsRankingBinding4.i.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView = activityFriendsRankingBinding4.i;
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
        activityFriendsRankingBinding4.k.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.f6.f0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FriendRankingActivity.setupViews$lambda$8$lambda$4(this.a, view);
            }
        });
        RankingStepAdapter rankingStepAdapter4 = this.mAdapter;
        if (rankingStepAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            rankingStepAdapter4 = null;
        }
        rankingStepAdapter4.setOnLikeClickListener(new Function3<RankingStepAdapter, View, Integer, Unit>() { // from class: com.qcwireless.smart.ui.friends.FriendRankingActivity$setupViews$4$2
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
                FriendRankingActivity friendRankingActivity = this.this$0;
                ArrayList<Pair> arrayList = new ArrayList();
                Intent intent = new Intent(friendRankingActivity, (Class<?>) LikeFriendsListActivity.class);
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
                friendRankingActivity.startActivity(intent);
            }
        });
        RankingStepAdapter rankingStepAdapter5 = this.mAdapter;
        if (rankingStepAdapter5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            rankingStepAdapter5 = null;
        }
        rankingStepAdapter5.setOnItemChildClickListener(new OnItemChildClickListener() { // from class: com.realsil.sdk.bbpro.f6.g0
            @Override // com.chad.library.adapter.base.listener.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                FriendRankingActivity.setupViews$lambda$8$lambda$5(this.a, baseQuickAdapter, view, i);
            }
        });
        RankingStepAdapter rankingStepAdapter6 = this.mAdapter;
        if (rankingStepAdapter6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        } else {
            rankingStepAdapter = rankingStepAdapter6;
        }
        rankingStepAdapter.setOnItemClickListener(new OnItemClickListener() { // from class: com.realsil.sdk.bbpro.f6.h0
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                FriendRankingActivity.setupViews$lambda$8$lambda$6(this.a, baseQuickAdapter, view, i);
            }
        });
        activityFriendsRankingBinding4.e.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.f6.i0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FriendRankingActivity.setupViews$lambda$8$lambda$7(this.a, view);
            }
        });
        FriendsRankingVM mViewModel = getMViewModel();
        MutableLiveData<List<FriendStepModel>> rankingListLD = mViewModel.getRankingListLD();
        final Function1<List<? extends FriendStepModel>, Unit> function1 = new Function1<List<? extends FriendStepModel>, Unit>() { // from class: com.qcwireless.smart.ui.friends.FriendRankingActivity$setupViews$5$1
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
                Logger.Builder builderTag = XLog.tag("bgUrlTest");
                Intrinsics.checkNotNull(list);
                builderTag.i("rankingListLD:" + MoshiUtilsKt.toJson(list));
                RankingStepAdapter rankingStepAdapter7 = this.this$0.mAdapter;
                if (rankingStepAdapter7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    rankingStepAdapter7 = null;
                }
                rankingStepAdapter7.setList(list);
            }
        };
        rankingListLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.f6.j0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FriendRankingActivity.setupViews$lambda$13$lambda$9(function1, obj);
            }
        });
        MutableLiveData<FriendStepModel> mineStepModelLD = mViewModel.getMineStepModelLD();
        final Function1<FriendStepModel, Unit> function12 = new Function1<FriendStepModel, Unit>() { // from class: com.qcwireless.smart.ui.friends.FriendRankingActivity$setupViews$5$2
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
                ActivityFriendsRankingBinding activityFriendsRankingBinding5 = this.this$0.binding;
                ActivityFriendsRankingBinding activityFriendsRankingBinding6 = null;
                if (activityFriendsRankingBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityFriendsRankingBinding5 = null;
                }
                activityFriendsRankingBinding5.m.setText(String.valueOf(friendStepModel.getRanking()));
                ActivityFriendsRankingBinding activityFriendsRankingBinding7 = this.this$0.binding;
                if (activityFriendsRankingBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityFriendsRankingBinding7 = null;
                }
                TextView textView = activityFriendsRankingBinding7.l;
                String nickname = friendStepModel.getNickname();
                textView.setText((nickname == null || nickname.length() == 0) ? StringExtKt.emailPreName(friendStepModel.getEmail()) : friendStepModel.getNickname());
                ActivityFriendsRankingBinding activityFriendsRankingBinding8 = this.this$0.binding;
                if (activityFriendsRankingBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityFriendsRankingBinding8 = null;
                }
                activityFriendsRankingBinding8.n.setText(String.valueOf(friendStepModel.getStep()));
                ActivityFriendsRankingBinding activityFriendsRankingBinding9 = this.this$0.binding;
                if (activityFriendsRankingBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityFriendsRankingBinding6 = activityFriendsRankingBinding9;
                }
                activityFriendsRankingBinding6.k.setText(String.valueOf(friendStepModel.getLikeNumber()));
            }
        };
        mineStepModelLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.f6.k0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FriendRankingActivity.setupViews$lambda$13$lambda$10(function12, obj);
            }
        });
        MutableLiveData<FriendStepModel> firstStepModelLD = mViewModel.getFirstStepModelLD();
        final Function1<FriendStepModel, Unit> function13 = new Function1<FriendStepModel, Unit>() { // from class: com.qcwireless.smart.ui.friends.FriendRankingActivity$setupViews$5$3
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
                XLog.tag("bgUrlTest").i("it.bgUrl:" + friendStepModel.getBgUrl());
                String bgUrl = friendStepModel.getBgUrl();
                ActivityFriendsRankingBinding activityFriendsRankingBinding5 = null;
                if (bgUrl == null || bgUrl.length() == 0) {
                    ActivityFriendsRankingBinding activityFriendsRankingBinding6 = this.this$0.binding;
                    if (activityFriendsRankingBinding6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityFriendsRankingBinding5 = activityFriendsRankingBinding6;
                    }
                    activityFriendsRankingBinding5.h.setImageResource(R.mipmap.bg_friend_default);
                } else if (!Intrinsics.areEqual(this.this$0.bgUrl, friendStepModel.getBgUrl())) {
                    ActivityFriendsRankingBinding activityFriendsRankingBinding7 = this.this$0.binding;
                    if (activityFriendsRankingBinding7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityFriendsRankingBinding5 = activityFriendsRankingBinding7;
                    }
                    ImageView imageView3 = activityFriendsRankingBinding5.h;
                    String bgUrl2 = friendStepModel.getBgUrl();
                    int i = R.mipmap.bg_friend_default;
                    Intrinsics.checkNotNull(imageView3);
                    Integer numValueOf = Integer.valueOf(i);
                    Boolean bool = Boolean.TRUE;
                    ImageExtKt.displayImage(imageView3, bgUrl2, (254 & 2) != 0 ? false : false, (254 & 4) != 0 ? null : null, (254 & 8) != 0 ? null : null, (254 & 16) != 0 ? null : numValueOf, (254 & 32) != 0 ? null : bool, (254 & 64) != 0 ? null : bool, (254 & 128) == 0 ? null : null);
                }
                this.this$0.bgUrl = friendStepModel.getBgUrl();
            }
        };
        firstStepModelLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.f6.l0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FriendRankingActivity.setupViews$lambda$13$lambda$11(function13, obj);
            }
        });
        MutableLiveData<List<FriendStepModel>> likeMeListLD = mViewModel.getLikeMeListLD();
        final Function1<List<? extends FriendStepModel>, Unit> function14 = new Function1<List<? extends FriendStepModel>, Unit>() { // from class: com.qcwireless.smart.ui.friends.FriendRankingActivity$setupViews$5$4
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
                ActivityFriendsRankingBinding activityFriendsRankingBinding5 = this.this$0.binding;
                RankingStepAdapter rankingStepAdapter7 = null;
                if (activityFriendsRankingBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityFriendsRankingBinding5 = null;
                }
                activityFriendsRankingBinding5.k.setText(String.valueOf(list.size()));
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
        likeMeListLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.f6.m0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FriendRankingActivity.setupViews$lambda$13$lambda$12(function14, obj);
            }
        });
        new LifeEventBus(this, RefreshFriendEvent.class, new Function1<RefreshFriendEvent, Unit>() { // from class: com.qcwireless.smart.ui.friends.FriendRankingActivity.setupViews.6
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
                FriendRankingActivity.this.getMViewModel().familyDataList();
            }
        });
        new LifeEventBus(this, RefreshLikeEvent.class, new Function1<RefreshLikeEvent, Unit>() { // from class: com.qcwireless.smart.ui.friends.FriendRankingActivity.setupViews.7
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
                RankingStepAdapter rankingStepAdapter7 = FriendRankingActivity.this.mAdapter;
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
                    RankingStepAdapter rankingStepAdapter9 = FriendRankingActivity.this.mAdapter;
                    if (rankingStepAdapter9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        rankingStepAdapter9 = null;
                    }
                    FriendStepModel item = rankingStepAdapter9.getItem(i2);
                    if (it.isLike()) {
                        item.setLikeNumber(item.getLikeNumber() + 1);
                        item.setLike(1);
                        FriendRankingActivity.this.getMViewModel().likeFriend(it.getUid(), String.valueOf(new DateUtil().getUnixTimestamp()));
                        RankingStepAdapter rankingStepAdapter10 = FriendRankingActivity.this.mAdapter;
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
                    FriendRankingActivity.this.getMViewModel().unlikeFriend(it.getUid(), String.valueOf(new DateUtil().getUnixTimestamp()));
                    RankingStepAdapter rankingStepAdapter11 = FriendRankingActivity.this.mAdapter;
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
}
