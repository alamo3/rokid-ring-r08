package com.qcwireless.smart.ui.base.view.pop.rvDivider;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FlexibleDividerDecoration extends RecyclerView.ItemDecoration {
    public static final int[] j = {R.attr.listDivider};
    public DividerType a;
    public VisibilityProvider b;
    public PaintProvider c;
    public ColorProvider d;
    public DrawableProvider e;
    public SizeProvider f;
    public boolean g;
    public boolean h;
    public Paint i;

    public static class Builder<T extends Builder> {
        public Context a;
        public Resources b;
        public PaintProvider c;
        public ColorProvider d;
        public DrawableProvider e;
        public SizeProvider f;
        public VisibilityProvider g = new VisibilityProvider() { // from class: com.qcwireless.smart.ui.base.view.pop.rvDivider.FlexibleDividerDecoration.Builder.1
            @Override // com.qcwireless.smart.ui.base.view.pop.rvDivider.FlexibleDividerDecoration.VisibilityProvider
            public boolean shouldHideDivider(int i, RecyclerView recyclerView) {
                return false;
            }
        };
        public boolean h = false;
        public boolean i = false;

        public Builder(Context context) {
            this.a = context;
            this.b = context.getResources();
        }

        public void checkBuilderParams() {
            if (this.c != null) {
                if (this.d != null) {
                    throw new IllegalArgumentException("Use setColor method of Paint class to specify line color. Do not provider ColorProvider if you set PaintProvider.");
                }
                if (this.f != null) {
                    throw new IllegalArgumentException("Use setStrokeWidth method of Paint class to specify line size. Do not provider SizeProvider if you set PaintProvider.");
                }
            }
        }

        public T color(final int i) {
            return (T) colorProvider(new ColorProvider() { // from class: com.qcwireless.smart.ui.base.view.pop.rvDivider.FlexibleDividerDecoration.Builder.3
                @Override // com.qcwireless.smart.ui.base.view.pop.rvDivider.FlexibleDividerDecoration.ColorProvider
                public int dividerColor(int i2, RecyclerView recyclerView) {
                    return i;
                }
            });
        }

        public T colorProvider(ColorProvider colorProvider) {
            this.d = colorProvider;
            return this;
        }

        public T colorResId(@ColorRes int i) {
            return (T) color(ContextCompat.getColor(this.a, i));
        }

        public T drawable(@DrawableRes int i) {
            return (T) drawable(ContextCompat.getDrawable(this.a, i));
        }

        public T drawableProvider(DrawableProvider drawableProvider) {
            this.e = drawableProvider;
            return this;
        }

        public T paint(final Paint paint) {
            return (T) paintProvider(new PaintProvider() { // from class: com.qcwireless.smart.ui.base.view.pop.rvDivider.FlexibleDividerDecoration.Builder.2
                @Override // com.qcwireless.smart.ui.base.view.pop.rvDivider.FlexibleDividerDecoration.PaintProvider
                public Paint dividerPaint(int i, RecyclerView recyclerView) {
                    return paint;
                }
            });
        }

        public T paintProvider(PaintProvider paintProvider) {
            this.c = paintProvider;
            return this;
        }

        public T positionInsideItem(boolean z) {
            this.i = z;
            return this;
        }

        public T showLastDivider() {
            this.h = true;
            return this;
        }

        public T size(final int i) {
            return (T) sizeProvider(new SizeProvider() { // from class: com.qcwireless.smart.ui.base.view.pop.rvDivider.FlexibleDividerDecoration.Builder.5
                @Override // com.qcwireless.smart.ui.base.view.pop.rvDivider.FlexibleDividerDecoration.SizeProvider
                public int dividerSize(int i2, RecyclerView recyclerView) {
                    return i;
                }
            });
        }

        public T sizeProvider(SizeProvider sizeProvider) {
            this.f = sizeProvider;
            return this;
        }

        public T sizeResId(@DimenRes int i) {
            return (T) size(this.b.getDimensionPixelSize(i));
        }

        public T visibilityProvider(VisibilityProvider visibilityProvider) {
            this.g = visibilityProvider;
            return this;
        }

        public T drawable(final Drawable drawable) {
            return (T) drawableProvider(new DrawableProvider() { // from class: com.qcwireless.smart.ui.base.view.pop.rvDivider.FlexibleDividerDecoration.Builder.4
                @Override // com.qcwireless.smart.ui.base.view.pop.rvDivider.FlexibleDividerDecoration.DrawableProvider
                public Drawable drawableProvider(int i, RecyclerView recyclerView) {
                    return drawable;
                }
            });
        }
    }

    public interface ColorProvider {
        int dividerColor(int i, RecyclerView recyclerView);
    }

    public enum DividerType {
        DRAWABLE,
        PAINT,
        COLOR
    }

    public interface DrawableProvider {
        Drawable drawableProvider(int i, RecyclerView recyclerView);
    }

    public interface PaintProvider {
        Paint dividerPaint(int i, RecyclerView recyclerView);
    }

    public interface SizeProvider {
        int dividerSize(int i, RecyclerView recyclerView);
    }

    public interface VisibilityProvider {
        boolean shouldHideDivider(int i, RecyclerView recyclerView);
    }

    public FlexibleDividerDecoration(Builder builder) {
        DividerType dividerType = DividerType.DRAWABLE;
        this.a = dividerType;
        if (builder.c != null) {
            this.a = DividerType.PAINT;
            this.c = builder.c;
        } else if (builder.d != null) {
            this.a = DividerType.COLOR;
            this.d = builder.d;
            this.i = new Paint();
            setSizeProvider(builder);
        } else {
            this.a = dividerType;
            if (builder.e == null) {
                TypedArray typedArrayObtainStyledAttributes = builder.a.obtainStyledAttributes(j);
                final Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
                typedArrayObtainStyledAttributes.recycle();
                this.e = new DrawableProvider() { // from class: com.qcwireless.smart.ui.base.view.pop.rvDivider.FlexibleDividerDecoration.1
                    @Override // com.qcwireless.smart.ui.base.view.pop.rvDivider.FlexibleDividerDecoration.DrawableProvider
                    public Drawable drawableProvider(int i, RecyclerView recyclerView) {
                        return drawable;
                    }
                };
            } else {
                this.e = builder.e;
            }
            this.f = builder.f;
        }
        this.b = builder.g;
        this.g = builder.h;
        this.h = builder.i;
    }

    private int getGroupIndex(int i, RecyclerView recyclerView) {
        if (!(recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
            return i;
        }
        GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
        return gridLayoutManager.getSpanSizeLookup().getSpanGroupIndex(i, gridLayoutManager.getSpanCount());
    }

    private int getLastDividerOffset(RecyclerView recyclerView) {
        if (!(recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
            return 1;
        }
        GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
        GridLayoutManager.SpanSizeLookup spanSizeLookup = gridLayoutManager.getSpanSizeLookup();
        int spanCount = gridLayoutManager.getSpanCount();
        int itemCount = recyclerView.getAdapter().getItemCount();
        for (int i = itemCount - 1; i >= 0; i--) {
            if (spanSizeLookup.getSpanIndex(i, spanCount) == 0) {
                return itemCount - i;
            }
        }
        return 1;
    }

    private void setSizeProvider(Builder builder) {
        SizeProvider sizeProvider = builder.f;
        this.f = sizeProvider;
        if (sizeProvider == null) {
            this.f = new SizeProvider() { // from class: com.qcwireless.smart.ui.base.view.pop.rvDivider.FlexibleDividerDecoration.2
                @Override // com.qcwireless.smart.ui.base.view.pop.rvDivider.FlexibleDividerDecoration.SizeProvider
                public int dividerSize(int i, RecyclerView recyclerView) {
                    return 2;
                }
            };
        }
    }

    private boolean wasDividerAlreadyDrawn(int i, RecyclerView recyclerView) {
        if (!(recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
            return false;
        }
        GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
        return gridLayoutManager.getSpanSizeLookup().getSpanIndex(i, gridLayoutManager.getSpanCount()) > 0;
    }

    public abstract Rect getDividerBound(int i, RecyclerView recyclerView, View view);

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        int itemCount = recyclerView.getAdapter().getItemCount();
        int lastDividerOffset = getLastDividerOffset(recyclerView);
        if (this.g || childAdapterPosition < itemCount - lastDividerOffset) {
            int groupIndex = getGroupIndex(childAdapterPosition, recyclerView);
            if (this.b.shouldHideDivider(groupIndex, recyclerView)) {
                return;
            }
            setItemOffsets(rect, groupIndex, recyclerView);
        }
    }

    public boolean isReverseLayout(RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) layoutManager).getReverseLayout();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDraw(android.graphics.Canvas r17, androidx.recyclerview.widget.RecyclerView r18, androidx.recyclerview.widget.RecyclerView.State r19) {
        /*
            r16 = this;
            r0 = r16
            r1 = r18
            androidx.recyclerview.widget.RecyclerView$Adapter r2 = r18.getAdapter()
            if (r2 != 0) goto Lb
            return
        Lb:
            int r2 = r2.getItemCount()
            int r3 = r0.getLastDividerOffset(r1)
            int r4 = r18.getChildCount()
            r5 = -1
            r6 = 0
        L19:
            if (r6 >= r4) goto Lb4
            android.view.View r7 = r1.getChildAt(r6)
            int r8 = r1.getChildAdapterPosition(r7)
            if (r8 >= r5) goto L29
            r7 = r17
            goto Lb0
        L29:
            boolean r5 = r0.g
            if (r5 != 0) goto L35
            int r5 = r2 - r3
            if (r8 < r5) goto L35
        L31:
            r7 = r17
            goto Laf
        L35:
            boolean r5 = r0.wasDividerAlreadyDrawn(r8, r1)
            if (r5 == 0) goto L3c
            goto L31
        L3c:
            int r5 = r0.getGroupIndex(r8, r1)
            com.qcwireless.smart.ui.base.view.pop.rvDivider.FlexibleDividerDecoration$VisibilityProvider r9 = r0.b
            boolean r9 = r9.shouldHideDivider(r5, r1)
            if (r9 == 0) goto L49
            goto L31
        L49:
            android.graphics.Rect r7 = r0.getDividerBound(r5, r1, r7)
            com.qcwireless.smart.ui.base.view.pop.rvDivider.FlexibleDividerDecoration$DividerType r9 = r0.a
            int r9 = r9.ordinal()
            if (r9 == 0) goto La1
            r10 = 1
            if (r9 == r10) goto L87
            r10 = 2
            if (r9 == r10) goto L5c
            goto L31
        L5c:
            android.graphics.Paint r9 = r0.i
            com.qcwireless.smart.ui.base.view.pop.rvDivider.FlexibleDividerDecoration$ColorProvider r10 = r0.d
            int r10 = r10.dividerColor(r5, r1)
            r9.setColor(r10)
            android.graphics.Paint r9 = r0.i
            com.qcwireless.smart.ui.base.view.pop.rvDivider.FlexibleDividerDecoration$SizeProvider r10 = r0.f
            int r5 = r10.dividerSize(r5, r1)
            float r5 = (float) r5
            r9.setStrokeWidth(r5)
            int r5 = r7.left
            float r10 = (float) r5
            int r5 = r7.top
            float r11 = (float) r5
            int r5 = r7.right
            float r12 = (float) r5
            int r5 = r7.bottom
            float r13 = (float) r5
            android.graphics.Paint r14 = r0.i
            r9 = r17
            r9.drawLine(r10, r11, r12, r13, r14)
            goto L31
        L87:
            com.qcwireless.smart.ui.base.view.pop.rvDivider.FlexibleDividerDecoration$PaintProvider r9 = r0.c
            android.graphics.Paint r15 = r9.dividerPaint(r5, r1)
            r0.i = r15
            int r5 = r7.left
            float r11 = (float) r5
            int r5 = r7.top
            float r12 = (float) r5
            int r5 = r7.right
            float r13 = (float) r5
            int r5 = r7.bottom
            float r14 = (float) r5
            r10 = r17
            r10.drawLine(r11, r12, r13, r14, r15)
            goto L31
        La1:
            com.qcwireless.smart.ui.base.view.pop.rvDivider.FlexibleDividerDecoration$DrawableProvider r9 = r0.e
            android.graphics.drawable.Drawable r5 = r9.drawableProvider(r5, r1)
            r5.setBounds(r7)
            r7 = r17
            r5.draw(r7)
        Laf:
            r5 = r8
        Lb0:
            int r6 = r6 + 1
            goto L19
        Lb4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.view.pop.rvDivider.FlexibleDividerDecoration.onDraw(android.graphics.Canvas, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$State):void");
    }

    public abstract void setItemOffsets(Rect rect, int i, RecyclerView recyclerView);
}
