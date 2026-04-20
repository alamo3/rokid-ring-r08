package com.qcwireless.smart.ui.device.more.ecard;

import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.messaging.Constants;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.databinding.ActivityEcardGuideBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.util.NetWorkUtils;
import com.qcwireless.smart.ui.device.more.ecard.adapter.ECardGuideAdapter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000e\u0010\u0003R\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001c\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u00188\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/qcwireless/smart/ui/device/more/ecard/ECardGuideActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "", "type", "initData", "(I)V", "onResume", "Lcom/qcwireless/smart/databinding/ActivityEcardGuideBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityEcardGuideBinding;", "binding", "Lcom/qcwireless/smart/ui/device/more/ecard/adapter/ECardGuideAdapter;", "b", "Lcom/qcwireless/smart/ui/device/more/ecard/adapter/ECardGuideAdapter;", "adapter", "", "", "c", "Ljava/util/List;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "d", "Ljava/lang/String;", "baseUrl", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ECardGuideActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityEcardGuideBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public ECardGuideAdapter adapter;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public List data = new ArrayList();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String baseUrl = "https://qcwx.oss-us-west-1.aliyuncs.com/qrcode/";

    public final void initData(int type) {
        this.data.clear();
        String language = Locale.getDefault().getLanguage();
        ECardGuideAdapter eCardGuideAdapter = null;
        if (type == 0) {
            Intrinsics.checkNotNull(language);
            if (StringsKt.contains$default((CharSequence) language, (CharSequence) "zh", false, 2, (Object) null)) {
                this.data.add(this.baseUrl + "wechat_cn_1.png");
                this.data.add(this.baseUrl + "wechat_cn_2.png");
                this.data.add(this.baseUrl + "wechat_cn_3.png");
            } else {
                this.data.add(this.baseUrl + "wechat_en_1.png");
                this.data.add(this.baseUrl + "wechat_en_2.png");
                this.data.add(this.baseUrl + "wechat_en_3.png");
            }
        } else if (type == 1) {
            Intrinsics.checkNotNull(language);
            if (StringsKt.contains$default((CharSequence) language, (CharSequence) "zh", false, 2, (Object) null)) {
                this.data.add(this.baseUrl + "qq_cn_1.png");
                this.data.add(this.baseUrl + "qq_cn_2.png");
                this.data.add(this.baseUrl + "qq_cn_3.png");
            }
        } else if (type == 2) {
            Intrinsics.checkNotNull(language);
            if (StringsKt.contains$default((CharSequence) language, (CharSequence) "zh", false, 2, (Object) null)) {
                this.data.add(this.baseUrl + "facebook_cn_1.png");
                this.data.add(this.baseUrl + "facebook_cn_2.png");
                this.data.add(this.baseUrl + "facebook_cn_3.png");
                this.data.add(this.baseUrl + "facebook_cn_4.png");
            } else if (StringsKt.contains$default((CharSequence) language, (CharSequence) "fr", false, 2, (Object) null)) {
                this.data.add(this.baseUrl + "facebook_fr_1.png");
                this.data.add(this.baseUrl + "facebook_fr_2.png");
                this.data.add(this.baseUrl + "facebook_fr_3.png");
                this.data.add(this.baseUrl + "facebook_fr_4.png");
            } else if (StringsKt.contains$default((CharSequence) language, (CharSequence) "de", false, 2, (Object) null)) {
                this.data.add(this.baseUrl + "facebook_de_1.png");
                this.data.add(this.baseUrl + "facebook_de_2.png");
                this.data.add(this.baseUrl + "facebook_de_3.png");
                this.data.add(this.baseUrl + "facebook_de_4.png");
            } else if (StringsKt.contains$default((CharSequence) language, (CharSequence) "ja", false, 2, (Object) null)) {
                this.data.add(this.baseUrl + "facebook_ja_1.png");
                this.data.add(this.baseUrl + "facebook_ja_2.png");
                this.data.add(this.baseUrl + "facebook_ja_3.png");
                this.data.add(this.baseUrl + "facebook_ja_4.png");
            } else if (StringsKt.contains$default((CharSequence) language, (CharSequence) "it", false, 2, (Object) null)) {
                this.data.add(this.baseUrl + "facebook_it_1.png");
                this.data.add(this.baseUrl + "facebook_it_2.png");
                this.data.add(this.baseUrl + "facebook_it_3.png");
                this.data.add(this.baseUrl + "facebook_it_4.png");
            } else if (StringsKt.contains$default((CharSequence) language, (CharSequence) "es", false, 2, (Object) null)) {
                this.data.add(this.baseUrl + "facebook_es_1.png");
                this.data.add(this.baseUrl + "facebook_es_2.png");
                this.data.add(this.baseUrl + "facebook_es_3.png");
                this.data.add(this.baseUrl + "facebook_es_4.png");
            } else {
                this.data.add(this.baseUrl + "facebook_en_1.png");
                this.data.add(this.baseUrl + "facebook_en_2.png");
                this.data.add(this.baseUrl + "facebook_en_3.png");
                this.data.add(this.baseUrl + "facebook_en_4.png");
            }
        } else if (type == 3) {
            Intrinsics.checkNotNull(language);
            if (StringsKt.contains$default((CharSequence) language, (CharSequence) "zh", false, 2, (Object) null)) {
                this.data.add(this.baseUrl + "twitter_cn_1.png");
                this.data.add(this.baseUrl + "twitter_cn_2.png");
                this.data.add(this.baseUrl + "twitter_cn_3.png");
            } else if (StringsKt.contains$default((CharSequence) language, (CharSequence) "fr", false, 2, (Object) null)) {
                this.data.add(this.baseUrl + "twitter_fr_1.png");
                this.data.add(this.baseUrl + "twitter_fr_2.png");
                this.data.add(this.baseUrl + "twitter_fr_3.png");
            } else if (StringsKt.contains$default((CharSequence) language, (CharSequence) "de", false, 2, (Object) null)) {
                this.data.add(this.baseUrl + "twitter_de_1.png");
                this.data.add(this.baseUrl + "twitter_de_2.png");
                this.data.add(this.baseUrl + "twitter_de_3.png");
            } else if (StringsKt.contains$default((CharSequence) language, (CharSequence) "ja", false, 2, (Object) null)) {
                this.data.add(this.baseUrl + "twitter_ja_1.png");
                this.data.add(this.baseUrl + "twitter_ja_2.png");
                this.data.add(this.baseUrl + "twitter_ja_3.png");
            } else if (StringsKt.contains$default((CharSequence) language, (CharSequence) "it", false, 2, (Object) null)) {
                this.data.add(this.baseUrl + "twitter_it_1.png");
                this.data.add(this.baseUrl + "twitter_it_2.png");
                this.data.add(this.baseUrl + "twitter_it_3.png");
            } else if (StringsKt.contains$default((CharSequence) language, (CharSequence) "es", false, 2, (Object) null)) {
                this.data.add(this.baseUrl + "twitter_es_1.png");
                this.data.add(this.baseUrl + "twitter_es_2.png");
                this.data.add(this.baseUrl + "twitter_es_3.png");
            } else {
                this.data.add(this.baseUrl + "twitter_en_1.png");
                this.data.add(this.baseUrl + "twitter_en_2.png");
                this.data.add(this.baseUrl + "twitter_en_3.png");
            }
        } else if (type == 4) {
            Intrinsics.checkNotNull(language);
            if (StringsKt.contains$default((CharSequence) language, (CharSequence) "zh", false, 2, (Object) null)) {
                this.data.add(this.baseUrl + "whatsapp_cn_1.png");
                this.data.add(this.baseUrl + "whatsapp_cn_2.png");
            } else if (StringsKt.contains$default((CharSequence) language, (CharSequence) "fr", false, 2, (Object) null)) {
                this.data.add(this.baseUrl + "whatsapp_fr_1.png");
                this.data.add(this.baseUrl + "whatsapp_fr_2.png");
            } else if (StringsKt.contains$default((CharSequence) language, (CharSequence) "de", false, 2, (Object) null)) {
                this.data.add(this.baseUrl + "whatsapp_de_1.png");
                this.data.add(this.baseUrl + "whatsapp_de_2.png");
            } else if (StringsKt.contains$default((CharSequence) language, (CharSequence) "ja", false, 2, (Object) null)) {
                this.data.add(this.baseUrl + "whatsapp_ja_1.png");
                this.data.add(this.baseUrl + "whatsapp_ja_2.png");
            } else {
                this.data.add(this.baseUrl + "whatsapp_en_1.png");
                this.data.add(this.baseUrl + "whatsapp_en_2.png");
            }
        } else if (type == 5) {
            Intrinsics.checkNotNull(language);
            if (StringsKt.contains$default((CharSequence) language, (CharSequence) "zh", false, 2, (Object) null)) {
                this.data.add(this.baseUrl + "instagram_cn_1.png");
                this.data.add(this.baseUrl + "instagram_cn_2.png");
                this.data.add(this.baseUrl + "instagram_cn_3.png");
                this.data.add(this.baseUrl + "instagram_cn_4.png");
            } else if (StringsKt.contains$default((CharSequence) language, (CharSequence) "fr", false, 2, (Object) null)) {
                this.data.add(this.baseUrl + "instagram_fr_1.png");
                this.data.add(this.baseUrl + "instagram_fr_2.png");
                this.data.add(this.baseUrl + "instagram_fr_3.png");
                this.data.add(this.baseUrl + "instagram_fr_4.png");
            } else if (StringsKt.contains$default((CharSequence) language, (CharSequence) "de", false, 2, (Object) null)) {
                this.data.add(this.baseUrl + "instagram_de_1.png");
                this.data.add(this.baseUrl + "instagram_de_2.png");
                this.data.add(this.baseUrl + "instagram_de_3.png");
                this.data.add(this.baseUrl + "instagram_de_4.png");
            } else if (StringsKt.contains$default((CharSequence) language, (CharSequence) "ja", false, 2, (Object) null)) {
                this.data.add(this.baseUrl + "instagram_ja_1.png");
                this.data.add(this.baseUrl + "instagram_ja_2.png");
                this.data.add(this.baseUrl + "instagram_ja_3.png");
                this.data.add(this.baseUrl + "instagram_ja_4.png");
            } else if (StringsKt.contains$default((CharSequence) language, (CharSequence) "it", false, 2, (Object) null)) {
                this.data.add(this.baseUrl + "instagram_it_1.png");
                this.data.add(this.baseUrl + "instagram_it_2.png");
                this.data.add(this.baseUrl + "instagram_it_3.png");
                this.data.add(this.baseUrl + "instagram_it_4.png");
            } else if (StringsKt.contains$default((CharSequence) language, (CharSequence) "es", false, 2, (Object) null)) {
                this.data.add(this.baseUrl + "instagram_es_1.png");
                this.data.add(this.baseUrl + "instagram_es_2.png");
                this.data.add(this.baseUrl + "instagram_es_3.png");
                this.data.add(this.baseUrl + "instagram_es_4.png");
            } else {
                this.data.add(this.baseUrl + "instagram_en_1.png");
                this.data.add(this.baseUrl + "instagram_en_2.png");
                this.data.add(this.baseUrl + "instagram_en_3.png");
                this.data.add(this.baseUrl + "instagram_en_4.png");
            }
        }
        ECardGuideAdapter eCardGuideAdapter2 = this.adapter;
        if (eCardGuideAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            eCardGuideAdapter = eCardGuideAdapter2;
        }
        eCardGuideAdapter.notifyDataSetChanged();
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityEcardGuideBinding activityEcardGuideBindingInflate = ActivityEcardGuideBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityEcardGuideBindingInflate, "inflate(...)");
        this.binding = activityEcardGuideBindingInflate;
        if (activityEcardGuideBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEcardGuideBindingInflate = null;
        }
        ConstraintLayout root = activityEcardGuideBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (NetWorkUtils.INSTANCE.isNetworkAvailable(this)) {
            return;
        }
        String string = getString(R.string.qc_text_223);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        GlobalKt.showToast$default(string, 0, 1, null);
        finish();
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        Bundle extras = getIntent().getExtras();
        ECardGuideAdapter eCardGuideAdapter = null;
        Integer numValueOf = extras != null ? Integer.valueOf(extras.getInt("type", 0)) : null;
        this.adapter = new ECardGuideAdapter(this, this.data);
        if (numValueOf != null) {
            initData(numValueOf.intValue());
        }
        ActivityEcardGuideBinding activityEcardGuideBinding = this.binding;
        if (activityEcardGuideBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEcardGuideBinding = null;
        }
        ActivityEcardGuideBinding activityEcardGuideBinding2 = this.binding;
        if (activityEcardGuideBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEcardGuideBinding2 = null;
        }
        activityEcardGuideBinding2.c.h.setText(getString(R.string.qc_text_4507));
        activityEcardGuideBinding.b.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView = activityEcardGuideBinding.b;
        ECardGuideAdapter eCardGuideAdapter2 = this.adapter;
        if (eCardGuideAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            eCardGuideAdapter = eCardGuideAdapter2;
        }
        recyclerView.setAdapter(eCardGuideAdapter);
    }
}
