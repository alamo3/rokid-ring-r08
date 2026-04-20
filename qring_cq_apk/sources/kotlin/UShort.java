package kotlin;

import com.google.firebase.messaging.Constants;
import kotlin.internal.InlineOnly;
import kotlin.internal.IntrinsicConstEvaluation;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.UIntRange;
import kotlin.ranges.URangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@SinceKotlin(version = "1.5")
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0005\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087@\u0018\u0000 x2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001yB\u0011\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0000H\u0097\n¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000eH\u0087\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0011H\u0087\n¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b\u0014\u0010\nJ\u0018\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b\u0016\u0010\rJ\u0018\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u000eH\u0087\n¢\u0006\u0004\b\u0017\u0010\u0010J\u0018\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0011H\u0087\n¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b\u001a\u0010\nJ\u0018\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b\u001c\u0010\rJ\u0018\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u000eH\u0087\n¢\u0006\u0004\b\u001d\u0010\u0010J\u0018\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0011H\u0087\n¢\u0006\u0004\b\u001e\u0010\u0019J\u0018\u0010 \u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b\u001f\u0010\nJ\u0018\u0010 \u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b!\u0010\rJ\u0018\u0010 \u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u000eH\u0087\n¢\u0006\u0004\b\"\u0010\u0010J\u0018\u0010 \u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0011H\u0087\n¢\u0006\u0004\b#\u0010\u0019J\u0018\u0010%\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b$\u0010\nJ\u0018\u0010%\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b&\u0010\rJ\u0018\u0010%\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u000eH\u0087\n¢\u0006\u0004\b'\u0010\u0010J\u0018\u0010%\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0011H\u0087\n¢\u0006\u0004\b(\u0010\u0019J\u0018\u0010*\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b)\u0010\nJ\u0018\u0010*\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b+\u0010\rJ\u0018\u0010*\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u000eH\u0087\n¢\u0006\u0004\b,\u0010\u0010J\u0018\u0010*\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0011H\u0087\n¢\u0006\u0004\b-\u0010\u0019J\u0018\u0010/\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\b¢\u0006\u0004\b.\u0010\nJ\u0018\u0010/\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\b0\u0010\rJ\u0018\u0010/\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u000eH\u0087\b¢\u0006\u0004\b1\u0010\u0010J\u0018\u0010/\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0011H\u0087\b¢\u0006\u0004\b2\u0010\u0019J\u0018\u00105\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\b¢\u0006\u0004\b3\u00104J\u0018\u00105\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\b6\u00107J\u0018\u00105\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u000eH\u0087\b¢\u0006\u0004\b8\u0010\u0010J\u0018\u00105\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0011H\u0087\b¢\u0006\u0004\b9\u0010\u0019J\u0013\u0010;\u001a\u00020\u0000H\u0087\nø\u0001\u0000¢\u0006\u0004\b:\u0010\u0005J\u0013\u0010=\u001a\u00020\u0000H\u0087\nø\u0001\u0000¢\u0006\u0004\b<\u0010\u0005J\u0018\u0010A\u001a\u00020>2\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b?\u0010@J\u0018\u0010C\u001a\u00020>2\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\bB\u0010@J\u0018\u0010E\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\f¢\u0006\u0004\bD\u00107J\u0018\u0010G\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\f¢\u0006\u0004\bF\u00107J\u0018\u0010I\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\f¢\u0006\u0004\bH\u00107J\u0013\u0010K\u001a\u00020\u0000H\u0087\bø\u0001\u0000¢\u0006\u0004\bJ\u0010\u0005J\u0010\u0010O\u001a\u00020LH\u0087\b¢\u0006\u0004\bM\u0010NJ\u0010\u0010Q\u001a\u00020\u0002H\u0087\b¢\u0006\u0004\bP\u0010\u0005J\u0010\u0010T\u001a\u00020\bH\u0087\b¢\u0006\u0004\bR\u0010SJ\u0010\u0010X\u001a\u00020UH\u0087\b¢\u0006\u0004\bV\u0010WJ\u0013\u0010Z\u001a\u00020\u0006H\u0087\bø\u0001\u0000¢\u0006\u0004\bY\u0010NJ\u0013\u0010\\\u001a\u00020\u0000H\u0087\bø\u0001\u0000¢\u0006\u0004\b[\u0010\u0005J\u0013\u0010^\u001a\u00020\u000eH\u0087\bø\u0001\u0000¢\u0006\u0004\b]\u0010SJ\u0013\u0010`\u001a\u00020\u0011H\u0087\bø\u0001\u0000¢\u0006\u0004\b_\u0010WJ\u0010\u0010d\u001a\u00020aH\u0087\b¢\u0006\u0004\bb\u0010cJ\u0010\u0010h\u001a\u00020eH\u0087\b¢\u0006\u0004\bf\u0010gJ\u000f\u0010l\u001a\u00020iH\u0016¢\u0006\u0004\bj\u0010kJ\u0010\u0010n\u001a\u00020\bHÖ\u0001¢\u0006\u0004\bm\u0010SJ\u001a\u0010s\u001a\u00020p2\b\u0010\u0007\u001a\u0004\u0018\u00010oHÖ\u0003¢\u0006\u0004\bq\u0010rR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\f\n\u0004\bt\u0010u\u0012\u0004\bv\u0010w\u0088\u0001\u0003\u0092\u0001\u00020\u0002\u0082\u0002\u0004\n\u0002\b!¨\u0006z"}, d2 = {"Lkotlin/UShort;", "", "", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "constructor-impl", "(S)S", "Lkotlin/UByte;", "other", "", "compareTo-7apg3OU", "(SB)I", "compareTo", "compareTo-xj2QHRw", "(SS)I", "Lkotlin/UInt;", "compareTo-WZ4Q5Ns", "(SI)I", "Lkotlin/ULong;", "compareTo-VKZWuLQ", "(SJ)I", "plus-7apg3OU", "plus", "plus-xj2QHRw", "plus-WZ4Q5Ns", "plus-VKZWuLQ", "(SJ)J", "minus-7apg3OU", "minus", "minus-xj2QHRw", "minus-WZ4Q5Ns", "minus-VKZWuLQ", "times-7apg3OU", "times", "times-xj2QHRw", "times-WZ4Q5Ns", "times-VKZWuLQ", "div-7apg3OU", "div", "div-xj2QHRw", "div-WZ4Q5Ns", "div-VKZWuLQ", "rem-7apg3OU", "rem", "rem-xj2QHRw", "rem-WZ4Q5Ns", "rem-VKZWuLQ", "floorDiv-7apg3OU", "floorDiv", "floorDiv-xj2QHRw", "floorDiv-WZ4Q5Ns", "floorDiv-VKZWuLQ", "mod-7apg3OU", "(SB)B", "mod", "mod-xj2QHRw", "(SS)S", "mod-WZ4Q5Ns", "mod-VKZWuLQ", "inc-Mh2AYeg", "inc", "dec-Mh2AYeg", "dec", "Lkotlin/ranges/UIntRange;", "rangeTo-xj2QHRw", "(SS)Lkotlin/ranges/UIntRange;", "rangeTo", "rangeUntil-xj2QHRw", "rangeUntil", "and-xj2QHRw", "and", "or-xj2QHRw", "or", "xor-xj2QHRw", "xor", "inv-Mh2AYeg", "inv", "", "toByte-impl", "(S)B", "toByte", "toShort-impl", "toShort", "toInt-impl", "(S)I", "toInt", "", "toLong-impl", "(S)J", "toLong", "toUByte-w2LRezQ", "toUByte", "toUShort-Mh2AYeg", "toUShort", "toUInt-pVg5ArA", "toUInt", "toULong-s-VKNKU", "toULong", "", "toFloat-impl", "(S)F", "toFloat", "", "toDouble-impl", "(S)D", "toDouble", "", "toString-impl", "(S)Ljava/lang/String;", "toString", "hashCode-impl", "hashCode", "", "", "equals-impl", "(SLjava/lang/Object;)Z", "equals", "a", "S", "getData$annotations", "()V", "b", "Companion", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
@JvmInline
@WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
public final class UShort implements Comparable<UShort> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final short data;

    @PublishedApi
    @IntrinsicConstEvaluation
    private /* synthetic */ UShort(short s) {
        this.data = s;
    }

    @InlineOnly
    /* JADX INFO: renamed from: and-xj2QHRw, reason: not valid java name */
    private static final short m357andxj2QHRw(short s, short s2) {
        return m364constructorimpl((short) (s & s2));
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ UShort m358boximpl(short s) {
        return new UShort(s);
    }

    @InlineOnly
    /* JADX INFO: renamed from: compareTo-7apg3OU, reason: not valid java name */
    private static final int m359compareTo7apg3OU(short s, byte b) {
        return Intrinsics.compare(s & 65535, b & 255);
    }

    @InlineOnly
    /* JADX INFO: renamed from: compareTo-VKZWuLQ, reason: not valid java name */
    private static final int m360compareToVKZWuLQ(short s, long j) {
        return Long.compareUnsigned(ULong.m257constructorimpl(((long) s) & 65535), j);
    }

    @InlineOnly
    /* JADX INFO: renamed from: compareTo-WZ4Q5Ns, reason: not valid java name */
    private static final int m361compareToWZ4Q5Ns(short s, int i) {
        return Integer.compareUnsigned(UInt.m178constructorimpl(s & 65535), i);
    }

    @InlineOnly
    /* JADX INFO: renamed from: compareTo-xj2QHRw, reason: not valid java name */
    private int m362compareToxj2QHRw(short s) {
        return Intrinsics.compare(getData() & 65535, s & 65535);
    }

    @PublishedApi
    @IntrinsicConstEvaluation
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static short m364constructorimpl(short s) {
        return s;
    }

    @InlineOnly
    /* JADX INFO: renamed from: dec-Mh2AYeg, reason: not valid java name */
    private static final short m365decMh2AYeg(short s) {
        return m364constructorimpl((short) (s - 1));
    }

    @InlineOnly
    /* JADX INFO: renamed from: div-7apg3OU, reason: not valid java name */
    private static final int m366div7apg3OU(short s, byte b) {
        return Integer.divideUnsigned(UInt.m178constructorimpl(s & 65535), UInt.m178constructorimpl(b & 255));
    }

    @InlineOnly
    /* JADX INFO: renamed from: div-VKZWuLQ, reason: not valid java name */
    private static final long m367divVKZWuLQ(short s, long j) {
        return Long.divideUnsigned(ULong.m257constructorimpl(((long) s) & 65535), j);
    }

    @InlineOnly
    /* JADX INFO: renamed from: div-WZ4Q5Ns, reason: not valid java name */
    private static final int m368divWZ4Q5Ns(short s, int i) {
        return Integer.divideUnsigned(UInt.m178constructorimpl(s & 65535), i);
    }

    @InlineOnly
    /* JADX INFO: renamed from: div-xj2QHRw, reason: not valid java name */
    private static final int m369divxj2QHRw(short s, short s2) {
        return Integer.divideUnsigned(UInt.m178constructorimpl(s & 65535), UInt.m178constructorimpl(s2 & 65535));
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m370equalsimpl(short s, Object obj) {
        return (obj instanceof UShort) && s == ((UShort) obj).getData();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m371equalsimpl0(short s, short s2) {
        return s == s2;
    }

    @InlineOnly
    /* JADX INFO: renamed from: floorDiv-7apg3OU, reason: not valid java name */
    private static final int m372floorDiv7apg3OU(short s, byte b) {
        return Integer.divideUnsigned(UInt.m178constructorimpl(s & 65535), UInt.m178constructorimpl(b & 255));
    }

    @InlineOnly
    /* JADX INFO: renamed from: floorDiv-VKZWuLQ, reason: not valid java name */
    private static final long m373floorDivVKZWuLQ(short s, long j) {
        return Long.divideUnsigned(ULong.m257constructorimpl(((long) s) & 65535), j);
    }

    @InlineOnly
    /* JADX INFO: renamed from: floorDiv-WZ4Q5Ns, reason: not valid java name */
    private static final int m374floorDivWZ4Q5Ns(short s, int i) {
        return Integer.divideUnsigned(UInt.m178constructorimpl(s & 65535), i);
    }

    @InlineOnly
    /* JADX INFO: renamed from: floorDiv-xj2QHRw, reason: not valid java name */
    private static final int m375floorDivxj2QHRw(short s, short s2) {
        return Integer.divideUnsigned(UInt.m178constructorimpl(s & 65535), UInt.m178constructorimpl(s2 & 65535));
    }

    @PublishedApi
    public static /* synthetic */ void getData$annotations() {
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m376hashCodeimpl(short s) {
        return Short.hashCode(s);
    }

    @InlineOnly
    /* JADX INFO: renamed from: inc-Mh2AYeg, reason: not valid java name */
    private static final short m377incMh2AYeg(short s) {
        return m364constructorimpl((short) (s + 1));
    }

    @InlineOnly
    /* JADX INFO: renamed from: inv-Mh2AYeg, reason: not valid java name */
    private static final short m378invMh2AYeg(short s) {
        return m364constructorimpl((short) (~s));
    }

    @InlineOnly
    /* JADX INFO: renamed from: minus-7apg3OU, reason: not valid java name */
    private static final int m379minus7apg3OU(short s, byte b) {
        return UInt.m178constructorimpl(UInt.m178constructorimpl(s & 65535) - UInt.m178constructorimpl(b & 255));
    }

    @InlineOnly
    /* JADX INFO: renamed from: minus-VKZWuLQ, reason: not valid java name */
    private static final long m380minusVKZWuLQ(short s, long j) {
        return ULong.m257constructorimpl(ULong.m257constructorimpl(((long) s) & 65535) - j);
    }

    @InlineOnly
    /* JADX INFO: renamed from: minus-WZ4Q5Ns, reason: not valid java name */
    private static final int m381minusWZ4Q5Ns(short s, int i) {
        return UInt.m178constructorimpl(UInt.m178constructorimpl(s & 65535) - i);
    }

    @InlineOnly
    /* JADX INFO: renamed from: minus-xj2QHRw, reason: not valid java name */
    private static final int m382minusxj2QHRw(short s, short s2) {
        return UInt.m178constructorimpl(UInt.m178constructorimpl(s & 65535) - UInt.m178constructorimpl(s2 & 65535));
    }

    @InlineOnly
    /* JADX INFO: renamed from: mod-7apg3OU, reason: not valid java name */
    private static final byte m383mod7apg3OU(short s, byte b) {
        return UByte.m101constructorimpl((byte) Integer.remainderUnsigned(UInt.m178constructorimpl(s & 65535), UInt.m178constructorimpl(b & 255)));
    }

    @InlineOnly
    /* JADX INFO: renamed from: mod-VKZWuLQ, reason: not valid java name */
    private static final long m384modVKZWuLQ(short s, long j) {
        return Long.remainderUnsigned(ULong.m257constructorimpl(((long) s) & 65535), j);
    }

    @InlineOnly
    /* JADX INFO: renamed from: mod-WZ4Q5Ns, reason: not valid java name */
    private static final int m385modWZ4Q5Ns(short s, int i) {
        return Integer.remainderUnsigned(UInt.m178constructorimpl(s & 65535), i);
    }

    @InlineOnly
    /* JADX INFO: renamed from: mod-xj2QHRw, reason: not valid java name */
    private static final short m386modxj2QHRw(short s, short s2) {
        return m364constructorimpl((short) Integer.remainderUnsigned(UInt.m178constructorimpl(s & 65535), UInt.m178constructorimpl(s2 & 65535)));
    }

    @InlineOnly
    /* JADX INFO: renamed from: or-xj2QHRw, reason: not valid java name */
    private static final short m387orxj2QHRw(short s, short s2) {
        return m364constructorimpl((short) (s | s2));
    }

    @InlineOnly
    /* JADX INFO: renamed from: plus-7apg3OU, reason: not valid java name */
    private static final int m388plus7apg3OU(short s, byte b) {
        return UInt.m178constructorimpl(UInt.m178constructorimpl(s & 65535) + UInt.m178constructorimpl(b & 255));
    }

    @InlineOnly
    /* JADX INFO: renamed from: plus-VKZWuLQ, reason: not valid java name */
    private static final long m389plusVKZWuLQ(short s, long j) {
        return ULong.m257constructorimpl(ULong.m257constructorimpl(((long) s) & 65535) + j);
    }

    @InlineOnly
    /* JADX INFO: renamed from: plus-WZ4Q5Ns, reason: not valid java name */
    private static final int m390plusWZ4Q5Ns(short s, int i) {
        return UInt.m178constructorimpl(UInt.m178constructorimpl(s & 65535) + i);
    }

    @InlineOnly
    /* JADX INFO: renamed from: plus-xj2QHRw, reason: not valid java name */
    private static final int m391plusxj2QHRw(short s, short s2) {
        return UInt.m178constructorimpl(UInt.m178constructorimpl(s & 65535) + UInt.m178constructorimpl(s2 & 65535));
    }

    @InlineOnly
    /* JADX INFO: renamed from: rangeTo-xj2QHRw, reason: not valid java name */
    private static final UIntRange m392rangeToxj2QHRw(short s, short s2) {
        return new UIntRange(UInt.m178constructorimpl(s & 65535), UInt.m178constructorimpl(s2 & 65535), null);
    }

    @SinceKotlin(version = "1.9")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    @InlineOnly
    /* JADX INFO: renamed from: rangeUntil-xj2QHRw, reason: not valid java name */
    private static final UIntRange m393rangeUntilxj2QHRw(short s, short s2) {
        return URangesKt.m1350untilJ1ME1BU(UInt.m178constructorimpl(s & 65535), UInt.m178constructorimpl(s2 & 65535));
    }

    @InlineOnly
    /* JADX INFO: renamed from: rem-7apg3OU, reason: not valid java name */
    private static final int m394rem7apg3OU(short s, byte b) {
        return Integer.remainderUnsigned(UInt.m178constructorimpl(s & 65535), UInt.m178constructorimpl(b & 255));
    }

    @InlineOnly
    /* JADX INFO: renamed from: rem-VKZWuLQ, reason: not valid java name */
    private static final long m395remVKZWuLQ(short s, long j) {
        return Long.remainderUnsigned(ULong.m257constructorimpl(((long) s) & 65535), j);
    }

    @InlineOnly
    /* JADX INFO: renamed from: rem-WZ4Q5Ns, reason: not valid java name */
    private static final int m396remWZ4Q5Ns(short s, int i) {
        return Integer.remainderUnsigned(UInt.m178constructorimpl(s & 65535), i);
    }

    @InlineOnly
    /* JADX INFO: renamed from: rem-xj2QHRw, reason: not valid java name */
    private static final int m397remxj2QHRw(short s, short s2) {
        return Integer.remainderUnsigned(UInt.m178constructorimpl(s & 65535), UInt.m178constructorimpl(s2 & 65535));
    }

    @InlineOnly
    /* JADX INFO: renamed from: times-7apg3OU, reason: not valid java name */
    private static final int m398times7apg3OU(short s, byte b) {
        return UInt.m178constructorimpl(UInt.m178constructorimpl(s & 65535) * UInt.m178constructorimpl(b & 255));
    }

    @InlineOnly
    /* JADX INFO: renamed from: times-VKZWuLQ, reason: not valid java name */
    private static final long m399timesVKZWuLQ(short s, long j) {
        return ULong.m257constructorimpl(ULong.m257constructorimpl(((long) s) & 65535) * j);
    }

    @InlineOnly
    /* JADX INFO: renamed from: times-WZ4Q5Ns, reason: not valid java name */
    private static final int m400timesWZ4Q5Ns(short s, int i) {
        return UInt.m178constructorimpl(UInt.m178constructorimpl(s & 65535) * i);
    }

    @InlineOnly
    /* JADX INFO: renamed from: times-xj2QHRw, reason: not valid java name */
    private static final int m401timesxj2QHRw(short s, short s2) {
        return UInt.m178constructorimpl(UInt.m178constructorimpl(s & 65535) * UInt.m178constructorimpl(s2 & 65535));
    }

    @InlineOnly
    /* JADX INFO: renamed from: toByte-impl, reason: not valid java name */
    private static final byte m402toByteimpl(short s) {
        return (byte) s;
    }

    @InlineOnly
    /* JADX INFO: renamed from: toDouble-impl, reason: not valid java name */
    private static final double m403toDoubleimpl(short s) {
        return UnsignedKt.uintToDouble(s & 65535);
    }

    @InlineOnly
    /* JADX INFO: renamed from: toFloat-impl, reason: not valid java name */
    private static final float m404toFloatimpl(short s) {
        return (float) UnsignedKt.uintToDouble(s & 65535);
    }

    @InlineOnly
    /* JADX INFO: renamed from: toInt-impl, reason: not valid java name */
    private static final int m405toIntimpl(short s) {
        return s & 65535;
    }

    @InlineOnly
    /* JADX INFO: renamed from: toLong-impl, reason: not valid java name */
    private static final long m406toLongimpl(short s) {
        return ((long) s) & 65535;
    }

    @InlineOnly
    /* JADX INFO: renamed from: toShort-impl, reason: not valid java name */
    private static final short m407toShortimpl(short s) {
        return s;
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m408toStringimpl(short s) {
        return String.valueOf(s & 65535);
    }

    @InlineOnly
    /* JADX INFO: renamed from: toUByte-w2LRezQ, reason: not valid java name */
    private static final byte m409toUBytew2LRezQ(short s) {
        return UByte.m101constructorimpl((byte) s);
    }

    @InlineOnly
    /* JADX INFO: renamed from: toUInt-pVg5ArA, reason: not valid java name */
    private static final int m410toUIntpVg5ArA(short s) {
        return UInt.m178constructorimpl(s & 65535);
    }

    @InlineOnly
    /* JADX INFO: renamed from: toULong-s-VKNKU, reason: not valid java name */
    private static final long m411toULongsVKNKU(short s) {
        return ULong.m257constructorimpl(((long) s) & 65535);
    }

    @InlineOnly
    /* JADX INFO: renamed from: toUShort-Mh2AYeg, reason: not valid java name */
    private static final short m412toUShortMh2AYeg(short s) {
        return s;
    }

    @InlineOnly
    /* JADX INFO: renamed from: xor-xj2QHRw, reason: not valid java name */
    private static final short m413xorxj2QHRw(short s, short s2) {
        return m364constructorimpl((short) (s ^ s2));
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(UShort uShort) {
        return Intrinsics.compare(getData() & 65535, uShort.getData() & 65535);
    }

    public boolean equals(Object obj) {
        return m370equalsimpl(this.data, obj);
    }

    public int hashCode() {
        return m376hashCodeimpl(this.data);
    }

    @NotNull
    public String toString() {
        return m408toStringimpl(this.data);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name and from getter */
    public final /* synthetic */ short getData() {
        return this.data;
    }

    @InlineOnly
    /* JADX INFO: renamed from: compareTo-xj2QHRw, reason: not valid java name */
    private static int m363compareToxj2QHRw(short s, short s2) {
        return Intrinsics.compare(s & 65535, s2 & 65535);
    }
}
