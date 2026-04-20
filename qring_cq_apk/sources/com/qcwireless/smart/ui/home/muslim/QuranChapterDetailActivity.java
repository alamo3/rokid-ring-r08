package com.qcwireless.smart.ui.home.muslim;

import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityQuranChapterDetailBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.repository.entity.QuranEntity;
import com.qcwireless.smart.ui.home.muslim.QuranChapterDetailActivity;
import com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel;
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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \u00182\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/qcwireless/smart/ui/home/muslim/QuranChapterDetailActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "observer", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/qcwireless/smart/databinding/ActivityQuranChapterDetailBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityQuranChapterDetailBinding;", "binding", "Lcom/qcwireless/smart/ui/home/muslim/vm/MuslimViewModel;", "b", "Lkotlin/Lazy;", "getMViewModel", "()Lcom/qcwireless/smart/ui/home/muslim/vm/MuslimViewModel;", "mViewModel", "", "c", "Ljava/lang/String;", "contentUUid", "d", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQuranChapterDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuranChapterDetailActivity.kt\ncom/qcwireless/smart/ui/home/muslim/QuranChapterDetailActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,79:1\n54#2,3:80\n*S KotlinDebug\n*F\n+ 1 QuranChapterDetailActivity.kt\ncom/qcwireless/smart/ui/home/muslim/QuranChapterDetailActivity\n*L\n18#1:80,3\n*E\n"})
public final class QuranChapterDetailActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityQuranChapterDetailBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy mViewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public String contentUUid;

    public QuranChapterDetailActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.mViewModel = LazyKt.lazy(new Function0<MuslimViewModel>() { // from class: com.qcwireless.smart.ui.home.muslim.QuranChapterDetailActivity$special$$inlined$viewModel$default$1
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
        this.contentUUid = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MuslimViewModel getMViewModel() {
        return (MuslimViewModel) this.mViewModel.getValue();
    }

    private final void observer() {
        MuslimViewModel mViewModel = getMViewModel();
        MutableLiveData<QuranEntity> chapterDetailLD = mViewModel.getChapterDetailLD();
        final QuranChapterDetailActivity$observer$1$1 quranChapterDetailActivity$observer$1$1 = new QuranChapterDetailActivity$observer$1$1(this);
        chapterDetailLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.s6.d2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                QuranChapterDetailActivity.observer$lambda$2$lambda$0(quranChapterDetailActivity$observer$1$1, obj);
            }
        });
        MutableLiveData<Boolean> quranCollectionLD = mViewModel.getQuranCollectionLD();
        final Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() { // from class: com.qcwireless.smart.ui.home.muslim.QuranChapterDetailActivity$observer$1$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke2(bool);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                Intrinsics.checkNotNull(bool);
                ActivityQuranChapterDetailBinding activityQuranChapterDetailBinding = null;
                if (bool.booleanValue()) {
                    ActivityQuranChapterDetailBinding activityQuranChapterDetailBinding2 = this.this$0.binding;
                    if (activityQuranChapterDetailBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityQuranChapterDetailBinding2 = null;
                    }
                    activityQuranChapterDetailBinding2.e.f.setImageResource(R.mipmap.ic_quran_delete_collection);
                    String string = this.this$0.getString(R.string.qc_muslim_20);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    GlobalKt.showToast$default(string, 0, 1, null);
                    ActivityQuranChapterDetailBinding activityQuranChapterDetailBinding3 = this.this$0.binding;
                    if (activityQuranChapterDetailBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityQuranChapterDetailBinding = activityQuranChapterDetailBinding3;
                    }
                    ViewKt.visible(activityQuranChapterDetailBinding.c);
                    return;
                }
                ActivityQuranChapterDetailBinding activityQuranChapterDetailBinding4 = this.this$0.binding;
                if (activityQuranChapterDetailBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityQuranChapterDetailBinding4 = null;
                }
                activityQuranChapterDetailBinding4.e.f.setImageResource(R.mipmap.ic_quran_add_collection);
                String string2 = this.this$0.getString(R.string.qc_muslim_19);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                GlobalKt.showToast$default(string2, 0, 1, null);
                ActivityQuranChapterDetailBinding activityQuranChapterDetailBinding5 = this.this$0.binding;
                if (activityQuranChapterDetailBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityQuranChapterDetailBinding = activityQuranChapterDetailBinding5;
                }
                ViewKt.gone(activityQuranChapterDetailBinding.c);
            }
        };
        quranCollectionLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.s6.e2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                QuranChapterDetailActivity.observer$lambda$2$lambda$1(function1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$2$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$2$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityQuranChapterDetailBinding activityQuranChapterDetailBindingInflate = ActivityQuranChapterDetailBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityQuranChapterDetailBindingInflate, "inflate(...)");
        this.binding = activityQuranChapterDetailBindingInflate;
        if (activityQuranChapterDetailBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityQuranChapterDetailBindingInflate = null;
        }
        ConstraintLayout root = activityQuranChapterDetailBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
        String stringExtra = getIntent().getStringExtra("content_uuid");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.contentUUid = stringExtra;
        getMViewModel().queryQuranByUuid(this.contentUUid);
        observer();
    }
}
