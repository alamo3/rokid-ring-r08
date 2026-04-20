package skin.support.widget;

import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.core.widget.ImageViewCompat;
import skin.support.R;
import skin.support.content.res.SkinCompatResources;
import skin.support.content.res.SkinCompatVectorResources;

/* JADX INFO: loaded from: classes5.dex */
public class SkinCompatImageHelper extends SkinCompatHelper {
    public final ImageView a;
    public int b = 0;
    public int c = 0;
    public int d = 0;

    public SkinCompatImageHelper(ImageView imageView) {
        this.a = imageView;
    }

    @Override // skin.support.widget.SkinCompatHelper
    public void applySkin() {
        Drawable drawableCompat;
        int iCheckResourceId = SkinCompatHelper.checkResourceId(this.c);
        this.c = iCheckResourceId;
        if (iCheckResourceId != 0) {
            Drawable drawableCompat2 = SkinCompatVectorResources.getDrawableCompat(this.a.getContext(), this.c);
            if (drawableCompat2 != null) {
                this.a.setImageDrawable(drawableCompat2);
            }
        } else {
            int iCheckResourceId2 = SkinCompatHelper.checkResourceId(this.b);
            this.b = iCheckResourceId2;
            if (iCheckResourceId2 != 0 && (drawableCompat = SkinCompatVectorResources.getDrawableCompat(this.a.getContext(), this.b)) != null) {
                this.a.setImageDrawable(drawableCompat);
            }
        }
        int iCheckResourceId3 = SkinCompatHelper.checkResourceId(this.d);
        this.d = iCheckResourceId3;
        if (iCheckResourceId3 != 0) {
            ImageViewCompat.setImageTintList(this.a, SkinCompatResources.getColorStateList(this.a.getContext(), this.d));
        }
    }

    public void loadFromAttributes(AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = null;
        try {
            typedArrayObtainStyledAttributes = this.a.getContext().obtainStyledAttributes(attributeSet, R.styleable.SkinCompatImageView, i, 0);
            this.b = typedArrayObtainStyledAttributes.getResourceId(R.styleable.SkinCompatImageView_android_src, 0);
            this.c = typedArrayObtainStyledAttributes.getResourceId(R.styleable.SkinCompatImageView_srcCompat, 0);
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.SkinCompatImageView_tint, 0);
            this.d = resourceId;
            if (resourceId == 0) {
                this.d = typedArrayObtainStyledAttributes.getResourceId(R.styleable.SkinCompatImageView_android_tint, 0);
            }
            typedArrayObtainStyledAttributes.recycle();
            applySkin();
        } catch (Throwable th) {
            if (typedArrayObtainStyledAttributes != null) {
                typedArrayObtainStyledAttributes.recycle();
            }
            throw th;
        }
    }

    public void setImageResource(int i) {
        this.b = i;
        this.c = 0;
        applySkin();
    }
}
