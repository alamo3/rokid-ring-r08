package skin.support.widget;

import android.annotation.TargetApi;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.RequiresApi;
import skin.support.R;
import skin.support.content.res.SkinCompatVectorResources;

/* JADX INFO: loaded from: classes5.dex */
@RequiresApi(17)
@TargetApi(17)
public class SkinCompatTextHelperV17 extends SkinCompatTextHelper {
    public int h;
    public int i;

    public SkinCompatTextHelperV17(TextView textView) {
        super(textView);
        this.h = 0;
        this.i = 0;
    }

    @Override // skin.support.widget.SkinCompatTextHelper
    public void applyCompoundDrawablesRelativeResource() {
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
        Drawable drawableCompat5 = this.h != 0 ? SkinCompatVectorResources.getDrawableCompat(this.a.getContext(), this.h) : null;
        if (drawableCompat5 != null) {
            drawableCompat = drawableCompat5;
        }
        Drawable drawableCompat6 = this.i != 0 ? SkinCompatVectorResources.getDrawableCompat(this.a.getContext(), this.i) : null;
        if (drawableCompat6 != null) {
            drawableCompat3 = drawableCompat6;
        }
        if (this.e == 0 && this.g == 0 && this.f == 0 && this.d == 0 && this.h == 0 && this.i == 0) {
            return;
        }
        this.a.setCompoundDrawablesWithIntrinsicBounds(drawableCompat, drawableCompat2, drawableCompat3, drawableCompat4);
    }

    @Override // skin.support.widget.SkinCompatTextHelper
    public void loadFromAttributes(AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = this.a.getContext().obtainStyledAttributes(attributeSet, R.styleable.SkinCompatTextHelper, i, 0);
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.SkinCompatTextHelper_android_drawableStart)) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.SkinCompatTextHelper_android_drawableStart, 0);
            this.h = resourceId;
            this.h = SkinCompatHelper.checkResourceId(resourceId);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.SkinCompatTextHelper_android_drawableEnd)) {
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.SkinCompatTextHelper_android_drawableEnd, 0);
            this.i = resourceId2;
            this.i = SkinCompatHelper.checkResourceId(resourceId2);
        }
        typedArrayObtainStyledAttributes.recycle();
        super.loadFromAttributes(attributeSet, i);
    }

    @Override // skin.support.widget.SkinCompatTextHelper
    public void onSetCompoundDrawablesRelativeWithIntrinsicBounds(@DrawableRes int i, @DrawableRes int i2, @DrawableRes int i3, @DrawableRes int i4) {
        this.h = i;
        this.g = i2;
        this.i = i3;
        this.d = i4;
        applyCompoundDrawablesRelativeResource();
    }
}
