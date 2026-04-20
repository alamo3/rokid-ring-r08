package com.oudmon.ble.base.communication.req;

import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.communication.utils.BLEDataFormatUtils;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class SetTimeReq extends BaseReqCmd {
    public byte b;
    public byte[] c;
    public Map d;

    @Deprecated
    public SetTimeReq() {
        super((byte) 1);
        this.b = (byte) 0;
        this.c = new byte[7];
        this.d = new HashMap();
        initMap();
        setLanguage();
        Calendar calendar = Calendar.getInstance();
        this.c[0] = BLEDataFormatUtils.decimalToBCD(calendar.get(1) % 2000);
        this.c[1] = BLEDataFormatUtils.decimalToBCD(calendar.get(2) + 1);
        this.c[2] = BLEDataFormatUtils.decimalToBCD(calendar.get(5));
        this.c[3] = BLEDataFormatUtils.decimalToBCD(calendar.get(11));
        this.c[4] = BLEDataFormatUtils.decimalToBCD(calendar.get(12));
        this.c[5] = BLEDataFormatUtils.decimalToBCD(calendar.get(13));
    }

    private void initMap() {
        this.d.put("zh_CN", 0);
        this.d.put("en", 1);
        this.d.put("zh_HK", 2);
        this.d.put("zh_TW", 2);
        this.d.put("el", 3);
        this.d.put("fr", 4);
        this.d.put("de", 5);
        this.d.put("it", 6);
        this.d.put("es", 7);
        this.d.put("nl", 8);
        this.d.put("pt", 9);
        this.d.put("ru", 10);
        this.d.put("tr", 11);
        this.d.put("ja", 12);
        this.d.put("ko", 13);
        this.d.put("pl", 14);
        this.d.put("ro", 15);
        this.d.put("ar", 16);
        this.d.put("th", 17);
        this.d.put("vi", 18);
        this.d.put("in", 19);
        this.d.put("hi", 20);
        this.d.put("cs", 21);
        this.d.put("sk", 22);
        this.d.put("hu", 23);
        this.d.put("iw", 24);
        this.d.put("hr", 25);
        this.d.put("sl", 26);
        this.d.put("ur", 35);
    }

    @Override // com.oudmon.ble.base.communication.req.BaseReqCmd
    public byte[] getSubData() {
        byte[] bArr = this.c;
        bArr[6] = this.b;
        return bArr;
    }

    public void setLanguage() {
        String language = Locale.getDefault().getLanguage();
        if (language.startsWith("zh")) {
            language = Locale.getDefault().getLanguage() + "_" + Locale.getDefault().getCountry().toUpperCase();
        }
        Integer num = (Integer) this.d.get(language);
        int iIntValue = num == null ? 1 : num.intValue();
        XLog.i("SetTimeReq -> mLanguage: " + language + ", value: " + num + ", result: " + iIntValue);
        this.b = (byte) iIntValue;
    }

    public SetTimeReq(int i) {
        super((byte) 1);
        this.b = (byte) 0;
        this.c = new byte[7];
        this.d = new HashMap();
        initMap();
        setLanguage();
        Calendar calendar = Calendar.getInstance();
        calendar.add(13, i);
        this.c[0] = BLEDataFormatUtils.decimalToBCD(calendar.get(1) % 2000);
        this.c[1] = BLEDataFormatUtils.decimalToBCD(calendar.get(2) + 1);
        this.c[2] = BLEDataFormatUtils.decimalToBCD(calendar.get(5));
        this.c[3] = BLEDataFormatUtils.decimalToBCD(calendar.get(11));
        this.c[4] = BLEDataFormatUtils.decimalToBCD(calendar.get(12));
        this.c[5] = BLEDataFormatUtils.decimalToBCD(calendar.get(13));
    }
}
