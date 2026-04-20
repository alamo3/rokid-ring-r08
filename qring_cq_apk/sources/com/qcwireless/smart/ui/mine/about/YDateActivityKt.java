package com.qcwireless.smart.ui.mine.about;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import com.qcwireless.smart.ui.config.activity.BadmintonActivity;
import com.qcwireless.smart.ui.config.activity.BalancedActivity;
import com.qcwireless.smart.ui.config.activity.CalorieAcActivity;
import com.qcwireless.smart.ui.config.activity.CarbohydratesActivity;
import com.qcwireless.smart.ui.config.activity.DancingAcActivity;
import com.qcwireless.smart.ui.config.activity.EnduranceActivity;
import com.qcwireless.smart.ui.config.activity.FitnessActivity;
import com.qcwireless.smart.ui.config.activity.FlexibilityActivity;
import com.qcwireless.smart.ui.config.activity.FruitsAcActivity;
import com.qcwireless.smart.ui.config.activity.HydrationActivity;
import com.qcwireless.smart.ui.config.activity.ImmuneActivity;
import com.qcwireless.smart.ui.config.activity.LeanMeatActivity;
import com.qcwireless.smart.ui.config.activity.LegumesActivity;
import com.qcwireless.smart.ui.config.activity.MeditationActivity;
import com.qcwireless.smart.ui.config.activity.MetabolismActivity;
import com.qcwireless.smart.ui.config.activity.MineralsActivity;
import com.qcwireless.smart.ui.config.activity.NutritionActivity;
import com.qcwireless.smart.ui.config.activity.NutsActivity;
import com.qcwireless.smart.ui.config.activity.PostureActivity;
import com.qcwireless.smart.ui.config.activity.ProteinActivity;
import com.qcwireless.smart.ui.config.activity.RecoveryActivity;
import com.qcwireless.smart.ui.config.activity.RestAcActivity;
import com.qcwireless.smart.ui.config.activity.RowingActivity;
import com.qcwireless.smart.ui.config.activity.SodiumActivity;
import com.qcwireless.smart.ui.config.activity.StaminaActivity;
import com.qcwireless.smart.ui.config.activity.StrengthActivity;
import com.qcwireless.smart.ui.config.activity.SurfingActivity;
import com.qcwireless.smart.ui.config.activity.VitaminsActivity;
import com.qcwireless.smart.ui.config.activity.WellnessActivity;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0002¨\u0006\u0005"}, d2 = {"openType", "", "Lcom/qcwireless/smart/ui/mine/about/YDateActivity;", "i", "", "app_QRingRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nYDateActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 YDateActivity.kt\ncom/qcwireless/smart/ui/mine/about/YDateActivityKt\n+ 2 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,113:1\n16#2,9:114\n25#2,2:124\n86#2,38:126\n27#2:164\n16#2,9:165\n25#2,2:175\n86#2,38:177\n27#2:215\n16#2,9:216\n25#2,2:226\n86#2,38:228\n27#2:266\n16#2,9:267\n25#2,2:277\n86#2,38:279\n27#2:317\n16#2,9:318\n25#2,2:328\n86#2,38:330\n27#2:368\n16#2,9:369\n25#2,2:379\n86#2,38:381\n27#2:419\n16#2,9:420\n25#2,2:430\n86#2,38:432\n27#2:470\n16#2,9:471\n25#2,2:481\n86#2,38:483\n27#2:521\n16#2,9:522\n25#2,2:532\n86#2,38:534\n27#2:572\n16#2,9:573\n25#2,2:583\n86#2,38:585\n27#2:623\n16#2,9:624\n25#2,2:634\n86#2,38:636\n27#2:674\n16#2,9:675\n25#2,2:685\n86#2,38:687\n27#2:725\n16#2,9:726\n25#2,2:736\n86#2,38:738\n27#2:776\n16#2,9:777\n25#2,2:787\n86#2,38:789\n27#2:827\n16#2,9:828\n25#2,2:838\n86#2,38:840\n27#2:878\n16#2,9:879\n25#2,2:889\n86#2,38:891\n27#2:929\n16#2,9:930\n25#2,2:940\n86#2,38:942\n27#2:980\n16#2,9:981\n25#2,2:991\n86#2,38:993\n27#2:1031\n16#2,9:1032\n25#2,2:1042\n86#2,38:1044\n27#2:1082\n16#2,9:1083\n25#2,2:1093\n86#2,38:1095\n27#2:1133\n16#2,9:1134\n25#2,2:1144\n86#2,38:1146\n27#2:1184\n16#2,9:1185\n25#2,2:1195\n86#2,38:1197\n27#2:1235\n16#2,9:1236\n25#2,2:1246\n86#2,38:1248\n27#2:1286\n16#2,9:1287\n25#2,2:1297\n86#2,38:1299\n27#2:1337\n16#2,9:1338\n25#2,2:1348\n86#2,38:1350\n27#2:1388\n16#2,9:1389\n25#2,2:1399\n86#2,38:1401\n27#2:1439\n16#2,9:1440\n25#2,2:1450\n86#2,38:1452\n27#2:1490\n16#2,9:1491\n25#2,2:1501\n86#2,38:1503\n27#2:1541\n16#2,9:1542\n25#2,2:1552\n86#2,38:1554\n27#2:1592\n1#3:123\n1#3:174\n1#3:225\n1#3:276\n1#3:327\n1#3:378\n1#3:429\n1#3:480\n1#3:531\n1#3:582\n1#3:633\n1#3:684\n1#3:735\n1#3:786\n1#3:837\n1#3:888\n1#3:939\n1#3:990\n1#3:1041\n1#3:1092\n1#3:1143\n1#3:1194\n1#3:1245\n1#3:1296\n1#3:1347\n1#3:1398\n1#3:1449\n1#3:1500\n1#3:1551\n*S KotlinDebug\n*F\n+ 1 YDateActivity.kt\ncom/qcwireless/smart/ui/mine/about/YDateActivityKt\n*L\n82#1:114,9\n82#1:124,2\n82#1:126,38\n82#1:164\n83#1:165,9\n83#1:175,2\n83#1:177,38\n83#1:215\n84#1:216,9\n84#1:226,2\n84#1:228,38\n84#1:266\n85#1:267,9\n85#1:277,2\n85#1:279,38\n85#1:317\n86#1:318,9\n86#1:328,2\n86#1:330,38\n86#1:368\n87#1:369,9\n87#1:379,2\n87#1:381,38\n87#1:419\n88#1:420,9\n88#1:430,2\n88#1:432,38\n88#1:470\n89#1:471,9\n89#1:481,2\n89#1:483,38\n89#1:521\n90#1:522,9\n90#1:532,2\n90#1:534,38\n90#1:572\n91#1:573,9\n91#1:583,2\n91#1:585,38\n91#1:623\n92#1:624,9\n92#1:634,2\n92#1:636,38\n92#1:674\n93#1:675,9\n93#1:685,2\n93#1:687,38\n93#1:725\n94#1:726,9\n94#1:736,2\n94#1:738,38\n94#1:776\n95#1:777,9\n95#1:787,2\n95#1:789,38\n95#1:827\n96#1:828,9\n96#1:838,2\n96#1:840,38\n96#1:878\n97#1:879,9\n97#1:889,2\n97#1:891,38\n97#1:929\n98#1:930,9\n98#1:940,2\n98#1:942,38\n98#1:980\n99#1:981,9\n99#1:991,2\n99#1:993,38\n99#1:1031\n100#1:1032,9\n100#1:1042,2\n100#1:1044,38\n100#1:1082\n101#1:1083,9\n101#1:1093,2\n101#1:1095,38\n101#1:1133\n102#1:1134,9\n102#1:1144,2\n102#1:1146,38\n102#1:1184\n103#1:1185,9\n103#1:1195,2\n103#1:1197,38\n103#1:1235\n104#1:1236,9\n104#1:1246,2\n104#1:1248,38\n104#1:1286\n105#1:1287,9\n105#1:1297,2\n105#1:1299,38\n105#1:1337\n106#1:1338,9\n106#1:1348,2\n106#1:1350,38\n106#1:1388\n107#1:1389,9\n107#1:1399,2\n107#1:1401,38\n107#1:1439\n108#1:1440,9\n108#1:1450,2\n108#1:1452,38\n108#1:1490\n109#1:1491,9\n109#1:1501,2\n109#1:1503,38\n109#1:1541\n110#1:1542,9\n110#1:1552,2\n110#1:1554,38\n110#1:1592\n82#1:123\n83#1:174\n84#1:225\n85#1:276\n86#1:327\n87#1:378\n88#1:429\n89#1:480\n90#1:531\n91#1:582\n92#1:633\n93#1:684\n94#1:735\n95#1:786\n96#1:837\n97#1:888\n98#1:939\n99#1:990\n100#1:1041\n101#1:1092\n102#1:1143\n103#1:1194\n104#1:1245\n105#1:1296\n106#1:1347\n107#1:1398\n108#1:1449\n109#1:1500\n110#1:1551\n*E\n"})
public final class YDateActivityKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(Unknown Source)
    	at java.base/java.util.ArrayList$Itr.next(Unknown Source)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:117)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
     */
    public static final void openType(YDateActivity yDateActivity, int i) {
        if (i == 33) {
            ArrayList<Pair> arrayList = new ArrayList();
            Intent intent = new Intent(yDateActivity, (Class<?>) VitaminsActivity.class);
            for (Pair pair : arrayList) {
                if (pair != null) {
                    String str = (String) pair.getFirst();
                    Object second = pair.getSecond();
                    if (second instanceof Integer) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).intValue()), "putExtra(...)");
                    } else if (second instanceof Byte) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).byteValue()), "putExtra(...)");
                    } else if (second instanceof Character) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Character) second).charValue()), "putExtra(...)");
                    } else if (second instanceof Short) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).shortValue()), "putExtra(...)");
                    } else if (second instanceof Boolean) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Boolean) second).booleanValue()), "putExtra(...)");
                    } else if (second instanceof Long) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).longValue()), "putExtra(...)");
                    } else if (second instanceof Float) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).floatValue()), "putExtra(...)");
                    } else if (second instanceof Double) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).doubleValue()), "putExtra(...)");
                    } else if (second instanceof String) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (String) second), "putExtra(...)");
                    } else if (second instanceof CharSequence) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (CharSequence) second), "putExtra(...)");
                    } else if (second instanceof Parcelable) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Parcelable) second), "putExtra(...)");
                    } else if (second instanceof Object[]) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Serializable) second), "putExtra(...)");
                    } else if (second instanceof ArrayList) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Serializable) second), "putExtra(...)");
                    } else if (second instanceof Serializable) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Serializable) second), "putExtra(...)");
                    } else if (second instanceof boolean[]) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (boolean[]) second), "putExtra(...)");
                    } else if (second instanceof byte[]) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (byte[]) second), "putExtra(...)");
                    } else if (second instanceof short[]) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (short[]) second), "putExtra(...)");
                    } else if (second instanceof char[]) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (char[]) second), "putExtra(...)");
                    } else if (second instanceof int[]) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (int[]) second), "putExtra(...)");
                    } else if (second instanceof long[]) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (long[]) second), "putExtra(...)");
                    } else if (second instanceof float[]) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (float[]) second), "putExtra(...)");
                    } else if (second instanceof double[]) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (double[]) second), "putExtra(...)");
                    } else if (second instanceof Bundle) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Bundle) second), "putExtra(...)");
                    } else if (second instanceof Intent) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Parcelable) second), "putExtra(...)");
                    } else {
                        Unit unit = Unit.a;
                    }
                }
            }
            Unit unit2 = Unit.a;
            yDateActivity.startActivity(intent);
        }
        if (i == 34) {
            ArrayList<Pair> arrayList2 = new ArrayList();
            Intent intent2 = new Intent(yDateActivity, (Class<?>) WellnessActivity.class);
            for (Pair pair2 : arrayList2) {
                if (pair2 != null) {
                    String str2 = (String) pair2.getFirst();
                    Object second2 = pair2.getSecond();
                    if (second2 instanceof Integer) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).intValue()), "putExtra(...)");
                    } else if (second2 instanceof Byte) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).byteValue()), "putExtra(...)");
                    } else if (second2 instanceof Character) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Character) second2).charValue()), "putExtra(...)");
                    } else if (second2 instanceof Short) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).shortValue()), "putExtra(...)");
                    } else if (second2 instanceof Boolean) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Boolean) second2).booleanValue()), "putExtra(...)");
                    } else if (second2 instanceof Long) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).longValue()), "putExtra(...)");
                    } else if (second2 instanceof Float) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).floatValue()), "putExtra(...)");
                    } else if (second2 instanceof Double) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).doubleValue()), "putExtra(...)");
                    } else if (second2 instanceof String) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (String) second2), "putExtra(...)");
                    } else if (second2 instanceof CharSequence) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (CharSequence) second2), "putExtra(...)");
                    } else if (second2 instanceof Parcelable) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Parcelable) second2), "putExtra(...)");
                    } else if (second2 instanceof Object[]) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Serializable) second2), "putExtra(...)");
                    } else if (second2 instanceof ArrayList) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Serializable) second2), "putExtra(...)");
                    } else if (second2 instanceof Serializable) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Serializable) second2), "putExtra(...)");
                    } else if (second2 instanceof boolean[]) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (boolean[]) second2), "putExtra(...)");
                    } else if (second2 instanceof byte[]) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (byte[]) second2), "putExtra(...)");
                    } else if (second2 instanceof short[]) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (short[]) second2), "putExtra(...)");
                    } else if (second2 instanceof char[]) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (char[]) second2), "putExtra(...)");
                    } else if (second2 instanceof int[]) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (int[]) second2), "putExtra(...)");
                    } else if (second2 instanceof long[]) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (long[]) second2), "putExtra(...)");
                    } else if (second2 instanceof float[]) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (float[]) second2), "putExtra(...)");
                    } else if (second2 instanceof double[]) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (double[]) second2), "putExtra(...)");
                    } else if (second2 instanceof Bundle) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Bundle) second2), "putExtra(...)");
                    } else if (second2 instanceof Intent) {
                        Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Parcelable) second2), "putExtra(...)");
                    } else {
                        Unit unit3 = Unit.a;
                    }
                }
            }
            Unit unit4 = Unit.a;
            yDateActivity.startActivity(intent2);
            return;
        }
        if (i == 44) {
            ArrayList<Pair> arrayList3 = new ArrayList();
            Intent intent3 = new Intent(yDateActivity, (Class<?>) SurfingActivity.class);
            for (Pair pair3 : arrayList3) {
                if (pair3 != null) {
                    String str3 = (String) pair3.getFirst();
                    Object second3 = pair3.getSecond();
                    if (second3 instanceof Integer) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, ((Number) second3).intValue()), "putExtra(...)");
                    } else if (second3 instanceof Byte) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, ((Number) second3).byteValue()), "putExtra(...)");
                    } else if (second3 instanceof Character) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, ((Character) second3).charValue()), "putExtra(...)");
                    } else if (second3 instanceof Short) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, ((Number) second3).shortValue()), "putExtra(...)");
                    } else if (second3 instanceof Boolean) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, ((Boolean) second3).booleanValue()), "putExtra(...)");
                    } else if (second3 instanceof Long) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, ((Number) second3).longValue()), "putExtra(...)");
                    } else if (second3 instanceof Float) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, ((Number) second3).floatValue()), "putExtra(...)");
                    } else if (second3 instanceof Double) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, ((Number) second3).doubleValue()), "putExtra(...)");
                    } else if (second3 instanceof String) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, (String) second3), "putExtra(...)");
                    } else if (second3 instanceof CharSequence) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, (CharSequence) second3), "putExtra(...)");
                    } else if (second3 instanceof Parcelable) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, (Parcelable) second3), "putExtra(...)");
                    } else if (second3 instanceof Object[]) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, (Serializable) second3), "putExtra(...)");
                    } else if (second3 instanceof ArrayList) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, (Serializable) second3), "putExtra(...)");
                    } else if (second3 instanceof Serializable) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, (Serializable) second3), "putExtra(...)");
                    } else if (second3 instanceof boolean[]) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, (boolean[]) second3), "putExtra(...)");
                    } else if (second3 instanceof byte[]) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, (byte[]) second3), "putExtra(...)");
                    } else if (second3 instanceof short[]) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, (short[]) second3), "putExtra(...)");
                    } else if (second3 instanceof char[]) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, (char[]) second3), "putExtra(...)");
                    } else if (second3 instanceof int[]) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, (int[]) second3), "putExtra(...)");
                    } else if (second3 instanceof long[]) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, (long[]) second3), "putExtra(...)");
                    } else if (second3 instanceof float[]) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, (float[]) second3), "putExtra(...)");
                    } else if (second3 instanceof double[]) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, (double[]) second3), "putExtra(...)");
                    } else if (second3 instanceof Bundle) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, (Bundle) second3), "putExtra(...)");
                    } else if (second3 instanceof Intent) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, (Parcelable) second3), "putExtra(...)");
                    } else {
                        Unit unit5 = Unit.a;
                    }
                }
            }
            Unit unit6 = Unit.a;
            yDateActivity.startActivity(intent3);
            return;
        }
        if (i == 98) {
            ArrayList<Pair> arrayList4 = new ArrayList();
            Intent intent4 = new Intent(yDateActivity, (Class<?>) StrengthActivity.class);
            for (Pair pair4 : arrayList4) {
                if (pair4 != null) {
                    String str4 = (String) pair4.getFirst();
                    Object second4 = pair4.getSecond();
                    if (second4 instanceof Integer) {
                        Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str4, ((Number) second4).intValue()), "putExtra(...)");
                    } else if (second4 instanceof Byte) {
                        Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str4, ((Number) second4).byteValue()), "putExtra(...)");
                    } else if (second4 instanceof Character) {
                        Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str4, ((Character) second4).charValue()), "putExtra(...)");
                    } else if (second4 instanceof Short) {
                        Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str4, ((Number) second4).shortValue()), "putExtra(...)");
                    } else if (second4 instanceof Boolean) {
                        Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str4, ((Boolean) second4).booleanValue()), "putExtra(...)");
                    } else if (second4 instanceof Long) {
                        Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str4, ((Number) second4).longValue()), "putExtra(...)");
                    } else if (second4 instanceof Float) {
                        Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str4, ((Number) second4).floatValue()), "putExtra(...)");
                    } else if (second4 instanceof Double) {
                        Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str4, ((Number) second4).doubleValue()), "putExtra(...)");
                    } else if (second4 instanceof String) {
                        Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str4, (String) second4), "putExtra(...)");
                    } else if (second4 instanceof CharSequence) {
                        Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str4, (CharSequence) second4), "putExtra(...)");
                    } else if (second4 instanceof Parcelable) {
                        Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str4, (Parcelable) second4), "putExtra(...)");
                    } else if (second4 instanceof Object[]) {
                        Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str4, (Serializable) second4), "putExtra(...)");
                    } else if (second4 instanceof ArrayList) {
                        Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str4, (Serializable) second4), "putExtra(...)");
                    } else if (second4 instanceof Serializable) {
                        Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str4, (Serializable) second4), "putExtra(...)");
                    } else if (second4 instanceof boolean[]) {
                        Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str4, (boolean[]) second4), "putExtra(...)");
                    } else if (second4 instanceof byte[]) {
                        Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str4, (byte[]) second4), "putExtra(...)");
                    } else if (second4 instanceof short[]) {
                        Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str4, (short[]) second4), "putExtra(...)");
                    } else if (second4 instanceof char[]) {
                        Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str4, (char[]) second4), "putExtra(...)");
                    } else if (second4 instanceof int[]) {
                        Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str4, (int[]) second4), "putExtra(...)");
                    } else if (second4 instanceof long[]) {
                        Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str4, (long[]) second4), "putExtra(...)");
                    } else if (second4 instanceof float[]) {
                        Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str4, (float[]) second4), "putExtra(...)");
                    } else if (second4 instanceof double[]) {
                        Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str4, (double[]) second4), "putExtra(...)");
                    } else if (second4 instanceof Bundle) {
                        Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str4, (Bundle) second4), "putExtra(...)");
                    } else if (second4 instanceof Intent) {
                        Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str4, (Parcelable) second4), "putExtra(...)");
                    } else {
                        Unit unit7 = Unit.a;
                    }
                }
            }
            Unit unit8 = Unit.a;
            yDateActivity.startActivity(intent4);
            return;
        }
        if (i == 99) {
            ArrayList<Pair> arrayList5 = new ArrayList();
            Intent intent5 = new Intent(yDateActivity, (Class<?>) StaminaActivity.class);
            for (Pair pair5 : arrayList5) {
                if (pair5 != null) {
                    String str5 = (String) pair5.getFirst();
                    Object second5 = pair5.getSecond();
                    if (second5 instanceof Integer) {
                        Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str5, ((Number) second5).intValue()), "putExtra(...)");
                    } else if (second5 instanceof Byte) {
                        Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str5, ((Number) second5).byteValue()), "putExtra(...)");
                    } else if (second5 instanceof Character) {
                        Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str5, ((Character) second5).charValue()), "putExtra(...)");
                    } else if (second5 instanceof Short) {
                        Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str5, ((Number) second5).shortValue()), "putExtra(...)");
                    } else if (second5 instanceof Boolean) {
                        Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str5, ((Boolean) second5).booleanValue()), "putExtra(...)");
                    } else if (second5 instanceof Long) {
                        Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str5, ((Number) second5).longValue()), "putExtra(...)");
                    } else if (second5 instanceof Float) {
                        Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str5, ((Number) second5).floatValue()), "putExtra(...)");
                    } else if (second5 instanceof Double) {
                        Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str5, ((Number) second5).doubleValue()), "putExtra(...)");
                    } else if (second5 instanceof String) {
                        Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str5, (String) second5), "putExtra(...)");
                    } else if (second5 instanceof CharSequence) {
                        Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str5, (CharSequence) second5), "putExtra(...)");
                    } else if (second5 instanceof Parcelable) {
                        Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str5, (Parcelable) second5), "putExtra(...)");
                    } else if (second5 instanceof Object[]) {
                        Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str5, (Serializable) second5), "putExtra(...)");
                    } else if (second5 instanceof ArrayList) {
                        Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str5, (Serializable) second5), "putExtra(...)");
                    } else if (second5 instanceof Serializable) {
                        Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str5, (Serializable) second5), "putExtra(...)");
                    } else if (second5 instanceof boolean[]) {
                        Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str5, (boolean[]) second5), "putExtra(...)");
                    } else if (second5 instanceof byte[]) {
                        Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str5, (byte[]) second5), "putExtra(...)");
                    } else if (second5 instanceof short[]) {
                        Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str5, (short[]) second5), "putExtra(...)");
                    } else if (second5 instanceof char[]) {
                        Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str5, (char[]) second5), "putExtra(...)");
                    } else if (second5 instanceof int[]) {
                        Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str5, (int[]) second5), "putExtra(...)");
                    } else if (second5 instanceof long[]) {
                        Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str5, (long[]) second5), "putExtra(...)");
                    } else if (second5 instanceof float[]) {
                        Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str5, (float[]) second5), "putExtra(...)");
                    } else if (second5 instanceof double[]) {
                        Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str5, (double[]) second5), "putExtra(...)");
                    } else if (second5 instanceof Bundle) {
                        Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str5, (Bundle) second5), "putExtra(...)");
                    } else if (second5 instanceof Intent) {
                        Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str5, (Parcelable) second5), "putExtra(...)");
                    } else {
                        Unit unit9 = Unit.a;
                    }
                }
            }
            Unit unit10 = Unit.a;
            yDateActivity.startActivity(intent5);
            return;
        }
        switch (i) {
            case 0:
                ArrayList<Pair> arrayList6 = new ArrayList();
                Intent intent6 = new Intent(yDateActivity, (Class<?>) BadmintonActivity.class);
                for (Pair pair6 : arrayList6) {
                    if (pair6 != null) {
                        String str6 = (String) pair6.getFirst();
                        Object second6 = pair6.getSecond();
                        if (second6 instanceof Integer) {
                            Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str6, ((Number) second6).intValue()), "putExtra(...)");
                        } else if (second6 instanceof Byte) {
                            Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str6, ((Number) second6).byteValue()), "putExtra(...)");
                        } else if (second6 instanceof Character) {
                            Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str6, ((Character) second6).charValue()), "putExtra(...)");
                        } else if (second6 instanceof Short) {
                            Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str6, ((Number) second6).shortValue()), "putExtra(...)");
                        } else if (second6 instanceof Boolean) {
                            Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str6, ((Boolean) second6).booleanValue()), "putExtra(...)");
                        } else if (second6 instanceof Long) {
                            Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str6, ((Number) second6).longValue()), "putExtra(...)");
                        } else if (second6 instanceof Float) {
                            Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str6, ((Number) second6).floatValue()), "putExtra(...)");
                        } else if (second6 instanceof Double) {
                            Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str6, ((Number) second6).doubleValue()), "putExtra(...)");
                        } else if (second6 instanceof String) {
                            Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str6, (String) second6), "putExtra(...)");
                        } else if (second6 instanceof CharSequence) {
                            Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str6, (CharSequence) second6), "putExtra(...)");
                        } else if (second6 instanceof Parcelable) {
                            Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str6, (Parcelable) second6), "putExtra(...)");
                        } else if (second6 instanceof Object[]) {
                            Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str6, (Serializable) second6), "putExtra(...)");
                        } else if (second6 instanceof ArrayList) {
                            Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str6, (Serializable) second6), "putExtra(...)");
                        } else if (second6 instanceof Serializable) {
                            Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str6, (Serializable) second6), "putExtra(...)");
                        } else if (second6 instanceof boolean[]) {
                            Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str6, (boolean[]) second6), "putExtra(...)");
                        } else if (second6 instanceof byte[]) {
                            Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str6, (byte[]) second6), "putExtra(...)");
                        } else if (second6 instanceof short[]) {
                            Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str6, (short[]) second6), "putExtra(...)");
                        } else if (second6 instanceof char[]) {
                            Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str6, (char[]) second6), "putExtra(...)");
                        } else if (second6 instanceof int[]) {
                            Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str6, (int[]) second6), "putExtra(...)");
                        } else if (second6 instanceof long[]) {
                            Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str6, (long[]) second6), "putExtra(...)");
                        } else if (second6 instanceof float[]) {
                            Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str6, (float[]) second6), "putExtra(...)");
                        } else if (second6 instanceof double[]) {
                            Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str6, (double[]) second6), "putExtra(...)");
                        } else if (second6 instanceof Bundle) {
                            Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str6, (Bundle) second6), "putExtra(...)");
                        } else if (second6 instanceof Intent) {
                            Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str6, (Parcelable) second6), "putExtra(...)");
                        } else {
                            Unit unit11 = Unit.a;
                        }
                    }
                }
                Unit unit12 = Unit.a;
                yDateActivity.startActivity(intent6);
                break;
            case 1:
                ArrayList<Pair> arrayList7 = new ArrayList();
                Intent intent7 = new Intent(yDateActivity, (Class<?>) BalancedActivity.class);
                for (Pair pair7 : arrayList7) {
                    if (pair7 != null) {
                        String str7 = (String) pair7.getFirst();
                        Object second7 = pair7.getSecond();
                        if (second7 instanceof Integer) {
                            Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str7, ((Number) second7).intValue()), "putExtra(...)");
                        } else if (second7 instanceof Byte) {
                            Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str7, ((Number) second7).byteValue()), "putExtra(...)");
                        } else if (second7 instanceof Character) {
                            Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str7, ((Character) second7).charValue()), "putExtra(...)");
                        } else if (second7 instanceof Short) {
                            Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str7, ((Number) second7).shortValue()), "putExtra(...)");
                        } else if (second7 instanceof Boolean) {
                            Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str7, ((Boolean) second7).booleanValue()), "putExtra(...)");
                        } else if (second7 instanceof Long) {
                            Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str7, ((Number) second7).longValue()), "putExtra(...)");
                        } else if (second7 instanceof Float) {
                            Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str7, ((Number) second7).floatValue()), "putExtra(...)");
                        } else if (second7 instanceof Double) {
                            Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str7, ((Number) second7).doubleValue()), "putExtra(...)");
                        } else if (second7 instanceof String) {
                            Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str7, (String) second7), "putExtra(...)");
                        } else if (second7 instanceof CharSequence) {
                            Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str7, (CharSequence) second7), "putExtra(...)");
                        } else if (second7 instanceof Parcelable) {
                            Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str7, (Parcelable) second7), "putExtra(...)");
                        } else if (second7 instanceof Object[]) {
                            Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str7, (Serializable) second7), "putExtra(...)");
                        } else if (second7 instanceof ArrayList) {
                            Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str7, (Serializable) second7), "putExtra(...)");
                        } else if (second7 instanceof Serializable) {
                            Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str7, (Serializable) second7), "putExtra(...)");
                        } else if (second7 instanceof boolean[]) {
                            Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str7, (boolean[]) second7), "putExtra(...)");
                        } else if (second7 instanceof byte[]) {
                            Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str7, (byte[]) second7), "putExtra(...)");
                        } else if (second7 instanceof short[]) {
                            Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str7, (short[]) second7), "putExtra(...)");
                        } else if (second7 instanceof char[]) {
                            Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str7, (char[]) second7), "putExtra(...)");
                        } else if (second7 instanceof int[]) {
                            Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str7, (int[]) second7), "putExtra(...)");
                        } else if (second7 instanceof long[]) {
                            Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str7, (long[]) second7), "putExtra(...)");
                        } else if (second7 instanceof float[]) {
                            Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str7, (float[]) second7), "putExtra(...)");
                        } else if (second7 instanceof double[]) {
                            Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str7, (double[]) second7), "putExtra(...)");
                        } else if (second7 instanceof Bundle) {
                            Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str7, (Bundle) second7), "putExtra(...)");
                        } else if (second7 instanceof Intent) {
                            Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str7, (Parcelable) second7), "putExtra(...)");
                        } else {
                            Unit unit13 = Unit.a;
                        }
                    }
                }
                Unit unit14 = Unit.a;
                yDateActivity.startActivity(intent7);
                break;
            case 2:
                ArrayList<Pair> arrayList8 = new ArrayList();
                Intent intent8 = new Intent(yDateActivity, (Class<?>) CalorieAcActivity.class);
                for (Pair pair8 : arrayList8) {
                    if (pair8 != null) {
                        String str8 = (String) pair8.getFirst();
                        Object second8 = pair8.getSecond();
                        if (second8 instanceof Integer) {
                            Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str8, ((Number) second8).intValue()), "putExtra(...)");
                        } else if (second8 instanceof Byte) {
                            Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str8, ((Number) second8).byteValue()), "putExtra(...)");
                        } else if (second8 instanceof Character) {
                            Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str8, ((Character) second8).charValue()), "putExtra(...)");
                        } else if (second8 instanceof Short) {
                            Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str8, ((Number) second8).shortValue()), "putExtra(...)");
                        } else if (second8 instanceof Boolean) {
                            Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str8, ((Boolean) second8).booleanValue()), "putExtra(...)");
                        } else if (second8 instanceof Long) {
                            Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str8, ((Number) second8).longValue()), "putExtra(...)");
                        } else if (second8 instanceof Float) {
                            Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str8, ((Number) second8).floatValue()), "putExtra(...)");
                        } else if (second8 instanceof Double) {
                            Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str8, ((Number) second8).doubleValue()), "putExtra(...)");
                        } else if (second8 instanceof String) {
                            Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str8, (String) second8), "putExtra(...)");
                        } else if (second8 instanceof CharSequence) {
                            Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str8, (CharSequence) second8), "putExtra(...)");
                        } else if (second8 instanceof Parcelable) {
                            Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str8, (Parcelable) second8), "putExtra(...)");
                        } else if (second8 instanceof Object[]) {
                            Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str8, (Serializable) second8), "putExtra(...)");
                        } else if (second8 instanceof ArrayList) {
                            Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str8, (Serializable) second8), "putExtra(...)");
                        } else if (second8 instanceof Serializable) {
                            Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str8, (Serializable) second8), "putExtra(...)");
                        } else if (second8 instanceof boolean[]) {
                            Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str8, (boolean[]) second8), "putExtra(...)");
                        } else if (second8 instanceof byte[]) {
                            Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str8, (byte[]) second8), "putExtra(...)");
                        } else if (second8 instanceof short[]) {
                            Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str8, (short[]) second8), "putExtra(...)");
                        } else if (second8 instanceof char[]) {
                            Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str8, (char[]) second8), "putExtra(...)");
                        } else if (second8 instanceof int[]) {
                            Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str8, (int[]) second8), "putExtra(...)");
                        } else if (second8 instanceof long[]) {
                            Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str8, (long[]) second8), "putExtra(...)");
                        } else if (second8 instanceof float[]) {
                            Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str8, (float[]) second8), "putExtra(...)");
                        } else if (second8 instanceof double[]) {
                            Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str8, (double[]) second8), "putExtra(...)");
                        } else if (second8 instanceof Bundle) {
                            Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str8, (Bundle) second8), "putExtra(...)");
                        } else if (second8 instanceof Intent) {
                            Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str8, (Parcelable) second8), "putExtra(...)");
                        } else {
                            Unit unit15 = Unit.a;
                        }
                    }
                }
                Unit unit16 = Unit.a;
                yDateActivity.startActivity(intent8);
                break;
            case 3:
                ArrayList<Pair> arrayList9 = new ArrayList();
                Intent intent9 = new Intent(yDateActivity, (Class<?>) CarbohydratesActivity.class);
                for (Pair pair9 : arrayList9) {
                    if (pair9 != null) {
                        String str9 = (String) pair9.getFirst();
                        Object second9 = pair9.getSecond();
                        if (second9 instanceof Integer) {
                            Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str9, ((Number) second9).intValue()), "putExtra(...)");
                        } else if (second9 instanceof Byte) {
                            Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str9, ((Number) second9).byteValue()), "putExtra(...)");
                        } else if (second9 instanceof Character) {
                            Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str9, ((Character) second9).charValue()), "putExtra(...)");
                        } else if (second9 instanceof Short) {
                            Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str9, ((Number) second9).shortValue()), "putExtra(...)");
                        } else if (second9 instanceof Boolean) {
                            Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str9, ((Boolean) second9).booleanValue()), "putExtra(...)");
                        } else if (second9 instanceof Long) {
                            Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str9, ((Number) second9).longValue()), "putExtra(...)");
                        } else if (second9 instanceof Float) {
                            Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str9, ((Number) second9).floatValue()), "putExtra(...)");
                        } else if (second9 instanceof Double) {
                            Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str9, ((Number) second9).doubleValue()), "putExtra(...)");
                        } else if (second9 instanceof String) {
                            Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str9, (String) second9), "putExtra(...)");
                        } else if (second9 instanceof CharSequence) {
                            Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str9, (CharSequence) second9), "putExtra(...)");
                        } else if (second9 instanceof Parcelable) {
                            Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str9, (Parcelable) second9), "putExtra(...)");
                        } else if (second9 instanceof Object[]) {
                            Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str9, (Serializable) second9), "putExtra(...)");
                        } else if (second9 instanceof ArrayList) {
                            Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str9, (Serializable) second9), "putExtra(...)");
                        } else if (second9 instanceof Serializable) {
                            Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str9, (Serializable) second9), "putExtra(...)");
                        } else if (second9 instanceof boolean[]) {
                            Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str9, (boolean[]) second9), "putExtra(...)");
                        } else if (second9 instanceof byte[]) {
                            Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str9, (byte[]) second9), "putExtra(...)");
                        } else if (second9 instanceof short[]) {
                            Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str9, (short[]) second9), "putExtra(...)");
                        } else if (second9 instanceof char[]) {
                            Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str9, (char[]) second9), "putExtra(...)");
                        } else if (second9 instanceof int[]) {
                            Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str9, (int[]) second9), "putExtra(...)");
                        } else if (second9 instanceof long[]) {
                            Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str9, (long[]) second9), "putExtra(...)");
                        } else if (second9 instanceof float[]) {
                            Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str9, (float[]) second9), "putExtra(...)");
                        } else if (second9 instanceof double[]) {
                            Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str9, (double[]) second9), "putExtra(...)");
                        } else if (second9 instanceof Bundle) {
                            Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str9, (Bundle) second9), "putExtra(...)");
                        } else if (second9 instanceof Intent) {
                            Intrinsics.checkNotNullExpressionValue(intent9.putExtra(str9, (Parcelable) second9), "putExtra(...)");
                        } else {
                            Unit unit17 = Unit.a;
                        }
                    }
                }
                Unit unit18 = Unit.a;
                yDateActivity.startActivity(intent9);
                break;
            case 4:
                ArrayList<Pair> arrayList10 = new ArrayList();
                Intent intent10 = new Intent(yDateActivity, (Class<?>) DancingAcActivity.class);
                for (Pair pair10 : arrayList10) {
                    if (pair10 != null) {
                        String str10 = (String) pair10.getFirst();
                        Object second10 = pair10.getSecond();
                        if (second10 instanceof Integer) {
                            Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str10, ((Number) second10).intValue()), "putExtra(...)");
                        } else if (second10 instanceof Byte) {
                            Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str10, ((Number) second10).byteValue()), "putExtra(...)");
                        } else if (second10 instanceof Character) {
                            Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str10, ((Character) second10).charValue()), "putExtra(...)");
                        } else if (second10 instanceof Short) {
                            Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str10, ((Number) second10).shortValue()), "putExtra(...)");
                        } else if (second10 instanceof Boolean) {
                            Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str10, ((Boolean) second10).booleanValue()), "putExtra(...)");
                        } else if (second10 instanceof Long) {
                            Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str10, ((Number) second10).longValue()), "putExtra(...)");
                        } else if (second10 instanceof Float) {
                            Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str10, ((Number) second10).floatValue()), "putExtra(...)");
                        } else if (second10 instanceof Double) {
                            Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str10, ((Number) second10).doubleValue()), "putExtra(...)");
                        } else if (second10 instanceof String) {
                            Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str10, (String) second10), "putExtra(...)");
                        } else if (second10 instanceof CharSequence) {
                            Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str10, (CharSequence) second10), "putExtra(...)");
                        } else if (second10 instanceof Parcelable) {
                            Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str10, (Parcelable) second10), "putExtra(...)");
                        } else if (second10 instanceof Object[]) {
                            Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str10, (Serializable) second10), "putExtra(...)");
                        } else if (second10 instanceof ArrayList) {
                            Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str10, (Serializable) second10), "putExtra(...)");
                        } else if (second10 instanceof Serializable) {
                            Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str10, (Serializable) second10), "putExtra(...)");
                        } else if (second10 instanceof boolean[]) {
                            Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str10, (boolean[]) second10), "putExtra(...)");
                        } else if (second10 instanceof byte[]) {
                            Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str10, (byte[]) second10), "putExtra(...)");
                        } else if (second10 instanceof short[]) {
                            Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str10, (short[]) second10), "putExtra(...)");
                        } else if (second10 instanceof char[]) {
                            Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str10, (char[]) second10), "putExtra(...)");
                        } else if (second10 instanceof int[]) {
                            Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str10, (int[]) second10), "putExtra(...)");
                        } else if (second10 instanceof long[]) {
                            Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str10, (long[]) second10), "putExtra(...)");
                        } else if (second10 instanceof float[]) {
                            Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str10, (float[]) second10), "putExtra(...)");
                        } else if (second10 instanceof double[]) {
                            Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str10, (double[]) second10), "putExtra(...)");
                        } else if (second10 instanceof Bundle) {
                            Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str10, (Bundle) second10), "putExtra(...)");
                        } else if (second10 instanceof Intent) {
                            Intrinsics.checkNotNullExpressionValue(intent10.putExtra(str10, (Parcelable) second10), "putExtra(...)");
                        } else {
                            Unit unit19 = Unit.a;
                        }
                    }
                }
                Unit unit20 = Unit.a;
                yDateActivity.startActivity(intent10);
                break;
            case 5:
                ArrayList<Pair> arrayList11 = new ArrayList();
                Intent intent11 = new Intent(yDateActivity, (Class<?>) EnduranceActivity.class);
                for (Pair pair11 : arrayList11) {
                    if (pair11 != null) {
                        String str11 = (String) pair11.getFirst();
                        Object second11 = pair11.getSecond();
                        if (second11 instanceof Integer) {
                            Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str11, ((Number) second11).intValue()), "putExtra(...)");
                        } else if (second11 instanceof Byte) {
                            Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str11, ((Number) second11).byteValue()), "putExtra(...)");
                        } else if (second11 instanceof Character) {
                            Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str11, ((Character) second11).charValue()), "putExtra(...)");
                        } else if (second11 instanceof Short) {
                            Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str11, ((Number) second11).shortValue()), "putExtra(...)");
                        } else if (second11 instanceof Boolean) {
                            Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str11, ((Boolean) second11).booleanValue()), "putExtra(...)");
                        } else if (second11 instanceof Long) {
                            Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str11, ((Number) second11).longValue()), "putExtra(...)");
                        } else if (second11 instanceof Float) {
                            Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str11, ((Number) second11).floatValue()), "putExtra(...)");
                        } else if (second11 instanceof Double) {
                            Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str11, ((Number) second11).doubleValue()), "putExtra(...)");
                        } else if (second11 instanceof String) {
                            Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str11, (String) second11), "putExtra(...)");
                        } else if (second11 instanceof CharSequence) {
                            Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str11, (CharSequence) second11), "putExtra(...)");
                        } else if (second11 instanceof Parcelable) {
                            Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str11, (Parcelable) second11), "putExtra(...)");
                        } else if (second11 instanceof Object[]) {
                            Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str11, (Serializable) second11), "putExtra(...)");
                        } else if (second11 instanceof ArrayList) {
                            Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str11, (Serializable) second11), "putExtra(...)");
                        } else if (second11 instanceof Serializable) {
                            Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str11, (Serializable) second11), "putExtra(...)");
                        } else if (second11 instanceof boolean[]) {
                            Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str11, (boolean[]) second11), "putExtra(...)");
                        } else if (second11 instanceof byte[]) {
                            Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str11, (byte[]) second11), "putExtra(...)");
                        } else if (second11 instanceof short[]) {
                            Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str11, (short[]) second11), "putExtra(...)");
                        } else if (second11 instanceof char[]) {
                            Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str11, (char[]) second11), "putExtra(...)");
                        } else if (second11 instanceof int[]) {
                            Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str11, (int[]) second11), "putExtra(...)");
                        } else if (second11 instanceof long[]) {
                            Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str11, (long[]) second11), "putExtra(...)");
                        } else if (second11 instanceof float[]) {
                            Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str11, (float[]) second11), "putExtra(...)");
                        } else if (second11 instanceof double[]) {
                            Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str11, (double[]) second11), "putExtra(...)");
                        } else if (second11 instanceof Bundle) {
                            Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str11, (Bundle) second11), "putExtra(...)");
                        } else if (second11 instanceof Intent) {
                            Intrinsics.checkNotNullExpressionValue(intent11.putExtra(str11, (Parcelable) second11), "putExtra(...)");
                        } else {
                            Unit unit21 = Unit.a;
                        }
                    }
                }
                Unit unit22 = Unit.a;
                yDateActivity.startActivity(intent11);
                break;
            case 6:
                ArrayList<Pair> arrayList12 = new ArrayList();
                Intent intent12 = new Intent(yDateActivity, (Class<?>) FitnessActivity.class);
                for (Pair pair12 : arrayList12) {
                    if (pair12 != null) {
                        String str12 = (String) pair12.getFirst();
                        Object second12 = pair12.getSecond();
                        if (second12 instanceof Integer) {
                            Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str12, ((Number) second12).intValue()), "putExtra(...)");
                        } else if (second12 instanceof Byte) {
                            Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str12, ((Number) second12).byteValue()), "putExtra(...)");
                        } else if (second12 instanceof Character) {
                            Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str12, ((Character) second12).charValue()), "putExtra(...)");
                        } else if (second12 instanceof Short) {
                            Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str12, ((Number) second12).shortValue()), "putExtra(...)");
                        } else if (second12 instanceof Boolean) {
                            Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str12, ((Boolean) second12).booleanValue()), "putExtra(...)");
                        } else if (second12 instanceof Long) {
                            Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str12, ((Number) second12).longValue()), "putExtra(...)");
                        } else if (second12 instanceof Float) {
                            Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str12, ((Number) second12).floatValue()), "putExtra(...)");
                        } else if (second12 instanceof Double) {
                            Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str12, ((Number) second12).doubleValue()), "putExtra(...)");
                        } else if (second12 instanceof String) {
                            Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str12, (String) second12), "putExtra(...)");
                        } else if (second12 instanceof CharSequence) {
                            Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str12, (CharSequence) second12), "putExtra(...)");
                        } else if (second12 instanceof Parcelable) {
                            Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str12, (Parcelable) second12), "putExtra(...)");
                        } else if (second12 instanceof Object[]) {
                            Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str12, (Serializable) second12), "putExtra(...)");
                        } else if (second12 instanceof ArrayList) {
                            Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str12, (Serializable) second12), "putExtra(...)");
                        } else if (second12 instanceof Serializable) {
                            Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str12, (Serializable) second12), "putExtra(...)");
                        } else if (second12 instanceof boolean[]) {
                            Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str12, (boolean[]) second12), "putExtra(...)");
                        } else if (second12 instanceof byte[]) {
                            Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str12, (byte[]) second12), "putExtra(...)");
                        } else if (second12 instanceof short[]) {
                            Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str12, (short[]) second12), "putExtra(...)");
                        } else if (second12 instanceof char[]) {
                            Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str12, (char[]) second12), "putExtra(...)");
                        } else if (second12 instanceof int[]) {
                            Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str12, (int[]) second12), "putExtra(...)");
                        } else if (second12 instanceof long[]) {
                            Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str12, (long[]) second12), "putExtra(...)");
                        } else if (second12 instanceof float[]) {
                            Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str12, (float[]) second12), "putExtra(...)");
                        } else if (second12 instanceof double[]) {
                            Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str12, (double[]) second12), "putExtra(...)");
                        } else if (second12 instanceof Bundle) {
                            Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str12, (Bundle) second12), "putExtra(...)");
                        } else if (second12 instanceof Intent) {
                            Intrinsics.checkNotNullExpressionValue(intent12.putExtra(str12, (Parcelable) second12), "putExtra(...)");
                        } else {
                            Unit unit23 = Unit.a;
                        }
                    }
                }
                Unit unit24 = Unit.a;
                yDateActivity.startActivity(intent12);
                break;
            case 7:
                ArrayList<Pair> arrayList13 = new ArrayList();
                Intent intent13 = new Intent(yDateActivity, (Class<?>) FlexibilityActivity.class);
                for (Pair pair13 : arrayList13) {
                    if (pair13 != null) {
                        String str13 = (String) pair13.getFirst();
                        Object second13 = pair13.getSecond();
                        if (second13 instanceof Integer) {
                            Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str13, ((Number) second13).intValue()), "putExtra(...)");
                        } else if (second13 instanceof Byte) {
                            Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str13, ((Number) second13).byteValue()), "putExtra(...)");
                        } else if (second13 instanceof Character) {
                            Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str13, ((Character) second13).charValue()), "putExtra(...)");
                        } else if (second13 instanceof Short) {
                            Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str13, ((Number) second13).shortValue()), "putExtra(...)");
                        } else if (second13 instanceof Boolean) {
                            Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str13, ((Boolean) second13).booleanValue()), "putExtra(...)");
                        } else if (second13 instanceof Long) {
                            Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str13, ((Number) second13).longValue()), "putExtra(...)");
                        } else if (second13 instanceof Float) {
                            Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str13, ((Number) second13).floatValue()), "putExtra(...)");
                        } else if (second13 instanceof Double) {
                            Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str13, ((Number) second13).doubleValue()), "putExtra(...)");
                        } else if (second13 instanceof String) {
                            Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str13, (String) second13), "putExtra(...)");
                        } else if (second13 instanceof CharSequence) {
                            Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str13, (CharSequence) second13), "putExtra(...)");
                        } else if (second13 instanceof Parcelable) {
                            Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str13, (Parcelable) second13), "putExtra(...)");
                        } else if (second13 instanceof Object[]) {
                            Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str13, (Serializable) second13), "putExtra(...)");
                        } else if (second13 instanceof ArrayList) {
                            Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str13, (Serializable) second13), "putExtra(...)");
                        } else if (second13 instanceof Serializable) {
                            Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str13, (Serializable) second13), "putExtra(...)");
                        } else if (second13 instanceof boolean[]) {
                            Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str13, (boolean[]) second13), "putExtra(...)");
                        } else if (second13 instanceof byte[]) {
                            Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str13, (byte[]) second13), "putExtra(...)");
                        } else if (second13 instanceof short[]) {
                            Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str13, (short[]) second13), "putExtra(...)");
                        } else if (second13 instanceof char[]) {
                            Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str13, (char[]) second13), "putExtra(...)");
                        } else if (second13 instanceof int[]) {
                            Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str13, (int[]) second13), "putExtra(...)");
                        } else if (second13 instanceof long[]) {
                            Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str13, (long[]) second13), "putExtra(...)");
                        } else if (second13 instanceof float[]) {
                            Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str13, (float[]) second13), "putExtra(...)");
                        } else if (second13 instanceof double[]) {
                            Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str13, (double[]) second13), "putExtra(...)");
                        } else if (second13 instanceof Bundle) {
                            Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str13, (Bundle) second13), "putExtra(...)");
                        } else if (second13 instanceof Intent) {
                            Intrinsics.checkNotNullExpressionValue(intent13.putExtra(str13, (Parcelable) second13), "putExtra(...)");
                        } else {
                            Unit unit25 = Unit.a;
                        }
                    }
                }
                Unit unit26 = Unit.a;
                yDateActivity.startActivity(intent13);
                break;
            case 8:
                ArrayList<Pair> arrayList14 = new ArrayList();
                Intent intent14 = new Intent(yDateActivity, (Class<?>) FruitsAcActivity.class);
                for (Pair pair14 : arrayList14) {
                    if (pair14 != null) {
                        String str14 = (String) pair14.getFirst();
                        Object second14 = pair14.getSecond();
                        if (second14 instanceof Integer) {
                            Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str14, ((Number) second14).intValue()), "putExtra(...)");
                        } else if (second14 instanceof Byte) {
                            Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str14, ((Number) second14).byteValue()), "putExtra(...)");
                        } else if (second14 instanceof Character) {
                            Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str14, ((Character) second14).charValue()), "putExtra(...)");
                        } else if (second14 instanceof Short) {
                            Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str14, ((Number) second14).shortValue()), "putExtra(...)");
                        } else if (second14 instanceof Boolean) {
                            Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str14, ((Boolean) second14).booleanValue()), "putExtra(...)");
                        } else if (second14 instanceof Long) {
                            Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str14, ((Number) second14).longValue()), "putExtra(...)");
                        } else if (second14 instanceof Float) {
                            Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str14, ((Number) second14).floatValue()), "putExtra(...)");
                        } else if (second14 instanceof Double) {
                            Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str14, ((Number) second14).doubleValue()), "putExtra(...)");
                        } else if (second14 instanceof String) {
                            Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str14, (String) second14), "putExtra(...)");
                        } else if (second14 instanceof CharSequence) {
                            Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str14, (CharSequence) second14), "putExtra(...)");
                        } else if (second14 instanceof Parcelable) {
                            Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str14, (Parcelable) second14), "putExtra(...)");
                        } else if (second14 instanceof Object[]) {
                            Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str14, (Serializable) second14), "putExtra(...)");
                        } else if (second14 instanceof ArrayList) {
                            Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str14, (Serializable) second14), "putExtra(...)");
                        } else if (second14 instanceof Serializable) {
                            Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str14, (Serializable) second14), "putExtra(...)");
                        } else if (second14 instanceof boolean[]) {
                            Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str14, (boolean[]) second14), "putExtra(...)");
                        } else if (second14 instanceof byte[]) {
                            Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str14, (byte[]) second14), "putExtra(...)");
                        } else if (second14 instanceof short[]) {
                            Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str14, (short[]) second14), "putExtra(...)");
                        } else if (second14 instanceof char[]) {
                            Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str14, (char[]) second14), "putExtra(...)");
                        } else if (second14 instanceof int[]) {
                            Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str14, (int[]) second14), "putExtra(...)");
                        } else if (second14 instanceof long[]) {
                            Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str14, (long[]) second14), "putExtra(...)");
                        } else if (second14 instanceof float[]) {
                            Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str14, (float[]) second14), "putExtra(...)");
                        } else if (second14 instanceof double[]) {
                            Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str14, (double[]) second14), "putExtra(...)");
                        } else if (second14 instanceof Bundle) {
                            Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str14, (Bundle) second14), "putExtra(...)");
                        } else if (second14 instanceof Intent) {
                            Intrinsics.checkNotNullExpressionValue(intent14.putExtra(str14, (Parcelable) second14), "putExtra(...)");
                        } else {
                            Unit unit27 = Unit.a;
                        }
                    }
                }
                Unit unit28 = Unit.a;
                yDateActivity.startActivity(intent14);
                break;
            case 9:
                ArrayList<Pair> arrayList15 = new ArrayList();
                Intent intent15 = new Intent(yDateActivity, (Class<?>) HydrationActivity.class);
                for (Pair pair15 : arrayList15) {
                    if (pair15 != null) {
                        String str15 = (String) pair15.getFirst();
                        Object second15 = pair15.getSecond();
                        if (second15 instanceof Integer) {
                            Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str15, ((Number) second15).intValue()), "putExtra(...)");
                        } else if (second15 instanceof Byte) {
                            Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str15, ((Number) second15).byteValue()), "putExtra(...)");
                        } else if (second15 instanceof Character) {
                            Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str15, ((Character) second15).charValue()), "putExtra(...)");
                        } else if (second15 instanceof Short) {
                            Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str15, ((Number) second15).shortValue()), "putExtra(...)");
                        } else if (second15 instanceof Boolean) {
                            Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str15, ((Boolean) second15).booleanValue()), "putExtra(...)");
                        } else if (second15 instanceof Long) {
                            Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str15, ((Number) second15).longValue()), "putExtra(...)");
                        } else if (second15 instanceof Float) {
                            Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str15, ((Number) second15).floatValue()), "putExtra(...)");
                        } else if (second15 instanceof Double) {
                            Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str15, ((Number) second15).doubleValue()), "putExtra(...)");
                        } else if (second15 instanceof String) {
                            Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str15, (String) second15), "putExtra(...)");
                        } else if (second15 instanceof CharSequence) {
                            Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str15, (CharSequence) second15), "putExtra(...)");
                        } else if (second15 instanceof Parcelable) {
                            Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str15, (Parcelable) second15), "putExtra(...)");
                        } else if (second15 instanceof Object[]) {
                            Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str15, (Serializable) second15), "putExtra(...)");
                        } else if (second15 instanceof ArrayList) {
                            Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str15, (Serializable) second15), "putExtra(...)");
                        } else if (second15 instanceof Serializable) {
                            Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str15, (Serializable) second15), "putExtra(...)");
                        } else if (second15 instanceof boolean[]) {
                            Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str15, (boolean[]) second15), "putExtra(...)");
                        } else if (second15 instanceof byte[]) {
                            Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str15, (byte[]) second15), "putExtra(...)");
                        } else if (second15 instanceof short[]) {
                            Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str15, (short[]) second15), "putExtra(...)");
                        } else if (second15 instanceof char[]) {
                            Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str15, (char[]) second15), "putExtra(...)");
                        } else if (second15 instanceof int[]) {
                            Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str15, (int[]) second15), "putExtra(...)");
                        } else if (second15 instanceof long[]) {
                            Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str15, (long[]) second15), "putExtra(...)");
                        } else if (second15 instanceof float[]) {
                            Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str15, (float[]) second15), "putExtra(...)");
                        } else if (second15 instanceof double[]) {
                            Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str15, (double[]) second15), "putExtra(...)");
                        } else if (second15 instanceof Bundle) {
                            Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str15, (Bundle) second15), "putExtra(...)");
                        } else if (second15 instanceof Intent) {
                            Intrinsics.checkNotNullExpressionValue(intent15.putExtra(str15, (Parcelable) second15), "putExtra(...)");
                        } else {
                            Unit unit29 = Unit.a;
                        }
                    }
                }
                Unit unit30 = Unit.a;
                yDateActivity.startActivity(intent15);
                break;
            case 10:
                ArrayList<Pair> arrayList16 = new ArrayList();
                Intent intent16 = new Intent(yDateActivity, (Class<?>) ImmuneActivity.class);
                for (Pair pair16 : arrayList16) {
                    if (pair16 != null) {
                        String str16 = (String) pair16.getFirst();
                        Object second16 = pair16.getSecond();
                        if (second16 instanceof Integer) {
                            Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str16, ((Number) second16).intValue()), "putExtra(...)");
                        } else if (second16 instanceof Byte) {
                            Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str16, ((Number) second16).byteValue()), "putExtra(...)");
                        } else if (second16 instanceof Character) {
                            Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str16, ((Character) second16).charValue()), "putExtra(...)");
                        } else if (second16 instanceof Short) {
                            Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str16, ((Number) second16).shortValue()), "putExtra(...)");
                        } else if (second16 instanceof Boolean) {
                            Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str16, ((Boolean) second16).booleanValue()), "putExtra(...)");
                        } else if (second16 instanceof Long) {
                            Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str16, ((Number) second16).longValue()), "putExtra(...)");
                        } else if (second16 instanceof Float) {
                            Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str16, ((Number) second16).floatValue()), "putExtra(...)");
                        } else if (second16 instanceof Double) {
                            Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str16, ((Number) second16).doubleValue()), "putExtra(...)");
                        } else if (second16 instanceof String) {
                            Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str16, (String) second16), "putExtra(...)");
                        } else if (second16 instanceof CharSequence) {
                            Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str16, (CharSequence) second16), "putExtra(...)");
                        } else if (second16 instanceof Parcelable) {
                            Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str16, (Parcelable) second16), "putExtra(...)");
                        } else if (second16 instanceof Object[]) {
                            Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str16, (Serializable) second16), "putExtra(...)");
                        } else if (second16 instanceof ArrayList) {
                            Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str16, (Serializable) second16), "putExtra(...)");
                        } else if (second16 instanceof Serializable) {
                            Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str16, (Serializable) second16), "putExtra(...)");
                        } else if (second16 instanceof boolean[]) {
                            Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str16, (boolean[]) second16), "putExtra(...)");
                        } else if (second16 instanceof byte[]) {
                            Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str16, (byte[]) second16), "putExtra(...)");
                        } else if (second16 instanceof short[]) {
                            Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str16, (short[]) second16), "putExtra(...)");
                        } else if (second16 instanceof char[]) {
                            Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str16, (char[]) second16), "putExtra(...)");
                        } else if (second16 instanceof int[]) {
                            Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str16, (int[]) second16), "putExtra(...)");
                        } else if (second16 instanceof long[]) {
                            Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str16, (long[]) second16), "putExtra(...)");
                        } else if (second16 instanceof float[]) {
                            Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str16, (float[]) second16), "putExtra(...)");
                        } else if (second16 instanceof double[]) {
                            Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str16, (double[]) second16), "putExtra(...)");
                        } else if (second16 instanceof Bundle) {
                            Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str16, (Bundle) second16), "putExtra(...)");
                        } else if (second16 instanceof Intent) {
                            Intrinsics.checkNotNullExpressionValue(intent16.putExtra(str16, (Parcelable) second16), "putExtra(...)");
                        } else {
                            Unit unit31 = Unit.a;
                        }
                    }
                }
                Unit unit32 = Unit.a;
                yDateActivity.startActivity(intent16);
                break;
            case 11:
                ArrayList<Pair> arrayList17 = new ArrayList();
                Intent intent17 = new Intent(yDateActivity, (Class<?>) LeanMeatActivity.class);
                for (Pair pair17 : arrayList17) {
                    if (pair17 != null) {
                        String str17 = (String) pair17.getFirst();
                        Object second17 = pair17.getSecond();
                        if (second17 instanceof Integer) {
                            Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str17, ((Number) second17).intValue()), "putExtra(...)");
                        } else if (second17 instanceof Byte) {
                            Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str17, ((Number) second17).byteValue()), "putExtra(...)");
                        } else if (second17 instanceof Character) {
                            Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str17, ((Character) second17).charValue()), "putExtra(...)");
                        } else if (second17 instanceof Short) {
                            Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str17, ((Number) second17).shortValue()), "putExtra(...)");
                        } else if (second17 instanceof Boolean) {
                            Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str17, ((Boolean) second17).booleanValue()), "putExtra(...)");
                        } else if (second17 instanceof Long) {
                            Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str17, ((Number) second17).longValue()), "putExtra(...)");
                        } else if (second17 instanceof Float) {
                            Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str17, ((Number) second17).floatValue()), "putExtra(...)");
                        } else if (second17 instanceof Double) {
                            Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str17, ((Number) second17).doubleValue()), "putExtra(...)");
                        } else if (second17 instanceof String) {
                            Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str17, (String) second17), "putExtra(...)");
                        } else if (second17 instanceof CharSequence) {
                            Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str17, (CharSequence) second17), "putExtra(...)");
                        } else if (second17 instanceof Parcelable) {
                            Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str17, (Parcelable) second17), "putExtra(...)");
                        } else if (second17 instanceof Object[]) {
                            Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str17, (Serializable) second17), "putExtra(...)");
                        } else if (second17 instanceof ArrayList) {
                            Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str17, (Serializable) second17), "putExtra(...)");
                        } else if (second17 instanceof Serializable) {
                            Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str17, (Serializable) second17), "putExtra(...)");
                        } else if (second17 instanceof boolean[]) {
                            Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str17, (boolean[]) second17), "putExtra(...)");
                        } else if (second17 instanceof byte[]) {
                            Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str17, (byte[]) second17), "putExtra(...)");
                        } else if (second17 instanceof short[]) {
                            Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str17, (short[]) second17), "putExtra(...)");
                        } else if (second17 instanceof char[]) {
                            Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str17, (char[]) second17), "putExtra(...)");
                        } else if (second17 instanceof int[]) {
                            Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str17, (int[]) second17), "putExtra(...)");
                        } else if (second17 instanceof long[]) {
                            Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str17, (long[]) second17), "putExtra(...)");
                        } else if (second17 instanceof float[]) {
                            Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str17, (float[]) second17), "putExtra(...)");
                        } else if (second17 instanceof double[]) {
                            Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str17, (double[]) second17), "putExtra(...)");
                        } else if (second17 instanceof Bundle) {
                            Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str17, (Bundle) second17), "putExtra(...)");
                        } else if (second17 instanceof Intent) {
                            Intrinsics.checkNotNullExpressionValue(intent17.putExtra(str17, (Parcelable) second17), "putExtra(...)");
                        } else {
                            Unit unit33 = Unit.a;
                        }
                    }
                }
                Unit unit34 = Unit.a;
                yDateActivity.startActivity(intent17);
                break;
            case 12:
                ArrayList<Pair> arrayList18 = new ArrayList();
                Intent intent18 = new Intent(yDateActivity, (Class<?>) LegumesActivity.class);
                for (Pair pair18 : arrayList18) {
                    if (pair18 != null) {
                        String str18 = (String) pair18.getFirst();
                        Object second18 = pair18.getSecond();
                        if (second18 instanceof Integer) {
                            Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str18, ((Number) second18).intValue()), "putExtra(...)");
                        } else if (second18 instanceof Byte) {
                            Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str18, ((Number) second18).byteValue()), "putExtra(...)");
                        } else if (second18 instanceof Character) {
                            Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str18, ((Character) second18).charValue()), "putExtra(...)");
                        } else if (second18 instanceof Short) {
                            Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str18, ((Number) second18).shortValue()), "putExtra(...)");
                        } else if (second18 instanceof Boolean) {
                            Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str18, ((Boolean) second18).booleanValue()), "putExtra(...)");
                        } else if (second18 instanceof Long) {
                            Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str18, ((Number) second18).longValue()), "putExtra(...)");
                        } else if (second18 instanceof Float) {
                            Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str18, ((Number) second18).floatValue()), "putExtra(...)");
                        } else if (second18 instanceof Double) {
                            Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str18, ((Number) second18).doubleValue()), "putExtra(...)");
                        } else if (second18 instanceof String) {
                            Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str18, (String) second18), "putExtra(...)");
                        } else if (second18 instanceof CharSequence) {
                            Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str18, (CharSequence) second18), "putExtra(...)");
                        } else if (second18 instanceof Parcelable) {
                            Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str18, (Parcelable) second18), "putExtra(...)");
                        } else if (second18 instanceof Object[]) {
                            Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str18, (Serializable) second18), "putExtra(...)");
                        } else if (second18 instanceof ArrayList) {
                            Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str18, (Serializable) second18), "putExtra(...)");
                        } else if (second18 instanceof Serializable) {
                            Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str18, (Serializable) second18), "putExtra(...)");
                        } else if (second18 instanceof boolean[]) {
                            Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str18, (boolean[]) second18), "putExtra(...)");
                        } else if (second18 instanceof byte[]) {
                            Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str18, (byte[]) second18), "putExtra(...)");
                        } else if (second18 instanceof short[]) {
                            Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str18, (short[]) second18), "putExtra(...)");
                        } else if (second18 instanceof char[]) {
                            Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str18, (char[]) second18), "putExtra(...)");
                        } else if (second18 instanceof int[]) {
                            Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str18, (int[]) second18), "putExtra(...)");
                        } else if (second18 instanceof long[]) {
                            Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str18, (long[]) second18), "putExtra(...)");
                        } else if (second18 instanceof float[]) {
                            Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str18, (float[]) second18), "putExtra(...)");
                        } else if (second18 instanceof double[]) {
                            Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str18, (double[]) second18), "putExtra(...)");
                        } else if (second18 instanceof Bundle) {
                            Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str18, (Bundle) second18), "putExtra(...)");
                        } else if (second18 instanceof Intent) {
                            Intrinsics.checkNotNullExpressionValue(intent18.putExtra(str18, (Parcelable) second18), "putExtra(...)");
                        } else {
                            Unit unit35 = Unit.a;
                        }
                    }
                }
                Unit unit36 = Unit.a;
                yDateActivity.startActivity(intent18);
                break;
            case 13:
                ArrayList<Pair> arrayList19 = new ArrayList();
                Intent intent19 = new Intent(yDateActivity, (Class<?>) MeditationActivity.class);
                for (Pair pair19 : arrayList19) {
                    if (pair19 != null) {
                        String str19 = (String) pair19.getFirst();
                        Object second19 = pair19.getSecond();
                        if (second19 instanceof Integer) {
                            Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str19, ((Number) second19).intValue()), "putExtra(...)");
                        } else if (second19 instanceof Byte) {
                            Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str19, ((Number) second19).byteValue()), "putExtra(...)");
                        } else if (second19 instanceof Character) {
                            Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str19, ((Character) second19).charValue()), "putExtra(...)");
                        } else if (second19 instanceof Short) {
                            Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str19, ((Number) second19).shortValue()), "putExtra(...)");
                        } else if (second19 instanceof Boolean) {
                            Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str19, ((Boolean) second19).booleanValue()), "putExtra(...)");
                        } else if (second19 instanceof Long) {
                            Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str19, ((Number) second19).longValue()), "putExtra(...)");
                        } else if (second19 instanceof Float) {
                            Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str19, ((Number) second19).floatValue()), "putExtra(...)");
                        } else if (second19 instanceof Double) {
                            Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str19, ((Number) second19).doubleValue()), "putExtra(...)");
                        } else if (second19 instanceof String) {
                            Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str19, (String) second19), "putExtra(...)");
                        } else if (second19 instanceof CharSequence) {
                            Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str19, (CharSequence) second19), "putExtra(...)");
                        } else if (second19 instanceof Parcelable) {
                            Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str19, (Parcelable) second19), "putExtra(...)");
                        } else if (second19 instanceof Object[]) {
                            Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str19, (Serializable) second19), "putExtra(...)");
                        } else if (second19 instanceof ArrayList) {
                            Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str19, (Serializable) second19), "putExtra(...)");
                        } else if (second19 instanceof Serializable) {
                            Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str19, (Serializable) second19), "putExtra(...)");
                        } else if (second19 instanceof boolean[]) {
                            Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str19, (boolean[]) second19), "putExtra(...)");
                        } else if (second19 instanceof byte[]) {
                            Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str19, (byte[]) second19), "putExtra(...)");
                        } else if (second19 instanceof short[]) {
                            Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str19, (short[]) second19), "putExtra(...)");
                        } else if (second19 instanceof char[]) {
                            Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str19, (char[]) second19), "putExtra(...)");
                        } else if (second19 instanceof int[]) {
                            Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str19, (int[]) second19), "putExtra(...)");
                        } else if (second19 instanceof long[]) {
                            Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str19, (long[]) second19), "putExtra(...)");
                        } else if (second19 instanceof float[]) {
                            Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str19, (float[]) second19), "putExtra(...)");
                        } else if (second19 instanceof double[]) {
                            Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str19, (double[]) second19), "putExtra(...)");
                        } else if (second19 instanceof Bundle) {
                            Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str19, (Bundle) second19), "putExtra(...)");
                        } else if (second19 instanceof Intent) {
                            Intrinsics.checkNotNullExpressionValue(intent19.putExtra(str19, (Parcelable) second19), "putExtra(...)");
                        } else {
                            Unit unit37 = Unit.a;
                        }
                    }
                }
                Unit unit38 = Unit.a;
                yDateActivity.startActivity(intent19);
                break;
            case 14:
                ArrayList<Pair> arrayList20 = new ArrayList();
                Intent intent20 = new Intent(yDateActivity, (Class<?>) MetabolismActivity.class);
                for (Pair pair20 : arrayList20) {
                    if (pair20 != null) {
                        String str20 = (String) pair20.getFirst();
                        Object second20 = pair20.getSecond();
                        if (second20 instanceof Integer) {
                            Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str20, ((Number) second20).intValue()), "putExtra(...)");
                        } else if (second20 instanceof Byte) {
                            Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str20, ((Number) second20).byteValue()), "putExtra(...)");
                        } else if (second20 instanceof Character) {
                            Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str20, ((Character) second20).charValue()), "putExtra(...)");
                        } else if (second20 instanceof Short) {
                            Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str20, ((Number) second20).shortValue()), "putExtra(...)");
                        } else if (second20 instanceof Boolean) {
                            Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str20, ((Boolean) second20).booleanValue()), "putExtra(...)");
                        } else if (second20 instanceof Long) {
                            Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str20, ((Number) second20).longValue()), "putExtra(...)");
                        } else if (second20 instanceof Float) {
                            Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str20, ((Number) second20).floatValue()), "putExtra(...)");
                        } else if (second20 instanceof Double) {
                            Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str20, ((Number) second20).doubleValue()), "putExtra(...)");
                        } else if (second20 instanceof String) {
                            Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str20, (String) second20), "putExtra(...)");
                        } else if (second20 instanceof CharSequence) {
                            Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str20, (CharSequence) second20), "putExtra(...)");
                        } else if (second20 instanceof Parcelable) {
                            Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str20, (Parcelable) second20), "putExtra(...)");
                        } else if (second20 instanceof Object[]) {
                            Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str20, (Serializable) second20), "putExtra(...)");
                        } else if (second20 instanceof ArrayList) {
                            Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str20, (Serializable) second20), "putExtra(...)");
                        } else if (second20 instanceof Serializable) {
                            Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str20, (Serializable) second20), "putExtra(...)");
                        } else if (second20 instanceof boolean[]) {
                            Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str20, (boolean[]) second20), "putExtra(...)");
                        } else if (second20 instanceof byte[]) {
                            Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str20, (byte[]) second20), "putExtra(...)");
                        } else if (second20 instanceof short[]) {
                            Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str20, (short[]) second20), "putExtra(...)");
                        } else if (second20 instanceof char[]) {
                            Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str20, (char[]) second20), "putExtra(...)");
                        } else if (second20 instanceof int[]) {
                            Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str20, (int[]) second20), "putExtra(...)");
                        } else if (second20 instanceof long[]) {
                            Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str20, (long[]) second20), "putExtra(...)");
                        } else if (second20 instanceof float[]) {
                            Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str20, (float[]) second20), "putExtra(...)");
                        } else if (second20 instanceof double[]) {
                            Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str20, (double[]) second20), "putExtra(...)");
                        } else if (second20 instanceof Bundle) {
                            Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str20, (Bundle) second20), "putExtra(...)");
                        } else if (second20 instanceof Intent) {
                            Intrinsics.checkNotNullExpressionValue(intent20.putExtra(str20, (Parcelable) second20), "putExtra(...)");
                        } else {
                            Unit unit39 = Unit.a;
                        }
                    }
                }
                Unit unit40 = Unit.a;
                yDateActivity.startActivity(intent20);
                break;
            case 15:
                ArrayList<Pair> arrayList21 = new ArrayList();
                Intent intent21 = new Intent(yDateActivity, (Class<?>) MineralsActivity.class);
                for (Pair pair21 : arrayList21) {
                    if (pair21 != null) {
                        String str21 = (String) pair21.getFirst();
                        Object second21 = pair21.getSecond();
                        if (second21 instanceof Integer) {
                            Intrinsics.checkNotNullExpressionValue(intent21.putExtra(str21, ((Number) second21).intValue()), "putExtra(...)");
                        } else if (second21 instanceof Byte) {
                            Intrinsics.checkNotNullExpressionValue(intent21.putExtra(str21, ((Number) second21).byteValue()), "putExtra(...)");
                        } else if (second21 instanceof Character) {
                            Intrinsics.checkNotNullExpressionValue(intent21.putExtra(str21, ((Character) second21).charValue()), "putExtra(...)");
                        } else if (second21 instanceof Short) {
                            Intrinsics.checkNotNullExpressionValue(intent21.putExtra(str21, ((Number) second21).shortValue()), "putExtra(...)");
                        } else if (second21 instanceof Boolean) {
                            Intrinsics.checkNotNullExpressionValue(intent21.putExtra(str21, ((Boolean) second21).booleanValue()), "putExtra(...)");
                        } else if (second21 instanceof Long) {
                            Intrinsics.checkNotNullExpressionValue(intent21.putExtra(str21, ((Number) second21).longValue()), "putExtra(...)");
                        } else if (second21 instanceof Float) {
                            Intrinsics.checkNotNullExpressionValue(intent21.putExtra(str21, ((Number) second21).floatValue()), "putExtra(...)");
                        } else if (second21 instanceof Double) {
                            Intrinsics.checkNotNullExpressionValue(intent21.putExtra(str21, ((Number) second21).doubleValue()), "putExtra(...)");
                        } else if (second21 instanceof String) {
                            Intrinsics.checkNotNullExpressionValue(intent21.putExtra(str21, (String) second21), "putExtra(...)");
                        } else if (second21 instanceof CharSequence) {
                            Intrinsics.checkNotNullExpressionValue(intent21.putExtra(str21, (CharSequence) second21), "putExtra(...)");
                        } else if (second21 instanceof Parcelable) {
                            Intrinsics.checkNotNullExpressionValue(intent21.putExtra(str21, (Parcelable) second21), "putExtra(...)");
                        } else if (second21 instanceof Object[]) {
                            Intrinsics.checkNotNullExpressionValue(intent21.putExtra(str21, (Serializable) second21), "putExtra(...)");
                        } else if (second21 instanceof ArrayList) {
                            Intrinsics.checkNotNullExpressionValue(intent21.putExtra(str21, (Serializable) second21), "putExtra(...)");
                        } else if (second21 instanceof Serializable) {
                            Intrinsics.checkNotNullExpressionValue(intent21.putExtra(str21, (Serializable) second21), "putExtra(...)");
                        } else if (second21 instanceof boolean[]) {
                            Intrinsics.checkNotNullExpressionValue(intent21.putExtra(str21, (boolean[]) second21), "putExtra(...)");
                        } else if (second21 instanceof byte[]) {
                            Intrinsics.checkNotNullExpressionValue(intent21.putExtra(str21, (byte[]) second21), "putExtra(...)");
                        } else if (second21 instanceof short[]) {
                            Intrinsics.checkNotNullExpressionValue(intent21.putExtra(str21, (short[]) second21), "putExtra(...)");
                        } else if (second21 instanceof char[]) {
                            Intrinsics.checkNotNullExpressionValue(intent21.putExtra(str21, (char[]) second21), "putExtra(...)");
                        } else if (second21 instanceof int[]) {
                            Intrinsics.checkNotNullExpressionValue(intent21.putExtra(str21, (int[]) second21), "putExtra(...)");
                        } else if (second21 instanceof long[]) {
                            Intrinsics.checkNotNullExpressionValue(intent21.putExtra(str21, (long[]) second21), "putExtra(...)");
                        } else if (second21 instanceof float[]) {
                            Intrinsics.checkNotNullExpressionValue(intent21.putExtra(str21, (float[]) second21), "putExtra(...)");
                        } else if (second21 instanceof double[]) {
                            Intrinsics.checkNotNullExpressionValue(intent21.putExtra(str21, (double[]) second21), "putExtra(...)");
                        } else if (second21 instanceof Bundle) {
                            Intrinsics.checkNotNullExpressionValue(intent21.putExtra(str21, (Bundle) second21), "putExtra(...)");
                        } else if (second21 instanceof Intent) {
                            Intrinsics.checkNotNullExpressionValue(intent21.putExtra(str21, (Parcelable) second21), "putExtra(...)");
                        } else {
                            Unit unit41 = Unit.a;
                        }
                    }
                }
                Unit unit42 = Unit.a;
                yDateActivity.startActivity(intent21);
                break;
            case 16:
                ArrayList<Pair> arrayList22 = new ArrayList();
                Intent intent22 = new Intent(yDateActivity, (Class<?>) NutritionActivity.class);
                for (Pair pair22 : arrayList22) {
                    if (pair22 != null) {
                        String str22 = (String) pair22.getFirst();
                        Object second22 = pair22.getSecond();
                        if (second22 instanceof Integer) {
                            Intrinsics.checkNotNullExpressionValue(intent22.putExtra(str22, ((Number) second22).intValue()), "putExtra(...)");
                        } else if (second22 instanceof Byte) {
                            Intrinsics.checkNotNullExpressionValue(intent22.putExtra(str22, ((Number) second22).byteValue()), "putExtra(...)");
                        } else if (second22 instanceof Character) {
                            Intrinsics.checkNotNullExpressionValue(intent22.putExtra(str22, ((Character) second22).charValue()), "putExtra(...)");
                        } else if (second22 instanceof Short) {
                            Intrinsics.checkNotNullExpressionValue(intent22.putExtra(str22, ((Number) second22).shortValue()), "putExtra(...)");
                        } else if (second22 instanceof Boolean) {
                            Intrinsics.checkNotNullExpressionValue(intent22.putExtra(str22, ((Boolean) second22).booleanValue()), "putExtra(...)");
                        } else if (second22 instanceof Long) {
                            Intrinsics.checkNotNullExpressionValue(intent22.putExtra(str22, ((Number) second22).longValue()), "putExtra(...)");
                        } else if (second22 instanceof Float) {
                            Intrinsics.checkNotNullExpressionValue(intent22.putExtra(str22, ((Number) second22).floatValue()), "putExtra(...)");
                        } else if (second22 instanceof Double) {
                            Intrinsics.checkNotNullExpressionValue(intent22.putExtra(str22, ((Number) second22).doubleValue()), "putExtra(...)");
                        } else if (second22 instanceof String) {
                            Intrinsics.checkNotNullExpressionValue(intent22.putExtra(str22, (String) second22), "putExtra(...)");
                        } else if (second22 instanceof CharSequence) {
                            Intrinsics.checkNotNullExpressionValue(intent22.putExtra(str22, (CharSequence) second22), "putExtra(...)");
                        } else if (second22 instanceof Parcelable) {
                            Intrinsics.checkNotNullExpressionValue(intent22.putExtra(str22, (Parcelable) second22), "putExtra(...)");
                        } else if (second22 instanceof Object[]) {
                            Intrinsics.checkNotNullExpressionValue(intent22.putExtra(str22, (Serializable) second22), "putExtra(...)");
                        } else if (second22 instanceof ArrayList) {
                            Intrinsics.checkNotNullExpressionValue(intent22.putExtra(str22, (Serializable) second22), "putExtra(...)");
                        } else if (second22 instanceof Serializable) {
                            Intrinsics.checkNotNullExpressionValue(intent22.putExtra(str22, (Serializable) second22), "putExtra(...)");
                        } else if (second22 instanceof boolean[]) {
                            Intrinsics.checkNotNullExpressionValue(intent22.putExtra(str22, (boolean[]) second22), "putExtra(...)");
                        } else if (second22 instanceof byte[]) {
                            Intrinsics.checkNotNullExpressionValue(intent22.putExtra(str22, (byte[]) second22), "putExtra(...)");
                        } else if (second22 instanceof short[]) {
                            Intrinsics.checkNotNullExpressionValue(intent22.putExtra(str22, (short[]) second22), "putExtra(...)");
                        } else if (second22 instanceof char[]) {
                            Intrinsics.checkNotNullExpressionValue(intent22.putExtra(str22, (char[]) second22), "putExtra(...)");
                        } else if (second22 instanceof int[]) {
                            Intrinsics.checkNotNullExpressionValue(intent22.putExtra(str22, (int[]) second22), "putExtra(...)");
                        } else if (second22 instanceof long[]) {
                            Intrinsics.checkNotNullExpressionValue(intent22.putExtra(str22, (long[]) second22), "putExtra(...)");
                        } else if (second22 instanceof float[]) {
                            Intrinsics.checkNotNullExpressionValue(intent22.putExtra(str22, (float[]) second22), "putExtra(...)");
                        } else if (second22 instanceof double[]) {
                            Intrinsics.checkNotNullExpressionValue(intent22.putExtra(str22, (double[]) second22), "putExtra(...)");
                        } else if (second22 instanceof Bundle) {
                            Intrinsics.checkNotNullExpressionValue(intent22.putExtra(str22, (Bundle) second22), "putExtra(...)");
                        } else if (second22 instanceof Intent) {
                            Intrinsics.checkNotNullExpressionValue(intent22.putExtra(str22, (Parcelable) second22), "putExtra(...)");
                        } else {
                            Unit unit43 = Unit.a;
                        }
                    }
                }
                Unit unit44 = Unit.a;
                yDateActivity.startActivity(intent22);
                break;
            case 17:
                ArrayList<Pair> arrayList23 = new ArrayList();
                Intent intent23 = new Intent(yDateActivity, (Class<?>) NutsActivity.class);
                for (Pair pair23 : arrayList23) {
                    if (pair23 != null) {
                        String str23 = (String) pair23.getFirst();
                        Object second23 = pair23.getSecond();
                        if (second23 instanceof Integer) {
                            Intrinsics.checkNotNullExpressionValue(intent23.putExtra(str23, ((Number) second23).intValue()), "putExtra(...)");
                        } else if (second23 instanceof Byte) {
                            Intrinsics.checkNotNullExpressionValue(intent23.putExtra(str23, ((Number) second23).byteValue()), "putExtra(...)");
                        } else if (second23 instanceof Character) {
                            Intrinsics.checkNotNullExpressionValue(intent23.putExtra(str23, ((Character) second23).charValue()), "putExtra(...)");
                        } else if (second23 instanceof Short) {
                            Intrinsics.checkNotNullExpressionValue(intent23.putExtra(str23, ((Number) second23).shortValue()), "putExtra(...)");
                        } else if (second23 instanceof Boolean) {
                            Intrinsics.checkNotNullExpressionValue(intent23.putExtra(str23, ((Boolean) second23).booleanValue()), "putExtra(...)");
                        } else if (second23 instanceof Long) {
                            Intrinsics.checkNotNullExpressionValue(intent23.putExtra(str23, ((Number) second23).longValue()), "putExtra(...)");
                        } else if (second23 instanceof Float) {
                            Intrinsics.checkNotNullExpressionValue(intent23.putExtra(str23, ((Number) second23).floatValue()), "putExtra(...)");
                        } else if (second23 instanceof Double) {
                            Intrinsics.checkNotNullExpressionValue(intent23.putExtra(str23, ((Number) second23).doubleValue()), "putExtra(...)");
                        } else if (second23 instanceof String) {
                            Intrinsics.checkNotNullExpressionValue(intent23.putExtra(str23, (String) second23), "putExtra(...)");
                        } else if (second23 instanceof CharSequence) {
                            Intrinsics.checkNotNullExpressionValue(intent23.putExtra(str23, (CharSequence) second23), "putExtra(...)");
                        } else if (second23 instanceof Parcelable) {
                            Intrinsics.checkNotNullExpressionValue(intent23.putExtra(str23, (Parcelable) second23), "putExtra(...)");
                        } else if (second23 instanceof Object[]) {
                            Intrinsics.checkNotNullExpressionValue(intent23.putExtra(str23, (Serializable) second23), "putExtra(...)");
                        } else if (second23 instanceof ArrayList) {
                            Intrinsics.checkNotNullExpressionValue(intent23.putExtra(str23, (Serializable) second23), "putExtra(...)");
                        } else if (second23 instanceof Serializable) {
                            Intrinsics.checkNotNullExpressionValue(intent23.putExtra(str23, (Serializable) second23), "putExtra(...)");
                        } else if (second23 instanceof boolean[]) {
                            Intrinsics.checkNotNullExpressionValue(intent23.putExtra(str23, (boolean[]) second23), "putExtra(...)");
                        } else if (second23 instanceof byte[]) {
                            Intrinsics.checkNotNullExpressionValue(intent23.putExtra(str23, (byte[]) second23), "putExtra(...)");
                        } else if (second23 instanceof short[]) {
                            Intrinsics.checkNotNullExpressionValue(intent23.putExtra(str23, (short[]) second23), "putExtra(...)");
                        } else if (second23 instanceof char[]) {
                            Intrinsics.checkNotNullExpressionValue(intent23.putExtra(str23, (char[]) second23), "putExtra(...)");
                        } else if (second23 instanceof int[]) {
                            Intrinsics.checkNotNullExpressionValue(intent23.putExtra(str23, (int[]) second23), "putExtra(...)");
                        } else if (second23 instanceof long[]) {
                            Intrinsics.checkNotNullExpressionValue(intent23.putExtra(str23, (long[]) second23), "putExtra(...)");
                        } else if (second23 instanceof float[]) {
                            Intrinsics.checkNotNullExpressionValue(intent23.putExtra(str23, (float[]) second23), "putExtra(...)");
                        } else if (second23 instanceof double[]) {
                            Intrinsics.checkNotNullExpressionValue(intent23.putExtra(str23, (double[]) second23), "putExtra(...)");
                        } else if (second23 instanceof Bundle) {
                            Intrinsics.checkNotNullExpressionValue(intent23.putExtra(str23, (Bundle) second23), "putExtra(...)");
                        } else if (second23 instanceof Intent) {
                            Intrinsics.checkNotNullExpressionValue(intent23.putExtra(str23, (Parcelable) second23), "putExtra(...)");
                        } else {
                            Unit unit45 = Unit.a;
                        }
                    }
                }
                Unit unit46 = Unit.a;
                yDateActivity.startActivity(intent23);
                break;
            case 18:
                ArrayList<Pair> arrayList24 = new ArrayList();
                Intent intent24 = new Intent(yDateActivity, (Class<?>) PostureActivity.class);
                for (Pair pair24 : arrayList24) {
                    if (pair24 != null) {
                        String str24 = (String) pair24.getFirst();
                        Object second24 = pair24.getSecond();
                        if (second24 instanceof Integer) {
                            Intrinsics.checkNotNullExpressionValue(intent24.putExtra(str24, ((Number) second24).intValue()), "putExtra(...)");
                        } else if (second24 instanceof Byte) {
                            Intrinsics.checkNotNullExpressionValue(intent24.putExtra(str24, ((Number) second24).byteValue()), "putExtra(...)");
                        } else if (second24 instanceof Character) {
                            Intrinsics.checkNotNullExpressionValue(intent24.putExtra(str24, ((Character) second24).charValue()), "putExtra(...)");
                        } else if (second24 instanceof Short) {
                            Intrinsics.checkNotNullExpressionValue(intent24.putExtra(str24, ((Number) second24).shortValue()), "putExtra(...)");
                        } else if (second24 instanceof Boolean) {
                            Intrinsics.checkNotNullExpressionValue(intent24.putExtra(str24, ((Boolean) second24).booleanValue()), "putExtra(...)");
                        } else if (second24 instanceof Long) {
                            Intrinsics.checkNotNullExpressionValue(intent24.putExtra(str24, ((Number) second24).longValue()), "putExtra(...)");
                        } else if (second24 instanceof Float) {
                            Intrinsics.checkNotNullExpressionValue(intent24.putExtra(str24, ((Number) second24).floatValue()), "putExtra(...)");
                        } else if (second24 instanceof Double) {
                            Intrinsics.checkNotNullExpressionValue(intent24.putExtra(str24, ((Number) second24).doubleValue()), "putExtra(...)");
                        } else if (second24 instanceof String) {
                            Intrinsics.checkNotNullExpressionValue(intent24.putExtra(str24, (String) second24), "putExtra(...)");
                        } else if (second24 instanceof CharSequence) {
                            Intrinsics.checkNotNullExpressionValue(intent24.putExtra(str24, (CharSequence) second24), "putExtra(...)");
                        } else if (second24 instanceof Parcelable) {
                            Intrinsics.checkNotNullExpressionValue(intent24.putExtra(str24, (Parcelable) second24), "putExtra(...)");
                        } else if (second24 instanceof Object[]) {
                            Intrinsics.checkNotNullExpressionValue(intent24.putExtra(str24, (Serializable) second24), "putExtra(...)");
                        } else if (second24 instanceof ArrayList) {
                            Intrinsics.checkNotNullExpressionValue(intent24.putExtra(str24, (Serializable) second24), "putExtra(...)");
                        } else if (second24 instanceof Serializable) {
                            Intrinsics.checkNotNullExpressionValue(intent24.putExtra(str24, (Serializable) second24), "putExtra(...)");
                        } else if (second24 instanceof boolean[]) {
                            Intrinsics.checkNotNullExpressionValue(intent24.putExtra(str24, (boolean[]) second24), "putExtra(...)");
                        } else if (second24 instanceof byte[]) {
                            Intrinsics.checkNotNullExpressionValue(intent24.putExtra(str24, (byte[]) second24), "putExtra(...)");
                        } else if (second24 instanceof short[]) {
                            Intrinsics.checkNotNullExpressionValue(intent24.putExtra(str24, (short[]) second24), "putExtra(...)");
                        } else if (second24 instanceof char[]) {
                            Intrinsics.checkNotNullExpressionValue(intent24.putExtra(str24, (char[]) second24), "putExtra(...)");
                        } else if (second24 instanceof int[]) {
                            Intrinsics.checkNotNullExpressionValue(intent24.putExtra(str24, (int[]) second24), "putExtra(...)");
                        } else if (second24 instanceof long[]) {
                            Intrinsics.checkNotNullExpressionValue(intent24.putExtra(str24, (long[]) second24), "putExtra(...)");
                        } else if (second24 instanceof float[]) {
                            Intrinsics.checkNotNullExpressionValue(intent24.putExtra(str24, (float[]) second24), "putExtra(...)");
                        } else if (second24 instanceof double[]) {
                            Intrinsics.checkNotNullExpressionValue(intent24.putExtra(str24, (double[]) second24), "putExtra(...)");
                        } else if (second24 instanceof Bundle) {
                            Intrinsics.checkNotNullExpressionValue(intent24.putExtra(str24, (Bundle) second24), "putExtra(...)");
                        } else if (second24 instanceof Intent) {
                            Intrinsics.checkNotNullExpressionValue(intent24.putExtra(str24, (Parcelable) second24), "putExtra(...)");
                        } else {
                            Unit unit47 = Unit.a;
                        }
                    }
                }
                Unit unit48 = Unit.a;
                yDateActivity.startActivity(intent24);
                break;
            case 19:
                ArrayList<Pair> arrayList25 = new ArrayList();
                Intent intent25 = new Intent(yDateActivity, (Class<?>) ProteinActivity.class);
                for (Pair pair25 : arrayList25) {
                    if (pair25 != null) {
                        String str25 = (String) pair25.getFirst();
                        Object second25 = pair25.getSecond();
                        if (second25 instanceof Integer) {
                            Intrinsics.checkNotNullExpressionValue(intent25.putExtra(str25, ((Number) second25).intValue()), "putExtra(...)");
                        } else if (second25 instanceof Byte) {
                            Intrinsics.checkNotNullExpressionValue(intent25.putExtra(str25, ((Number) second25).byteValue()), "putExtra(...)");
                        } else if (second25 instanceof Character) {
                            Intrinsics.checkNotNullExpressionValue(intent25.putExtra(str25, ((Character) second25).charValue()), "putExtra(...)");
                        } else if (second25 instanceof Short) {
                            Intrinsics.checkNotNullExpressionValue(intent25.putExtra(str25, ((Number) second25).shortValue()), "putExtra(...)");
                        } else if (second25 instanceof Boolean) {
                            Intrinsics.checkNotNullExpressionValue(intent25.putExtra(str25, ((Boolean) second25).booleanValue()), "putExtra(...)");
                        } else if (second25 instanceof Long) {
                            Intrinsics.checkNotNullExpressionValue(intent25.putExtra(str25, ((Number) second25).longValue()), "putExtra(...)");
                        } else if (second25 instanceof Float) {
                            Intrinsics.checkNotNullExpressionValue(intent25.putExtra(str25, ((Number) second25).floatValue()), "putExtra(...)");
                        } else if (second25 instanceof Double) {
                            Intrinsics.checkNotNullExpressionValue(intent25.putExtra(str25, ((Number) second25).doubleValue()), "putExtra(...)");
                        } else if (second25 instanceof String) {
                            Intrinsics.checkNotNullExpressionValue(intent25.putExtra(str25, (String) second25), "putExtra(...)");
                        } else if (second25 instanceof CharSequence) {
                            Intrinsics.checkNotNullExpressionValue(intent25.putExtra(str25, (CharSequence) second25), "putExtra(...)");
                        } else if (second25 instanceof Parcelable) {
                            Intrinsics.checkNotNullExpressionValue(intent25.putExtra(str25, (Parcelable) second25), "putExtra(...)");
                        } else if (second25 instanceof Object[]) {
                            Intrinsics.checkNotNullExpressionValue(intent25.putExtra(str25, (Serializable) second25), "putExtra(...)");
                        } else if (second25 instanceof ArrayList) {
                            Intrinsics.checkNotNullExpressionValue(intent25.putExtra(str25, (Serializable) second25), "putExtra(...)");
                        } else if (second25 instanceof Serializable) {
                            Intrinsics.checkNotNullExpressionValue(intent25.putExtra(str25, (Serializable) second25), "putExtra(...)");
                        } else if (second25 instanceof boolean[]) {
                            Intrinsics.checkNotNullExpressionValue(intent25.putExtra(str25, (boolean[]) second25), "putExtra(...)");
                        } else if (second25 instanceof byte[]) {
                            Intrinsics.checkNotNullExpressionValue(intent25.putExtra(str25, (byte[]) second25), "putExtra(...)");
                        } else if (second25 instanceof short[]) {
                            Intrinsics.checkNotNullExpressionValue(intent25.putExtra(str25, (short[]) second25), "putExtra(...)");
                        } else if (second25 instanceof char[]) {
                            Intrinsics.checkNotNullExpressionValue(intent25.putExtra(str25, (char[]) second25), "putExtra(...)");
                        } else if (second25 instanceof int[]) {
                            Intrinsics.checkNotNullExpressionValue(intent25.putExtra(str25, (int[]) second25), "putExtra(...)");
                        } else if (second25 instanceof long[]) {
                            Intrinsics.checkNotNullExpressionValue(intent25.putExtra(str25, (long[]) second25), "putExtra(...)");
                        } else if (second25 instanceof float[]) {
                            Intrinsics.checkNotNullExpressionValue(intent25.putExtra(str25, (float[]) second25), "putExtra(...)");
                        } else if (second25 instanceof double[]) {
                            Intrinsics.checkNotNullExpressionValue(intent25.putExtra(str25, (double[]) second25), "putExtra(...)");
                        } else if (second25 instanceof Bundle) {
                            Intrinsics.checkNotNullExpressionValue(intent25.putExtra(str25, (Bundle) second25), "putExtra(...)");
                        } else if (second25 instanceof Intent) {
                            Intrinsics.checkNotNullExpressionValue(intent25.putExtra(str25, (Parcelable) second25), "putExtra(...)");
                        } else {
                            Unit unit49 = Unit.a;
                        }
                    }
                }
                Unit unit50 = Unit.a;
                yDateActivity.startActivity(intent25);
                break;
            case 20:
                ArrayList<Pair> arrayList26 = new ArrayList();
                Intent intent26 = new Intent(yDateActivity, (Class<?>) RecoveryActivity.class);
                for (Pair pair26 : arrayList26) {
                    if (pair26 != null) {
                        String str26 = (String) pair26.getFirst();
                        Object second26 = pair26.getSecond();
                        if (second26 instanceof Integer) {
                            Intrinsics.checkNotNullExpressionValue(intent26.putExtra(str26, ((Number) second26).intValue()), "putExtra(...)");
                        } else if (second26 instanceof Byte) {
                            Intrinsics.checkNotNullExpressionValue(intent26.putExtra(str26, ((Number) second26).byteValue()), "putExtra(...)");
                        } else if (second26 instanceof Character) {
                            Intrinsics.checkNotNullExpressionValue(intent26.putExtra(str26, ((Character) second26).charValue()), "putExtra(...)");
                        } else if (second26 instanceof Short) {
                            Intrinsics.checkNotNullExpressionValue(intent26.putExtra(str26, ((Number) second26).shortValue()), "putExtra(...)");
                        } else if (second26 instanceof Boolean) {
                            Intrinsics.checkNotNullExpressionValue(intent26.putExtra(str26, ((Boolean) second26).booleanValue()), "putExtra(...)");
                        } else if (second26 instanceof Long) {
                            Intrinsics.checkNotNullExpressionValue(intent26.putExtra(str26, ((Number) second26).longValue()), "putExtra(...)");
                        } else if (second26 instanceof Float) {
                            Intrinsics.checkNotNullExpressionValue(intent26.putExtra(str26, ((Number) second26).floatValue()), "putExtra(...)");
                        } else if (second26 instanceof Double) {
                            Intrinsics.checkNotNullExpressionValue(intent26.putExtra(str26, ((Number) second26).doubleValue()), "putExtra(...)");
                        } else if (second26 instanceof String) {
                            Intrinsics.checkNotNullExpressionValue(intent26.putExtra(str26, (String) second26), "putExtra(...)");
                        } else if (second26 instanceof CharSequence) {
                            Intrinsics.checkNotNullExpressionValue(intent26.putExtra(str26, (CharSequence) second26), "putExtra(...)");
                        } else if (second26 instanceof Parcelable) {
                            Intrinsics.checkNotNullExpressionValue(intent26.putExtra(str26, (Parcelable) second26), "putExtra(...)");
                        } else if (second26 instanceof Object[]) {
                            Intrinsics.checkNotNullExpressionValue(intent26.putExtra(str26, (Serializable) second26), "putExtra(...)");
                        } else if (second26 instanceof ArrayList) {
                            Intrinsics.checkNotNullExpressionValue(intent26.putExtra(str26, (Serializable) second26), "putExtra(...)");
                        } else if (second26 instanceof Serializable) {
                            Intrinsics.checkNotNullExpressionValue(intent26.putExtra(str26, (Serializable) second26), "putExtra(...)");
                        } else if (second26 instanceof boolean[]) {
                            Intrinsics.checkNotNullExpressionValue(intent26.putExtra(str26, (boolean[]) second26), "putExtra(...)");
                        } else if (second26 instanceof byte[]) {
                            Intrinsics.checkNotNullExpressionValue(intent26.putExtra(str26, (byte[]) second26), "putExtra(...)");
                        } else if (second26 instanceof short[]) {
                            Intrinsics.checkNotNullExpressionValue(intent26.putExtra(str26, (short[]) second26), "putExtra(...)");
                        } else if (second26 instanceof char[]) {
                            Intrinsics.checkNotNullExpressionValue(intent26.putExtra(str26, (char[]) second26), "putExtra(...)");
                        } else if (second26 instanceof int[]) {
                            Intrinsics.checkNotNullExpressionValue(intent26.putExtra(str26, (int[]) second26), "putExtra(...)");
                        } else if (second26 instanceof long[]) {
                            Intrinsics.checkNotNullExpressionValue(intent26.putExtra(str26, (long[]) second26), "putExtra(...)");
                        } else if (second26 instanceof float[]) {
                            Intrinsics.checkNotNullExpressionValue(intent26.putExtra(str26, (float[]) second26), "putExtra(...)");
                        } else if (second26 instanceof double[]) {
                            Intrinsics.checkNotNullExpressionValue(intent26.putExtra(str26, (double[]) second26), "putExtra(...)");
                        } else if (second26 instanceof Bundle) {
                            Intrinsics.checkNotNullExpressionValue(intent26.putExtra(str26, (Bundle) second26), "putExtra(...)");
                        } else if (second26 instanceof Intent) {
                            Intrinsics.checkNotNullExpressionValue(intent26.putExtra(str26, (Parcelable) second26), "putExtra(...)");
                        } else {
                            Unit unit51 = Unit.a;
                        }
                    }
                }
                Unit unit52 = Unit.a;
                yDateActivity.startActivity(intent26);
                break;
            case 21:
                ArrayList<Pair> arrayList27 = new ArrayList();
                Intent intent27 = new Intent(yDateActivity, (Class<?>) RestAcActivity.class);
                for (Pair pair27 : arrayList27) {
                    if (pair27 != null) {
                        String str27 = (String) pair27.getFirst();
                        Object second27 = pair27.getSecond();
                        if (second27 instanceof Integer) {
                            Intrinsics.checkNotNullExpressionValue(intent27.putExtra(str27, ((Number) second27).intValue()), "putExtra(...)");
                        } else if (second27 instanceof Byte) {
                            Intrinsics.checkNotNullExpressionValue(intent27.putExtra(str27, ((Number) second27).byteValue()), "putExtra(...)");
                        } else if (second27 instanceof Character) {
                            Intrinsics.checkNotNullExpressionValue(intent27.putExtra(str27, ((Character) second27).charValue()), "putExtra(...)");
                        } else if (second27 instanceof Short) {
                            Intrinsics.checkNotNullExpressionValue(intent27.putExtra(str27, ((Number) second27).shortValue()), "putExtra(...)");
                        } else if (second27 instanceof Boolean) {
                            Intrinsics.checkNotNullExpressionValue(intent27.putExtra(str27, ((Boolean) second27).booleanValue()), "putExtra(...)");
                        } else if (second27 instanceof Long) {
                            Intrinsics.checkNotNullExpressionValue(intent27.putExtra(str27, ((Number) second27).longValue()), "putExtra(...)");
                        } else if (second27 instanceof Float) {
                            Intrinsics.checkNotNullExpressionValue(intent27.putExtra(str27, ((Number) second27).floatValue()), "putExtra(...)");
                        } else if (second27 instanceof Double) {
                            Intrinsics.checkNotNullExpressionValue(intent27.putExtra(str27, ((Number) second27).doubleValue()), "putExtra(...)");
                        } else if (second27 instanceof String) {
                            Intrinsics.checkNotNullExpressionValue(intent27.putExtra(str27, (String) second27), "putExtra(...)");
                        } else if (second27 instanceof CharSequence) {
                            Intrinsics.checkNotNullExpressionValue(intent27.putExtra(str27, (CharSequence) second27), "putExtra(...)");
                        } else if (second27 instanceof Parcelable) {
                            Intrinsics.checkNotNullExpressionValue(intent27.putExtra(str27, (Parcelable) second27), "putExtra(...)");
                        } else if (second27 instanceof Object[]) {
                            Intrinsics.checkNotNullExpressionValue(intent27.putExtra(str27, (Serializable) second27), "putExtra(...)");
                        } else if (second27 instanceof ArrayList) {
                            Intrinsics.checkNotNullExpressionValue(intent27.putExtra(str27, (Serializable) second27), "putExtra(...)");
                        } else if (second27 instanceof Serializable) {
                            Intrinsics.checkNotNullExpressionValue(intent27.putExtra(str27, (Serializable) second27), "putExtra(...)");
                        } else if (second27 instanceof boolean[]) {
                            Intrinsics.checkNotNullExpressionValue(intent27.putExtra(str27, (boolean[]) second27), "putExtra(...)");
                        } else if (second27 instanceof byte[]) {
                            Intrinsics.checkNotNullExpressionValue(intent27.putExtra(str27, (byte[]) second27), "putExtra(...)");
                        } else if (second27 instanceof short[]) {
                            Intrinsics.checkNotNullExpressionValue(intent27.putExtra(str27, (short[]) second27), "putExtra(...)");
                        } else if (second27 instanceof char[]) {
                            Intrinsics.checkNotNullExpressionValue(intent27.putExtra(str27, (char[]) second27), "putExtra(...)");
                        } else if (second27 instanceof int[]) {
                            Intrinsics.checkNotNullExpressionValue(intent27.putExtra(str27, (int[]) second27), "putExtra(...)");
                        } else if (second27 instanceof long[]) {
                            Intrinsics.checkNotNullExpressionValue(intent27.putExtra(str27, (long[]) second27), "putExtra(...)");
                        } else if (second27 instanceof float[]) {
                            Intrinsics.checkNotNullExpressionValue(intent27.putExtra(str27, (float[]) second27), "putExtra(...)");
                        } else if (second27 instanceof double[]) {
                            Intrinsics.checkNotNullExpressionValue(intent27.putExtra(str27, (double[]) second27), "putExtra(...)");
                        } else if (second27 instanceof Bundle) {
                            Intrinsics.checkNotNullExpressionValue(intent27.putExtra(str27, (Bundle) second27), "putExtra(...)");
                        } else if (second27 instanceof Intent) {
                            Intrinsics.checkNotNullExpressionValue(intent27.putExtra(str27, (Parcelable) second27), "putExtra(...)");
                        } else {
                            Unit unit53 = Unit.a;
                        }
                    }
                }
                Unit unit54 = Unit.a;
                yDateActivity.startActivity(intent27);
                break;
            case 22:
                ArrayList<Pair> arrayList28 = new ArrayList();
                Intent intent28 = new Intent(yDateActivity, (Class<?>) RowingActivity.class);
                for (Pair pair28 : arrayList28) {
                    if (pair28 != null) {
                        String str28 = (String) pair28.getFirst();
                        Object second28 = pair28.getSecond();
                        if (second28 instanceof Integer) {
                            Intrinsics.checkNotNullExpressionValue(intent28.putExtra(str28, ((Number) second28).intValue()), "putExtra(...)");
                        } else if (second28 instanceof Byte) {
                            Intrinsics.checkNotNullExpressionValue(intent28.putExtra(str28, ((Number) second28).byteValue()), "putExtra(...)");
                        } else if (second28 instanceof Character) {
                            Intrinsics.checkNotNullExpressionValue(intent28.putExtra(str28, ((Character) second28).charValue()), "putExtra(...)");
                        } else if (second28 instanceof Short) {
                            Intrinsics.checkNotNullExpressionValue(intent28.putExtra(str28, ((Number) second28).shortValue()), "putExtra(...)");
                        } else if (second28 instanceof Boolean) {
                            Intrinsics.checkNotNullExpressionValue(intent28.putExtra(str28, ((Boolean) second28).booleanValue()), "putExtra(...)");
                        } else if (second28 instanceof Long) {
                            Intrinsics.checkNotNullExpressionValue(intent28.putExtra(str28, ((Number) second28).longValue()), "putExtra(...)");
                        } else if (second28 instanceof Float) {
                            Intrinsics.checkNotNullExpressionValue(intent28.putExtra(str28, ((Number) second28).floatValue()), "putExtra(...)");
                        } else if (second28 instanceof Double) {
                            Intrinsics.checkNotNullExpressionValue(intent28.putExtra(str28, ((Number) second28).doubleValue()), "putExtra(...)");
                        } else if (second28 instanceof String) {
                            Intrinsics.checkNotNullExpressionValue(intent28.putExtra(str28, (String) second28), "putExtra(...)");
                        } else if (second28 instanceof CharSequence) {
                            Intrinsics.checkNotNullExpressionValue(intent28.putExtra(str28, (CharSequence) second28), "putExtra(...)");
                        } else if (second28 instanceof Parcelable) {
                            Intrinsics.checkNotNullExpressionValue(intent28.putExtra(str28, (Parcelable) second28), "putExtra(...)");
                        } else if (second28 instanceof Object[]) {
                            Intrinsics.checkNotNullExpressionValue(intent28.putExtra(str28, (Serializable) second28), "putExtra(...)");
                        } else if (second28 instanceof ArrayList) {
                            Intrinsics.checkNotNullExpressionValue(intent28.putExtra(str28, (Serializable) second28), "putExtra(...)");
                        } else if (second28 instanceof Serializable) {
                            Intrinsics.checkNotNullExpressionValue(intent28.putExtra(str28, (Serializable) second28), "putExtra(...)");
                        } else if (second28 instanceof boolean[]) {
                            Intrinsics.checkNotNullExpressionValue(intent28.putExtra(str28, (boolean[]) second28), "putExtra(...)");
                        } else if (second28 instanceof byte[]) {
                            Intrinsics.checkNotNullExpressionValue(intent28.putExtra(str28, (byte[]) second28), "putExtra(...)");
                        } else if (second28 instanceof short[]) {
                            Intrinsics.checkNotNullExpressionValue(intent28.putExtra(str28, (short[]) second28), "putExtra(...)");
                        } else if (second28 instanceof char[]) {
                            Intrinsics.checkNotNullExpressionValue(intent28.putExtra(str28, (char[]) second28), "putExtra(...)");
                        } else if (second28 instanceof int[]) {
                            Intrinsics.checkNotNullExpressionValue(intent28.putExtra(str28, (int[]) second28), "putExtra(...)");
                        } else if (second28 instanceof long[]) {
                            Intrinsics.checkNotNullExpressionValue(intent28.putExtra(str28, (long[]) second28), "putExtra(...)");
                        } else if (second28 instanceof float[]) {
                            Intrinsics.checkNotNullExpressionValue(intent28.putExtra(str28, (float[]) second28), "putExtra(...)");
                        } else if (second28 instanceof double[]) {
                            Intrinsics.checkNotNullExpressionValue(intent28.putExtra(str28, (double[]) second28), "putExtra(...)");
                        } else if (second28 instanceof Bundle) {
                            Intrinsics.checkNotNullExpressionValue(intent28.putExtra(str28, (Bundle) second28), "putExtra(...)");
                        } else if (second28 instanceof Intent) {
                            Intrinsics.checkNotNullExpressionValue(intent28.putExtra(str28, (Parcelable) second28), "putExtra(...)");
                        } else {
                            Unit unit55 = Unit.a;
                        }
                    }
                }
                Unit unit56 = Unit.a;
                yDateActivity.startActivity(intent28);
                break;
            case 23:
                ArrayList<Pair> arrayList29 = new ArrayList();
                Intent intent29 = new Intent(yDateActivity, (Class<?>) SodiumActivity.class);
                for (Pair pair29 : arrayList29) {
                    if (pair29 != null) {
                        String str29 = (String) pair29.getFirst();
                        Object second29 = pair29.getSecond();
                        if (second29 instanceof Integer) {
                            Intrinsics.checkNotNullExpressionValue(intent29.putExtra(str29, ((Number) second29).intValue()), "putExtra(...)");
                        } else if (second29 instanceof Byte) {
                            Intrinsics.checkNotNullExpressionValue(intent29.putExtra(str29, ((Number) second29).byteValue()), "putExtra(...)");
                        } else if (second29 instanceof Character) {
                            Intrinsics.checkNotNullExpressionValue(intent29.putExtra(str29, ((Character) second29).charValue()), "putExtra(...)");
                        } else if (second29 instanceof Short) {
                            Intrinsics.checkNotNullExpressionValue(intent29.putExtra(str29, ((Number) second29).shortValue()), "putExtra(...)");
                        } else if (second29 instanceof Boolean) {
                            Intrinsics.checkNotNullExpressionValue(intent29.putExtra(str29, ((Boolean) second29).booleanValue()), "putExtra(...)");
                        } else if (second29 instanceof Long) {
                            Intrinsics.checkNotNullExpressionValue(intent29.putExtra(str29, ((Number) second29).longValue()), "putExtra(...)");
                        } else if (second29 instanceof Float) {
                            Intrinsics.checkNotNullExpressionValue(intent29.putExtra(str29, ((Number) second29).floatValue()), "putExtra(...)");
                        } else if (second29 instanceof Double) {
                            Intrinsics.checkNotNullExpressionValue(intent29.putExtra(str29, ((Number) second29).doubleValue()), "putExtra(...)");
                        } else if (second29 instanceof String) {
                            Intrinsics.checkNotNullExpressionValue(intent29.putExtra(str29, (String) second29), "putExtra(...)");
                        } else if (second29 instanceof CharSequence) {
                            Intrinsics.checkNotNullExpressionValue(intent29.putExtra(str29, (CharSequence) second29), "putExtra(...)");
                        } else if (second29 instanceof Parcelable) {
                            Intrinsics.checkNotNullExpressionValue(intent29.putExtra(str29, (Parcelable) second29), "putExtra(...)");
                        } else if (second29 instanceof Object[]) {
                            Intrinsics.checkNotNullExpressionValue(intent29.putExtra(str29, (Serializable) second29), "putExtra(...)");
                        } else if (second29 instanceof ArrayList) {
                            Intrinsics.checkNotNullExpressionValue(intent29.putExtra(str29, (Serializable) second29), "putExtra(...)");
                        } else if (second29 instanceof Serializable) {
                            Intrinsics.checkNotNullExpressionValue(intent29.putExtra(str29, (Serializable) second29), "putExtra(...)");
                        } else if (second29 instanceof boolean[]) {
                            Intrinsics.checkNotNullExpressionValue(intent29.putExtra(str29, (boolean[]) second29), "putExtra(...)");
                        } else if (second29 instanceof byte[]) {
                            Intrinsics.checkNotNullExpressionValue(intent29.putExtra(str29, (byte[]) second29), "putExtra(...)");
                        } else if (second29 instanceof short[]) {
                            Intrinsics.checkNotNullExpressionValue(intent29.putExtra(str29, (short[]) second29), "putExtra(...)");
                        } else if (second29 instanceof char[]) {
                            Intrinsics.checkNotNullExpressionValue(intent29.putExtra(str29, (char[]) second29), "putExtra(...)");
                        } else if (second29 instanceof int[]) {
                            Intrinsics.checkNotNullExpressionValue(intent29.putExtra(str29, (int[]) second29), "putExtra(...)");
                        } else if (second29 instanceof long[]) {
                            Intrinsics.checkNotNullExpressionValue(intent29.putExtra(str29, (long[]) second29), "putExtra(...)");
                        } else if (second29 instanceof float[]) {
                            Intrinsics.checkNotNullExpressionValue(intent29.putExtra(str29, (float[]) second29), "putExtra(...)");
                        } else if (second29 instanceof double[]) {
                            Intrinsics.checkNotNullExpressionValue(intent29.putExtra(str29, (double[]) second29), "putExtra(...)");
                        } else if (second29 instanceof Bundle) {
                            Intrinsics.checkNotNullExpressionValue(intent29.putExtra(str29, (Bundle) second29), "putExtra(...)");
                        } else if (second29 instanceof Intent) {
                            Intrinsics.checkNotNullExpressionValue(intent29.putExtra(str29, (Parcelable) second29), "putExtra(...)");
                        } else {
                            Unit unit57 = Unit.a;
                        }
                    }
                }
                Unit unit58 = Unit.a;
                yDateActivity.startActivity(intent29);
                break;
        }
    }
}
