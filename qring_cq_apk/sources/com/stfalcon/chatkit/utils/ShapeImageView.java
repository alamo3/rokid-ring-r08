package com.stfalcon.chatkit.utils;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: classes4.dex */
public class ShapeImageView extends AppCompatImageView {
    public Path d;

    public ShapeImageView(Context context) {
        super(context);
        setLayerType(1, null);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.d.isEmpty()) {
            super.onDraw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.clipPath(this.d);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Path path = new Path();
        this.d = path;
        float f = i;
        float f2 = f / 2.0f;
        float f3 = 0.1f * f;
        float f4 = f * 0.8875f;
        path.moveTo(f2, f);
        this.d.cubicTo(f3, f, 0.0f, f4, 0.0f, f2);
        this.d.cubicTo(0.0f, f3, f3, 0.0f, f2, 0.0f);
        this.d.cubicTo(f4, 0.0f, f, f3, f, f2);
        this.d.cubicTo(f, f4, f4, f, f2, f);
        this.d.close();
    }

    public ShapeImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setLayerType(1, null);
    }
}
