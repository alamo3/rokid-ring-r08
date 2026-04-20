package androidx.camera.view;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;

/* JADX INFO: loaded from: classes.dex */
final class ForwardingLiveData<T> extends MediatorLiveData<T> {
    public LiveData b;

    @Override // androidx.lifecycle.LiveData
    public T getValue() {
        LiveData liveData = this.b;
        if (liveData == null) {
            return null;
        }
        return (T) liveData.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setSource(@NonNull LiveData<T> liveData) {
        LiveData<S> liveData2 = this.b;
        if (liveData2 != 0) {
            super.removeSource(liveData2);
        }
        this.b = liveData;
        super.addSource(liveData, new Observer() { // from class: androidx.camera.view.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.a.setValue(obj);
            }
        });
    }
}
