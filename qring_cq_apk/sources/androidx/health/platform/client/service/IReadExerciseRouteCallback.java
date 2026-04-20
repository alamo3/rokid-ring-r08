package androidx.health.platform.client.service;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import androidx.health.platform.client.error.ErrorStatus;
import androidx.health.platform.client.response.ReadExerciseRouteResponse;

/* JADX INFO: loaded from: classes2.dex */
public interface IReadExerciseRouteCallback extends IInterface {

    public static class Default implements IReadExerciseRouteCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // androidx.health.platform.client.service.IReadExerciseRouteCallback
        public void onError(ErrorStatus errorStatus) throws RemoteException {
        }

        @Override // androidx.health.platform.client.service.IReadExerciseRouteCallback
        public void onSuccess(ReadExerciseRouteResponse readExerciseRouteResponse) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements IReadExerciseRouteCallback {

        public static class Proxy implements IReadExerciseRouteCallback {
            public IBinder c;

            public Proxy(IBinder iBinder) {
                this.c = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.c;
            }

            public String getInterfaceDescriptor() {
                return "androidx.health.platform.client.service.IReadExerciseRouteCallback";
            }

            @Override // androidx.health.platform.client.service.IReadExerciseRouteCallback
            public void onError(ErrorStatus errorStatus) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.health.platform.client.service.IReadExerciseRouteCallback");
                    _Parcel.writeTypedObject(parcelObtain, errorStatus, 0);
                    this.c.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.health.platform.client.service.IReadExerciseRouteCallback
            public void onSuccess(ReadExerciseRouteResponse readExerciseRouteResponse) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.health.platform.client.service.IReadExerciseRouteCallback");
                    _Parcel.writeTypedObject(parcelObtain, readExerciseRouteResponse, 0);
                    this.c.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "androidx.health.platform.client.service.IReadExerciseRouteCallback");
        }

        public static IReadExerciseRouteCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("androidx.health.platform.client.service.IReadExerciseRouteCallback");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IReadExerciseRouteCallback)) ? new Proxy(iBinder) : (IReadExerciseRouteCallback) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // androidx.health.platform.client.service.IReadExerciseRouteCallback
        public abstract /* synthetic */ void onError(ErrorStatus errorStatus) throws RemoteException;

        @Override // androidx.health.platform.client.service.IReadExerciseRouteCallback
        public abstract /* synthetic */ void onSuccess(ReadExerciseRouteResponse readExerciseRouteResponse) throws RemoteException;

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface("androidx.health.platform.client.service.IReadExerciseRouteCallback");
            }
            if (i == 1598968902) {
                parcel2.writeString("androidx.health.platform.client.service.IReadExerciseRouteCallback");
                return true;
            }
            if (i == 1) {
                onSuccess((ReadExerciseRouteResponse) _Parcel.readTypedObject(parcel, ReadExerciseRouteResponse.CREATOR));
            } else {
                if (i != 2) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                onError((ErrorStatus) _Parcel.readTypedObject(parcel, ErrorStatus.CREATOR));
            }
            return true;
        }
    }

    public static class _Parcel {
        /* JADX INFO: Access modifiers changed from: private */
        public static <T> T readTypedObject(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void writeTypedObject(Parcel parcel, T t, int i) {
            if (t == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t.writeToParcel(parcel, i);
            }
        }
    }

    void onError(ErrorStatus errorStatus) throws RemoteException;

    void onSuccess(ReadExerciseRouteResponse readExerciseRouteResponse) throws RemoteException;
}
