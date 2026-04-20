package com.qcwireless.smart.ui.mine.findpwd;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.elvishew.xlog.XLog;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.databinding.ActivityForgetPwdBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.util.MD5UtilKt;
import com.qcwireless.smart.ui.base.util.NetWorkUtils;
import com.qcwireless.smart.ui.mine.findpwd.ForgetPwdActivity;
import com.qcwireless.smart.ui.mine.findpwd.ForgetPwdViewModel;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\n\u0010\u0003R\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001b\u0010\u0014\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\"\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001f¨\u0006#"}, d2 = {"Lcom/qcwireless/smart/ui/mine/findpwd/ForgetPwdActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "secondsDown", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "Lcom/qcwireless/smart/databinding/ActivityForgetPwdBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityForgetPwdBinding;", "binding", "Lcom/qcwireless/smart/ui/mine/findpwd/ForgetPwdViewModel;", "b", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/mine/findpwd/ForgetPwdViewModel;", "viewModel", "", "c", "I", "index", "Landroid/os/Handler;", "d", "Landroid/os/Handler;", "handler", "Landroid/text/InputFilter;", "e", "Landroid/text/InputFilter;", "emptyInputFilter", "f", "inputFilter", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nForgetPwdActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ForgetPwdActivity.kt\ncom/qcwireless/smart/ui/mine/findpwd/ForgetPwdActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 TextView.kt\nandroidx/core/widget/TextViewKt\n*L\n1#1,295:1\n54#2,3:296\n58#3,23:299\n93#3,3:322\n58#3,23:325\n93#3,3:348\n58#3,23:351\n93#3,3:374\n*S KotlinDebug\n*F\n+ 1 ForgetPwdActivity.kt\ncom/qcwireless/smart/ui/mine/findpwd/ForgetPwdActivity\n*L\n32#1:296,3\n77#1:299,23\n77#1:322,3\n80#1:325,23\n80#1:348,3\n83#1:351,23\n83#1:374,3\n*E\n"})
public final class ForgetPwdActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityForgetPwdBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int index;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Handler handler;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public InputFilter emptyInputFilter;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public InputFilter inputFilter;

    public ForgetPwdActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<ForgetPwdViewModel>() { // from class: com.qcwireless.smart.ui.mine.findpwd.ForgetPwdActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.mine.findpwd.ForgetPwdViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ForgetPwdViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(ForgetPwdViewModel.class), qualifier, b);
            }
        });
        this.index = 60;
        final Looper mainLooper = Looper.getMainLooper();
        this.handler = new Handler(mainLooper) { // from class: com.qcwireless.smart.ui.mine.findpwd.ForgetPwdActivity$handler$1
            @Override // android.os.Handler
            public void handleMessage(@NotNull Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
            }
        };
        this.emptyInputFilter = new InputFilter() { // from class: com.realsil.sdk.bbpro.w7.a
            @Override // android.text.InputFilter
            public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                return ForgetPwdActivity.emptyInputFilter$lambda$7(this.a, charSequence, i, i2, spanned, i3, i4);
            }
        };
        this.inputFilter = new InputFilter() { // from class: com.qcwireless.smart.ui.mine.findpwd.ForgetPwdActivity$inputFilter$1

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public Pattern emoji = Pattern.compile("[^\\u0000-\\uFFFF]", 66);

            @Override // android.text.InputFilter
            @NotNull
            public CharSequence filter(@NotNull CharSequence source, int start, int end, @NotNull Spanned dest, int dstart, int dend) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(dest, "dest");
                return this.emoji.matcher(source).find() ? "" : source;
            }

            public final Pattern getEmoji() {
                return this.emoji;
            }

            public final void setEmoji(Pattern pattern) {
                this.emoji = pattern;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence emptyInputFilter$lambda$7(ForgetPwdActivity this$0, CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!Intrinsics.areEqual(charSequence, " ")) {
            return charSequence;
        }
        ActivityForgetPwdBinding activityForgetPwdBinding = this$0.binding;
        if (activityForgetPwdBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityForgetPwdBinding = null;
        }
        activityForgetPwdBinding.i.setText(this$0.getString(R.string.qc_text_284));
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ForgetPwdViewModel getViewModel() {
        return (ForgetPwdViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void secondsDown() {
        new CountDownTimer() { // from class: com.qcwireless.smart.ui.mine.findpwd.ForgetPwdActivity.secondsDown.1
            {
                super(60000L, 1000L);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                ActivityForgetPwdBinding activityForgetPwdBinding = ForgetPwdActivity.this.binding;
                ActivityForgetPwdBinding activityForgetPwdBinding2 = null;
                if (activityForgetPwdBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityForgetPwdBinding = null;
                }
                activityForgetPwdBinding.f.setClickable(true);
                ActivityForgetPwdBinding activityForgetPwdBinding3 = ForgetPwdActivity.this.binding;
                if (activityForgetPwdBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityForgetPwdBinding2 = activityForgetPwdBinding3;
                }
                activityForgetPwdBinding2.f.setText(ForgetPwdActivity.this.getString(R.string.qc_text_174));
            }

            @Override // android.os.CountDownTimer
            public void onTick(long p0) {
                ActivityForgetPwdBinding activityForgetPwdBinding = ForgetPwdActivity.this.binding;
                if (activityForgetPwdBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityForgetPwdBinding = null;
                }
                activityForgetPwdBinding.f.setText((p0 / ((long) 1000)) + "s");
            }
        }.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$5$lambda$0(ActivityForgetPwdBinding this_run, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        if (z) {
            this_run.o.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
            EditText editText = this_run.o;
            editText.setSelection(editText.length());
        } else {
            this_run.o.setTransformationMethod(PasswordTransformationMethod.getInstance());
            EditText editText2 = this_run.o;
            editText2.setSelection(editText2.length());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$5$lambda$1(ActivityForgetPwdBinding this_run, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        if (z) {
            this_run.n.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
            EditText editText = this_run.n;
            editText.setSelection(editText.length());
        } else {
            this_run.n.setTransformationMethod(PasswordTransformationMethod.getInstance());
            EditText editText2 = this_run.n;
            editText2.setSelection(editText2.length());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$6(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityForgetPwdBinding activityForgetPwdBindingInflate = ActivityForgetPwdBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityForgetPwdBindingInflate, "inflate(...)");
        this.binding = activityForgetPwdBindingInflate;
        if (activityForgetPwdBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityForgetPwdBindingInflate = null;
        }
        ConstraintLayout root = activityForgetPwdBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        final ActivityForgetPwdBinding activityForgetPwdBinding = this.binding;
        ActivityForgetPwdBinding activityForgetPwdBinding2 = null;
        if (activityForgetPwdBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityForgetPwdBinding = null;
        }
        activityForgetPwdBinding.g.h.setText(getString(R.string.qc_text_179));
        activityForgetPwdBinding.m.setText(UserConfig.INSTANCE.getInstance().getUserEmail());
        activityForgetPwdBinding.e.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.realsil.sdk.bbpro.w7.b
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                ForgetPwdActivity.setupViews$lambda$5$lambda$0(activityForgetPwdBinding, compoundButton, z);
            }
        });
        activityForgetPwdBinding.d.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.realsil.sdk.bbpro.w7.c
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                ForgetPwdActivity.setupViews$lambda$5$lambda$1(activityForgetPwdBinding, compoundButton, z);
            }
        });
        ActivityForgetPwdBinding activityForgetPwdBinding3 = this.binding;
        if (activityForgetPwdBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityForgetPwdBinding3 = null;
        }
        activityForgetPwdBinding3.f.setClickable(true);
        activityForgetPwdBinding.m.setFilters(new InputFilter[]{this.inputFilter, this.emptyInputFilter, new InputFilter.LengthFilter(60)});
        activityForgetPwdBinding.o.setFilters(new InputFilter[]{this.inputFilter, this.emptyInputFilter, new InputFilter.LengthFilter(60)});
        activityForgetPwdBinding.n.setFilters(new InputFilter[]{this.inputFilter, this.emptyInputFilter, new InputFilter.LengthFilter(60)});
        EditText userEmail = activityForgetPwdBinding.m;
        Intrinsics.checkNotNullExpressionValue(userEmail, "userEmail");
        userEmail.addTextChangedListener(new TextWatcher() { // from class: com.qcwireless.smart.ui.mine.findpwd.ForgetPwdActivity$setupViews$lambda$5$$inlined$doAfterTextChanged$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable s) {
                ActivityForgetPwdBinding activityForgetPwdBinding4 = this.a.binding;
                if (activityForgetPwdBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityForgetPwdBinding4 = null;
                }
                activityForgetPwdBinding4.i.setText("");
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence text, int start, int before, int count) {
            }
        });
        EditText userPwdNew = activityForgetPwdBinding.o;
        Intrinsics.checkNotNullExpressionValue(userPwdNew, "userPwdNew");
        userPwdNew.addTextChangedListener(new TextWatcher() { // from class: com.qcwireless.smart.ui.mine.findpwd.ForgetPwdActivity$setupViews$lambda$5$$inlined$doAfterTextChanged$2
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable s) {
                ActivityForgetPwdBinding activityForgetPwdBinding4 = this.a.binding;
                if (activityForgetPwdBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityForgetPwdBinding4 = null;
                }
                activityForgetPwdBinding4.i.setText("");
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence text, int start, int before, int count) {
            }
        });
        EditText userPwdConfirm = activityForgetPwdBinding.n;
        Intrinsics.checkNotNullExpressionValue(userPwdConfirm, "userPwdConfirm");
        userPwdConfirm.addTextChangedListener(new TextWatcher() { // from class: com.qcwireless.smart.ui.mine.findpwd.ForgetPwdActivity$setupViews$lambda$5$$inlined$doAfterTextChanged$3
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable s) {
                ActivityForgetPwdBinding activityForgetPwdBinding4 = this.a.binding;
                if (activityForgetPwdBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityForgetPwdBinding4 = null;
                }
                activityForgetPwdBinding4.i.setText("");
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence text, int start, int before, int count) {
            }
        });
        ActivityForgetPwdBinding activityForgetPwdBinding4 = this.binding;
        if (activityForgetPwdBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityForgetPwdBinding4 = null;
        }
        TextView textView = activityForgetPwdBinding4.f;
        ActivityForgetPwdBinding activityForgetPwdBinding5 = this.binding;
        if (activityForgetPwdBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityForgetPwdBinding2 = activityForgetPwdBinding5;
        }
        GlobalKt.setOnClickListener(new View[]{textView, activityForgetPwdBinding2.b}, new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.mine.findpwd.ForgetPwdActivity.setupViews.2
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
                ActivityForgetPwdBinding activityForgetPwdBinding6 = ForgetPwdActivity.this.binding;
                ActivityForgetPwdBinding activityForgetPwdBinding7 = null;
                if (activityForgetPwdBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityForgetPwdBinding6 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, activityForgetPwdBinding6.f)) {
                    if (!NetWorkUtils.INSTANCE.isNetworkAvailable(ForgetPwdActivity.this)) {
                        ActivityForgetPwdBinding activityForgetPwdBinding8 = ForgetPwdActivity.this.binding;
                        if (activityForgetPwdBinding8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityForgetPwdBinding7 = activityForgetPwdBinding8;
                        }
                        activityForgetPwdBinding7.i.setText(ForgetPwdActivity.this.getString(R.string.qc_text_223));
                        return;
                    }
                    final ForgetPwdActivity forgetPwdActivity = ForgetPwdActivity.this;
                    ThreadExtKt.ktxRunOnBgSingle(setOnClickListener, new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.mine.findpwd.ForgetPwdActivity.setupViews.2.1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(View view) {
                            invoke2(view);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull View ktxRunOnBgSingle) {
                            Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                            if (NetWorkUtils.INSTANCE.isOnline()) {
                                return;
                            }
                            final ForgetPwdActivity forgetPwdActivity2 = forgetPwdActivity;
                            ThreadExtKt.ktxRunOnUi(ktxRunOnBgSingle, new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.mine.findpwd.ForgetPwdActivity.setupViews.2.1.1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(View view) {
                                    invoke2(view);
                                    return Unit.a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(@NotNull View ktxRunOnUi) {
                                    Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                                    ActivityForgetPwdBinding activityForgetPwdBinding9 = forgetPwdActivity2.binding;
                                    if (activityForgetPwdBinding9 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        activityForgetPwdBinding9 = null;
                                    }
                                    activityForgetPwdBinding9.i.setText(forgetPwdActivity2.getString(R.string.qc_text_223));
                                }
                            });
                        }
                    });
                    ActivityForgetPwdBinding activityForgetPwdBinding9 = ForgetPwdActivity.this.binding;
                    if (activityForgetPwdBinding9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityForgetPwdBinding9 = null;
                    }
                    Editable text = activityForgetPwdBinding9.m.getText();
                    Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                    if (!StringsKt.contains$default((CharSequence) text, (CharSequence) "@", false, 2, (Object) null)) {
                        ActivityForgetPwdBinding activityForgetPwdBinding10 = ForgetPwdActivity.this.binding;
                        if (activityForgetPwdBinding10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityForgetPwdBinding7 = activityForgetPwdBinding10;
                        }
                        activityForgetPwdBinding7.i.setText(ForgetPwdActivity.this.getString(R.string.qc_text_219));
                        return;
                    }
                    ActivityForgetPwdBinding activityForgetPwdBinding11 = ForgetPwdActivity.this.binding;
                    if (activityForgetPwdBinding11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityForgetPwdBinding11 = null;
                    }
                    activityForgetPwdBinding11.i.setText("");
                    ActivityForgetPwdBinding activityForgetPwdBinding12 = ForgetPwdActivity.this.binding;
                    if (activityForgetPwdBinding12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityForgetPwdBinding12 = null;
                    }
                    Editable text2 = activityForgetPwdBinding12.m.getText();
                    Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
                    ActivityForgetPwdBinding activityForgetPwdBinding13 = ForgetPwdActivity.this.binding;
                    if (activityForgetPwdBinding13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityForgetPwdBinding13 = null;
                    }
                    Editable text3 = activityForgetPwdBinding13.m.getText();
                    Intrinsics.checkNotNullExpressionValue(text3, "getText(...)");
                    String string = text2.subSequence(0, StringsKt.indexOf$default((CharSequence) text3, "@", 0, false, 4, (Object) null)).toString();
                    if (string.length() == 0 || string.length() < 2) {
                        ActivityForgetPwdBinding activityForgetPwdBinding14 = ForgetPwdActivity.this.binding;
                        if (activityForgetPwdBinding14 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityForgetPwdBinding7 = activityForgetPwdBinding14;
                        }
                        activityForgetPwdBinding7.i.setText(ForgetPwdActivity.this.getString(R.string.qc_text_219));
                        return;
                    }
                    ActivityForgetPwdBinding activityForgetPwdBinding15 = ForgetPwdActivity.this.binding;
                    if (activityForgetPwdBinding15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityForgetPwdBinding15 = null;
                    }
                    activityForgetPwdBinding15.i.setText("");
                    ActivityForgetPwdBinding activityForgetPwdBinding16 = ForgetPwdActivity.this.binding;
                    if (activityForgetPwdBinding16 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityForgetPwdBinding16 = null;
                    }
                    Editable text4 = activityForgetPwdBinding16.m.getText();
                    Intrinsics.checkNotNullExpressionValue(text4, "getText(...)");
                    ActivityForgetPwdBinding activityForgetPwdBinding17 = ForgetPwdActivity.this.binding;
                    if (activityForgetPwdBinding17 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityForgetPwdBinding17 = null;
                    }
                    Editable text5 = activityForgetPwdBinding17.m.getText();
                    Intrinsics.checkNotNullExpressionValue(text5, "getText(...)");
                    int iIndexOf$default = StringsKt.indexOf$default((CharSequence) text5, "@", 0, false, 4, (Object) null);
                    ActivityForgetPwdBinding activityForgetPwdBinding18 = ForgetPwdActivity.this.binding;
                    if (activityForgetPwdBinding18 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityForgetPwdBinding18 = null;
                    }
                    String string2 = text4.subSequence(iIndexOf$default, activityForgetPwdBinding18.m.getText().length()).toString();
                    XLog.i(string2);
                    if (string2.length() == 0 || string2.length() <= 1) {
                        ActivityForgetPwdBinding activityForgetPwdBinding19 = ForgetPwdActivity.this.binding;
                        if (activityForgetPwdBinding19 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityForgetPwdBinding7 = activityForgetPwdBinding19;
                        }
                        activityForgetPwdBinding7.i.setText(ForgetPwdActivity.this.getString(R.string.qc_text_219));
                        return;
                    }
                    ActivityForgetPwdBinding activityForgetPwdBinding20 = ForgetPwdActivity.this.binding;
                    if (activityForgetPwdBinding20 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityForgetPwdBinding20 = null;
                    }
                    activityForgetPwdBinding20.i.setText("");
                    ActivityForgetPwdBinding activityForgetPwdBinding21 = ForgetPwdActivity.this.binding;
                    if (activityForgetPwdBinding21 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityForgetPwdBinding21 = null;
                    }
                    Editable text6 = activityForgetPwdBinding21.m.getText();
                    Intrinsics.checkNotNullExpressionValue(text6, "getText(...)");
                    String strReplace = new Regex("\\s").replace(text6, "");
                    if (strReplace.length() != 0) {
                        ActivityForgetPwdBinding activityForgetPwdBinding22 = ForgetPwdActivity.this.binding;
                        if (activityForgetPwdBinding22 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityForgetPwdBinding22 = null;
                        }
                        activityForgetPwdBinding22.i.setText("");
                        ActivityForgetPwdBinding activityForgetPwdBinding23 = ForgetPwdActivity.this.binding;
                        if (activityForgetPwdBinding23 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityForgetPwdBinding7 = activityForgetPwdBinding23;
                        }
                        activityForgetPwdBinding7.f.setClickable(false);
                        ForgetPwdActivity.this.showLoadingDialog();
                        ForgetPwdActivity.this.getViewModel().sendVerifyCode(strReplace);
                        return;
                    }
                    ActivityForgetPwdBinding activityForgetPwdBinding24 = ForgetPwdActivity.this.binding;
                    if (activityForgetPwdBinding24 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityForgetPwdBinding24 = null;
                    }
                    activityForgetPwdBinding24.i.setText(ForgetPwdActivity.this.getString(R.string.qc_text_162));
                    String string3 = ForgetPwdActivity.this.getString(R.string.qc_text_162);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    GlobalKt.showToast$default(string3, 0, 1, null);
                    ActivityForgetPwdBinding activityForgetPwdBinding25 = ForgetPwdActivity.this.binding;
                    if (activityForgetPwdBinding25 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityForgetPwdBinding25 = null;
                    }
                    activityForgetPwdBinding25.f.setClickable(true);
                    ActivityForgetPwdBinding activityForgetPwdBinding26 = ForgetPwdActivity.this.binding;
                    if (activityForgetPwdBinding26 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityForgetPwdBinding7 = activityForgetPwdBinding26;
                    }
                    activityForgetPwdBinding7.f.setText(ForgetPwdActivity.this.getString(R.string.qc_text_174));
                    return;
                }
                ActivityForgetPwdBinding activityForgetPwdBinding27 = ForgetPwdActivity.this.binding;
                if (activityForgetPwdBinding27 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityForgetPwdBinding27 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, activityForgetPwdBinding27.b)) {
                    if (!NetWorkUtils.INSTANCE.isNetworkAvailable(ForgetPwdActivity.this)) {
                        ActivityForgetPwdBinding activityForgetPwdBinding28 = ForgetPwdActivity.this.binding;
                        if (activityForgetPwdBinding28 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityForgetPwdBinding7 = activityForgetPwdBinding28;
                        }
                        activityForgetPwdBinding7.i.setText(ForgetPwdActivity.this.getString(R.string.qc_text_223));
                        return;
                    }
                    final ForgetPwdActivity forgetPwdActivity2 = ForgetPwdActivity.this;
                    ThreadExtKt.ktxRunOnBgSingle(setOnClickListener, new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.mine.findpwd.ForgetPwdActivity.setupViews.2.2
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(View view) {
                            invoke2(view);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull View ktxRunOnBgSingle) {
                            Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                            if (NetWorkUtils.INSTANCE.isOnline()) {
                                return;
                            }
                            final ForgetPwdActivity forgetPwdActivity3 = forgetPwdActivity2;
                            ThreadExtKt.ktxRunOnUi(ktxRunOnBgSingle, new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.mine.findpwd.ForgetPwdActivity.setupViews.2.2.1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(View view) {
                                    invoke2(view);
                                    return Unit.a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(@NotNull View ktxRunOnUi) {
                                    Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                                    ActivityForgetPwdBinding activityForgetPwdBinding29 = forgetPwdActivity3.binding;
                                    if (activityForgetPwdBinding29 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        activityForgetPwdBinding29 = null;
                                    }
                                    activityForgetPwdBinding29.i.setText(forgetPwdActivity3.getString(R.string.qc_text_223));
                                }
                            });
                        }
                    });
                    ActivityForgetPwdBinding activityForgetPwdBinding29 = ForgetPwdActivity.this.binding;
                    if (activityForgetPwdBinding29 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityForgetPwdBinding29 = null;
                    }
                    String string4 = activityForgetPwdBinding29.o.getText().toString();
                    ActivityForgetPwdBinding activityForgetPwdBinding30 = ForgetPwdActivity.this.binding;
                    if (activityForgetPwdBinding30 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityForgetPwdBinding30 = null;
                    }
                    String string5 = activityForgetPwdBinding30.n.getText().toString();
                    ActivityForgetPwdBinding activityForgetPwdBinding31 = ForgetPwdActivity.this.binding;
                    if (activityForgetPwdBinding31 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityForgetPwdBinding31 = null;
                    }
                    String string6 = activityForgetPwdBinding31.c.getText().toString();
                    ActivityForgetPwdBinding activityForgetPwdBinding32 = ForgetPwdActivity.this.binding;
                    if (activityForgetPwdBinding32 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityForgetPwdBinding32 = null;
                    }
                    Editable text7 = activityForgetPwdBinding32.m.getText();
                    Intrinsics.checkNotNullExpressionValue(text7, "getText(...)");
                    String strReplace2 = new Regex("\\s").replace(text7, "");
                    if (strReplace2.length() == 0) {
                        ActivityForgetPwdBinding activityForgetPwdBinding33 = ForgetPwdActivity.this.binding;
                        if (activityForgetPwdBinding33 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityForgetPwdBinding33 = null;
                        }
                        activityForgetPwdBinding33.i.setText(ForgetPwdActivity.this.getString(R.string.qc_text_162));
                        String string7 = ForgetPwdActivity.this.getString(R.string.qc_text_162);
                        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                        GlobalKt.showToast$default(string7, 0, 1, null);
                        return;
                    }
                    ActivityForgetPwdBinding activityForgetPwdBinding34 = ForgetPwdActivity.this.binding;
                    if (activityForgetPwdBinding34 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityForgetPwdBinding34 = null;
                    }
                    activityForgetPwdBinding34.i.setText("");
                    if (string6.length() == 0) {
                        ActivityForgetPwdBinding activityForgetPwdBinding35 = ForgetPwdActivity.this.binding;
                        if (activityForgetPwdBinding35 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityForgetPwdBinding35 = null;
                        }
                        activityForgetPwdBinding35.i.setText(ForgetPwdActivity.this.getString(R.string.qc_text_176));
                        String string8 = ForgetPwdActivity.this.getString(R.string.qc_text_176);
                        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                        GlobalKt.showToast$default(string8, 0, 1, null);
                        return;
                    }
                    ActivityForgetPwdBinding activityForgetPwdBinding36 = ForgetPwdActivity.this.binding;
                    if (activityForgetPwdBinding36 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityForgetPwdBinding36 = null;
                    }
                    activityForgetPwdBinding36.i.setText("");
                    if (string4.length() == 0) {
                        ActivityForgetPwdBinding activityForgetPwdBinding37 = ForgetPwdActivity.this.binding;
                        if (activityForgetPwdBinding37 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityForgetPwdBinding37 = null;
                        }
                        activityForgetPwdBinding37.i.setText(ForgetPwdActivity.this.getString(R.string.qc_text_177));
                        String string9 = ForgetPwdActivity.this.getString(R.string.qc_text_177);
                        Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                        GlobalKt.showToast$default(string9, 0, 1, null);
                        return;
                    }
                    ActivityForgetPwdBinding activityForgetPwdBinding38 = ForgetPwdActivity.this.binding;
                    if (activityForgetPwdBinding38 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityForgetPwdBinding38 = null;
                    }
                    activityForgetPwdBinding38.i.setText("");
                    if (string5.length() == 0) {
                        ActivityForgetPwdBinding activityForgetPwdBinding39 = ForgetPwdActivity.this.binding;
                        if (activityForgetPwdBinding39 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityForgetPwdBinding39 = null;
                        }
                        activityForgetPwdBinding39.i.setText(ForgetPwdActivity.this.getString(R.string.qc_text_178));
                        String string10 = ForgetPwdActivity.this.getString(R.string.qc_text_177);
                        Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
                        GlobalKt.showToast$default(string10, 0, 1, null);
                        return;
                    }
                    ActivityForgetPwdBinding activityForgetPwdBinding40 = ForgetPwdActivity.this.binding;
                    if (activityForgetPwdBinding40 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityForgetPwdBinding40 = null;
                    }
                    activityForgetPwdBinding40.b.setEnabled(true);
                    ActivityForgetPwdBinding activityForgetPwdBinding41 = ForgetPwdActivity.this.binding;
                    if (activityForgetPwdBinding41 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityForgetPwdBinding41 = null;
                    }
                    activityForgetPwdBinding41.i.setText("");
                    if (!Intrinsics.areEqual(string4, string5)) {
                        ActivityForgetPwdBinding activityForgetPwdBinding42 = ForgetPwdActivity.this.binding;
                        if (activityForgetPwdBinding42 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityForgetPwdBinding42 = null;
                        }
                        activityForgetPwdBinding42.i.setText(ForgetPwdActivity.this.getString(R.string.qc_text_234));
                        String string11 = ForgetPwdActivity.this.getString(R.string.qc_text_234);
                        Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
                        GlobalKt.showToast$default(string11, 0, 1, null);
                        return;
                    }
                    ActivityForgetPwdBinding activityForgetPwdBinding43 = ForgetPwdActivity.this.binding;
                    if (activityForgetPwdBinding43 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityForgetPwdBinding43 = null;
                    }
                    activityForgetPwdBinding43.b.setEnabled(true);
                    ActivityForgetPwdBinding activityForgetPwdBinding44 = ForgetPwdActivity.this.binding;
                    if (activityForgetPwdBinding44 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityForgetPwdBinding44 = null;
                    }
                    activityForgetPwdBinding44.i.setText("");
                    String strReplace3 = new Regex("\\s").replace(string4, "");
                    if (strReplace3.length() < 6 || strReplace3.length() > 12) {
                        ActivityForgetPwdBinding activityForgetPwdBinding45 = ForgetPwdActivity.this.binding;
                        if (activityForgetPwdBinding45 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityForgetPwdBinding7 = activityForgetPwdBinding45;
                        }
                        activityForgetPwdBinding7.i.setText(ForgetPwdActivity.this.getString(R.string.qc_text_220));
                        return;
                    }
                    ActivityForgetPwdBinding activityForgetPwdBinding46 = ForgetPwdActivity.this.binding;
                    if (activityForgetPwdBinding46 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityForgetPwdBinding46 = null;
                    }
                    activityForgetPwdBinding46.b.setEnabled(true);
                    ActivityForgetPwdBinding activityForgetPwdBinding47 = ForgetPwdActivity.this.binding;
                    if (activityForgetPwdBinding47 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityForgetPwdBinding47 = null;
                    }
                    activityForgetPwdBinding47.i.setText("");
                    String strReplace4 = new Regex("\\s").replace(string5, "");
                    if (strReplace4.length() < 6 || strReplace4.length() > 12) {
                        ActivityForgetPwdBinding activityForgetPwdBinding48 = ForgetPwdActivity.this.binding;
                        if (activityForgetPwdBinding48 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityForgetPwdBinding7 = activityForgetPwdBinding48;
                        }
                        activityForgetPwdBinding7.i.setText(ForgetPwdActivity.this.getString(R.string.qc_text_220));
                        return;
                    }
                    ActivityForgetPwdBinding activityForgetPwdBinding49 = ForgetPwdActivity.this.binding;
                    if (activityForgetPwdBinding49 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityForgetPwdBinding49 = null;
                    }
                    activityForgetPwdBinding49.b.setEnabled(true);
                    ActivityForgetPwdBinding activityForgetPwdBinding50 = ForgetPwdActivity.this.binding;
                    if (activityForgetPwdBinding50 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityForgetPwdBinding7 = activityForgetPwdBinding50;
                    }
                    activityForgetPwdBinding7.i.setText("");
                    ForgetPwdActivity.this.getViewModel().resetPwd(string6, strReplace2, MD5UtilKt.encode(strReplace4));
                }
            }
        });
        LiveData<ForgetPwdViewModel.ForgetPwdUI> uiState = getViewModel().getUiState();
        final Function1<ForgetPwdViewModel.ForgetPwdUI, Unit> function1 = new Function1<ForgetPwdViewModel.ForgetPwdUI, Unit>() { // from class: com.qcwireless.smart.ui.mine.findpwd.ForgetPwdActivity.setupViews.3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ForgetPwdViewModel.ForgetPwdUI forgetPwdUI) {
                invoke2(forgetPwdUI);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ForgetPwdViewModel.ForgetPwdUI forgetPwdUI) {
                if (forgetPwdUI.isLoading()) {
                    ForgetPwdActivity.this.showLoadingDialog();
                } else {
                    ForgetPwdActivity.this.dismissLoadingDialog();
                }
                int type = forgetPwdUI.getType();
                if (type == 1) {
                    ForgetPwdActivity.this.secondsDown();
                    String string = ForgetPwdActivity.this.getString(R.string.qc_text_233);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    GlobalKt.showToast$default(string, 0, 1, null);
                    return;
                }
                if (type == 2) {
                    String string2 = ForgetPwdActivity.this.getString(R.string.qc_text_235);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    GlobalKt.showToast$default(string2, 0, 1, null);
                    ForgetPwdActivity.this.finish();
                    return;
                }
                if (type == 10002) {
                    ActivityForgetPwdBinding activityForgetPwdBinding6 = ForgetPwdActivity.this.binding;
                    if (activityForgetPwdBinding6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityForgetPwdBinding6 = null;
                    }
                    activityForgetPwdBinding6.f.setClickable(true);
                    String string3 = ForgetPwdActivity.this.getString(R.string.qc_text_289);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    GlobalKt.showToast$default(string3, 0, 1, null);
                    return;
                }
                if (type == 50005) {
                    ActivityForgetPwdBinding activityForgetPwdBinding7 = ForgetPwdActivity.this.binding;
                    if (activityForgetPwdBinding7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityForgetPwdBinding7 = null;
                    }
                    activityForgetPwdBinding7.f.setClickable(true);
                    String string4 = ForgetPwdActivity.this.getString(R.string.qc_text_273);
                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                    GlobalKt.showToast$default(string4, 0, 1, null);
                    return;
                }
                if (type == 50012) {
                    ActivityForgetPwdBinding activityForgetPwdBinding8 = ForgetPwdActivity.this.binding;
                    if (activityForgetPwdBinding8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityForgetPwdBinding8 = null;
                    }
                    activityForgetPwdBinding8.f.setClickable(true);
                    String string5 = ForgetPwdActivity.this.getString(R.string.qc_text_272);
                    Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                    GlobalKt.showToast$default(string5, 0, 1, null);
                    return;
                }
                ActivityForgetPwdBinding activityForgetPwdBinding9 = ForgetPwdActivity.this.binding;
                if (activityForgetPwdBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityForgetPwdBinding9 = null;
                }
                activityForgetPwdBinding9.f.setClickable(true);
                GlobalKt.showToast$default(ForgetPwdActivity.this.getString(R.string.qc_text_288) + ":" + forgetPwdUI.getType(), 0, 1, null);
            }
        };
        uiState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.w7.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ForgetPwdActivity.setupViews$lambda$6(function1, obj);
            }
        });
    }
}
