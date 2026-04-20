package com.oudmon.ble.base.util;

import android.app.Application;
import android.text.TextUtils;
import java.io.File;
import java.io.FileWriter;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class LogToFile {
    public static LogToFile f;
    public String a;
    public String b;
    public String c;
    public String d;
    public boolean e = true;

    public static LogToFile getInstance() {
        if (f == null) {
            synchronized (LogToFile.class) {
                try {
                    if (f == null) {
                        f = new LogToFile();
                    }
                } finally {
                }
            }
        }
        return f;
    }

    private void writeToFile(String str, String str2) throws Throwable {
        if (TextUtils.isEmpty(str2)) {
            throw new RuntimeException("Log File Path must not be empty");
        }
        File file = new File(str2);
        File parentFile = file.getParentFile();
        Objects.requireNonNull(parentFile);
        if (!parentFile.exists()) {
            file.getParentFile().mkdirs();
        }
        writeToFile(file, str);
    }

    public boolean createDirs(String str) {
        File file = new File(str);
        if (file.exists()) {
            return false;
        }
        file.mkdirs();
        return true;
    }

    public void initPath(Application application) {
        this.a = application.getExternalFilesDir("") + "/log/" + new DateLogUtil().getY_M_D() + "debug_log.txt";
        this.b = application.getExternalFilesDir("") + "/log/" + new DateLogUtil().getY_M_D() + "ble_status.txt";
        this.c = application.getExternalFilesDir("") + "/log/" + new DateLogUtil().getY_M_D() + "ble_notify.txt";
        this.d = application.getExternalFilesDir("") + "/log/" + new DateLogUtil().getY_M_D() + "ble_write.txt";
        StringBuilder sb = new StringBuilder();
        sb.append(application.getExternalFilesDir(""));
        sb.append("/log/");
        createDirs(sb.toString());
    }

    public void setDebug(boolean z) {
        this.e = z;
    }

    public void wtf(String str) throws Throwable {
        if (this.a != null && this.e) {
            writeToFile(new DateLogUtil().getY_M_D_H_M_S() + ":" + str + "\n", this.a);
        }
    }

    public void wtfNotify(String str) throws Throwable {
        if (this.c != null && this.e) {
            writeToFile(new DateLogUtil().getY_M_D_H_M_S() + ":" + str + "\n", this.c);
        }
    }

    public void wtfStatus(String str) throws Throwable {
        if (this.b != null && this.e) {
            writeToFile(new DateLogUtil().getY_M_D_H_M_S() + ":" + str + "\n", this.b);
        }
    }

    public void wtfWrite(String str) throws Throwable {
        if (this.d != null && this.e) {
            writeToFile(new DateLogUtil().getY_M_D_H_M_S() + ":" + str + "\n", this.d);
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x0017 -> B:26:0x002c). Please report as a decompilation issue!!! */
    public void writeToFile(File file, String str) throws Throwable {
        FileWriter fileWriter = null;
        try {
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            try {
                FileWriter fileWriter2 = new FileWriter(file, true);
                try {
                    fileWriter2.write(str);
                    fileWriter2.write("\r\n");
                    fileWriter2.flush();
                    fileWriter2.close();
                } catch (Exception e2) {
                    e = e2;
                    fileWriter = fileWriter2;
                    e.printStackTrace();
                    if (fileWriter != null) {
                        fileWriter.close();
                    }
                } catch (Throwable th) {
                    th = th;
                    fileWriter = fileWriter2;
                    if (fileWriter != null) {
                        try {
                            fileWriter.close();
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Exception e4) {
                e = e4;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
