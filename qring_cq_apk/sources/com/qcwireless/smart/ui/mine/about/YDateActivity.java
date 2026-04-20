package com.qcwireless.smart.ui.mine.about;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qcwireless.smart.databinding.ActivityNewYDateBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.config.activity.ShanHeActivity;
import com.qcwireless.smart.ui.mine.about.YDateActivity;
import com.qcwireless.smart.ui.newy.multiimage.adapter.FolderAdapter;
import com.qcwireless.smart.ui.newy.multiimage.adapter.ImageGridAdapter;
import com.qcwireless.smart.ui.newy.multiimage.utils.ScreenUtils;
import com.qcwireless.smart.ui.newy.multiimage.utils.TimeUtils;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\n\u0010\u0003R\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/qcwireless/smart/ui/mine/about/YDateActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "onResume", "Lcom/qcwireless/smart/databinding/ActivityNewYDateBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityNewYDateBinding;", "binding", "Lcom/qcwireless/smart/ui/newy/multiimage/adapter/ImageGridAdapter;", "b", "Lcom/qcwireless/smart/ui/newy/multiimage/adapter/ImageGridAdapter;", "mImageA", "Lcom/qcwireless/smart/ui/newy/multiimage/adapter/FolderAdapter;", "c", "Lcom/qcwireless/smart/ui/newy/multiimage/adapter/FolderAdapter;", "mImageGridAdapter", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nYDateActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 YDateActivity.kt\ncom/qcwireless/smart/ui/mine/about/YDateActivity\n+ 2 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,113:1\n16#2,9:114\n25#2,2:124\n86#2,38:126\n27#2:164\n1#3:123\n*S KotlinDebug\n*F\n+ 1 YDateActivity.kt\ncom/qcwireless/smart/ui/mine/about/YDateActivity\n*L\n56#1:114,9\n56#1:124,2\n56#1:126,38\n56#1:164\n56#1:123\n*E\n"})
public final class YDateActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityNewYDateBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public ImageGridAdapter mImageA;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public FolderAdapter mImageGridAdapter;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(YDateActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ArrayList<Pair> arrayList = new ArrayList();
        Intent intent = new Intent(this$0, (Class<?>) ShanHeActivity.class);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1(YDateActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        YDateActivityKt.openType(this$0, 1);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityNewYDateBinding activityNewYDateBindingInflate = ActivityNewYDateBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityNewYDateBindingInflate, "inflate(...)");
        this.binding = activityNewYDateBindingInflate;
        ActivityNewYDateBinding activityNewYDateBinding = null;
        if (activityNewYDateBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNewYDateBindingInflate = null;
        }
        ConstraintLayout root = activityNewYDateBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
        ActivityNewYDateBinding activityNewYDateBinding2 = this.binding;
        if (activityNewYDateBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNewYDateBinding2 = null;
        }
        activityNewYDateBinding2.b.loadUrl("index");
        ActivityNewYDateBinding activityNewYDateBinding3 = this.binding;
        if (activityNewYDateBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNewYDateBinding3 = null;
        }
        activityNewYDateBinding3.c.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.q7.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                YDateActivity.onCreate$lambda$0(this.a, view);
            }
        });
        ActivityNewYDateBinding activityNewYDateBinding4 = this.binding;
        if (activityNewYDateBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityNewYDateBinding = activityNewYDateBinding4;
        }
        activityNewYDateBinding.d.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.q7.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                YDateActivity.onCreate$lambda$1(this.a, view);
            }
        });
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        this.mImageA = new ImageGridAdapter(this, false, 1);
        this.mImageGridAdapter = new FolderAdapter(this);
        ScreenUtils.getScreenSize(this);
        TimeUtils.timeFormat(0L, "");
    }
}
