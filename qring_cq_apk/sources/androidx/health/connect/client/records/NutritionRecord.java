package androidx.health.connect.client.records;

import androidx.health.connect.client.aggregate.AggregateMetric;
import androidx.health.connect.client.units.Energy;
import androidx.health.connect.client.units.EnergyKt;
import androidx.health.connect.client.units.Mass;
import androidx.health.connect.client.units.MassKt;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.request.target.Target;
import com.realsil.sdk.bbpro.equalizer.EqConstants;
import java.time.Instant;
import java.time.ZoneOffset;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\bx\u0018\u0000 ´\u00012\u00020\u0001:\u0002µ\u0001BÁ\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u00107\u001a\u0004\u0018\u000106\u0012\b\b\u0002\u00109\u001a\u000208¢\u0006\u0004\b:\u0010;J\u001a\u0010?\u001a\u00020>2\b\u0010=\u001a\u0004\u0018\u00010<H\u0096\u0002¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u000208H\u0016¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u000206H\u0016¢\u0006\u0004\bC\u0010DR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bM\u0010F\u001a\u0004\bN\u0010HR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\bO\u0010J\u001a\u0004\bP\u0010LR\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\u0019\u0010\f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bY\u0010V\u001a\u0004\bZ\u0010XR\u0019\u0010\r\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b[\u0010V\u001a\u0004\b\\\u0010XR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\ba\u0010^\u001a\u0004\bb\u0010`R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bc\u0010V\u001a\u0004\bd\u0010XR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\be\u0010V\u001a\u0004\bf\u0010XR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bg\u0010V\u001a\u0004\bh\u0010XR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bi\u0010V\u001a\u0004\bj\u0010XR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bk\u0010V\u001a\u0004\bl\u0010XR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bm\u0010V\u001a\u0004\bn\u0010XR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bo\u0010V\u001a\u0004\bp\u0010XR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bq\u0010V\u001a\u0004\br\u0010XR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bs\u0010V\u001a\u0004\bt\u0010XR\u0019\u0010\u001a\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bu\u0010V\u001a\u0004\bv\u0010XR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bw\u0010V\u001a\u0004\bx\u0010XR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\by\u0010V\u001a\u0004\bz\u0010XR\u0019\u0010\u001d\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b{\u0010V\u001a\u0004\b|\u0010XR\u0019\u0010\u001e\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b}\u0010V\u001a\u0004\b~\u0010XR\u001a\u0010\u001f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\r\n\u0004\b\u007f\u0010V\u001a\u0005\b\u0080\u0001\u0010XR\u001b\u0010 \u001a\u0004\u0018\u00010\n8\u0006¢\u0006\u000e\n\u0005\b\u0081\u0001\u0010V\u001a\u0005\b\u0082\u0001\u0010XR\u001b\u0010!\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\u000e\n\u0005\b\u0083\u0001\u0010V\u001a\u0005\b\u0084\u0001\u0010XR\u001b\u0010\"\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\u000e\n\u0005\b\u0085\u0001\u0010V\u001a\u0005\b\u0086\u0001\u0010XR\u001b\u0010#\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\u000e\n\u0005\b\u0087\u0001\u0010V\u001a\u0005\b\u0088\u0001\u0010XR\u001b\u0010$\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\u000e\n\u0005\b\u0089\u0001\u0010V\u001a\u0005\b\u008a\u0001\u0010XR\u001b\u0010%\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\u000e\n\u0005\b\u008b\u0001\u0010V\u001a\u0005\b\u008c\u0001\u0010XR\u001b\u0010&\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\u000e\n\u0005\b\u008d\u0001\u0010V\u001a\u0005\b\u008e\u0001\u0010XR\u001b\u0010'\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\u000e\n\u0005\b\u008f\u0001\u0010V\u001a\u0005\b\u0090\u0001\u0010XR\u001b\u0010(\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\u000e\n\u0005\b\u0091\u0001\u0010V\u001a\u0005\b\u0092\u0001\u0010XR\u001b\u0010)\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\u000e\n\u0005\b\u0093\u0001\u0010V\u001a\u0005\b\u0094\u0001\u0010XR\u001b\u0010*\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\u000e\n\u0005\b\u0095\u0001\u0010V\u001a\u0005\b\u0096\u0001\u0010XR\u001b\u0010+\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\u000e\n\u0005\b\u0097\u0001\u0010V\u001a\u0005\b\u0098\u0001\u0010XR\u001b\u0010,\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\u000e\n\u0005\b\u0099\u0001\u0010V\u001a\u0005\b\u009a\u0001\u0010XR\u001b\u0010-\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\u000e\n\u0005\b\u009b\u0001\u0010V\u001a\u0005\b\u009c\u0001\u0010XR\u001b\u0010.\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\u000e\n\u0005\b\u009d\u0001\u0010V\u001a\u0005\b\u009e\u0001\u0010XR\u001b\u0010/\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\u000e\n\u0005\b\u009f\u0001\u0010V\u001a\u0005\b \u0001\u0010XR\u001b\u00100\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\u000e\n\u0005\b¡\u0001\u0010V\u001a\u0005\b¢\u0001\u0010XR\u001b\u00101\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\u000e\n\u0005\b£\u0001\u0010V\u001a\u0005\b¤\u0001\u0010XR\u001b\u00102\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\u000e\n\u0005\b¥\u0001\u0010V\u001a\u0005\b¦\u0001\u0010XR\u001b\u00103\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\u000e\n\u0005\b§\u0001\u0010V\u001a\u0005\b¨\u0001\u0010XR\u001b\u00104\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\u000e\n\u0005\b©\u0001\u0010V\u001a\u0005\bª\u0001\u0010XR\u001b\u00105\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\u000e\n\u0005\b«\u0001\u0010V\u001a\u0005\b¬\u0001\u0010XR\u001c\u00107\u001a\u0004\u0018\u0001068\u0006¢\u0006\u000f\n\u0006\b\u00ad\u0001\u0010®\u0001\u001a\u0005\b¯\u0001\u0010DR\"\u00109\u001a\u0002088\u0006¢\u0006\u0017\n\u0006\b°\u0001\u0010\u0093\u0001\u0012\u0006\b²\u0001\u0010³\u0001\u001a\u0005\b±\u0001\u0010B¨\u0006¶\u0001"}, d2 = {"Landroidx/health/connect/client/records/NutritionRecord;", "Landroidx/health/connect/client/records/IntervalRecord;", "Ljava/time/Instant;", "startTime", "Ljava/time/ZoneOffset;", "startZoneOffset", "endTime", "endZoneOffset", "Landroidx/health/connect/client/records/metadata/Metadata;", "metadata", "Landroidx/health/connect/client/units/Mass;", "biotin", "caffeine", "calcium", "Landroidx/health/connect/client/units/Energy;", "energy", "energyFromFat", "chloride", "cholesterol", "chromium", "copper", "dietaryFiber", "folate", "folicAcid", "iodine", "iron", "magnesium", "manganese", "molybdenum", "monounsaturatedFat", "niacin", "pantothenicAcid", "phosphorus", "polyunsaturatedFat", "potassium", "protein", "riboflavin", "saturatedFat", "selenium", "sodium", "sugar", "thiamin", "totalCarbohydrate", "totalFat", "transFat", "unsaturatedFat", "vitaminA", "vitaminB12", "vitaminB6", "vitaminC", "vitaminD", "vitaminE", "vitaminK", "zinc", "", "name", "", "mealType", "<init>", "(Ljava/time/Instant;Ljava/time/ZoneOffset;Ljava/time/Instant;Ljava/time/ZoneOffset;Landroidx/health/connect/client/records/metadata/Metadata;Landroidx/health/connect/client/units/Mass;Landroidx/health/connect/client/units/Mass;Landroidx/health/connect/client/units/Mass;Landroidx/health/connect/client/units/Energy;Landroidx/health/connect/client/units/Energy;Landroidx/health/connect/client/units/Mass;Landroidx/health/connect/client/units/Mass;Landroidx/health/connect/client/units/Mass;Landroidx/health/connect/client/units/Mass;Landroidx/health/connect/client/units/Mass;Landroidx/health/connect/client/units/Mass;Landroidx/health/connect/client/units/Mass;Landroidx/health/connect/client/units/Mass;Landroidx/health/connect/client/units/Mass;Landroidx/health/connect/client/units/Mass;Landroidx/health/connect/client/units/Mass;Landroidx/health/connect/client/units/Mass;Landroidx/health/connect/client/units/Mass;Landroidx/health/connect/client/units/Mass;Landroidx/health/connect/client/units/Mass;Landroidx/health/connect/client/units/Mass;Landroidx/health/connect/client/units/Mass;Landroidx/health/connect/client/units/Mass;Landroidx/health/connect/client/units/Mass;Landroidx/health/connect/client/units/Mass;Landroidx/health/connect/client/units/Mass;Landroidx/health/connect/client/units/Mass;Landroidx/health/connect/client/units/Mass;Landroidx/health/connect/client/units/Mass;Landroidx/health/connect/client/units/Mass;Landroidx/health/connect/client/units/Mass;Landroidx/health/connect/client/units/Mass;Landroidx/health/connect/client/units/Mass;Landroidx/health/connect/client/units/Mass;Landroidx/health/connect/client/units/Mass;Landroidx/health/connect/client/units/Mass;Landroidx/health/connect/client/units/Mass;Landroidx/health/connect/client/units/Mass;Landroidx/health/connect/client/units/Mass;Landroidx/health/connect/client/units/Mass;Landroidx/health/connect/client/units/Mass;Landroidx/health/connect/client/units/Mass;Ljava/lang/String;I)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Ljava/time/Instant;", "getStartTime", "()Ljava/time/Instant;", "b", "Ljava/time/ZoneOffset;", "getStartZoneOffset", "()Ljava/time/ZoneOffset;", "c", "getEndTime", "d", "getEndZoneOffset", "e", "Landroidx/health/connect/client/records/metadata/Metadata;", "getMetadata", "()Landroidx/health/connect/client/records/metadata/Metadata;", "f", "Landroidx/health/connect/client/units/Mass;", "getBiotin", "()Landroidx/health/connect/client/units/Mass;", "g", "getCaffeine", "h", "getCalcium", "i", "Landroidx/health/connect/client/units/Energy;", "getEnergy", "()Landroidx/health/connect/client/units/Energy;", "j", "getEnergyFromFat", "k", "getChloride", "l", "getCholesterol", "m", "getChromium", "n", "getCopper", "o", "getDietaryFiber", "p", "getFolate", "q", "getFolicAcid", "r", "getIodine", "s", "getIron", "t", "getMagnesium", "u", "getManganese", "v", "getMolybdenum", "w", "getMonounsaturatedFat", "x", "getNiacin", "y", "getPantothenicAcid", "z", "getPhosphorus", "A", "getPolyunsaturatedFat", "B", "getPotassium", "C", "getProtein", "D", "getRiboflavin", "E", "getSaturatedFat", "F", "getSelenium", "G", "getSodium", "H", "getSugar", "I", "getThiamin", "J", "getTotalCarbohydrate", "K", "getTotalFat", "L", "getTransFat", "M", "getUnsaturatedFat", "N", "getVitaminA", "O", "getVitaminB12", "P", "getVitaminB6", "Q", "getVitaminC", "R", "getVitaminD", "S", "getVitaminE", "T", "getVitaminK", "U", "getZinc", "V", "Ljava/lang/String;", "getName", "W", "getMealType", "getMealType$annotations", "()V", "X", "Companion", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNutritionRecord.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NutritionRecord.kt\nandroidx/health/connect/client/records/NutritionRecord\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,645:1\n1#2:646\n*E\n"})
public final class NutritionRecord implements IntervalRecord {
    public static final AggregateMetric A0;
    public static final AggregateMetric B0;
    public static final AggregateMetric C0;
    public static final AggregateMetric D0;
    public static final AggregateMetric E0;
    public static final AggregateMetric F0;
    public static final AggregateMetric G0;
    public static final AggregateMetric H0;
    public static final AggregateMetric I0;
    public static final AggregateMetric J0;
    public static final AggregateMetric K0;
    public static final AggregateMetric L0;
    public static final AggregateMetric M0;
    public static final AggregateMetric N0;
    public static final AggregateMetric O0;
    public static final AggregateMetric P0;
    public static final AggregateMetric Q0;
    public static final AggregateMetric R0;
    public static final AggregateMetric S0;
    public static final Mass Y = MassKt.getGrams(0.0d);
    public static final Mass Z = MassKt.getGrams(4.94E-322d);
    public static final Mass a0 = MassKt.getGrams(4.94066E-319d);
    public static final Energy b0 = EnergyKt.getCalories(0.0d);
    public static final Energy c0 = EnergyKt.getCalories(4.94065646E-316d);
    public static final AggregateMetric d0;
    public static final AggregateMetric e0;
    public static final AggregateMetric f0;
    public static final AggregateMetric g0;
    public static final AggregateMetric h0;
    public static final AggregateMetric i0;
    public static final AggregateMetric j0;
    public static final AggregateMetric k0;
    public static final AggregateMetric l0;
    public static final AggregateMetric m0;
    public static final AggregateMetric n0;
    public static final AggregateMetric o0;
    public static final AggregateMetric p0;
    public static final AggregateMetric q0;
    public static final AggregateMetric r0;
    public static final AggregateMetric s0;
    public static final AggregateMetric t0;
    public static final AggregateMetric u0;
    public static final AggregateMetric v0;
    public static final AggregateMetric w0;
    public static final AggregateMetric x0;
    public static final AggregateMetric y0;
    public static final AggregateMetric z0;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata and from toString */
    public final Mass polyunsaturatedFat;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata and from toString */
    public final Mass potassium;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
    public final Mass protein;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
    public final Mass riboflavin;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata and from toString */
    public final Mass saturatedFat;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata and from toString */
    public final Mass selenium;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata and from toString */
    public final Mass sodium;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata and from toString */
    public final Mass sugar;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata and from toString */
    public final Mass thiamin;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata and from toString */
    public final Mass totalCarbohydrate;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata and from toString */
    public final Mass totalFat;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata and from toString */
    public final Mass transFat;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata and from toString */
    public final Mass unsaturatedFat;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata and from toString */
    public final Mass vitaminA;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata and from toString */
    public final Mass vitaminB12;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata and from toString */
    public final Mass vitaminB6;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata and from toString */
    public final Mass vitaminC;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata and from toString */
    public final Mass vitaminD;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata and from toString */
    public final Mass vitaminE;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata and from toString */
    public final Mass vitaminK;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata and from toString */
    public final Mass zinc;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata and from toString */
    public final String name;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata and from toString */
    public final int mealType;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Instant startTime;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ZoneOffset startZoneOffset;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Instant endTime;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final ZoneOffset endZoneOffset;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final androidx.health.connect.client.records.metadata.Metadata metadata;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final Mass biotin;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final Mass caffeine;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final Mass calcium;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final Energy energy;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final Energy energyFromFat;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final Mass chloride;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public final Mass cholesterol;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public final Mass chromium;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    public final Mass copper;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    public final Mass dietaryFiber;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    public final Mass folate;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    public final Mass folicAcid;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
    public final Mass iodine;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
    public final Mass iron;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata and from toString */
    public final Mass magnesium;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata and from toString */
    public final Mass manganese;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata and from toString */
    public final Mass molybdenum;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata and from toString */
    public final Mass monounsaturatedFat;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata and from toString */
    public final Mass niacin;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata and from toString */
    public final Mass pantothenicAcid;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata and from toString */
    public final Mass phosphorus;

    static {
        AggregateMetric.Companion companion = AggregateMetric.INSTANCE;
        AggregateMetric.AggregationType aggregationType = AggregateMetric.AggregationType.TOTAL;
        Mass.Companion companion2 = Mass.INSTANCE;
        d0 = companion.doubleMetric$connect_client_release("Nutrition", aggregationType, "biotin", new NutritionRecord$Companion$BIOTIN_TOTAL$1(companion2));
        e0 = companion.doubleMetric$connect_client_release("Nutrition", aggregationType, "caffeine", new NutritionRecord$Companion$CAFFEINE_TOTAL$1(companion2));
        f0 = companion.doubleMetric$connect_client_release("Nutrition", aggregationType, "calcium", new NutritionRecord$Companion$CALCIUM_TOTAL$1(companion2));
        Energy.Companion companion3 = Energy.INSTANCE;
        g0 = companion.doubleMetric$connect_client_release("Nutrition", aggregationType, "calories", new NutritionRecord$Companion$ENERGY_TOTAL$1(companion3));
        h0 = companion.doubleMetric$connect_client_release("Nutrition", aggregationType, "caloriesFromFat", new NutritionRecord$Companion$ENERGY_FROM_FAT_TOTAL$1(companion3));
        i0 = companion.doubleMetric$connect_client_release("Nutrition", aggregationType, "chloride", new NutritionRecord$Companion$CHLORIDE_TOTAL$1(companion2));
        j0 = companion.doubleMetric$connect_client_release("Nutrition", aggregationType, "cholesterol", new NutritionRecord$Companion$CHOLESTEROL_TOTAL$1(companion2));
        k0 = companion.doubleMetric$connect_client_release("Nutrition", aggregationType, "chromium", new NutritionRecord$Companion$CHROMIUM_TOTAL$1(companion2));
        l0 = companion.doubleMetric$connect_client_release("Nutrition", aggregationType, "copper", new NutritionRecord$Companion$COPPER_TOTAL$1(companion2));
        m0 = companion.doubleMetric$connect_client_release("Nutrition", aggregationType, "dietaryFiber", new NutritionRecord$Companion$DIETARY_FIBER_TOTAL$1(companion2));
        n0 = companion.doubleMetric$connect_client_release("Nutrition", aggregationType, "folate", new NutritionRecord$Companion$FOLATE_TOTAL$1(companion2));
        o0 = companion.doubleMetric$connect_client_release("Nutrition", aggregationType, "folicAcid", new NutritionRecord$Companion$FOLIC_ACID_TOTAL$1(companion2));
        p0 = companion.doubleMetric$connect_client_release("Nutrition", aggregationType, "iodine", new NutritionRecord$Companion$IODINE_TOTAL$1(companion2));
        q0 = companion.doubleMetric$connect_client_release("Nutrition", aggregationType, "iron", new NutritionRecord$Companion$IRON_TOTAL$1(companion2));
        r0 = companion.doubleMetric$connect_client_release("Nutrition", aggregationType, "magnesium", new NutritionRecord$Companion$MAGNESIUM_TOTAL$1(companion2));
        s0 = companion.doubleMetric$connect_client_release("Nutrition", aggregationType, "manganese", new NutritionRecord$Companion$MANGANESE_TOTAL$1(companion2));
        t0 = companion.doubleMetric$connect_client_release("Nutrition", aggregationType, "molybdenum", new NutritionRecord$Companion$MOLYBDENUM_TOTAL$1(companion2));
        u0 = companion.doubleMetric$connect_client_release("Nutrition", aggregationType, "monounsaturatedFat", new NutritionRecord$Companion$MONOUNSATURATED_FAT_TOTAL$1(companion2));
        v0 = companion.doubleMetric$connect_client_release("Nutrition", aggregationType, "niacin", new NutritionRecord$Companion$NIACIN_TOTAL$1(companion2));
        w0 = companion.doubleMetric$connect_client_release("Nutrition", aggregationType, "pantothenicAcid", new NutritionRecord$Companion$PANTOTHENIC_ACID_TOTAL$1(companion2));
        x0 = companion.doubleMetric$connect_client_release("Nutrition", aggregationType, "phosphorus", new NutritionRecord$Companion$PHOSPHORUS_TOTAL$1(companion2));
        y0 = companion.doubleMetric$connect_client_release("Nutrition", aggregationType, "polyunsaturatedFat", new NutritionRecord$Companion$POLYUNSATURATED_FAT_TOTAL$1(companion2));
        z0 = companion.doubleMetric$connect_client_release("Nutrition", aggregationType, "potassium", new NutritionRecord$Companion$POTASSIUM_TOTAL$1(companion2));
        A0 = companion.doubleMetric$connect_client_release("Nutrition", aggregationType, "protein", new NutritionRecord$Companion$PROTEIN_TOTAL$1(companion2));
        B0 = companion.doubleMetric$connect_client_release("Nutrition", aggregationType, "riboflavin", new NutritionRecord$Companion$RIBOFLAVIN_TOTAL$1(companion2));
        C0 = companion.doubleMetric$connect_client_release("Nutrition", aggregationType, "saturatedFat", new NutritionRecord$Companion$SATURATED_FAT_TOTAL$1(companion2));
        D0 = companion.doubleMetric$connect_client_release("Nutrition", aggregationType, "selenium", new NutritionRecord$Companion$SELENIUM_TOTAL$1(companion2));
        E0 = companion.doubleMetric$connect_client_release("Nutrition", aggregationType, "sodium", new NutritionRecord$Companion$SODIUM_TOTAL$1(companion2));
        F0 = companion.doubleMetric$connect_client_release("Nutrition", aggregationType, "sugar", new NutritionRecord$Companion$SUGAR_TOTAL$1(companion2));
        G0 = companion.doubleMetric$connect_client_release("Nutrition", aggregationType, "thiamin", new NutritionRecord$Companion$THIAMIN_TOTAL$1(companion2));
        H0 = companion.doubleMetric$connect_client_release("Nutrition", aggregationType, "totalCarbohydrate", new NutritionRecord$Companion$TOTAL_CARBOHYDRATE_TOTAL$1(companion2));
        I0 = companion.doubleMetric$connect_client_release("Nutrition", aggregationType, "totalFat", new NutritionRecord$Companion$TOTAL_FAT_TOTAL$1(companion2));
        J0 = companion.doubleMetric$connect_client_release("Nutrition", aggregationType, "transFat", new NutritionRecord$Companion$TRANS_FAT_TOTAL$1(companion2));
        K0 = companion.doubleMetric$connect_client_release("Nutrition", aggregationType, "unsaturatedFat", new NutritionRecord$Companion$UNSATURATED_FAT_TOTAL$1(companion2));
        L0 = companion.doubleMetric$connect_client_release("Nutrition", aggregationType, "vitaminA", new NutritionRecord$Companion$VITAMIN_A_TOTAL$1(companion2));
        M0 = companion.doubleMetric$connect_client_release("Nutrition", aggregationType, "vitaminB12", new NutritionRecord$Companion$VITAMIN_B12_TOTAL$1(companion2));
        N0 = companion.doubleMetric$connect_client_release("Nutrition", aggregationType, "vitaminB6", new NutritionRecord$Companion$VITAMIN_B6_TOTAL$1(companion2));
        O0 = companion.doubleMetric$connect_client_release("Nutrition", aggregationType, "vitaminC", new NutritionRecord$Companion$VITAMIN_C_TOTAL$1(companion2));
        P0 = companion.doubleMetric$connect_client_release("Nutrition", aggregationType, "vitaminD", new NutritionRecord$Companion$VITAMIN_D_TOTAL$1(companion2));
        Q0 = companion.doubleMetric$connect_client_release("Nutrition", aggregationType, "vitaminE", new NutritionRecord$Companion$VITAMIN_E_TOTAL$1(companion2));
        R0 = companion.doubleMetric$connect_client_release("Nutrition", aggregationType, "vitaminK", new NutritionRecord$Companion$VITAMIN_K_TOTAL$1(companion2));
        S0 = companion.doubleMetric$connect_client_release("Nutrition", aggregationType, "zinc", new NutritionRecord$Companion$ZINC_TOTAL$1(companion2));
    }

    public NutritionRecord(@NotNull Instant startTime, @Nullable ZoneOffset zoneOffset, @NotNull Instant endTime, @Nullable ZoneOffset zoneOffset2, @NotNull androidx.health.connect.client.records.metadata.Metadata metadata, @Nullable Mass mass, @Nullable Mass mass2, @Nullable Mass mass3, @Nullable Energy energy, @Nullable Energy energy2, @Nullable Mass mass4, @Nullable Mass mass5, @Nullable Mass mass6, @Nullable Mass mass7, @Nullable Mass mass8, @Nullable Mass mass9, @Nullable Mass mass10, @Nullable Mass mass11, @Nullable Mass mass12, @Nullable Mass mass13, @Nullable Mass mass14, @Nullable Mass mass15, @Nullable Mass mass16, @Nullable Mass mass17, @Nullable Mass mass18, @Nullable Mass mass19, @Nullable Mass mass20, @Nullable Mass mass21, @Nullable Mass mass22, @Nullable Mass mass23, @Nullable Mass mass24, @Nullable Mass mass25, @Nullable Mass mass26, @Nullable Mass mass27, @Nullable Mass mass28, @Nullable Mass mass29, @Nullable Mass mass30, @Nullable Mass mass31, @Nullable Mass mass32, @Nullable Mass mass33, @Nullable Mass mass34, @Nullable Mass mass35, @Nullable Mass mass36, @Nullable Mass mass37, @Nullable Mass mass38, @Nullable Mass mass39, @Nullable Mass mass40, @Nullable String str, int i) {
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        this.startTime = startTime;
        this.startZoneOffset = zoneOffset;
        this.endTime = endTime;
        this.endZoneOffset = zoneOffset2;
        this.metadata = metadata;
        this.biotin = mass;
        this.caffeine = mass2;
        this.calcium = mass3;
        this.energy = energy;
        this.energyFromFat = energy2;
        this.chloride = mass4;
        this.cholesterol = mass5;
        this.chromium = mass6;
        this.copper = mass7;
        this.dietaryFiber = mass8;
        this.folate = mass9;
        this.folicAcid = mass10;
        this.iodine = mass11;
        this.iron = mass12;
        this.magnesium = mass13;
        this.manganese = mass14;
        this.molybdenum = mass15;
        this.monounsaturatedFat = mass16;
        this.niacin = mass17;
        this.pantothenicAcid = mass18;
        this.phosphorus = mass19;
        this.polyunsaturatedFat = mass20;
        this.potassium = mass21;
        this.protein = mass22;
        this.riboflavin = mass23;
        this.saturatedFat = mass24;
        this.selenium = mass25;
        this.sodium = mass26;
        this.sugar = mass27;
        this.thiamin = mass28;
        this.totalCarbohydrate = mass29;
        this.totalFat = mass30;
        this.transFat = mass31;
        this.unsaturatedFat = mass32;
        this.vitaminA = mass33;
        this.vitaminB12 = mass34;
        this.vitaminB6 = mass35;
        this.vitaminC = mass36;
        this.vitaminD = mass37;
        this.vitaminE = mass38;
        this.vitaminK = mass39;
        this.zinc = mass40;
        this.name = str;
        this.mealType = i;
        if (!getStartTime().isBefore(getEndTime())) {
            throw new IllegalArgumentException("startTime must be before endTime.");
        }
        Mass mass41 = this.biotin;
        if (mass41 != null) {
            UtilsKt.requireInRange(mass41, Y, Z, "biotin");
        }
        Mass mass42 = this.caffeine;
        if (mass42 != null) {
            UtilsKt.requireInRange(mass42, Y, Z, "caffeine");
        }
        Mass mass43 = this.calcium;
        if (mass43 != null) {
            UtilsKt.requireInRange(mass43, Y, Z, "calcium");
        }
        Energy energy3 = this.energy;
        if (energy3 != null) {
            UtilsKt.requireInRange(energy3, b0, c0, "energy");
        }
        Energy energy4 = this.energyFromFat;
        if (energy4 != null) {
            UtilsKt.requireInRange(energy4, b0, c0, "energyFromFat");
        }
        Mass mass44 = this.chloride;
        if (mass44 != null) {
            UtilsKt.requireInRange(mass44, Y, Z, "chloride");
        }
        Mass mass45 = this.cholesterol;
        if (mass45 != null) {
            UtilsKt.requireInRange(mass45, Y, Z, "cholesterol");
        }
        Mass mass46 = this.chromium;
        if (mass46 != null) {
            UtilsKt.requireInRange(mass46, Y, Z, "chromium");
        }
        Mass mass47 = this.copper;
        if (mass47 != null) {
            UtilsKt.requireInRange(mass47, Y, Z, "copper");
        }
        Mass mass48 = this.dietaryFiber;
        if (mass48 != null) {
            UtilsKt.requireInRange(mass48, Y, a0, "dietaryFiber");
        }
        Mass mass49 = this.folate;
        if (mass49 != null) {
            UtilsKt.requireInRange(mass49, Y, Z, "chloride");
        }
        Mass mass50 = this.folicAcid;
        if (mass50 != null) {
            UtilsKt.requireInRange(mass50, Y, Z, "folicAcid");
        }
        Mass mass51 = this.iodine;
        if (mass51 != null) {
            UtilsKt.requireInRange(mass51, Y, Z, "iodine");
        }
        Mass mass52 = this.iron;
        if (mass52 != null) {
            UtilsKt.requireInRange(mass52, Y, Z, "iron");
        }
        Mass mass53 = this.magnesium;
        if (mass53 != null) {
            UtilsKt.requireInRange(mass53, Y, Z, "magnesium");
        }
        Mass mass54 = this.manganese;
        if (mass54 != null) {
            UtilsKt.requireInRange(mass54, Y, Z, "manganese");
        }
        if (mass15 != null) {
            UtilsKt.requireInRange(mass15, Y, Z, "molybdenum");
        }
        if (mass16 != null) {
            UtilsKt.requireInRange(mass16, Y, a0, "monounsaturatedFat");
        }
        if (mass17 != null) {
            UtilsKt.requireInRange(mass17, Y, Z, "niacin");
        }
        if (mass18 != null) {
            UtilsKt.requireInRange(mass18, Y, Z, "pantothenicAcid");
        }
        if (mass19 != null) {
            UtilsKt.requireInRange(mass19, Y, Z, "phosphorus");
        }
        if (mass20 != null) {
            UtilsKt.requireInRange(mass20, Y, a0, "polyunsaturatedFat");
        }
        if (mass21 != null) {
            UtilsKt.requireInRange(mass21, Y, Z, "potassium");
        }
        if (mass22 != null) {
            UtilsKt.requireInRange(mass22, Y, a0, "protein");
        }
        if (mass23 != null) {
            UtilsKt.requireInRange(mass23, Y, Z, "riboflavin");
        }
        if (mass24 != null) {
            UtilsKt.requireInRange(mass24, Y, a0, "saturatedFat");
        }
        if (mass25 != null) {
            UtilsKt.requireInRange(mass25, Y, Z, "selenium");
        }
        if (mass26 != null) {
            UtilsKt.requireInRange(mass26, Y, Z, "sodium");
        }
        if (mass27 != null) {
            UtilsKt.requireInRange(mass27, Y, a0, "sugar");
        }
        if (mass28 != null) {
            UtilsKt.requireInRange(mass28, Y, Z, "thiamin");
        }
        if (mass29 != null) {
            UtilsKt.requireInRange(mass29, Y, a0, "totalCarbohydrate");
        }
        if (mass30 != null) {
            UtilsKt.requireInRange(mass30, Y, a0, "totalFat");
        }
        if (mass31 != null) {
            UtilsKt.requireInRange(mass31, Y, a0, "transFat");
        }
        if (mass32 != null) {
            UtilsKt.requireInRange(mass32, Y, a0, "unsaturatedFat");
        }
        if (mass33 != null) {
            UtilsKt.requireInRange(mass33, Y, Z, "vitaminA");
        }
        if (mass34 != null) {
            UtilsKt.requireInRange(mass34, Y, Z, "vitaminB12");
        }
        if (mass35 != null) {
            UtilsKt.requireInRange(mass35, Y, Z, "vitaminB6");
        }
        if (mass36 != null) {
            UtilsKt.requireInRange(mass36, Y, Z, "vitaminC");
        }
        if (mass37 != null) {
            UtilsKt.requireInRange(mass37, Y, Z, "vitaminD");
        }
        if (mass38 != null) {
            UtilsKt.requireInRange(mass38, Y, Z, "vitaminE");
        }
        if (mass39 != null) {
            UtilsKt.requireInRange(mass39, Y, Z, "vitaminK");
        }
        if (mass40 != null) {
            UtilsKt.requireInRange(mass40, Y, Z, "zinc");
        }
    }

    public static /* synthetic */ void getMealType$annotations() {
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NutritionRecord)) {
            return false;
        }
        NutritionRecord nutritionRecord = (NutritionRecord) other;
        return Intrinsics.areEqual(this.biotin, nutritionRecord.biotin) && Intrinsics.areEqual(this.caffeine, nutritionRecord.caffeine) && Intrinsics.areEqual(this.calcium, nutritionRecord.calcium) && Intrinsics.areEqual(this.energy, nutritionRecord.energy) && Intrinsics.areEqual(this.energyFromFat, nutritionRecord.energyFromFat) && Intrinsics.areEqual(this.chloride, nutritionRecord.chloride) && Intrinsics.areEqual(this.cholesterol, nutritionRecord.cholesterol) && Intrinsics.areEqual(this.chromium, nutritionRecord.chromium) && Intrinsics.areEqual(this.copper, nutritionRecord.copper) && Intrinsics.areEqual(this.dietaryFiber, nutritionRecord.dietaryFiber) && Intrinsics.areEqual(this.folate, nutritionRecord.folate) && Intrinsics.areEqual(this.folicAcid, nutritionRecord.folicAcid) && Intrinsics.areEqual(this.iodine, nutritionRecord.iodine) && Intrinsics.areEqual(this.iron, nutritionRecord.iron) && Intrinsics.areEqual(this.magnesium, nutritionRecord.magnesium) && Intrinsics.areEqual(this.manganese, nutritionRecord.manganese) && Intrinsics.areEqual(this.molybdenum, nutritionRecord.molybdenum) && Intrinsics.areEqual(this.monounsaturatedFat, nutritionRecord.monounsaturatedFat) && Intrinsics.areEqual(this.niacin, nutritionRecord.niacin) && Intrinsics.areEqual(this.pantothenicAcid, nutritionRecord.pantothenicAcid) && Intrinsics.areEqual(this.phosphorus, nutritionRecord.phosphorus) && Intrinsics.areEqual(this.polyunsaturatedFat, nutritionRecord.polyunsaturatedFat) && Intrinsics.areEqual(this.potassium, nutritionRecord.potassium) && Intrinsics.areEqual(this.protein, nutritionRecord.protein) && Intrinsics.areEqual(this.riboflavin, nutritionRecord.riboflavin) && Intrinsics.areEqual(this.saturatedFat, nutritionRecord.saturatedFat) && Intrinsics.areEqual(this.selenium, nutritionRecord.selenium) && Intrinsics.areEqual(this.sodium, nutritionRecord.sodium) && Intrinsics.areEqual(this.sugar, nutritionRecord.sugar) && Intrinsics.areEqual(this.thiamin, nutritionRecord.thiamin) && Intrinsics.areEqual(this.totalCarbohydrate, nutritionRecord.totalCarbohydrate) && Intrinsics.areEqual(this.totalFat, nutritionRecord.totalFat) && Intrinsics.areEqual(this.transFat, nutritionRecord.transFat) && Intrinsics.areEqual(this.unsaturatedFat, nutritionRecord.unsaturatedFat) && Intrinsics.areEqual(this.vitaminA, nutritionRecord.vitaminA) && Intrinsics.areEqual(this.vitaminB12, nutritionRecord.vitaminB12) && Intrinsics.areEqual(this.vitaminB6, nutritionRecord.vitaminB6) && Intrinsics.areEqual(this.vitaminC, nutritionRecord.vitaminC) && Intrinsics.areEqual(this.vitaminD, nutritionRecord.vitaminD) && Intrinsics.areEqual(this.vitaminE, nutritionRecord.vitaminE) && Intrinsics.areEqual(this.vitaminK, nutritionRecord.vitaminK) && Intrinsics.areEqual(this.zinc, nutritionRecord.zinc) && Intrinsics.areEqual(this.name, nutritionRecord.name) && this.mealType == nutritionRecord.mealType && Intrinsics.areEqual(getStartTime(), nutritionRecord.getStartTime()) && Intrinsics.areEqual(getStartZoneOffset(), nutritionRecord.getStartZoneOffset()) && Intrinsics.areEqual(getEndTime(), nutritionRecord.getEndTime()) && Intrinsics.areEqual(getEndZoneOffset(), nutritionRecord.getEndZoneOffset()) && Intrinsics.areEqual(getMetadata(), nutritionRecord.getMetadata());
    }

    @Nullable
    public final Mass getBiotin() {
        return this.biotin;
    }

    @Nullable
    public final Mass getCaffeine() {
        return this.caffeine;
    }

    @Nullable
    public final Mass getCalcium() {
        return this.calcium;
    }

    @Nullable
    public final Mass getChloride() {
        return this.chloride;
    }

    @Nullable
    public final Mass getCholesterol() {
        return this.cholesterol;
    }

    @Nullable
    public final Mass getChromium() {
        return this.chromium;
    }

    @Nullable
    public final Mass getCopper() {
        return this.copper;
    }

    @Nullable
    public final Mass getDietaryFiber() {
        return this.dietaryFiber;
    }

    @Override // androidx.health.connect.client.records.IntervalRecord
    @NotNull
    public Instant getEndTime() {
        return this.endTime;
    }

    @Override // androidx.health.connect.client.records.IntervalRecord
    @Nullable
    public ZoneOffset getEndZoneOffset() {
        return this.endZoneOffset;
    }

    @Nullable
    public final Energy getEnergy() {
        return this.energy;
    }

    @Nullable
    public final Energy getEnergyFromFat() {
        return this.energyFromFat;
    }

    @Nullable
    public final Mass getFolate() {
        return this.folate;
    }

    @Nullable
    public final Mass getFolicAcid() {
        return this.folicAcid;
    }

    @Nullable
    public final Mass getIodine() {
        return this.iodine;
    }

    @Nullable
    public final Mass getIron() {
        return this.iron;
    }

    @Nullable
    public final Mass getMagnesium() {
        return this.magnesium;
    }

    @Nullable
    public final Mass getManganese() {
        return this.manganese;
    }

    public final int getMealType() {
        return this.mealType;
    }

    @Override // androidx.health.connect.client.records.IntervalRecord, androidx.health.connect.client.records.Record
    @NotNull
    public androidx.health.connect.client.records.metadata.Metadata getMetadata() {
        return this.metadata;
    }

    @Nullable
    public final Mass getMolybdenum() {
        return this.molybdenum;
    }

    @Nullable
    public final Mass getMonounsaturatedFat() {
        return this.monounsaturatedFat;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final Mass getNiacin() {
        return this.niacin;
    }

    @Nullable
    public final Mass getPantothenicAcid() {
        return this.pantothenicAcid;
    }

    @Nullable
    public final Mass getPhosphorus() {
        return this.phosphorus;
    }

    @Nullable
    public final Mass getPolyunsaturatedFat() {
        return this.polyunsaturatedFat;
    }

    @Nullable
    public final Mass getPotassium() {
        return this.potassium;
    }

    @Nullable
    public final Mass getProtein() {
        return this.protein;
    }

    @Nullable
    public final Mass getRiboflavin() {
        return this.riboflavin;
    }

    @Nullable
    public final Mass getSaturatedFat() {
        return this.saturatedFat;
    }

    @Nullable
    public final Mass getSelenium() {
        return this.selenium;
    }

    @Nullable
    public final Mass getSodium() {
        return this.sodium;
    }

    @Override // androidx.health.connect.client.records.IntervalRecord
    @NotNull
    public Instant getStartTime() {
        return this.startTime;
    }

    @Override // androidx.health.connect.client.records.IntervalRecord
    @Nullable
    public ZoneOffset getStartZoneOffset() {
        return this.startZoneOffset;
    }

    @Nullable
    public final Mass getSugar() {
        return this.sugar;
    }

    @Nullable
    public final Mass getThiamin() {
        return this.thiamin;
    }

    @Nullable
    public final Mass getTotalCarbohydrate() {
        return this.totalCarbohydrate;
    }

    @Nullable
    public final Mass getTotalFat() {
        return this.totalFat;
    }

    @Nullable
    public final Mass getTransFat() {
        return this.transFat;
    }

    @Nullable
    public final Mass getUnsaturatedFat() {
        return this.unsaturatedFat;
    }

    @Nullable
    public final Mass getVitaminA() {
        return this.vitaminA;
    }

    @Nullable
    public final Mass getVitaminB12() {
        return this.vitaminB12;
    }

    @Nullable
    public final Mass getVitaminB6() {
        return this.vitaminB6;
    }

    @Nullable
    public final Mass getVitaminC() {
        return this.vitaminC;
    }

    @Nullable
    public final Mass getVitaminD() {
        return this.vitaminD;
    }

    @Nullable
    public final Mass getVitaminE() {
        return this.vitaminE;
    }

    @Nullable
    public final Mass getVitaminK() {
        return this.vitaminK;
    }

    @Nullable
    public final Mass getZinc() {
        return this.zinc;
    }

    public int hashCode() {
        Mass mass = this.biotin;
        int iHashCode = (mass != null ? mass.hashCode() : 0) * 31;
        Mass mass2 = this.caffeine;
        int iHashCode2 = (iHashCode + (mass2 != null ? mass2.hashCode() : 0)) * 31;
        Mass mass3 = this.calcium;
        int iHashCode3 = (iHashCode2 + (mass3 != null ? mass3.hashCode() : 0)) * 31;
        Energy energy = this.energy;
        int iHashCode4 = (iHashCode3 + (energy != null ? energy.hashCode() : 0)) * 31;
        Energy energy2 = this.energyFromFat;
        int iHashCode5 = (iHashCode4 + (energy2 != null ? energy2.hashCode() : 0)) * 31;
        Mass mass4 = this.chloride;
        int iHashCode6 = (iHashCode5 + (mass4 != null ? mass4.hashCode() : 0)) * 31;
        Mass mass5 = this.cholesterol;
        int iHashCode7 = (iHashCode6 + (mass5 != null ? mass5.hashCode() : 0)) * 31;
        Mass mass6 = this.chromium;
        int iHashCode8 = (iHashCode7 + (mass6 != null ? mass6.hashCode() : 0)) * 31;
        Mass mass7 = this.copper;
        int iHashCode9 = (iHashCode8 + (mass7 != null ? mass7.hashCode() : 0)) * 31;
        Mass mass8 = this.dietaryFiber;
        int iHashCode10 = (iHashCode9 + (mass8 != null ? mass8.hashCode() : 0)) * 31;
        Mass mass9 = this.folate;
        int iHashCode11 = (iHashCode10 + (mass9 != null ? mass9.hashCode() : 0)) * 31;
        Mass mass10 = this.folicAcid;
        int iHashCode12 = (iHashCode11 + (mass10 != null ? mass10.hashCode() : 0)) * 31;
        Mass mass11 = this.iodine;
        int iHashCode13 = (iHashCode12 + (mass11 != null ? mass11.hashCode() : 0)) * 31;
        Mass mass12 = this.iron;
        int iHashCode14 = (iHashCode13 + (mass12 != null ? mass12.hashCode() : 0)) * 31;
        Mass mass13 = this.magnesium;
        int iHashCode15 = (iHashCode14 + (mass13 != null ? mass13.hashCode() : 0)) * 31;
        Mass mass14 = this.manganese;
        int iHashCode16 = (iHashCode15 + (mass14 != null ? mass14.hashCode() : 0)) * 31;
        Mass mass15 = this.molybdenum;
        int iHashCode17 = (iHashCode16 + (mass15 != null ? mass15.hashCode() : 0)) * 31;
        Mass mass16 = this.monounsaturatedFat;
        int iHashCode18 = (iHashCode17 + (mass16 != null ? mass16.hashCode() : 0)) * 31;
        Mass mass17 = this.niacin;
        int iHashCode19 = (iHashCode18 + (mass17 != null ? mass17.hashCode() : 0)) * 31;
        Mass mass18 = this.pantothenicAcid;
        int iHashCode20 = (iHashCode19 + (mass18 != null ? mass18.hashCode() : 0)) * 31;
        Mass mass19 = this.phosphorus;
        int iHashCode21 = (iHashCode20 + (mass19 != null ? mass19.hashCode() : 0)) * 31;
        Mass mass20 = this.polyunsaturatedFat;
        int iHashCode22 = (iHashCode21 + (mass20 != null ? mass20.hashCode() : 0)) * 31;
        Mass mass21 = this.potassium;
        int iHashCode23 = (iHashCode22 + (mass21 != null ? mass21.hashCode() : 0)) * 31;
        Mass mass22 = this.protein;
        int iHashCode24 = (iHashCode23 + (mass22 != null ? mass22.hashCode() : 0)) * 31;
        Mass mass23 = this.riboflavin;
        int iHashCode25 = (iHashCode24 + (mass23 != null ? mass23.hashCode() : 0)) * 31;
        Mass mass24 = this.saturatedFat;
        int iHashCode26 = (iHashCode25 + (mass24 != null ? mass24.hashCode() : 0)) * 31;
        Mass mass25 = this.selenium;
        int iHashCode27 = (iHashCode26 + (mass25 != null ? mass25.hashCode() : 0)) * 31;
        Mass mass26 = this.sodium;
        int iHashCode28 = (iHashCode27 + (mass26 != null ? mass26.hashCode() : 0)) * 31;
        Mass mass27 = this.sugar;
        int iHashCode29 = (iHashCode28 + (mass27 != null ? mass27.hashCode() : 0)) * 31;
        Mass mass28 = this.thiamin;
        int iHashCode30 = (iHashCode29 + (mass28 != null ? mass28.hashCode() : 0)) * 31;
        Mass mass29 = this.totalCarbohydrate;
        int iHashCode31 = (iHashCode30 + (mass29 != null ? mass29.hashCode() : 0)) * 31;
        Mass mass30 = this.totalFat;
        int iHashCode32 = (iHashCode31 + (mass30 != null ? mass30.hashCode() : 0)) * 31;
        Mass mass31 = this.transFat;
        int iHashCode33 = (iHashCode32 + (mass31 != null ? mass31.hashCode() : 0)) * 31;
        Mass mass32 = this.unsaturatedFat;
        int iHashCode34 = (iHashCode33 + (mass32 != null ? mass32.hashCode() : 0)) * 31;
        Mass mass33 = this.vitaminA;
        int iHashCode35 = (iHashCode34 + (mass33 != null ? mass33.hashCode() : 0)) * 31;
        Mass mass34 = this.vitaminB12;
        int iHashCode36 = (iHashCode35 + (mass34 != null ? mass34.hashCode() : 0)) * 31;
        Mass mass35 = this.vitaminB6;
        int iHashCode37 = (iHashCode36 + (mass35 != null ? mass35.hashCode() : 0)) * 31;
        Mass mass36 = this.vitaminC;
        int iHashCode38 = (iHashCode37 + (mass36 != null ? mass36.hashCode() : 0)) * 31;
        Mass mass37 = this.vitaminD;
        int iHashCode39 = (iHashCode38 + (mass37 != null ? mass37.hashCode() : 0)) * 31;
        Mass mass38 = this.vitaminE;
        int iHashCode40 = (iHashCode39 + (mass38 != null ? mass38.hashCode() : 0)) * 31;
        Mass mass39 = this.vitaminK;
        int iHashCode41 = (iHashCode40 + (mass39 != null ? mass39.hashCode() : 0)) * 31;
        Mass mass40 = this.zinc;
        int iHashCode42 = (iHashCode41 + (mass40 != null ? mass40.hashCode() : 0)) * 31;
        String str = this.name;
        int iHashCode43 = (((((iHashCode42 + (str != null ? str.hashCode() : 0)) * 31) + this.mealType) * 31) + getStartTime().hashCode()) * 31;
        ZoneOffset startZoneOffset = getStartZoneOffset();
        int iHashCode44 = (((iHashCode43 + (startZoneOffset != null ? startZoneOffset.hashCode() : 0)) * 31) + getEndTime().hashCode()) * 31;
        ZoneOffset endZoneOffset = getEndZoneOffset();
        return ((iHashCode44 + (endZoneOffset != null ? endZoneOffset.hashCode() : 0)) * 31) + getMetadata().hashCode();
    }

    @NotNull
    public String toString() {
        return "NutritionRecord(startTime=" + getStartTime() + ", startZoneOffset=" + getStartZoneOffset() + ", endTime=" + getEndTime() + ", endZoneOffset=" + getEndZoneOffset() + ", biotin=" + this.biotin + ", caffeine=" + this.caffeine + ", calcium=" + this.calcium + ", energy=" + this.energy + ", energyFromFat=" + this.energyFromFat + ", chloride=" + this.chloride + ", cholesterol=" + this.cholesterol + ", chromium=" + this.chromium + ", copper=" + this.copper + ", dietaryFiber=" + this.dietaryFiber + ", folate=" + this.folate + ", folicAcid=" + this.folicAcid + ", iodine=" + this.iodine + ", iron=" + this.iron + ", magnesium=" + this.magnesium + ", manganese=" + this.manganese + ", molybdenum=" + this.molybdenum + ", monounsaturatedFat=" + this.monounsaturatedFat + ", niacin=" + this.niacin + ", pantothenicAcid=" + this.pantothenicAcid + ", phosphorus=" + this.phosphorus + ", polyunsaturatedFat=" + this.polyunsaturatedFat + ", potassium=" + this.potassium + ", protein=" + this.protein + ", riboflavin=" + this.riboflavin + ", saturatedFat=" + this.saturatedFat + ", selenium=" + this.selenium + ", sodium=" + this.sodium + ", sugar=" + this.sugar + ", thiamin=" + this.thiamin + ", totalCarbohydrate=" + this.totalCarbohydrate + ", totalFat=" + this.totalFat + ", transFat=" + this.transFat + ", unsaturatedFat=" + this.unsaturatedFat + ", vitaminA=" + this.vitaminA + ", vitaminB12=" + this.vitaminB12 + ", vitaminB6=" + this.vitaminB6 + ", vitaminC=" + this.vitaminC + ", vitaminD=" + this.vitaminD + ", vitaminE=" + this.vitaminE + ", vitaminK=" + this.vitaminK + ", zinc=" + this.zinc + ", name=" + this.name + ", mealType=" + this.mealType + ", metadata=" + getMetadata() + ')';
    }

    public /* synthetic */ NutritionRecord(Instant instant, ZoneOffset zoneOffset, Instant instant2, ZoneOffset zoneOffset2, androidx.health.connect.client.records.metadata.Metadata metadata, Mass mass, Mass mass2, Mass mass3, Energy energy, Energy energy2, Mass mass4, Mass mass5, Mass mass6, Mass mass7, Mass mass8, Mass mass9, Mass mass10, Mass mass11, Mass mass12, Mass mass13, Mass mass14, Mass mass15, Mass mass16, Mass mass17, Mass mass18, Mass mass19, Mass mass20, Mass mass21, Mass mass22, Mass mass23, Mass mass24, Mass mass25, Mass mass26, Mass mass27, Mass mass28, Mass mass29, Mass mass30, Mass mass31, Mass mass32, Mass mass33, Mass mass34, Mass mass35, Mass mass36, Mass mass37, Mass mass38, Mass mass39, Mass mass40, String str, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(instant, zoneOffset, instant2, zoneOffset2, metadata, (i2 & 32) != 0 ? null : mass, (i2 & 64) != 0 ? null : mass2, (i2 & 128) != 0 ? null : mass3, (i2 & 256) != 0 ? null : energy, (i2 & 512) != 0 ? null : energy2, (i2 & EqConstants.CodeIndex.REALTIME_EQ_2) != 0 ? null : mass4, (i2 & EqConstants.CodeIndex.GAMING_MODE_EQ) != 0 ? null : mass5, (i2 & 4096) != 0 ? null : mass6, (i2 & 8192) != 0 ? null : mass7, (i2 & 16384) != 0 ? null : mass8, (i2 & 32768) != 0 ? null : mass9, (i2 & ArrayPool.STANDARD_BUFFER_SIZE_BYTES) != 0 ? null : mass10, (131072 & i2) != 0 ? null : mass11, (262144 & i2) != 0 ? null : mass12, (524288 & i2) != 0 ? null : mass13, (1048576 & i2) != 0 ? null : mass14, (2097152 & i2) != 0 ? null : mass15, (4194304 & i2) != 0 ? null : mass16, (8388608 & i2) != 0 ? null : mass17, (16777216 & i2) != 0 ? null : mass18, (33554432 & i2) != 0 ? null : mass19, (67108864 & i2) != 0 ? null : mass20, (134217728 & i2) != 0 ? null : mass21, (268435456 & i2) != 0 ? null : mass22, (536870912 & i2) != 0 ? null : mass23, (1073741824 & i2) != 0 ? null : mass24, (i2 & Target.SIZE_ORIGINAL) != 0 ? null : mass25, (i3 & 1) != 0 ? null : mass26, (i3 & 2) != 0 ? null : mass27, (i3 & 4) != 0 ? null : mass28, (i3 & 8) != 0 ? null : mass29, (i3 & 16) != 0 ? null : mass30, (i3 & 32) != 0 ? null : mass31, (i3 & 64) != 0 ? null : mass32, (i3 & 128) != 0 ? null : mass33, (i3 & 256) != 0 ? null : mass34, (i3 & 512) != 0 ? null : mass35, (i3 & EqConstants.CodeIndex.REALTIME_EQ_2) != 0 ? null : mass36, (i3 & EqConstants.CodeIndex.GAMING_MODE_EQ) != 0 ? null : mass37, (i3 & 4096) != 0 ? null : mass38, (i3 & 8192) != 0 ? null : mass39, (i3 & 16384) != 0 ? null : mass40, (i3 & 32768) != 0 ? null : str, (i3 & ArrayPool.STANDARD_BUFFER_SIZE_BYTES) != 0 ? 0 : i);
    }
}
