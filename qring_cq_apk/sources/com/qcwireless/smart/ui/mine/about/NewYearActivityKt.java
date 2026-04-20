package com.qcwireless.smart.ui.mine.about;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import com.qcwireless.smart.ui.newy.activity.AerobicsActivity;
import com.qcwireless.smart.ui.newy.activity.BurpeesActivity;
import com.qcwireless.smart.ui.newy.activity.CardioActivity;
import com.qcwireless.smart.ui.newy.activity.CyclingActivity;
import com.qcwireless.smart.ui.newy.activity.ExerciseActivity;
import com.qcwireless.smart.ui.newy.activity.HIITActivity;
import com.qcwireless.smart.ui.newy.activity.HikingActivity;
import com.qcwireless.smart.ui.newy.activity.JoggingActivity;
import com.qcwireless.smart.ui.newy.activity.JumpActivity;
import com.qcwireless.smart.ui.newy.activity.MarathonActivity;
import com.qcwireless.smart.ui.newy.activity.PilatesActivity;
import com.qcwireless.smart.ui.newy.activity.PlankActivity;
import com.qcwireless.smart.ui.newy.activity.PushUpsActivity;
import com.qcwireless.smart.ui.newy.activity.RunningActivity;
import com.qcwireless.smart.ui.newy.activity.SprintActivity;
import com.qcwireless.smart.ui.newy.activity.SquatsActivity;
import com.qcwireless.smart.ui.newy.activity.StretchingActivity;
import com.qcwireless.smart.ui.newy.activity.SwimmingActivity;
import com.qcwireless.smart.ui.newy.activity.WeightliftingActivity;
import com.qcwireless.smart.ui.newy.activity.YogGoActivity;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0002¨\u0006\u0005"}, d2 = {"openActivity", "", "Lcom/qcwireless/smart/ui/mine/about/NewYearActivity;", "index", "", "app_QRingRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNewYearActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewYearActivity.kt\ncom/qcwireless/smart/ui/mine/about/NewYearActivityKt\n+ 2 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,104:1\n16#2,9:105\n25#2,2:115\n86#2,38:117\n27#2:155\n16#2,9:156\n25#2,2:166\n86#2,38:168\n27#2:206\n16#2,9:207\n25#2,2:217\n86#2,38:219\n27#2:257\n16#2,9:258\n25#2,2:268\n86#2,38:270\n27#2:308\n16#2,9:309\n25#2,2:319\n86#2,38:321\n27#2:359\n16#2,9:360\n25#2,2:370\n86#2,38:372\n27#2:410\n16#2,9:411\n25#2,2:421\n86#2,38:423\n27#2:461\n16#2,9:462\n25#2,2:472\n86#2,38:474\n27#2:512\n16#2,9:513\n25#2,2:523\n86#2,38:525\n27#2:563\n16#2,9:564\n25#2,2:574\n86#2,38:576\n27#2:614\n16#2,9:615\n25#2,2:625\n86#2,38:627\n27#2:665\n16#2,9:666\n25#2,2:676\n86#2,38:678\n27#2:716\n16#2,9:717\n25#2,2:727\n86#2,38:729\n27#2:767\n16#2,9:768\n25#2,2:778\n86#2,38:780\n27#2:818\n16#2,9:819\n25#2,2:829\n86#2,38:831\n27#2:869\n16#2,9:870\n25#2,2:880\n86#2,38:882\n27#2:920\n16#2,9:921\n25#2,2:931\n86#2,38:933\n27#2:971\n16#2,9:972\n25#2,2:982\n86#2,38:984\n27#2:1022\n16#2,9:1023\n25#2,2:1033\n86#2,38:1035\n27#2:1073\n16#2,9:1074\n25#2,2:1084\n86#2,38:1086\n27#2:1124\n1#3:114\n1#3:165\n1#3:216\n1#3:267\n1#3:318\n1#3:369\n1#3:420\n1#3:471\n1#3:522\n1#3:573\n1#3:624\n1#3:675\n1#3:726\n1#3:777\n1#3:828\n1#3:879\n1#3:930\n1#3:981\n1#3:1032\n1#3:1083\n*S KotlinDebug\n*F\n+ 1 NewYearActivity.kt\ncom/qcwireless/smart/ui/mine/about/NewYearActivityKt\n*L\n81#1:105,9\n81#1:115,2\n81#1:117,38\n81#1:155\n82#1:156,9\n82#1:166,2\n82#1:168,38\n82#1:206\n83#1:207,9\n83#1:217,2\n83#1:219,38\n83#1:257\n84#1:258,9\n84#1:268,2\n84#1:270,38\n84#1:308\n85#1:309,9\n85#1:319,2\n85#1:321,38\n85#1:359\n86#1:360,9\n86#1:370,2\n86#1:372,38\n86#1:410\n87#1:411,9\n87#1:421,2\n87#1:423,38\n87#1:461\n88#1:462,9\n88#1:472,2\n88#1:474,38\n88#1:512\n89#1:513,9\n89#1:523,2\n89#1:525,38\n89#1:563\n90#1:564,9\n90#1:574,2\n90#1:576,38\n90#1:614\n91#1:615,9\n91#1:625,2\n91#1:627,38\n91#1:665\n92#1:666,9\n92#1:676,2\n92#1:678,38\n92#1:716\n93#1:717,9\n93#1:727,2\n93#1:729,38\n93#1:767\n94#1:768,9\n94#1:778,2\n94#1:780,38\n94#1:818\n95#1:819,9\n95#1:829,2\n95#1:831,38\n95#1:869\n96#1:870,9\n96#1:880,2\n96#1:882,38\n96#1:920\n97#1:921,9\n97#1:931,2\n97#1:933,38\n97#1:971\n98#1:972,9\n98#1:982,2\n98#1:984,38\n98#1:1022\n99#1:1023,9\n99#1:1033,2\n99#1:1035,38\n99#1:1073\n100#1:1074,9\n100#1:1084,2\n100#1:1086,38\n100#1:1124\n81#1:114\n82#1:165\n83#1:216\n84#1:267\n85#1:318\n86#1:369\n87#1:420\n88#1:471\n89#1:522\n90#1:573\n91#1:624\n92#1:675\n93#1:726\n94#1:777\n95#1:828\n96#1:879\n97#1:930\n98#1:981\n99#1:1032\n100#1:1083\n*E\n"})
public final class NewYearActivityKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void openActivity(NewYearActivity newYearActivity, int i) {
        switch (i) {
            case 0:
                ArrayList<Pair> arrayList = new ArrayList();
                Intent intent = new Intent(newYearActivity, (Class<?>) AerobicsActivity.class);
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
                newYearActivity.startActivity(intent);
                break;
            case 1:
                ArrayList<Pair> arrayList2 = new ArrayList();
                Intent intent2 = new Intent(newYearActivity, (Class<?>) BurpeesActivity.class);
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
                newYearActivity.startActivity(intent2);
                break;
            case 2:
                ArrayList<Pair> arrayList3 = new ArrayList();
                Intent intent3 = new Intent(newYearActivity, (Class<?>) CardioActivity.class);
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
                newYearActivity.startActivity(intent3);
                break;
            case 3:
                ArrayList<Pair> arrayList4 = new ArrayList();
                Intent intent4 = new Intent(newYearActivity, (Class<?>) CyclingActivity.class);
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
                newYearActivity.startActivity(intent4);
                break;
            case 4:
                ArrayList<Pair> arrayList5 = new ArrayList();
                Intent intent5 = new Intent(newYearActivity, (Class<?>) ExerciseActivity.class);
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
                newYearActivity.startActivity(intent5);
                break;
            case 5:
                ArrayList<Pair> arrayList6 = new ArrayList();
                Intent intent6 = new Intent(newYearActivity, (Class<?>) HIITActivity.class);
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
                newYearActivity.startActivity(intent6);
                break;
            case 6:
                ArrayList<Pair> arrayList7 = new ArrayList();
                Intent intent7 = new Intent(newYearActivity, (Class<?>) HikingActivity.class);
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
                newYearActivity.startActivity(intent7);
                break;
            case 7:
                ArrayList<Pair> arrayList8 = new ArrayList();
                Intent intent8 = new Intent(newYearActivity, (Class<?>) JoggingActivity.class);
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
                newYearActivity.startActivity(intent8);
                break;
            case 8:
                ArrayList<Pair> arrayList9 = new ArrayList();
                Intent intent9 = new Intent(newYearActivity, (Class<?>) JumpActivity.class);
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
                newYearActivity.startActivity(intent9);
                break;
            case 9:
                ArrayList<Pair> arrayList10 = new ArrayList();
                Intent intent10 = new Intent(newYearActivity, (Class<?>) MarathonActivity.class);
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
                newYearActivity.startActivity(intent10);
                break;
            case 10:
                ArrayList<Pair> arrayList11 = new ArrayList();
                Intent intent11 = new Intent(newYearActivity, (Class<?>) PilatesActivity.class);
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
                newYearActivity.startActivity(intent11);
                break;
            case 11:
                ArrayList<Pair> arrayList12 = new ArrayList();
                Intent intent12 = new Intent(newYearActivity, (Class<?>) PlankActivity.class);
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
                newYearActivity.startActivity(intent12);
                break;
            case 12:
                ArrayList<Pair> arrayList13 = new ArrayList();
                Intent intent13 = new Intent(newYearActivity, (Class<?>) PushUpsActivity.class);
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
                newYearActivity.startActivity(intent13);
                break;
            case 13:
                ArrayList<Pair> arrayList14 = new ArrayList();
                Intent intent14 = new Intent(newYearActivity, (Class<?>) RunningActivity.class);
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
                newYearActivity.startActivity(intent14);
                break;
            case 14:
                ArrayList<Pair> arrayList15 = new ArrayList();
                Intent intent15 = new Intent(newYearActivity, (Class<?>) SprintActivity.class);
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
                newYearActivity.startActivity(intent15);
                break;
            case 15:
                ArrayList<Pair> arrayList16 = new ArrayList();
                Intent intent16 = new Intent(newYearActivity, (Class<?>) SquatsActivity.class);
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
                newYearActivity.startActivity(intent16);
                break;
            case 16:
                ArrayList<Pair> arrayList17 = new ArrayList();
                Intent intent17 = new Intent(newYearActivity, (Class<?>) StretchingActivity.class);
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
                newYearActivity.startActivity(intent17);
                break;
            case 17:
                ArrayList<Pair> arrayList18 = new ArrayList();
                Intent intent18 = new Intent(newYearActivity, (Class<?>) SwimmingActivity.class);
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
                newYearActivity.startActivity(intent18);
                break;
            case 18:
                ArrayList<Pair> arrayList19 = new ArrayList();
                Intent intent19 = new Intent(newYearActivity, (Class<?>) WeightliftingActivity.class);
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
                newYearActivity.startActivity(intent19);
                break;
            case 19:
                ArrayList<Pair> arrayList20 = new ArrayList();
                Intent intent20 = new Intent(newYearActivity, (Class<?>) YogGoActivity.class);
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
                newYearActivity.startActivity(intent20);
                break;
        }
    }
}
