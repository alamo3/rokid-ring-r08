package com.hp.hpl.sparta;

/* JADX INFO: loaded from: classes4.dex */
interface DocumentSource extends ParseSource {
    Document getDocument();

    @Override // com.hp.hpl.sparta.ParseSource
    /* synthetic */ int getLineNumber();

    @Override // com.hp.hpl.sparta.ParseSource
    /* synthetic */ String getSystemId();
}
