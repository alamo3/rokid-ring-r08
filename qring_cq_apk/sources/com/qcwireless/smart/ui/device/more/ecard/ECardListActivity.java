package com.qcwireless.smart.ui.device.more.ecard;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.google.firebase.messaging.Constants;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.databinding.ActivityEcardListBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.device.more.ecard.ECardListActivity;
import com.qcwireless.smart.ui.device.more.ecard.adapter.ECardSoftwareAdapter;
import com.qcwireless.smart.ui.device.more.ecard.bean.SoftwareCard;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\n\u0010\u0003R\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/qcwireless/smart/ui/device/more/ecard/ECardListActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "initData", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "Lcom/qcwireless/smart/databinding/ActivityEcardListBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityEcardListBinding;", "binding", "", "Lcom/qcwireless/smart/ui/device/more/ecard/bean/SoftwareCard;", "b", "Ljava/util/List;", "getData", "()Ljava/util/List;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Lcom/qcwireless/smart/ui/device/more/ecard/adapter/ECardSoftwareAdapter;", "c", "Lcom/qcwireless/smart/ui/device/more/ecard/adapter/ECardSoftwareAdapter;", "adapter", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nECardListActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ECardListActivity.kt\ncom/qcwireless/smart/ui/device/more/ecard/ECardListActivity\n+ 2 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,89:1\n16#2,9:90\n25#2,2:100\n86#2,38:102\n27#2:140\n1#3:99\n*S KotlinDebug\n*F\n+ 1 ECardListActivity.kt\ncom/qcwireless/smart/ui/device/more/ecard/ECardListActivity\n*L\n38#1:90,9\n38#1:100,2\n38#1:102,38\n38#1:140\n38#1:99\n*E\n"})
public final class ECardListActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityEcardListBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final List data = new ArrayList();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public ECardSoftwareAdapter adapter;

    private final void initData() {
        this.data.clear();
        if (UserConfig.INSTANCE.getInstance().getWechatSupport()) {
            List list = this.data;
            String string = getString(R.string.qc_text_434);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Drawable drawable = ContextCompat.getDrawable(this, R.mipmap.wechat);
            Intrinsics.checkNotNull(drawable);
            list.add(new SoftwareCard(0, string, drawable));
            List list2 = this.data;
            String string2 = getString(R.string.qc_text_433);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            Drawable drawable2 = ContextCompat.getDrawable(this, R.mipmap.qq);
            Intrinsics.checkNotNull(drawable2);
            list2.add(new SoftwareCard(1, string2, drawable2));
        }
        List list3 = this.data;
        String string3 = getString(R.string.qc_text_421);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        Drawable drawable3 = ContextCompat.getDrawable(this, R.mipmap.facebook);
        Intrinsics.checkNotNull(drawable3);
        list3.add(new SoftwareCard(2, string3, drawable3));
        List list4 = this.data;
        String string4 = getString(R.string.qc_text_419);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        Drawable drawable4 = ContextCompat.getDrawable(this, R.mipmap.whatsap);
        Intrinsics.checkNotNull(drawable4);
        list4.add(new SoftwareCard(4, string4, drawable4));
        List list5 = this.data;
        String string5 = getString(R.string.qc_text_424);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        Drawable drawable5 = ContextCompat.getDrawable(this, R.mipmap.twitter);
        Intrinsics.checkNotNull(drawable5);
        list5.add(new SoftwareCard(3, string5, drawable5));
        List list6 = this.data;
        String string6 = getString(R.string.qc_text_422);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        Drawable drawable6 = ContextCompat.getDrawable(this, R.mipmap.instagram);
        Intrinsics.checkNotNull(drawable6);
        list6.add(new SoftwareCard(5, string6, drawable6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$2(ECardListActivity this$0, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(view, "<anonymous parameter 1>");
        Bundle bundle = new Bundle();
        bundle.putInt("type", ((SoftwareCard) this$0.data.get(i)).getType());
        bundle.putString("name", ((SoftwareCard) this$0.data.get(i)).getName());
        ArrayList<Pair> arrayList = new ArrayList();
        Intent intent = new Intent(this$0, (Class<?>) CardActivity.class);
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
        this$0.startActivity(intent);
    }

    @NotNull
    public final List<SoftwareCard> getData() {
        return this.data;
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityEcardListBinding activityEcardListBindingInflate = ActivityEcardListBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityEcardListBindingInflate, "inflate(...)");
        this.binding = activityEcardListBindingInflate;
        if (activityEcardListBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEcardListBindingInflate = null;
        }
        ConstraintLayout root = activityEcardListBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        initData();
        this.adapter = new ECardSoftwareAdapter(this, this.data);
        ActivityEcardListBinding activityEcardListBinding = this.binding;
        ECardSoftwareAdapter eCardSoftwareAdapter = null;
        if (activityEcardListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEcardListBinding = null;
        }
        ActivityEcardListBinding activityEcardListBinding2 = this.binding;
        if (activityEcardListBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEcardListBinding2 = null;
        }
        activityEcardListBinding2.c.h.setText(getString(R.string.qc_text_4496));
        activityEcardListBinding.b.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView = activityEcardListBinding.b;
        ECardSoftwareAdapter eCardSoftwareAdapter2 = this.adapter;
        if (eCardSoftwareAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            eCardSoftwareAdapter2 = null;
        }
        recyclerView.setAdapter(eCardSoftwareAdapter2);
        ECardSoftwareAdapter eCardSoftwareAdapter3 = this.adapter;
        if (eCardSoftwareAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            eCardSoftwareAdapter = eCardSoftwareAdapter3;
        }
        eCardSoftwareAdapter.setOnItemClickListener(new OnItemClickListener() { // from class: com.realsil.sdk.bbpro.s5.b
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                ECardListActivity.setupViews$lambda$2(this.a, baseQuickAdapter, view, i);
            }
        });
    }
}
