package com.qcwireless.smart.ui.config.supdia.acp;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import com.qcwireless.smart.ui.config.supdia.acp.os.OsHelper;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
class AcpManager {
    public final List a = new LinkedList();
    public final Set b = new HashSet(1);
    public Context c;
    public Activity d;
    public AcpOptions e;
    public AcpListener f;

    public AcpManager(Context context) {
        this.c = context;
        getManifestPermissions();
    }

    private synchronized void checkSelfPermission() {
        try {
            this.a.clear();
            for (String str : this.e.getPermissions()) {
                if (!this.b.contains(str)) {
                    throw new RuntimeException("AndroidManifest.xml no uses permission " + str);
                }
                int iCheckSelfPermission = AcpService.checkSelfPermission(this.c, str);
                Log.i("AcpManager", "checkSelfPermission = " + iCheckSelfPermission);
                if (iCheckSelfPermission == -1) {
                    this.a.add(str);
                }
            }
            if (!this.a.isEmpty()) {
                startAcpActivity();
                return;
            }
            Log.i("AcpManager", "mDeniedPermissions.isEmpty()");
            AcpListener acpListener = this.f;
            if (acpListener != null) {
                acpListener.onGranted();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void getManifestPermissions() {
        PackageInfo packageInfo;
        String[] strArr;
        try {
            packageInfo = this.c.getPackageManager().getPackageInfo(this.c.getPackageName(), 4096);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            packageInfo = null;
        }
        if (packageInfo != null && (strArr = packageInfo.requestedPermissions) != null) {
            for (String str : strArr) {
                this.b.add(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void requestPermissions(String[] strArr) {
        AcpService.requestPermissions(this.d, strArr, 56);
    }

    private synchronized void showDeniedDialog(final List<String> list) {
        AlertDialog alertDialogCreate = new AlertDialog.Builder(this.d).setMessage(this.e.getDeniedMessage()).setNegativeButton(this.e.getDeniedCloseBtn(), new DialogInterface.OnClickListener() { // from class: com.qcwireless.smart.ui.config.supdia.acp.AcpManager.3
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                if (AcpManager.this.f != null) {
                    AcpManager.this.f.onDenied(list);
                }
            }
        }).setPositiveButton(this.e.getDeniedSettingBtn(), new DialogInterface.OnClickListener() { // from class: com.qcwireless.smart.ui.config.supdia.acp.AcpManager.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                AcpManager.this.startSetting();
            }
        }).create();
        alertDialogCreate.setCancelable(this.e.isDialogCancelable());
        alertDialogCreate.setCanceledOnTouchOutside(this.e.isDialogCanceledOnTouchOutside());
        alertDialogCreate.show();
    }

    private synchronized void showRationalDialog(final String[] strArr) {
        AlertDialog alertDialogCreate = new AlertDialog.Builder(this.d).setMessage(this.e.getRationalMessage()).setPositiveButton(this.e.getRationalBtnText(), new DialogInterface.OnClickListener() { // from class: com.qcwireless.smart.ui.config.supdia.acp.AcpManager.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                AcpManager.this.requestPermissions(strArr);
            }
        }).create();
        alertDialogCreate.setCancelable(this.e.isDialogCancelable());
        alertDialogCreate.setCanceledOnTouchOutside(this.e.isDialogCanceledOnTouchOutside());
        alertDialogCreate.show();
    }

    private synchronized void startAcpActivity() {
        Intent intent = new Intent(this.c, (Class<?>) AcpActivity.class);
        intent.addFlags(268435456);
        this.c.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startSetting() {
        OsHelper.startSetting(this.d, 57);
    }

    public synchronized void checkRequestPermissionRationale(Activity activity) {
        boolean z;
        try {
            this.d = activity;
            loop0: while (true) {
                z = false;
                for (String str : this.a) {
                    if (!z && !AcpService.shouldShowRequestPermissionRationale(this.d, str)) {
                        break;
                    }
                    z = true;
                }
            }
            Log.i("AcpManager", "rationale = " + z);
            List list = this.a;
            String[] strArr = (String[]) list.toArray(new String[list.size()]);
            if (z) {
                showRationalDialog(strArr);
            } else {
                requestPermissions(strArr);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void onActivityResult(int i, int i2, Intent intent) {
        if (this.f != null && this.e != null && i == 57) {
            checkSelfPermission();
        }
    }

    public void onDestroy() {
        Activity activity = this.d;
        if (activity != null) {
            activity.finish();
            this.d = null;
        }
        this.f = null;
    }

    public synchronized void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (i == 56) {
            try {
                LinkedList linkedList = new LinkedList();
                LinkedList linkedList2 = new LinkedList();
                for (int i2 = 0; i2 < strArr.length; i2++) {
                    String str = strArr[i2];
                    if (iArr[i2] == 0) {
                        linkedList.add(str);
                    } else {
                        linkedList2.add(str);
                    }
                }
                if (!linkedList.isEmpty() && linkedList2.isEmpty()) {
                    AcpListener acpListener = this.f;
                    if (acpListener != null) {
                        acpListener.onGranted();
                    }
                } else if (!linkedList2.isEmpty()) {
                    showDeniedDialog(linkedList2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void request(AcpOptions acpOptions, AcpListener acpListener) {
        this.f = acpListener;
        this.e = acpOptions;
        checkSelfPermission();
    }
}
