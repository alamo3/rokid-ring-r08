package com.elvishew.xlog.internal;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.elvishew.xlog.formatter.message.object.BundleFormatter;
import com.elvishew.xlog.formatter.message.object.IntentFormatter;
import com.elvishew.xlog.formatter.message.object.ObjectFormatter;
import com.elvishew.xlog.printer.AndroidPrinter;
import com.elvishew.xlog.printer.ConsolePrinter;
import com.elvishew.xlog.printer.Printer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class Platform {
    public static final Platform a = findPlatform();

    public static class Android extends Platform {
        public static final Map b;

        static {
            HashMap map = new HashMap();
            map.put(Bundle.class, new BundleFormatter());
            map.put(Intent.class, new IntentFormatter());
            b = Collections.unmodifiableMap(map);
        }

        @Override // com.elvishew.xlog.internal.Platform
        public Map<Class<?>, ObjectFormatter<?>> builtinObjectFormatters() {
            return b;
        }

        @Override // com.elvishew.xlog.internal.Platform
        public Printer defaultPrinter() {
            return new AndroidPrinter();
        }

        @Override // com.elvishew.xlog.internal.Platform
        public void error(String str) {
            Log.e("XLog", str);
        }

        @Override // com.elvishew.xlog.internal.Platform
        public String lineSeparator() {
            return System.lineSeparator();
        }

        @Override // com.elvishew.xlog.internal.Platform
        public void warn(String str) {
            Log.w("XLog", str);
        }
    }

    private static Platform findPlatform() {
        try {
            Class.forName("android.os.Build");
            return new Android();
        } catch (ClassNotFoundException unused) {
            return new Platform();
        }
    }

    public static Platform get() {
        return a;
    }

    public Map<Class<?>, ObjectFormatter<?>> builtinObjectFormatters() {
        return Collections.emptyMap();
    }

    public Printer defaultPrinter() {
        return new ConsolePrinter();
    }

    public void error(String str) {
        System.out.println(str);
    }

    @SuppressLint({"NewApi"})
    public String lineSeparator() {
        return System.lineSeparator();
    }

    public void warn(String str) {
        System.out.println(str);
    }
}
