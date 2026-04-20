package kotlin;

import com.google.firebase.messaging.Constants;
import kotlin.internal.InlineOnly;
import kotlin.internal.IntrinsicConstEvaluation;
import kotlin.jvm.JvmInline;
import kotlin.ranges.ULongRange;
import kotlin.ranges.URangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@SinceKotlin(version = "1.5")
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b1\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0010\n\n\u0002\b\u0010\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087@\u0018\u0000 \u0080\u00012\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u0081\u0001B\u0011\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\fH\u0087\n¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000fH\u0087\n¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0000H\u0097\n¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\fH\u0087\n¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u000fH\u0087\n¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b\u001d\u0010\u0015J\u0018\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\fH\u0087\n¢\u0006\u0004\b\u001f\u0010\u0018J\u0018\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u000fH\u0087\n¢\u0006\u0004\b \u0010\u001aJ\u0018\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b!\u0010\u001cJ\u0018\u0010#\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b\"\u0010\u0015J\u0018\u0010#\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\fH\u0087\n¢\u0006\u0004\b$\u0010\u0018J\u0018\u0010#\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u000fH\u0087\n¢\u0006\u0004\b%\u0010\u001aJ\u0018\u0010#\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b&\u0010\u001cJ\u0018\u0010(\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b'\u0010\u0015J\u0018\u0010(\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\fH\u0087\n¢\u0006\u0004\b)\u0010\u0018J\u0018\u0010(\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u000fH\u0087\n¢\u0006\u0004\b*\u0010\u001aJ\u0018\u0010(\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b+\u0010\u001cJ\u0018\u0010-\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b,\u0010\u0015J\u0018\u0010-\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\fH\u0087\n¢\u0006\u0004\b.\u0010\u0018J\u0018\u0010-\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u000fH\u0087\n¢\u0006\u0004\b/\u0010\u001aJ\u0018\u0010-\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b0\u0010\u001cJ\u0018\u00102\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\b¢\u0006\u0004\b1\u0010\u0015J\u0018\u00102\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\fH\u0087\b¢\u0006\u0004\b3\u0010\u0018J\u0018\u00102\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u000fH\u0087\b¢\u0006\u0004\b4\u0010\u001aJ\u0018\u00102\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\b5\u0010\u001cJ\u0018\u00108\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\b¢\u0006\u0004\b6\u00107J\u0018\u00108\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\fH\u0087\b¢\u0006\u0004\b9\u0010:J\u0018\u00108\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u000fH\u0087\b¢\u0006\u0004\b;\u0010\u0011J\u0018\u00108\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\b<\u0010\u001cJ\u0013\u0010>\u001a\u00020\u0000H\u0087\nø\u0001\u0000¢\u0006\u0004\b=\u0010\u0005J\u0013\u0010@\u001a\u00020\u0000H\u0087\nø\u0001\u0000¢\u0006\u0004\b?\u0010\u0005J\u0018\u0010D\u001a\u00020A2\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\bB\u0010CJ\u0018\u0010F\u001a\u00020A2\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\bE\u0010CJ\u001b\u0010I\u001a\u00020\u00002\u0006\u0010G\u001a\u00020\bH\u0087\fø\u0001\u0000¢\u0006\u0004\bH\u0010\u001aJ\u001b\u0010K\u001a\u00020\u00002\u0006\u0010G\u001a\u00020\bH\u0087\fø\u0001\u0000¢\u0006\u0004\bJ\u0010\u001aJ\u0018\u0010M\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\f¢\u0006\u0004\bL\u0010\u001cJ\u0018\u0010O\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\f¢\u0006\u0004\bN\u0010\u001cJ\u0018\u0010Q\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\f¢\u0006\u0004\bP\u0010\u001cJ\u0013\u0010S\u001a\u00020\u0000H\u0087\bø\u0001\u0000¢\u0006\u0004\bR\u0010\u0005J\u0010\u0010W\u001a\u00020TH\u0087\b¢\u0006\u0004\bU\u0010VJ\u0010\u0010[\u001a\u00020XH\u0087\b¢\u0006\u0004\bY\u0010ZJ\u0010\u0010^\u001a\u00020\bH\u0087\b¢\u0006\u0004\b\\\u0010]J\u0010\u0010`\u001a\u00020\u0002H\u0087\b¢\u0006\u0004\b_\u0010\u0005J\u0013\u0010b\u001a\u00020\u0006H\u0087\bø\u0001\u0000¢\u0006\u0004\ba\u0010VJ\u0013\u0010d\u001a\u00020\fH\u0087\bø\u0001\u0000¢\u0006\u0004\bc\u0010ZJ\u0013\u0010f\u001a\u00020\u000fH\u0087\bø\u0001\u0000¢\u0006\u0004\be\u0010]J\u0013\u0010h\u001a\u00020\u0000H\u0087\bø\u0001\u0000¢\u0006\u0004\bg\u0010\u0005J\u0010\u0010l\u001a\u00020iH\u0087\b¢\u0006\u0004\bj\u0010kJ\u0010\u0010p\u001a\u00020mH\u0087\b¢\u0006\u0004\bn\u0010oJ\u000f\u0010t\u001a\u00020qH\u0016¢\u0006\u0004\br\u0010sJ\u0010\u0010v\u001a\u00020\bHÖ\u0001¢\u0006\u0004\bu\u0010]J\u001a\u0010{\u001a\u00020x2\b\u0010\u0007\u001a\u0004\u0018\u00010wHÖ\u0003¢\u0006\u0004\by\u0010zR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\f\n\u0004\b|\u0010}\u0012\u0004\b~\u0010\u007f\u0088\u0001\u0003\u0092\u0001\u00020\u0002\u0082\u0002\u0004\n\u0002\b!¨\u0006\u0082\u0001"}, d2 = {"Lkotlin/ULong;", "", "", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "constructor-impl", "(J)J", "Lkotlin/UByte;", "other", "", "compareTo-7apg3OU", "(JB)I", "compareTo", "Lkotlin/UShort;", "compareTo-xj2QHRw", "(JS)I", "Lkotlin/UInt;", "compareTo-WZ4Q5Ns", "(JI)I", "compareTo-VKZWuLQ", "(JJ)I", "plus-7apg3OU", "(JB)J", "plus", "plus-xj2QHRw", "(JS)J", "plus-WZ4Q5Ns", "(JI)J", "plus-VKZWuLQ", "(JJ)J", "minus-7apg3OU", "minus", "minus-xj2QHRw", "minus-WZ4Q5Ns", "minus-VKZWuLQ", "times-7apg3OU", "times", "times-xj2QHRw", "times-WZ4Q5Ns", "times-VKZWuLQ", "div-7apg3OU", "div", "div-xj2QHRw", "div-WZ4Q5Ns", "div-VKZWuLQ", "rem-7apg3OU", "rem", "rem-xj2QHRw", "rem-WZ4Q5Ns", "rem-VKZWuLQ", "floorDiv-7apg3OU", "floorDiv", "floorDiv-xj2QHRw", "floorDiv-WZ4Q5Ns", "floorDiv-VKZWuLQ", "mod-7apg3OU", "(JB)B", "mod", "mod-xj2QHRw", "(JS)S", "mod-WZ4Q5Ns", "mod-VKZWuLQ", "inc-s-VKNKU", "inc", "dec-s-VKNKU", "dec", "Lkotlin/ranges/ULongRange;", "rangeTo-VKZWuLQ", "(JJ)Lkotlin/ranges/ULongRange;", "rangeTo", "rangeUntil-VKZWuLQ", "rangeUntil", "bitCount", "shl-s-VKNKU", "shl", "shr-s-VKNKU", "shr", "and-VKZWuLQ", "and", "or-VKZWuLQ", "or", "xor-VKZWuLQ", "xor", "inv-s-VKNKU", "inv", "", "toByte-impl", "(J)B", "toByte", "", "toShort-impl", "(J)S", "toShort", "toInt-impl", "(J)I", "toInt", "toLong-impl", "toLong", "toUByte-w2LRezQ", "toUByte", "toUShort-Mh2AYeg", "toUShort", "toUInt-pVg5ArA", "toUInt", "toULong-s-VKNKU", "toULong", "", "toFloat-impl", "(J)F", "toFloat", "", "toDouble-impl", "(J)D", "toDouble", "", "toString-impl", "(J)Ljava/lang/String;", "toString", "hashCode-impl", "hashCode", "", "", "equals-impl", "(JLjava/lang/Object;)Z", "equals", "a", "J", "getData$annotations", "()V", "b", "Companion", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
@JvmInline
@WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
public final class ULong implements Comparable<ULong> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final long data;

    @PublishedApi
    @IntrinsicConstEvaluation
    private /* synthetic */ ULong(long j) {
        this.data = j;
    }

    @InlineOnly
    /* JADX INFO: renamed from: and-VKZWuLQ, reason: not valid java name */
    private static final long m250andVKZWuLQ(long j, long j2) {
        return m257constructorimpl(j & j2);
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ ULong m251boximpl(long j) {
        return new ULong(j);
    }

    @InlineOnly
    /* JADX INFO: renamed from: compareTo-7apg3OU, reason: not valid java name */
    private static final int m252compareTo7apg3OU(long j, byte b) {
        return Long.compareUnsigned(j, m257constructorimpl(((long) b) & 255));
    }

    @InlineOnly
    /* JADX INFO: renamed from: compareTo-VKZWuLQ, reason: not valid java name */
    private int m253compareToVKZWuLQ(long j) {
        return UnsignedKt.ulongCompare(getData(), j);
    }

    @InlineOnly
    /* JADX INFO: renamed from: compareTo-WZ4Q5Ns, reason: not valid java name */
    private static final int m255compareToWZ4Q5Ns(long j, int i) {
        return Long.compareUnsigned(j, m257constructorimpl(((long) i) & 4294967295L));
    }

    @InlineOnly
    /* JADX INFO: renamed from: compareTo-xj2QHRw, reason: not valid java name */
    private static final int m256compareToxj2QHRw(long j, short s) {
        return Long.compareUnsigned(j, m257constructorimpl(((long) s) & 65535));
    }

    @PublishedApi
    @IntrinsicConstEvaluation
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m257constructorimpl(long j) {
        return j;
    }

    @InlineOnly
    /* JADX INFO: renamed from: dec-s-VKNKU, reason: not valid java name */
    private static final long m258decsVKNKU(long j) {
        return m257constructorimpl(j - 1);
    }

    @InlineOnly
    /* JADX INFO: renamed from: div-7apg3OU, reason: not valid java name */
    private static final long m259div7apg3OU(long j, byte b) {
        return Long.divideUnsigned(j, m257constructorimpl(((long) b) & 255));
    }

    @InlineOnly
    /* JADX INFO: renamed from: div-VKZWuLQ, reason: not valid java name */
    private static final long m260divVKZWuLQ(long j, long j2) {
        return UnsignedKt.m436ulongDivideeb3DHEI(j, j2);
    }

    @InlineOnly
    /* JADX INFO: renamed from: div-WZ4Q5Ns, reason: not valid java name */
    private static final long m261divWZ4Q5Ns(long j, int i) {
        return Long.divideUnsigned(j, m257constructorimpl(((long) i) & 4294967295L));
    }

    @InlineOnly
    /* JADX INFO: renamed from: div-xj2QHRw, reason: not valid java name */
    private static final long m262divxj2QHRw(long j, short s) {
        return Long.divideUnsigned(j, m257constructorimpl(((long) s) & 65535));
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m263equalsimpl(long j, Object obj) {
        return (obj instanceof ULong) && j == ((ULong) obj).getData();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m264equalsimpl0(long j, long j2) {
        return j == j2;
    }

    @InlineOnly
    /* JADX INFO: renamed from: floorDiv-7apg3OU, reason: not valid java name */
    private static final long m265floorDiv7apg3OU(long j, byte b) {
        return Long.divideUnsigned(j, m257constructorimpl(((long) b) & 255));
    }

    @InlineOnly
    /* JADX INFO: renamed from: floorDiv-VKZWuLQ, reason: not valid java name */
    private static final long m266floorDivVKZWuLQ(long j, long j2) {
        return Long.divideUnsigned(j, j2);
    }

    @InlineOnly
    /* JADX INFO: renamed from: floorDiv-WZ4Q5Ns, reason: not valid java name */
    private static final long m267floorDivWZ4Q5Ns(long j, int i) {
        return Long.divideUnsigned(j, m257constructorimpl(((long) i) & 4294967295L));
    }

    @InlineOnly
    /* JADX INFO: renamed from: floorDiv-xj2QHRw, reason: not valid java name */
    private static final long m268floorDivxj2QHRw(long j, short s) {
        return Long.divideUnsigned(j, m257constructorimpl(((long) s) & 65535));
    }

    @PublishedApi
    public static /* synthetic */ void getData$annotations() {
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m269hashCodeimpl(long j) {
        return Long.hashCode(j);
    }

    @InlineOnly
    /* JADX INFO: renamed from: inc-s-VKNKU, reason: not valid java name */
    private static final long m270incsVKNKU(long j) {
        return m257constructorimpl(j + 1);
    }

    @InlineOnly
    /* JADX INFO: renamed from: inv-s-VKNKU, reason: not valid java name */
    private static final long m271invsVKNKU(long j) {
        return m257constructorimpl(~j);
    }

    @InlineOnly
    /* JADX INFO: renamed from: minus-7apg3OU, reason: not valid java name */
    private static final long m272minus7apg3OU(long j, byte b) {
        return m257constructorimpl(j - m257constructorimpl(((long) b) & 255));
    }

    @InlineOnly
    /* JADX INFO: renamed from: minus-VKZWuLQ, reason: not valid java name */
    private static final long m273minusVKZWuLQ(long j, long j2) {
        return m257constructorimpl(j - j2);
    }

    @InlineOnly
    /* JADX INFO: renamed from: minus-WZ4Q5Ns, reason: not valid java name */
    private static final long m274minusWZ4Q5Ns(long j, int i) {
        return m257constructorimpl(j - m257constructorimpl(((long) i) & 4294967295L));
    }

    @InlineOnly
    /* JADX INFO: renamed from: minus-xj2QHRw, reason: not valid java name */
    private static final long m275minusxj2QHRw(long j, short s) {
        return m257constructorimpl(j - m257constructorimpl(((long) s) & 65535));
    }

    @InlineOnly
    /* JADX INFO: renamed from: mod-7apg3OU, reason: not valid java name */
    private static final byte m276mod7apg3OU(long j, byte b) {
        return UByte.m101constructorimpl((byte) Long.remainderUnsigned(j, m257constructorimpl(((long) b) & 255)));
    }

    @InlineOnly
    /* JADX INFO: renamed from: mod-VKZWuLQ, reason: not valid java name */
    private static final long m277modVKZWuLQ(long j, long j2) {
        return Long.remainderUnsigned(j, j2);
    }

    @InlineOnly
    /* JADX INFO: renamed from: mod-WZ4Q5Ns, reason: not valid java name */
    private static final int m278modWZ4Q5Ns(long j, int i) {
        return UInt.m178constructorimpl((int) Long.remainderUnsigned(j, m257constructorimpl(((long) i) & 4294967295L)));
    }

    @InlineOnly
    /* JADX INFO: renamed from: mod-xj2QHRw, reason: not valid java name */
    private static final short m279modxj2QHRw(long j, short s) {
        return UShort.m364constructorimpl((short) Long.remainderUnsigned(j, m257constructorimpl(((long) s) & 65535)));
    }

    @InlineOnly
    /* JADX INFO: renamed from: or-VKZWuLQ, reason: not valid java name */
    private static final long m280orVKZWuLQ(long j, long j2) {
        return m257constructorimpl(j | j2);
    }

    @InlineOnly
    /* JADX INFO: renamed from: plus-7apg3OU, reason: not valid java name */
    private static final long m281plus7apg3OU(long j, byte b) {
        return m257constructorimpl(j + m257constructorimpl(((long) b) & 255));
    }

    @InlineOnly
    /* JADX INFO: renamed from: plus-VKZWuLQ, reason: not valid java name */
    private static final long m282plusVKZWuLQ(long j, long j2) {
        return m257constructorimpl(j + j2);
    }

    @InlineOnly
    /* JADX INFO: renamed from: plus-WZ4Q5Ns, reason: not valid java name */
    private static final long m283plusWZ4Q5Ns(long j, int i) {
        return m257constructorimpl(j + m257constructorimpl(((long) i) & 4294967295L));
    }

    @InlineOnly
    /* JADX INFO: renamed from: plus-xj2QHRw, reason: not valid java name */
    private static final long m284plusxj2QHRw(long j, short s) {
        return m257constructorimpl(j + m257constructorimpl(((long) s) & 65535));
    }

    @InlineOnly
    /* JADX INFO: renamed from: rangeTo-VKZWuLQ, reason: not valid java name */
    private static final ULongRange m285rangeToVKZWuLQ(long j, long j2) {
        return new ULongRange(j, j2, null);
    }

    @SinceKotlin(version = "1.9")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    @InlineOnly
    /* JADX INFO: renamed from: rangeUntil-VKZWuLQ, reason: not valid java name */
    private static final ULongRange m286rangeUntilVKZWuLQ(long j, long j2) {
        return URangesKt.m1352untileb3DHEI(j, j2);
    }

    @InlineOnly
    /* JADX INFO: renamed from: rem-7apg3OU, reason: not valid java name */
    private static final long m287rem7apg3OU(long j, byte b) {
        return Long.remainderUnsigned(j, m257constructorimpl(((long) b) & 255));
    }

    @InlineOnly
    /* JADX INFO: renamed from: rem-VKZWuLQ, reason: not valid java name */
    private static final long m288remVKZWuLQ(long j, long j2) {
        return UnsignedKt.m437ulongRemaindereb3DHEI(j, j2);
    }

    @InlineOnly
    /* JADX INFO: renamed from: rem-WZ4Q5Ns, reason: not valid java name */
    private static final long m289remWZ4Q5Ns(long j, int i) {
        return Long.remainderUnsigned(j, m257constructorimpl(((long) i) & 4294967295L));
    }

    @InlineOnly
    /* JADX INFO: renamed from: rem-xj2QHRw, reason: not valid java name */
    private static final long m290remxj2QHRw(long j, short s) {
        return Long.remainderUnsigned(j, m257constructorimpl(((long) s) & 65535));
    }

    @InlineOnly
    /* JADX INFO: renamed from: shl-s-VKNKU, reason: not valid java name */
    private static final long m291shlsVKNKU(long j, int i) {
        return m257constructorimpl(j << i);
    }

    @InlineOnly
    /* JADX INFO: renamed from: shr-s-VKNKU, reason: not valid java name */
    private static final long m292shrsVKNKU(long j, int i) {
        return m257constructorimpl(j >>> i);
    }

    @InlineOnly
    /* JADX INFO: renamed from: times-7apg3OU, reason: not valid java name */
    private static final long m293times7apg3OU(long j, byte b) {
        return m257constructorimpl(j * m257constructorimpl(((long) b) & 255));
    }

    @InlineOnly
    /* JADX INFO: renamed from: times-VKZWuLQ, reason: not valid java name */
    private static final long m294timesVKZWuLQ(long j, long j2) {
        return m257constructorimpl(j * j2);
    }

    @InlineOnly
    /* JADX INFO: renamed from: times-WZ4Q5Ns, reason: not valid java name */
    private static final long m295timesWZ4Q5Ns(long j, int i) {
        return m257constructorimpl(j * m257constructorimpl(((long) i) & 4294967295L));
    }

    @InlineOnly
    /* JADX INFO: renamed from: times-xj2QHRw, reason: not valid java name */
    private static final long m296timesxj2QHRw(long j, short s) {
        return m257constructorimpl(j * m257constructorimpl(((long) s) & 65535));
    }

    @InlineOnly
    /* JADX INFO: renamed from: toByte-impl, reason: not valid java name */
    private static final byte m297toByteimpl(long j) {
        return (byte) j;
    }

    @InlineOnly
    /* JADX INFO: renamed from: toDouble-impl, reason: not valid java name */
    private static final double m298toDoubleimpl(long j) {
        return UnsignedKt.ulongToDouble(j);
    }

    @InlineOnly
    /* JADX INFO: renamed from: toFloat-impl, reason: not valid java name */
    private static final float m299toFloatimpl(long j) {
        return (float) UnsignedKt.ulongToDouble(j);
    }

    @InlineOnly
    /* JADX INFO: renamed from: toInt-impl, reason: not valid java name */
    private static final int m300toIntimpl(long j) {
        return (int) j;
    }

    @InlineOnly
    /* JADX INFO: renamed from: toLong-impl, reason: not valid java name */
    private static final long m301toLongimpl(long j) {
        return j;
    }

    @InlineOnly
    /* JADX INFO: renamed from: toShort-impl, reason: not valid java name */
    private static final short m302toShortimpl(long j) {
        return (short) j;
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m303toStringimpl(long j) {
        return UnsignedKt.ulongToString(j, 10);
    }

    @InlineOnly
    /* JADX INFO: renamed from: toUByte-w2LRezQ, reason: not valid java name */
    private static final byte m304toUBytew2LRezQ(long j) {
        return UByte.m101constructorimpl((byte) j);
    }

    @InlineOnly
    /* JADX INFO: renamed from: toUInt-pVg5ArA, reason: not valid java name */
    private static final int m305toUIntpVg5ArA(long j) {
        return UInt.m178constructorimpl((int) j);
    }

    @InlineOnly
    /* JADX INFO: renamed from: toULong-s-VKNKU, reason: not valid java name */
    private static final long m306toULongsVKNKU(long j) {
        return j;
    }

    @InlineOnly
    /* JADX INFO: renamed from: toUShort-Mh2AYeg, reason: not valid java name */
    private static final short m307toUShortMh2AYeg(long j) {
        return UShort.m364constructorimpl((short) j);
    }

    @InlineOnly
    /* JADX INFO: renamed from: xor-VKZWuLQ, reason: not valid java name */
    private static final long m308xorVKZWuLQ(long j, long j2) {
        return m257constructorimpl(j ^ j2);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(ULong uLong) {
        return UnsignedKt.ulongCompare(getData(), uLong.getData());
    }

    public boolean equals(Object obj) {
        return m263equalsimpl(this.data, obj);
    }

    public int hashCode() {
        return m269hashCodeimpl(this.data);
    }

    @NotNull
    public String toString() {
        return m303toStringimpl(this.data);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name and from getter */
    public final /* synthetic */ long getData() {
        return this.data;
    }

    @InlineOnly
    /* JADX INFO: renamed from: compareTo-VKZWuLQ, reason: not valid java name */
    private static int m254compareToVKZWuLQ(long j, long j2) {
        return UnsignedKt.ulongCompare(j, j2);
    }
}
