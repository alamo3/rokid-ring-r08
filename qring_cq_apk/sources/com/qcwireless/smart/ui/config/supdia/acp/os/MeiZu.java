package com.qcwireless.smart.ui.config.supdia.acp.os;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;

/* JADX INFO: loaded from: classes4.dex */
public class MeiZu implements SettingPage {
    public Context a;

    public MeiZu(Context context) {
        this.a = context;
    }

    private static String getCls() {
        return OsHelper.isAndroidL() ? "com.meizu.safe.SecurityMainActivity" : "com.meizu.safe.permission.PermissionMainActivity";
    }

    @Override // com.qcwireless.smart.ui.config.supdia.acp.os.SettingPage
    public Intent createIntent() throws PackageManager.NameNotFoundException {
        Intent intent = new Intent();
        intent.putExtra("packageName", this.a.getPackageName());
        intent.putExtra("packagename", this.a.getPackageName());
        intent.putExtra("package", this.a.getPackageName());
        intent.setClassName("com.meizu.safe", getCls());
        if (OsHelper.isIntentAvailable(this.a, intent) && OsHelper.isActivityExported(this.a, intent)) {
            return intent;
        }
        return null;
    }
}
