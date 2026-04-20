package com.oudmon.ble.base.communication.req;

import android.util.Log;
import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.communication.entity.StartEndTimeEntity;
import com.oudmon.ble.base.communication.utils.BLEDataFormatUtils;
import com.oudmon.ble.base.communication.utils.ByteUtil;

/* JADX INFO: loaded from: classes4.dex */
public class MuslimRemindReq extends MixtureReq {
    public byte[] c;

    public MuslimRemindReq(boolean z, int i) {
        super((byte) 82);
        this.c = new byte[]{(byte) (z ? 1 : 2), 1, (byte) i};
    }

    @Override // com.oudmon.ble.base.communication.req.MixtureReq, com.oudmon.ble.base.communication.req.BaseReqCmd
    public byte[] getSubData() {
        XLog.i("慕斯林闹钟参数：" + ByteUtil.bytesToString(this.c));
        return this.c;
    }

    public MuslimRemindReq(boolean z) {
        super((byte) 82);
        this.c = new byte[]{(byte) (z ? 1 : 2), 2};
    }

    public MuslimRemindReq() {
        super((byte) 82);
        this.c = new byte[]{1, 3};
    }

    public MuslimRemindReq(StartEndTimeEntity startEndTimeEntity, boolean z, byte b, int i) {
        super((byte) 82);
        if (i != 60 && i != 120 && i != 180) {
            Log.i("Jxr35", "时间周期参数错误，已调整为正常的60s，原参数为: " + i);
            i = 120;
        }
        this.c = new byte[]{2, 2, BLEDataFormatUtils.decimalToBCD(startEndTimeEntity.getStartHour()), BLEDataFormatUtils.decimalToBCD(startEndTimeEntity.getStartMinute()), BLEDataFormatUtils.decimalToBCD(startEndTimeEntity.getEndHour()), BLEDataFormatUtils.decimalToBCD(startEndTimeEntity.getEndMinute()), z ? (byte) 1 : (byte) 0, b, (byte) i};
    }

    public MuslimRemindReq(int i, int i2, int i3, int i4, int i5, int i6) {
        super((byte) 82);
        this.c = new byte[]{2, 1, (byte) i, (byte) i2, (byte) i3, (byte) i4, ByteUtil.int2byte(i5), ByteUtil.int2byte(i6)};
    }

    public MuslimRemindReq(int i, int i2) {
        super((byte) 82);
        this.c = new byte[]{2, 3, (byte) i, (byte) i2};
    }
}
