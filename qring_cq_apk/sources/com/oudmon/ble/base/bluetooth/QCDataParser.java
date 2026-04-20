package com.oudmon.ble.base.bluetooth;

import android.util.SparseArray;
import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.communication.Constants;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.request.LocalWriteRequest;
import com.oudmon.qc_utils.bytes.DataTransferUtils;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class QCDataParser {
    public static SparseArray a = new SparseArray();

    public static boolean checkCrc(byte[] bArr) {
        int i = 0;
        for (int i2 = 0; i2 < bArr.length - 1; i2++) {
            i += bArr[i2];
        }
        return bArr[bArr.length - 1] == ((byte) (i & 255));
    }

    public static boolean parserAndDispatchNotifyData(SparseArray<ICommandResponse> sparseArray, byte[] bArr) {
        int i = bArr[0] & (~Constants.m);
        ICommandResponse iCommandResponse = sparseArray.get(i);
        XLog.i("notifyKey: " + DataTransferUtils.getHexString(DataTransferUtils.intToBytes(i)));
        if (iCommandResponse != null) {
            BaseRspCmd baseRspCmdCreateBean = (BaseRspCmd) a.get(i);
            if (baseRspCmdCreateBean == null) {
                baseRspCmdCreateBean = BeanFactory.createBean(i, 0);
            }
            if (baseRspCmdCreateBean != null) {
                if (baseRspCmdCreateBean.acceptData(Arrays.copyOfRange(bArr, 1, bArr.length - 1))) {
                    a.put(i, baseRspCmdCreateBean);
                    return true;
                }
                iCommandResponse.onDataResponse(baseRspCmdCreateBean);
                a.delete(i);
                return true;
            }
        }
        return false;
    }

    public static boolean parserAndDispatchReqData(byte[] bArr) {
        ICommandResponse iCommandResponse;
        int i = bArr[0] & (~Constants.m);
        LocalWriteRequest localWriteRequest = BleOperateManager.getInstance().getLocalWriteRequestConcurrentHashMap().get(Integer.valueOf(i));
        if (localWriteRequest != null && (iCommandResponse = localWriteRequest.getiOpResponse()) != null) {
            BaseRspCmd baseRspCmdCreateBean = (BaseRspCmd) a.get(i);
            if (baseRspCmdCreateBean == null) {
                try {
                    baseRspCmdCreateBean = BeanFactory.createBean(i, localWriteRequest.getType());
                } catch (Exception e) {
                    e.printStackTrace();
                    BleOperateManager.getInstance().getLocalWriteRequestConcurrentHashMap().clear();
                }
            }
            if (baseRspCmdCreateBean != null) {
                baseRspCmdCreateBean.setCmdType(i);
                if (baseRspCmdCreateBean.acceptData(Arrays.copyOfRange(bArr, 1, bArr.length - 1))) {
                    a.put(i, baseRspCmdCreateBean);
                    return true;
                }
                iCommandResponse.onDataResponse(baseRspCmdCreateBean);
                a.delete(i);
                return true;
            }
        }
        return false;
    }
}
