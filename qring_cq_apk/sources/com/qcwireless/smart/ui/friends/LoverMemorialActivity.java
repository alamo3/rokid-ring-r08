package com.qcwireless.smart.ui.friends;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.SpannableString;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.MoshiUtils;
import com.qcwireless.smart.base.utils.MoshiUtilsKt;
import com.qcwireless.smart.base.utils.TypeToken;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityLoverMemorialBinding;
import com.qcwireless.smart.databinding.LayoutTitleBarBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.ext.StringExtKt;
import com.qcwireless.smart.ui.friends.LoverMemorialActivity;
import com.qcwireless.smart.ui.friends.adapter.MemorialModelAdapter;
import com.qcwireless.smart.ui.friends.event.LifeEventBus;
import com.qcwireless.smart.ui.friends.event.RefreshMemorialEvent;
import com.qcwireless.smart.ui.friends.model.LoverSpaceModel;
import com.qcwireless.smart.ui.friends.model.MemorialModel;
import com.qcwireless.smart.ui.friends.util.FriendUtilKt;
import com.qcwireless.smart.ui.friends.vm.LoverSpaceVM;
import com.squareup.moshi.JsonAdapter;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 '2\u00020\u0001:\u0001'B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001f\u001a\u00020 H\u0016J\b\u0010!\u001a\u00020\"H\u0002J\u0012\u0010#\u001a\u00020\"2\b\u0010$\u001a\u0004\u0018\u00010%H\u0014J\b\u0010&\u001a\u00020\"H\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001c\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\b\"\u0004\b\u001e\u0010\n¨\u0006("}, d2 = {"Lcom/qcwireless/smart/ui/friends/LoverMemorialActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "()V", "binding", "Lcom/qcwireless/smart/databinding/ActivityLoverMemorialBinding;", "coupleUid", "", "getCoupleUid", "()Ljava/lang/String;", "setCoupleUid", "(Ljava/lang/String;)V", "loverSpaceData", "Lcom/qcwireless/smart/ui/friends/model/LoverSpaceModel;", "getLoverSpaceData", "()Lcom/qcwireless/smart/ui/friends/model/LoverSpaceModel;", "setLoverSpaceData", "(Lcom/qcwireless/smart/ui/friends/model/LoverSpaceModel;)V", "loverUid", "", "Ljava/lang/Long;", "mAdapter", "Lcom/qcwireless/smart/ui/friends/adapter/MemorialModelAdapter;", "mViewModel", "Lcom/qcwireless/smart/ui/friends/vm/LoverSpaceVM;", "getMViewModel", "()Lcom/qcwireless/smart/ui/friends/vm/LoverSpaceVM;", "mViewModel$delegate", "Lkotlin/Lazy;", "mineName", "getMineName", "setMineName", "isFullScreen", "", "observer", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "setupViews", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLoverMemorialActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoverMemorialActivity.kt\ncom/qcwireless/smart/ui/friends/LoverMemorialActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n+ 4 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n+ 5 LifeEventBus.kt\ncom/qcwireless/smart/ui/friends/event/LifeEventBusKt\n+ 6 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,152:1\n54#2,3:153\n99#3:156\n33#4:157\n85#4:158\n18#5:159\n16#6,9:160\n25#6,2:170\n86#6,38:172\n27#6:210\n16#6,9:211\n25#6,2:221\n86#6,38:223\n27#6:261\n1#7:169\n1#7:220\n*S KotlinDebug\n*F\n+ 1 LoverMemorialActivity.kt\ncom/qcwireless/smart/ui/friends/LoverMemorialActivity\n*L\n28#1:153,3\n57#1:156\n57#1:157\n57#1:158\n136#1:159\n93#1:160,9\n93#1:170,2\n93#1:172,38\n93#1:210\n117#1:211,9\n117#1:221,2\n117#1:223,38\n117#1:261\n93#1:169\n117#1:220\n*E\n"})
public final class LoverMemorialActivity extends BaseActivity {

    @NotNull
    public static final String LOVER_DATA = "lover_data";

    @NotNull
    public static final String LOVER_UID = "lover_uid";

    @NotNull
    public static final String MINE_NAME = "mine_name";
    private ActivityLoverMemorialBinding binding;

    @NotNull
    private String coupleUid;

    @Nullable
    private LoverSpaceModel loverSpaceData;

    @Nullable
    private Long loverUid;
    private MemorialModelAdapter mAdapter;

    /* JADX INFO: renamed from: mViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mViewModel;

    @NotNull
    private String mineName;

    public LoverMemorialActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.mViewModel = LazyKt.lazy(new Function0<LoverSpaceVM>() { // from class: com.qcwireless.smart.ui.friends.LoverMemorialActivity$special$$inlined$viewModel$default$1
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
        this.mineName = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LoverSpaceVM getMViewModel() {
        return (LoverSpaceVM) this.mViewModel.getValue();
    }

    private final void observer() {
        MutableLiveData<List<MemorialModel>> memorialListLD = getMViewModel().getMemorialListLD();
        final Function1<List<MemorialModel>, Unit> function1 = new Function1<List<MemorialModel>, Unit>() { // from class: com.qcwireless.smart.ui.friends.LoverMemorialActivity$observer$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<MemorialModel> list) {
                invoke2(list);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<MemorialModel> list) {
                MemorialModelAdapter memorialModelAdapter = this.this$0.mAdapter;
                if (memorialModelAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    memorialModelAdapter = null;
                }
                memorialModelAdapter.setList(list);
            }
        };
        memorialListLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.f6.a2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LoverMemorialActivity.observer$lambda$6$lambda$5(function1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$6$lambda$5(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$2$lambda$1(LoverMemorialActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Pair pair = new Pair("couple_uid", this$0.coupleUid);
        Long l = this$0.loverUid;
        List listListOf = CollectionsKt.listOf((Object[]) new Pair[]{pair, new Pair("lover_uid", Long.valueOf(l != null ? l.longValue() : 0L))});
        ArrayList<Pair> arrayList = new ArrayList();
        if (listListOf != null) {
            arrayList.addAll(listListOf);
        }
        Intent intent = new Intent(this$0, (Class<?>) AddMemorialActivity.class);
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
    public static final void setupViews$lambda$4$lambda$3(LoverMemorialActivity this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        MemorialModelAdapter memorialModelAdapter = this$0.mAdapter;
        if (memorialModelAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            memorialModelAdapter = null;
        }
        Pair pair = new Pair("data_json", MoshiUtilsKt.toJson(memorialModelAdapter.getItem(i)));
        Pair pair2 = new Pair("couple_uid", this$0.coupleUid);
        Long l = this$0.loverUid;
        List listListOf = CollectionsKt.listOf((Object[]) new Pair[]{pair, pair2, new Pair("lover_uid", Long.valueOf(l != null ? l.longValue() : 0L))});
        ArrayList<Pair> arrayList = new ArrayList();
        if (listListOf != null) {
            arrayList.addAll(listListOf);
        }
        Intent intent = new Intent(this$0, (Class<?>) MemorialDetailActivity.class);
        for (Pair pair3 : arrayList) {
            if (pair3 != null) {
                String str = (String) pair3.getFirst();
                Object second = pair3.getSecond();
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

    @NotNull
    public final String getCoupleUid() {
        return this.coupleUid;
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
        super.onCreate(savedInstanceState);
        ActivityLoverMemorialBinding activityLoverMemorialBindingInflate = ActivityLoverMemorialBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityLoverMemorialBindingInflate, "inflate(...)");
        this.binding = activityLoverMemorialBindingInflate;
        if (activityLoverMemorialBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLoverMemorialBindingInflate = null;
        }
        ConstraintLayout root = activityLoverMemorialBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    public final void setCoupleUid(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.coupleUid = str;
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
        String strEmailPreName;
        String uniqueId;
        super.setupViews();
        observer();
        ActivityLoverMemorialBinding activityLoverMemorialBinding = this.binding;
        MemorialModelAdapter memorialModelAdapter = null;
        if (activityLoverMemorialBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLoverMemorialBinding = null;
        }
        activityLoverMemorialBinding.e.h.setText(getString(R.string.friends_text_45));
        String stringExtra = getIntent().getStringExtra("lover_data");
        String str = "";
        if (stringExtra == null) {
            stringExtra = "";
        }
        String stringExtra2 = getIntent().getStringExtra("mine_name");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.mineName = stringExtra2;
        this.loverUid = Long.valueOf(getIntent().getLongExtra("lover_uid", 0L));
        if (stringExtra.length() > 0) {
            JsonAdapter jsonAdapterAdapter = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<LoverSpaceModel>() { // from class: com.qcwireless.smart.ui.friends.LoverMemorialActivity$setupViews$$inlined$fromJson$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
            LoverSpaceModel loverSpaceModel = (LoverSpaceModel) jsonAdapterAdapter.fromJson(stringExtra);
            this.loverSpaceData = loverSpaceModel;
            if (loverSpaceModel != null && (uniqueId = loverSpaceModel.getUniqueId()) != null) {
                str = uniqueId;
            }
            this.coupleUid = str;
            getMViewModel().loverEventList(this.coupleUid);
            ActivityLoverMemorialBinding activityLoverMemorialBinding2 = this.binding;
            if (activityLoverMemorialBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLoverMemorialBinding2 = null;
            }
            TextView textView = activityLoverMemorialBinding2.g;
            LoverSpaceModel loverSpaceModel2 = this.loverSpaceData;
            String nick = loverSpaceModel2 != null ? loverSpaceModel2.getNick() : null;
            if (nick == null || nick.length() == 0) {
                LoverSpaceModel loverSpaceModel3 = this.loverSpaceData;
                strEmailPreName = StringExtKt.emailPreName(loverSpaceModel3 != null ? loverSpaceModel3.getEmail() : null);
            } else {
                LoverSpaceModel loverSpaceModel4 = this.loverSpaceData;
                strEmailPreName = loverSpaceModel4 != null ? loverSpaceModel4.getNick() : null;
            }
            textView.setText(strEmailPreName);
            activityLoverMemorialBinding2.i.setText(this.mineName.length() == 0 ? StringExtKt.emailPreName(UserConfig.INSTANCE.getInstance().getUserEmail()) : this.mineName);
            LoverSpaceModel loverSpaceModel5 = this.loverSpaceData;
            int daysDifference = FriendUtilKt.getDaysDifference(loverSpaceModel5 != null ? loverSpaceModel5.getTogetherDate() : 0L);
            StringCompanionObject stringCompanionObject = StringCompanionObject.a;
            String string = getString(R.string.friends_text_27);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str2 = String.format(string, Arrays.copyOf(new Object[]{String.valueOf(daysDifference)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            SpannableString spannableString = new SpannableString(str2);
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str2, String.valueOf(daysDifference), 0, false, 6, (Object) null);
            spannableString.setSpan(new RelativeSizeSpan(1.44f), iIndexOf$default, String.valueOf(daysDifference).length() + iIndexOf$default, 33);
            ActivityLoverMemorialBinding activityLoverMemorialBinding3 = this.binding;
            if (activityLoverMemorialBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLoverMemorialBinding3 = null;
            }
            activityLoverMemorialBinding3.h.setText(spannableString);
            LoverSpaceModel loverSpaceModel6 = this.loverSpaceData;
            DateUtil dateUtil = new DateUtil(loverSpaceModel6 != null ? loverSpaceModel6.getTogetherDate() : 0L, false);
            activityLoverMemorialBinding2.j.setText(getString(R.string.friends_text_49) + dateUtil.getY_M_D());
        }
        ActivityLoverMemorialBinding activityLoverMemorialBinding4 = this.binding;
        if (activityLoverMemorialBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLoverMemorialBinding4 = null;
        }
        LayoutTitleBarBinding layoutTitleBarBinding = activityLoverMemorialBinding4.e;
        ViewKt.visible(layoutTitleBarBinding.f);
        layoutTitleBarBinding.f.setImageResource(R.mipmap.ic_add_memorial);
        layoutTitleBarBinding.f.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.f6.b2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoverMemorialActivity.setupViews$lambda$2$lambda$1(this.a, view);
            }
        });
        ActivityLoverMemorialBinding activityLoverMemorialBinding5 = this.binding;
        if (activityLoverMemorialBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLoverMemorialBinding5 = null;
        }
        this.mAdapter = new MemorialModelAdapter();
        activityLoverMemorialBinding5.d.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView = activityLoverMemorialBinding5.d;
        MemorialModelAdapter memorialModelAdapter2 = this.mAdapter;
        if (memorialModelAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            memorialModelAdapter2 = null;
        }
        recyclerView.setAdapter(memorialModelAdapter2);
        MemorialModelAdapter memorialModelAdapter3 = this.mAdapter;
        if (memorialModelAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        } else {
            memorialModelAdapter = memorialModelAdapter3;
        }
        memorialModelAdapter.setOnItemClickListener(new OnItemClickListener() { // from class: com.realsil.sdk.bbpro.f6.c2
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                LoverMemorialActivity.setupViews$lambda$4$lambda$3(this.a, baseQuickAdapter, view, i);
            }
        });
        new LifeEventBus(this, RefreshMemorialEvent.class, new Function1<RefreshMemorialEvent, Unit>() { // from class: com.qcwireless.smart.ui.friends.LoverMemorialActivity.setupViews.4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(RefreshMemorialEvent refreshMemorialEvent) {
                invoke2(refreshMemorialEvent);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull RefreshMemorialEvent it) {
                Intrinsics.checkNotNullParameter(it, "it");
                LoverMemorialActivity.this.getMViewModel().loverEventList(LoverMemorialActivity.this.getCoupleUid());
            }
        });
    }
}
