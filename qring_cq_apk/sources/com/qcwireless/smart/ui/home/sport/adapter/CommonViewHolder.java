package com.qcwireless.smart.ui.home.sport.adapter;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: loaded from: classes4.dex */
public class CommonViewHolder {
    public SparseArray a = new SparseArray();
    public View b;

    private CommonViewHolder(Context context, ViewGroup viewGroup, int i, int i2) {
        View viewInflate = LayoutInflater.from(context).inflate(i, viewGroup, false);
        this.b = viewInflate;
        viewInflate.setTag(this);
    }

    public static CommonViewHolder get(View view, Context context, ViewGroup viewGroup, int i, int i2) {
        return view == null ? new CommonViewHolder(context, viewGroup, i, i2) : (CommonViewHolder) view.getTag();
    }

    public View getConvertView() {
        return this.b;
    }

    public <T extends View> T getView(int i) {
        T t = (T) this.a.get(i);
        if (t != null) {
            return t;
        }
        T t2 = (T) this.b.findViewById(i);
        this.a.put(i, t2);
        return t2;
    }

    public void setBackgroundRes(int i, int i2) {
        ((ImageView) getView(i)).setBackgroundResource(i2);
    }

    public void setImageBackground(int i, Drawable drawable) {
        ((ImageView) getView(i)).setBackground(drawable);
    }

    public void setImageBitmap(int i, Bitmap bitmap) {
        setImageBackground(i, new BitmapDrawable(bitmap));
    }

    public void setImageResource(int i, int i2) {
        ((ImageView) getView(i)).setImageResource(i2);
    }

    public void setText(int i, String str) {
        ((TextView) getView(i)).setText(str);
    }
}
