package com.qcwireless.smart.ui.mine.register;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.elvishew.xlog.XLog;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.common.internal.ImagesContract;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.event.LoginSuccessEvent;
import com.qcwireless.smart.base.event.RefreshEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityRegisterBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.bean.mine.MineActivityFinish;
import com.qcwireless.smart.ui.base.bean.response.mine.UserLoginResp;
import com.qcwireless.smart.ui.base.repository.mine.NetState;
import com.qcwireless.smart.ui.base.util.MD5UtilKt;
import com.qcwireless.smart.ui.base.util.NetWorkUtils;
import com.qcwireless.smart.ui.friends.event.ChangeAccountUpCidEvent;
import com.qcwireless.smart.ui.mine.MineFragment;
import com.qcwireless.smart.ui.mine.privacy.LanguagePPMURLKt;
import com.qcwireless.smart.ui.mine.privacy.WebActivity;
import com.qcwireless.smart.ui.mine.register.RegisterActivity;
import com.qcwireless.smart.ui.mine.ucenter.FirstProfileActivity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.regex.Pattern;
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
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u0003R\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0014R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0016\u0010(\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010!¨\u0006)"}, d2 = {"Lcom/qcwireless/smart/ui/mine/register/RegisterActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", Scopes.EMAIL, "", "isValidEmail", "(Ljava/lang/String;)Z", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "Lcom/qcwireless/smart/databinding/ActivityRegisterBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityRegisterBinding;", "binding", "b", "Ljava/lang/String;", "c", "password", "d", "passwordAgain", "Lcom/qcwireless/smart/ui/mine/register/RegisterViewModel;", "e", "Lkotlin/Lazy;", "getRegisterViewModel", "()Lcom/qcwireless/smart/ui/mine/register/RegisterViewModel;", "registerViewModel", "Landroid/text/InputFilter;", "f", "Landroid/text/InputFilter;", "getEmptyInputFilter", "()Landroid/text/InputFilter;", "setEmptyInputFilter", "(Landroid/text/InputFilter;)V", "emptyInputFilter", "g", "inputFilter", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRegisterActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RegisterActivity.kt\ncom/qcwireless/smart/ui/mine/register/RegisterActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 TextView.kt\nandroidx/core/widget/TextViewKt\n*L\n1#1,337:1\n54#2,3:338\n58#3,23:341\n93#3,3:364\n58#3,23:367\n93#3,3:390\n58#3,23:393\n93#3,3:416\n*S KotlinDebug\n*F\n+ 1 RegisterActivity.kt\ncom/qcwireless/smart/ui/mine/register/RegisterActivity\n*L\n50#1:338,3\n87#1:341,23\n87#1:364,3\n102#1:367,23\n102#1:390,3\n114#1:393,23\n114#1:416,3\n*E\n"})
public final class RegisterActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityRegisterBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public String email = "";

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public String password = "";

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public String passwordAgain = "";

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Lazy registerViewModel;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public InputFilter emptyInputFilter;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public InputFilter inputFilter;

    public RegisterActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.registerViewModel = LazyKt.lazy(new Function0<RegisterViewModel>() { // from class: com.qcwireless.smart.ui.mine.register.RegisterActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.mine.register.RegisterViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final RegisterViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(RegisterViewModel.class), qualifier, b);
            }
        });
        this.emptyInputFilter = new InputFilter() { // from class: com.realsil.sdk.bbpro.a8.d
            @Override // android.text.InputFilter
            public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                return RegisterActivity.emptyInputFilter$lambda$7(this.a, charSequence, i, i2, spanned, i3, i4);
            }
        };
        this.inputFilter = new InputFilter() { // from class: com.qcwireless.smart.ui.mine.register.RegisterActivity$inputFilter$1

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
    public static final CharSequence emptyInputFilter$lambda$7(RegisterActivity this$0, CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!Intrinsics.areEqual(charSequence, " ")) {
            return charSequence;
        }
        ActivityRegisterBinding activityRegisterBinding = this$0.binding;
        if (activityRegisterBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRegisterBinding = null;
        }
        activityRegisterBinding.j.setText(this$0.getString(R.string.qc_text_284));
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RegisterViewModel getRegisterViewModel() {
        return (RegisterViewModel) this.registerViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isValidEmail(String email) {
        return Pattern.matches("^(\\w+([-.][A-Za-z0-9]+)*){3,18}@\\w+([-.][A-Za-z0-9]+)*\\.\\w+([-.][A-Za-z0-9]+)*$", email);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$6$lambda$0(ActivityRegisterBinding this_run, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        if (z) {
            this_run.r.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
            EditText editText = this_run.r;
            editText.setSelection(editText.length());
        } else {
            this_run.r.setTransformationMethod(PasswordTransformationMethod.getInstance());
            EditText editText2 = this_run.r;
            editText2.setSelection(editText2.length());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$6$lambda$1(ActivityRegisterBinding this_run, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        if (z) {
            this_run.s.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
            EditText editText = this_run.s;
            editText.setSelection(editText.length());
        } else {
            this_run.s.setTransformationMethod(PasswordTransformationMethod.getInstance());
            EditText editText2 = this_run.s;
            editText2.setSelection(editText2.length());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$6$lambda$5(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @NotNull
    public final InputFilter getEmptyInputFilter() {
        return this.emptyInputFilter;
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityRegisterBinding activityRegisterBindingInflate = ActivityRegisterBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityRegisterBindingInflate, "inflate(...)");
        this.binding = activityRegisterBindingInflate;
        if (activityRegisterBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRegisterBindingInflate = null;
        }
        ConstraintLayout root = activityRegisterBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    public final void setEmptyInputFilter(@NotNull InputFilter inputFilter) {
        Intrinsics.checkNotNullParameter(inputFilter, "<set-?>");
        this.emptyInputFilter = inputFilter;
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        final ActivityRegisterBinding activityRegisterBinding = this.binding;
        ActivityRegisterBinding activityRegisterBinding2 = null;
        if (activityRegisterBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRegisterBinding = null;
        }
        activityRegisterBinding.d.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.realsil.sdk.bbpro.a8.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                RegisterActivity.setupViews$lambda$6$lambda$0(activityRegisterBinding, compoundButton, z);
            }
        });
        activityRegisterBinding.e.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.realsil.sdk.bbpro.a8.b
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                RegisterActivity.setupViews$lambda$6$lambda$1(activityRegisterBinding, compoundButton, z);
            }
        });
        activityRegisterBinding.p.setFilters(new InputFilter[]{this.inputFilter, this.emptyInputFilter, new InputFilter.LengthFilter(60)});
        activityRegisterBinding.r.setFilters(new InputFilter[]{this.inputFilter, this.emptyInputFilter, new InputFilter.LengthFilter(60)});
        activityRegisterBinding.s.setFilters(new InputFilter[]{this.inputFilter, this.emptyInputFilter, new InputFilter.LengthFilter(60)});
        EditText userEmail = activityRegisterBinding.p;
        Intrinsics.checkNotNullExpressionValue(userEmail, "userEmail");
        userEmail.addTextChangedListener(new TextWatcher() { // from class: com.qcwireless.smart.ui.mine.register.RegisterActivity$setupViews$lambda$6$$inlined$doAfterTextChanged$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable s) {
                Editable text = activityRegisterBinding.p.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                ActivityRegisterBinding activityRegisterBinding3 = null;
                if (!StringsKt.contains$default((CharSequence) text, (CharSequence) "@", false, 2, (Object) null)) {
                    activityRegisterBinding.j.setText(this.getString(R.string.qc_text_219));
                    activityRegisterBinding.c.setEnabled(false);
                    return;
                }
                activityRegisterBinding.c.setEnabled(true);
                activityRegisterBinding.j.setText("");
                if (this.isValidEmail(activityRegisterBinding.p.getText().toString())) {
                    RegisterActivity registerActivity = this;
                    Editable text2 = activityRegisterBinding.p.getText();
                    Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
                    registerActivity.email = new Regex("\\s").replace(text2, "");
                    return;
                }
                ActivityRegisterBinding activityRegisterBinding4 = this.binding;
                if (activityRegisterBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityRegisterBinding3 = activityRegisterBinding4;
                }
                activityRegisterBinding3.j.setText(this.getString(R.string.qc_text_219));
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence text, int start, int before, int count) {
            }
        });
        EditText userPwd = activityRegisterBinding.r;
        Intrinsics.checkNotNullExpressionValue(userPwd, "userPwd");
        userPwd.addTextChangedListener(new TextWatcher() { // from class: com.qcwireless.smart.ui.mine.register.RegisterActivity$setupViews$lambda$6$$inlined$doAfterTextChanged$2
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable s) {
                if (activityRegisterBinding.r.getText().length() < 6 || activityRegisterBinding.r.getText().length() > 12) {
                    activityRegisterBinding.j.setText(this.getString(R.string.qc_text_220));
                    activityRegisterBinding.c.setEnabled(false);
                } else {
                    activityRegisterBinding.c.setEnabled(true);
                    activityRegisterBinding.j.setText("");
                    this.password = activityRegisterBinding.r.getText().toString();
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence text, int start, int before, int count) {
            }
        });
        EditText userPwdAgain = activityRegisterBinding.s;
        Intrinsics.checkNotNullExpressionValue(userPwdAgain, "userPwdAgain");
        userPwdAgain.addTextChangedListener(new TextWatcher() { // from class: com.qcwireless.smart.ui.mine.register.RegisterActivity$setupViews$lambda$6$$inlined$doAfterTextChanged$3
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable s) {
                if (activityRegisterBinding.s.getText().length() < 6 || activityRegisterBinding.s.getText().length() > 12) {
                    activityRegisterBinding.j.setText(this.getString(R.string.qc_text_220));
                    activityRegisterBinding.c.setEnabled(false);
                } else {
                    activityRegisterBinding.c.setEnabled(true);
                    activityRegisterBinding.j.setText("");
                    this.passwordAgain = activityRegisterBinding.s.getText().toString();
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence text, int start, int before, int count) {
            }
        });
        ActivityRegisterBinding activityRegisterBinding3 = this.binding;
        if (activityRegisterBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRegisterBinding3 = null;
        }
        Button button = activityRegisterBinding3.c;
        ActivityRegisterBinding activityRegisterBinding4 = this.binding;
        if (activityRegisterBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRegisterBinding4 = null;
        }
        TextView textView = activityRegisterBinding4.q;
        ActivityRegisterBinding activityRegisterBinding5 = this.binding;
        if (activityRegisterBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRegisterBinding5 = null;
        }
        TextView textView2 = activityRegisterBinding5.k;
        ActivityRegisterBinding activityRegisterBinding6 = this.binding;
        if (activityRegisterBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRegisterBinding6 = null;
        }
        GlobalKt.setOnClickListener(new View[]{button, textView, textView2, activityRegisterBinding6.o}, new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.mine.register.RegisterActivity$setupViews$1$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                ActivityRegisterBinding activityRegisterBinding7 = this.this$0.binding;
                ActivityRegisterBinding activityRegisterBinding8 = null;
                if (activityRegisterBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityRegisterBinding7 = null;
                }
                if (!Intrinsics.areEqual(setOnClickListener, activityRegisterBinding7.c)) {
                    ActivityRegisterBinding activityRegisterBinding9 = this.this$0.binding;
                    if (activityRegisterBinding9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityRegisterBinding9 = null;
                    }
                    if (Intrinsics.areEqual(setOnClickListener, activityRegisterBinding9.q)) {
                        Bundle bundle = new Bundle();
                        bundle.putString(ImagesContract.URL, LanguagePPMURLKt.getLanguagePPMUrl());
                        RegisterActivity registerActivity = this.this$0;
                        ArrayList<Pair> arrayList = new ArrayList();
                        Intent intent = new Intent(registerActivity, (Class<?>) WebActivity.class);
                        intent.setFlags(1);
                        intent.putExtras(bundle);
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
                        Unit unit2 = Unit.a;
                        registerActivity.startActivity(intent);
                        return;
                    }
                    ActivityRegisterBinding activityRegisterBinding10 = this.this$0.binding;
                    if (activityRegisterBinding10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityRegisterBinding10 = null;
                    }
                    if (Intrinsics.areEqual(setOnClickListener, activityRegisterBinding10.k)) {
                        this.this$0.finish();
                        return;
                    }
                    ActivityRegisterBinding activityRegisterBinding11 = this.this$0.binding;
                    if (activityRegisterBinding11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityRegisterBinding8 = activityRegisterBinding11;
                    }
                    if (Intrinsics.areEqual(setOnClickListener, activityRegisterBinding8.o)) {
                        Bundle bundle2 = new Bundle();
                        RegisterActivity registerActivity2 = this.this$0;
                        bundle2.putString(ImagesContract.URL, "https://api2.qcwxkjvip.com/use_pricavy.html");
                        bundle2.putString("title", registerActivity2.getString(R.string.china_qwatch_pro_4));
                        RegisterActivity registerActivity3 = this.this$0;
                        ArrayList<Pair> arrayList2 = new ArrayList();
                        Intent intent2 = new Intent(registerActivity3, (Class<?>) WebActivity.class);
                        intent2.setFlags(1);
                        intent2.putExtras(bundle2);
                        for (Pair pair2 : arrayList2) {
                            if (pair2 != null) {
                                String str2 = (String) pair2.getFirst();
                                Object second2 = pair2.getSecond();
                                if (second2 instanceof Integer) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).intValue()), "putExtra(...)");
                                } else if (second2 instanceof Byte) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).byteValue()), "putExtra(...)");
                                } else if (second2 instanceof Character) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Character) second2).charValue()), "putExtra(...)");
                                } else if (second2 instanceof Short) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).shortValue()), "putExtra(...)");
                                } else if (second2 instanceof Boolean) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Boolean) second2).booleanValue()), "putExtra(...)");
                                } else if (second2 instanceof Long) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).longValue()), "putExtra(...)");
                                } else if (second2 instanceof Float) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).floatValue()), "putExtra(...)");
                                } else if (second2 instanceof Double) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).doubleValue()), "putExtra(...)");
                                } else if (second2 instanceof String) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (String) second2), "putExtra(...)");
                                } else if (second2 instanceof CharSequence) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (CharSequence) second2), "putExtra(...)");
                                } else if (second2 instanceof Parcelable) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Parcelable) second2), "putExtra(...)");
                                } else if (second2 instanceof Object[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Serializable) second2), "putExtra(...)");
                                } else if (second2 instanceof ArrayList) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Serializable) second2), "putExtra(...)");
                                } else if (second2 instanceof Serializable) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Serializable) second2), "putExtra(...)");
                                } else if (second2 instanceof boolean[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (boolean[]) second2), "putExtra(...)");
                                } else if (second2 instanceof byte[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (byte[]) second2), "putExtra(...)");
                                } else if (second2 instanceof short[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (short[]) second2), "putExtra(...)");
                                } else if (second2 instanceof char[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (char[]) second2), "putExtra(...)");
                                } else if (second2 instanceof int[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (int[]) second2), "putExtra(...)");
                                } else if (second2 instanceof long[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (long[]) second2), "putExtra(...)");
                                } else if (second2 instanceof float[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (float[]) second2), "putExtra(...)");
                                } else if (second2 instanceof double[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (double[]) second2), "putExtra(...)");
                                } else if (second2 instanceof Bundle) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Bundle) second2), "putExtra(...)");
                                } else if (second2 instanceof Intent) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Parcelable) second2), "putExtra(...)");
                                } else {
                                    Unit unit3 = Unit.a;
                                }
                            }
                        }
                        Unit unit4 = Unit.a;
                        registerActivity3.startActivity(intent2);
                        return;
                    }
                    return;
                }
                if (!NetWorkUtils.INSTANCE.isNetworkAvailable(this.this$0)) {
                    ActivityRegisterBinding activityRegisterBinding12 = this.this$0.binding;
                    if (activityRegisterBinding12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityRegisterBinding8 = activityRegisterBinding12;
                    }
                    activityRegisterBinding8.j.setText(this.this$0.getString(R.string.qc_text_223));
                    return;
                }
                final RegisterActivity registerActivity4 = this.this$0;
                ThreadExtKt.ktxRunOnBgSingle(setOnClickListener, new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.mine.register.RegisterActivity$setupViews$1$6.1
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
                        final RegisterActivity registerActivity5 = registerActivity4;
                        ThreadExtKt.ktxRunOnUi(ktxRunOnBgSingle, new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.mine.register.RegisterActivity.setupViews.1.6.1.1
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
                                ActivityRegisterBinding activityRegisterBinding13 = registerActivity5.binding;
                                if (activityRegisterBinding13 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    activityRegisterBinding13 = null;
                                }
                                activityRegisterBinding13.j.setText(registerActivity5.getString(R.string.qc_text_223));
                            }
                        });
                    }
                });
                ActivityRegisterBinding activityRegisterBinding13 = this.this$0.binding;
                if (activityRegisterBinding13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityRegisterBinding13 = null;
                }
                ViewKt.gone(activityRegisterBinding13.f);
                ActivityRegisterBinding activityRegisterBinding14 = this.this$0.binding;
                if (activityRegisterBinding14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityRegisterBinding14 = null;
                }
                ViewKt.gone(activityRegisterBinding14.q);
                ActivityRegisterBinding activityRegisterBinding15 = this.this$0.binding;
                if (activityRegisterBinding15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityRegisterBinding15 = null;
                }
                ViewKt.gone(activityRegisterBinding15.o);
                Editable text = activityRegisterBinding.p.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                if (!StringsKt.contains$default((CharSequence) text, (CharSequence) "@", false, 2, (Object) null)) {
                    activityRegisterBinding.j.setText(this.this$0.getString(R.string.qc_text_219));
                    activityRegisterBinding.c.setEnabled(false);
                    return;
                }
                activityRegisterBinding.c.setEnabled(true);
                activityRegisterBinding.j.setText("");
                RegisterActivity registerActivity5 = this.this$0;
                if (!registerActivity5.isValidEmail(registerActivity5.email)) {
                    ActivityRegisterBinding activityRegisterBinding16 = this.this$0.binding;
                    if (activityRegisterBinding16 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityRegisterBinding16 = null;
                    }
                    activityRegisterBinding16.j.setText(this.this$0.getString(R.string.qc_text_219));
                    ActivityRegisterBinding activityRegisterBinding17 = this.this$0.binding;
                    if (activityRegisterBinding17 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityRegisterBinding8 = activityRegisterBinding17;
                    }
                    activityRegisterBinding8.c.setEnabled(false);
                    return;
                }
                activityRegisterBinding.c.setEnabled(true);
                activityRegisterBinding.j.setText("");
                ActivityRegisterBinding activityRegisterBinding18 = this.this$0.binding;
                if (activityRegisterBinding18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityRegisterBinding18 = null;
                }
                Editable text2 = activityRegisterBinding18.p.getText();
                Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
                ActivityRegisterBinding activityRegisterBinding19 = this.this$0.binding;
                if (activityRegisterBinding19 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityRegisterBinding19 = null;
                }
                Editable text3 = activityRegisterBinding19.p.getText();
                Intrinsics.checkNotNullExpressionValue(text3, "getText(...)");
                String string = text2.subSequence(0, StringsKt.indexOf$default((CharSequence) text3, "@", 0, false, 4, (Object) null)).toString();
                ActivityRegisterBinding activityRegisterBinding20 = this.this$0.binding;
                if (activityRegisterBinding20 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityRegisterBinding20 = null;
                }
                Editable text4 = activityRegisterBinding20.p.getText();
                Intrinsics.checkNotNullExpressionValue(text4, "getText(...)");
                if (StringsKt.contains$default((CharSequence) text4, (CharSequence) "@", false, 2, (Object) null) && string.length() != 0 && string.length() >= 2) {
                    ActivityRegisterBinding activityRegisterBinding21 = this.this$0.binding;
                    if (activityRegisterBinding21 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityRegisterBinding21 = null;
                    }
                    if (activityRegisterBinding21.p.getText().length() >= 3) {
                        activityRegisterBinding.c.setEnabled(true);
                        ActivityRegisterBinding activityRegisterBinding22 = this.this$0.binding;
                        if (activityRegisterBinding22 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityRegisterBinding22 = null;
                        }
                        activityRegisterBinding22.j.setText("");
                        RegisterActivity registerActivity6 = this.this$0;
                        Editable text5 = activityRegisterBinding.p.getText();
                        Intrinsics.checkNotNullExpressionValue(text5, "getText(...)");
                        registerActivity6.email = new Regex("\\s").replace(text5, "");
                        RegisterActivity registerActivity7 = this.this$0;
                        ActivityRegisterBinding activityRegisterBinding23 = registerActivity7.binding;
                        if (activityRegisterBinding23 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityRegisterBinding23 = null;
                        }
                        Editable text6 = activityRegisterBinding23.s.getText();
                        Intrinsics.checkNotNullExpressionValue(text6, "getText(...)");
                        registerActivity7.passwordAgain = new Regex("\\s").replace(text6, "");
                        if (this.this$0.passwordAgain.length() < 6 || this.this$0.passwordAgain.length() > 12) {
                            ActivityRegisterBinding activityRegisterBinding24 = this.this$0.binding;
                            if (activityRegisterBinding24 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityRegisterBinding24 = null;
                            }
                            activityRegisterBinding24.j.setText(this.this$0.getString(R.string.qc_text_220));
                            ActivityRegisterBinding activityRegisterBinding25 = this.this$0.binding;
                            if (activityRegisterBinding25 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                            } else {
                                activityRegisterBinding8 = activityRegisterBinding25;
                            }
                            activityRegisterBinding8.c.setEnabled(false);
                            return;
                        }
                        activityRegisterBinding.c.setEnabled(true);
                        ActivityRegisterBinding activityRegisterBinding26 = this.this$0.binding;
                        if (activityRegisterBinding26 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityRegisterBinding26 = null;
                        }
                        activityRegisterBinding26.j.setText("");
                        RegisterActivity registerActivity8 = this.this$0;
                        ActivityRegisterBinding activityRegisterBinding27 = registerActivity8.binding;
                        if (activityRegisterBinding27 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityRegisterBinding27 = null;
                        }
                        Editable text7 = activityRegisterBinding27.r.getText();
                        Intrinsics.checkNotNullExpressionValue(text7, "getText(...)");
                        registerActivity8.password = new Regex("\\s").replace(text7, "");
                        if (this.this$0.password.length() < 6 || this.this$0.password.length() > 12) {
                            ActivityRegisterBinding activityRegisterBinding28 = this.this$0.binding;
                            if (activityRegisterBinding28 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityRegisterBinding28 = null;
                            }
                            activityRegisterBinding28.j.setText(this.this$0.getString(R.string.qc_text_220));
                            ActivityRegisterBinding activityRegisterBinding29 = this.this$0.binding;
                            if (activityRegisterBinding29 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                            } else {
                                activityRegisterBinding8 = activityRegisterBinding29;
                            }
                            activityRegisterBinding8.c.setEnabled(false);
                            return;
                        }
                        activityRegisterBinding.c.setEnabled(true);
                        ActivityRegisterBinding activityRegisterBinding30 = this.this$0.binding;
                        if (activityRegisterBinding30 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityRegisterBinding30 = null;
                        }
                        activityRegisterBinding30.j.setText("");
                        if (!Intrinsics.areEqual(this.this$0.password, this.this$0.passwordAgain)) {
                            ActivityRegisterBinding activityRegisterBinding31 = this.this$0.binding;
                            if (activityRegisterBinding31 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                            } else {
                                activityRegisterBinding8 = activityRegisterBinding31;
                            }
                            activityRegisterBinding8.j.setText(this.this$0.getString(R.string.qc_text_224));
                            return;
                        }
                        if (this.this$0.email.length() != 0 && this.this$0.password.length() != 0 && this.this$0.passwordAgain.length() != 0) {
                            if (QCApplication.INSTANCE.getGetInstance().getPingHwServer()) {
                                this.this$0.getRegisterViewModel().register(this.this$0.email, MD5UtilKt.encode(this.this$0.passwordAgain), 2);
                                return;
                            } else {
                                this.this$0.getRegisterViewModel().registerChina(this.this$0.email, MD5UtilKt.encode(this.this$0.passwordAgain), 2);
                                return;
                            }
                        }
                        ActivityRegisterBinding activityRegisterBinding32 = this.this$0.binding;
                        if (activityRegisterBinding32 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityRegisterBinding8 = activityRegisterBinding32;
                        }
                        activityRegisterBinding8.j.setText(this.this$0.getString(R.string.qc_text_225));
                        return;
                    }
                }
                ActivityRegisterBinding activityRegisterBinding33 = this.this$0.binding;
                if (activityRegisterBinding33 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityRegisterBinding33 = null;
                }
                activityRegisterBinding33.j.setText(this.this$0.getString(R.string.qc_text_219));
                ActivityRegisterBinding activityRegisterBinding34 = this.this$0.binding;
                if (activityRegisterBinding34 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityRegisterBinding8 = activityRegisterBinding34;
                }
                activityRegisterBinding8.c.setEnabled(false);
            }
        });
        LiveData<NetState<UserLoginResp>> registerUI = getRegisterViewModel().getRegisterUI();
        final Function1<NetState<UserLoginResp>, Unit> function1 = new Function1<NetState<UserLoginResp>, Unit>() { // from class: com.qcwireless.smart.ui.mine.register.RegisterActivity$setupViews$1$7
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(NetState<UserLoginResp> netState) {
                invoke2(netState);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(NetState<UserLoginResp> netState) {
                if (netState.getIsLoading()) {
                    this.this$0.showLoadingDialog();
                } else {
                    this.this$0.dismissLoadingDialog();
                }
                int retCode = netState.getRetCode();
                if (retCode != 0) {
                    if (retCode != 50004) {
                        return;
                    }
                    ActivityRegisterBinding activityRegisterBinding7 = this.this$0.binding;
                    if (activityRegisterBinding7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityRegisterBinding7 = null;
                    }
                    activityRegisterBinding7.j.setText(this.this$0.getString(R.string.qc_text_226));
                    String string = this.this$0.getString(R.string.qc_text_226);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    GlobalKt.showToast$default(string, 0, 1, null);
                    return;
                }
                UserConfig.Companion companion = UserConfig.INSTANCE;
                companion.getInstance().setUserToLoginFirst(true);
                companion.getInstance().setLoginStatus(true);
                companion.getInstance().save();
                EventBus.getDefault().post(new MineActivityFinish(1));
                if (companion.getInstance().getCsChatLogin()) {
                    EventBus.getDefault().post(new LoginSuccessEvent(1));
                } else {
                    EventBus.getDefault().post(new LoginSuccessEvent(0));
                }
                XLog.i("FireBase login uid->" + companion.getInstance().getUid());
                EventBus.getDefault().post(new ChangeAccountUpCidEvent(false, null, 3, null));
                EventBus.getDefault().post(new RefreshEvent(MineFragment.class));
                String string2 = this.this$0.getString(R.string.qc_text_510);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                GlobalKt.showToast$default(string2, 0, 1, null);
                RegisterActivity registerActivity = this.this$0;
                ArrayList<Pair> arrayList = new ArrayList();
                Intent intent = new Intent(registerActivity, (Class<?>) FirstProfileActivity.class);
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
                registerActivity.startActivity(intent);
                this.this$0.finish();
            }
        };
        registerUI.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.a8.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RegisterActivity.setupViews$lambda$6$lambda$5(function1, obj);
            }
        });
        XLog.i("-----");
        ActivityRegisterBinding activityRegisterBinding7 = this.binding;
        if (activityRegisterBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRegisterBinding7 = null;
        }
        ViewKt.gone(activityRegisterBinding7.f);
        ActivityRegisterBinding activityRegisterBinding8 = this.binding;
        if (activityRegisterBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRegisterBinding8 = null;
        }
        ViewKt.gone(activityRegisterBinding8.q);
        ActivityRegisterBinding activityRegisterBinding9 = this.binding;
        if (activityRegisterBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRegisterBinding9 = null;
        }
        ViewKt.gone(activityRegisterBinding9.o);
        ActivityRegisterBinding activityRegisterBinding10 = this.binding;
        if (activityRegisterBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityRegisterBinding2 = activityRegisterBinding10;
        }
        ViewKt.gone(activityRegisterBinding2.b);
    }
}
