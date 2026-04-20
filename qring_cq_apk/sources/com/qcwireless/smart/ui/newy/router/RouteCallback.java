package com.qcwireless.smart.ui.newy.router;

import android.net.Uri;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public interface RouteCallback extends Serializable {
    void callback(RouteStatus routeStatus, Uri uri, String str);
}
