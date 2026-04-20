package com.qcwireless.smart.ui.friends;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.ActivityCompat;
import androidx.core.app.ActivityOptionsCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.google.android.gms.common.Scopes;
import com.google.firebase.messaging.Constants;
import com.king.camera.scan.CameraScan;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.ActivityHelper;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityLoverInviterBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.util.NetWorkUtils;
import com.qcwireless.smart.ui.base.util.StringUtilsKt;
import com.qcwireless.smart.ui.friends.InviterUserActivity;
import com.qcwireless.smart.ui.friends.ext.ViewExtKt;
import com.qcwireless.smart.ui.friends.vm.LoverInviteVM;
import java.io.Serializable;
import java.util.ArrayList;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 '2\u00020\u0001:\u0001'B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0002J\u0010\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0006H\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0014H\u0002J\"\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0014J\u0012\u0010\u001f\u001a\u00020\u00142\b\u0010 \u001a\u0004\u0018\u00010!H\u0014J\u0016\u0010\"\u001a\u00020\u00142\f\u0010#\u001a\b\u0012\u0002\b\u0003\u0018\u00010$H\u0002J\b\u0010%\u001a\u00020\u0014H\u0014J\b\u0010&\u001a\u00020\u0014H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010¨\u0006("}, d2 = {"Lcom/qcwireless/smart/ui/friends/InviterUserActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "()V", "binding", "Lcom/qcwireless/smart/databinding/ActivityLoverInviterBinding;", Scopes.EMAIL, "", "getEmail", "()Ljava/lang/String;", "setEmail", "(Ljava/lang/String;)V", "mInviteType", "", "mViewModel", "Lcom/qcwireless/smart/ui/friends/vm/LoverInviteVM;", "getMViewModel", "()Lcom/qcwireless/smart/ui/friends/vm/LoverInviteVM;", "mViewModel$delegate", "Lkotlin/Lazy;", "doInvite", "", "doScanInvite", "account", "isFullScreen", "", "observer", "onActivityResult", "requestCode", "resultCode", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Landroid/content/Intent;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "realScan", "cls", "Ljava/lang/Class;", "setupViews", "startScan", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInviterUserActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InviterUserActivity.kt\ncom/qcwireless/smart/ui/friends/InviterUserActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 TextView.kt\nandroidx/core/widget/TextViewKt\n*L\n1#1,197:1\n54#2,3:198\n58#3,23:201\n93#3,3:224\n*S KotlinDebug\n*F\n+ 1 InviterUserActivity.kt\ncom/qcwireless/smart/ui/friends/InviterUserActivity\n*L\n27#1:198,3\n65#1:201,23\n65#1:224,3\n*E\n"})
public final class InviterUserActivity extends BaseActivity {

    @NotNull
    public static final String INVITE_TYPE = "invite_type";
    public static final int INVITE_TYPE_FRIENDS = 1;
    public static final int INVITE_TYPE_LOVER = 0;
    public static final int REQUEST_CODE_SCAN = 1;
    private ActivityLoverInviterBinding binding;

    @NotNull
    private String email;
    private int mInviteType;

    /* JADX INFO: renamed from: mViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mViewModel;

    public InviterUserActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.mViewModel = LazyKt.lazy(new Function0<LoverInviteVM>() { // from class: com.qcwireless.smart.ui.friends.InviterUserActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.friends.vm.LoverInviteVM] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final LoverInviteVM invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(LoverInviteVM.class), qualifier, b);
            }
        });
        this.email = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void doInvite() {
        ActivityLoverInviterBinding activityLoverInviterBinding = this.binding;
        if (activityLoverInviterBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLoverInviterBinding = null;
        }
        String string = activityLoverInviterBinding.b.getText().toString();
        this.email = string;
        if (string.length() == 0) {
            String string2 = getString(R.string.friends_text_17);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            GlobalKt.showToast$default(string2, 0, 1, null);
        } else if (Intrinsics.areEqual(this.email, UserConfig.INSTANCE.getInstance().getUserEmail())) {
            String string3 = getString(R.string.friends_text_71);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            GlobalKt.showToast$default(string3, 0, 1, null);
        } else if (!StringUtilsKt.isEmail(this.email)) {
            String string4 = getString(R.string.qc_text_219);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            GlobalKt.showToast$default(string4, 0, 1, null);
        } else if (this.mInviteType == 0) {
            getMViewModel().inviteLover(this.email);
        } else {
            getMViewModel().inviteFriend(this.email);
        }
    }

    private final void doScanInvite(String account) {
        this.email = account;
        if (Intrinsics.areEqual(account, UserConfig.INSTANCE.getInstance().getUserEmail())) {
            String string = getString(R.string.friends_text_71);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
        } else if (this.mInviteType == 0) {
            getMViewModel().inviteLover(account);
        } else {
            getMViewModel().inviteFriend(account);
        }
    }

    private final LoverInviteVM getMViewModel() {
        return (LoverInviteVM) this.mViewModel.getValue();
    }

    private final void observer() {
        MutableLiveData<Integer> inviteSuccessLD = getMViewModel().getInviteSuccessLD();
        final Function1<Integer, Unit> function1 = new Function1<Integer, Unit>() { // from class: com.qcwireless.smart.ui.friends.InviterUserActivity$observer$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke2(num);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer num) {
                this.this$0.dismissLoadingDialog();
                if (num == null || num.intValue() != 0) {
                    if ((num != null && num.intValue() == 50012) || (num != null && num.intValue() == 70002)) {
                        String string = this.this$0.getString(R.string.qc_text_272);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        GlobalKt.showToast$default(string, 0, 1, null);
                        return;
                    }
                    if (num != null && num.intValue() == 70004) {
                        String string2 = this.this$0.getString(R.string.lover_text_25);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        GlobalKt.showToast$default(string2, 0, 1, null);
                        return;
                    }
                    if (num != null && num.intValue() == 70001) {
                        String string3 = this.this$0.getString(R.string.lover_text_26);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        GlobalKt.showToast$default(string3, 0, 1, null);
                        return;
                    }
                    if (num != null && num.intValue() == 10404) {
                        String string4 = this.this$0.getString(R.string.qc_req_no_data);
                        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                        GlobalKt.showToast$default(string4, 0, 1, null);
                        return;
                    }
                    if (num != null && num.intValue() == 70005) {
                        String string5 = this.this$0.getString(R.string.qc_req_yet_await);
                        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                        GlobalKt.showToast$default(string5, 0, 1, null);
                        return;
                    } else if (num != null && num.intValue() == 70007) {
                        String string6 = this.this$0.getString(R.string.lover_text_41);
                        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                        GlobalKt.showToast$default(string6, 0, 1, null);
                        return;
                    } else {
                        String string7 = this.this$0.getString(R.string.lover_text_27);
                        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                        GlobalKt.showToast$default(string7, 0, 1, null);
                        return;
                    }
                }
                InviterUserActivity inviterUserActivity = this.this$0;
                List listListOf = CollectionsKt.listOf((Object[]) new Pair[]{new Pair(LoverInviterResultActivity.INVITE_ACCOUNT, inviterUserActivity.getEmail()), new Pair("invite_type", Integer.valueOf(this.this$0.mInviteType))});
                ArrayList<Pair> arrayList = new ArrayList();
                if (listListOf != null) {
                    arrayList.addAll(listListOf);
                }
                Intent intent = new Intent(inviterUserActivity, (Class<?>) LoverInviterResultActivity.class);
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
                inviterUserActivity.startActivity(intent);
                ActivityHelper.a.finish(FriendsInviteListActivity.class);
                this.this$0.finish();
            }
        };
        inviteSuccessLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.f6.j1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                InviterUserActivity.observer$lambda$5$lambda$4(function1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$5$lambda$4(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void realScan(Class<?> cls) {
        ActivityOptionsCompat activityOptionsCompatMakeCustomAnimation = ActivityOptionsCompat.makeCustomAnimation(this, R.anim.scan_in, R.anim.out);
        Intrinsics.checkNotNullExpressionValue(activityOptionsCompatMakeCustomAnimation, "makeCustomAnimation(...)");
        ActivityCompat.startActivityForResult(this, new Intent(this, cls), 1, activityOptionsCompatMakeCustomAnimation.toBundle());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1$lambda$0(InviterUserActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.startScan();
    }

    private final void startScan() {
        realScan(QRCodeScanActivity.class);
    }

    @NotNull
    public final String getEmail() {
        return this.email;
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
    public boolean isFullScreen() {
        return false;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1 && data != null && requestCode == 1) {
            String scanResult = CameraScan.parseScanResult(data);
            if (scanResult != null && scanResult.length() != 0) {
                doScanInvite(scanResult);
                return;
            }
            String string = getString(R.string.lover_text_37);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityLoverInviterBinding activityLoverInviterBindingInflate = ActivityLoverInviterBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityLoverInviterBindingInflate, "inflate(...)");
        this.binding = activityLoverInviterBindingInflate;
        this.mInviteType = getIntent().getIntExtra("invite_type", 0);
        ActivityLoverInviterBinding activityLoverInviterBinding = this.binding;
        if (activityLoverInviterBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLoverInviterBinding = null;
        }
        ConstraintLayout root = activityLoverInviterBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    public final void setEmail(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.email = str;
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        final ActivityLoverInviterBinding activityLoverInviterBinding = null;
        if (this.mInviteType == 0) {
            ActivityLoverInviterBinding activityLoverInviterBinding2 = this.binding;
            if (activityLoverInviterBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLoverInviterBinding2 = null;
            }
            activityLoverInviterBinding2.c.h.setText(getString(R.string.friends_text_15));
        } else {
            ActivityLoverInviterBinding activityLoverInviterBinding3 = this.binding;
            if (activityLoverInviterBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLoverInviterBinding3 = null;
            }
            activityLoverInviterBinding3.c.h.setText(getString(R.string.friends_text_32));
        }
        ActivityLoverInviterBinding activityLoverInviterBinding4 = this.binding;
        if (activityLoverInviterBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLoverInviterBinding4 = null;
        }
        ImageView imageView = activityLoverInviterBinding4.c.f;
        ViewKt.visible(imageView);
        imageView.setImageResource(R.mipmap.ic_scan_qr_code);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.f6.i1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InviterUserActivity.setupViews$lambda$1$lambda$0(this.a, view);
            }
        });
        observer();
        ActivityLoverInviterBinding activityLoverInviterBinding5 = this.binding;
        if (activityLoverInviterBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityLoverInviterBinding = activityLoverInviterBinding5;
        }
        EditText etContactEmail = activityLoverInviterBinding.b;
        Intrinsics.checkNotNullExpressionValue(etContactEmail, "etContactEmail");
        etContactEmail.addTextChangedListener(new TextWatcher() { // from class: com.qcwireless.smart.ui.friends.InviterUserActivity$setupViews$lambda$3$$inlined$doAfterTextChanged$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable s) {
                ActivityLoverInviterBinding activityLoverInviterBinding6 = activityLoverInviterBinding;
                TextView textView = activityLoverInviterBinding6.d;
                Editable text = activityLoverInviterBinding6.b.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                textView.setEnabled(text.length() > 0);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence text, int start, int before, int count) {
            }
        });
        TextView tvInvite = activityLoverInviterBinding.d;
        Intrinsics.checkNotNullExpressionValue(tvInvite, "tvInvite");
        ViewExtKt.setSingleClickListener(tvInvite, 2000L, new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.friends.InviterUserActivity$setupViews$2$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                invoke2(view);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull View it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (NetWorkUtils.INSTANCE.isNetworkAvailable(this.this$0)) {
                    this.this$0.doInvite();
                    return;
                }
                String string = this.this$0.getString(R.string.qc_text_223);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                GlobalKt.showToast$default(string, 0, 1, null);
            }
        });
    }
}
