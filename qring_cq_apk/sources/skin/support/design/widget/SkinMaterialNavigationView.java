package skin.support.design.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;
import androidx.annotation.DrawableRes;
import androidx.annotation.StyleRes;
import com.google.android.material.navigation.NavigationView;
import skin.support.content.res.SkinCompatResources;
import skin.support.content.res.SkinCompatThemeUtils;
import skin.support.content.res.SkinCompatV7ThemeUtils;
import skin.support.content.res.SkinCompatVectorResources;
import skin.support.widget.SkinCompatBackgroundHelper;
import skin.support.widget.SkinCompatHelper;
import skin.support.widget.SkinCompatSupportable;

/* JADX INFO: loaded from: classes5.dex */
public class SkinMaterialNavigationView extends NavigationView implements SkinCompatSupportable {
    public static final int[] A = {R.attr.state_checked};
    public static final int[] B = {-16842910};
    public int v;
    public int w;
    public int x;
    public int y;
    public SkinCompatBackgroundHelper z;

    public SkinMaterialNavigationView(Context context) {
        this(context, null);
    }

    private void applyItemBackgroundResource() {
        Drawable drawableCompat;
        int iCheckResourceId = SkinCompatHelper.checkResourceId(this.v);
        this.v = iCheckResourceId;
        if (iCheckResourceId == 0 || (drawableCompat = SkinCompatVectorResources.getDrawableCompat(getContext(), this.v)) == null) {
            return;
        }
        setItemBackground(drawableCompat);
    }

    private void applyItemIconTintResource() {
        int iCheckResourceId = SkinCompatHelper.checkResourceId(this.y);
        this.y = iCheckResourceId;
        if (iCheckResourceId != 0) {
            setItemIconTintList(SkinCompatResources.getColorStateList(getContext(), this.y));
            return;
        }
        int iCheckResourceId2 = SkinCompatHelper.checkResourceId(this.x);
        this.x = iCheckResourceId2;
        if (iCheckResourceId2 != 0) {
            setItemIconTintList(createDefaultColorStateList(R.attr.textColorSecondary));
        }
    }

    private void applyItemTextColorResource() {
        int iCheckResourceId = SkinCompatHelper.checkResourceId(this.w);
        this.w = iCheckResourceId;
        if (iCheckResourceId != 0) {
            setItemTextColor(SkinCompatResources.getColorStateList(getContext(), this.w));
            return;
        }
        int iCheckResourceId2 = SkinCompatHelper.checkResourceId(this.x);
        this.x = iCheckResourceId2;
        if (iCheckResourceId2 != 0) {
            setItemTextColor(createDefaultColorStateList(R.attr.textColorPrimary));
        }
    }

    private ColorStateList createDefaultColorStateList(int i) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateList = SkinCompatResources.getColorStateList(getContext(), typedValue.resourceId);
        int color = SkinCompatResources.getColor(getContext(), this.x);
        int defaultColor = colorStateList.getDefaultColor();
        int[] iArr = B;
        return new ColorStateList(new int[][]{iArr, A, FrameLayout.EMPTY_STATE_SET}, new int[]{colorStateList.getColorForState(iArr, defaultColor), color, defaultColor});
    }

    @Override // skin.support.widget.SkinCompatSupportable
    public void applySkin() {
        SkinCompatBackgroundHelper skinCompatBackgroundHelper = this.z;
        if (skinCompatBackgroundHelper != null) {
            skinCompatBackgroundHelper.applySkin();
        }
        applyItemIconTintResource();
        applyItemTextColorResource();
        applyItemBackgroundResource();
    }

    @Override // com.google.android.material.navigation.NavigationView
    public void setItemBackgroundResource(@DrawableRes int i) {
        super.setItemBackgroundResource(i);
        this.v = i;
        applyItemBackgroundResource();
    }

    @Override // com.google.android.material.navigation.NavigationView
    public void setItemTextAppearance(@StyleRes int i) {
        super.setItemTextAppearance(i);
        if (i != 0) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(i, skin.support.design.R.styleable.SkinTextAppearance);
            if (typedArrayObtainStyledAttributes.hasValue(skin.support.design.R.styleable.SkinTextAppearance_android_textColor)) {
                this.w = typedArrayObtainStyledAttributes.getResourceId(skin.support.design.R.styleable.SkinTextAppearance_android_textColor, 0);
            }
            typedArrayObtainStyledAttributes.recycle();
            applyItemTextColorResource();
        }
    }

    public SkinMaterialNavigationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SkinMaterialNavigationView(Context context, AttributeSet attributeSet, int i) {
        int resourceId;
        super(context, attributeSet, i);
        this.v = 0;
        this.w = 0;
        this.x = 0;
        this.y = 0;
        SkinCompatBackgroundHelper skinCompatBackgroundHelper = new SkinCompatBackgroundHelper(this);
        this.z = skinCompatBackgroundHelper;
        skinCompatBackgroundHelper.loadFromAttributes(attributeSet, 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.google.android.material.R.styleable.NavigationView, i, com.google.android.material.R.style.Widget_Design_NavigationView);
        if (typedArrayObtainStyledAttributes.hasValue(com.google.android.material.R.styleable.NavigationView_itemIconTint)) {
            this.y = typedArrayObtainStyledAttributes.getResourceId(com.google.android.material.R.styleable.NavigationView_itemIconTint, 0);
        } else {
            this.x = SkinCompatV7ThemeUtils.getColorPrimaryResId(context);
        }
        if (typedArrayObtainStyledAttributes.hasValue(com.google.android.material.R.styleable.NavigationView_itemTextAppearance) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(com.google.android.material.R.styleable.NavigationView_itemTextAppearance, 0)) != 0) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, skin.support.design.R.styleable.SkinTextAppearance);
            if (typedArrayObtainStyledAttributes2.hasValue(skin.support.design.R.styleable.SkinTextAppearance_android_textColor)) {
                this.w = typedArrayObtainStyledAttributes2.getResourceId(skin.support.design.R.styleable.SkinTextAppearance_android_textColor, 0);
            }
            typedArrayObtainStyledAttributes2.recycle();
        }
        if (typedArrayObtainStyledAttributes.hasValue(com.google.android.material.R.styleable.NavigationView_itemTextColor)) {
            this.w = typedArrayObtainStyledAttributes.getResourceId(com.google.android.material.R.styleable.NavigationView_itemTextColor, 0);
        } else {
            this.x = SkinCompatV7ThemeUtils.getColorPrimaryResId(context);
        }
        if (this.w == 0) {
            this.w = SkinCompatThemeUtils.getTextColorPrimaryResId(context);
        }
        this.v = typedArrayObtainStyledAttributes.getResourceId(com.google.android.material.R.styleable.NavigationView_itemBackground, 0);
        typedArrayObtainStyledAttributes.recycle();
        applyItemIconTintResource();
        applyItemTextColorResource();
        applyItemBackgroundResource();
    }
}
