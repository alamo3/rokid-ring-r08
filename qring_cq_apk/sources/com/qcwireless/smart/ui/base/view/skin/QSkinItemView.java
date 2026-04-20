package com.qcwireless.smart.ui.base.view.skin;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qcwireless.smart.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0005J\u0015\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010!\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001eR\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/qcwireless/smart/ui/base/view/skin/QSkinItemView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/widget/TextView;", "view", "", "textView", "(Landroid/widget/TextView;)V", "initView", "", "name", "setSkinName", "(Ljava/lang/String;)V", "drawableId", "setSkinBg", "(I)V", "", "check", "setCheckStatus", "(Z)V", "A", "Landroid/widget/TextView;", "tvTitle", "B", "tvBg", "Landroid/widget/ImageView;", "C", "Landroid/widget/ImageView;", "checkImage", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class QSkinItemView extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public TextView tvTitle;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public TextView tvBg;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public ImageView checkImage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QSkinItemView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context);
    }

    private final void textView(TextView view) {
        view.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        view.setSingleLine();
        view.setSelected(true);
        view.setFocusable(true);
        view.setFocusableInTouchMode(true);
    }

    public final void initView(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = View.inflate(context, R.layout.view_skin_item, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.tvTitle = (TextView) viewInflate.findViewById(R.id.tv_skin_name);
        this.tvBg = (TextView) viewInflate.findViewById(R.id.tv_skin_bg);
        this.checkImage = (ImageView) viewInflate.findViewById(R.id.image_skin_check);
        TextView textView = this.tvTitle;
        Intrinsics.checkNotNull(textView);
        textView(textView);
    }

    public final void setCheckStatus(boolean check) {
        if (check) {
            ImageView imageView = this.checkImage;
            Intrinsics.checkNotNull(imageView);
            imageView.setBackgroundResource(R.mipmap.qc_check_on);
        } else {
            ImageView imageView2 = this.checkImage;
            Intrinsics.checkNotNull(imageView2);
            imageView2.setBackgroundResource(R.mipmap.qc_check_off);
        }
    }

    public final void setSkinBg(int drawableId) {
        TextView textView = this.tvBg;
        Intrinsics.checkNotNull(textView);
        textView.setBackgroundResource(drawableId);
    }

    public final void setSkinName(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        TextView textView = this.tvTitle;
        Intrinsics.checkNotNull(textView);
        textView.setText(name);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QSkinItemView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QSkinItemView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context);
    }
}
