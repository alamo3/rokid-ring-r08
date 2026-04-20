package com.qcwireless.smart.ui.friends;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.messaging.Constants;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.utils.MoshiUtils;
import com.qcwireless.smart.base.utils.TypeToken;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityMemorialDetailBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.friends.MemorialDetailActivity;
import com.qcwireless.smart.ui.friends.model.MemorialModel;
import com.qcwireless.smart.ui.friends.util.FriendUtilKt;
import com.qcwireless.smart.ui.friends.vm.LoverSpaceVM;
import com.squareup.moshi.JsonAdapter;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 (2\u00020\u0001:\u0001(B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\"\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0015J\u0012\u0010#\u001a\u00020\u001e2\b\u0010$\u001a\u0004\u0018\u00010%H\u0015J\b\u0010&\u001a\u00020\u001eH\u0014J\u0006\u0010'\u001a\u00020\u001eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\tR\u0012\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0015\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/qcwireless/smart/ui/friends/MemorialDetailActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "()V", "binding", "Lcom/qcwireless/smart/databinding/ActivityMemorialDetailBinding;", "coupleUid", "", "eventId", "", "Ljava/lang/Integer;", "loverUid", "", "Ljava/lang/Long;", "mModel", "Lcom/qcwireless/smart/ui/friends/model/MemorialModel;", "mViewModel", "Lcom/qcwireless/smart/ui/friends/vm/LoverSpaceVM;", "getMViewModel", "()Lcom/qcwireless/smart/ui/friends/vm/LoverSpaceVM;", "mViewModel$delegate", "Lkotlin/Lazy;", "pageJson", "getPageJson", "()Ljava/lang/String;", "setPageJson", "(Ljava/lang/String;)V", "startTimeStamp", "isFullScreen", "", "onActivityResult", "", "requestCode", "resultCode", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Landroid/content/Intent;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "setupViews", "updateUI", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMemorialDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MemorialDetailActivity.kt\ncom/qcwireless/smart/ui/friends/MemorialDetailActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n+ 4 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n+ 5 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,119:1\n54#2,3:120\n99#3:123\n99#3:126\n33#4:124\n85#4:125\n33#4:127\n85#4:128\n54#5,9:129\n63#5,2:139\n86#5,38:141\n65#5:179\n1#6:138\n*S KotlinDebug\n*F\n+ 1 MemorialDetailActivity.kt\ncom/qcwireless/smart/ui/friends/MemorialDetailActivity\n*L\n31#1:120,3\n60#1:123\n101#1:126\n60#1:124\n60#1:125\n101#1:127\n101#1:128\n65#1:129,9\n65#1:139,2\n65#1:141,38\n65#1:179\n65#1:138\n*E\n"})
public final class MemorialDetailActivity extends BaseActivity {

    @NotNull
    public static final String COUPLE_UID = "couple_uid";

    @NotNull
    public static final String DATA_JSON = "data_json";

    @NotNull
    public static final String LOVER_UID = "lover_uid";
    public static final int REQUEST_CODE_EDIT_MEMORIAL = 1001;
    private ActivityMemorialDetailBinding binding;

    @NotNull
    private String coupleUid;

    @Nullable
    private Integer eventId;

    @Nullable
    private Long loverUid;

    @Nullable
    private MemorialModel mModel;

    /* JADX INFO: renamed from: mViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mViewModel;

    @NotNull
    private String pageJson;
    private long startTimeStamp;

    public MemorialDetailActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.mViewModel = LazyKt.lazy(new Function0<LoverSpaceVM>() { // from class: com.qcwireless.smart.ui.friends.MemorialDetailActivity$special$$inlined$viewModel$default$1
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
        this.pageJson = "";
    }

    private final LoverSpaceVM getMViewModel() {
        return (LoverSpaceVM) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(MemorialDetailActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Pair pair = new Pair("data_json", this$0.pageJson);
        Pair pair2 = new Pair("couple_uid", this$0.coupleUid);
        Long l = this$0.loverUid;
        List listListOf = CollectionsKt.listOf((Object[]) new Pair[]{pair, pair2, new Pair("lover_uid", Long.valueOf(l != null ? l.longValue() : 0L))});
        ArrayList<Pair> arrayList = new ArrayList();
        if (listListOf != null) {
            arrayList.addAll(listListOf);
        }
        Intent intent = new Intent(this$0, (Class<?>) AddMemorialActivity.class);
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
        this$0.startActivityForResult(intent, 1001);
    }

    @NotNull
    public final String getPageJson() {
        return this.pageJson;
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
    public boolean isFullScreen() {
        return false;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    @SuppressLint({"SetTextI18n"})
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1001 && resultCode == -1) {
            String stringExtra = data != null ? data.getStringExtra("data_json") : null;
            if (stringExtra == null || stringExtra.length() <= 0) {
                finish();
                return;
            }
            this.pageJson = stringExtra;
            JsonAdapter jsonAdapterAdapter = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<MemorialModel>() { // from class: com.qcwireless.smart.ui.friends.MemorialDetailActivity$onActivityResult$$inlined$fromJson$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
            this.mModel = (MemorialModel) jsonAdapterAdapter.fromJson(stringExtra);
            updateUI();
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @SuppressLint({"SetTextI18n"})
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityMemorialDetailBinding activityMemorialDetailBindingInflate = ActivityMemorialDetailBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityMemorialDetailBindingInflate, "inflate(...)");
        this.binding = activityMemorialDetailBindingInflate;
        ActivityMemorialDetailBinding activityMemorialDetailBinding = null;
        if (activityMemorialDetailBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMemorialDetailBindingInflate = null;
        }
        ConstraintLayout root = activityMemorialDetailBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
        String stringExtra = getIntent().getStringExtra("data_json");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.pageJson = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("couple_uid");
        this.coupleUid = stringExtra2 != null ? stringExtra2 : "";
        this.loverUid = Long.valueOf(getIntent().getLongExtra("lover_uid", 0L));
        String str = this.pageJson;
        JsonAdapter jsonAdapterAdapter = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<MemorialModel>() { // from class: com.qcwireless.smart.ui.friends.MemorialDetailActivity$onCreate$$inlined$fromJson$1
        }.getType());
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
        this.mModel = (MemorialModel) jsonAdapterAdapter.fromJson(str);
        ActivityMemorialDetailBinding activityMemorialDetailBinding2 = this.binding;
        if (activityMemorialDetailBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMemorialDetailBinding2 = null;
        }
        ViewKt.visible(activityMemorialDetailBinding2.c.g);
        ActivityMemorialDetailBinding activityMemorialDetailBinding3 = this.binding;
        if (activityMemorialDetailBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMemorialDetailBinding3 = null;
        }
        activityMemorialDetailBinding3.c.g.setText(getString(R.string.lover_text_23));
        ActivityMemorialDetailBinding activityMemorialDetailBinding4 = this.binding;
        if (activityMemorialDetailBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityMemorialDetailBinding = activityMemorialDetailBinding4;
        }
        activityMemorialDetailBinding.c.g.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.f6.z2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MemorialDetailActivity.onCreate$lambda$0(this.a, view);
            }
        });
        updateUI();
    }

    public final void setPageJson(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.pageJson = str;
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        ActivityMemorialDetailBinding activityMemorialDetailBinding = this.binding;
        if (activityMemorialDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMemorialDetailBinding = null;
        }
        activityMemorialDetailBinding.c.h.setText("");
    }

    public final void updateUI() {
        ActivityMemorialDetailBinding activityMemorialDetailBinding = this.binding;
        ActivityMemorialDetailBinding activityMemorialDetailBinding2 = null;
        if (activityMemorialDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMemorialDetailBinding = null;
        }
        TextView textView = activityMemorialDetailBinding.d;
        MemorialModel memorialModel = this.mModel;
        textView.setText(memorialModel != null ? memorialModel.getEventData() : null);
        MemorialModel memorialModel2 = this.mModel;
        this.startTimeStamp = memorialModel2 != null ? memorialModel2.getEventDate() : 0L;
        MemorialModel memorialModel3 = this.mModel;
        this.eventId = memorialModel3 != null ? memorialModel3.getEventId() : null;
        ActivityMemorialDetailBinding activityMemorialDetailBinding3 = this.binding;
        if (activityMemorialDetailBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMemorialDetailBinding3 = null;
        }
        activityMemorialDetailBinding3.e.setText(String.valueOf(FriendUtilKt.getDaysDifference(this.startTimeStamp)));
        ActivityMemorialDetailBinding activityMemorialDetailBinding4 = this.binding;
        if (activityMemorialDetailBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityMemorialDetailBinding2 = activityMemorialDetailBinding4;
        }
        TextView textView2 = activityMemorialDetailBinding2.f;
        String string = getString(R.string.friends_text_49);
        MemorialModel memorialModel4 = this.mModel;
        textView2.setText(string + new DateUtil(memorialModel4 != null ? memorialModel4.getEventDate() : 0L, false).getY_M_D());
    }
}
