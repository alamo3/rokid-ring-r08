package com.qcwireless.smart.ui.mine.ucenter.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.FragmentGenderBinding;
import com.qcwireless.smart.ui.base.BaseFragment;
import com.qcwireless.smart.ui.base.repository.device.DeviceSupportRepository;
import com.qcwireless.smart.ui.home.drag.helper.ItemEntity;
import com.qcwireless.smart.ui.mine.ucenter.FirstProfileActivity;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u0003R\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/qcwireless/smart/ui/mine/ucenter/fragment/GenderFragment;", "Lcom/qcwireless/smart/ui/base/BaseFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "loadDataOnce", "Lcom/qcwireless/smart/databinding/FragmentGenderBinding;", "a", "Lcom/qcwireless/smart/databinding/FragmentGenderBinding;", "binding", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class GenderFragment extends BaseFragment {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public FragmentGenderBinding binding;

    @Override // com.qcwireless.smart.ui.base.BaseFragment
    public void loadDataOnce() {
        super.loadDataOnce();
        FragmentGenderBinding fragmentGenderBinding = this.binding;
        FragmentGenderBinding fragmentGenderBinding2 = null;
        if (fragmentGenderBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentGenderBinding = null;
        }
        ImageView imageView = fragmentGenderBinding.c;
        FragmentGenderBinding fragmentGenderBinding3 = this.binding;
        if (fragmentGenderBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentGenderBinding3 = null;
        }
        ImageView imageView2 = fragmentGenderBinding3.e;
        FragmentGenderBinding fragmentGenderBinding4 = this.binding;
        if (fragmentGenderBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentGenderBinding2 = fragmentGenderBinding4;
        }
        GlobalKt.setOnClickListener(new View[]{imageView, imageView2, fragmentGenderBinding2.b}, new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.mine.ucenter.fragment.GenderFragment.loadDataOnce.1

            /* JADX INFO: renamed from: com.qcwireless.smart.ui.mine.ucenter.fragment.GenderFragment$loadDataOnce$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
            @DebugMetadata(c = "com.qcwireless.smart.ui.mine.ucenter.fragment.GenderFragment$loadDataOnce$1$1", f = "GenderFragment.kt", i = {}, l = {56, 57}, m = "invokeSuspend", n = {}, s = {})
            public static final class C03531 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ GenderFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C03531(GenderFragment genderFragment, Continuation<? super C03531> continuation) {
                    super(2, continuation);
                    this.this$0 = genderFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new C03531(this.this$0, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        DeviceSupportRepository getInstance = DeviceSupportRepository.INSTANCE.getGetInstance();
                        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                        this.label = 1;
                        obj = getInstance.getDeviceSupport(deviceAddressNoClear, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            return Unit.a;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    final GenderFragment genderFragment = this.this$0;
                    FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.mine.ucenter.fragment.GenderFragment.loadDataOnce.1.1.1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((Map<Integer, ItemEntity>) obj2, (Continuation<? super Unit>) continuation);
                        }

                        @Nullable
                        public final Object emit(@Nullable Map<Integer, ItemEntity> map, @NotNull Continuation<? super Unit> continuation) {
                            FragmentActivity activity = genderFragment.getActivity();
                            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.qcwireless.smart.ui.mine.ucenter.FirstProfileActivity");
                            FirstProfileActivity firstProfileActivity = (FirstProfileActivity) activity;
                            if (firstProfileActivity.getViewModel().getUserEntity().getGender() == 1) {
                                if (map != null) {
                                    ItemEntity itemEntity = map.get(Boxing.boxInt(11));
                                    if (itemEntity != null) {
                                        itemEntity.setChecked(false);
                                    }
                                    DeviceSupportRepository.saveDeviceSupport$default(DeviceSupportRepository.INSTANCE.getGetInstance(), map, null, 2, null);
                                }
                            } else if (firstProfileActivity.getViewModel().getUserEntity().getGender() == 2 && map != null) {
                                ItemEntity itemEntity2 = map.get(Boxing.boxInt(11));
                                if (itemEntity2 != null) {
                                    itemEntity2.setChecked(true);
                                }
                                DeviceSupportRepository.saveDeviceSupport$default(DeviceSupportRepository.INSTANCE.getGetInstance(), map, null, 2, null);
                            }
                            return Unit.a;
                        }
                    };
                    this.label = 2;
                    if (((Flow) obj).collect(flowCollector, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.a;
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                    return ((C03531) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
                }
            }

            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                invoke2(view);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull View setOnClickListener) {
                Intrinsics.checkNotNullParameter(setOnClickListener, "$this$setOnClickListener");
                FragmentGenderBinding fragmentGenderBinding5 = GenderFragment.this.binding;
                FragmentGenderBinding fragmentGenderBinding6 = null;
                if (fragmentGenderBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentGenderBinding5 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, fragmentGenderBinding5.c)) {
                    FragmentGenderBinding fragmentGenderBinding7 = GenderFragment.this.binding;
                    if (fragmentGenderBinding7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentGenderBinding7 = null;
                    }
                    ViewKt.visible(fragmentGenderBinding7.d);
                    FragmentGenderBinding fragmentGenderBinding8 = GenderFragment.this.binding;
                    if (fragmentGenderBinding8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentGenderBinding8 = null;
                    }
                    ViewKt.gone(fragmentGenderBinding8.f);
                    FragmentGenderBinding fragmentGenderBinding9 = GenderFragment.this.binding;
                    if (fragmentGenderBinding9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        fragmentGenderBinding6 = fragmentGenderBinding9;
                    }
                    fragmentGenderBinding6.b.setEnabled(true);
                    FragmentActivity activity = GenderFragment.this.getActivity();
                    Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.qcwireless.smart.ui.mine.ucenter.FirstProfileActivity");
                    ((FirstProfileActivity) activity).getViewModel().getUserEntity().setGender(1);
                    return;
                }
                FragmentGenderBinding fragmentGenderBinding10 = GenderFragment.this.binding;
                if (fragmentGenderBinding10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentGenderBinding10 = null;
                }
                if (!Intrinsics.areEqual(setOnClickListener, fragmentGenderBinding10.e)) {
                    FragmentGenderBinding fragmentGenderBinding11 = GenderFragment.this.binding;
                    if (fragmentGenderBinding11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentGenderBinding11 = null;
                    }
                    if (Intrinsics.areEqual(setOnClickListener, fragmentGenderBinding11.b)) {
                        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C03531(GenderFragment.this, null), 3, null);
                        FragmentActivity activity2 = GenderFragment.this.getActivity();
                        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type com.qcwireless.smart.ui.mine.ucenter.FirstProfileActivity");
                        ((FirstProfileActivity) activity2).setCurrItem(2);
                        return;
                    }
                    return;
                }
                FragmentGenderBinding fragmentGenderBinding12 = GenderFragment.this.binding;
                if (fragmentGenderBinding12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentGenderBinding12 = null;
                }
                ViewKt.visible(fragmentGenderBinding12.f);
                FragmentGenderBinding fragmentGenderBinding13 = GenderFragment.this.binding;
                if (fragmentGenderBinding13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentGenderBinding13 = null;
                }
                ViewKt.gone(fragmentGenderBinding13.d);
                FragmentGenderBinding fragmentGenderBinding14 = GenderFragment.this.binding;
                if (fragmentGenderBinding14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    fragmentGenderBinding6 = fragmentGenderBinding14;
                }
                fragmentGenderBinding6.b.setEnabled(true);
                FragmentActivity activity3 = GenderFragment.this.getActivity();
                Intrinsics.checkNotNull(activity3, "null cannot be cast to non-null type com.qcwireless.smart.ui.mine.ucenter.FirstProfileActivity");
                ((FirstProfileActivity) activity3).getViewModel().getUserEntity().setGender(2);
            }
        });
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentGenderBinding fragmentGenderBindingInflate = FragmentGenderBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(fragmentGenderBindingInflate, "inflate(...)");
        this.binding = fragmentGenderBindingInflate;
        if (fragmentGenderBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentGenderBindingInflate = null;
        }
        return fragmentGenderBindingInflate.getRoot();
    }
}
