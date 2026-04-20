package com.qcwireless.smart.ui.friends.util;

import com.elvishew.xlog.XLog;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.friends.model.LoveLevelModel;
import com.realsil.sdk.core.bluetooth.scanner.ExtendedBluetoothDevice;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001\u001a\u000e\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0006\u001a\u000e\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0001\u001a\u000e\u0010\t\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0001\u001a\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0006\u001a\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006¨\u0006\u0010"}, d2 = {"calculateMinuteDifference", "", "st", "et", "getDaysDifference", "startTime", "", "getLoveLevelIcon", "level", "getLoveLevelIconUn", "getStartLoversLevelModel", "Lcom/qcwireless/smart/ui/friends/model/LoveLevelModel;", "isSameDay", "", "time1", "time2", "app_QRingRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFriendUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FriendUtil.kt\ncom/qcwireless/smart/ui/friends/util/FriendUtilKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,173:1\n1#2:174\n*E\n"})
public final class FriendUtilKt {
    public static final int calculateMinuteDifference(int i, int i2) {
        return i > i2 ? ((i + 1440) - i2) / 60 : (i2 - i) / 60;
    }

    public static final int getDaysDifference(long j) {
        Calendar calendar = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
        Calendar calendar2 = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar2, "getInstance(...)");
        calendar2.setTimeInMillis(j);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        calendar2.set(11, 0);
        calendar2.set(12, 0);
        calendar2.set(13, 0);
        calendar2.set(14, 0);
        return ((int) ((calendar.getTimeInMillis() - calendar2.getTimeInMillis()) / ((long) 86400000))) + 1;
    }

    public static final int getLoveLevelIcon(int i) {
        switch (i) {
            case 2:
                return R.mipmap.ic_level_2;
            case 3:
                return R.mipmap.ic_level_3;
            case 4:
                return R.mipmap.ic_level_4;
            case 5:
                return R.mipmap.ic_level_5;
            case 6:
                return R.mipmap.ic_level_6;
            case 7:
                return R.mipmap.ic_level_7;
            case 8:
                return R.mipmap.ic_level_8;
            case 9:
                return R.mipmap.ic_level_9;
            case 10:
                return R.mipmap.ic_level_10;
            default:
                return R.mipmap.ic_level_1;
        }
    }

    public static final int getLoveLevelIconUn(int i) {
        switch (i) {
            case 3:
                return R.mipmap.ic_level_3_un;
            case 4:
                return R.mipmap.ic_level_4_un;
            case 5:
                return R.mipmap.ic_level_5_un;
            case 6:
                return R.mipmap.ic_level_6_un;
            case 7:
                return R.mipmap.ic_level_7_un;
            case 8:
                return R.mipmap.ic_level_8_un;
            case 9:
                return R.mipmap.ic_level_9_un;
            case 10:
                return R.mipmap.ic_level_10_un;
            default:
                return R.mipmap.ic_level_2_un;
        }
    }

    @NotNull
    public static final LoveLevelModel getStartLoversLevelModel(long j) {
        int daysDifference = getDaysDifference(j);
        LoveLevelModel loveLevelModel = new LoveLevelModel(1, 0);
        if (daysDifference >= 2500) {
            loveLevelModel.setLevel(10);
            loveLevelModel.setProgress(100);
        } else if (daysDifference >= 2000) {
            loveLevelModel.setLevel(9);
            loveLevelModel.setProgress((int) (((daysDifference - 2000) / 500.0f) * 100));
        } else if (daysDifference >= 1500) {
            loveLevelModel.setLevel(8);
            loveLevelModel.setProgress((int) (((daysDifference - 1500) / 500.0f) * 100));
        } else if (daysDifference >= 1000) {
            loveLevelModel.setLevel(7);
            loveLevelModel.setProgress((int) (((daysDifference + ExtendedBluetoothDevice.NO_RSSI) / 500.0f) * 100));
        } else if (daysDifference >= 500) {
            loveLevelModel.setLevel(6);
            loveLevelModel.setProgress((int) (((daysDifference - 500) / 500.0f) * 100));
        } else if (daysDifference >= 200) {
            loveLevelModel.setLevel(5);
            loveLevelModel.setProgress((int) (((daysDifference - 200) / 300.0f) * 100));
        } else if (daysDifference >= 100) {
            loveLevelModel.setLevel(4);
            loveLevelModel.setProgress((int) (((daysDifference - 100) / 100.0f) * 100));
        } else if (daysDifference >= 50) {
            loveLevelModel.setLevel(3);
            loveLevelModel.setProgress((int) (((daysDifference - 50) / 50.0f) * 100));
        } else if (daysDifference >= 20) {
            loveLevelModel.setLevel(2);
            loveLevelModel.setProgress((int) (((daysDifference - 20) / 30.0f) * 100));
        } else {
            loveLevelModel.setLevel(1);
            loveLevelModel.setProgress((int) ((daysDifference / 20.0f) * 100));
        }
        XLog.i("在一起days:" + daysDifference + "，当前等级:" + loveLevelModel.getLevel() + ",距离下一级：" + loveLevelModel.getProgress() + "%");
        return loveLevelModel;
    }

    public static final boolean isSameDay(long j, long j2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(j2);
        return calendar.get(1) == calendar2.get(1) && calendar.get(2) == calendar2.get(2) && calendar.get(5) == calendar2.get(5);
    }
}
