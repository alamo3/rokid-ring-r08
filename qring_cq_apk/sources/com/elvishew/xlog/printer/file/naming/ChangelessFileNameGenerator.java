package com.elvishew.xlog.printer.file.naming;

/* JADX INFO: loaded from: classes3.dex */
public class ChangelessFileNameGenerator implements FileNameGenerator {
    public final String a;

    public ChangelessFileNameGenerator(String str) {
        this.a = str;
    }

    @Override // com.elvishew.xlog.printer.file.naming.FileNameGenerator
    public String generateFileName(int i, long j) {
        return this.a;
    }

    @Override // com.elvishew.xlog.printer.file.naming.FileNameGenerator
    public boolean isFileNameChangeable() {
        return false;
    }
}
