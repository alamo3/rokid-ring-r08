package com.qcwireless.smart.ui.home.muslim;

import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.qcwireless.smart.R;
import com.qcwireless.smart.databinding.ActivityCommonListBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.repository.entity.AnlaNameEntity;
import com.qcwireless.smart.ui.home.muslim.AnlaNameCollectionListActivity;
import com.qcwireless.smart.ui.home.muslim.adapter.AnlaNameAdapter;
import com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel;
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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\n\u0010\u0003R\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001b\u0010\u0014\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/qcwireless/smart/ui/home/muslim/AnlaNameCollectionListActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "observer", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "Lcom/qcwireless/smart/databinding/ActivityCommonListBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityCommonListBinding;", "binding", "Lcom/qcwireless/smart/ui/home/muslim/vm/MuslimViewModel;", "b", "Lkotlin/Lazy;", "getMViewModel", "()Lcom/qcwireless/smart/ui/home/muslim/vm/MuslimViewModel;", "mViewModel", "Lcom/qcwireless/smart/ui/home/muslim/adapter/AnlaNameAdapter;", "c", "Lcom/qcwireless/smart/ui/home/muslim/adapter/AnlaNameAdapter;", "mAdapter", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnlaNameCollectionListActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnlaNameCollectionListActivity.kt\ncom/qcwireless/smart/ui/home/muslim/AnlaNameCollectionListActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,65:1\n54#2,3:66\n*S KotlinDebug\n*F\n+ 1 AnlaNameCollectionListActivity.kt\ncom/qcwireless/smart/ui/home/muslim/AnlaNameCollectionListActivity\n*L\n16#1:66,3\n*E\n"})
public final class AnlaNameCollectionListActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityCommonListBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy mViewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public AnlaNameAdapter mAdapter;

    public AnlaNameCollectionListActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.mViewModel = LazyKt.lazy(new Function0<MuslimViewModel>() { // from class: com.qcwireless.smart.ui.home.muslim.AnlaNameCollectionListActivity$special$$inlined$viewModel$default$1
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
        MutableLiveData<List<AnlaNameEntity>> anlaNaleCollectionListLD = getMViewModel().getAnlaNaleCollectionListLD();
        final Function1<List<AnlaNameEntity>, Unit> function1 = new Function1<List<AnlaNameEntity>, Unit>() { // from class: com.qcwireless.smart.ui.home.muslim.AnlaNameCollectionListActivity$observer$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AnlaNameEntity> list) {
                invoke2(list);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AnlaNameEntity> list) {
                AnlaNameAdapter anlaNameAdapter = this.this$0.mAdapter;
                ActivityCommonListBinding activityCommonListBinding = null;
                if (anlaNameAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    anlaNameAdapter = null;
                }
                anlaNameAdapter.setList(list);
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
        anlaNaleCollectionListLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.s6.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AnlaNameCollectionListActivity.observer$lambda$3$lambda$2(function1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$3$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1$lambda$0(AnlaNameCollectionListActivity this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getId() == R.id.iv_collection) {
            AnlaNameAdapter anlaNameAdapter = this$0.mAdapter;
            AnlaNameAdapter anlaNameAdapter2 = null;
            if (anlaNameAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                anlaNameAdapter = null;
            }
            AnlaNameEntity item = anlaNameAdapter.getItem(i);
            this$0.getMViewModel().updateCollectionStatus(item, !item.getCollection());
            item.setCollection(!item.getCollection());
            AnlaNameAdapter anlaNameAdapter3 = this$0.mAdapter;
            if (anlaNameAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                anlaNameAdapter3 = null;
            }
            anlaNameAdapter3.notifyItemChanged(i, "collection");
            AnlaNameAdapter anlaNameAdapter4 = this$0.mAdapter;
            if (anlaNameAdapter4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            } else {
                anlaNameAdapter2 = anlaNameAdapter4;
            }
            anlaNameAdapter2.removeAt(i);
        }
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

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        setStatusBarBackground(R.color.step_bg);
        observer();
        ActivityCommonListBinding activityCommonListBinding = this.binding;
        AnlaNameAdapter anlaNameAdapter = null;
        if (activityCommonListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCommonListBinding = null;
        }
        activityCommonListBinding.g.h.setText(getString(R.string.qc_muslim_11));
        activityCommonListBinding.f.setEnableRefresh(false);
        activityCommonListBinding.f.setEnableLoadMore(false);
        activityCommonListBinding.i.setText(getString(R.string.qc_muslim_27));
        this.mAdapter = new AnlaNameAdapter();
        activityCommonListBinding.e.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView = activityCommonListBinding.e;
        AnlaNameAdapter anlaNameAdapter2 = this.mAdapter;
        if (anlaNameAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            anlaNameAdapter2 = null;
        }
        recyclerView.setAdapter(anlaNameAdapter2);
        getMViewModel().queryAllAnlaNameCollection();
        AnlaNameAdapter anlaNameAdapter3 = this.mAdapter;
        if (anlaNameAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            anlaNameAdapter3 = null;
        }
        anlaNameAdapter3.addChildClickViewIds(R.id.iv_collection);
        AnlaNameAdapter anlaNameAdapter4 = this.mAdapter;
        if (anlaNameAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        } else {
            anlaNameAdapter = anlaNameAdapter4;
        }
        anlaNameAdapter.setOnItemChildClickListener(new OnItemChildClickListener() { // from class: com.realsil.sdk.bbpro.s6.c
            @Override // com.chad.library.adapter.base.listener.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                AnlaNameCollectionListActivity.setupViews$lambda$1$lambda$0(this.a, baseQuickAdapter, view, i);
            }
        });
    }
}
