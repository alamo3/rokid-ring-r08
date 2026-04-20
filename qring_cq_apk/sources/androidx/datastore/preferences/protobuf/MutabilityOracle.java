package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
interface MutabilityOracle {

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.MutabilityOracle$1, reason: invalid class name */
    public class AnonymousClass1 implements MutabilityOracle {
        @Override // androidx.datastore.preferences.protobuf.MutabilityOracle
        public void ensureMutable() {
            throw new UnsupportedOperationException();
        }
    }

    void ensureMutable();
}
