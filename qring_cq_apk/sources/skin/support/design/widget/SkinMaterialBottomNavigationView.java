package skin.support.design.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import skin.support.content.res.SkinCompatResources;
import skin.support.widget.SkinCompatBackgroundHelper;
import skin.support.widget.SkinCompatHelper;
import skin.support.widget.SkinCompatSupportable;

/* JADX INFO: loaded from: classes5.dex */
public class SkinMaterialBottomNavigationView extends BottomNavigationView implements SkinCompatSupportable {
    public static final int[] l = {-16842910};
    public static final int[] m = {R.attr.state_checked};
    public SkinCompatBackgroundHelper h;
    public int i;
    public int j;
    public int k;

    public SkinMaterialBottomNavigationView(@NonNull Context context) {
        this(context, null);
    }

    private void applyItemIconTintResource() {
        int iCheckResourceId = SkinCompatHelper.checkResourceId(this.j);
        this.j = iCheckResourceId;
        if (iCheckResourceId != 0) {
            setItemIconTintList(SkinCompatResources.getColorStateList(getContext(), this.j));
            return;
        }
        int iCheckResourceId2 = SkinCompatHelper.checkResourceId(this.k);
        this.k = iCheckResourceId2;
        if (iCheckResourceId2 != 0) {
            setItemIconTintList(createDefaultColorStateList(R.attr.textColorSecondary));
        }
    }

    private void applyItemTextColorResource() {
        int iCheckResourceId = SkinCompatHelper.checkResourceId(this.i);
        this.i = iCheckResourceId;
        if (iCheckResourceId != 0) {
            setItemTextColor(SkinCompatResources.getColorStateList(getContext(), this.i));
            return;
        }
        int iCheckResourceId2 = SkinCompatHelper.checkResourceId(this.k);
        this.k = iCheckResourceId2;
        if (iCheckResourceId2 != 0) {
            setItemTextColor(createDefaultColorStateList(R.attr.textColorSecondary));
        }
    }

    private ColorStateList createDefaultColorStateList(int i) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateList = SkinCompatResources.getColorStateList(getContext(), typedValue.resourceId);
        int color = SkinCompatResources.getColor(getContext(), this.k);
        int defaultColor = colorStateList.getDefaultColor();
        int[] iArr = l;
        return new ColorStateList(new int[][]{iArr, m, FrameLayout.EMPTY_STATE_SET}, new int[]{colorStateList.getColorForState(iArr, defaultColor), color, defaultColor});
    }

    private int resolveColorPrimary() {
        TypedValue typedValue = new TypedValue();
        if (getContext().getTheme().resolveAttribute(androidx.appcompat.R.attr.colorPrimary, typedValue, true)) {
            return typedValue.resourceId;
        }
        return 0;
    }

    @Override // skin.support.widget.SkinCompatSupportable
    public void applySkin() {
        SkinCompatBackgroundHelper skinCompatBackgroundHelper = this.h;
        if (skinCompatBackgroundHelper != null) {
            skinCompatBackgroundHelper.applySkin();
        }
        applyItemIconTintResource();
        applyItemTextColorResource();
    }

    @Override // android.view.View
    public void setBackgroundResource(@DrawableRes int i) {
        super.setBackgroundResource(i);
        SkinCompatBackgroundHelper skinCompatBackgroundHelper = this.h;
        if (skinCompatBackgroundHelper != null) {
            skinCompatBackgroundHelper.onSetBackgroundResource(i);
        }
    }

    public SkinMaterialBottomNavigationView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SkinMaterialBottomNavigationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = 0;
        this.j = 0;
        this.k = 0;
        SkinCompatBackgroundHelper skinCompatBackgroundHelper = new SkinCompatBackgroundHelper(this);
        this.h = skinCompatBackgroundHelper;
        skinCompatBackgroundHelper.loadFromAttributes(attributeSet, i);
        this.k = resolveColorPrimary();
        this.k = resolveColorPrimary();
        applyItemIconTintResource();
        applyItemTextColorResource();
    }
}
