package skin.support.widget;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.DrawableRes;
import androidx.appcompat.widget.AppCompatSpinner;
import skin.support.content.res.SkinCompatVectorResources;

/* JADX INFO: loaded from: classes5.dex */
public class SkinCompatSpinner extends AppCompatSpinner implements SkinCompatSupportable {
    public static final String l = "SkinCompatSpinner";
    public static final int[] m = {R.attr.spinnerMode};
    public SkinCompatBackgroundHelper j;
    public int k;

    public SkinCompatSpinner(Context context) {
        this(context, (AttributeSet) null);
    }

    private void applyPopupBackground() {
        int iCheckResourceId = SkinCompatHelper.checkResourceId(this.k);
        this.k = iCheckResourceId;
        if (iCheckResourceId != 0) {
            setPopupBackgroundDrawable(SkinCompatVectorResources.getDrawableCompat(getContext(), this.k));
        }
    }

    @Override // skin.support.widget.SkinCompatSupportable
    public void applySkin() {
        SkinCompatBackgroundHelper skinCompatBackgroundHelper = this.j;
        if (skinCompatBackgroundHelper != null) {
            skinCompatBackgroundHelper.applySkin();
        }
        applyPopupBackground();
    }

    @Override // androidx.appcompat.widget.AppCompatSpinner, android.widget.Spinner
    public void setPopupBackgroundResource(@DrawableRes int i) {
        super.setPopupBackgroundResource(i);
        this.k = i;
        applyPopupBackground();
    }

    public SkinCompatSpinner(Context context, int i) {
        this(context, null, androidx.appcompat.R.attr.spinnerStyle, i);
    }

    public SkinCompatSpinner(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, androidx.appcompat.R.attr.spinnerStyle);
    }

    public SkinCompatSpinner(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, -1);
    }

    public SkinCompatSpinner(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, attributeSet, i, i2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public SkinCompatSpinner(android.content.Context r5, android.util.AttributeSet r6, int r7, int r8, android.content.res.Resources.Theme r9) {
        /*
            r4 = this;
            r4.<init>(r5, r6, r7, r8, r9)
            r9 = 0
            r4.k = r9
            int[] r0 = androidx.appcompat.R.styleable.Spinner
            android.content.res.TypedArray r0 = r5.obtainStyledAttributes(r6, r0, r7, r9)
            android.content.Context r1 = r4.getPopupContext()
            if (r1 == 0) goto L57
            r1 = -1
            if (r8 != r1) goto L3f
            r1 = 0
            int[] r2 = skin.support.widget.SkinCompatSpinner.m     // Catch: java.lang.Throwable -> L27 java.lang.Exception -> L29
            android.content.res.TypedArray r1 = r5.obtainStyledAttributes(r6, r2, r7, r9)     // Catch: java.lang.Throwable -> L27 java.lang.Exception -> L29
            boolean r5 = r1.hasValue(r9)     // Catch: java.lang.Throwable -> L27 java.lang.Exception -> L29
            if (r5 == 0) goto L2b
            int r8 = r1.getInt(r9, r9)     // Catch: java.lang.Throwable -> L27 java.lang.Exception -> L29
            goto L2b
        L27:
            r5 = move-exception
            goto L39
        L29:
            r5 = move-exception
            goto L2f
        L2b:
            r1.recycle()
            goto L3f
        L2f:
            java.lang.String r2 = skin.support.widget.SkinCompatSpinner.l     // Catch: java.lang.Throwable -> L27
            java.lang.String r3 = "Could not read android:spinnerMode"
            android.util.Log.i(r2, r3, r5)     // Catch: java.lang.Throwable -> L27
            if (r1 == 0) goto L3f
            goto L2b
        L39:
            if (r1 == 0) goto L3e
            r1.recycle()
        L3e:
            throw r5
        L3f:
            r5 = 1
            if (r8 != r5) goto L57
            android.content.Context r5 = r4.getPopupContext()
            int[] r8 = androidx.appcompat.R.styleable.Spinner
            android.content.res.TypedArray r5 = r5.obtainStyledAttributes(r6, r8, r7, r9)
            int r8 = androidx.appcompat.R.styleable.Spinner_android_popupBackground
            int r8 = r5.getResourceId(r8, r9)
            r4.k = r8
            r5.recycle()
        L57:
            r0.recycle()
            skin.support.widget.SkinCompatBackgroundHelper r5 = new skin.support.widget.SkinCompatBackgroundHelper
            r5.<init>(r4)
            r4.j = r5
            r5.loadFromAttributes(r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: skin.support.widget.SkinCompatSpinner.<init>(android.content.Context, android.util.AttributeSet, int, int, android.content.res.Resources$Theme):void");
    }
}
