package com.qcwireless.smart.ui.home.muslim;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.qcwireless.smart.R;
import com.qcwireless.smart.databinding.ActivityCommonListBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.repository.entity.QuranEntity;
import com.qcwireless.smart.ui.home.muslim.QuranCollectionListActivity;
import com.qcwireless.smart.ui.home.muslim.adapter.QuranAdapter;
import com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u000b\u0010\u0003R\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001b\u0010\u0015\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/qcwireless/smart/ui/home/muslim/QuranCollectionListActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "observer", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "onResume", "Lcom/qcwireless/smart/databinding/ActivityCommonListBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityCommonListBinding;", "binding", "Lcom/qcwireless/smart/ui/home/muslim/vm/MuslimViewModel;", "b", "Lkotlin/Lazy;", "getMViewModel", "()Lcom/qcwireless/smart/ui/home/muslim/vm/MuslimViewModel;", "mViewModel", "Lcom/qcwireless/smart/ui/home/muslim/adapter/QuranAdapter;", "c", "Lcom/qcwireless/smart/ui/home/muslim/adapter/QuranAdapter;", "mAdapter", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQuranCollectionListActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuranCollectionListActivity.kt\ncom/qcwireless/smart/ui/home/muslim/QuranCollectionListActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,65:1\n54#2,3:66\n16#3,9:69\n25#3,2:79\n86#3,38:81\n27#3:119\n1#4:78\n*S KotlinDebug\n*F\n+ 1 QuranCollectionListActivity.kt\ncom/qcwireless/smart/ui/home/muslim/QuranCollectionListActivity\n*L\n16#1:66,3\n44#1:69,9\n44#1:79,2\n44#1:81,38\n44#1:119\n44#1:78\n*E\n"})
public final class QuranCollectionListActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityCommonListBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy mViewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public QuranAdapter mAdapter;

    public QuranCollectionListActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.mViewModel = LazyKt.lazy(new Function0<MuslimViewModel>() { // from class: com.qcwireless.smart.ui.home.muslim.QuranCollectionListActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final MuslimViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(MuslimViewModel.class), qualifier, b);
            }
        });
    }

    private final MuslimViewModel getMViewModel() {
        return (MuslimViewModel) this.mViewModel.getValue();
    }

    private final void observer() {
        MutableLiveData<List<QuranEntity>> chapterCollectionListLD = getMViewModel().getChapterCollectionListLD();
        final Function1<List<QuranEntity>, Unit> function1 = new Function1<List<QuranEntity>, Unit>() { // from class: com.qcwireless.smart.ui.home.muslim.QuranCollectionListActivity$observer$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<QuranEntity> list) {
                invoke2(list);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<QuranEntity> list) {
                QuranAdapter quranAdapter = this.this$0.mAdapter;
                ActivityCommonListBinding activityCommonListBinding = null;
                if (quranAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    quranAdapter = null;
                }
                quranAdapter.setList(list);
                ActivityCommonListBinding activityCommonListBinding2 = this.this$0.binding;
                if (activityCommonListBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityCommonListBinding = activityCommonListBinding2;
                }
                ConstraintLayout clsNoData = activityCommonListBinding.c;
                Intrinsics.checkNotNullExpressionValue(clsNoData, "clsNoData");
                clsNoData.setVisibility(list == null || list.isEmpty() ? 0 : 8);
            }
        };
        chapterCollectionListLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.s6.i2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                QuranCollectionListActivity.observer$lambda$3$lambda$2(function1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$3$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1$lambda$0(QuranCollectionListActivity this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        QuranAdapter quranAdapter = this$0.mAdapter;
        if (quranAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            quranAdapter = null;
        }
        Pair pair = new Pair("content_uuid", quranAdapter.getItem(i).getContentUUid());
        ArrayList<Pair> arrayList = new ArrayList();
        arrayList.add(pair);
        Intent intent = new Intent(this$0, (Class<?>) QuranChapterDetailActivity.class);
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

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityCommonListBinding activityCommonListBindingInflate = ActivityCommonListBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityCommonListBindingInflate, "inflate(...)");
        this.binding = activityCommonListBindingInflate;
        if (activityCommonListBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCommonListBindingInflate = null;
        }
        ConstraintLayout root = activityCommonListBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        getMViewModel().getCollectionsByTimeDesc();
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        observer();
        ActivityCommonListBinding activityCommonListBinding = this.binding;
        QuranAdapter quranAdapter = null;
        if (activityCommonListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCommonListBinding = null;
        }
        activityCommonListBinding.g.h.setText(getString(R.string.qc_muslim_18));
        activityCommonListBinding.f.setEnableRefresh(false);
        activityCommonListBinding.f.setEnableLoadMore(false);
        activityCommonListBinding.i.setText(getString(R.string.qc_muslim_26));
        this.mAdapter = new QuranAdapter();
        activityCommonListBinding.e.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView = activityCommonListBinding.e;
        QuranAdapter quranAdapter2 = this.mAdapter;
        if (quranAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            quranAdapter2 = null;
        }
        recyclerView.setAdapter(quranAdapter2);
        QuranAdapter quranAdapter3 = this.mAdapter;
        if (quranAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        } else {
            quranAdapter = quranAdapter3;
        }
        quranAdapter.setOnItemClickListener(new OnItemClickListener() { // from class: com.realsil.sdk.bbpro.s6.h2
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                QuranCollectionListActivity.setupViews$lambda$1$lambda$0(this.a, baseQuickAdapter, view, i);
            }
        });
    }
}
