package com.stfalcon.chatkit.messages;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

/* JADX INFO: loaded from: classes4.dex */
class RecyclerScrollMoreListener extends RecyclerView.OnScrollListener {
    public OnLoadMoreListener a;
    public int b = 0;
    public boolean c = true;
    public RecyclerView.LayoutManager d;

    public interface OnLoadMoreListener {
        int getMessagesCount();

        void onLoadMore(int i, int i2);
    }

    public RecyclerScrollMoreListener(LinearLayoutManager linearLayoutManager, OnLoadMoreListener onLoadMoreListener) {
        this.d = linearLayoutManager;
        this.a = onLoadMoreListener;
    }

    private int getLastVisibleItem(int[] iArr) {
        int i = 0;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            if (i2 == 0) {
                i = iArr[i2];
            } else {
                int i3 = iArr[i2];
                if (i3 > i) {
                    i = i3;
                }
            }
        }
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public void onScrolled(RecyclerView recyclerView, int i, int i2) {
        if (this.a != null) {
            int itemCount = this.d.getItemCount();
            RecyclerView.LayoutManager layoutManager = this.d;
            int lastVisibleItem = layoutManager instanceof StaggeredGridLayoutManager ? getLastVisibleItem(((StaggeredGridLayoutManager) layoutManager).findLastVisibleItemPositions(null)) : layoutManager instanceof LinearLayoutManager ? ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition() : layoutManager instanceof GridLayoutManager ? ((GridLayoutManager) layoutManager).findLastVisibleItemPosition() : 0;
            if (itemCount < this.b) {
                this.b = itemCount;
                if (itemCount == 0) {
                    this.c = true;
                }
            }
            if (this.c && itemCount > this.b) {
                this.c = false;
                this.b = itemCount;
            }
            if (this.c || lastVisibleItem + 5 <= itemCount) {
                return;
            }
            OnLoadMoreListener onLoadMoreListener = this.a;
            onLoadMoreListener.onLoadMore(onLoadMoreListener.getMessagesCount(), itemCount);
            this.c = true;
        }
    }
}
