package androidx.recyclerview.widget;

import android.util.Log;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import androidx.annotation.WorkerThread;
import androidx.recyclerview.widget.ThreadUtil;
import androidx.recyclerview.widget.TileList;

/* JADX INFO: loaded from: classes2.dex */
public class AsyncListUtil<T> {
    public final Class a;
    public final int b;
    public final DataCallback c;
    public final ViewCallback d;
    public final TileList e;
    public final ThreadUtil.MainThreadCallback f;
    public final ThreadUtil.BackgroundCallback g;
    public boolean k;
    public final ThreadUtil.MainThreadCallback q;
    public final ThreadUtil.BackgroundCallback r;
    public final int[] h = new int[2];
    public final int[] i = new int[2];
    public final int[] j = new int[2];
    public int l = 0;
    public int m = 0;
    public int n = 0;
    public int o = 0;
    public final SparseIntArray p = new SparseIntArray();

    public static abstract class DataCallback<T> {
        @WorkerThread
        public abstract void fillData(@NonNull T[] tArr, int i, int i2);

        @WorkerThread
        public int getMaxCachedTiles() {
            return 10;
        }

        @WorkerThread
        public void recycleData(@NonNull T[] tArr, int i) {
        }

        @WorkerThread
        public abstract int refreshData();
    }

    public static abstract class ViewCallback {
        @UiThread
        public void extendRangeInto(@NonNull int[] iArr, @NonNull int[] iArr2, int i) {
            int i2 = iArr[1];
            int i3 = iArr[0];
            int i4 = (i2 - i3) + 1;
            int i5 = i4 / 2;
            iArr2[0] = i3 - (i == 1 ? i4 : i5);
            if (i != 2) {
                i4 = i5;
            }
            iArr2[1] = i2 + i4;
        }

        @UiThread
        public abstract void getItemRangeInto(@NonNull int[] iArr);

        @UiThread
        public abstract void onDataRefresh();

        @UiThread
        public abstract void onItemLoaded(int i);
    }

    public AsyncListUtil(@NonNull Class<T> cls, int i, @NonNull DataCallback<T> dataCallback, @NonNull ViewCallback viewCallback) {
        ThreadUtil.MainThreadCallback<T> mainThreadCallback = new ThreadUtil.MainThreadCallback<T>() { // from class: androidx.recyclerview.widget.AsyncListUtil.1
            private boolean isRequestedGeneration(int i2) {
                return i2 == AsyncListUtil.this.o;
            }

            private void recycleAllTiles() {
                for (int i2 = 0; i2 < AsyncListUtil.this.e.size(); i2++) {
                    AsyncListUtil asyncListUtil = AsyncListUtil.this;
                    asyncListUtil.g.recycleTile(asyncListUtil.e.getAtIndex(i2));
                }
                AsyncListUtil.this.e.clear();
            }

            @Override // androidx.recyclerview.widget.ThreadUtil.MainThreadCallback
            public void addTile(int i2, TileList.Tile<T> tile) {
                if (!isRequestedGeneration(i2)) {
                    AsyncListUtil.this.g.recycleTile(tile);
                    return;
                }
                TileList.Tile<T> tileAddOrReplace = AsyncListUtil.this.e.addOrReplace(tile);
                if (tileAddOrReplace != null) {
                    Log.e("AsyncListUtil", "duplicate tile @" + tileAddOrReplace.b);
                    AsyncListUtil.this.g.recycleTile(tileAddOrReplace);
                }
                int i3 = tile.b + tile.c;
                int i4 = 0;
                while (i4 < AsyncListUtil.this.p.size()) {
                    int iKeyAt = AsyncListUtil.this.p.keyAt(i4);
                    if (tile.b > iKeyAt || iKeyAt >= i3) {
                        i4++;
                    } else {
                        AsyncListUtil.this.p.removeAt(i4);
                        AsyncListUtil.this.d.onItemLoaded(iKeyAt);
                    }
                }
            }

            @Override // androidx.recyclerview.widget.ThreadUtil.MainThreadCallback
            public void removeTile(int i2, int i3) {
                if (isRequestedGeneration(i2)) {
                    TileList.Tile<T> tileRemoveAtPos = AsyncListUtil.this.e.removeAtPos(i3);
                    if (tileRemoveAtPos != null) {
                        AsyncListUtil.this.g.recycleTile(tileRemoveAtPos);
                        return;
                    }
                    Log.e("AsyncListUtil", "tile not found @" + i3);
                }
            }

            @Override // androidx.recyclerview.widget.ThreadUtil.MainThreadCallback
            public void updateItemCount(int i2, int i3) {
                if (isRequestedGeneration(i2)) {
                    AsyncListUtil asyncListUtil = AsyncListUtil.this;
                    asyncListUtil.m = i3;
                    asyncListUtil.d.onDataRefresh();
                    AsyncListUtil asyncListUtil2 = AsyncListUtil.this;
                    asyncListUtil2.n = asyncListUtil2.o;
                    recycleAllTiles();
                    AsyncListUtil asyncListUtil3 = AsyncListUtil.this;
                    asyncListUtil3.k = false;
                    asyncListUtil3.updateRange();
                }
            }
        };
        this.q = mainThreadCallback;
        ThreadUtil.BackgroundCallback<T> backgroundCallback = new ThreadUtil.BackgroundCallback<T>() { // from class: androidx.recyclerview.widget.AsyncListUtil.2
            public TileList.Tile a;
            public final SparseBooleanArray b = new SparseBooleanArray();
            public int c;
            public int d;
            public int e;
            public int f;

            private TileList.Tile<T> acquireTile() {
                TileList.Tile<T> tile = this.a;
                if (tile != null) {
                    this.a = tile.d;
                    return tile;
                }
                AsyncListUtil asyncListUtil = AsyncListUtil.this;
                return new TileList.Tile<>(asyncListUtil.a, asyncListUtil.b);
            }

            private void addTile(TileList.Tile<T> tile) {
                this.b.put(tile.b, true);
                AsyncListUtil.this.f.addTile(this.c, tile);
            }

            private void flushTileCache(int i2) {
                int maxCachedTiles = AsyncListUtil.this.c.getMaxCachedTiles();
                while (this.b.size() >= maxCachedTiles) {
                    int iKeyAt = this.b.keyAt(0);
                    SparseBooleanArray sparseBooleanArray = this.b;
                    int iKeyAt2 = sparseBooleanArray.keyAt(sparseBooleanArray.size() - 1);
                    int i3 = this.e - iKeyAt;
                    int i4 = iKeyAt2 - this.f;
                    if (i3 > 0 && (i3 >= i4 || i2 == 2)) {
                        removeTile(iKeyAt);
                    } else {
                        if (i4 <= 0) {
                            return;
                        }
                        if (i3 >= i4 && i2 != 1) {
                            return;
                        } else {
                            removeTile(iKeyAt2);
                        }
                    }
                }
            }

            private int getTileStart(int i2) {
                return i2 - (i2 % AsyncListUtil.this.b);
            }

            private boolean isTileLoaded(int i2) {
                return this.b.get(i2);
            }

            private void log(String str, Object... objArr) {
                Log.d("AsyncListUtil", "[BKGR] " + String.format(str, objArr));
            }

            private void removeTile(int i2) {
                this.b.delete(i2);
                AsyncListUtil.this.f.removeTile(this.c, i2);
            }

            private void requestTiles(int i2, int i3, int i4, boolean z) {
                int i5 = i2;
                while (i5 <= i3) {
                    AsyncListUtil.this.g.loadTile(z ? (i3 + i2) - i5 : i5, i4);
                    i5 += AsyncListUtil.this.b;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
            public void loadTile(int i2, int i3) {
                if (isTileLoaded(i2)) {
                    return;
                }
                TileList.Tile<T> tileAcquireTile = acquireTile();
                tileAcquireTile.b = i2;
                int iMin = Math.min(AsyncListUtil.this.b, this.d - i2);
                tileAcquireTile.c = iMin;
                AsyncListUtil.this.c.fillData(tileAcquireTile.a, tileAcquireTile.b, iMin);
                flushTileCache(i3);
                addTile(tileAcquireTile);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
            public void recycleTile(TileList.Tile<T> tile) {
                AsyncListUtil.this.c.recycleData(tile.a, tile.c);
                tile.d = this.a;
                this.a = tile;
            }

            @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
            public void refresh(int i2) {
                this.c = i2;
                this.b.clear();
                int iRefreshData = AsyncListUtil.this.c.refreshData();
                this.d = iRefreshData;
                AsyncListUtil.this.f.updateItemCount(this.c, iRefreshData);
            }

            @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
            public void updateRange(int i2, int i3, int i4, int i5, int i6) {
                if (i2 > i3) {
                    return;
                }
                int tileStart = getTileStart(i2);
                int tileStart2 = getTileStart(i3);
                this.e = getTileStart(i4);
                int tileStart3 = getTileStart(i5);
                this.f = tileStart3;
                if (i6 == 1) {
                    requestTiles(this.e, tileStart2, i6, true);
                    requestTiles(tileStart2 + AsyncListUtil.this.b, this.f, i6, false);
                } else {
                    requestTiles(tileStart, tileStart3, i6, false);
                    requestTiles(this.e, tileStart - AsyncListUtil.this.b, i6, true);
                }
            }
        };
        this.r = backgroundCallback;
        this.a = cls;
        this.b = i;
        this.c = dataCallback;
        this.d = viewCallback;
        this.e = new TileList(i);
        MessageThreadUtil messageThreadUtil = new MessageThreadUtil();
        this.f = messageThreadUtil.getMainThreadProxy(mainThreadCallback);
        this.g = messageThreadUtil.getBackgroundProxy(backgroundCallback);
        refresh();
    }

    private boolean isRefreshPending() {
        return this.o != this.n;
    }

    @Nullable
    public T getItem(int i) {
        if (i < 0 || i >= this.m) {
            throw new IndexOutOfBoundsException(i + " is not within 0 and " + this.m);
        }
        T t = (T) this.e.getItemAt(i);
        if (t == null && !isRefreshPending()) {
            this.p.put(i, 0);
        }
        return t;
    }

    public int getItemCount() {
        return this.m;
    }

    public void log(String str, Object... objArr) {
        Log.d("AsyncListUtil", "[MAIN] " + String.format(str, objArr));
    }

    public void onRangeChanged() {
        if (isRefreshPending()) {
            return;
        }
        updateRange();
        this.k = true;
    }

    public void refresh() {
        this.p.clear();
        ThreadUtil.BackgroundCallback backgroundCallback = this.g;
        int i = this.o + 1;
        this.o = i;
        backgroundCallback.refresh(i);
    }

    public void updateRange() {
        int i;
        this.d.getItemRangeInto(this.h);
        int[] iArr = this.h;
        int i2 = iArr[0];
        int i3 = iArr[1];
        if (i2 > i3 || i2 < 0 || i3 >= this.m) {
            return;
        }
        if (this.k) {
            int[] iArr2 = this.i;
            if (i2 > iArr2[1] || (i = iArr2[0]) > i3) {
                this.l = 0;
            } else if (i2 < i) {
                this.l = 1;
            } else if (i2 > i) {
                this.l = 2;
            }
        } else {
            this.l = 0;
        }
        int[] iArr3 = this.i;
        iArr3[0] = i2;
        iArr3[1] = i3;
        this.d.extendRangeInto(iArr, this.j, this.l);
        int[] iArr4 = this.j;
        iArr4[0] = Math.min(this.h[0], Math.max(iArr4[0], 0));
        int[] iArr5 = this.j;
        iArr5[1] = Math.max(this.h[1], Math.min(iArr5[1], this.m - 1));
        ThreadUtil.BackgroundCallback backgroundCallback = this.g;
        int[] iArr6 = this.h;
        int i4 = iArr6[0];
        int i5 = iArr6[1];
        int[] iArr7 = this.j;
        backgroundCallback.updateRange(i4, i5, iArr7[0], iArr7[1], this.l);
    }
}
