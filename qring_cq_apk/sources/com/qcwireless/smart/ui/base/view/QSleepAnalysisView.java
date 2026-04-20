package com.qcwireless.smart.ui.base.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.view.ViewKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ!\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\r\u0010\bJ\u0015\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0011J\u001d\u0010\u0014\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u000e¢\u0006\u0004\b\u001b\u0010\u0011R\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010!\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010\u001eR\u0016\u0010#\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010\u001eR\u0016\u0010%\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010\u001eR\u0016\u0010'\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010\u001e¨\u0006("}, d2 = {"Lcom/qcwireless/smart/ui/base/view/QSleepAnalysisView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "initView", "", "text", "setTitleValue", "(Ljava/lang/String;)V", "setValue2", "unit", "setValueAndUnit2", "(Ljava/lang/String;Ljava/lang/String;)V", "status", "Landroid/graphics/drawable/Drawable;", "drawable", "setStatus", "(Ljava/lang/String;Landroid/graphics/drawable/Drawable;)V", "setStatusNull", "Landroid/widget/TextView;", "A", "Landroid/widget/TextView;", "tvValue", "B", "tvStatus", "C", "tvUnit1", "D", "tvUnit2", "E", "tvValue2", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class QSleepAnalysisView extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public TextView tvValue;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public TextView tvStatus;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public TextView tvUnit1;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public TextView tvUnit2;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public TextView tvValue2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QSleepAnalysisView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context, null);
    }

    private final void initView(Context context, AttributeSet attrs) {
        View viewInflate = View.inflate(context, R.layout.view_sleep_analysis, this);
        View viewFindViewById = viewInflate.findViewById(R.id.tv_sleep_hour);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tvValue = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.tv_sleep_status);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvStatus = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.tv_sleep_unit_h);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tvUnit1 = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.tv_sleep_unit_min);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.tvUnit2 = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R.id.tv_sleep_min);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.tvValue2 = (TextView) viewFindViewById5;
        TextView textView = (TextView) viewInflate.findViewById(R.id.tv_sleep_total_time);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.tv_1);
        Group group = (Group) viewInflate.findViewById(R.id.tv_detail_group);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.QSleepItem);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == R.styleable.QSleepItem_q_sleep_title) {
                textView.setText(typedArrayObtainStyledAttributes.getString(index));
            } else if (index == R.styleable.QSleepItem_q_sleep_subTitle) {
                textView2.setText(typedArrayObtainStyledAttributes.getString(index));
            } else if (index == R.styleable.QSleepItem_q_sleep_right_show) {
                if (typedArrayObtainStyledAttributes.getBoolean(index, false)) {
                    ViewKt.visible(group);
                } else {
                    ViewKt.gone(group);
                }
            } else if (index == R.styleable.QSleepItem_q_sleep_unit) {
                String string = typedArrayObtainStyledAttributes.getString(index);
                TextView textView3 = this.tvUnit1;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvUnit1");
                    textView3 = null;
                }
                textView3.setText(string);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setStatus(@NotNull String status, @NotNull Drawable drawable) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        TextView textView = this.tvStatus;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvStatus");
            textView = null;
        }
        textView.setText(status);
        TextView textView3 = this.tvStatus;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvStatus");
        } else {
            textView2 = textView3;
        }
        textView2.setBackground(drawable);
    }

    public final void setStatusNull(@NotNull String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        TextView textView = this.tvStatus;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvStatus");
            textView = null;
        }
        textView.setText(status);
        TextView textView2 = this.tvStatus;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvStatus");
            textView2 = null;
        }
        textView2.setBackground(null);
    }

    public final void setTitleValue(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        TextView textView = this.tvValue;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvValue");
            textView = null;
        }
        textView.setText(text);
    }

    public final void setValue2(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        TextView textView = this.tvValue2;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvValue2");
            textView = null;
        }
        textView.setText(text);
    }

    public final void setValueAndUnit2(@NotNull String text, @NotNull String unit) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(unit, "unit");
        TextView textView = this.tvValue2;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvValue2");
            textView = null;
        }
        textView.setText(text);
        TextView textView3 = this.tvUnit2;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvUnit2");
        } else {
            textView2 = textView3;
        }
        textView2.setText(unit);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QSleepAnalysisView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QSleepAnalysisView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context, attributeSet);
    }
}
