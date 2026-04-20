package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public class SortedList<T> {
    public Object[] a;
    public Object[] b;
    public int c;
    public int d;
    public int e;
    public Callback f;
    public BatchedCallback g;
    public int h;
    public final Class i;

    public static class BatchedCallback<T2> extends Callback<T2> {
        public final Callback a;
        public final BatchingListUpdateCallback b;

        public BatchedCallback(Callback<T2> callback) {
            this.a = callback;
            this.b = new BatchingListUpdateCallback(callback);
        }

        @Override // androidx.recyclerview.widget.SortedList.Callback
        public boolean areContentsTheSame(T2 t2, T2 t22) {
            return this.a.areContentsTheSame(t2, t22);
        }

        @Override // androidx.recyclerview.widget.SortedList.Callback
        public boolean areItemsTheSame(T2 t2, T2 t22) {
            return this.a.areItemsTheSame(t2, t22);
        }

        @Override // androidx.recyclerview.widget.SortedList.Callback, java.util.Comparator
        public int compare(T2 t2, T2 t22) {
            return this.a.compare(t2, t22);
        }

        public void dispatchLastEvent() {
            this.b.dispatchLastEvent();
        }

        @Override // androidx.recyclerview.widget.SortedList.Callback
        @Nullable
        public Object getChangePayload(T2 t2, T2 t22) {
            return this.a.getChangePayload(t2, t22);
        }

        @Override // androidx.recyclerview.widget.SortedList.Callback
        public void onChanged(int i, int i2) {
            this.b.onChanged(i, i2, null);
        }

        @Override // androidx.recyclerview.widget.SortedList.Callback, androidx.recyclerview.widget.ListUpdateCallback
        public void onInserted(int i, int i2) {
            this.b.onInserted(i, i2);
        }

        @Override // androidx.recyclerview.widget.SortedList.Callback, androidx.recyclerview.widget.ListUpdateCallback
        public void onMoved(int i, int i2) {
            this.b.onMoved(i, i2);
        }

        @Override // androidx.recyclerview.widget.SortedList.Callback, androidx.recyclerview.widget.ListUpdateCallback
        public void onRemoved(int i, int i2) {
            this.b.onRemoved(i, i2);
        }

        @Override // androidx.recyclerview.widget.SortedList.Callback, androidx.recyclerview.widget.ListUpdateCallback
        public void onChanged(int i, int i2, Object obj) {
            this.b.onChanged(i, i2, obj);
        }
    }

    public static abstract class Callback<T2> implements Comparator<T2>, ListUpdateCallback {
        public abstract boolean areContentsTheSame(T2 t2, T2 t22);

        public abstract boolean areItemsTheSame(T2 t2, T2 t22);

        @Override // java.util.Comparator
        public abstract int compare(T2 t2, T2 t22);

        @Nullable
        public Object getChangePayload(T2 t2, T2 t22) {
            return null;
        }

        public abstract void onChanged(int i, int i2);

        public void onChanged(int i, int i2, Object obj) {
            onChanged(i, i2);
        }

        public abstract /* synthetic */ void onInserted(int i, int i2);

        public abstract /* synthetic */ void onMoved(int i, int i2);

        public abstract /* synthetic */ void onRemoved(int i, int i2);
    }

    public SortedList(@NonNull Class<T> cls, @NonNull Callback<T> callback) {
        this(cls, callback, 10);
    }

    private void addAllInternal(T[] tArr) {
        if (tArr.length < 1) {
            return;
        }
        int iSortAndDedup = sortAndDedup(tArr);
        if (this.h != 0) {
            merge(tArr, iSortAndDedup);
            return;
        }
        this.a = tArr;
        this.h = iSortAndDedup;
        this.f.onInserted(0, iSortAndDedup);
    }

    private void addToData(int i, T t) {
        int i2 = this.h;
        if (i > i2) {
            throw new IndexOutOfBoundsException("cannot add item to " + i + " because size is " + this.h);
        }
        Object[] objArr = this.a;
        if (i2 == objArr.length) {
            Object[] objArr2 = (Object[]) Array.newInstance((Class<?>) this.i, objArr.length + 10);
            System.arraycopy(this.a, 0, objArr2, 0, i);
            objArr2[i] = t;
            System.arraycopy(this.a, i, objArr2, i + 1, this.h - i);
            this.a = objArr2;
        } else {
            System.arraycopy(objArr, i, objArr, i + 1, i2 - i);
            this.a[i] = t;
        }
        this.h++;
    }

    private T[] copyArray(T[] tArr) {
        T[] tArr2 = (T[]) ((Object[]) Array.newInstance((Class<?>) this.i, tArr.length));
        System.arraycopy(tArr, 0, tArr2, 0, tArr.length);
        return tArr2;
    }

    private int findIndexOf(T t, T[] tArr, int i, int i2, int i3) {
        while (i < i2) {
            int i4 = (i + i2) / 2;
            T t2 = tArr[i4];
            int iCompare = this.f.compare(t2, t);
            if (iCompare < 0) {
                i = i4 + 1;
            } else {
                if (iCompare == 0) {
                    if (this.f.areItemsTheSame(t2, t)) {
                        return i4;
                    }
                    int iLinearEqualitySearch = linearEqualitySearch(t, i4, i, i2);
                    return (i3 == 1 && iLinearEqualitySearch == -1) ? i4 : iLinearEqualitySearch;
                }
                i2 = i4;
            }
        }
        if (i3 == 1) {
            return i;
        }
        return -1;
    }

    private int findSameItem(T t, T[] tArr, int i, int i2) {
        while (i < i2) {
            if (this.f.areItemsTheSame(tArr[i], t)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    private int linearEqualitySearch(T t, int i, int i2, int i3) {
        Object obj;
        for (int i4 = i - 1; i4 >= i2; i4--) {
            Object obj2 = this.a[i4];
            if (this.f.compare(obj2, t) != 0) {
                break;
            }
            if (this.f.areItemsTheSame(obj2, t)) {
                return i4;
            }
        }
        do {
            i++;
            if (i >= i3) {
                return -1;
            }
            obj = this.a[i];
            if (this.f.compare(obj, t) != 0) {
                return -1;
            }
        } while (!this.f.areItemsTheSame(obj, t));
        return i;
    }

    private void merge(T[] tArr, int i) {
        boolean z = this.f instanceof BatchedCallback;
        if (!z) {
            beginBatchedUpdates();
        }
        this.b = this.a;
        int i2 = 0;
        this.c = 0;
        int i3 = this.h;
        this.d = i3;
        this.a = (Object[]) Array.newInstance((Class<?>) this.i, i3 + i + 10);
        this.e = 0;
        while (true) {
            int i4 = this.c;
            int i5 = this.d;
            if (i4 >= i5 && i2 >= i) {
                break;
            }
            if (i4 == i5) {
                int i6 = i - i2;
                System.arraycopy(tArr, i2, this.a, this.e, i6);
                int i7 = this.e + i6;
                this.e = i7;
                this.h += i6;
                this.f.onInserted(i7 - i6, i6);
                break;
            }
            if (i2 == i) {
                int i8 = i5 - i4;
                System.arraycopy(this.b, i4, this.a, this.e, i8);
                this.e += i8;
                break;
            }
            Object obj = this.b[i4];
            T t = tArr[i2];
            int iCompare = this.f.compare(obj, t);
            if (iCompare > 0) {
                Object[] objArr = this.a;
                int i9 = this.e;
                this.e = i9 + 1;
                objArr[i9] = t;
                this.h++;
                i2++;
                this.f.onInserted(i9, 1);
            } else if (iCompare == 0 && this.f.areItemsTheSame(obj, t)) {
                Object[] objArr2 = this.a;
                int i10 = this.e;
                this.e = i10 + 1;
                objArr2[i10] = t;
                i2++;
                this.c++;
                if (!this.f.areContentsTheSame(obj, t)) {
                    Callback callback = this.f;
                    callback.onChanged(this.e - 1, 1, callback.getChangePayload(obj, t));
                }
            } else {
                Object[] objArr3 = this.a;
                int i11 = this.e;
                this.e = i11 + 1;
                objArr3[i11] = obj;
                this.c++;
            }
        }
        this.b = null;
        if (z) {
            return;
        }
        endBatchedUpdates();
    }

    private void removeItemAtIndex(int i, boolean z) {
        Object[] objArr = this.a;
        System.arraycopy(objArr, i + 1, objArr, i, (this.h - i) - 1);
        int i2 = this.h - 1;
        this.h = i2;
        this.a[i2] = null;
        if (z) {
            this.f.onRemoved(i, 1);
        }
    }

    private void replaceAllInsert(T t) {
        Object[] objArr = this.a;
        int i = this.e;
        objArr[i] = t;
        this.e = i + 1;
        this.h++;
        this.f.onInserted(i, 1);
    }

    private void replaceAllInternal(@NonNull T[] tArr) {
        boolean z = this.f instanceof BatchedCallback;
        if (!z) {
            beginBatchedUpdates();
        }
        this.c = 0;
        this.d = this.h;
        this.b = this.a;
        this.e = 0;
        int iSortAndDedup = sortAndDedup(tArr);
        this.a = (Object[]) Array.newInstance((Class<?>) this.i, iSortAndDedup);
        while (true) {
            int i = this.e;
            if (i >= iSortAndDedup && this.c >= this.d) {
                break;
            }
            int i2 = this.c;
            int i3 = this.d;
            if (i2 >= i3) {
                int i4 = iSortAndDedup - i;
                System.arraycopy(tArr, i, this.a, i, i4);
                this.e += i4;
                this.h += i4;
                this.f.onInserted(i, i4);
                break;
            }
            if (i >= iSortAndDedup) {
                int i5 = i3 - i2;
                this.h -= i5;
                this.f.onRemoved(i, i5);
                break;
            }
            Object obj = this.b[i2];
            T t = tArr[i];
            int iCompare = this.f.compare(obj, t);
            if (iCompare < 0) {
                replaceAllRemove();
            } else if (iCompare > 0) {
                replaceAllInsert(t);
            } else if (this.f.areItemsTheSame(obj, t)) {
                Object[] objArr = this.a;
                int i6 = this.e;
                objArr[i6] = t;
                this.c++;
                this.e = i6 + 1;
                if (!this.f.areContentsTheSame(obj, t)) {
                    Callback callback = this.f;
                    callback.onChanged(this.e - 1, 1, callback.getChangePayload(obj, t));
                }
            } else {
                replaceAllRemove();
                replaceAllInsert(t);
            }
        }
        this.b = null;
        if (z) {
            return;
        }
        endBatchedUpdates();
    }

    private void replaceAllRemove() {
        this.h--;
        this.c++;
        this.f.onRemoved(this.e, 1);
    }

    private int sortAndDedup(@NonNull T[] tArr) {
        if (tArr.length == 0) {
            return 0;
        }
        Arrays.sort(tArr, this.f);
        int i = 0;
        int i2 = 1;
        for (int i3 = 1; i3 < tArr.length; i3++) {
            T t = tArr[i3];
            if (this.f.compare(tArr[i], t) == 0) {
                int iFindSameItem = findSameItem(t, tArr, i, i2);
                if (iFindSameItem != -1) {
                    tArr[iFindSameItem] = t;
                } else {
                    if (i2 != i3) {
                        tArr[i2] = t;
                    }
                    i2++;
                }
            } else {
                if (i2 != i3) {
                    tArr[i2] = t;
                }
                i = i2;
                i2++;
            }
        }
        return i2;
    }

    private void throwIfInMutationOperation() {
        if (this.b != null) {
            throw new IllegalStateException("Data cannot be mutated in the middle of a batch update operation such as addAll or replaceAll.");
        }
    }

    public int add(T t) {
        throwIfInMutationOperation();
        return add(t, true);
    }

    public void addAll(@NonNull T[] tArr, boolean z) {
        throwIfInMutationOperation();
        if (tArr.length == 0) {
            return;
        }
        if (z) {
            addAllInternal(tArr);
        } else {
            addAllInternal(copyArray(tArr));
        }
    }

    public void beginBatchedUpdates() {
        throwIfInMutationOperation();
        Callback callback = this.f;
        if (callback instanceof BatchedCallback) {
            return;
        }
        if (this.g == null) {
            this.g = new BatchedCallback(callback);
        }
        this.f = this.g;
    }

    public void clear() {
        throwIfInMutationOperation();
        int i = this.h;
        if (i == 0) {
            return;
        }
        Arrays.fill(this.a, 0, i, (Object) null);
        this.h = 0;
        this.f.onRemoved(0, i);
    }

    public void endBatchedUpdates() {
        throwIfInMutationOperation();
        Callback callback = this.f;
        if (callback instanceof BatchedCallback) {
            ((BatchedCallback) callback).dispatchLastEvent();
        }
        Callback callback2 = this.f;
        BatchedCallback batchedCallback = this.g;
        if (callback2 == batchedCallback) {
            this.f = batchedCallback.a;
        }
    }

    public T get(int i) throws IndexOutOfBoundsException {
        int i2;
        if (i < this.h && i >= 0) {
            Object[] objArr = this.b;
            return (objArr == null || i < (i2 = this.e)) ? (T) this.a[i] : (T) objArr[(i - i2) + this.c];
        }
        throw new IndexOutOfBoundsException("Asked to get item at " + i + " but size is " + this.h);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int indexOf(T t) {
        if (this.b == null) {
            return findIndexOf(t, this.a, 0, this.h, 4);
        }
        int iFindIndexOf = findIndexOf(t, this.a, 0, this.e, 4);
        if (iFindIndexOf != -1) {
            return iFindIndexOf;
        }
        int iFindIndexOf2 = findIndexOf(t, this.b, this.c, this.d, 4);
        if (iFindIndexOf2 != -1) {
            return (iFindIndexOf2 - this.c) + this.e;
        }
        return -1;
    }

    public void recalculatePositionOfItemAt(int i) {
        throwIfInMutationOperation();
        T t = get(i);
        removeItemAtIndex(i, false);
        int iAdd = add(t, false);
        if (i != iAdd) {
            this.f.onMoved(i, iAdd);
        }
    }

    public boolean remove(T t) {
        throwIfInMutationOperation();
        return remove(t, true);
    }

    public T removeItemAt(int i) {
        throwIfInMutationOperation();
        T t = get(i);
        removeItemAtIndex(i, true);
        return t;
    }

    public void replaceAll(@NonNull T[] tArr, boolean z) {
        throwIfInMutationOperation();
        if (z) {
            replaceAllInternal(tArr);
        } else {
            replaceAllInternal(copyArray(tArr));
        }
    }

    public int size() {
        return this.h;
    }

    public void updateItemAt(int i, T t) {
        throwIfInMutationOperation();
        T t2 = get(i);
        boolean z = t2 == t || !this.f.areContentsTheSame(t2, t);
        if (t2 != t && this.f.compare(t2, t) == 0) {
            this.a[i] = t;
            if (z) {
                Callback callback = this.f;
                callback.onChanged(i, 1, callback.getChangePayload(t2, t));
                return;
            }
            return;
        }
        if (z) {
            Callback callback2 = this.f;
            callback2.onChanged(i, 1, callback2.getChangePayload(t2, t));
        }
        removeItemAtIndex(i, false);
        int iAdd = add(t, false);
        if (i != iAdd) {
            this.f.onMoved(i, iAdd);
        }
    }

    public SortedList(@NonNull Class<T> cls, @NonNull Callback<T> callback, int i) {
        this.i = cls;
        this.a = (Object[]) Array.newInstance((Class<?>) cls, i);
        this.f = callback;
        this.h = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int add(T t, boolean z) {
        int iFindIndexOf = findIndexOf(t, this.a, 0, this.h, 1);
        if (iFindIndexOf == -1) {
            iFindIndexOf = 0;
        } else if (iFindIndexOf < this.h) {
            Object obj = this.a[iFindIndexOf];
            if (this.f.areItemsTheSame(obj, t)) {
                if (this.f.areContentsTheSame(obj, t)) {
                    this.a[iFindIndexOf] = t;
                    return iFindIndexOf;
                }
                this.a[iFindIndexOf] = t;
                Callback callback = this.f;
                callback.onChanged(iFindIndexOf, 1, callback.getChangePayload(obj, t));
                return iFindIndexOf;
            }
        }
        addToData(iFindIndexOf, t);
        if (z) {
            this.f.onInserted(iFindIndexOf, 1);
        }
        return iFindIndexOf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean remove(T t, boolean z) {
        int iFindIndexOf = findIndexOf(t, this.a, 0, this.h, 2);
        if (iFindIndexOf == -1) {
            return false;
        }
        removeItemAtIndex(iFindIndexOf, z);
        return true;
    }

    public void replaceAll(@NonNull T... tArr) {
        replaceAll(tArr, false);
    }

    public void addAll(@NonNull T... tArr) {
        addAll(tArr, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void replaceAll(@NonNull Collection<T> collection) {
        replaceAll(collection.toArray((Object[]) Array.newInstance((Class<?>) this.i, collection.size())), true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void addAll(@NonNull Collection<T> collection) {
        addAll(collection.toArray((Object[]) Array.newInstance((Class<?>) this.i, collection.size())), true);
    }
}
