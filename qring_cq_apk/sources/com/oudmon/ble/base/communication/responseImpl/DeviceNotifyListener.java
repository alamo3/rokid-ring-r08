package com.oudmon.ble.base.communication.responseImpl;

import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.rsp.DeviceNotifyRsp;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceNotifyListener implements ICommandResponse<DeviceNotifyRsp> {
    public ConcurrentHashMap a = new ConcurrentHashMap();

    public void removeCallback(int i) {
        this.a.remove(Integer.valueOf(i));
    }

    public void removeOtherCallbacks() {
        this.a.remove(1);
        this.a.remove(2);
        this.a.remove(3);
        this.a.remove(5);
        this.a.remove(7);
        this.a.remove(9);
    }

    public void setOutRspIOdmOpResponse(int i, ICommandResponse<DeviceNotifyRsp> iCommandResponse) {
        this.a.put(Integer.valueOf(i), iCommandResponse);
        if (this.a.get(100) != null) {
            removeOtherCallbacks();
        }
    }

    @Override // com.oudmon.ble.base.communication.ICommandResponse
    public void onDataResponse(DeviceNotifyRsp deviceNotifyRsp) {
        Iterator it = this.a.values().iterator();
        while (it.hasNext()) {
            ((ICommandResponse) it.next()).onDataResponse(deviceNotifyRsp);
        }
    }
}
