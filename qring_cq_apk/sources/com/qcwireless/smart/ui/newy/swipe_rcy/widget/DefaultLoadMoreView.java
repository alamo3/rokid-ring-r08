package com.qcwireless.smart.ui.newy.swipe_rcy.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.newy.swipe_rcy.SwipeRecyclerView;

/* JADX INFO: loaded from: classes4.dex */
public class DefaultLoadMoreView extends LinearLayout implements SwipeRecyclerView.LoadMoreView, View.OnClickListener {
    public ProgressBar a;
    public TextView b;
    public SwipeRecyclerView.LoadMoreListener c;

    public DefaultLoadMoreView(Context context) {
        this(context, null);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SwipeRecyclerView.LoadMoreListener loadMoreListener = this.c;
        if (loadMoreListener != null) {
            loadMoreListener.onLoadMore();
        }
    }

    @Override // com.qcwireless.smart.ui.newy.swipe_rcy.SwipeRecyclerView.LoadMoreView
    public void onLoadError(int i, String str) {
        setVisibility(0);
        this.a.setVisibility(8);
        this.b.setVisibility(0);
        TextView textView = this.b;
        if (TextUtils.isEmpty(str)) {
            str = getContext().getString(R.string.qc_ai_text_4);
        }
        textView.setText(str);
    }

    @Override // com.qcwireless.smart.ui.newy.swipe_rcy.SwipeRecyclerView.LoadMoreView
    public void onLoadFinish(boolean z, boolean z2) {
        if (z2) {
            setVisibility(4);
            return;
        }
        setVisibility(0);
        if (z) {
            this.a.setVisibility(8);
            this.b.setVisibility(0);
            this.b.setText(R.string.qc_ai_text_4);
        } else {
            this.a.setVisibility(8);
            this.b.setVisibility(0);
            this.b.setText(R.string.qc_ai_text_4);
        }
    }

    @Override // com.qcwireless.smart.ui.newy.swipe_rcy.SwipeRecyclerView.LoadMoreView
    public void onLoading() {
        setVisibility(0);
        this.a.setVisibility(0);
        this.b.setVisibility(0);
        this.b.setText(R.string.qc_ai_text_4);
    }

    @Override // com.qcwireless.smart.ui.newy.swipe_rcy.SwipeRecyclerView.LoadMoreView
    public void onWaitToLoadMore(SwipeRecyclerView.LoadMoreListener loadMoreListener) {
        this.c = loadMoreListener;
        setVisibility(0);
        this.a.setVisibility(8);
        this.b.setVisibility(0);
        this.b.setText(R.string.qc_ai_text_4);
    }

    public DefaultLoadMoreView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        setGravity(17);
        setVisibility(8);
        setMinimumHeight((int) (((double) (getResources().getDisplayMetrics().density * 60.0f)) + 0.5d));
        View.inflate(getContext(), R.layout.x_recycler_view_load_more, this);
        this.a = (ProgressBar) findViewById(R.id.progress_bar);
        this.b = (TextView) findViewById(R.id.tv_load_more_message);
        setOnClickListener(this);
    }
}
