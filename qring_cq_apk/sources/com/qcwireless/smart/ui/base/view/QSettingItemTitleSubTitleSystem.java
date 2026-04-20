package com.qcwireless.smart.ui.base.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.RotateAnimation;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.ui.base.view.QSettingItemTitleSubTitleSystem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import skin.support.content.res.SkinCompatResources;
import skin.support.widget.SkinCompatBackgroundHelper;
import skin.support.widget.SkinCompatHelper;
import skin.support.widget.SkinCompatSupportable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001hB\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tB#\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0013\u0010\u0006J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0012J\u0017\u0010\u0018\u001a\u00020\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u001e\u0010\fJ\u000f\u0010\u001f\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\r2\b\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\r2\b\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b%\u0010$J\u0015\u0010(\u001a\u00020\r2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\u0015\u0010*\u001a\u00020\r2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b*\u0010)J\u0015\u0010-\u001a\u00020\r2\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\n¢\u0006\u0004\b/\u00100J\u0015\u00102\u001a\u00020\r2\u0006\u00101\u001a\u00020\n¢\u0006\u0004\b2\u0010\u0012J\u0015\u00105\u001a\u00020\r2\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\u0015\u00108\u001a\u00020\r2\u0006\u00107\u001a\u00020&¢\u0006\u0004\b8\u0010)J\u000f\u00109\u001a\u00020\rH\u0016¢\u0006\u0004\b9\u0010\u000fR\u0018\u0010<\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010>\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010;R\u0016\u0010A\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010C\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010@R\u0018\u0010F\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010J\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010L\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010IR\u0016\u0010P\u001a\u0004\u0018\u00010M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0018\u0010S\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010RR\u0018\u0010W\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010\u0010\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010@R\u0016\u0010[\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010_\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010@R\u0016\u0010a\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010@R\u0016\u0010e\u001a\u00020b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010g\u001a\u00020b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bf\u0010d¨\u0006i"}, d2 = {"Lcom/qcwireless/smart/ui/base/view/QSettingItemTitleSubTitleSystem;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lskin/support/widget/SkinCompatSupportable;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "applyTopBarBackgroundColor", "()V", "mRightStyle", "switchRightStyle", "(I)V", "initView", "id", "clickOn", "Lcom/qcwireless/smart/ui/base/view/QSettingItemTitleSubTitleSystem$OnLSettingItemWithClickSystem;", "mOnLSettingItemClick", "setmOnLSettingItemWithClick", "(Lcom/qcwireless/smart/ui/base/view/QSettingItemTitleSubTitleSystem$OnLSettingItemWithClickSystem;)V", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "mOnCheckChangeListener", "setQSettingItemCheckListener", "(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V", "getCustomStyle", "getmRootLayout", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "", "info", "setLeftText", "(Ljava/lang/String;)V", "setLeftSubText", "", "checked", "setChecked", "(Z)V", "setCheckedAble", "Landroid/view/View$OnClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setSubTitleClick", "(Landroid/view/View$OnClickListener;)V", "getTextLines", "()I", "line", "setTextLines", "", "value", "startAnim", "(F)V", "show", "hideImage", "applySkin", "A", "Ljava/lang/String;", "mLeftSubText", "B", "mLeftText", "C", "I", "mTextColor", "D", "mRightTextColor", "E", "Landroidx/constraintlayout/widget/ConstraintLayout;", "mRootLayout", "Landroid/widget/TextView;", "F", "Landroid/widget/TextView;", "mTvLeftText", "G", "mTvLeftSubText", "Landroid/view/View;", "H", "Landroid/view/View;", "mUnderLine", "Landroid/widget/ImageView;", "Landroid/widget/ImageView;", "imageView", "Lcom/qcwireless/smart/ui/base/view/QSwitchCompat;", "J", "Lcom/qcwireless/smart/ui/base/view/QSwitchCompat;", "mRightIcon_switch", "K", "L", "Z", "mChecked", "M", "Lcom/qcwireless/smart/ui/base/view/QSettingItemTitleSubTitleSystem$OnLSettingItemWithClickSystem;", "N", "mLeftTextColorId", "O", "mRightTextColorId", "Lskin/support/widget/SkinCompatBackgroundHelper;", "P", "Lskin/support/widget/SkinCompatBackgroundHelper;", "mSkinCompatBackgroundHelper", "Q", "mSkinCompatBackgroundHelper1", "OnLSettingItemWithClickSystem", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class QSettingItemTitleSubTitleSystem extends ConstraintLayout implements SkinCompatSupportable {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public String mLeftSubText;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public String mLeftText;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public int mTextColor;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public int mRightTextColor;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public ConstraintLayout mRootLayout;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public TextView mTvLeftText;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public TextView mTvLeftSubText;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final View mUnderLine;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public ImageView imageView;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public QSwitchCompat mRightIcon_switch;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public int mRightStyle;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public boolean mChecked;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public OnLSettingItemWithClickSystem mOnLSettingItemClick;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public int mLeftTextColorId;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public int mRightTextColorId;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public SkinCompatBackgroundHelper mSkinCompatBackgroundHelper;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    public SkinCompatBackgroundHelper mSkinCompatBackgroundHelper1;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/qcwireless/smart/ui/base/view/QSettingItemTitleSubTitleSystem$OnLSettingItemWithClickSystem;", "", "click", "", "id", "", "isChecked", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface OnLSettingItemWithClickSystem {
        void click(int id, boolean isChecked);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QSettingItemTitleSubTitleSystem(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        getCustomStyle(context, null, 0);
    }

    private final void applyTopBarBackgroundColor() {
        int iCheckResourceId = SkinCompatHelper.checkResourceId(this.mLeftTextColorId);
        if (iCheckResourceId != 0) {
            int color = SkinCompatResources.getColor(getContext(), iCheckResourceId);
            TextView textView = this.mTvLeftText;
            Intrinsics.checkNotNull(textView);
            textView.setTextColor(color);
        }
    }

    private final void clickOn(int id) {
        OnLSettingItemWithClickSystem onLSettingItemWithClickSystem;
        int i = this.mRightStyle;
        if (i == 0 || i == 1) {
            OnLSettingItemWithClickSystem onLSettingItemWithClickSystem2 = this.mOnLSettingItemClick;
            if (onLSettingItemWithClickSystem2 != null) {
                Intrinsics.checkNotNull(onLSettingItemWithClickSystem2);
                onLSettingItemWithClickSystem2.click(id, this.mChecked);
                return;
            }
            return;
        }
        if (i == 3 && (onLSettingItemWithClickSystem = this.mOnLSettingItemClick) != null) {
            Intrinsics.checkNotNull(onLSettingItemWithClickSystem);
            onLSettingItemWithClickSystem.click(id, this.mChecked);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getCustomStyle$lambda$0(QSettingItemTitleSubTitleSystem this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.clickOn(view.getId());
    }

    private final void initView(Context context) {
        View viewInflate = View.inflate(context, R.layout.qc_device_item_with_title_click_system, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.mRootLayout = (ConstraintLayout) viewInflate.findViewById(R.id.rootLayout);
        this.mTvLeftText = (TextView) viewInflate.findViewById(R.id.tv_lefttext);
        this.mRightIcon_switch = (QSwitchCompat) viewInflate.findViewById(R.id.rightswitch);
        this.mTvLeftSubText = (TextView) viewInflate.findViewById(R.id.tv_left_sub_text);
        this.imageView = (ImageView) viewInflate.findViewById(R.id.image_text_down);
    }

    private final void switchRightStyle(int mRightStyle) {
        if (mRightStyle == 0) {
            QSwitchCompat qSwitchCompat = this.mRightIcon_switch;
            Intrinsics.checkNotNull(qSwitchCompat);
            qSwitchCompat.setVisibility(8);
        } else if (mRightStyle == 2) {
            QSwitchCompat qSwitchCompat2 = this.mRightIcon_switch;
            Intrinsics.checkNotNull(qSwitchCompat2);
            qSwitchCompat2.setVisibility(8);
        } else {
            if (mRightStyle != 3) {
                return;
            }
            QSwitchCompat qSwitchCompat3 = this.mRightIcon_switch;
            Intrinsics.checkNotNull(qSwitchCompat3);
            qSwitchCompat3.setVisibility(0);
        }
    }

    @Override // skin.support.widget.SkinCompatSupportable
    public void applySkin() {
        applyTopBarBackgroundColor();
        try {
            SkinCompatBackgroundHelper skinCompatBackgroundHelper = this.mSkinCompatBackgroundHelper;
            SkinCompatBackgroundHelper skinCompatBackgroundHelper2 = null;
            if (skinCompatBackgroundHelper == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSkinCompatBackgroundHelper");
                skinCompatBackgroundHelper = null;
            }
            skinCompatBackgroundHelper.applySkin();
            SkinCompatBackgroundHelper skinCompatBackgroundHelper3 = this.mSkinCompatBackgroundHelper1;
            if (skinCompatBackgroundHelper3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSkinCompatBackgroundHelper1");
            } else {
                skinCompatBackgroundHelper2 = skinCompatBackgroundHelper3;
            }
            skinCompatBackgroundHelper2.applySkin();
        } catch (Exception unused) {
        }
        postInvalidate();
    }

    @SuppressLint({"CustomViewStyleable"})
    public final void getCustomStyle(@NotNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.QSettingView);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == R.styleable.QSettingView_leftText) {
                this.mLeftText = typedArrayObtainStyledAttributes.getString(index);
                TextView textView = this.mTvLeftText;
                Intrinsics.checkNotNull(textView);
                textView.setText(this.mLeftText);
            } else if (index == R.styleable.QSettingView_leftSubText) {
                this.mLeftSubText = typedArrayObtainStyledAttributes.getString(index);
                TextView textView2 = this.mTvLeftSubText;
                Intrinsics.checkNotNull(textView2);
                textView2.setText(this.mLeftSubText);
            } else if (index == R.styleable.QSettingView_leftTextMarginLeft) {
                int dimension = (int) typedArrayObtainStyledAttributes.getDimension(index, 8.0f);
                TextView textView3 = this.mTvLeftText;
                Intrinsics.checkNotNull(textView3);
                ViewGroup.LayoutParams layoutParams = textView3.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = dimension;
                TextView textView4 = this.mTvLeftText;
                Intrinsics.checkNotNull(textView4);
                textView4.setLayoutParams(layoutParams2);
            } else if (index == R.styleable.QSettingView_LtextSize) {
                float f = typedArrayObtainStyledAttributes.getFloat(index, 16.0f);
                TextView textView5 = this.mTvLeftText;
                Intrinsics.checkNotNull(textView5);
                textView5.setTextSize(f);
            } else {
                int i2 = R.styleable.QSettingView_LtextColor;
                if (index == i2) {
                    this.mLeftTextColorId = typedArrayObtainStyledAttributes.getResourceId(i2, 0);
                    this.mTextColor = typedArrayObtainStyledAttributes.getColor(index, -3355444);
                    TextView textView6 = this.mTvLeftText;
                    Intrinsics.checkNotNull(textView6);
                    textView6.setTextColor(this.mTextColor);
                } else if (index == R.styleable.QSettingView_rightStyle) {
                    this.mRightStyle = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == R.styleable.QSettingView_isShowUnderLine) {
                    if (!typedArrayObtainStyledAttributes.getBoolean(index, true)) {
                        View view = this.mUnderLine;
                        Intrinsics.checkNotNull(view);
                        view.setVisibility(8);
                    }
                } else if (index != R.styleable.QSettingView_isShowSubTitle) {
                    int i3 = R.styleable.QSettingView_rightTextColor;
                    if (index == i3) {
                        this.mRightTextColorId = typedArrayObtainStyledAttributes.getResourceId(i3, 0);
                        this.mRightTextColor = typedArrayObtainStyledAttributes.getColor(index, -7829368);
                    }
                } else if (typedArrayObtainStyledAttributes.getBoolean(index, false)) {
                    TextView textView7 = this.mTvLeftSubText;
                    Intrinsics.checkNotNull(textView7);
                    textView7.setVisibility(0);
                }
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        switchRightStyle(this.mRightStyle);
        ConstraintLayout constraintLayout = this.mRootLayout;
        Intrinsics.checkNotNull(constraintLayout);
        constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.z4.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                QSettingItemTitleSubTitleSystem.getCustomStyle$lambda$0(this.a, view2);
            }
        });
        applyTopBarBackgroundColor();
    }

    public final int getTextLines() {
        TextView textView = this.mTvLeftSubText;
        Intrinsics.checkNotNull(textView);
        return textView.getMaxLines();
    }

    @Nullable
    /* JADX INFO: renamed from: getmRootLayout, reason: from getter */
    public final ConstraintLayout getMRootLayout() {
        return this.mRootLayout;
    }

    public final void hideImage(boolean show) {
        if (show) {
            ImageView imageView = this.imageView;
            Intrinsics.checkNotNull(imageView);
            ViewKt.visible(imageView);
        } else {
            ImageView imageView2 = this.imageView;
            Intrinsics.checkNotNull(imageView2);
            ViewKt.gone(imageView2);
        }
    }

    public final void setChecked(boolean checked) {
        QSwitchCompat qSwitchCompat = this.mRightIcon_switch;
        Intrinsics.checkNotNull(qSwitchCompat);
        qSwitchCompat.setChecked(checked);
    }

    public final void setCheckedAble(boolean checked) {
        QSwitchCompat qSwitchCompat = this.mRightIcon_switch;
        Intrinsics.checkNotNull(qSwitchCompat);
        qSwitchCompat.setClickable(checked);
    }

    public final void setLeftSubText(@Nullable String info) {
        TextView textView = this.mTvLeftSubText;
        Intrinsics.checkNotNull(textView);
        textView.setText(info);
    }

    public final void setLeftText(@Nullable String info) {
        TextView textView = this.mTvLeftText;
        Intrinsics.checkNotNull(textView);
        textView.setText(info);
    }

    public final void setQSettingItemCheckListener(@NotNull CompoundButton.OnCheckedChangeListener mOnCheckChangeListener) {
        Intrinsics.checkNotNullParameter(mOnCheckChangeListener, "mOnCheckChangeListener");
        QSwitchCompat qSwitchCompat = this.mRightIcon_switch;
        Intrinsics.checkNotNull(qSwitchCompat);
        qSwitchCompat.setOnCheckedChangeListener(mOnCheckChangeListener);
    }

    public final void setSubTitleClick(@NotNull View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        TextView textView = this.mTvLeftSubText;
        if (textView != null) {
            textView.setOnClickListener(listener);
        }
    }

    public final void setTextLines(int line) {
        TextView textView = this.mTvLeftSubText;
        Intrinsics.checkNotNull(textView);
        textView.setMaxLines(line);
    }

    public final void setmOnLSettingItemWithClick(@Nullable OnLSettingItemWithClickSystem mOnLSettingItemClick) {
        this.mOnLSettingItemClick = mOnLSettingItemClick;
    }

    public final void startAnim(float value) {
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, value, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setRepeatCount(1);
        rotateAnimation.setDuration(1L);
        rotateAnimation.setFillAfter(true);
        ImageView imageView = this.imageView;
        Intrinsics.checkNotNull(imageView);
        imageView.startAnimation(rotateAnimation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QSettingItemTitleSubTitleSystem(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        getCustomStyle(context, attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QSettingItemTitleSubTitleSystem(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        getCustomStyle(context, attributeSet, i);
    }
}
