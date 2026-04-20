package androidx.camera.camera2.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.CameraState;
import androidx.camera.core.Logger;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.CameraStateRegistry;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
class CameraStateMachine {
    public final CameraStateRegistry a;
    public final MutableLiveData b;

    /* JADX INFO: renamed from: androidx.camera.camera2.internal.CameraStateMachine$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[CameraInternal.State.values().length];
            a = iArr;
            try {
                iArr[CameraInternal.State.PENDING_OPEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[CameraInternal.State.OPENING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[CameraInternal.State.OPEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[CameraInternal.State.CONFIGURED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[CameraInternal.State.CLOSING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[CameraInternal.State.RELEASING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[CameraInternal.State.CLOSED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[CameraInternal.State.RELEASED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public CameraStateMachine(@NonNull CameraStateRegistry cameraStateRegistry) {
        this.a = cameraStateRegistry;
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.b = mutableLiveData;
        mutableLiveData.postValue(CameraState.create(CameraState.Type.CLOSED));
    }

    private CameraState onCameraPendingOpen() {
        return this.a.isCameraClosing() ? CameraState.create(CameraState.Type.OPENING) : CameraState.create(CameraState.Type.PENDING_OPEN);
    }

    @NonNull
    public LiveData<CameraState> getStateLiveData() {
        return this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void updateState(@NonNull CameraInternal.State state, @Nullable CameraState.StateError stateError) {
        CameraState cameraStateOnCameraPendingOpen;
        switch (AnonymousClass1.a[state.ordinal()]) {
            case 1:
                cameraStateOnCameraPendingOpen = onCameraPendingOpen();
                break;
            case 2:
                cameraStateOnCameraPendingOpen = CameraState.create(CameraState.Type.OPENING, stateError);
                break;
            case 3:
            case 4:
                cameraStateOnCameraPendingOpen = CameraState.create(CameraState.Type.OPEN, stateError);
                break;
            case 5:
            case 6:
                cameraStateOnCameraPendingOpen = CameraState.create(CameraState.Type.CLOSING, stateError);
                break;
            case 7:
            case 8:
                cameraStateOnCameraPendingOpen = CameraState.create(CameraState.Type.CLOSED, stateError);
                break;
            default:
                throw new IllegalStateException("Unknown internal camera state: " + state);
        }
        Logger.d("CameraStateMachine", "New public camera state " + cameraStateOnCameraPendingOpen + " from " + state + " and " + stateError);
        if (Objects.equals((CameraState) this.b.getValue(), cameraStateOnCameraPendingOpen)) {
            return;
        }
        Logger.d("CameraStateMachine", "Publishing new public camera state " + cameraStateOnCameraPendingOpen);
        this.b.postValue(cameraStateOnCameraPendingOpen);
    }
}
