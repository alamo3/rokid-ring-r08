package com.qcwireless.smart.ui.device.push.utils;

import com.bumptech.glide.load.Key;
import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.entity.MessagePushBean;
import com.oudmon.ble.base.communication.req.PushMsgUintReq;
import com.oudmon.ble.base.communication.rsp.SimpleStatusRsp;
import com.oudmon.ble.base.util.ThreadUtils;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Array;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class MessagePushUtil {
    public static ConcurrentHashMap a = new ConcurrentHashMap(20);
    public static ConcurrentHashMap b = new ConcurrentHashMap(100);
    public static String c = "110";
    public static long d = 0;
    public static long e = 0;
    public static int f = -1;
    public static String g = "";
    public static ThreadUtils.TimeTask h = new ThreadUtils.TimeTask() { // from class: com.qcwireless.smart.ui.device.push.utils.MessagePushUtil.1
        @Override // com.oudmon.ble.base.util.ThreadUtils.TimeTask
        public void task() {
            byte[] bArr;
            if (MessagePushUtil.g.length() > 128) {
                MessagePushUtil.g = MessagePushUtil.g.substring(0, 128);
            }
            try {
                byte[] bytes = MessagePushUtil.g.getBytes(Key.STRING_CHARSET_NAME);
                int length = bytes.length / 11;
                if (length == 0) {
                    length = 1;
                } else if (bytes.length % 11 > 0) {
                    length++;
                }
                int i2 = 0;
                while (i2 < length) {
                    int i3 = i2 + 1;
                    if (i3 != length) {
                        int i4 = i2 * 11;
                        bArr = new byte[]{bytes[i4], bytes[i4 + 1], bytes[i4 + 2], bytes[i4 + 3], bytes[i4 + 4], bytes[i4 + 5], bytes[i4 + 6], bytes[i4 + 7], bytes[i4 + 8], bytes[i4 + 9], bytes[i4 + 10]};
                    } else {
                        int i5 = i2 * 11;
                        int length2 = bytes.length - i5;
                        byte[] bArr2 = new byte[11];
                        for (int i6 = 0; i6 < length2; i6++) {
                            bArr2[i6] = bytes[i5 + i6];
                        }
                        bArr = bArr2;
                    }
                    CommandHandle.getInstance().executeReqCmd(new PushMsgUintReq((byte) MessagePushUtil.f, length, i3, bArr), new ICommandResponse<SimpleStatusRsp>() { // from class: com.qcwireless.smart.ui.device.push.utils.MessagePushUtil.1.1
                        @Override // com.oudmon.ble.base.communication.ICommandResponse
                        public void onDataResponse(SimpleStatusRsp simpleStatusRsp) {
                            if (simpleStatusRsp.getStatus() == 0) {
                                XLog.i("send msg success");
                            }
                        }
                    });
                    i2 = i3;
                }
            } catch (UnsupportedEncodingException unused) {
            }
        }
    };
    public static String i = "QwatchPro";
    public static String j = "QwatchPro";

    public static int EditDistance(String str, String str2) {
        try {
            String strReplaceAll = str.replaceAll(" ", "");
            String strReplaceAll2 = str2.replaceAll(" ", "");
            char[] charArray = strReplaceAll.toCharArray();
            char[] charArray2 = strReplaceAll2.toCharArray();
            int length = charArray.length;
            int length2 = charArray2.length;
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, length + 1, length2 + 1);
            for (int i2 = 0; i2 <= length; i2++) {
                iArr[i2][0] = i2;
            }
            for (int i3 = 0; i3 <= length2; i3++) {
                iArr[0][i3] = i3;
            }
            for (int i4 = 1; i4 <= length; i4++) {
                for (int i5 = 1; i5 <= length2; i5++) {
                    int i6 = i4 - 1;
                    int i7 = i5 - 1;
                    if (charArray[i6] == charArray2[i7]) {
                        iArr[i4][i5] = iArr[i6][i7];
                    } else {
                        int[] iArr2 = iArr[i4];
                        int i8 = iArr2[i7] + 1;
                        int[] iArr3 = iArr[i6];
                        int i9 = iArr3[i5] + 1;
                        int i10 = iArr3[i7] + 1;
                        iArr2[i5] = Math.min(i8, i9) > Math.min(i9, i10) ? Math.min(i9, i10) : Math.min(i8, i9);
                    }
                }
            }
            return iArr[length][length2];
        } catch (Exception e2) {
            e2.printStackTrace();
            return 10;
        }
    }

    public static void pushCallMsg(int i2, String str) {
        XLog.i(i2 + str);
        if (System.currentTimeMillis() - d >= 2000 || i2 == 4) {
            f = i2;
            g = str;
            if (i2 == 0) {
                e = System.currentTimeMillis();
            }
            if (i2 != 4) {
                d = System.currentTimeMillis();
                ThreadUtils.postDelay(h, 600L);
            } else if (((int) (System.currentTimeMillis() - e)) <= 600) {
                ThreadUtils.cancel(h);
            } else {
                ThreadUtils.postDelay(h, 10L);
            }
        }
    }

    public static void pushMsg(int i2, String str) {
        byte[] bArr;
        if (i2 != 0 && i2 != 1 && i2 != 4) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                MessagePushBean messagePushBean = (MessagePushBean) b.get(str + "");
                if (messagePushBean != null) {
                    String message = messagePushBean.getMessage();
                    if (jCurrentTimeMillis <= messagePushBean.getTime() && message.equalsIgnoreCase(str) && !message.contains("call")) {
                        return;
                    }
                }
                b.put(str, new MessagePushBean(str, System.currentTimeMillis() + 120000));
            } catch (Exception e2) {
                try {
                    e2.printStackTrace();
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
        }
        if (str != null) {
            try {
                if (str.length() == 0) {
                    return;
                }
                if (" ".equalsIgnoreCase(str)) {
                    return;
                }
            } catch (Exception e4) {
                e4.printStackTrace();
            }
            XLog.i("pushMsg.. type: " + i2 + ", message: " + str);
            if (str.length() > 256) {
                str = str.substring(0, 256);
            }
            try {
                byte[] bytes = str.getBytes(Key.STRING_CHARSET_NAME);
                int length = bytes.length / 11;
                if (length == 0) {
                    length = 1;
                } else if (bytes.length % 11 > 0) {
                    length++;
                }
                int i3 = 0;
                while (i3 < length) {
                    int i4 = i3 + 1;
                    if (i4 != length) {
                        int i5 = i3 * 11;
                        bArr = new byte[]{bytes[i5], bytes[i5 + 1], bytes[i5 + 2], bytes[i5 + 3], bytes[i5 + 4], bytes[i5 + 5], bytes[i5 + 6], bytes[i5 + 7], bytes[i5 + 8], bytes[i5 + 9], bytes[i5 + 10]};
                    } else {
                        int i6 = i3 * 11;
                        int length2 = bytes.length - i6;
                        byte[] bArr2 = new byte[11];
                        for (int i7 = 0; i7 < length2; i7++) {
                            bArr2[i7] = bytes[i6 + i7];
                        }
                        bArr = bArr2;
                    }
                    CommandHandle.getInstance().executeReqCmd(new PushMsgUintReq((byte) i2, length, i4, bArr), new ICommandResponse<SimpleStatusRsp>() { // from class: com.qcwireless.smart.ui.device.push.utils.MessagePushUtil.2
                        @Override // com.oudmon.ble.base.communication.ICommandResponse
                        public void onDataResponse(SimpleStatusRsp simpleStatusRsp) {
                            if (simpleStatusRsp.getStatus() == 0) {
                                XLog.i("send msg success");
                            }
                        }
                    });
                    i3 = i4;
                }
            } catch (UnsupportedEncodingException e5) {
                e5.printStackTrace();
            }
        }
    }

    public static synchronized void pushSmsMsg(int i2, String str) {
        int i3;
        byte[] bArr;
        int iEditDistance;
        int iEditDistance2;
        int i4 = 10;
        char c2 = '\t';
        char c3 = '\b';
        char c4 = 7;
        synchronized (MessagePushUtil.class) {
            XLog.i(str);
            XLog.i(i);
            XLog.i(j);
            try {
                iEditDistance = EditDistance(str, i);
                iEditDistance2 = EditDistance(str, j);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            if (iEditDistance <= 2 || iEditDistance2 <= 2) {
                XLog.i("消息一样");
                return;
            }
            i = str;
            String strSubstring = str.length() > 256 ? str.substring(0, 256) : str;
            try {
                byte[] bytes = strSubstring.getBytes(Key.STRING_CHARSET_NAME);
                XLog.i("短信内容:" + strSubstring);
                int length = bytes.length / 11;
                if (length == 0) {
                    length = 1;
                } else if (bytes.length % 11 > 0) {
                    length++;
                }
                int i5 = 0;
                while (i5 < length) {
                    int i6 = i5 + 1;
                    if (i6 != length) {
                        int i7 = i5 * 11;
                        byte b2 = bytes[i7];
                        byte b3 = bytes[i7 + 1];
                        byte b4 = bytes[i7 + 2];
                        byte b5 = bytes[i7 + 3];
                        byte b6 = bytes[i7 + 4];
                        byte b7 = bytes[i7 + 5];
                        byte b8 = bytes[i7 + 6];
                        byte b9 = bytes[i7 + 7];
                        byte b10 = bytes[i7 + 8];
                        byte b11 = bytes[i7 + 9];
                        byte b12 = bytes[i7 + i4];
                        bArr = new byte[11];
                        bArr[0] = b2;
                        bArr[1] = b3;
                        bArr[2] = b4;
                        bArr[3] = b5;
                        bArr[4] = b6;
                        bArr[5] = b7;
                        bArr[6] = b8;
                        bArr[c4] = b9;
                        bArr[c3] = b10;
                        bArr[c2] = b11;
                        i3 = 10;
                        bArr[10] = b12;
                    } else {
                        i3 = i4;
                        int i8 = i5 * 11;
                        int length2 = bytes.length - i8;
                        byte[] bArr2 = new byte[11];
                        for (int i9 = 0; i9 < length2; i9++) {
                            bArr2[i9] = bytes[i8 + i9];
                        }
                        bArr = bArr2;
                    }
                    CommandHandle.getInstance().executeReqCmd(new PushMsgUintReq((byte) i2, length, i6, bArr), new ICommandResponse<SimpleStatusRsp>() { // from class: com.qcwireless.smart.ui.device.push.utils.MessagePushUtil.3
                        @Override // com.oudmon.ble.base.communication.ICommandResponse
                        public void onDataResponse(SimpleStatusRsp simpleStatusRsp) {
                            if (simpleStatusRsp.getStatus() == 0) {
                                XLog.i("send msg success");
                            }
                        }
                    });
                    i5 = i6;
                    i4 = i3;
                    c2 = '\t';
                    c3 = '\b';
                    c4 = 7;
                }
                return;
            } catch (UnsupportedEncodingException unused) {
                return;
            }
        }
    }

    public static synchronized void pushSmsMsgFromTitle(int i2, String str) {
        int i3;
        boolean z;
        byte[] bArr;
        int i4 = 10;
        char c2 = '\t';
        char c3 = '\b';
        char c4 = 7;
        synchronized (MessagePushUtil.class) {
            XLog.i(str);
            XLog.i(j);
            XLog.i(i);
            try {
                int iEditDistance = EditDistance(str, j);
                int iEditDistance2 = EditDistance(str, i);
                XLog.i(Integer.valueOf(iEditDistance));
                if (iEditDistance <= 2 || iEditDistance2 <= 2) {
                    XLog.i("消息一样");
                    return;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            j = str;
            try {
                byte[] bytes = (str.length() > 256 ? str.substring(0, 256) : str).getBytes(Key.STRING_CHARSET_NAME);
                int length = bytes.length / 11;
                if (length == 0) {
                    length = 1;
                } else if (bytes.length % 11 > 0) {
                    length++;
                }
                int i5 = 0;
                while (i5 < length) {
                    int i6 = i5 + 1;
                    if (i6 != length) {
                        int i7 = i5 * 11;
                        byte b2 = bytes[i7];
                        byte b3 = bytes[i7 + 1];
                        byte b4 = bytes[i7 + 2];
                        byte b5 = bytes[i7 + 3];
                        byte b6 = bytes[i7 + 4];
                        byte b7 = bytes[i7 + 5];
                        byte b8 = bytes[i7 + 6];
                        byte b9 = bytes[i7 + 7];
                        byte b10 = bytes[i7 + 8];
                        byte b11 = bytes[i7 + 9];
                        byte b12 = bytes[i7 + i4];
                        bArr = new byte[11];
                        z = false;
                        bArr[0] = b2;
                        bArr[1] = b3;
                        bArr[2] = b4;
                        bArr[3] = b5;
                        bArr[4] = b6;
                        bArr[5] = b7;
                        bArr[6] = b8;
                        bArr[c4] = b9;
                        bArr[c3] = b10;
                        bArr[c2] = b11;
                        i3 = 10;
                        bArr[10] = b12;
                    } else {
                        i3 = i4;
                        z = false;
                        int i8 = i5 * 11;
                        int length2 = bytes.length - i8;
                        byte[] bArr2 = new byte[11];
                        for (int i9 = 0; i9 < length2; i9++) {
                            bArr2[i9] = bytes[i8 + i9];
                        }
                        bArr = bArr2;
                    }
                    CommandHandle.getInstance().executeReqCmd(new PushMsgUintReq((byte) i2, length, i6, bArr), new ICommandResponse<SimpleStatusRsp>() { // from class: com.qcwireless.smart.ui.device.push.utils.MessagePushUtil.4
                        @Override // com.oudmon.ble.base.communication.ICommandResponse
                        public void onDataResponse(SimpleStatusRsp simpleStatusRsp) {
                            if (simpleStatusRsp.getStatus() == 0) {
                                XLog.i("send msg success");
                            }
                        }
                    });
                    i5 = i6;
                    i4 = i3;
                    c2 = '\t';
                    c3 = '\b';
                    c4 = 7;
                }
            } catch (UnsupportedEncodingException unused) {
            }
        }
    }
}
