package com.elvishew.xlog.printer.file.backup;

import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class FileSizeBackupStrategy implements BackupStrategy {
    public long a;

    public FileSizeBackupStrategy(long j) {
        this.a = j;
    }

    @Override // com.elvishew.xlog.printer.file.backup.BackupStrategy
    public boolean shouldBackup(File file) {
        return file.length() > this.a;
    }
}
