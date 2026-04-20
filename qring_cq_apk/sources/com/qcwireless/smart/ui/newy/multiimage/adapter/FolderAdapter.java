package com.qcwireless.smart.ui.newy.multiimage.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.newy.multiimage.bean.Folder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.slf4j.Marker;

/* JADX INFO: loaded from: classes4.dex */
public class FolderAdapter extends BaseAdapter {
    public Context a;
    public LayoutInflater b;
    public int d;
    public List c = new ArrayList();
    public int e = 0;

    public class ViewHolder {
        public ImageView a;
        public TextView b;
        public TextView c;
        public TextView d;
        public ImageView e;

        public ViewHolder(View view) {
            view.setTag(this);
        }

        public void bindData(Folder folder) {
            if (folder == null) {
                return;
            }
            this.b.setText(folder.a);
            this.c.setText(folder.b);
            List list = folder.d;
            if (list != null) {
                this.d.setText(String.format("%d%s", Integer.valueOf(list.size()), FolderAdapter.this.a.getResources().getString(R.string.qc_ai_text_1)));
            } else {
                this.d.setText(Marker.ANY_MARKER + FolderAdapter.this.a.getResources().getString(R.string.qc_ai_text_7));
            }
            if (folder.c != null) {
                return;
            }
            this.a.setImageResource(R.drawable.bg_8_muslim_shape);
        }
    }

    public FolderAdapter(Context context) {
        this.a = context;
        this.b = (LayoutInflater) context.getSystemService("layout_inflater");
        this.d = this.a.getResources().getDimensionPixelOffset(R.dimen.dialog_avatar_height);
    }

    private int getTotalImageSize() {
        List list = this.c;
        int size = 0;
        if (list != null && list.size() > 0) {
            Iterator it = this.c.iterator();
            while (it.hasNext()) {
                size += ((Folder) it.next()).d.size();
            }
        }
        return size;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.c.size() + 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public int getSelectIndex() {
        return this.e;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        if (view == null) {
            view = this.b.inflate(R.layout.mis_list_item_camera, viewGroup, false);
            viewHolder = new ViewHolder(view);
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        if (viewHolder != null) {
            if (i != 0) {
                viewHolder.bindData(getItem(i));
            }
            if (this.e == i) {
                viewHolder.e.setVisibility(0);
            } else {
                viewHolder.e.setVisibility(4);
            }
        }
        return view;
    }

    public void setData(List<Folder> list) {
        if (list == null || list.size() <= 0) {
            this.c.clear();
        } else {
            this.c = list;
        }
        notifyDataSetChanged();
    }

    public void setSelectIndex(int i) {
        if (this.e == i) {
            return;
        }
        this.e = i;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public Folder getItem(int i) {
        if (i == 0) {
            return null;
        }
        return (Folder) this.c.get(i - 1);
    }
}
