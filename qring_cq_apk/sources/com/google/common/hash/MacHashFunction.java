package com.google.common.hash;

import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.Immutable;
import java.nio.ByteBuffer;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;

/* JADX INFO: loaded from: classes2.dex */
@Immutable
@ElementTypesAreNonnullByDefault
final class MacHashFunction extends AbstractHashFunction {
    public final Mac a;
    public final Key b;
    public final String e;
    public final int f;
    public final boolean g;

    public static final class MacHasher extends AbstractByteHasher {
        public final Mac b;
        public boolean c;

        private void checkNotDone() {
            Preconditions.checkState(!this.c, "Cannot re-use a Hasher after calling hash() on it");
        }

        @Override // com.google.common.hash.AbstractByteHasher, com.google.common.hash.AbstractHasher, com.google.common.hash.Hasher
        public HashCode hash() {
            checkNotDone();
            this.c = true;
            return HashCode.fromBytesNoCopy(this.b.doFinal());
        }

        @Override // com.google.common.hash.AbstractByteHasher
        public void update(byte b) {
            checkNotDone();
            this.b.update(b);
        }

        private MacHasher(Mac mac) {
            this.b = mac;
        }

        @Override // com.google.common.hash.AbstractByteHasher
        public void update(byte[] bArr) {
            checkNotDone();
            this.b.update(bArr);
        }

        @Override // com.google.common.hash.AbstractByteHasher
        public void update(byte[] bArr, int i, int i2) {
            checkNotDone();
            this.b.update(bArr, i, i2);
        }

        @Override // com.google.common.hash.AbstractByteHasher
        public void update(ByteBuffer byteBuffer) {
            checkNotDone();
            Preconditions.checkNotNull(byteBuffer);
            this.b.update(byteBuffer);
        }
    }

    public MacHashFunction(String str, Key key, String str2) {
        Mac mac = getMac(str, key);
        this.a = mac;
        this.b = (Key) Preconditions.checkNotNull(key);
        this.e = (String) Preconditions.checkNotNull(str2);
        this.f = mac.getMacLength() * 8;
        this.g = supportsClone(mac);
    }

    private static Mac getMac(String str, Key key) {
        try {
            Mac mac = Mac.getInstance(str);
            mac.init(key);
            return mac;
        } catch (InvalidKeyException e) {
            throw new IllegalArgumentException(e);
        } catch (NoSuchAlgorithmException e2) {
            throw new IllegalStateException(e2);
        }
    }

    private static boolean supportsClone(Mac mac) {
        try {
            mac.clone();
            return true;
        } catch (CloneNotSupportedException unused) {
            return false;
        }
    }

    @Override // com.google.common.hash.AbstractHashFunction, com.google.common.hash.HashFunction
    public int bits() {
        return this.f;
    }

    @Override // com.google.common.hash.AbstractHashFunction, com.google.common.hash.HashFunction
    public Hasher newHasher() {
        if (this.g) {
            try {
                return new MacHasher((Mac) this.a.clone());
            } catch (CloneNotSupportedException unused) {
            }
        }
        return new MacHasher(getMac(this.a.getAlgorithm(), this.b));
    }

    public String toString() {
        return this.e;
    }
}
