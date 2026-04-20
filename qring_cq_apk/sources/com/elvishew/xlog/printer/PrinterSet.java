package com.elvishew.xlog.printer;

/* JADX INFO: loaded from: classes3.dex */
public class PrinterSet implements Printer {
    public Printer[] a;

    public PrinterSet(Printer... printerArr) {
        this.a = printerArr;
    }

    @Override // com.elvishew.xlog.printer.Printer
    public void println(int i, String str, String str2) {
        for (Printer printer : this.a) {
            printer.println(i, str, str2);
        }
    }
}
