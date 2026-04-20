package kotlinx.datetime.serializers;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.datetime.LocalDateTime;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.MissingFieldException;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.ShortSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0014\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lkotlinx/datetime/serializers/LocalDateTimeComponentSerializer;", "Lkotlinx/serialization/KSerializer;", "Lkotlinx/datetime/LocalDateTime;", "<init>", "()V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lkotlinx/datetime/LocalDateTime;", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lkotlinx/datetime/LocalDateTime;)V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "b", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLocalDateTimeSerializers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalDateTimeSerializers.kt\nkotlinx/datetime/serializers/LocalDateTimeComponentSerializer\n+ 2 Decoding.kt\nkotlinx/serialization/encoding/DecodingKt\n+ 3 Encoding.kt\nkotlinx/serialization/encoding/EncodingKt\n*L\n1#1,102:1\n570#2,4:103\n475#3,4:107\n*S KotlinDebug\n*F\n+ 1 LocalDateTimeSerializers.kt\nkotlinx/datetime/serializers/LocalDateTimeComponentSerializer\n*L\n56#1:103,4\n86#1:107,4\n*E\n"})
public final class LocalDateTimeComponentSerializer implements KSerializer<LocalDateTime> {
    public static final LocalDateTimeComponentSerializer a = new LocalDateTimeComponentSerializer();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final SerialDescriptor descriptor = SerialDescriptorsKt.buildClassSerialDescriptor("LocalDateTime", new SerialDescriptor[0], new Function1<ClassSerialDescriptorBuilder, Unit>() { // from class: kotlinx.datetime.serializers.LocalDateTimeComponentSerializer$descriptor$1
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ClassSerialDescriptorBuilder classSerialDescriptorBuilder) {
            invoke2(classSerialDescriptorBuilder);
            return Unit.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull ClassSerialDescriptorBuilder buildClassSerialDescriptor) {
            Intrinsics.checkNotNullParameter(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
            buildClassSerialDescriptor.element("year", IntSerializer.INSTANCE.getDescriptor(), CollectionsKt.emptyList(), false);
            buildClassSerialDescriptor.element("month", ShortSerializer.INSTANCE.getDescriptor(), CollectionsKt.emptyList(), false);
            buildClassSerialDescriptor.element("day", ShortSerializer.INSTANCE.getDescriptor(), CollectionsKt.emptyList(), false);
            buildClassSerialDescriptor.element("hour", ShortSerializer.INSTANCE.getDescriptor(), CollectionsKt.emptyList(), false);
            buildClassSerialDescriptor.element("minute", ShortSerializer.INSTANCE.getDescriptor(), CollectionsKt.emptyList(), false);
            buildClassSerialDescriptor.element("second", ShortSerializer.INSTANCE.getDescriptor(), CollectionsKt.emptyList(), true);
            buildClassSerialDescriptor.element("nanosecond", IntSerializer.INSTANCE.getDescriptor(), CollectionsKt.emptyList(), true);
        }
    });

    private LocalDateTimeComponentSerializer() {
    }

    @NotNull
    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.MissingFieldException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.SerializationException */
    @NotNull
    public LocalDateTime deserialize(@NotNull Decoder decoder) throws SerializationException, MissingFieldException {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        Integer numValueOf = null;
        Short shValueOf = null;
        Short shValueOf2 = null;
        Short shValueOf3 = null;
        Short shValueOf4 = null;
        short sDecodeShortElement = 0;
        int iDecodeIntElement = 0;
        while (true) {
            LocalDateTimeComponentSerializer localDateTimeComponentSerializer = a;
            int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(localDateTimeComponentSerializer.getDescriptor());
            switch (iDecodeElementIndex) {
                case -1:
                    if (numValueOf == null) {
                        throw new MissingFieldException("year");
                    }
                    if (shValueOf == null) {
                        throw new MissingFieldException("month");
                    }
                    if (shValueOf2 == null) {
                        throw new MissingFieldException("day");
                    }
                    if (shValueOf3 == null) {
                        throw new MissingFieldException("hour");
                    }
                    if (shValueOf4 == null) {
                        throw new MissingFieldException("minute");
                    }
                    LocalDateTime localDateTime = new LocalDateTime(numValueOf.intValue(), shValueOf.shortValue(), shValueOf2.shortValue(), shValueOf3.shortValue(), shValueOf4.shortValue(), sDecodeShortElement, iDecodeIntElement);
                    compositeDecoderBeginStructure.endStructure(descriptor2);
                    return localDateTime;
                case 0:
                    numValueOf = Integer.valueOf(compositeDecoderBeginStructure.decodeIntElement(localDateTimeComponentSerializer.getDescriptor(), 0));
                    break;
                case 1:
                    shValueOf = Short.valueOf(compositeDecoderBeginStructure.decodeShortElement(localDateTimeComponentSerializer.getDescriptor(), 1));
                    break;
                case 2:
                    shValueOf2 = Short.valueOf(compositeDecoderBeginStructure.decodeShortElement(localDateTimeComponentSerializer.getDescriptor(), 2));
                    break;
                case 3:
                    shValueOf3 = Short.valueOf(compositeDecoderBeginStructure.decodeShortElement(localDateTimeComponentSerializer.getDescriptor(), 3));
                    break;
                case 4:
                    shValueOf4 = Short.valueOf(compositeDecoderBeginStructure.decodeShortElement(localDateTimeComponentSerializer.getDescriptor(), 4));
                    break;
                case 5:
                    sDecodeShortElement = compositeDecoderBeginStructure.decodeShortElement(localDateTimeComponentSerializer.getDescriptor(), 5);
                    break;
                case 6:
                    iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(localDateTimeComponentSerializer.getDescriptor(), 6);
                    break;
                default:
                    throw new SerializationException("Unexpected index: " + iDecodeElementIndex);
            }
        }
    }

    public void serialize(@NotNull Encoder encoder, @NotNull LocalDateTime value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        LocalDateTimeComponentSerializer localDateTimeComponentSerializer = a;
        compositeEncoderBeginStructure.encodeIntElement(localDateTimeComponentSerializer.getDescriptor(), 0, value.getYear());
        compositeEncoderBeginStructure.encodeShortElement(localDateTimeComponentSerializer.getDescriptor(), 1, (short) value.getMonthNumber());
        compositeEncoderBeginStructure.encodeShortElement(localDateTimeComponentSerializer.getDescriptor(), 2, (short) value.getDayOfMonth());
        compositeEncoderBeginStructure.encodeShortElement(localDateTimeComponentSerializer.getDescriptor(), 3, (short) value.getHour());
        compositeEncoderBeginStructure.encodeShortElement(localDateTimeComponentSerializer.getDescriptor(), 4, (short) value.getMinute());
        if (value.getSecond() != 0 || value.getNanosecond() != 0) {
            compositeEncoderBeginStructure.encodeShortElement(localDateTimeComponentSerializer.getDescriptor(), 5, (short) value.getSecond());
            if (value.getNanosecond() != 0) {
                compositeEncoderBeginStructure.encodeIntElement(localDateTimeComponentSerializer.getDescriptor(), 6, value.getNanosecond());
            }
        }
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }
}
