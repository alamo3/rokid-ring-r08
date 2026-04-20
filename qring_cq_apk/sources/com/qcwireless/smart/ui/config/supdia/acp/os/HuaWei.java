package com.qcwireless.smart.ui.config.supdia.acp.os;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;

/* JADX INFO: loaded from: classes4.dex */
public class HuaWei implements SettingPage {
    public Context a;

    public HuaWei(Context context) {
        this.a = context;
    }

    @Override // com.qcwireless.smart.ui.config.supdia.acp.os.SettingPage
    public Intent createIntent() throws PackageManager.NameNotFoundException {
        Intent intent = new Intent();
        intent.putExtra("packageName", this.a.getPackageName());
        intent.putExtra("packagename", this.a.getPackageName());
        intent.putExtra("package", this.a.getPackageName());
        intent.setClassName("com.huawei.systemmanager", "com.huawei.permissionmanager.ui.MainActivity");
        if (OsHelper.isIntentAvailable(this.a, intent) && OsHelper.isActivityExported(this.a, intent)) {
            return intent;
        }
        return null;
    }
}
