package skin.support.design.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import skin.support.content.res.SkinCompatResources;
import skin.support.widget.SkinCompatHelper;
import skin.support.widget.SkinCompatImageHelper;
import skin.support.widget.SkinCompatSupportable;

/* JADX INFO: loaded from: classes5.dex */
public class SkinMaterialFloatingActionButton extends FloatingActionButton implements SkinCompatSupportable {
    public int s;
    public int t;
    public SkinCompatImageHelper u;

    public SkinMaterialFloatingActionButton(Context context) {
        this(context, null);
    }

    private void applyBackgroundTintResource() {
        int iCheckResourceId = SkinCompatHelper.checkResourceId(this.t);
        this.t = iCheckResourceId;
        if (iCheckResourceId != 0) {
            setBackgroundTintList(SkinCompatResources.getColorStateList(getContext(), this.t));
        }
    }

    private void applyRippleColorResource() {
        int iCheckResourceId = SkinCompatHelper.checkResourceId(this.s);
        this.s = iCheckResourceId;
        if (iCheckResourceId != 0) {
            setRippleColor(SkinCompatResources.getColor(getContext(), this.s));
        }
    }

    @Override // skin.support.widget.SkinCompatSupportable
    public void applySkin() {
        applyBackgroundTintResource();
        applyRippleColorResource();
        SkinCompatImageHelper skinCompatImageHelper = this.u;
        if (skinCompatImageHelper != null) {
            skinCompatImageHelper.applySkin();
        }
    }

    public SkinMaterialFloatingActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SkinMaterialFloatingActionButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.s = 0;
        this.t = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.FloatingActionButton, i, R.style.Widget_Design_FloatingActionButton);
        this.t = typedArrayObtainStyledAttributes.getResourceId(R.styleable.FloatingActionButton_backgroundTint, 0);
        this.s = typedArrayObtainStyledAttributes.getResourceId(R.styleable.FloatingActionButton_rippleColor, 0);
        typedArrayObtainStyledAttributes.recycle();
        applyBackgroundTintResource();
        applyRippleColorResource();
        SkinCompatImageHelper skinCompatImageHelper = new SkinCompatImageHelper(this);
        this.u = skinCompatImageHelper;
        skinCompatImageHelper.loadFromAttributes(attributeSet, i);
    }
}
