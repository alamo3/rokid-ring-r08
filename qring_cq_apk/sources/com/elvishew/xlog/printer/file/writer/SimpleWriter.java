package com.elvishew.xlog.printer.file.writer;

import com.elvishew.xlog.internal.Platform;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;

/* JADX INFO: loaded from: classes3.dex */
public class SimpleWriter extends Writer {
    public String a;
    public File b;
    public BufferedWriter c;

    @Override // com.elvishew.xlog.printer.file.writer.Writer
    public void appendLog(String str) {
        try {
            this.c.write(str);
            this.c.newLine();
            this.c.flush();
        } catch (Exception e) {
            Platform.get().warn("append log failed: " + e.getMessage());
        }
    }

    @Override // com.elvishew.xlog.printer.file.writer.Writer
    public boolean close() {
        BufferedWriter bufferedWriter = this.c;
        if (bufferedWriter != null) {
            try {
                bufferedWriter.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        this.c = null;
        this.a = null;
        this.b = null;
        return true;
    }

    @Override // com.elvishew.xlog.printer.file.writer.Writer
    public File getOpenedFile() {
        return this.b;
    }

    @Override // com.elvishew.xlog.printer.file.writer.Writer
    public String getOpenedFileName() {
        return this.a;
    }

    @Override // com.elvishew.xlog.printer.file.writer.Writer
    public boolean isOpened() {
        return this.c != null && this.b.exists();
    }

    public void onNewFileCreated(File file) {
    }

    @Override // com.elvishew.xlog.printer.file.writer.Writer
    public boolean open(File file) {
        boolean z;
        this.a = file.getName();
        this.b = file;
        if (file.exists()) {
            z = false;
        } else {
            try {
                File parentFile = this.b.getParentFile();
                if (!parentFile.exists()) {
                    parentFile.mkdirs();
                }
                this.b.createNewFile();
                z = true;
            } catch (Exception e) {
                e.printStackTrace();
                close();
                return false;
            }
        }
        try {
            this.c = new BufferedWriter(new FileWriter(this.b, true));
            if (z) {
                onNewFileCreated(this.b);
            }
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            close();
            return false;
        }
    }
}
