package com.elvishew.xlog.printer.file.backup;

import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public interface BackupStrategy2 extends BackupStrategy {
    String getBackupFileName(String str, int i);

    int getMaxBackupIndex();

    @Override // com.elvishew.xlog.printer.file.backup.BackupStrategy
    /* synthetic */ boolean shouldBackup(File file);
}
