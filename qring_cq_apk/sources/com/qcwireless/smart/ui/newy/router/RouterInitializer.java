package com.qcwireless.smart.ui.newy.router;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.startup.Initializer;
import com.qcwireless.smart.ui.newy.router.template.InterceptorTable;
import com.qcwireless.smart.ui.newy.router.template.RouteTable;
import com.qcwireless.smart.ui.newy.router.template.TargetInterceptorsTable;
import com.qcwireless.smart.ui.newy.router.util.RLog;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class RouterInitializer implements Initializer<Void> {
    private String capitalize(CharSequence charSequence) {
        if (charSequence.length() == 0) {
            return "";
        }
        return "" + Character.toUpperCase(charSequence.charAt(0)) + ((Object) charSequence.subSequence(1, charSequence.length()));
    }

    private void init(Context context) {
        try {
            Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            if (bundle != null) {
                for (String str : bundle.keySet()) {
                    if ("com.qcwireless.smart.ui.newy.router.moduleName".equals(bundle.getString(str, null))) {
                        String strReplace = str.replace(".", "_").replace("-", "_");
                        injectRouteTable(strReplace);
                        injectInterceptorTable(strReplace);
                        injectTargetInterceptorsTable(strReplace);
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
    }

    private void injectInterceptorTable(String str) {
        try {
            Class<?> cls = Class.forName("com.qcwireless.smart.ui.newy.router.apt." + capitalize(str) + "InterceptorTable");
            if (InterceptorTable.class.isAssignableFrom(cls)) {
                ((InterceptorTable) cls.newInstance()).handle(AptHub.c);
            } else {
                RLog.w(cls.getCanonicalName() + " does not implements InterceptorTable.");
            }
        } catch (ClassNotFoundException unused) {
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (InstantiationException e2) {
            e2.printStackTrace();
        }
    }

    private void injectRouteTable(String str) {
        try {
            Class<?> cls = Class.forName("com.qcwireless.smart.ui.newy.router.apt." + capitalize(str) + "RouteTable");
            if (RouteTable.class.isAssignableFrom(cls)) {
                ((RouteTable) cls.newInstance()).handle(AptHub.b);
            } else {
                RLog.w(cls.getCanonicalName() + " does not implements RouteTable.");
            }
        } catch (ClassNotFoundException unused) {
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (InstantiationException e2) {
            e2.printStackTrace();
        }
    }

    private void injectTargetInterceptorsTable(String str) {
        try {
            Class<?> cls = Class.forName("com.qcwireless.smart.ui.newy.router.apt." + capitalize(str) + "TargetInterceptorsTable");
            if (TargetInterceptorsTable.class.isAssignableFrom(cls)) {
                ((TargetInterceptorsTable) cls.newInstance()).handle(AptHub.e);
            } else {
                RLog.w(cls.getCanonicalName() + " does not implements TargetInterceptorsTable.");
            }
        } catch (ClassNotFoundException unused) {
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (InstantiationException e2) {
            e2.printStackTrace();
        }
    }

    @Override // androidx.startup.Initializer
    @NonNull
    public List<Class<? extends Initializer<?>>> dependencies() {
        return Collections.emptyList();
    }

    @Override // androidx.startup.Initializer
    @NonNull
    public Void create(@NonNull Context context) {
        init(context);
        return null;
    }
}
