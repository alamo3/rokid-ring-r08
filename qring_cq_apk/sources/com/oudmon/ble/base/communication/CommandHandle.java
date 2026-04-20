package com.oudmon.ble.base.communication;

import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.communication.req.BaseReqCmd;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.utils.ByteUtil;
import com.oudmon.ble.base.request.LocalWriteRequest;
import com.oudmon.ble.base.request.ReadRequest;

/* JADX INFO: loaded from: classes4.dex */
public class CommandHandle {
    public static CommandHandle a;

    private CommandHandle() {
    }

    public static CommandHandle getInstance() {
        if (a == null) {
            synchronized (CommandHandle.class) {
                try {
                    if (a == null) {
                        a = new CommandHandle();
                    }
                } finally {
                }
            }
        }
        return a;
    }

    private <T extends BaseRspCmd> LocalWriteRequest<T> getWriteRequest(byte[] bArr) {
        LocalWriteRequest<T> localWriteRequest = new LocalWriteRequest<>(Constants.a, Constants.c);
        localWriteRequest.setValue(bArr);
        return localWriteRequest;
    }

    public void execReadCmd(ReadRequest readRequest) {
        BleOperateManager.getInstance().execute(readRequest);
    }

    public void executeReqCmd(BaseReqCmd baseReqCmd, ICommandResponse iCommandResponse) {
        if (!BleOperateManager.getInstance().isConnected()) {
            XLog.i("设备已经断开：" + ByteUtil.byteArrayToString(baseReqCmd.getData()));
            return;
        }
        LocalWriteRequest writeRequest = getWriteRequest(baseReqCmd.getData());
        int i = writeRequest.getValue()[0] & (~Constants.m);
        writeRequest.setiOpResponse(iCommandResponse);
        if (iCommandResponse != null) {
            BleOperateManager.getInstance().getLocalWriteRequestConcurrentHashMap().put(Integer.valueOf(i), writeRequest);
        }
        BleOperateManager.getInstance().execute(writeRequest);
    }

    public void executeReqCmdNoCallback(BaseReqCmd baseReqCmd) {
        if (!BleOperateManager.getInstance().isConnected()) {
            XLog.i("设备已经断开");
        } else {
            BleOperateManager.getInstance().execute(getWriteRequest(baseReqCmd.getData()));
        }
    }

    public ReadRequest getReadFmRequest() {
        return new ReadRequest(Constants.e, Constants.f);
    }

    public ReadRequest getReadHwRequest() {
        return new ReadRequest(Constants.e, Constants.g);
    }
}
