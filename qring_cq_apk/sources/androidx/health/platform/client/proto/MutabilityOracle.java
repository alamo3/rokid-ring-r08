package androidx.health.platform.client.proto;

/* JADX INFO: loaded from: classes2.dex */
interface MutabilityOracle {

    /* JADX INFO: renamed from: androidx.health.platform.client.proto.MutabilityOracle$1, reason: invalid class name */
    public class AnonymousClass1 implements MutabilityOracle {
        @Override // androidx.health.platform.client.proto.MutabilityOracle
        public void ensureMutable() {
            throw new UnsupportedOperationException();
        }
    }

    void ensureMutable();
}
