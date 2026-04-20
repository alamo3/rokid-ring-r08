package skin.support.widget;

import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.appcompat.R;
import androidx.core.widget.CompoundButtonCompat;
import skin.support.content.res.SkinCompatResources;
import skin.support.content.res.SkinCompatVectorResources;

/* JADX INFO: loaded from: classes5.dex */
public class SkinCompatCompoundButtonHelper extends SkinCompatHelper {
    public final CompoundButton a;
    public int b = 0;
    public int c = 0;

    public SkinCompatCompoundButtonHelper(CompoundButton compoundButton) {
        this.a = compoundButton;
    }

    @Override // skin.support.widget.SkinCompatHelper
    public void applySkin() {
        int iCheckResourceId = SkinCompatHelper.checkResourceId(this.b);
        this.b = iCheckResourceId;
        if (iCheckResourceId != 0) {
            CompoundButton compoundButton = this.a;
            compoundButton.setButtonDrawable(SkinCompatVectorResources.getDrawableCompat(compoundButton.getContext(), this.b));
        }
        int iCheckResourceId2 = SkinCompatHelper.checkResourceId(this.c);
        this.c = iCheckResourceId2;
        if (iCheckResourceId2 != 0) {
            CompoundButton compoundButton2 = this.a;
            CompoundButtonCompat.setButtonTintList(compoundButton2, SkinCompatResources.getColorStateList(compoundButton2.getContext(), this.c));
        }
    }

    public void loadFromAttributes(AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = this.a.getContext().obtainStyledAttributes(attributeSet, R.styleable.CompoundButton, i, 0);
        try {
            if (typedArrayObtainStyledAttributes.hasValue(R.styleable.CompoundButton_android_button)) {
                this.b = typedArrayObtainStyledAttributes.getResourceId(R.styleable.CompoundButton_android_button, 0);
            }
            if (typedArrayObtainStyledAttributes.hasValue(R.styleable.CompoundButton_buttonTint)) {
                this.c = typedArrayObtainStyledAttributes.getResourceId(R.styleable.CompoundButton_buttonTint, 0);
            }
            typedArrayObtainStyledAttributes.recycle();
            applySkin();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public void setButtonDrawable(int i) {
        this.b = i;
        applySkin();
    }
}
