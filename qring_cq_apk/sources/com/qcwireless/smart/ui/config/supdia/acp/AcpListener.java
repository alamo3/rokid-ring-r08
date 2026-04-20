package com.qcwireless.smart.ui.config.supdia.acp;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface AcpListener {
    void onDenied(List<String> list);

    void onGranted();
}
