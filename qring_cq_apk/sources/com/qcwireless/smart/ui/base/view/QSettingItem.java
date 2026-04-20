package com.qcwireless.smart.ui.base.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.ui.base.ext.NumberExt;
import com.qcwireless.smart.ui.base.ext.ViewExt;
import com.qcwireless.smart.ui.base.view.QSettingItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import skin.support.content.res.SkinCompatResources;
import skin.support.widget.SkinCompatBackgroundHelper;
import skin.support.widget.SkinCompatHelper;
import skin.support.widget.SkinCompatSupportable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001zB\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tB#\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0013\u0010\u0006J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0012J\u0017\u0010\u0018\u001a\u00020\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u001a\u0010\fJ\u000f\u0010\u001b\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\r2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\r2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b!\u0010 J\u0017\u0010\"\u001a\u00020\r2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\"\u0010 J\u0015\u0010%\u001a\u00020\r2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u0015\u0010(\u001a\u00020\r2\u0006\u0010'\u001a\u00020#¢\u0006\u0004\b(\u0010&J\r\u0010)\u001a\u00020\r¢\u0006\u0004\b)\u0010\u000fJ\u000f\u0010*\u001a\u00020\rH\u0016¢\u0006\u0004\b*\u0010\u000fR\u0018\u0010-\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010/\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010,R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00105\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00102R\u0016\u00108\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010;\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010:R\u0016\u0010=\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00107R\u0018\u0010@\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010C\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010BR\u0018\u0010E\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010BR\u0018\u0010G\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010BR\u0018\u0010K\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010O\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010Q\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010NR\u0016\u0010S\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u00107R\u0018\u0010W\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0018\u0010Y\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010NR\u0018\u0010]\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010a\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010\u0010\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u00107R\u0016\u0010e\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010i\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u00107R\u0016\u0010k\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u00107R\u0016\u0010m\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u00107R\u0016\u0010o\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u00107R\u0016\u0010q\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u00107R\u0016\u0010s\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u00107R\u0016\u0010w\u001a\u00020t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bu\u0010vR\u0016\u0010y\u001a\u00020t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bx\u0010v¨\u0006{"}, d2 = {"Lcom/qcwireless/smart/ui/base/view/QSettingItem;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lskin/support/widget/SkinCompatSupportable;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "applyTopBarBackgroundColor", "()V", "mRightStyle", "switchRightStyle", "(I)V", "initView", "id", "clickOn", "Lcom/qcwireless/smart/ui/base/view/QSettingItem$OnLSettingItemClick;", "mOnLSettingItemClick", "setmOnLSettingItemClick", "(Lcom/qcwireless/smart/ui/base/view/QSettingItem$OnLSettingItemClick;)V", "getCustomStyle", "getmRootLayout", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "", "info", "setLeftText", "(Ljava/lang/String;)V", "setLeftSubText", "setRightText", "", "checked", "setChecked", "(Z)V", "flag", "setErrorIcon", "setRightIconGone", "applySkin", "A", "Ljava/lang/String;", "mLeftSubText", "B", "mLeftText", "Landroid/graphics/drawable/Drawable;", "C", "Landroid/graphics/drawable/Drawable;", "mLeftIcon", "D", "mRightIcon", "E", "I", "mTextColor", "", "F", "mRightTextSize", "G", "mRightTextColor", "H", "Landroidx/constraintlayout/widget/ConstraintLayout;", "mRootLayout", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "mTvLeftText", "J", "mTvLeftSubText", "K", "mTvRightText", "Landroid/view/View;", "L", "Landroid/view/View;", "mUnderLine", "Landroid/widget/ImageView;", "M", "Landroid/widget/ImageView;", "mIvLeftIcon", "N", "mErrorIcon", "O", "mLeftIconSzie", "Landroid/widget/FrameLayout;", "P", "Landroid/widget/FrameLayout;", "mRightLayout", "Q", "mIvRightIcon", "Landroidx/appcompat/widget/AppCompatCheckBox;", "R", "Landroidx/appcompat/widget/AppCompatCheckBox;", "mRightIcon_check", "Lcom/qcwireless/smart/ui/base/view/QSwitchCompat;", "S", "Lcom/qcwireless/smart/ui/base/view/QSwitchCompat;", "mRightIcon_switch", "T", "U", "Z", "mChecked", "V", "Lcom/qcwireless/smart/ui/base/view/QSettingItem$OnLSettingItemClick;", "W", "mLeftTextColorId", "a0", "mLeftIconId", "b0", "mRightIconId", "c0", "mRightTextColorId", "d0", "marginStart", "e0", "marginEnd", "Lskin/support/widget/SkinCompatBackgroundHelper;", "f0", "Lskin/support/widget/SkinCompatBackgroundHelper;", "mSkinCompatBackgroundHelper", "g0", "mSkinCompatBackgroundHelper1", "OnLSettingItemClick", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class QSettingItem extends ConstraintLayout implements SkinCompatSupportable {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public String mLeftSubText;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public String mLeftText;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public Drawable mLeftIcon;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public Drawable mRightIcon;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public int mTextColor;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public float mRightTextSize;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public int mRightTextColor;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public ConstraintLayout mRootLayout;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public TextView mTvLeftText;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public TextView mTvLeftSubText;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public TextView mTvRightText;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public View mUnderLine;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public ImageView mIvLeftIcon;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public ImageView mErrorIcon;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public int mLeftIconSzie;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public FrameLayout mRightLayout;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    public ImageView mIvRightIcon;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    public AppCompatCheckBox mRightIcon_check;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    public QSwitchCompat mRightIcon_switch;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    public int mRightStyle;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    public boolean mChecked;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    public OnLSettingItemClick mOnLSettingItemClick;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    public int mLeftTextColorId;

    /* JADX INFO: renamed from: a0, reason: from kotlin metadata */
    public int mLeftIconId;

    /* JADX INFO: renamed from: b0, reason: from kotlin metadata */
    public int mRightIconId;

    /* JADX INFO: renamed from: c0, reason: from kotlin metadata */
    public int mRightTextColorId;

    /* JADX INFO: renamed from: d0, reason: from kotlin metadata */
    public int marginStart;

    /* JADX INFO: renamed from: e0, reason: from kotlin metadata */
    public int marginEnd;

    /* JADX INFO: renamed from: f0, reason: from kotlin metadata */
    public SkinCompatBackgroundHelper mSkinCompatBackgroundHelper;

    /* JADX INFO: renamed from: g0, reason: from kotlin metadata */
    public SkinCompatBackgroundHelper mSkinCompatBackgroundHelper1;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/qcwireless/smart/ui/base/view/QSettingItem$OnLSettingItemClick;", "", "click", "", "id", "", "isChecked", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface OnLSettingItemClick {
        void click(int id, boolean isChecked);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QSettingItem(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        NumberExt numberExt = NumberExt.a;
        this.marginStart = numberExt.getDp(20);
        this.marginEnd = numberExt.getDp(20);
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
        int iCheckResourceId2 = SkinCompatHelper.checkResourceId(this.mRightTextColorId);
        if (iCheckResourceId2 != 0) {
            int color2 = SkinCompatResources.getColor(getContext(), iCheckResourceId2);
            TextView textView2 = this.mTvRightText;
            Intrinsics.checkNotNull(textView2);
            textView2.setTextColor(color2);
        }
    }

    private final void clickOn(int id) {
        int i = this.mRightStyle;
        if (i == 0 || i == 1) {
            OnLSettingItemClick onLSettingItemClick = this.mOnLSettingItemClick;
            if (onLSettingItemClick != null) {
                Intrinsics.checkNotNull(onLSettingItemClick);
                onLSettingItemClick.click(id, this.mChecked);
                return;
            }
            return;
        }
        if (i == 2) {
            AppCompatCheckBox appCompatCheckBox = this.mRightIcon_check;
            Intrinsics.checkNotNull(appCompatCheckBox);
            Intrinsics.checkNotNull(this.mRightIcon_check);
            appCompatCheckBox.setChecked(!r0.isChecked());
            AppCompatCheckBox appCompatCheckBox2 = this.mRightIcon_check;
            Intrinsics.checkNotNull(appCompatCheckBox2);
            this.mChecked = appCompatCheckBox2.isChecked();
            return;
        }
        if (i != 3) {
            return;
        }
        QSwitchCompat qSwitchCompat = this.mRightIcon_switch;
        Intrinsics.checkNotNull(qSwitchCompat);
        Intrinsics.checkNotNull(this.mRightIcon_switch);
        qSwitchCompat.setChecked(!r0.isChecked());
        AppCompatCheckBox appCompatCheckBox3 = this.mRightIcon_check;
        Intrinsics.checkNotNull(appCompatCheckBox3);
        this.mChecked = appCompatCheckBox3.isChecked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getCustomStyle$lambda$0(QSettingItem this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.clickOn(view.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getCustomStyle$lambda$1(QSettingItem this$0, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        OnLSettingItemClick onLSettingItemClick = this$0.mOnLSettingItemClick;
        if (onLSettingItemClick != null) {
            Intrinsics.checkNotNull(onLSettingItemClick);
            onLSettingItemClick.click(compoundButton.getId(), z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getCustomStyle$lambda$2(QSettingItem this$0, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        OnLSettingItemClick onLSettingItemClick = this$0.mOnLSettingItemClick;
        if (onLSettingItemClick != null) {
            Intrinsics.checkNotNull(onLSettingItemClick);
            onLSettingItemClick.click(compoundButton.getId(), z);
        }
    }

    private final void initView(Context context) {
        View viewInflate = View.inflate(context, R.layout.qc_device_item, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.mRootLayout = (ConstraintLayout) viewInflate.findViewById(R.id.rootLayout);
        this.mTvLeftText = (TextView) viewInflate.findViewById(R.id.tv_lefttext);
        this.mTvRightText = (TextView) viewInflate.findViewById(R.id.tv_righttext);
        this.mIvLeftIcon = (ImageView) viewInflate.findViewById(R.id.iv_lefticon);
        this.mIvRightIcon = (ImageView) viewInflate.findViewById(R.id.iv_righticon);
        this.mRightLayout = (FrameLayout) viewInflate.findViewById(R.id.rightlayout);
        this.mRightIcon_check = (AppCompatCheckBox) viewInflate.findViewById(R.id.rightcheck);
        this.mRightIcon_switch = (QSwitchCompat) viewInflate.findViewById(R.id.rightswitch);
        this.mTvLeftSubText = (TextView) viewInflate.findViewById(R.id.tv_left_sub_text);
        this.mErrorIcon = (ImageView) viewInflate.findViewById(R.id.image_error);
        this.mUnderLine = viewInflate.findViewById(R.id.under_line);
    }

    private final void switchRightStyle(int mRightStyle) {
        if (mRightStyle == 0) {
            ImageView imageView = this.mIvRightIcon;
            Intrinsics.checkNotNull(imageView);
            imageView.setVisibility(0);
            AppCompatCheckBox appCompatCheckBox = this.mRightIcon_check;
            Intrinsics.checkNotNull(appCompatCheckBox);
            appCompatCheckBox.setVisibility(8);
            QSwitchCompat qSwitchCompat = this.mRightIcon_switch;
            Intrinsics.checkNotNull(qSwitchCompat);
            qSwitchCompat.setVisibility(8);
            return;
        }
        if (mRightStyle == 1) {
            FrameLayout frameLayout = this.mRightLayout;
            Intrinsics.checkNotNull(frameLayout);
            frameLayout.setVisibility(4);
            return;
        }
        if (mRightStyle == 2) {
            ImageView imageView2 = this.mIvRightIcon;
            Intrinsics.checkNotNull(imageView2);
            imageView2.setVisibility(8);
            AppCompatCheckBox appCompatCheckBox2 = this.mRightIcon_check;
            Intrinsics.checkNotNull(appCompatCheckBox2);
            appCompatCheckBox2.setVisibility(0);
            QSwitchCompat qSwitchCompat2 = this.mRightIcon_switch;
            Intrinsics.checkNotNull(qSwitchCompat2);
            qSwitchCompat2.setVisibility(8);
            return;
        }
        if (mRightStyle != 3) {
            return;
        }
        ImageView imageView3 = this.mIvRightIcon;
        Intrinsics.checkNotNull(imageView3);
        imageView3.setVisibility(8);
        AppCompatCheckBox appCompatCheckBox3 = this.mRightIcon_check;
        Intrinsics.checkNotNull(appCompatCheckBox3);
        appCompatCheckBox3.setVisibility(8);
        QSwitchCompat qSwitchCompat3 = this.mRightIcon_switch;
        Intrinsics.checkNotNull(qSwitchCompat3);
        qSwitchCompat3.setVisibility(0);
    }

    @Override // skin.support.widget.SkinCompatSupportable
    public void applySkin() {
        try {
            applyTopBarBackgroundColor();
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
            postInvalidate();
        } catch (Exception unused) {
        }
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
            } else {
                int i2 = R.styleable.QSettingView_leftIcon;
                if (index == i2) {
                    this.mLeftIconId = typedArrayObtainStyledAttributes.getResourceId(i2, 0);
                    Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(index);
                    this.mLeftIcon = drawable;
                    if (drawable != null) {
                        ImageView imageView = this.mIvLeftIcon;
                        Intrinsics.checkNotNull(imageView);
                        imageView.setVisibility(0);
                    }
                } else if (index == R.styleable.QSettingView_leftIconSize) {
                    this.mLeftIconSzie = (int) typedArrayObtainStyledAttributes.getDimension(index, 16.0f);
                    ImageView imageView2 = this.mIvLeftIcon;
                    Intrinsics.checkNotNull(imageView2);
                    ViewGroup.LayoutParams layoutParams = imageView2.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                    int i3 = this.mLeftIconSzie;
                    ((ViewGroup.MarginLayoutParams) layoutParams2).width = i3;
                    ((ViewGroup.MarginLayoutParams) layoutParams2).height = i3;
                    ImageView imageView3 = this.mIvLeftIcon;
                    Intrinsics.checkNotNull(imageView3);
                    imageView3.setLayoutParams(layoutParams2);
                } else if (index == R.styleable.QSettingView_leftTextMarginLeft) {
                    int dimension = (int) typedArrayObtainStyledAttributes.getDimension(index, 8.0f);
                    TextView textView3 = this.mTvLeftText;
                    Intrinsics.checkNotNull(textView3);
                    ViewGroup.LayoutParams layoutParams3 = textView3.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
                    ((ViewGroup.MarginLayoutParams) layoutParams4).leftMargin = dimension;
                    TextView textView4 = this.mTvLeftText;
                    Intrinsics.checkNotNull(textView4);
                    textView4.setLayoutParams(layoutParams4);
                } else if (index == R.styleable.QSettingView_rightIconMarginRight) {
                    int dimension2 = (int) typedArrayObtainStyledAttributes.getDimension(index, 0.0f);
                    ImageView imageView4 = this.mIvRightIcon;
                    if (imageView4 != null) {
                        ViewExt.a.setHorizontalMargins(imageView4, 0, dimension2);
                    }
                } else {
                    int i4 = R.styleable.QSettingView_rightIcon;
                    if (index == i4) {
                        this.mRightIconId = typedArrayObtainStyledAttributes.getResourceId(i4, 0);
                        this.mRightIcon = typedArrayObtainStyledAttributes.getDrawable(index);
                    } else if (index == R.styleable.QSettingView_LtextSize) {
                        float f = typedArrayObtainStyledAttributes.getFloat(index, 16.0f);
                        TextView textView5 = this.mTvLeftText;
                        Intrinsics.checkNotNull(textView5);
                        textView5.setTextSize(f);
                    } else {
                        int i5 = R.styleable.QSettingView_LtextColor;
                        if (index == i5) {
                            this.mLeftTextColorId = typedArrayObtainStyledAttributes.getResourceId(i5, 0);
                            this.mTextColor = typedArrayObtainStyledAttributes.getColor(index, -3355444);
                            TextView textView6 = this.mTvLeftText;
                            Intrinsics.checkNotNull(textView6);
                            textView6.setTextColor(this.mTextColor);
                        } else if (index == R.styleable.QSettingView_rightStyle) {
                            this.mRightStyle = typedArrayObtainStyledAttributes.getInt(index, 0);
                        } else if (index == R.styleable.QSettingView_isShowUnderLine) {
                            if (typedArrayObtainStyledAttributes.getBoolean(index, true)) {
                                View view = this.mUnderLine;
                                Intrinsics.checkNotNull(view);
                                view.setVisibility(0);
                            } else {
                                View view2 = this.mUnderLine;
                                Intrinsics.checkNotNull(view2);
                                view2.setVisibility(8);
                            }
                        } else if (index == R.styleable.QSettingView_underLineMarginStart) {
                            this.marginStart = (int) typedArrayObtainStyledAttributes.getDimension(index, NumberExt.a.getDp(20));
                        } else if (index == R.styleable.QSettingView_underLineMarginEnd) {
                            this.marginEnd = (int) typedArrayObtainStyledAttributes.getDimension(index, NumberExt.a.getDp(20));
                        } else if (index == R.styleable.QSettingView_isShowRightText) {
                            if (typedArrayObtainStyledAttributes.getBoolean(index, false)) {
                                TextView textView7 = this.mTvRightText;
                                Intrinsics.checkNotNull(textView7);
                                textView7.setVisibility(0);
                            }
                        } else if (index == R.styleable.QSettingView_rightText) {
                            TextView textView8 = this.mTvRightText;
                            Intrinsics.checkNotNull(textView8);
                            textView8.setText(typedArrayObtainStyledAttributes.getString(index));
                        } else if (index == R.styleable.QSettingView_rightTextSize) {
                            this.mRightTextSize = typedArrayObtainStyledAttributes.getFloat(index, 12.0f);
                            TextView textView9 = this.mTvRightText;
                            Intrinsics.checkNotNull(textView9);
                            textView9.setTextSize(this.mRightTextSize);
                        } else {
                            int i6 = R.styleable.QSettingView_rightTextColor;
                            if (index == i6) {
                                this.mRightTextColorId = typedArrayObtainStyledAttributes.getResourceId(i6, 0);
                                this.mRightTextColor = typedArrayObtainStyledAttributes.getColor(index, -7829368);
                            }
                        }
                    }
                }
            }
        }
        View view3 = this.mUnderLine;
        if (view3 != null) {
            ViewExt.a.setHorizontalMargins(view3, this.marginStart, this.marginEnd);
        }
        typedArrayObtainStyledAttributes.recycle();
        switchRightStyle(this.mRightStyle);
        ConstraintLayout constraintLayout = this.mRootLayout;
        Intrinsics.checkNotNull(constraintLayout);
        constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.z4.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                QSettingItem.getCustomStyle$lambda$0(this.a, view4);
            }
        });
        AppCompatCheckBox appCompatCheckBox = this.mRightIcon_check;
        Intrinsics.checkNotNull(appCompatCheckBox);
        appCompatCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.realsil.sdk.bbpro.z4.o
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                QSettingItem.getCustomStyle$lambda$1(this.a, compoundButton, z);
            }
        });
        QSwitchCompat qSwitchCompat = this.mRightIcon_switch;
        Intrinsics.checkNotNull(qSwitchCompat);
        qSwitchCompat.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.realsil.sdk.bbpro.z4.p
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                QSettingItem.getCustomStyle$lambda$2(this.a, compoundButton, z);
            }
        });
        applyTopBarBackgroundColor();
        SkinCompatBackgroundHelper skinCompatBackgroundHelper = new SkinCompatBackgroundHelper(this.mIvLeftIcon);
        this.mSkinCompatBackgroundHelper = skinCompatBackgroundHelper;
        skinCompatBackgroundHelper.loadFromAttributes(attrs, defStyleAttr);
        SkinCompatBackgroundHelper skinCompatBackgroundHelper2 = this.mSkinCompatBackgroundHelper;
        SkinCompatBackgroundHelper skinCompatBackgroundHelper3 = null;
        if (skinCompatBackgroundHelper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSkinCompatBackgroundHelper");
            skinCompatBackgroundHelper2 = null;
        }
        skinCompatBackgroundHelper2.onSetBackgroundResource(this.mLeftIconId);
        SkinCompatBackgroundHelper skinCompatBackgroundHelper4 = new SkinCompatBackgroundHelper(this.mIvRightIcon);
        this.mSkinCompatBackgroundHelper1 = skinCompatBackgroundHelper4;
        skinCompatBackgroundHelper4.loadFromAttributes(attrs, defStyleAttr);
        SkinCompatBackgroundHelper skinCompatBackgroundHelper5 = this.mSkinCompatBackgroundHelper1;
        if (skinCompatBackgroundHelper5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSkinCompatBackgroundHelper1");
        } else {
            skinCompatBackgroundHelper3 = skinCompatBackgroundHelper5;
        }
        skinCompatBackgroundHelper3.onSetBackgroundResource(this.mRightIconId);
    }

    @Nullable
    /* JADX INFO: renamed from: getmRootLayout, reason: from getter */
    public final ConstraintLayout getMRootLayout() {
        return this.mRootLayout;
    }

    public final void setChecked(boolean checked) {
        QSwitchCompat qSwitchCompat = this.mRightIcon_switch;
        Intrinsics.checkNotNull(qSwitchCompat);
        qSwitchCompat.setChecked(checked);
    }

    public final void setErrorIcon(boolean flag) {
        if (flag) {
            ViewKt.visible(this.mErrorIcon);
        } else {
            ViewKt.gone(this.mErrorIcon);
        }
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

    public final void setRightIconGone() {
        ImageView imageView = this.mIvRightIcon;
        Intrinsics.checkNotNull(imageView);
        imageView.setVisibility(8);
    }

    public final void setRightText(@Nullable String info) {
        TextView textView = this.mTvRightText;
        Intrinsics.checkNotNull(textView);
        textView.setText(info);
    }

    public final void setmOnLSettingItemClick(@Nullable OnLSettingItemClick mOnLSettingItemClick) {
        this.mOnLSettingItemClick = mOnLSettingItemClick;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QSettingItem(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        NumberExt numberExt = NumberExt.a;
        this.marginStart = numberExt.getDp(20);
        this.marginEnd = numberExt.getDp(20);
        getCustomStyle(context, attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QSettingItem(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        NumberExt numberExt = NumberExt.a;
        this.marginStart = numberExt.getDp(20);
        this.marginEnd = numberExt.getDp(20);
        getCustomStyle(context, attributeSet, i);
    }
}
