package com.qcwireless.smart.ui.newy.swipe_rcy;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.qcwireless.smart.ui.newy.swipe_rcy.touch.DefaultItemTouchHelper;
import com.qcwireless.smart.ui.newy.swipe_rcy.touch.OnItemMoveListener;
import com.qcwireless.smart.ui.newy.swipe_rcy.touch.OnItemMovementListener;
import com.qcwireless.smart.ui.newy.swipe_rcy.touch.OnItemStateChangedListener;
import com.qcwireless.smart.ui.newy.swipe_rcy.widget.DefaultLoadMoreView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class SwipeRecyclerView extends RecyclerView {
    public int Q0;
    public SwipeMenuLayout R0;
    public int S0;
    public int T0;
    public int U0;
    public boolean V0;
    public DefaultItemTouchHelper W0;
    public SwipeMenuCreator X0;
    public OnItemMenuClickListener Y0;
    public OnItemClickListener Z0;
    public OnItemLongClickListener a1;
    public AdapterWrapper b1;
    public boolean c1;
    public List d1;
    public RecyclerView.AdapterDataObserver e1;
    public List f1;
    public List g1;
    public int h1;
    public boolean i1;
    public boolean j1;
    public boolean k1;
    public boolean l1;
    public boolean m1;
    public LoadMoreView n1;
    public LoadMoreListener o1;

    @Retention(RetentionPolicy.SOURCE)
    public @interface DirectionMode {
    }

    public static class ItemClickListener implements OnItemClickListener {
        public SwipeRecyclerView a;
        public OnItemClickListener b;

        public ItemClickListener(SwipeRecyclerView swipeRecyclerView, OnItemClickListener onItemClickListener) {
            this.a = swipeRecyclerView;
            this.b = onItemClickListener;
        }

        @Override // com.qcwireless.smart.ui.newy.swipe_rcy.OnItemClickListener
        public void onItemClick(View view, int i) {
            int headerCount = i - this.a.getHeaderCount();
            if (headerCount >= 0) {
                this.b.onItemClick(view, headerCount);
            }
        }
    }

    public static class ItemLongClickListener implements OnItemLongClickListener {
        public SwipeRecyclerView a;
        public OnItemLongClickListener b;

        public ItemLongClickListener(SwipeRecyclerView swipeRecyclerView, OnItemLongClickListener onItemLongClickListener) {
            this.a = swipeRecyclerView;
            this.b = onItemLongClickListener;
        }

        @Override // com.qcwireless.smart.ui.newy.swipe_rcy.OnItemLongClickListener
        public void onItemLongClick(View view, int i) {
            int headerCount = i - this.a.getHeaderCount();
            if (headerCount >= 0) {
                this.b.onItemLongClick(view, headerCount);
            }
        }
    }

    public static class ItemMenuClickListener implements OnItemMenuClickListener {
        public SwipeRecyclerView a;
        public OnItemMenuClickListener b;

        public ItemMenuClickListener(SwipeRecyclerView swipeRecyclerView, OnItemMenuClickListener onItemMenuClickListener) {
            this.a = swipeRecyclerView;
            this.b = onItemMenuClickListener;
        }

        @Override // com.qcwireless.smart.ui.newy.swipe_rcy.OnItemMenuClickListener
        public void onItemClick(SwipeMenuBridge swipeMenuBridge, int i) {
            int headerCount = i - this.a.getHeaderCount();
            if (headerCount >= 0) {
                this.b.onItemClick(swipeMenuBridge, headerCount);
            }
        }
    }

    public interface LoadMoreListener {
        void onLoadMore();
    }

    public interface LoadMoreView {
        void onLoadError(int i, String str);

        void onLoadFinish(boolean z, boolean z2);

        void onLoading();

        void onWaitToLoadMore(LoadMoreListener loadMoreListener);
    }

    public SwipeRecyclerView(Context context) {
        this(context, null);
    }

    private void checkAdapterExist(String str) {
        if (this.b1 != null) {
            throw new IllegalStateException(str);
        }
    }

    private void dispatchLoadMore() {
        if (this.k1) {
            return;
        }
        if (!this.j1) {
            LoadMoreView loadMoreView = this.n1;
            if (loadMoreView != null) {
                loadMoreView.onWaitToLoadMore(this.o1);
                return;
            }
            return;
        }
        if (this.i1 || this.l1 || !this.m1) {
            return;
        }
        this.i1 = true;
        LoadMoreView loadMoreView2 = this.n1;
        if (loadMoreView2 != null) {
            loadMoreView2.onLoading();
        }
        LoadMoreListener loadMoreListener = this.o1;
        if (loadMoreListener != null) {
            loadMoreListener.onLoadMore();
        }
    }

    private View getSwipeMenuView(View view) {
        if (view instanceof SwipeMenuLayout) {
            return view;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        while (!arrayList.isEmpty()) {
            View view2 = (View) arrayList.remove(0);
            if (view2 instanceof ViewGroup) {
                if (view2 instanceof SwipeMenuLayout) {
                    return view2;
                }
                ViewGroup viewGroup = (ViewGroup) view2;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    arrayList.add(viewGroup.getChildAt(i));
                }
            }
        }
        return view;
    }

    private boolean handleUnDown(int i, int i2, boolean z) {
        int i3 = this.T0 - i;
        int i4 = this.U0 - i2;
        if (Math.abs(i3) > this.Q0 && Math.abs(i3) > Math.abs(i4)) {
            return false;
        }
        if (Math.abs(i4) >= this.Q0 || Math.abs(i3) >= this.Q0) {
            return z;
        }
        return false;
    }

    private void initializeItemTouchHelper() {
        if (this.W0 == null) {
            DefaultItemTouchHelper defaultItemTouchHelper = new DefaultItemTouchHelper();
            this.W0 = defaultItemTouchHelper;
            defaultItemTouchHelper.attachToRecyclerView(this);
        }
    }

    public void addFooterView(View view) {
        this.g1.add(view);
        AdapterWrapper adapterWrapper = this.b1;
        if (adapterWrapper != null) {
            adapterWrapper.addFooterViewAndNotify(view);
        }
    }

    public void addHeaderView(View view) {
        this.f1.add(view);
        AdapterWrapper adapterWrapper = this.b1;
        if (adapterWrapper != null) {
            adapterWrapper.addHeaderViewAndNotify(view);
        }
    }

    public int getFooterCount() {
        AdapterWrapper adapterWrapper = this.b1;
        if (adapterWrapper == null) {
            return 0;
        }
        return adapterWrapper.getFooterCount();
    }

    public int getHeaderCount() {
        AdapterWrapper adapterWrapper = this.b1;
        if (adapterWrapper == null) {
            return 0;
        }
        return adapterWrapper.getHeaderCount();
    }

    public int getItemViewType(int i) {
        AdapterWrapper adapterWrapper = this.b1;
        if (adapterWrapper == null) {
            return 0;
        }
        return adapterWrapper.getItemViewType(i);
    }

    public RecyclerView.Adapter getOriginAdapter() {
        AdapterWrapper adapterWrapper = this.b1;
        if (adapterWrapper == null) {
            return null;
        }
        return adapterWrapper.getOriginAdapter();
    }

    public boolean isItemViewSwipeEnabled() {
        initializeItemTouchHelper();
        return this.W0.isItemViewSwipeEnabled();
    }

    public boolean isLongPressDragEnabled() {
        initializeItemTouchHelper();
        return this.W0.isLongPressDragEnabled();
    }

    public boolean isSwipeItemMenuEnabled() {
        return this.c1;
    }

    public void loadMoreError(int i, String str) {
        this.i1 = false;
        this.k1 = true;
        LoadMoreView loadMoreView = this.n1;
        if (loadMoreView != null) {
            loadMoreView.onLoadError(i, str);
        }
    }

    public final void loadMoreFinish(boolean z, boolean z2) {
        this.i1 = false;
        this.k1 = false;
        this.l1 = z;
        this.m1 = z2;
        LoadMoreView loadMoreView = this.n1;
        if (loadMoreView != null) {
            loadMoreView.onLoadFinish(z, z2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0042  */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instruction units count: 225
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.newy.swipe_rcy.SwipeRecyclerView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onScrollStateChanged(int i) {
        this.h1 = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onScrolled(int i, int i2) {
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int itemCount = layoutManager.getItemCount();
            if (itemCount > 0 && itemCount == linearLayoutManager.findLastVisibleItemPosition() + 1) {
                int i3 = this.h1;
                if (i3 == 1 || i3 == 2) {
                    dispatchLoadMore();
                    return;
                }
                return;
            }
            return;
        }
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            int itemCount2 = layoutManager.getItemCount();
            if (itemCount2 <= 0) {
                return;
            }
            int[] iArrFindLastCompletelyVisibleItemPositions = staggeredGridLayoutManager.findLastCompletelyVisibleItemPositions(null);
            if (itemCount2 == iArrFindLastCompletelyVisibleItemPositions[iArrFindLastCompletelyVisibleItemPositions.length - 1] + 1) {
                int i4 = this.h1;
                if (i4 == 1 || i4 == 2) {
                    dispatchLoadMore();
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        SwipeMenuLayout swipeMenuLayout;
        if (motionEvent.getAction() == 2 && (swipeMenuLayout = this.R0) != null && swipeMenuLayout.isMenuOpen()) {
            this.R0.smoothCloseMenu();
        }
        return super.onTouchEvent(motionEvent);
    }

    public void removeFooterView(View view) {
        this.g1.remove(view);
        AdapterWrapper adapterWrapper = this.b1;
        if (adapterWrapper != null) {
            adapterWrapper.removeFooterViewAndNotify(view);
        }
    }

    public void removeHeaderView(View view) {
        this.f1.remove(view);
        AdapterWrapper adapterWrapper = this.b1;
        if (adapterWrapper != null) {
            adapterWrapper.removeHeaderViewAndNotify(view);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(RecyclerView.Adapter adapter) {
        AdapterWrapper adapterWrapper = this.b1;
        if (adapterWrapper != null) {
            adapterWrapper.getOriginAdapter().unregisterAdapterDataObserver(this.e1);
        }
        if (adapter == null) {
            this.b1 = null;
        } else {
            adapter.registerAdapterDataObserver(this.e1);
            AdapterWrapper adapterWrapper2 = new AdapterWrapper(getContext(), adapter);
            this.b1 = adapterWrapper2;
            adapterWrapper2.setOnItemClickListener(this.Z0);
            this.b1.setOnItemLongClickListener(this.a1);
            this.b1.setSwipeMenuCreator(this.X0);
            this.b1.setOnItemMenuClickListener(this.Y0);
            if (this.f1.size() > 0) {
                Iterator it = this.f1.iterator();
                while (it.hasNext()) {
                    this.b1.addHeaderView((View) it.next());
                }
            }
            if (this.g1.size() > 0) {
                Iterator it2 = this.g1.iterator();
                while (it2.hasNext()) {
                    this.b1.addFooterView((View) it2.next());
                }
            }
        }
        super.setAdapter(this.b1);
    }

    public void setAutoLoadMore(boolean z) {
        this.j1 = z;
    }

    public void setItemViewSwipeEnabled(boolean z) {
        initializeItemTouchHelper();
        this.V0 = z;
        this.W0.setItemViewSwipeEnabled(z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof GridLayoutManager) {
            final GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            final GridLayoutManager.SpanSizeLookup spanSizeLookup = gridLayoutManager.getSpanSizeLookup();
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.qcwireless.smart.ui.newy.swipe_rcy.SwipeRecyclerView.1
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public int getSpanSize(int i) {
                    if (SwipeRecyclerView.this.b1.isHeader(i) || SwipeRecyclerView.this.b1.isFooter(i)) {
                        return gridLayoutManager.getSpanCount();
                    }
                    GridLayoutManager.SpanSizeLookup spanSizeLookup2 = spanSizeLookup;
                    if (spanSizeLookup2 != null) {
                        return spanSizeLookup2.getSpanSize(i - SwipeRecyclerView.this.getHeaderCount());
                    }
                    return 1;
                }
            });
        }
        super.setLayoutManager(layoutManager);
    }

    public void setLoadMoreListener(LoadMoreListener loadMoreListener) {
        this.o1 = loadMoreListener;
    }

    public void setLoadMoreView(LoadMoreView loadMoreView) {
        this.n1 = loadMoreView;
    }

    public void setLongPressDragEnabled(boolean z) {
        initializeItemTouchHelper();
        this.W0.setLongPressDragEnabled(z);
    }

    public void setOnItemClickListener(OnItemClickListener onItemClickListener) {
        if (onItemClickListener == null) {
            return;
        }
        checkAdapterExist("Cannot set item click listener, setAdapter has already been called.");
        this.Z0 = new ItemClickListener(this, onItemClickListener);
    }

    public void setOnItemLongClickListener(OnItemLongClickListener onItemLongClickListener) {
        if (onItemLongClickListener == null) {
            return;
        }
        checkAdapterExist("Cannot set item long click listener, setAdapter has already been called.");
        this.a1 = new ItemLongClickListener(this, onItemLongClickListener);
    }

    public void setOnItemMenuClickListener(OnItemMenuClickListener onItemMenuClickListener) {
        if (onItemMenuClickListener == null) {
            return;
        }
        checkAdapterExist("Cannot set menu item click listener, setAdapter has already been called.");
        this.Y0 = new ItemMenuClickListener(this, onItemMenuClickListener);
    }

    public void setOnItemMoveListener(OnItemMoveListener onItemMoveListener) {
        initializeItemTouchHelper();
        this.W0.setOnItemMoveListener(onItemMoveListener);
    }

    public void setOnItemMovementListener(OnItemMovementListener onItemMovementListener) {
        initializeItemTouchHelper();
        this.W0.setOnItemMovementListener(onItemMovementListener);
    }

    public void setOnItemStateChangedListener(OnItemStateChangedListener onItemStateChangedListener) {
        initializeItemTouchHelper();
        this.W0.setOnItemStateChangedListener(onItemStateChangedListener);
    }

    public void setSwipeItemMenuEnabled(boolean z) {
        this.c1 = z;
    }

    public void setSwipeMenuCreator(SwipeMenuCreator swipeMenuCreator) {
        if (swipeMenuCreator == null) {
            return;
        }
        checkAdapterExist("Cannot set menu creator, setAdapter has already been called.");
        this.X0 = swipeMenuCreator;
    }

    public void smoothCloseMenu() {
        SwipeMenuLayout swipeMenuLayout = this.R0;
        if (swipeMenuLayout == null || !swipeMenuLayout.isMenuOpen()) {
            return;
        }
        this.R0.smoothCloseMenu();
    }

    public void smoothOpenLeftMenu(int i) {
        smoothOpenMenu(i, 1, 200);
    }

    public void smoothOpenMenu(int i, int i2, int i3) {
        SwipeMenuLayout swipeMenuLayout = this.R0;
        if (swipeMenuLayout != null && swipeMenuLayout.isMenuOpen()) {
            this.R0.smoothCloseMenu();
        }
        int headerCount = i + getHeaderCount();
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(headerCount);
        if (viewHolderFindViewHolderForAdapterPosition != null) {
            View swipeMenuView = getSwipeMenuView(viewHolderFindViewHolderForAdapterPosition.itemView);
            if (swipeMenuView instanceof SwipeMenuLayout) {
                SwipeMenuLayout swipeMenuLayout2 = (SwipeMenuLayout) swipeMenuView;
                this.R0 = swipeMenuLayout2;
                if (i2 == -1) {
                    this.S0 = headerCount;
                    swipeMenuLayout2.smoothOpenRightMenu(i3);
                } else if (i2 == 1) {
                    this.S0 = headerCount;
                    swipeMenuLayout2.smoothOpenLeftMenu(i3);
                }
            }
        }
    }

    public void smoothOpenRightMenu(int i) {
        smoothOpenMenu(i, -1, 200);
    }

    public void startDrag(RecyclerView.ViewHolder viewHolder) {
        initializeItemTouchHelper();
        this.W0.startDrag(viewHolder);
    }

    public void startSwipe(RecyclerView.ViewHolder viewHolder) {
        initializeItemTouchHelper();
        this.W0.startSwipe(viewHolder);
    }

    public void useDefaultLoadMore() {
        DefaultLoadMoreView defaultLoadMoreView = new DefaultLoadMoreView(getContext());
        addFooterView(defaultLoadMoreView);
        setLoadMoreView(defaultLoadMoreView);
    }

    public SwipeRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public boolean isSwipeItemMenuEnabled(int i) {
        return !this.d1.contains(Integer.valueOf(i));
    }

    public void setSwipeItemMenuEnabled(int i, boolean z) {
        if (z) {
            if (this.d1.contains(Integer.valueOf(i))) {
                this.d1.remove(Integer.valueOf(i));
            }
        } else {
            if (this.d1.contains(Integer.valueOf(i))) {
                return;
            }
            this.d1.add(Integer.valueOf(i));
        }
    }

    public void smoothOpenLeftMenu(int i, int i2) {
        smoothOpenMenu(i, 1, i2);
    }

    public void smoothOpenRightMenu(int i, int i2) {
        smoothOpenMenu(i, -1, i2);
    }

    public SwipeRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.S0 = -1;
        this.c1 = true;
        this.d1 = new ArrayList();
        this.e1 = new RecyclerView.AdapterDataObserver() { // from class: com.qcwireless.smart.ui.newy.swipe_rcy.SwipeRecyclerView.2
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onChanged() {
                SwipeRecyclerView.this.b1.notifyDataSetChanged();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeChanged(int i2, int i3) {
                SwipeRecyclerView.this.b1.notifyItemRangeChanged(i2 + SwipeRecyclerView.this.getHeaderCount(), i3);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeInserted(int i2, int i3) {
                SwipeRecyclerView.this.b1.notifyItemRangeInserted(i2 + SwipeRecyclerView.this.getHeaderCount(), i3);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeMoved(int i2, int i3, int i4) {
                SwipeRecyclerView.this.b1.notifyItemMoved(i2 + SwipeRecyclerView.this.getHeaderCount(), i3 + SwipeRecyclerView.this.getHeaderCount());
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeRemoved(int i2, int i3) {
                SwipeRecyclerView.this.b1.notifyItemRangeRemoved(i2 + SwipeRecyclerView.this.getHeaderCount(), i3);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeChanged(int i2, int i3, Object obj) {
                SwipeRecyclerView.this.b1.notifyItemRangeChanged(i2 + SwipeRecyclerView.this.getHeaderCount(), i3, obj);
            }
        };
        this.f1 = new ArrayList();
        this.g1 = new ArrayList();
        this.h1 = -1;
        this.i1 = false;
        this.j1 = true;
        this.k1 = false;
        this.l1 = true;
        this.m1 = false;
        this.Q0 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }
}
