package androidx.emoji2.text.flatbuffer;

import androidx.emoji2.text.flatbuffer.Utf8Old;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.StandardCharsets;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes.dex */
public class Utf8Old extends Utf8 {
    public static final ThreadLocal b = ThreadLocal.withInitial(new Supplier() { // from class: com.realsil.sdk.bbpro.n1.a
        @Override // java.util.function.Supplier
        public final Object get() {
            return Utf8Old.lambda$static$0();
        }
    });

    public static class Cache {
        public final CharsetEncoder a;
        public final CharsetDecoder b;
        public CharSequence c = null;
        public ByteBuffer d = null;

        public Cache() {
            Charset charset = StandardCharsets.UTF_8;
            this.a = charset.newEncoder();
            this.b = charset.newDecoder();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Cache lambda$static$0() {
        return new Cache();
    }

    @Override // androidx.emoji2.text.flatbuffer.Utf8
    public String decodeUtf8(ByteBuffer byteBuffer, int i, int i2) {
        CharsetDecoder charsetDecoder = ((Cache) b.get()).b;
        charsetDecoder.reset();
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.position(i);
        byteBufferDuplicate.limit(i + i2);
        try {
            return charsetDecoder.decode(byteBufferDuplicate).toString();
        } catch (CharacterCodingException e) {
            throw new IllegalArgumentException("Bad encoding", e);
        }
    }

    @Override // androidx.emoji2.text.flatbuffer.Utf8
    public void encodeUtf8(CharSequence charSequence, ByteBuffer byteBuffer) {
        Cache cache = (Cache) b.get();
        if (cache.c != charSequence) {
            encodedLength(charSequence);
        }
        byteBuffer.put(cache.d);
    }

    @Override // androidx.emoji2.text.flatbuffer.Utf8
    public int encodedLength(CharSequence charSequence) {
        Cache cache = (Cache) b.get();
        int length = (int) (charSequence.length() * cache.a.maxBytesPerChar());
        ByteBuffer byteBuffer = cache.d;
        if (byteBuffer == null || byteBuffer.capacity() < length) {
            cache.d = ByteBuffer.allocate(Math.max(128, length));
        }
        cache.d.clear();
        cache.c = charSequence;
        CoderResult coderResultEncode = cache.a.encode(charSequence instanceof CharBuffer ? (CharBuffer) charSequence : CharBuffer.wrap(charSequence), cache.d, true);
        if (coderResultEncode.isError()) {
            try {
                coderResultEncode.throwException();
            } catch (CharacterCodingException e) {
                throw new IllegalArgumentException("bad character encoding", e);
            }
        }
        cache.d.flip();
        return cache.d.remaining();
    }
}
