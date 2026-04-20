package com.qcwireless.smart.ui.base.view;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.ConstraintRadioGroup;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import skin.support.content.res.SkinCompatResources;
import skin.support.widget.SkinCompatHelper;
import skin.support.widget.SkinCompatSupportable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002:\u0001BB\u001b\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0018\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000bH\u0016¢\u0006\u0004\b \u0010\u001bR$\u0010(\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010.\u001a\u00020\u00142\u0006\u0010)\u001a\u00020\u00148\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R$\u00101\u001a\u00020\u00142\u0006\u0010)\u001a\u00020\u00148\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b/\u0010+\u001a\u0004\b0\u0010-R(\u00107\u001a\u0004\u0018\u0001022\b\u0010)\u001a\u0004\u0018\u0001028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R(\u0010:\u001a\u0004\u0018\u0001022\b\u0010)\u001a\u0004\u0018\u0001028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b8\u00104\u001a\u0004\b9\u00106R\u0018\u0010=\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010?\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010+R\u0016\u0010A\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010+¨\u0006C"}, d2 = {"Lcom/qcwireless/smart/ui/base/view/ConstraintRadioGroup;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lskin/support/widget/SkinCompatSupportable;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/content/res/TypedArray;", "typedArray", "", "setTypedArray", "(Landroid/content/res/TypedArray;)V", "Landroid/widget/CompoundButton;", "compoundButton", "setCheckedButton", "(Landroid/widget/CompoundButton;)V", "Landroid/view/View;", "child", "", "index", "Landroid/view/ViewGroup$LayoutParams;", "params", "addView", "(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V", "onFinishInflate", "()V", "", "checked", "setCheckedStateForView", "(Landroid/widget/CompoundButton;Z)V", "applySkin", "Lcom/qcwireless/smart/ui/base/view/ConstraintRadioGroup$OnCheckedChangeListener;", "A", "Lcom/qcwireless/smart/ui/base/view/ConstraintRadioGroup$OnCheckedChangeListener;", "getCheckedChangeListener", "()Lcom/qcwireless/smart/ui/base/view/ConstraintRadioGroup$OnCheckedChangeListener;", "setCheckedChangeListener", "(Lcom/qcwireless/smart/ui/base/view/ConstraintRadioGroup$OnCheckedChangeListener;)V", "checkedChangeListener", "<set-?>", "B", "I", "getSelectedTextColor", "()I", "selectedTextColor", "C", "getUnSelectedTextColor", "unSelectedTextColor", "Landroid/graphics/Typeface;", "D", "Landroid/graphics/Typeface;", "getSelectedTextTypeface", "()Landroid/graphics/Typeface;", "selectedTextTypeface", "E", "getUnSelectedTextTypeface", "unSelectedTextTypeface", "F", "Landroid/widget/CompoundButton;", "checkedButton", "G", "unSelectedTextColorId", "H", "selectedTextColorId", "OnCheckedChangeListener", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConstraintRadioGroup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConstraintRadioGroup.kt\ncom/qcwireless/smart/ui/base/view/ConstraintRadioGroup\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,166:1\n1#2:167\n*E\n"})
public final class ConstraintRadioGroup extends ConstraintLayout implements SkinCompatSupportable {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public OnCheckedChangeListener checkedChangeListener;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public int selectedTextColor;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public int unSelectedTextColor;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public Typeface selectedTextTypeface;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public Typeface unSelectedTextTypeface;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public CompoundButton checkedButton;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public int unSelectedTextColorId;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public int selectedTextColorId;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/qcwireless/smart/ui/base/view/ConstraintRadioGroup$OnCheckedChangeListener;", "", "onCheckedChanged", "", "group", "Lcom/qcwireless/smart/ui/base/view/ConstraintRadioGroup;", "checkedButton", "Landroid/widget/CompoundButton;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface OnCheckedChangeListener {
        void onCheckedChanged(@NotNull ConstraintRadioGroup group, @NotNull CompoundButton checkedButton);
    }

    public /* synthetic */ ConstraintRadioGroup(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addView$lambda$0(ConstraintRadioGroup this$0, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(compoundButton);
        this$0.setCheckedButton(compoundButton);
    }

    private final void setCheckedButton(CompoundButton compoundButton) {
        if (Intrinsics.areEqual(this.checkedButton, compoundButton)) {
            return;
        }
        OnCheckedChangeListener onCheckedChangeListener = this.checkedChangeListener;
        if (onCheckedChangeListener != null) {
            onCheckedChangeListener.onCheckedChanged(this, compoundButton);
        }
        setCheckedStateForView(compoundButton, true);
        CompoundButton compoundButton2 = this.checkedButton;
        if (compoundButton2 != null) {
            setCheckedStateForView(compoundButton2, false);
        }
        this.checkedButton = compoundButton;
    }

    private final void setTypedArray(TypedArray typedArray) {
        this.selectedTextColor = typedArray.getColor(R.styleable.ConstraintRadioGroup_selected_text_color, -16777216);
        this.unSelectedTextColor = typedArray.getColor(R.styleable.ConstraintRadioGroup_unSelected_text_color, -16777216);
        this.unSelectedTextColorId = typedArray.getResourceId(R.styleable.ConstraintRadioGroup_unSelected_text_color, 0);
        this.selectedTextColorId = typedArray.getResourceId(R.styleable.ConstraintRadioGroup_selected_text_color, 0);
        try {
            this.selectedTextTypeface = typedArray.getFont(R.styleable.ConstraintRadioGroup_selected_font);
            this.unSelectedTextTypeface = typedArray.getFont(R.styleable.ConstraintRadioGroup_unSelected_font);
        } catch (Resources.NotFoundException e) {
            e.printStackTrace();
        }
        typedArray.recycle();
        applySkin();
    }

    @Override // android.view.ViewGroup
    public void addView(@Nullable View child, int index, @Nullable ViewGroup.LayoutParams params) {
        if (child instanceof CompoundButton) {
            CompoundButton compoundButton = (CompoundButton) child;
            if (compoundButton.isChecked()) {
                this.checkedButton = compoundButton;
            }
            setCheckedStateForView(compoundButton, false);
            compoundButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.realsil.sdk.bbpro.z4.c
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton2, boolean z) {
                    ConstraintRadioGroup.addView$lambda$0(this.a, compoundButton2, z);
                }
            });
        }
        super.addView(child, index, params);
    }

    @Override // skin.support.widget.SkinCompatSupportable
    public void applySkin() {
        int iCheckResourceId = SkinCompatHelper.checkResourceId(this.selectedTextColorId);
        if (iCheckResourceId != 0) {
            this.selectedTextColor = SkinCompatResources.getColor(getContext(), iCheckResourceId);
        }
        int iCheckResourceId2 = SkinCompatHelper.checkResourceId(this.unSelectedTextColorId);
        if (iCheckResourceId2 != 0) {
            this.unSelectedTextColor = SkinCompatResources.getColor(getContext(), iCheckResourceId2);
        }
        try {
            CompoundButton compoundButton = this.checkedButton;
            if (compoundButton != null) {
                setCheckedButton(compoundButton);
            }
        } catch (Exception unused) {
        }
    }

    @Nullable
    public final OnCheckedChangeListener getCheckedChangeListener() {
        return this.checkedChangeListener;
    }

    public final int getSelectedTextColor() {
        return this.selectedTextColor;
    }

    @Nullable
    public final Typeface getSelectedTextTypeface() {
        return this.selectedTextTypeface;
    }

    public final int getUnSelectedTextColor() {
        return this.unSelectedTextColor;
    }

    @Nullable
    public final Typeface getUnSelectedTextTypeface() {
        return this.unSelectedTextTypeface;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        CompoundButton compoundButton = this.checkedButton;
        if (compoundButton != null) {
            setCheckedStateForView(compoundButton, true);
        }
    }

    public final void setCheckedChangeListener(@Nullable OnCheckedChangeListener onCheckedChangeListener) {
        this.checkedChangeListener = onCheckedChangeListener;
    }

    public final void setCheckedStateForView(@NotNull CompoundButton compoundButton, boolean checked) {
        Intrinsics.checkNotNullParameter(compoundButton, "compoundButton");
        if (checked) {
            compoundButton.setTypeface(this.selectedTextTypeface);
            compoundButton.setTextColor(this.selectedTextColor);
        } else {
            compoundButton.setTypeface(this.unSelectedTextTypeface);
            compoundButton.setTextColor(this.unSelectedTextColor);
        }
        compoundButton.setChecked(checked);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstraintRadioGroup(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.selectedTextColor = -16777216;
        this.unSelectedTextColor = -16777216;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ConstraintRadioGroup);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        setTypedArray(typedArrayObtainStyledAttributes);
    }
}
