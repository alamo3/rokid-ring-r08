package com.elvishew.xlog.printer.file.backup;

import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractBackupStrategy implements BackupStrategy2 {
    @Override // com.elvishew.xlog.printer.file.backup.BackupStrategy2
    public String getBackupFileName(String str, int i) {
        return str + ".bak." + i;
    }

    @Override // com.elvishew.xlog.printer.file.backup.BackupStrategy2
    public abstract /* synthetic */ int getMaxBackupIndex();

    @Override // com.elvishew.xlog.printer.file.backup.BackupStrategy2, com.elvishew.xlog.printer.file.backup.BackupStrategy
    public abstract /* synthetic */ boolean shouldBackup(File file);
}
