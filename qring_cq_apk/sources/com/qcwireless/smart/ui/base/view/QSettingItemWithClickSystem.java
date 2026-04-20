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
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.ui.base.ext.NumberExt;
import com.qcwireless.smart.ui.base.ext.ViewExt;
import com.qcwireless.smart.ui.base.view.QSettingItemWithClickSystem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import skin.support.content.res.SkinCompatResources;
import skin.support.widget.SkinCompatBackgroundHelper;
import skin.support.widget.SkinCompatHelper;
import skin.support.widget.SkinCompatSupportable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u007fB\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tB#\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0013\u0010\u0006J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0012J\u0017\u0010\u0018\u001a\u00020\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u001e\u0010\fJ\u000f\u0010\u001f\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\u00020\r2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\r2\b\u0010&\u001a\u0004\u0018\u00010%¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\r2\b\u0010&\u001a\u0004\u0018\u00010%¢\u0006\u0004\b)\u0010(J\u0017\u0010*\u001a\u00020\r2\b\u0010&\u001a\u0004\u0018\u00010%¢\u0006\u0004\b*\u0010(J\u0015\u0010,\u001a\u00020\r2\u0006\u0010+\u001a\u00020!¢\u0006\u0004\b,\u0010$J\u0015\u0010-\u001a\u00020\r2\u0006\u0010+\u001a\u00020!¢\u0006\u0004\b-\u0010$J\u0015\u00100\u001a\u00020\r2\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\rH\u0016¢\u0006\u0004\b2\u0010\u000fR\u0018\u00105\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00107\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00104R\u0018\u0010:\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010<\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00109R\u0016\u0010?\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010B\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010AR\u0016\u0010D\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010>R\u0018\u0010G\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010J\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010IR\u0018\u0010L\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010IR\u0018\u0010N\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010IR\u0018\u0010R\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010V\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010X\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010>R\u0018\u0010\\\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0018\u0010^\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010UR\u0018\u0010b\u001a\u0004\u0018\u00010_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010f\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010\u0010\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010>R\u0016\u0010j\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0016\u0010n\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010>R\u0016\u0010p\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010>R\u0016\u0010r\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010>R\u0016\u0010t\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010>R\u0016\u0010v\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010>R\u0016\u0010x\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010>R\u0016\u0010|\u001a\u00020y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bz\u0010{R\u0016\u0010~\u001a\u00020y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b}\u0010{¨\u0006\u0080\u0001"}, d2 = {"Lcom/qcwireless/smart/ui/base/view/QSettingItemWithClickSystem;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lskin/support/widget/SkinCompatSupportable;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "applyTopBarBackgroundColor", "()V", "mRightStyle", "switchRightStyle", "(I)V", "initView", "id", "clickOn", "Lcom/qcwireless/smart/ui/base/view/QSettingItemWithClickSystem$OnLSettingItemWithClickSystem;", "mOnLSettingItemClick", "setmOnLSettingItemWithClick", "(Lcom/qcwireless/smart/ui/base/view/QSettingItemWithClickSystem$OnLSettingItemWithClickSystem;)V", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "mOnCheckChangeListener", "setQSettingItemCheckListener", "(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V", "getCustomStyle", "getmRootLayout", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "", "visible", "setUnderLineVisible", "(Z)V", "", "info", "setLeftText", "(Ljava/lang/String;)V", "setLeftSubText", "setRightText", "checked", "setChecked", "setCheckedAble", "Landroid/graphics/drawable/Drawable;", "drawable", "setLeftIcon", "(Landroid/graphics/drawable/Drawable;)V", "applySkin", "A", "Ljava/lang/String;", "mLeftSubText", "B", "mLeftText", "C", "Landroid/graphics/drawable/Drawable;", "mLeftIcon", "D", "mRightIcon", "E", "I", "mTextColor", "", "F", "mRightTextSize", "G", "mRightTextColor", "H", "Landroidx/constraintlayout/widget/ConstraintLayout;", "mRootLayout", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "mTvLeftText", "J", "mTvLeftSubText", "K", "mTvRightText", "Landroid/view/View;", "L", "Landroid/view/View;", "mUnderLine", "Landroid/widget/ImageView;", "M", "Landroid/widget/ImageView;", "mIvLeftIcon", "N", "mLeftIconSzie", "Landroid/widget/FrameLayout;", "O", "Landroid/widget/FrameLayout;", "mRightLayout", "P", "mIvRightIcon", "Landroidx/appcompat/widget/AppCompatCheckBox;", "Q", "Landroidx/appcompat/widget/AppCompatCheckBox;", "mRightIcon_check", "Lcom/qcwireless/smart/ui/base/view/QSwitchCompat;", "R", "Lcom/qcwireless/smart/ui/base/view/QSwitchCompat;", "mRightIcon_switch", "S", "T", "Z", "mChecked", "U", "Lcom/qcwireless/smart/ui/base/view/QSettingItemWithClickSystem$OnLSettingItemWithClickSystem;", "V", "mLeftTextColorId", "W", "mLeftIconId", "a0", "mRightIconId", "b0", "mRightTextColorId", "c0", "marginStart", "d0", "marginEnd", "Lskin/support/widget/SkinCompatBackgroundHelper;", "e0", "Lskin/support/widget/SkinCompatBackgroundHelper;", "mSkinCompatBackgroundHelper", "f0", "mSkinCompatBackgroundHelper1", "OnLSettingItemWithClickSystem", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class QSettingItemWithClickSystem extends ConstraintLayout implements SkinCompatSupportable {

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
    public int mLeftIconSzie;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public FrameLayout mRightLayout;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public ImageView mIvRightIcon;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    public AppCompatCheckBox mRightIcon_check;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    public QSwitchCompat mRightIcon_switch;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    public int mRightStyle;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    public boolean mChecked;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    public OnLSettingItemWithClickSystem mOnLSettingItemClick;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    public int mLeftTextColorId;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    public int mLeftIconId;

    /* JADX INFO: renamed from: a0, reason: from kotlin metadata */
    public int mRightIconId;

    /* JADX INFO: renamed from: b0, reason: from kotlin metadata */
    public int mRightTextColorId;

    /* JADX INFO: renamed from: c0, reason: from kotlin metadata */
    public int marginStart;

    /* JADX INFO: renamed from: d0, reason: from kotlin metadata */
    public int marginEnd;

    /* JADX INFO: renamed from: e0, reason: from kotlin metadata */
    public SkinCompatBackgroundHelper mSkinCompatBackgroundHelper;

    /* JADX INFO: renamed from: f0, reason: from kotlin metadata */
    public SkinCompatBackgroundHelper mSkinCompatBackgroundHelper1;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/qcwireless/smart/ui/base/view/QSettingItemWithClickSystem$OnLSettingItemWithClickSystem;", "", "click", "", "id", "", "isChecked", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface OnLSettingItemWithClickSystem {
        void click(int id, boolean isChecked);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QSettingItemWithClickSystem(@NotNull Context context) {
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
        if (i != 2) {
            if (i == 3 && (onLSettingItemWithClickSystem = this.mOnLSettingItemClick) != null) {
                Intrinsics.checkNotNull(onLSettingItemWithClickSystem);
                onLSettingItemWithClickSystem.click(id, this.mChecked);
                return;
            }
            return;
        }
        AppCompatCheckBox appCompatCheckBox = this.mRightIcon_check;
        Intrinsics.checkNotNull(appCompatCheckBox);
        Intrinsics.checkNotNull(this.mRightIcon_check);
        appCompatCheckBox.setChecked(!r0.isChecked());
        AppCompatCheckBox appCompatCheckBox2 = this.mRightIcon_check;
        Intrinsics.checkNotNull(appCompatCheckBox2);
        this.mChecked = appCompatCheckBox2.isChecked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getCustomStyle$lambda$0(QSettingItemWithClickSystem this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.clickOn(view.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getCustomStyle$lambda$1(QSettingItemWithClickSystem this$0, CompoundButton compoundButton, boolean z) {
        OnLSettingItemWithClickSystem onLSettingItemWithClickSystem;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (compoundButton.isPressed() && (onLSettingItemWithClickSystem = this$0.mOnLSettingItemClick) != null) {
            Intrinsics.checkNotNull(onLSettingItemWithClickSystem);
            onLSettingItemWithClickSystem.click(compoundButton.getId(), z);
        }
    }

    private final void initView(Context context) {
        View viewInflate = View.inflate(context, R.layout.qc_device_item_with_click_system, this);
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
            } else if (index == R.styleable.QSettingView_leftIcon) {
                this.mLeftIcon = typedArrayObtainStyledAttributes.getDrawable(index);
                this.mLeftIconId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.QSettingView_leftIcon, 0);
                if (this.mLeftIcon != null) {
                    ImageView imageView = this.mIvLeftIcon;
                    Intrinsics.checkNotNull(imageView);
                    imageView.setVisibility(0);
                }
            } else if (index == R.styleable.QSettingView_underLineMarginStart) {
                this.marginStart = (int) typedArrayObtainStyledAttributes.getDimension(index, NumberExt.a.getDp(20));
            } else if (index == R.styleable.QSettingView_underLineMarginEnd) {
                this.marginEnd = (int) typedArrayObtainStyledAttributes.getDimension(index, NumberExt.a.getDp(20));
            } else if (index == R.styleable.QSettingView_leftIconSize) {
                this.mLeftIconSzie = (int) typedArrayObtainStyledAttributes.getDimension(index, 16.0f);
                ImageView imageView2 = this.mIvLeftIcon;
                Intrinsics.checkNotNull(imageView2);
                ViewGroup.LayoutParams layoutParams = imageView2.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                int i2 = this.mLeftIconSzie;
                ((ViewGroup.MarginLayoutParams) layoutParams2).width = i2;
                ((ViewGroup.MarginLayoutParams) layoutParams2).height = i2;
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
            } else if (index == R.styleable.QSettingView_rightIcon) {
                this.mRightIcon = typedArrayObtainStyledAttributes.getDrawable(index);
                this.mRightIconId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.QSettingView_rightIcon, 0);
            } else if (index == R.styleable.QSettingView_LtextSize) {
                float f = typedArrayObtainStyledAttributes.getFloat(index, 16.0f);
                TextView textView5 = this.mTvLeftText;
                Intrinsics.checkNotNull(textView5);
                textView5.setTextSize(f);
            } else if (index == R.styleable.QSettingView_LSubtextSize) {
                float f2 = typedArrayObtainStyledAttributes.getFloat(index, 8.0f);
                TextView textView6 = this.mTvLeftSubText;
                Intrinsics.checkNotNull(textView6);
                textView6.setTextSize(f2);
            } else {
                int i3 = R.styleable.QSettingView_LtextColor;
                if (index == i3) {
                    this.mLeftTextColorId = typedArrayObtainStyledAttributes.getResourceId(i3, 0);
                    this.mTextColor = typedArrayObtainStyledAttributes.getColor(index, -3355444);
                    TextView textView7 = this.mTvLeftText;
                    Intrinsics.checkNotNull(textView7);
                    textView7.setTextColor(this.mTextColor);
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
                } else if (index == R.styleable.QSettingView_isShowSubTitle) {
                    if (typedArrayObtainStyledAttributes.getBoolean(index, false)) {
                        TextView textView8 = this.mTvLeftSubText;
                        Intrinsics.checkNotNull(textView8);
                        textView8.setVisibility(0);
                    }
                } else if (index == R.styleable.QSettingView_isShowRightText) {
                    if (typedArrayObtainStyledAttributes.getBoolean(index, false)) {
                        TextView textView9 = this.mTvRightText;
                        Intrinsics.checkNotNull(textView9);
                        textView9.setVisibility(0);
                    }
                } else if (index == R.styleable.QSettingView_rightText) {
                    TextView textView10 = this.mTvRightText;
                    Intrinsics.checkNotNull(textView10);
                    textView10.setText(typedArrayObtainStyledAttributes.getString(index));
                } else if (index == R.styleable.QSettingView_rightTextSize) {
                    this.mRightTextSize = typedArrayObtainStyledAttributes.getFloat(index, 14.0f);
                    TextView textView11 = this.mTvRightText;
                    Intrinsics.checkNotNull(textView11);
                    textView11.setTextSize(this.mRightTextSize);
                } else {
                    int i4 = R.styleable.QSettingView_rightTextColor;
                    if (index == i4) {
                        this.mRightTextColorId = typedArrayObtainStyledAttributes.getResourceId(i4, 0);
                        this.mRightTextColor = typedArrayObtainStyledAttributes.getColor(index, -7829368);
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
        constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.z4.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                QSettingItemWithClickSystem.getCustomStyle$lambda$0(this.a, view4);
            }
        });
        AppCompatCheckBox appCompatCheckBox = this.mRightIcon_check;
        Intrinsics.checkNotNull(appCompatCheckBox);
        appCompatCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.realsil.sdk.bbpro.z4.u
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                QSettingItemWithClickSystem.getCustomStyle$lambda$1(this.a, compoundButton, z);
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

    public final void setCheckedAble(boolean checked) {
        QSwitchCompat qSwitchCompat = this.mRightIcon_switch;
        Intrinsics.checkNotNull(qSwitchCompat);
        qSwitchCompat.setClickable(checked);
    }

    public final void setLeftIcon(@NotNull Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        RequestBuilder requestBuilderOverride = Glide.with(getContext()).load(drawable).override(90, 90);
        ImageView imageView = this.mIvLeftIcon;
        Intrinsics.checkNotNull(imageView);
        requestBuilderOverride.into(imageView);
        ViewKt.visible(this.mIvLeftIcon);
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

    public final void setRightText(@Nullable String info) {
        TextView textView = this.mTvRightText;
        Intrinsics.checkNotNull(textView);
        textView.setText(info);
    }

    public final void setUnderLineVisible(boolean visible) {
        if (visible) {
            ViewKt.visible(this.mUnderLine);
        } else {
            ViewKt.gone(this.mUnderLine);
        }
    }

    public final void setmOnLSettingItemWithClick(@Nullable OnLSettingItemWithClickSystem mOnLSettingItemClick) {
        this.mOnLSettingItemClick = mOnLSettingItemClick;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QSettingItemWithClickSystem(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        NumberExt numberExt = NumberExt.a;
        this.marginStart = numberExt.getDp(20);
        this.marginEnd = numberExt.getDp(20);
        getCustomStyle(context, attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QSettingItemWithClickSystem(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        NumberExt numberExt = NumberExt.a;
        this.marginStart = numberExt.getDp(20);
        this.marginEnd = numberExt.getDp(20);
        getCustomStyle(context, attributeSet, i);
    }
}
