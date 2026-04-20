package com.qcwireless.smart.ui.config.supdia.view;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.qcwireless.smart.ui.config.supdia.callback.ProviderContentMultiple;
import com.qcwireless.smart.ui.config.supdia.callback.ProviderHeader;
import com.qcwireless.smart.ui.config.supdia.res.drawable.BgBtn;
import com.qcwireless.smart.ui.config.supdia.view.Controller;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class BodyMultipleView extends ListView {
    public Controller.Params a;
    public ItemAdapter b;

    public class ItemAdapter<T> extends BaseAdapter {
        public List a;
        public int b;
        public int c;
        public ProviderContentMultiple d;
        public ProviderHeader e;

        public class ViewHolder {
            public TextView a;

            public ViewHolder() {
            }
        }

        public ItemAdapter(Controller.Params params, ProviderContentMultiple providerContentMultiple) {
            this.b = params.mRadius;
            this.c = params.mBackgroundColor;
            this.e = params.mProviderHeader;
            this.d = providerContentMultiple;
            Object items = providerContentMultiple.getItems();
            if (items != null && (items instanceof Iterable)) {
                this.a = (List) items;
            } else {
                if (items == null || !items.getClass().isArray()) {
                    throw new IllegalArgumentException("entity must be an Array or an Iterable.");
                }
                this.a = Arrays.asList((Object[]) items);
            }
        }

        @Override // android.widget.Adapter
        public int getCount() {
            List list = this.a;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        @Override // android.widget.Adapter
        public T getItem(int i) {
            List list = this.a;
            if (list != null) {
                return (T) list.get(i);
            }
            return null;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return 0L;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            View view2;
            ViewHolder viewHolder;
            if (view == null) {
                viewHolder = new ViewHolder();
                SuperTextView superTextView = new SuperTextView(BodyMultipleView.this.getContext());
                superTextView.setTextSize(this.d.getTextSize());
                superTextView.setTextColor(this.d.getTextColor());
                superTextView.setHeight(this.d.getItemHeight());
                viewHolder.a = superTextView;
                superTextView.setTag(viewHolder);
                view2 = superTextView;
            } else {
                view2 = view;
                viewHolder = (ViewHolder) view.getTag();
            }
            if (i == 0 && this.e == null) {
                if (getCount() == 1) {
                    TextView textView = viewHolder.a;
                    int i2 = this.b;
                    textView.setBackgroundDrawable(new BgBtn(i2, i2, i2, i2, this.c));
                } else {
                    TextView textView2 = viewHolder.a;
                    int i3 = this.b;
                    textView2.setBackgroundDrawable(new BgBtn(i3, i3, 0, 0, this.c));
                }
            } else if (i == getCount() - 1) {
                TextView textView3 = viewHolder.a;
                int i4 = this.b;
                textView3.setBackgroundDrawable(new BgBtn(0, 0, i4, i4, this.c));
            } else {
                viewHolder.a.setBackgroundDrawable(new BgBtn(0, 0, 0, 0, this.c));
            }
            viewHolder.a.setText(String.valueOf(getItem(i).toString()));
            return view2;
        }
    }

    public BodyMultipleView(Context context, Controller.Params params) {
        super(context);
        this.a = params;
        initData();
    }

    private void initData() {
        final ProviderContentMultiple providerContentMultiple = (ProviderContentMultiple) this.a.mProviderContent;
        if (providerContentMultiple == null) {
            return;
        }
        this.b = new ItemAdapter(this.a, providerContentMultiple);
        setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        setSelector(new ColorDrawable(0));
        setDivider(new ColorDrawable(-2631717));
        setDividerHeight(1);
        setAdapter((ListAdapter) this.b);
        setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.qcwireless.smart.ui.config.supdia.view.BodyMultipleView.1
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                providerContentMultiple.dismiss();
                if (providerContentMultiple.getItemClickListener() != null) {
                    providerContentMultiple.getItemClickListener().onItemClick(i);
                }
            }
        });
    }

    public void refreshItems() {
        this.b.notifyDataSetChanged();
    }
}
