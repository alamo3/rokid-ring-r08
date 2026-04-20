package androidx.work.impl;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.work.Operation;
import androidx.work.impl.utils.futures.SettableFuture;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class OperationImpl implements Operation {
    public final MutableLiveData c = new MutableLiveData();
    public final SettableFuture d = SettableFuture.create();

    public OperationImpl() {
        setState(Operation.b);
    }

    @Override // androidx.work.Operation
    @NonNull
    public ListenableFuture<Operation.State.SUCCESS> getResult() {
        return this.d;
    }

    @Override // androidx.work.Operation
    @NonNull
    public LiveData<Operation.State> getState() {
        return this.c;
    }

    public void setState(@NonNull Operation.State state) {
        this.c.postValue(state);
        if (state instanceof Operation.State.SUCCESS) {
            this.d.set((Operation.State.SUCCESS) state);
        } else if (state instanceof Operation.State.FAILURE) {
            this.d.setException(((Operation.State.FAILURE) state).getThrowable());
        }
    }
}
