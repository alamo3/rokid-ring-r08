package com.qcwireless.smart.ui.config.supdia.acp.os;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;

/* JADX INFO: loaded from: classes4.dex */
public class Oppo implements SettingPage {
    public Context a;

    public Oppo(Context context) {
        this.a = context;
    }

    @Override // com.qcwireless.smart.ui.config.supdia.acp.os.SettingPage
    public Intent createIntent() throws PackageManager.NameNotFoundException {
        Intent intent = new Intent();
        intent.putExtra("packageName", this.a.getPackageName());
        intent.putExtra("packagename", this.a.getPackageName());
        intent.putExtra("package", this.a.getPackageName());
        intent.setClassName("com.color.safecenter", "com.color.safecenter.permission.PermissionManagerActivity");
        if (OsHelper.isIntentAvailable(this.a, intent) && OsHelper.isActivityExported(this.a, intent)) {
            return intent;
        }
        intent.setClassName("com.oppo.safe", "com.oppo.safe.permission.PermissionAppListActivity");
        if (OsHelper.isIntentAvailable(this.a, intent) && OsHelper.isActivityExported(this.a, intent)) {
            return intent;
        }
        intent.setClassName("com.coloros.safecenter", "com.coloros.safecenter.permission.singlepage.PermissionSinglePageActivity");
        if (OsHelper.isIntentAvailable(this.a, intent) && OsHelper.isActivityExported(this.a, intent)) {
            return intent;
        }
        intent.setClassName("com.coloros.securitypermission", "com.coloros.securitypermission.permission.PermissionGroupsActivity");
        if (OsHelper.isIntentAvailable(this.a, intent) && OsHelper.isActivityExported(this.a, intent)) {
            return intent;
        }
        intent.setClassName("com.coloros.securitypermission", "com.coloros.securitypermission.permission.PermissionAppAllPermissionActivity");
        if (OsHelper.isIntentAvailable(this.a, intent) && OsHelper.isActivityExported(this.a, intent)) {
            return intent;
        }
        return null;
    }
}
