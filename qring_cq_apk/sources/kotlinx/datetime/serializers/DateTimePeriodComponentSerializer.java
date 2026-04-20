package kotlinx.datetime.serializers;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.datetime.DateTimePeriod;
import kotlinx.datetime.DateTimePeriodKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0014\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lkotlinx/datetime/serializers/DateTimePeriodComponentSerializer;", "Lkotlinx/serialization/KSerializer;", "Lkotlinx/datetime/DateTimePeriod;", "<init>", "()V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lkotlinx/datetime/DateTimePeriod;", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lkotlinx/datetime/DateTimePeriod;)V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "b", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDateTimePeriodSerializers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateTimePeriodSerializers.kt\nkotlinx/datetime/serializers/DateTimePeriodComponentSerializer\n+ 2 Decoding.kt\nkotlinx/serialization/encoding/DecodingKt\n+ 3 Encoding.kt\nkotlinx/serialization/encoding/EncodingKt\n*L\n1#1,181:1\n570#2,4:182\n475#3,4:186\n*S KotlinDebug\n*F\n+ 1 DateTimePeriodSerializers.kt\nkotlinx/datetime/serializers/DateTimePeriodComponentSerializer\n*L\n33#1:182,4\n58#1:186,4\n*E\n"})
public final class DateTimePeriodComponentSerializer implements KSerializer<DateTimePeriod> {
    public static final DateTimePeriodComponentSerializer a = new DateTimePeriodComponentSerializer();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final SerialDescriptor descriptor = SerialDescriptorsKt.buildClassSerialDescriptor("DateTimePeriod", new SerialDescriptor[0], new Function1<ClassSerialDescriptorBuilder, Unit>() { // from class: kotlinx.datetime.serializers.DateTimePeriodComponentSerializer$descriptor$1
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ClassSerialDescriptorBuilder classSerialDescriptorBuilder) {
            invoke2(classSerialDescriptorBuilder);
            return Unit.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull ClassSerialDescriptorBuilder buildClassSerialDescriptor) {
            Intrinsics.checkNotNullParameter(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
            buildClassSerialDescriptor.element("years", IntSerializer.INSTANCE.getDescriptor(), CollectionsKt.emptyList(), true);
            buildClassSerialDescriptor.element("months", IntSerializer.INSTANCE.getDescriptor(), CollectionsKt.emptyList(), true);
            buildClassSerialDescriptor.element("days", IntSerializer.INSTANCE.getDescriptor(), CollectionsKt.emptyList(), true);
            buildClassSerialDescriptor.element("hours", IntSerializer.INSTANCE.getDescriptor(), CollectionsKt.emptyList(), true);
            buildClassSerialDescriptor.element("minutes", IntSerializer.INSTANCE.getDescriptor(), CollectionsKt.emptyList(), true);
            buildClassSerialDescriptor.element("seconds", IntSerializer.INSTANCE.getDescriptor(), CollectionsKt.emptyList(), true);
            buildClassSerialDescriptor.element("nanoseconds", LongSerializer.INSTANCE.getDescriptor(), CollectionsKt.emptyList(), true);
        }
    });

    private DateTimePeriodComponentSerializer() {
    }

    @NotNull
    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.SerializationException */
    @NotNull
    public DateTimePeriod deserialize(@NotNull Decoder decoder) throws SerializationException {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        int iDecodeIntElement = 0;
        int iDecodeIntElement2 = 0;
        int iDecodeIntElement3 = 0;
        int iDecodeIntElement4 = 0;
        int iDecodeIntElement5 = 0;
        int iDecodeIntElement6 = 0;
        long jDecodeLongElement = 0;
        while (true) {
            DateTimePeriodComponentSerializer dateTimePeriodComponentSerializer = a;
            int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(dateTimePeriodComponentSerializer.getDescriptor());
            switch (iDecodeElementIndex) {
                case -1:
                    DateTimePeriod DateTimePeriod = DateTimePeriodKt.DateTimePeriod(iDecodeIntElement, iDecodeIntElement2, iDecodeIntElement3, iDecodeIntElement4, iDecodeIntElement5, iDecodeIntElement6, jDecodeLongElement);
                    compositeDecoderBeginStructure.endStructure(descriptor2);
                    return DateTimePeriod;
                case 0:
                    iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(dateTimePeriodComponentSerializer.getDescriptor(), 0);
                    break;
                case 1:
                    iDecodeIntElement2 = compositeDecoderBeginStructure.decodeIntElement(dateTimePeriodComponentSerializer.getDescriptor(), 1);
                    break;
                case 2:
                    iDecodeIntElement3 = compositeDecoderBeginStructure.decodeIntElement(dateTimePeriodComponentSerializer.getDescriptor(), 2);
                    break;
                case 3:
                    iDecodeIntElement4 = compositeDecoderBeginStructure.decodeIntElement(dateTimePeriodComponentSerializer.getDescriptor(), 3);
                    break;
                case 4:
                    iDecodeIntElement5 = compositeDecoderBeginStructure.decodeIntElement(dateTimePeriodComponentSerializer.getDescriptor(), 4);
                    break;
                case 5:
                    iDecodeIntElement6 = compositeDecoderBeginStructure.decodeIntElement(dateTimePeriodComponentSerializer.getDescriptor(), 5);
                    break;
                case 6:
                    jDecodeLongElement = compositeDecoderBeginStructure.decodeLongElement(dateTimePeriodComponentSerializer.getDescriptor(), 6);
                    break;
                default:
                    throw new SerializationException("Unexpected index: " + iDecodeElementIndex);
            }
        }
    }

    public void serialize(@NotNull Encoder encoder, @NotNull DateTimePeriod value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        if (value.getYears() != 0) {
            compositeEncoderBeginStructure.encodeIntElement(a.getDescriptor(), 0, value.getYears());
        }
        if (value.getMonths() != 0) {
            compositeEncoderBeginStructure.encodeIntElement(a.getDescriptor(), 1, value.getMonths());
        }
        if (value.getDays() != 0) {
            compositeEncoderBeginStructure.encodeIntElement(a.getDescriptor(), 2, value.getDays());
        }
        if (value.getHours() != 0) {
            compositeEncoderBeginStructure.encodeIntElement(a.getDescriptor(), 3, value.getHours());
        }
        if (value.getMinutes() != 0) {
            compositeEncoderBeginStructure.encodeIntElement(a.getDescriptor(), 4, value.getMinutes());
        }
        if (value.getSeconds() != 0) {
            compositeEncoderBeginStructure.encodeIntElement(a.getDescriptor(), 5, value.getSeconds());
        }
        if (value.getNanoseconds() != 0) {
            compositeEncoderBeginStructure.encodeLongElement(a.getDescriptor(), 6, value.getNanoseconds());
        }
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }
}
