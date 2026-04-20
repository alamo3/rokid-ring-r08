package com.elvishew.xlog.printer.file.backup;

import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public class FileSizeBackupStrategy2 extends AbstractBackupStrategy {
    public long a;
    public int b;

    public FileSizeBackupStrategy2(long j, int i) {
        this.a = j;
        this.b = i;
    }

    @Override // com.elvishew.xlog.printer.file.backup.AbstractBackupStrategy, com.elvishew.xlog.printer.file.backup.BackupStrategy2
    public int getMaxBackupIndex() {
        return this.b;
    }

    @Override // com.elvishew.xlog.printer.file.backup.AbstractBackupStrategy, com.elvishew.xlog.printer.file.backup.BackupStrategy2, com.elvishew.xlog.printer.file.backup.BackupStrategy
    public boolean shouldBackup(File file) {
        return file.length() > this.a;
    }
}
