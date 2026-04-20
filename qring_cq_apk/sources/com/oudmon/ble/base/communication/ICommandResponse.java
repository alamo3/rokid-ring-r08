package com.oudmon.ble.base.communication;

import com.oudmon.ble.base.communication.rsp.BaseRspCmd;

/* JADX INFO: loaded from: classes4.dex */
public interface ICommandResponse<T extends BaseRspCmd> {
    void onDataResponse(T t);
}
