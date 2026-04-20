package skin.support.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import skin.support.R;
import skin.support.content.res.SkinCompatResources;
import skin.support.content.res.SkinCompatVectorResources;

/* JADX INFO: loaded from: classes5.dex */
public class SkinCompatTextHelper extends SkinCompatHelper {
    public final TextView a;
    public int b = 0;
    public int c = 0;
    public int d = 0;
    public int e = 0;
    public int f = 0;
    public int g = 0;

    public SkinCompatTextHelper(TextView textView) {
        this.a = textView;
    }

    private void applyTextColorHintResource() {
        int iCheckResourceId = SkinCompatHelper.checkResourceId(this.c);
        this.c = iCheckResourceId;
        if (iCheckResourceId != 0) {
            try {
                this.a.setHintTextColor(SkinCompatResources.getColorStateList(this.a.getContext(), this.c));
            } catch (Exception unused) {
            }
        }
    }

    private void applyTextColorResource() {
        int iCheckResourceId = SkinCompatHelper.checkResourceId(this.b);
        this.b = iCheckResourceId;
        if (iCheckResourceId != 0) {
            try {
                this.a.setTextColor(SkinCompatResources.getColorStateList(this.a.getContext(), this.b));
            } catch (Exception unused) {
            }
        }
    }

    public static SkinCompatTextHelper create(TextView textView) {
        return new SkinCompatTextHelperV17(textView);
    }

    public void applyCompoundDrawablesRelativeResource() {
        applyCompoundDrawablesResource();
    }

    public void applyCompoundDrawablesResource() {
        int iCheckResourceId = SkinCompatHelper.checkResourceId(this.e);
        this.e = iCheckResourceId;
        Drawable drawableCompat = iCheckResourceId != 0 ? SkinCompatVectorResources.getDrawableCompat(this.a.getContext(), this.e) : null;
        int iCheckResourceId2 = SkinCompatHelper.checkResourceId(this.g);
        this.g = iCheckResourceId2;
        Drawable drawableCompat2 = iCheckResourceId2 != 0 ? SkinCompatVectorResources.getDrawableCompat(this.a.getContext(), this.g) : null;
        int iCheckResourceId3 = SkinCompatHelper.checkResourceId(this.f);
        this.f = iCheckResourceId3;
        Drawable drawableCompat3 = iCheckResourceId3 != 0 ? SkinCompatVectorResources.getDrawableCompat(this.a.getContext(), this.f) : null;
        int iCheckResourceId4 = SkinCompatHelper.checkResourceId(this.d);
        this.d = iCheckResourceId4;
        Drawable drawableCompat4 = iCheckResourceId4 != 0 ? SkinCompatVectorResources.getDrawableCompat(this.a.getContext(), this.d) : null;
        if (this.e == 0 && this.g == 0 && this.f == 0 && this.d == 0) {
            return;
        }
        this.a.setCompoundDrawablesWithIntrinsicBounds(drawableCompat, drawableCompat2, drawableCompat3, drawableCompat4);
    }

    @Override // skin.support.widget.SkinCompatHelper
    public void applySkin() {
        applyCompoundDrawablesRelativeResource();
        applyTextColorResource();
        applyTextColorHintResource();
    }

    public int getTextColorResId() {
        return this.b;
    }

    public void loadFromAttributes(AttributeSet attributeSet, int i) {
        Context context = this.a.getContext();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.SkinCompatTextHelper, i, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.SkinCompatTextHelper_android_textAppearance, 0);
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.SkinCompatTextHelper_android_drawableLeft)) {
            this.e = typedArrayObtainStyledAttributes.getResourceId(R.styleable.SkinCompatTextHelper_android_drawableLeft, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.SkinCompatTextHelper_android_drawableTop)) {
            this.g = typedArrayObtainStyledAttributes.getResourceId(R.styleable.SkinCompatTextHelper_android_drawableTop, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.SkinCompatTextHelper_android_drawableRight)) {
            this.f = typedArrayObtainStyledAttributes.getResourceId(R.styleable.SkinCompatTextHelper_android_drawableRight, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.SkinCompatTextHelper_android_drawableBottom)) {
            this.d = typedArrayObtainStyledAttributes.getResourceId(R.styleable.SkinCompatTextHelper_android_drawableBottom, 0);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (resourceId != 0) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, R.styleable.SkinTextAppearance);
            if (typedArrayObtainStyledAttributes2.hasValue(R.styleable.SkinTextAppearance_android_textColor)) {
                this.b = typedArrayObtainStyledAttributes2.getResourceId(R.styleable.SkinTextAppearance_android_textColor, 0);
            }
            if (typedArrayObtainStyledAttributes2.hasValue(R.styleable.SkinTextAppearance_android_textColorHint)) {
                this.c = typedArrayObtainStyledAttributes2.getResourceId(R.styleable.SkinTextAppearance_android_textColorHint, 0);
            }
            typedArrayObtainStyledAttributes2.recycle();
        }
        TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, R.styleable.SkinTextAppearance, i, 0);
        if (typedArrayObtainStyledAttributes3.hasValue(R.styleable.SkinTextAppearance_android_textColor)) {
            this.b = typedArrayObtainStyledAttributes3.getResourceId(R.styleable.SkinTextAppearance_android_textColor, 0);
        }
        if (typedArrayObtainStyledAttributes3.hasValue(R.styleable.SkinTextAppearance_android_textColorHint)) {
            this.c = typedArrayObtainStyledAttributes3.getResourceId(R.styleable.SkinTextAppearance_android_textColorHint, 0);
        }
        typedArrayObtainStyledAttributes3.recycle();
        applySkin();
    }

    public void onSetCompoundDrawablesRelativeWithIntrinsicBounds(@DrawableRes int i, @DrawableRes int i2, @DrawableRes int i3, @DrawableRes int i4) {
        this.e = i;
        this.g = i2;
        this.f = i3;
        this.d = i4;
        applyCompoundDrawablesRelativeResource();
    }

    public void onSetCompoundDrawablesWithIntrinsicBounds(@DrawableRes int i, @DrawableRes int i2, @DrawableRes int i3, @DrawableRes int i4) {
        this.e = i;
        this.g = i2;
        this.f = i3;
        this.d = i4;
        applyCompoundDrawablesResource();
    }

    public void onSetTextAppearance(Context context, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, R.styleable.SkinTextAppearance);
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.SkinTextAppearance_android_textColor)) {
            this.b = typedArrayObtainStyledAttributes.getResourceId(R.styleable.SkinTextAppearance_android_textColor, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.SkinTextAppearance_android_textColorHint)) {
            this.c = typedArrayObtainStyledAttributes.getResourceId(R.styleable.SkinTextAppearance_android_textColorHint, 0);
        }
        typedArrayObtainStyledAttributes.recycle();
        applyTextColorResource();
        applyTextColorHintResource();
    }
}
