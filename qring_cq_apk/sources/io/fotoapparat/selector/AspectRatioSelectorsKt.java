package io.fotoapparat.selector;

import androidx.annotation.FloatRange;
import io.fotoapparat.parameter.Resolution;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a[\u0010\b\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0000j\u0002`\u0003¢\u0006\u0002\b\u00042#\u0010\u0005\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0000j\u0002`\u0003¢\u0006\u0002\b\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\t\u001a[\u0010\n\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0000j\u0002`\u0003¢\u0006\u0002\b\u00042#\u0010\u0005\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0000j\u0002`\u0003¢\u0006\u0002\b\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\t\u001ac\u0010\f\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0000j\u0002`\u0003¢\u0006\u0002\b\u00042\u0006\u0010\f\u001a\u00020\u000b2#\u0010\u0005\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0000j\u0002`\u0003¢\u0006\u0002\b\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lkotlin/Function1;", "", "Lio/fotoapparat/parameter/Resolution;", "Lio/fotoapparat/selector/ResolutionSelector;", "Lkotlin/ExtensionFunctionType;", "selector", "", "tolerance", "standardRatio", "(Lkotlin/jvm/functions/Function1;D)Lkotlin/jvm/functions/Function1;", "wideRatio", "", "aspectRatio", "(FLkotlin/jvm/functions/Function1;D)Lkotlin/jvm/functions/Function1;", "fotoapparat_release"}, k = 2, mv = {1, 4, 0})
public final class AspectRatioSelectorsKt {
    @JvmOverloads
    @NotNull
    public static final Function1<Iterable<Resolution>, Resolution> aspectRatio(float f, @NotNull Function1<? super Iterable<Resolution>, Resolution> function1) {
        return aspectRatio$default(f, function1, 0.0d, 4, null);
    }

    @JvmOverloads
    @NotNull
    public static /* synthetic */ Function1 aspectRatio$default(float f, Function1 function1, double d, int i, Object obj) {
        if ((i & 4) != 0) {
            d = 0.0d;
        }
        return aspectRatio(f, function1, d);
    }

    @JvmOverloads
    @NotNull
    public static final Function1<Iterable<Resolution>, Resolution> standardRatio(@NotNull Function1<? super Iterable<Resolution>, Resolution> function1) {
        return standardRatio$default(function1, 0.0d, 2, null);
    }

    @JvmOverloads
    @NotNull
    public static /* synthetic */ Function1 standardRatio$default(Function1 function1, double d, int i, Object obj) {
        if ((i & 2) != 0) {
            d = 0.0d;
        }
        return standardRatio(function1, d);
    }

    @JvmOverloads
    @NotNull
    public static final Function1<Iterable<Resolution>, Resolution> wideRatio(@NotNull Function1<? super Iterable<Resolution>, Resolution> function1) {
        return wideRatio$default(function1, 0.0d, 2, null);
    }

    @JvmOverloads
    @NotNull
    public static /* synthetic */ Function1 wideRatio$default(Function1 function1, double d, int i, Object obj) {
        if ((i & 2) != 0) {
            d = 0.0d;
        }
        return wideRatio(function1, d);
    }

    @JvmOverloads
    @NotNull
    public static final Function1<Iterable<Resolution>, Resolution> aspectRatio(final float f, @NotNull Function1<? super Iterable<Resolution>, Resolution> selector, @FloatRange(from = 0.0d, to = 1.0d) double d) {
        Intrinsics.checkParameterIsNotNull(selector, "selector");
        if (d < 0.0d || d > 1.0d) {
            throw new IllegalArgumentException("Tolerance must be between 0.0 and 1.0.");
        }
        final double d2 = (((double) f) * d) + 1.0E-4d;
        return SelectorsKt.filtered(selector, new Function1<Resolution, Boolean>() { // from class: io.fotoapparat.selector.AspectRatioSelectorsKt.aspectRatio.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Resolution resolution) {
                return Boolean.valueOf(invoke2(resolution));
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final boolean invoke2(@NotNull Resolution it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                return ((double) Math.abs(f - it.getAspectRatio())) <= d2;
            }
        });
    }

    @JvmOverloads
    @NotNull
    public static final Function1<Iterable<Resolution>, Resolution> standardRatio(@NotNull Function1<? super Iterable<Resolution>, Resolution> selector, @FloatRange(from = 0.0d, to = 1.0d) double d) {
        Intrinsics.checkParameterIsNotNull(selector, "selector");
        return aspectRatio(1.3333334f, selector, d);
    }

    @JvmOverloads
    @NotNull
    public static final Function1<Iterable<Resolution>, Resolution> wideRatio(@NotNull Function1<? super Iterable<Resolution>, Resolution> selector, @FloatRange(from = 0.0d, to = 1.0d) double d) {
        Intrinsics.checkParameterIsNotNull(selector, "selector");
        return aspectRatio(1.7777778f, selector, d);
    }
}
