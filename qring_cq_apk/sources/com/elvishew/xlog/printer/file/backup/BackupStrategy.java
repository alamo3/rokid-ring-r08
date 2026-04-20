package com.elvishew.xlog.printer.file.backup;

import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public interface BackupStrategy {
    boolean shouldBackup(File file);
}
