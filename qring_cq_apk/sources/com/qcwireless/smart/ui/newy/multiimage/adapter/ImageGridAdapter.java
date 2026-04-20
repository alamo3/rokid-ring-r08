package com.qcwireless.smart.ui.newy.multiimage.adapter;

import android.content.Context;
import android.graphics.Point;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.newy.multiimage.bean.Image;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ImageGridAdapter extends BaseAdapter {
    public Context a;
    public LayoutInflater b;
    public boolean c;
    public boolean d = true;
    public List e = new ArrayList();
    public List f = new ArrayList();
    public final int g;

    public class ViewHolder {
        public ImageView a;
        public ImageView b;
        public View c;

        public ViewHolder(View view) {
            this.a = (ImageView) view.findViewById(R.id.image);
            this.b = (ImageView) view.findViewById(R.id.checkmark);
            this.c = view.findViewById(R.id.mask);
            view.setTag(this);
        }

        public void bindData(Image image) {
            if (image == null) {
                return;
            }
            if (ImageGridAdapter.this.d) {
                this.b.setVisibility(0);
                if (ImageGridAdapter.this.f.contains(image)) {
                    this.b.setImageResource(R.drawable.bg_8_muslim_shape);
                    this.c.setVisibility(0);
                } else {
                    this.b.setImageResource(R.drawable.bg_8_muslim_shape);
                    this.c.setVisibility(8);
                }
            } else {
                this.b.setVisibility(8);
            }
            if (new File(image.a).exists()) {
                return;
            }
            this.a.setImageResource(R.drawable.sel_btn_mine);
        }
    }

    public ImageGridAdapter(Context context, boolean z, int i) {
        this.c = true;
        this.a = context;
        this.b = (LayoutInflater) context.getSystemService("layout_inflater");
        this.c = z;
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        Point point = new Point();
        windowManager.getDefaultDisplay().getSize(point);
        this.g = point.x / i;
    }

    private Image getImageByPath(String str) {
        List list = this.e;
        if (list == null || list.size() <= 0) {
            return null;
        }
        for (Image image : this.e) {
            if (image.a.equalsIgnoreCase(str)) {
                return image;
            }
        }
        return null;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.c ? this.e.size() + 1 : this.e.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i) {
        return (this.c && i == 0) ? 0 : 1;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        if (isShowCamera() && i == 0) {
            return this.b.inflate(R.layout.mis_list_item_camera, viewGroup, false);
        }
        if (view == null) {
            view = this.b.inflate(R.layout.mis_list_item_camera, viewGroup, false);
            viewHolder = new ViewHolder(view);
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        if (viewHolder != null) {
            viewHolder.bindData(getItem(i));
        }
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 2;
    }

    public boolean isShowCamera() {
        return this.c;
    }

    public void select(Image image) {
        if (this.f.contains(image)) {
            this.f.remove(image);
        } else {
            this.f.add(image);
        }
        notifyDataSetChanged();
    }

    public void setData(List<Image> list) {
        this.f.clear();
        if (list == null || list.size() <= 0) {
            this.e.clear();
        } else {
            this.e = list;
        }
        notifyDataSetChanged();
    }

    public void setDefaultSelected(ArrayList<String> arrayList) {
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            Image imageByPath = getImageByPath(it.next());
            if (imageByPath != null) {
                this.f.add(imageByPath);
            }
        }
        if (this.f.size() > 0) {
            notifyDataSetChanged();
        }
    }

    public void setShowCamera(boolean z) {
        if (this.c == z) {
            return;
        }
        this.c = z;
        notifyDataSetChanged();
    }

    public void showSelectIndicator(boolean z) {
        this.d = z;
    }

    @Override // android.widget.Adapter
    public Image getItem(int i) {
        if (!this.c) {
            return (Image) this.e.get(i);
        }
        if (i == 0) {
            return null;
        }
        return (Image) this.e.get(i - 1);
    }
}
