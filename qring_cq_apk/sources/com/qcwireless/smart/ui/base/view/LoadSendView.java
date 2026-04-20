package com.qcwireless.smart.ui.base.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.annotation.Nullable;
import com.qcwireless.smart.R;
import skin.support.content.res.SkinCompatResources;
import skin.support.widget.SkinCompatSupportable;

/* JADX INFO: loaded from: classes4.dex */
public class LoadSendView extends View implements SkinCompatSupportable {
    public static final String h = "LoadSendView";
    public Paint a;
    public RectF b;
    public RectF c;
    public float d;
    public float e;
    public float f;
    public Context g;

    public LoadSendView(Context context) {
        super(context);
        this.f = 15.0f;
        this.g = context;
        init(context);
    }

    private void init(Context context) {
        this.e = context.getResources().getDisplayMetrics().density;
        Paint paint = new Paint();
        this.a = paint;
        paint.setAntiAlias(true);
        this.a.setColor(SkinCompatResources.getColor(context, R.color.watch_face_send_progressbar));
        this.a.setStyle(Paint.Style.FILL);
        this.a.setStrokeWidth(5.0f);
    }

    @Override // skin.support.widget.SkinCompatSupportable
    public void applySkin() {
        this.a.setColor(SkinCompatResources.getColor(this.g, R.color.watch_face_send_progressbar));
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.clipRect(this.c);
        RectF rectF = this.b;
        float f = this.d;
        canvas.drawArc(rectF, f - 90.0f, 360.0f - f, true, this.a);
        canvas.restore();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Log.i(h, "onSizeChanged.. width: " + getWidth());
        this.b = new RectF(0.0f, 0.0f, (float) getWidth(), (float) getHeight());
        float f = this.f;
        float f2 = this.e;
        this.c = new RectF(f * f2, f * f2, getWidth() - (this.f * this.e), getHeight() - (this.f * this.e));
    }

    public void updateUI(float f) {
        this.d = f;
        postInvalidate();
    }

    public LoadSendView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f = 15.0f;
        this.g = context;
        init(context);
    }

    public LoadSendView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f = 15.0f;
        this.g = context;
        init(context);
    }
}
