package skin.support.widget;

import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.appcompat.R;
import skin.support.content.res.SkinCompatVectorResources;

/* JADX INFO: loaded from: classes5.dex */
public class SkinCompatSeekBarHelper extends SkinCompatProgressBarHelper {
    public final SeekBar f;
    public int g;

    public SkinCompatSeekBarHelper(SeekBar seekBar) {
        super(seekBar);
        this.g = 0;
        this.f = seekBar;
    }

    @Override // skin.support.widget.SkinCompatProgressBarHelper, skin.support.widget.SkinCompatHelper
    public void applySkin() {
        super.applySkin();
        int iCheckResourceId = SkinCompatHelper.checkResourceId(this.g);
        this.g = iCheckResourceId;
        if (iCheckResourceId != 0) {
            SeekBar seekBar = this.f;
            seekBar.setThumb(SkinCompatVectorResources.getDrawableCompat(seekBar.getContext(), this.g));
        }
    }

    @Override // skin.support.widget.SkinCompatProgressBarHelper
    public void loadFromAttributes(AttributeSet attributeSet, int i) {
        super.loadFromAttributes(attributeSet, i);
        TypedArray typedArrayObtainStyledAttributes = this.f.getContext().obtainStyledAttributes(attributeSet, R.styleable.AppCompatSeekBar, i, 0);
        this.g = typedArrayObtainStyledAttributes.getResourceId(R.styleable.AppCompatSeekBar_android_thumb, 0);
        typedArrayObtainStyledAttributes.recycle();
        applySkin();
    }
}
