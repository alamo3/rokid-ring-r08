package com.qcwireless.smart.ui.home.ecg;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.google.android.material.tabs.TabLayout;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.CommonDialog;
import com.qcwireless.smart.base.event.LifeEventBus;
import com.qcwireless.smart.base.event.RefreshEcgListEvent;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityEcgListBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.repository.entity.QcEcgModel;
import com.qcwireless.smart.ui.home.ecg.EcgListActivity;
import com.qcwireless.smart.ui.home.ecg.adpater.EcgListAdapter;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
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
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0015¢\u0006\u0004\b\t\u0010\u0003J\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u0003R\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\"\u0010\u001c\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010!\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\u001fR\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lcom/qcwireless/smart/ui/home/ecg/EcgListActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "refresh", "Lcom/qcwireless/smart/databinding/ActivityEcgListBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityEcgListBinding;", "binding", "Lcom/qcwireless/smart/ui/home/ecg/adpater/EcgListAdapter;", "b", "Lcom/qcwireless/smart/ui/home/ecg/adpater/EcgListAdapter;", "mAdapter", "Lcom/qcwireless/smart/ui/home/ecg/EcgViewModel;", "c", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/home/ecg/EcgViewModel;", "viewModel", "", "d", "Z", "isEdit", "()Z", "setEdit", "(Z)V", "e", "isSelectedAll", "setSelectedAll", "", "f", "I", "getCurrentPageIndex", "()I", "setCurrentPageIndex", "(I)V", "currentPageIndex", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEcgListActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EcgListActivity.kt\ncom/qcwireless/smart/ui/home/ecg/EcgListActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,184:1\n54#2,3:185\n1863#3,2:188\n1863#3,2:190\n1863#3,2:192\n*S KotlinDebug\n*F\n+ 1 EcgListActivity.kt\ncom/qcwireless/smart/ui/home/ecg/EcgListActivity\n*L\n28#1:185,3\n47#1:188,2\n60#1:190,2\n69#1:192,2\n*E\n"})
public final class EcgListActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityEcgListBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public EcgListAdapter mAdapter;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean isEdit;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean isSelectedAll;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public int currentPageIndex;

    public EcgListActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<EcgViewModel>() { // from class: com.qcwireless.smart.ui.home.ecg.EcgListActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.home.ecg.EcgViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final EcgViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(EcgViewModel.class), qualifier, b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final EcgViewModel getViewModel() {
        return (EcgViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$7$lambda$1(EcgListActivity this$0, ActivityEcgListBinding this_run, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        this$0.isEdit = !this$0.isEdit;
        EcgListAdapter ecgListAdapter = this$0.mAdapter;
        EcgListAdapter ecgListAdapter2 = null;
        if (ecgListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            ecgListAdapter = null;
        }
        Iterator<T> it = ecgListAdapter.getData().iterator();
        while (it.hasNext()) {
            ((QcEcgModel) it.next()).setEdit(this$0.isEdit);
        }
        EcgListAdapter ecgListAdapter3 = this$0.mAdapter;
        if (ecgListAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        } else {
            ecgListAdapter2 = ecgListAdapter3;
        }
        ecgListAdapter2.notifyDataSetChanged();
        if (this$0.isEdit) {
            ViewKt.visible(this_run.b);
        } else {
            ViewKt.gone(this_run.b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$7$lambda$3(EcgListActivity this$0, ActivityEcgListBinding this_run, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        this$0.isSelectedAll = !this$0.isSelectedAll;
        EcgListAdapter ecgListAdapter = this$0.mAdapter;
        EcgListAdapter ecgListAdapter2 = null;
        if (ecgListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            ecgListAdapter = null;
        }
        Iterator<T> it = ecgListAdapter.getData().iterator();
        while (it.hasNext()) {
            ((QcEcgModel) it.next()).setChecked(!r2.isChecked());
        }
        this_run.g.setText(this$0.getString(this$0.isSelectedAll ? R.string.ecg_text_11_1 : R.string.ecg_text_11));
        EcgListAdapter ecgListAdapter3 = this$0.mAdapter;
        if (ecgListAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        } else {
            ecgListAdapter2 = ecgListAdapter3;
        }
        ecgListAdapter2.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$7$lambda$5(final EcgListActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        final ArrayList arrayList = new ArrayList();
        EcgListAdapter ecgListAdapter = this$0.mAdapter;
        if (ecgListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            ecgListAdapter = null;
        }
        for (QcEcgModel qcEcgModel : ecgListAdapter.getData()) {
            if (qcEcgModel.isChecked()) {
                arrayList.add(qcEcgModel);
            }
        }
        if (arrayList.isEmpty()) {
            String string = this$0.getString(R.string.ecg_text_28);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
            return;
        }
        CommonDialog.Builder builder = new CommonDialog.Builder();
        String string2 = this$0.getString(R.string.qc_text_46);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        CommonDialog.Builder confirmMessage = builder.setConfirmMessage(string2);
        String string3 = this$0.getString(R.string.qc_text_47);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        CommonDialog.Builder cancelMessage = confirmMessage.setCancelMessage(string3);
        String string4 = this$0.getString(R.string.ecg_text_27);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        CommonDialog commonDialogBuild = cancelMessage.setContent(string4).build();
        commonDialogBuild.show(this$0.getSupportFragmentManager(), "delete_data");
        commonDialogBuild.setOnConfirmListener(new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.home.ecg.EcgListActivity$setupViews$1$3$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view2) {
                invoke2(view2);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull View it) {
                EcgListAdapter ecgListAdapter2;
                Intrinsics.checkNotNullParameter(it, "it");
                this.this$0.getViewModel().deleteModels(arrayList);
                List<QcEcgModel> list = arrayList;
                EcgListActivity ecgListActivity = this.this$0;
                Iterator<T> it2 = list.iterator();
                while (true) {
                    ecgListAdapter2 = null;
                    if (!it2.hasNext()) {
                        break;
                    }
                    QcEcgModel qcEcgModel2 = (QcEcgModel) it2.next();
                    EcgListAdapter ecgListAdapter3 = ecgListActivity.mAdapter;
                    if (ecgListAdapter3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    } else {
                        ecgListAdapter2 = ecgListAdapter3;
                    }
                    ecgListAdapter2.getData().remove(qcEcgModel2);
                }
                EcgListAdapter ecgListAdapter4 = this.this$0.mAdapter;
                if (ecgListAdapter4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                } else {
                    ecgListAdapter2 = ecgListAdapter4;
                }
                ecgListAdapter2.notifyDataSetChanged();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$8(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final int getCurrentPageIndex() {
        return this.currentPageIndex;
    }

    /* JADX INFO: renamed from: isEdit, reason: from getter */
    public final boolean getIsEdit() {
        return this.isEdit;
    }

    /* JADX INFO: renamed from: isSelectedAll, reason: from getter */
    public final boolean getIsSelectedAll() {
        return this.isSelectedAll;
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityEcgListBinding activityEcgListBindingInflate = ActivityEcgListBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityEcgListBindingInflate, "inflate(...)");
        this.binding = activityEcgListBindingInflate;
        if (activityEcgListBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEcgListBindingInflate = null;
        }
        ConstraintLayout root = activityEcgListBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    public final void refresh() {
        int i = this.currentPageIndex;
        if (i == 0) {
            getViewModel().queryEcgDataByType(-1);
            return;
        }
        if (i == 1) {
            getViewModel().queryEcgDataByType(1);
            return;
        }
        if (i == 2) {
            getViewModel().queryEcgDataByType(2);
        } else if (i == 3) {
            getViewModel().queryEcgDataByType(3);
        } else {
            if (i != 4) {
                return;
            }
            getViewModel().queryEcgDataByType(4);
        }
    }

    public final void setCurrentPageIndex(int i) {
        this.currentPageIndex = i;
    }

    public final void setEdit(boolean z) {
        this.isEdit = z;
    }

    public final void setSelectedAll(boolean z) {
        this.isSelectedAll = z;
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    @SuppressLint({"NotifyDataSetChanged"})
    public void setupViews() {
        super.setupViews();
        final ActivityEcgListBinding activityEcgListBinding = this.binding;
        EcgListAdapter ecgListAdapter = null;
        if (activityEcgListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEcgListBinding = null;
        }
        activityEcgListBinding.f.h.setText(getString(R.string.ecg_text_13));
        ViewKt.visible(activityEcgListBinding.f.f);
        activityEcgListBinding.f.f.setImageResource(R.mipmap.ic_edit_ecg_list);
        activityEcgListBinding.f.f.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.l6.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EcgListActivity.setupViews$lambda$7$lambda$1(this.a, activityEcgListBinding, view);
            }
        });
        activityEcgListBinding.g.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.l6.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EcgListActivity.setupViews$lambda$7$lambda$3(this.a, activityEcgListBinding, view);
            }
        });
        activityEcgListBinding.h.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.l6.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EcgListActivity.setupViews$lambda$7$lambda$5(this.a, view);
            }
        });
        this.mAdapter = new EcgListAdapter();
        RecyclerView recyclerView = activityEcgListBinding.d;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        EcgListAdapter ecgListAdapter2 = this.mAdapter;
        if (ecgListAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            ecgListAdapter2 = null;
        }
        recyclerView.setAdapter(ecgListAdapter2);
        EcgListAdapter ecgListAdapter3 = this.mAdapter;
        if (ecgListAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        } else {
            ecgListAdapter = ecgListAdapter3;
        }
        ecgListAdapter.setOnItemClickListener(new OnItemClickListener() { // from class: com.qcwireless.smart.ui.home.ecg.EcgListActivity$setupViews$1$5
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            public void onItemClick(@NotNull BaseQuickAdapter<?, ?> adapter, @NotNull View view, int position) {
                Intrinsics.checkNotNullParameter(adapter, "adapter");
                Intrinsics.checkNotNullParameter(view, "view");
                EcgListAdapter ecgListAdapter4 = this.a.mAdapter;
                EcgListAdapter ecgListAdapter5 = null;
                if (ecgListAdapter4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    ecgListAdapter4 = null;
                }
                QcEcgModel qcEcgModel = ecgListAdapter4.getData().get(position);
                if (this.a.getIsEdit()) {
                    qcEcgModel.setChecked(!qcEcgModel.isChecked());
                    EcgListAdapter ecgListAdapter6 = this.a.mAdapter;
                    if (ecgListAdapter6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    } else {
                        ecgListAdapter5 = ecgListAdapter6;
                    }
                    ecgListAdapter5.notifyDataSetChanged();
                    return;
                }
                EcgListActivity ecgListActivity = this.a;
                Pair pair = new Pair("data_unix_time", Long.valueOf(qcEcgModel.getUnixTime()));
                ArrayList<Pair> arrayList = new ArrayList();
                arrayList.add(pair);
                Intent intent = new Intent(ecgListActivity, (Class<?>) EcgDetailActivity.class);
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
                ecgListActivity.startActivity(intent);
            }
        });
        refresh();
        TabLayout tabLayout = activityEcgListBinding.e;
        tabLayout.addTab(tabLayout.newTab().setText(getString(R.string.ecg_text_0)));
        TabLayout tabLayout2 = activityEcgListBinding.e;
        tabLayout2.addTab(tabLayout2.newTab().setText(getString(R.string.ecg_text_1)));
        TabLayout tabLayout3 = activityEcgListBinding.e;
        tabLayout3.addTab(tabLayout3.newTab().setText(getString(R.string.ecg_text_2)));
        TabLayout tabLayout4 = activityEcgListBinding.e;
        tabLayout4.addTab(tabLayout4.newTab().setText(getString(R.string.ecg_text_3)));
        TabLayout tabLayout5 = activityEcgListBinding.e;
        tabLayout5.addTab(tabLayout5.newTab().setText(getString(R.string.ecg_text_4)));
        activityEcgListBinding.e.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: com.qcwireless.smart.ui.home.ecg.EcgListActivity$setupViews$1$6
            @Override // com.google.android.material.tabs.TabLayout.OnTabSelectedListener, com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabReselected(@Nullable TabLayout.Tab tab) {
            }

            @Override // com.google.android.material.tabs.TabLayout.OnTabSelectedListener, com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabSelected(@Nullable TabLayout.Tab tab) {
                Integer numValueOf = tab != null ? Integer.valueOf(tab.getPosition()) : null;
                this.a.setCurrentPageIndex(numValueOf != null ? numValueOf.intValue() : 0);
                this.a.refresh();
            }

            @Override // com.google.android.material.tabs.TabLayout.OnTabSelectedListener, com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabUnselected(@Nullable TabLayout.Tab tab) {
            }
        });
        MutableLiveData<List<QcEcgModel>> ectListDataLD = getViewModel().getEctListDataLD();
        final Function1<List<QcEcgModel>, Unit> function1 = new Function1<List<QcEcgModel>, Unit>() { // from class: com.qcwireless.smart.ui.home.ecg.EcgListActivity.setupViews.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<QcEcgModel> list) {
                invoke2(list);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<QcEcgModel> list) {
                EcgListActivity ecgListActivity;
                int i;
                EcgListActivity.this.setEdit(false);
                EcgListActivity.this.setSelectedAll(false);
                ActivityEcgListBinding activityEcgListBinding2 = EcgListActivity.this.binding;
                ActivityEcgListBinding activityEcgListBinding3 = null;
                EcgListAdapter ecgListAdapter4 = null;
                if (activityEcgListBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityEcgListBinding2 = null;
                }
                TextView textView = activityEcgListBinding2.g;
                if (EcgListActivity.this.getIsSelectedAll()) {
                    ecgListActivity = EcgListActivity.this;
                    i = R.string.ecg_text_11_1;
                } else {
                    ecgListActivity = EcgListActivity.this;
                    i = R.string.ecg_text_11;
                }
                textView.setText(ecgListActivity.getString(i));
                ActivityEcgListBinding activityEcgListBinding4 = EcgListActivity.this.binding;
                if (activityEcgListBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityEcgListBinding4 = null;
                }
                ViewKt.gone(activityEcgListBinding4.b);
                Intrinsics.checkNotNull(list);
                if (list.isEmpty()) {
                    ActivityEcgListBinding activityEcgListBinding5 = EcgListActivity.this.binding;
                    if (activityEcgListBinding5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityEcgListBinding5 = null;
                    }
                    ViewKt.visible(activityEcgListBinding5.c);
                    ActivityEcgListBinding activityEcgListBinding6 = EcgListActivity.this.binding;
                    if (activityEcgListBinding6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityEcgListBinding3 = activityEcgListBinding6;
                    }
                    activityEcgListBinding3.d.setVisibility(4);
                    return;
                }
                ActivityEcgListBinding activityEcgListBinding7 = EcgListActivity.this.binding;
                if (activityEcgListBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityEcgListBinding7 = null;
                }
                activityEcgListBinding7.d.setVisibility(0);
                ActivityEcgListBinding activityEcgListBinding8 = EcgListActivity.this.binding;
                if (activityEcgListBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityEcgListBinding8 = null;
                }
                ViewKt.gone(activityEcgListBinding8.c);
                EcgListAdapter ecgListAdapter5 = EcgListActivity.this.mAdapter;
                if (ecgListAdapter5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                } else {
                    ecgListAdapter4 = ecgListAdapter5;
                }
                ecgListAdapter4.setList(list);
            }
        };
        ectListDataLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.l6.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                EcgListActivity.setupViews$lambda$8(function1, obj);
            }
        });
        new LifeEventBus(this, new Function1<RefreshEcgListEvent, Unit>() { // from class: com.qcwireless.smart.ui.home.ecg.EcgListActivity.setupViews.3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(RefreshEcgListEvent refreshEcgListEvent) {
                invoke2(refreshEcgListEvent);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull RefreshEcgListEvent it) {
                Intrinsics.checkNotNullParameter(it, "it");
                EcgListActivity.this.refresh();
            }
        });
    }
}
