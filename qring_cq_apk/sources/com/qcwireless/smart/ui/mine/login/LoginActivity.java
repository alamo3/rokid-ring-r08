package com.qcwireless.smart.ui.mine.login;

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
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.event.RefreshEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityLoginBinding;
import com.qcwireless.smart.ui.activity.MainActivity;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.bean.mine.MineActivityFinish;
import com.qcwireless.smart.ui.base.bean.response.mine.UserLoginResp;
import com.qcwireless.smart.ui.base.repository.mine.NetState;
import com.qcwireless.smart.ui.base.util.MD5UtilKt;
import com.qcwireless.smart.ui.base.util.NetWorkUtils;
import com.qcwireless.smart.ui.friends.event.ChangeAccountUpCidEvent;
import com.qcwireless.smart.ui.mine.MineFragment;
import com.qcwireless.smart.ui.mine.findpwd.ForgetPwdActivity;
import com.qcwireless.smart.ui.mine.login.LoginActivity;
import com.qcwireless.smart.ui.mine.privacy.LanguagePPMURLKt;
import com.qcwireless.smart.ui.mine.privacy.WebActivity;
import com.qcwireless.smart.ui.mine.register.RegisterActivity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Locale;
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
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000f\u0010\u0003J\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010!\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010\u001fR\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\"\u0010-\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0016\u0010/\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010(¨\u00060"}, d2 = {"Lcom/qcwireless/smart/ui/mine/login/LoginActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", Scopes.EMAIL, "", "isValidEmail", "(Ljava/lang/String;)Z", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "onResume", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "Lcom/qcwireless/smart/databinding/ActivityLoginBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityLoginBinding;", "binding", "Lcom/qcwireless/smart/ui/mine/login/LoginViewModel;", "b", "Lkotlin/Lazy;", "getLoginViewModel", "()Lcom/qcwireless/smart/ui/mine/login/LoginViewModel;", "loginViewModel", "c", "Ljava/lang/String;", "d", "password", "", "e", "I", "loginType", "Landroid/text/InputFilter;", "f", "Landroid/text/InputFilter;", "getEmptyInputFilter", "()Landroid/text/InputFilter;", "setEmptyInputFilter", "(Landroid/text/InputFilter;)V", "emptyInputFilter", "g", "inputFilter", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLoginActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoginActivity.kt\ncom/qcwireless/smart/ui/mine/login/LoginActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 TextView.kt\nandroidx/core/widget/TextViewKt\n*L\n1#1,330:1\n54#2,3:331\n58#3,23:334\n93#3,3:357\n58#3,23:360\n93#3,3:383\n*S KotlinDebug\n*F\n+ 1 LoginActivity.kt\ncom/qcwireless/smart/ui/mine/login/LoginActivity\n*L\n53#1:331,3\n229#1:334,23\n229#1:357,3\n252#1:360,23\n252#1:383,3\n*E\n"})
public final class LoginActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityLoginBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy loginViewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public String email;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public String password;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int loginType;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public InputFilter emptyInputFilter;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public InputFilter inputFilter;

    public LoginActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.loginViewModel = LazyKt.lazy(new Function0<LoginViewModel>() { // from class: com.qcwireless.smart.ui.mine.login.LoginActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.mine.login.LoginViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final LoginViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(LoginViewModel.class), qualifier, b);
            }
        });
        this.emptyInputFilter = new InputFilter() { // from class: com.realsil.sdk.bbpro.y7.c
            @Override // android.text.InputFilter
            public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                return LoginActivity.emptyInputFilter$lambda$6(this.a, charSequence, i, i2, spanned, i3, i4);
            }
        };
        this.inputFilter = new InputFilter() { // from class: com.qcwireless.smart.ui.mine.login.LoginActivity$inputFilter$1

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
    public static final CharSequence emptyInputFilter$lambda$6(LoginActivity this$0, CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!Intrinsics.areEqual(charSequence, " ") && !Intrinsics.areEqual(charSequence, "")) {
            return charSequence;
        }
        ActivityLoginBinding activityLoginBinding = this$0.binding;
        if (activityLoginBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLoginBinding = null;
        }
        activityLoginBinding.j.setText(this$0.getString(R.string.qc_text_284));
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LoginViewModel getLoginViewModel() {
        return (LoginViewModel) this.loginViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isValidEmail(String email) {
        return Pattern.matches("^(\\w+([-.][A-Za-z0-9]+)*){3,18}@\\w+([-.][A-Za-z0-9]+)*\\.\\w+([-.][A-Za-z0-9]+)*$", email);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$5$lambda$2(ActivityLoginBinding this_run, CompoundButton compoundButton, boolean z) {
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

    @NotNull
    public final InputFilter getEmptyInputFilter() {
        return this.emptyInputFilter;
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityLoginBinding activityLoginBindingInflate = ActivityLoginBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityLoginBindingInflate, "inflate(...)");
        this.binding = activityLoginBindingInflate;
        if (activityLoginBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLoginBindingInflate = null;
        }
        ConstraintLayout root = activityLoginBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
    public void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        super.onMessageEvent(messageEvent);
        if (messageEvent instanceof MineActivityFinish) {
            finish();
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        String language = Locale.getDefault().getLanguage();
        XLog.i("-----" + language);
        Intrinsics.checkNotNull(language);
        ActivityLoginBinding activityLoginBinding = null;
        if (StringsKt.startsWith$default(language, "zh", false, 2, (Object) null)) {
            ActivityLoginBinding activityLoginBinding2 = this.binding;
            if (activityLoginBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityLoginBinding = activityLoginBinding2;
            }
            ViewKt.visible(activityLoginBinding.g);
            return;
        }
        ActivityLoginBinding activityLoginBinding3 = this.binding;
        if (activityLoginBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityLoginBinding = activityLoginBinding3;
        }
        ViewKt.gone(activityLoginBinding.g);
    }

    public final void setEmptyInputFilter(@NotNull InputFilter inputFilter) {
        Intrinsics.checkNotNullParameter(inputFilter, "<set-?>");
        this.emptyInputFilter = inputFilter;
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        final ActivityLoginBinding activityLoginBinding = null;
        try {
            Bundle extras = getIntent().getExtras();
            Integer numValueOf = extras != null ? Integer.valueOf(extras.getInt("loginType")) : null;
            Intrinsics.checkNotNull(numValueOf);
            this.loginType = numValueOf.intValue();
        } catch (Exception e) {
            e.printStackTrace();
        }
        ActivityLoginBinding activityLoginBinding2 = this.binding;
        if (activityLoginBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLoginBinding2 = null;
        }
        Button button = activityLoginBinding2.c;
        ActivityLoginBinding activityLoginBinding3 = this.binding;
        if (activityLoginBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLoginBinding3 = null;
        }
        TextView textView = activityLoginBinding3.k;
        ActivityLoginBinding activityLoginBinding4 = this.binding;
        if (activityLoginBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLoginBinding4 = null;
        }
        TextView textView2 = activityLoginBinding4.m;
        ActivityLoginBinding activityLoginBinding5 = this.binding;
        if (activityLoginBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLoginBinding5 = null;
        }
        TextView textView3 = activityLoginBinding5.r;
        ActivityLoginBinding activityLoginBinding6 = this.binding;
        if (activityLoginBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLoginBinding6 = null;
        }
        TextView textView4 = activityLoginBinding6.o;
        ActivityLoginBinding activityLoginBinding7 = this.binding;
        if (activityLoginBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLoginBinding7 = null;
        }
        GlobalKt.setOnClickListener(new View[]{button, textView, textView2, textView3, textView4, activityLoginBinding7.e}, new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.mine.login.LoginActivity.setupViews.1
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
                ActivityLoginBinding activityLoginBinding8 = LoginActivity.this.binding;
                ActivityLoginBinding activityLoginBinding9 = null;
                ActivityLoginBinding activityLoginBinding10 = null;
                ActivityLoginBinding activityLoginBinding11 = null;
                ActivityLoginBinding activityLoginBinding12 = null;
                String str = null;
                String str2 = null;
                ActivityLoginBinding activityLoginBinding13 = null;
                ActivityLoginBinding activityLoginBinding14 = null;
                if (activityLoginBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityLoginBinding8 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, activityLoginBinding8.c)) {
                    if (!NetWorkUtils.INSTANCE.isNetworkAvailable(LoginActivity.this)) {
                        ActivityLoginBinding activityLoginBinding15 = LoginActivity.this.binding;
                        if (activityLoginBinding15 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityLoginBinding10 = activityLoginBinding15;
                        }
                        activityLoginBinding10.j.setText(LoginActivity.this.getString(R.string.qc_text_223));
                        return;
                    }
                    final LoginActivity loginActivity = LoginActivity.this;
                    ThreadExtKt.ktxRunOnBgSingle(setOnClickListener, new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.mine.login.LoginActivity.setupViews.1.1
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
                            final LoginActivity loginActivity2 = loginActivity;
                            ThreadExtKt.ktxRunOnUi(ktxRunOnBgSingle, new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.mine.login.LoginActivity.setupViews.1.1.1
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
                                    ActivityLoginBinding activityLoginBinding16 = loginActivity2.binding;
                                    if (activityLoginBinding16 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        activityLoginBinding16 = null;
                                    }
                                    activityLoginBinding16.j.setText(loginActivity2.getString(R.string.qc_text_223));
                                }
                            });
                        }
                    });
                    ActivityLoginBinding activityLoginBinding16 = LoginActivity.this.binding;
                    if (activityLoginBinding16 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityLoginBinding16 = null;
                    }
                    ViewKt.gone(activityLoginBinding16.g);
                    ActivityLoginBinding activityLoginBinding17 = LoginActivity.this.binding;
                    if (activityLoginBinding17 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityLoginBinding17 = null;
                    }
                    Editable text = activityLoginBinding17.p.getText();
                    Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                    if (!StringsKt.contains$default((CharSequence) text, (CharSequence) "@", false, 2, (Object) null)) {
                        ActivityLoginBinding activityLoginBinding18 = LoginActivity.this.binding;
                        if (activityLoginBinding18 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityLoginBinding18 = null;
                        }
                        activityLoginBinding18.j.setText(LoginActivity.this.getString(R.string.qc_text_219));
                        ActivityLoginBinding activityLoginBinding19 = LoginActivity.this.binding;
                        if (activityLoginBinding19 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityLoginBinding11 = activityLoginBinding19;
                        }
                        activityLoginBinding11.c.setEnabled(false);
                        return;
                    }
                    LoginActivity loginActivity2 = LoginActivity.this;
                    ActivityLoginBinding activityLoginBinding20 = loginActivity2.binding;
                    if (activityLoginBinding20 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityLoginBinding20 = null;
                    }
                    if (!loginActivity2.isValidEmail(activityLoginBinding20.p.getText().toString())) {
                        ActivityLoginBinding activityLoginBinding21 = LoginActivity.this.binding;
                        if (activityLoginBinding21 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityLoginBinding21 = null;
                        }
                        activityLoginBinding21.j.setText(LoginActivity.this.getString(R.string.qc_text_219));
                        ActivityLoginBinding activityLoginBinding22 = LoginActivity.this.binding;
                        if (activityLoginBinding22 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityLoginBinding12 = activityLoginBinding22;
                        }
                        activityLoginBinding12.c.setEnabled(false);
                        return;
                    }
                    ActivityLoginBinding activityLoginBinding23 = LoginActivity.this.binding;
                    if (activityLoginBinding23 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityLoginBinding23 = null;
                    }
                    Editable text2 = activityLoginBinding23.p.getText();
                    Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
                    ActivityLoginBinding activityLoginBinding24 = LoginActivity.this.binding;
                    if (activityLoginBinding24 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityLoginBinding24 = null;
                    }
                    Editable text3 = activityLoginBinding24.p.getText();
                    Intrinsics.checkNotNullExpressionValue(text3, "getText(...)");
                    String string = text2.subSequence(0, StringsKt.indexOf$default((CharSequence) text3, "@", 0, false, 4, (Object) null)).toString();
                    if (string.length() != 0 && string.length() >= 2) {
                        ActivityLoginBinding activityLoginBinding25 = LoginActivity.this.binding;
                        if (activityLoginBinding25 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityLoginBinding25 = null;
                        }
                        if (activityLoginBinding25.p.getText().length() >= 3) {
                            ActivityLoginBinding activityLoginBinding26 = LoginActivity.this.binding;
                            if (activityLoginBinding26 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityLoginBinding26 = null;
                            }
                            activityLoginBinding26.j.setText("");
                            LoginActivity loginActivity3 = LoginActivity.this;
                            ActivityLoginBinding activityLoginBinding27 = loginActivity3.binding;
                            if (activityLoginBinding27 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityLoginBinding27 = null;
                            }
                            Editable text4 = activityLoginBinding27.p.getText();
                            Intrinsics.checkNotNullExpressionValue(text4, "getText(...)");
                            loginActivity3.email = new Regex("\\s").replace(text4, "");
                            LoginActivity loginActivity4 = LoginActivity.this;
                            ActivityLoginBinding activityLoginBinding28 = loginActivity4.binding;
                            if (activityLoginBinding28 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityLoginBinding28 = null;
                            }
                            Editable text5 = activityLoginBinding28.s.getText();
                            Intrinsics.checkNotNullExpressionValue(text5, "getText(...)");
                            loginActivity4.password = new Regex("\\s").replace(text5, "");
                            String str3 = LoginActivity.this.password;
                            if (str3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("password");
                                str3 = null;
                            }
                            if (str3.length() >= 6) {
                                String str4 = LoginActivity.this.password;
                                if (str4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("password");
                                    str4 = null;
                                }
                                if (str4.length() <= 12) {
                                    ActivityLoginBinding activityLoginBinding29 = LoginActivity.this.binding;
                                    if (activityLoginBinding29 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        activityLoginBinding29 = null;
                                    }
                                    activityLoginBinding29.j.setText("");
                                    LoginActivity.this.showLoadingDialog();
                                    UserConfig.Companion companion = UserConfig.INSTANCE;
                                    companion.getInstance().setContactId("");
                                    companion.getInstance().save();
                                    if (QCApplication.INSTANCE.getGetInstance().getPingHwServer()) {
                                        LoginViewModel loginViewModel = LoginActivity.this.getLoginViewModel();
                                        String str5 = LoginActivity.this.email;
                                        if (str5 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException(Scopes.EMAIL);
                                            str5 = null;
                                        }
                                        String str6 = LoginActivity.this.password;
                                        if (str6 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("password");
                                        } else {
                                            str = str6;
                                        }
                                        loginViewModel.login(str5, MD5UtilKt.encode(str), 2);
                                        return;
                                    }
                                    LoginViewModel loginViewModel2 = LoginActivity.this.getLoginViewModel();
                                    String str7 = LoginActivity.this.email;
                                    if (str7 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException(Scopes.EMAIL);
                                        str7 = null;
                                    }
                                    String str8 = LoginActivity.this.password;
                                    if (str8 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("password");
                                    } else {
                                        str2 = str8;
                                    }
                                    loginViewModel2.loginChina(str7, MD5UtilKt.encode(str2), 2);
                                    return;
                                }
                            }
                            ActivityLoginBinding activityLoginBinding30 = LoginActivity.this.binding;
                            if (activityLoginBinding30 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityLoginBinding30 = null;
                            }
                            activityLoginBinding30.j.setText(LoginActivity.this.getString(R.string.qc_text_220));
                            ActivityLoginBinding activityLoginBinding31 = LoginActivity.this.binding;
                            if (activityLoginBinding31 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                            } else {
                                activityLoginBinding13 = activityLoginBinding31;
                            }
                            activityLoginBinding13.c.setEnabled(false);
                            return;
                        }
                    }
                    ActivityLoginBinding activityLoginBinding32 = LoginActivity.this.binding;
                    if (activityLoginBinding32 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityLoginBinding32 = null;
                    }
                    activityLoginBinding32.j.setText(LoginActivity.this.getString(R.string.qc_text_219));
                    ActivityLoginBinding activityLoginBinding33 = LoginActivity.this.binding;
                    if (activityLoginBinding33 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityLoginBinding14 = activityLoginBinding33;
                    }
                    activityLoginBinding14.c.setEnabled(false);
                    return;
                }
                ActivityLoginBinding activityLoginBinding34 = LoginActivity.this.binding;
                if (activityLoginBinding34 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityLoginBinding34 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, activityLoginBinding34.k)) {
                    LoginActivity loginActivity5 = LoginActivity.this;
                    ArrayList<Pair> arrayList = new ArrayList();
                    Intent intent = new Intent(loginActivity5, (Class<?>) ForgetPwdActivity.class);
                    for (Pair pair : arrayList) {
                        if (pair != null) {
                            String str9 = (String) pair.getFirst();
                            Object second = pair.getSecond();
                            if (second instanceof Integer) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str9, ((Number) second).intValue()), "putExtra(...)");
                            } else if (second instanceof Byte) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str9, ((Number) second).byteValue()), "putExtra(...)");
                            } else if (second instanceof Character) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str9, ((Character) second).charValue()), "putExtra(...)");
                            } else if (second instanceof Short) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str9, ((Number) second).shortValue()), "putExtra(...)");
                            } else if (second instanceof Boolean) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str9, ((Boolean) second).booleanValue()), "putExtra(...)");
                            } else if (second instanceof Long) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str9, ((Number) second).longValue()), "putExtra(...)");
                            } else if (second instanceof Float) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str9, ((Number) second).floatValue()), "putExtra(...)");
                            } else if (second instanceof Double) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str9, ((Number) second).doubleValue()), "putExtra(...)");
                            } else if (second instanceof String) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str9, (String) second), "putExtra(...)");
                            } else if (second instanceof CharSequence) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str9, (CharSequence) second), "putExtra(...)");
                            } else if (second instanceof Parcelable) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str9, (Parcelable) second), "putExtra(...)");
                            } else if (second instanceof Object[]) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str9, (Serializable) second), "putExtra(...)");
                            } else if (second instanceof ArrayList) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str9, (Serializable) second), "putExtra(...)");
                            } else if (second instanceof Serializable) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str9, (Serializable) second), "putExtra(...)");
                            } else if (second instanceof boolean[]) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str9, (boolean[]) second), "putExtra(...)");
                            } else if (second instanceof byte[]) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str9, (byte[]) second), "putExtra(...)");
                            } else if (second instanceof short[]) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str9, (short[]) second), "putExtra(...)");
                            } else if (second instanceof char[]) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str9, (char[]) second), "putExtra(...)");
                            } else if (second instanceof int[]) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str9, (int[]) second), "putExtra(...)");
                            } else if (second instanceof long[]) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str9, (long[]) second), "putExtra(...)");
                            } else if (second instanceof float[]) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str9, (float[]) second), "putExtra(...)");
                            } else if (second instanceof double[]) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str9, (double[]) second), "putExtra(...)");
                            } else if (second instanceof Bundle) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str9, (Bundle) second), "putExtra(...)");
                            } else if (second instanceof Intent) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str9, (Parcelable) second), "putExtra(...)");
                            } else {
                                Unit unit = Unit.a;
                            }
                        }
                    }
                    loginActivity5.startActivity(intent);
                    return;
                }
                ActivityLoginBinding activityLoginBinding35 = LoginActivity.this.binding;
                if (activityLoginBinding35 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityLoginBinding35 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, activityLoginBinding35.m)) {
                    LoginActivity loginActivity6 = LoginActivity.this;
                    ArrayList<Pair> arrayList2 = new ArrayList();
                    Intent intent2 = new Intent(loginActivity6, (Class<?>) RegisterActivity.class);
                    for (Pair pair2 : arrayList2) {
                        if (pair2 != null) {
                            String str10 = (String) pair2.getFirst();
                            Object second2 = pair2.getSecond();
                            if (second2 instanceof Integer) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str10, ((Number) second2).intValue()), "putExtra(...)");
                            } else if (second2 instanceof Byte) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str10, ((Number) second2).byteValue()), "putExtra(...)");
                            } else if (second2 instanceof Character) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str10, ((Character) second2).charValue()), "putExtra(...)");
                            } else if (second2 instanceof Short) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str10, ((Number) second2).shortValue()), "putExtra(...)");
                            } else if (second2 instanceof Boolean) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str10, ((Boolean) second2).booleanValue()), "putExtra(...)");
                            } else if (second2 instanceof Long) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str10, ((Number) second2).longValue()), "putExtra(...)");
                            } else if (second2 instanceof Float) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str10, ((Number) second2).floatValue()), "putExtra(...)");
                            } else if (second2 instanceof Double) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str10, ((Number) second2).doubleValue()), "putExtra(...)");
                            } else if (second2 instanceof String) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str10, (String) second2), "putExtra(...)");
                            } else if (second2 instanceof CharSequence) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str10, (CharSequence) second2), "putExtra(...)");
                            } else if (second2 instanceof Parcelable) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str10, (Parcelable) second2), "putExtra(...)");
                            } else if (second2 instanceof Object[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str10, (Serializable) second2), "putExtra(...)");
                            } else if (second2 instanceof ArrayList) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str10, (Serializable) second2), "putExtra(...)");
                            } else if (second2 instanceof Serializable) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str10, (Serializable) second2), "putExtra(...)");
                            } else if (second2 instanceof boolean[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str10, (boolean[]) second2), "putExtra(...)");
                            } else if (second2 instanceof byte[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str10, (byte[]) second2), "putExtra(...)");
                            } else if (second2 instanceof short[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str10, (short[]) second2), "putExtra(...)");
                            } else if (second2 instanceof char[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str10, (char[]) second2), "putExtra(...)");
                            } else if (second2 instanceof int[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str10, (int[]) second2), "putExtra(...)");
                            } else if (second2 instanceof long[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str10, (long[]) second2), "putExtra(...)");
                            } else if (second2 instanceof float[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str10, (float[]) second2), "putExtra(...)");
                            } else if (second2 instanceof double[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str10, (double[]) second2), "putExtra(...)");
                            } else if (second2 instanceof Bundle) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str10, (Bundle) second2), "putExtra(...)");
                            } else if (second2 instanceof Intent) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str10, (Parcelable) second2), "putExtra(...)");
                            } else {
                                Unit unit2 = Unit.a;
                            }
                        }
                    }
                    loginActivity6.startActivity(intent2);
                    return;
                }
                ActivityLoginBinding activityLoginBinding36 = LoginActivity.this.binding;
                if (activityLoginBinding36 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityLoginBinding36 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, activityLoginBinding36.r)) {
                    Bundle bundle = new Bundle();
                    bundle.putString(ImagesContract.URL, LanguagePPMURLKt.getLanguagePPMUrl());
                    LoginActivity loginActivity7 = LoginActivity.this;
                    ArrayList<Pair> arrayList3 = new ArrayList();
                    Intent intent3 = new Intent(loginActivity7, (Class<?>) WebActivity.class);
                    intent3.setFlags(1);
                    intent3.putExtras(bundle);
                    for (Pair pair3 : arrayList3) {
                        if (pair3 != null) {
                            String str11 = (String) pair3.getFirst();
                            Object second3 = pair3.getSecond();
                            if (second3 instanceof Integer) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str11, ((Number) second3).intValue()), "putExtra(...)");
                            } else if (second3 instanceof Byte) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str11, ((Number) second3).byteValue()), "putExtra(...)");
                            } else if (second3 instanceof Character) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str11, ((Character) second3).charValue()), "putExtra(...)");
                            } else if (second3 instanceof Short) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str11, ((Number) second3).shortValue()), "putExtra(...)");
                            } else if (second3 instanceof Boolean) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str11, ((Boolean) second3).booleanValue()), "putExtra(...)");
                            } else if (second3 instanceof Long) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str11, ((Number) second3).longValue()), "putExtra(...)");
                            } else if (second3 instanceof Float) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str11, ((Number) second3).floatValue()), "putExtra(...)");
                            } else if (second3 instanceof Double) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str11, ((Number) second3).doubleValue()), "putExtra(...)");
                            } else if (second3 instanceof String) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str11, (String) second3), "putExtra(...)");
                            } else if (second3 instanceof CharSequence) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str11, (CharSequence) second3), "putExtra(...)");
                            } else if (second3 instanceof Parcelable) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str11, (Parcelable) second3), "putExtra(...)");
                            } else if (second3 instanceof Object[]) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str11, (Serializable) second3), "putExtra(...)");
                            } else if (second3 instanceof ArrayList) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str11, (Serializable) second3), "putExtra(...)");
                            } else if (second3 instanceof Serializable) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str11, (Serializable) second3), "putExtra(...)");
                            } else if (second3 instanceof boolean[]) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str11, (boolean[]) second3), "putExtra(...)");
                            } else if (second3 instanceof byte[]) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str11, (byte[]) second3), "putExtra(...)");
                            } else if (second3 instanceof short[]) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str11, (short[]) second3), "putExtra(...)");
                            } else if (second3 instanceof char[]) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str11, (char[]) second3), "putExtra(...)");
                            } else if (second3 instanceof int[]) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str11, (int[]) second3), "putExtra(...)");
                            } else if (second3 instanceof long[]) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str11, (long[]) second3), "putExtra(...)");
                            } else if (second3 instanceof float[]) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str11, (float[]) second3), "putExtra(...)");
                            } else if (second3 instanceof double[]) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str11, (double[]) second3), "putExtra(...)");
                            } else if (second3 instanceof Bundle) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str11, (Bundle) second3), "putExtra(...)");
                            } else if (second3 instanceof Intent) {
                                Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str11, (Parcelable) second3), "putExtra(...)");
                            } else {
                                Unit unit3 = Unit.a;
                            }
                        }
                    }
                    loginActivity7.startActivity(intent3);
                    return;
                }
                ActivityLoginBinding activityLoginBinding37 = LoginActivity.this.binding;
                if (activityLoginBinding37 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityLoginBinding37 = null;
                }
                if (!Intrinsics.areEqual(setOnClickListener, activityLoginBinding37.o)) {
                    ActivityLoginBinding activityLoginBinding38 = LoginActivity.this.binding;
                    if (activityLoginBinding38 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityLoginBinding9 = activityLoginBinding38;
                    }
                    if (Intrinsics.areEqual(setOnClickListener, activityLoginBinding9.e)) {
                        LoginActivity.this.finish();
                        return;
                    }
                    return;
                }
                Bundle bundle2 = new Bundle();
                LoginActivity loginActivity8 = LoginActivity.this;
                bundle2.putString(ImagesContract.URL, "https://api2.qcwxkjvip.com/use_pricavy.html");
                bundle2.putString("title", loginActivity8.getString(R.string.china_qwatch_pro_4));
                LoginActivity loginActivity9 = LoginActivity.this;
                ArrayList<Pair> arrayList4 = new ArrayList();
                Intent intent4 = new Intent(loginActivity9, (Class<?>) WebActivity.class);
                intent4.setFlags(1);
                intent4.putExtras(bundle2);
                for (Pair pair4 : arrayList4) {
                    if (pair4 != null) {
                        String str12 = (String) pair4.getFirst();
                        Object second4 = pair4.getSecond();
                        if (second4 instanceof Integer) {
                            Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str12, ((Number) second4).intValue()), "putExtra(...)");
                        } else if (second4 instanceof Byte) {
                            Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str12, ((Number) second4).byteValue()), "putExtra(...)");
                        } else if (second4 instanceof Character) {
                            Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str12, ((Character) second4).charValue()), "putExtra(...)");
                        } else if (second4 instanceof Short) {
                            Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str12, ((Number) second4).shortValue()), "putExtra(...)");
                        } else if (second4 instanceof Boolean) {
                            Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str12, ((Boolean) second4).booleanValue()), "putExtra(...)");
                        } else if (second4 instanceof Long) {
                            Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str12, ((Number) second4).longValue()), "putExtra(...)");
                        } else if (second4 instanceof Float) {
                            Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str12, ((Number) second4).floatValue()), "putExtra(...)");
                        } else if (second4 instanceof Double) {
                            Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str12, ((Number) second4).doubleValue()), "putExtra(...)");
                        } else if (second4 instanceof String) {
                            Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str12, (String) second4), "putExtra(...)");
                        } else if (second4 instanceof CharSequence) {
                            Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str12, (CharSequence) second4), "putExtra(...)");
                        } else if (second4 instanceof Parcelable) {
                            Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str12, (Parcelable) second4), "putExtra(...)");
                        } else if (second4 instanceof Object[]) {
                            Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str12, (Serializable) second4), "putExtra(...)");
                        } else if (second4 instanceof ArrayList) {
                            Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str12, (Serializable) second4), "putExtra(...)");
                        } else if (second4 instanceof Serializable) {
                            Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str12, (Serializable) second4), "putExtra(...)");
                        } else if (second4 instanceof boolean[]) {
                            Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str12, (boolean[]) second4), "putExtra(...)");
                        } else if (second4 instanceof byte[]) {
                            Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str12, (byte[]) second4), "putExtra(...)");
                        } else if (second4 instanceof short[]) {
                            Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str12, (short[]) second4), "putExtra(...)");
                        } else if (second4 instanceof char[]) {
                            Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str12, (char[]) second4), "putExtra(...)");
                        } else if (second4 instanceof int[]) {
                            Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str12, (int[]) second4), "putExtra(...)");
                        } else if (second4 instanceof long[]) {
                            Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str12, (long[]) second4), "putExtra(...)");
                        } else if (second4 instanceof float[]) {
                            Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str12, (float[]) second4), "putExtra(...)");
                        } else if (second4 instanceof double[]) {
                            Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str12, (double[]) second4), "putExtra(...)");
                        } else if (second4 instanceof Bundle) {
                            Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str12, (Bundle) second4), "putExtra(...)");
                        } else if (second4 instanceof Intent) {
                            Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str12, (Parcelable) second4), "putExtra(...)");
                        } else {
                            Unit unit4 = Unit.a;
                        }
                    }
                }
                loginActivity9.startActivity(intent4);
            }
        });
        LiveData<NetState<UserLoginResp>> loginUI = getLoginViewModel().getLoginUI();
        final Function1<NetState<UserLoginResp>, Unit> function1 = new Function1<NetState<UserLoginResp>, Unit>() { // from class: com.qcwireless.smart.ui.mine.login.LoginActivity$setupViews$2$1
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
                    if (retCode == 50003) {
                        ActivityLoginBinding activityLoginBinding8 = this.this$0.binding;
                        if (activityLoginBinding8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityLoginBinding8 = null;
                        }
                        activityLoginBinding8.j.setText(this.this$0.getString(R.string.qc_text_222));
                        String string = this.this$0.getString(R.string.qc_text_222);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        GlobalKt.showToast$default(string, 0, 1, null);
                        return;
                    }
                    if (retCode != 50012) {
                        GlobalKt.showToast$default(this.this$0.getString(R.string.qc_text_288) + ":" + netState.getRetCode(), 0, 1, null);
                        return;
                    }
                    ActivityLoginBinding activityLoginBinding9 = this.this$0.binding;
                    if (activityLoginBinding9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityLoginBinding9 = null;
                    }
                    activityLoginBinding9.j.setText(this.this$0.getString(R.string.qc_text_272));
                    String string2 = this.this$0.getString(R.string.qc_text_272);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    GlobalKt.showToast$default(string2, 0, 1, null);
                    return;
                }
                UserConfig.Companion companion = UserConfig.INSTANCE;
                companion.getInstance().setUserToLoginFirst(true);
                companion.getInstance().setLoginStatus(true);
                companion.getInstance().save();
                XLog.i("FireBase login uid->" + companion.getInstance().getUid());
                EventBus.getDefault().post(new ChangeAccountUpCidEvent(false, null, 3, null));
                EventBus.getDefault().post(new LoginSuccessEvent(this.this$0.loginType));
                EventBus.getDefault().post(new RefreshEvent(MineFragment.class));
                LoginActivity loginActivity = this.this$0;
                ArrayList<Pair> arrayList = new ArrayList();
                Intent intent = new Intent(loginActivity, (Class<?>) MainActivity.class);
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
                loginActivity.startActivity(intent);
                this.this$0.finish();
            }
        };
        loginUI.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.y7.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LoginActivity.setupViews$lambda$1$lambda$0(function1, obj);
            }
        });
        ActivityLoginBinding activityLoginBinding8 = this.binding;
        if (activityLoginBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityLoginBinding = activityLoginBinding8;
        }
        activityLoginBinding.d.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.realsil.sdk.bbpro.y7.b
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                LoginActivity.setupViews$lambda$5$lambda$2(activityLoginBinding, compoundButton, z);
            }
        });
        UserConfig.Companion companion = UserConfig.INSTANCE;
        if (companion.getInstance().getUserEmail().length() > 0) {
            activityLoginBinding.p.setText(companion.getInstance().getUserEmail());
        }
        activityLoginBinding.p.setFilters(new InputFilter[]{this.inputFilter, this.emptyInputFilter, new InputFilter.LengthFilter(60)});
        activityLoginBinding.s.setFilters(new InputFilter[]{this.inputFilter, this.emptyInputFilter, new InputFilter.LengthFilter(60)});
        EditText userEmail = activityLoginBinding.p;
        Intrinsics.checkNotNullExpressionValue(userEmail, "userEmail");
        userEmail.addTextChangedListener(new TextWatcher() { // from class: com.qcwireless.smart.ui.mine.login.LoginActivity$setupViews$lambda$5$$inlined$doAfterTextChanged$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable s) {
                activityLoginBinding.p.requestFocus();
                Editable text = activityLoginBinding.p.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                boolean z = false;
                if (!StringsKt.contains$default((CharSequence) text, (CharSequence) "@", false, 2, (Object) null)) {
                    activityLoginBinding.j.setText(this.getString(R.string.qc_text_219));
                    activityLoginBinding.c.setEnabled(false);
                    return;
                }
                activityLoginBinding.c.setEnabled(true);
                activityLoginBinding.j.setText("");
                Editable text2 = activityLoginBinding.p.getText();
                Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
                Editable text3 = activityLoginBinding.p.getText();
                Intrinsics.checkNotNullExpressionValue(text3, "getText(...)");
                if (text2.subSequence(0, StringsKt.indexOf$default((CharSequence) text3, "@", 0, false, 4, (Object) null)).toString().length() == 0) {
                    activityLoginBinding.j.setText(this.getString(R.string.qc_text_219));
                    activityLoginBinding.c.setEnabled(false);
                    return;
                }
                activityLoginBinding.c.setEnabled(true);
                activityLoginBinding.j.setText("");
                ActivityLoginBinding activityLoginBinding9 = activityLoginBinding;
                Button button2 = activityLoginBinding9.c;
                Editable text4 = activityLoginBinding9.s.getText();
                Intrinsics.checkNotNullExpressionValue(text4, "getText(...)");
                if (text4.length() != 0) {
                    Editable text5 = activityLoginBinding.p.getText();
                    Intrinsics.checkNotNullExpressionValue(text5, "getText(...)");
                    if (text5.length() != 0) {
                        z = true;
                    }
                }
                button2.setEnabled(z);
                LoginActivity loginActivity = this;
                Editable text6 = activityLoginBinding.p.getText();
                Intrinsics.checkNotNullExpressionValue(text6, "getText(...)");
                loginActivity.email = new Regex("\\s").replace(text6, "");
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence text, int start, int before, int count) {
            }
        });
        EditText userPwd = activityLoginBinding.s;
        Intrinsics.checkNotNullExpressionValue(userPwd, "userPwd");
        userPwd.addTextChangedListener(new TextWatcher() { // from class: com.qcwireless.smart.ui.mine.login.LoginActivity$setupViews$lambda$5$$inlined$doAfterTextChanged$2
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable s) {
                activityLoginBinding.s.requestFocus();
                LoginActivity loginActivity = this;
                Editable text = activityLoginBinding.s.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                loginActivity.password = new Regex("\\s").replace(text, "");
                String str = this.password;
                String str2 = null;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("password");
                    str = null;
                }
                boolean z = false;
                if (str.length() >= 6) {
                    String str3 = this.password;
                    if (str3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("password");
                        str3 = null;
                    }
                    if (str3.length() <= 12) {
                        activityLoginBinding.c.setEnabled(true);
                        activityLoginBinding.j.setText("");
                        Button button2 = activityLoginBinding.c;
                        String str4 = this.password;
                        if (str4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("password");
                        } else {
                            str2 = str4;
                        }
                        if (str2.length() != 0) {
                            Editable text2 = activityLoginBinding.p.getText();
                            Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
                            if (text2.length() != 0) {
                                z = true;
                            }
                        }
                        button2.setEnabled(z);
                        return;
                    }
                }
                activityLoginBinding.j.setText(this.getString(R.string.qc_text_220));
                activityLoginBinding.c.setEnabled(false);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence text, int start, int before, int count) {
            }
        });
    }
}
