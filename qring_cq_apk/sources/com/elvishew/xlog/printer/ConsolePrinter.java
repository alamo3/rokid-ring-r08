package com.elvishew.xlog.printer;

import com.elvishew.xlog.flattener.Flattener;
import com.elvishew.xlog.internal.DefaultsFactory;

/* JADX INFO: loaded from: classes3.dex */
public class ConsolePrinter implements Printer {
    public Flattener a;

    public ConsolePrinter() {
        this.a = DefaultsFactory.createFlattener();
    }

    @Override // com.elvishew.xlog.printer.Printer
    public void println(int i, String str, String str2) {
        System.out.println(this.a.flatten(i, str, str2).toString());
    }

    public ConsolePrinter(Flattener flattener) {
        this.a = flattener;
    }
}
