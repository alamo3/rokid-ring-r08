package com.elvishew.xlog.printer.file.clean;

import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public class FileLastModifiedCleanStrategy implements CleanStrategy {
    public long a;

    public FileLastModifiedCleanStrategy(long j) {
        this.a = j;
    }

    @Override // com.elvishew.xlog.printer.file.clean.CleanStrategy
    public boolean shouldClean(File file) {
        return System.currentTimeMillis() - file.lastModified() > this.a;
    }
}
