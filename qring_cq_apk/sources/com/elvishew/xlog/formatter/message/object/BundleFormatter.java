package com.elvishew.xlog.formatter.message.object;

import android.os.Bundle;
import com.elvishew.xlog.internal.util.ObjectToStringUtil;

/* JADX INFO: loaded from: classes3.dex */
public class BundleFormatter implements ObjectFormatter<Bundle> {
    @Override // com.elvishew.xlog.formatter.message.object.ObjectFormatter, com.elvishew.xlog.formatter.Formatter
    public String format(Bundle bundle) {
        return ObjectToStringUtil.bundleToString(bundle);
    }
}
