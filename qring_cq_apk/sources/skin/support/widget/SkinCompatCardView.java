package skin.support.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import androidx.cardview.widget.CardView;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes5.dex */
public class SkinCompatCardView extends CardView implements SkinCompatSupportable {
    public static final int[] l = {R.attr.colorBackground};
    public int j;
    public int k;

    public SkinCompatCardView(Context context) {
        this(context, null);
    }

    private void applyBackgroundColorResource() {
        this.k = SkinCompatHelper.checkResourceId(this.k);
        int iCheckResourceId = SkinCompatHelper.checkResourceId(this.j);
        this.j = iCheckResourceId;
        if (this.k != 0) {
            setCardBackgroundColor(SkinCompatResources.getColorStateList(getContext(), this.k));
        } else if (iCheckResourceId != 0) {
            float[] fArr = new float[3];
            Color.colorToHSV(SkinCompatResources.getColor(getContext(), this.j), fArr);
            setCardBackgroundColor(ColorStateList.valueOf(fArr[2] > 0.5f ? getResources().getColor(androidx.cardview.R.color.cardview_light_background) : getResources().getColor(androidx.cardview.R.color.cardview_dark_background)));
        }
    }

    @Override // skin.support.widget.SkinCompatSupportable
    public void applySkin() {
        applyBackgroundColorResource();
    }

    public SkinCompatCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SkinCompatCardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.j = 0;
        this.k = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.cardview.R.styleable.CardView, i, androidx.cardview.R.style.CardView);
        if (typedArrayObtainStyledAttributes.hasValue(androidx.cardview.R.styleable.CardView_cardBackgroundColor)) {
            this.k = typedArrayObtainStyledAttributes.getResourceId(androidx.cardview.R.styleable.CardView_cardBackgroundColor, 0);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(l);
            this.j = typedArrayObtainStyledAttributes2.getResourceId(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
        }
        typedArrayObtainStyledAttributes.recycle();
        applyBackgroundColorResource();
    }
}
