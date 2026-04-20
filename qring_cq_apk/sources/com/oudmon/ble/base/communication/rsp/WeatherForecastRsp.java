package com.oudmon.ble.base.communication.rsp;

import android.util.Log;
import com.oudmon.qc_utils.bytes.DataTransferUtils;

/* JADX INFO: loaded from: classes4.dex */
public class WeatherForecastRsp extends MixtureRsp {
    public boolean d = false;

    public boolean isSuccess() {
        return this.d;
    }

    @Override // com.oudmon.ble.base.communication.rsp.MixtureRsp
    public void readSubData(byte[] bArr) {
        Log.i("Jxr35", "WeatherForecastRsp.. readSubData: " + DataTransferUtils.getHexString(bArr));
        this.d = bArr[0] == 26;
    }

    public String toString() {
        return "WeatherForecastRsp{isSuccess=" + this.d + ", status=" + this.a + '}';
    }
}
