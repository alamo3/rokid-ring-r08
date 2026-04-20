package com.oudmon.ble.base.communication.responseImpl;

import android.content.Context;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.rsp.CameraNotifyRsp;

/* JADX INFO: loaded from: classes4.dex */
public class InnerCameraNotifyListener implements ICommandResponse<CameraNotifyRsp> {
    public Context a;
    public ICommandResponse b;

    public InnerCameraNotifyListener(Context context) {
        this.a = context;
    }

    public ICommandResponse<CameraNotifyRsp> getOutRspIOdmOpResponse() {
        return this.b;
    }

    public void setOutRspIOdmOpResponse(ICommandResponse<CameraNotifyRsp> iCommandResponse) {
        this.b = iCommandResponse;
    }

    @Override // com.oudmon.ble.base.communication.ICommandResponse
    public void onDataResponse(CameraNotifyRsp cameraNotifyRsp) {
        ICommandResponse iCommandResponse = this.b;
        if (iCommandResponse != null) {
            iCommandResponse.onDataResponse(cameraNotifyRsp);
        } else if (cameraNotifyRsp.getStatus() == 0) {
            cameraNotifyRsp.getAction();
        }
    }
}
