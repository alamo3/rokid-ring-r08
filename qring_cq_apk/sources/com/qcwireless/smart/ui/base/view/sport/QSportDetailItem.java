package com.qcwireless.smart.ui.base.view.sport;

import android.content.Context;
import android.content.res.TypedArray;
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
import skin.support.widget.SkinCompatBackgroundHelper;
import skin.support.widget.SkinCompatSupportable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tB#\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\u0006J\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ'\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\fJ\u0015\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0018\u0010\u000fR\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\"\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\u001bR\u0016\u0010$\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010\u001bR\u0016\u0010'\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010)\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010&R\u0016\u0010,\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/¨\u00061"}, d2 = {"Lcom/qcwireless/smart/ui/base/view/sport/QSportDetailItem;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lskin/support/widget/SkinCompatSupportable;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "applyTopBarBackgroundColor", "()V", "initView", "setTextMarquee", "getCustomStyle", "", "text", "setValue", "(Ljava/lang/String;)V", "setUnit", "applySkin", "Landroid/widget/TextView;", "A", "Landroid/widget/TextView;", "titleText", "Landroid/widget/ImageView;", "B", "Landroid/widget/ImageView;", "icon", "C", "valueText", "D", "unitText", "E", "Ljava/lang/String;", "titleStr", "F", "unitStr", "G", "I", "drawableTitleId", "Lskin/support/widget/SkinCompatBackgroundHelper;", "H", "Lskin/support/widget/SkinCompatBackgroundHelper;", "mSkinCompatBackgroundHelper", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class QSportDetailItem extends ConstraintLayout implements SkinCompatSupportable {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public TextView titleText;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public ImageView icon;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public TextView valueText;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public TextView unitText;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public String titleStr;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public String unitStr;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public int drawableTitleId;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public SkinCompatBackgroundHelper mSkinCompatBackgroundHelper;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QSportDetailItem(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.titleStr = "";
        this.unitStr = "";
        getCustomStyle(context, null, 0);
    }

    private final void applyTopBarBackgroundColor() {
    }

    private final void initView(Context context) {
        View viewInflate = View.inflate(context, R.layout.sport_detail_item, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        View viewFindViewById = viewInflate.findViewById(R.id.tv_item_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.titleText = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.image_item);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.icon = (ImageView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.tv_item_value);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.valueText = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.tv_item_value_unit);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.unitText = (TextView) viewFindViewById4;
        setTextMarquee();
    }

    private final void setTextMarquee() {
        TextView textView = this.titleText;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleText");
            textView = null;
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.MARQUEE;
        textView.setEllipsize(truncateAt);
        TextView textView3 = this.titleText;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleText");
            textView3 = null;
        }
        textView3.setSingleLine();
        TextView textView4 = this.titleText;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleText");
            textView4 = null;
        }
        textView4.setSelected(true);
        TextView textView5 = this.titleText;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleText");
            textView5 = null;
        }
        textView5.setFocusable(true);
        TextView textView6 = this.titleText;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleText");
            textView6 = null;
        }
        textView6.setFocusableInTouchMode(true);
        TextView textView7 = this.unitText;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("unitText");
            textView7 = null;
        }
        textView7.setEllipsize(truncateAt);
        TextView textView8 = this.unitText;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("unitText");
            textView8 = null;
        }
        textView8.setSingleLine();
        TextView textView9 = this.unitText;
        if (textView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("unitText");
            textView9 = null;
        }
        textView9.setSelected(true);
        TextView textView10 = this.unitText;
        if (textView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("unitText");
            textView10 = null;
        }
        textView10.setFocusable(true);
        TextView textView11 = this.unitText;
        if (textView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("unitText");
        } else {
            textView2 = textView11;
        }
        textView2.setFocusableInTouchMode(true);
    }

    @Override // skin.support.widget.SkinCompatSupportable
    public void applySkin() {
        SkinCompatBackgroundHelper skinCompatBackgroundHelper = this.mSkinCompatBackgroundHelper;
        if (skinCompatBackgroundHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSkinCompatBackgroundHelper");
            skinCompatBackgroundHelper = null;
        }
        skinCompatBackgroundHelper.applySkin();
    }

    public final void getCustomStyle(@NotNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        SkinCompatBackgroundHelper skinCompatBackgroundHelper;
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.QSportDetailView);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        int i = 0;
        while (true) {
            skinCompatBackgroundHelper = null;
            TextView textView = null;
            TextView textView2 = null;
            if (i >= indexCount) {
                break;
            }
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == R.styleable.QSportDetailView_detail_title) {
                this.titleStr = String.valueOf(typedArrayObtainStyledAttributes.getString(index));
                TextView textView3 = this.titleText;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("titleText");
                } else {
                    textView = textView3;
                }
                textView.setText(this.titleStr);
            } else {
                int i2 = R.styleable.QSportDetailView_detail_icon;
                if (index == i2) {
                    this.drawableTitleId = typedArrayObtainStyledAttributes.getResourceId(i2, 0);
                } else if (index == R.styleable.QSportDetailView_detail_unit) {
                    this.unitStr = String.valueOf(typedArrayObtainStyledAttributes.getString(index));
                    TextView textView4 = this.unitText;
                    if (textView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("unitText");
                    } else {
                        textView2 = textView4;
                    }
                    textView2.setText(this.unitStr);
                }
            }
            i++;
        }
        typedArrayObtainStyledAttributes.recycle();
        ImageView imageView = this.icon;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("icon");
            imageView = null;
        }
        SkinCompatBackgroundHelper skinCompatBackgroundHelper2 = new SkinCompatBackgroundHelper(imageView);
        this.mSkinCompatBackgroundHelper = skinCompatBackgroundHelper2;
        skinCompatBackgroundHelper2.loadFromAttributes(attrs, defStyleAttr);
        SkinCompatBackgroundHelper skinCompatBackgroundHelper3 = this.mSkinCompatBackgroundHelper;
        if (skinCompatBackgroundHelper3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSkinCompatBackgroundHelper");
        } else {
            skinCompatBackgroundHelper = skinCompatBackgroundHelper3;
        }
        skinCompatBackgroundHelper.onSetBackgroundResource(this.drawableTitleId);
    }

    public final void setUnit(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        TextView textView = this.unitText;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("unitText");
            textView = null;
        }
        textView.setText(text);
    }

    public final void setValue(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        TextView textView = this.valueText;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("valueText");
            textView = null;
        }
        textView.setText(text);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QSportDetailItem(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.titleStr = "";
        this.unitStr = "";
        getCustomStyle(context, attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QSportDetailItem(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.titleStr = "";
        this.unitStr = "";
        getCustomStyle(context, attributeSet, i);
    }
}
