package com.elvishew.xlog.printer.file.clean;

import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public class NeverCleanStrategy implements CleanStrategy {
    @Override // com.elvishew.xlog.printer.file.clean.CleanStrategy
    public boolean shouldClean(File file) {
        return false;
    }
}
