package com.oudmon.ble.base.request;

import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class LocalWriteRequest<T extends BaseRspCmd> extends WriteRequest {
    public ICommandResponse f;
    public int g;

    public LocalWriteRequest(UUID uuid, UUID uuid2) {
        super(uuid, uuid2);
    }

    public int getType() {
        return this.g;
    }

    public ICommandResponse<T> getiOpResponse() {
        return this.f;
    }

    public void setType(int i) {
        this.g = i;
    }

    public void setiOpResponse(ICommandResponse<T> iCommandResponse) {
        this.f = iCommandResponse;
    }
}
