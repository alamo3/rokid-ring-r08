package com.qcwireless.smart.ui.home.sport.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseCommonAdapter<T> extends BaseAdapter {
    public LayoutInflater a;
    public List b;
    public Context c;
    public int d;

    public BaseCommonAdapter(LayoutInflater layoutInflater, List<T> list, Context context, int i) {
        this.a = LayoutInflater.from(context);
        this.b = list;
        this.c = context;
        this.d = i;
    }

    private CommonViewHolder getHolder(int i, View view, ViewGroup viewGroup) {
        return CommonViewHolder.get(view, this.c, viewGroup, this.d, i);
    }

    public abstract void convert(CommonViewHolder commonViewHolder, T t);

    @Override // android.widget.Adapter
    public int getCount() {
        List list = this.b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        List list = this.b;
        if (list != null) {
            return list.get(i);
        }
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        CommonViewHolder holder = getHolder(i, view, viewGroup);
        if (this.b.size() > 0) {
            convert(holder, this.b.get(i));
        }
        return holder.getConvertView();
    }
}
