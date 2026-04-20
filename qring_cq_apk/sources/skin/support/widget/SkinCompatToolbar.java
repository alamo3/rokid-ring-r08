package skin.support.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.appcompat.R;
import androidx.appcompat.widget.Toolbar;
import skin.support.content.res.SkinCompatResources;
import skin.support.content.res.SkinCompatVectorResources;

/* JADX INFO: loaded from: classes5.dex */
public class SkinCompatToolbar extends Toolbar implements SkinCompatSupportable {
    public int R;
    public int S;
    public int T;
    public SkinCompatBackgroundHelper U;

    public SkinCompatToolbar(Context context) {
        this(context, null);
    }

    private void applyNavigationIcon() {
        int iCheckResourceId = SkinCompatHelper.checkResourceId(this.T);
        this.T = iCheckResourceId;
        if (iCheckResourceId != 0) {
            setNavigationIcon(SkinCompatVectorResources.getDrawableCompat(getContext(), this.T));
        }
    }

    private void applySubtitleTextColor() {
        int iCheckResourceId = SkinCompatHelper.checkResourceId(this.S);
        this.S = iCheckResourceId;
        if (iCheckResourceId != 0) {
            setSubtitleTextColor(SkinCompatResources.getColor(getContext(), this.S));
        }
    }

    private void applyTitleTextColor() {
        int iCheckResourceId = SkinCompatHelper.checkResourceId(this.R);
        this.R = iCheckResourceId;
        if (iCheckResourceId != 0) {
            setTitleTextColor(SkinCompatResources.getColor(getContext(), this.R));
        }
    }

    @Override // skin.support.widget.SkinCompatSupportable
    public void applySkin() {
        SkinCompatBackgroundHelper skinCompatBackgroundHelper = this.U;
        if (skinCompatBackgroundHelper != null) {
            skinCompatBackgroundHelper.applySkin();
        }
        applyTitleTextColor();
        applySubtitleTextColor();
        applyNavigationIcon();
    }

    @Override // android.view.View
    public void setBackgroundResource(@DrawableRes int i) {
        super.setBackgroundResource(i);
        SkinCompatBackgroundHelper skinCompatBackgroundHelper = this.U;
        if (skinCompatBackgroundHelper != null) {
            skinCompatBackgroundHelper.onSetBackgroundResource(i);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(@DrawableRes int i) {
        super.setNavigationIcon(i);
        this.T = i;
        applyNavigationIcon();
    }

    public SkinCompatToolbar(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.toolbarStyle);
    }

    public SkinCompatToolbar(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.R = 0;
        this.S = 0;
        this.T = 0;
        SkinCompatBackgroundHelper skinCompatBackgroundHelper = new SkinCompatBackgroundHelper(this);
        this.U = skinCompatBackgroundHelper;
        skinCompatBackgroundHelper.loadFromAttributes(attributeSet, i);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.Toolbar, i, 0);
        this.T = typedArrayObtainStyledAttributes.getResourceId(R.styleable.Toolbar_navigationIcon, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.Toolbar_titleTextAppearance, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.Toolbar_subtitleTextAppearance, 0);
        typedArrayObtainStyledAttributes.recycle();
        if (resourceId != 0) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, skin.support.appcompat.R.styleable.SkinTextAppearance);
            this.R = typedArrayObtainStyledAttributes2.getResourceId(skin.support.appcompat.R.styleable.SkinTextAppearance_android_textColor, 0);
            typedArrayObtainStyledAttributes2.recycle();
        }
        if (resourceId2 != 0) {
            TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(resourceId2, skin.support.appcompat.R.styleable.SkinTextAppearance);
            this.S = typedArrayObtainStyledAttributes3.getResourceId(skin.support.appcompat.R.styleable.SkinTextAppearance_android_textColor, 0);
            typedArrayObtainStyledAttributes3.recycle();
        }
        TypedArray typedArrayObtainStyledAttributes4 = context.obtainStyledAttributes(attributeSet, R.styleable.Toolbar, i, 0);
        if (typedArrayObtainStyledAttributes4.hasValue(R.styleable.Toolbar_titleTextColor)) {
            this.R = typedArrayObtainStyledAttributes4.getResourceId(R.styleable.Toolbar_titleTextColor, 0);
        }
        if (typedArrayObtainStyledAttributes4.hasValue(R.styleable.Toolbar_subtitleTextColor)) {
            this.S = typedArrayObtainStyledAttributes4.getResourceId(R.styleable.Toolbar_subtitleTextColor, 0);
        }
        typedArrayObtainStyledAttributes4.recycle();
        applyTitleTextColor();
        applySubtitleTextColor();
        applyNavigationIcon();
    }
}
