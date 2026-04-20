package com.hp.hpl.sparta;

/* JADX INFO: loaded from: classes4.dex */
class BuildDocument implements DocumentSource, ParseHandler {
    public final ParseLog c;
    public Element d;
    public final Document e;
    public ParseSource f;

    public BuildDocument() {
        this(null);
    }

    @Override // com.hp.hpl.sparta.ParseHandler
    public void characters(char[] cArr, int i, int i2) {
        Element element = this.d;
        if (element.getLastChild() instanceof Text) {
            ((Text) element.getLastChild()).appendData(cArr, i, i2);
        } else {
            element.appendChildNoChecking(new Text(new String(cArr, i, i2)));
        }
    }

    @Override // com.hp.hpl.sparta.ParseHandler
    public void endDocument() {
    }

    @Override // com.hp.hpl.sparta.ParseHandler
    public void endElement(Element element) {
        this.d = this.d.getParentNode();
    }

    @Override // com.hp.hpl.sparta.DocumentSource
    public Document getDocument() {
        return this.e;
    }

    @Override // com.hp.hpl.sparta.DocumentSource, com.hp.hpl.sparta.ParseSource
    public int getLineNumber() {
        ParseSource parseSource = this.f;
        if (parseSource != null) {
            return parseSource.getLineNumber();
        }
        return -1;
    }

    @Override // com.hp.hpl.sparta.ParseHandler
    public ParseSource getParseSource() {
        return this.f;
    }

    @Override // com.hp.hpl.sparta.DocumentSource, com.hp.hpl.sparta.ParseSource
    public String getSystemId() {
        ParseSource parseSource = this.f;
        if (parseSource != null) {
            return parseSource.getSystemId();
        }
        return null;
    }

    @Override // com.hp.hpl.sparta.ParseHandler
    public void setParseSource(ParseSource parseSource) {
        this.f = parseSource;
        this.e.setSystemId(parseSource.toString());
    }

    @Override // com.hp.hpl.sparta.ParseHandler
    public void startDocument() {
    }

    @Override // com.hp.hpl.sparta.ParseHandler
    public void startElement(Element element) {
        Element element2 = this.d;
        if (element2 == null) {
            this.e.setDocumentElement(element);
        } else {
            element2.appendChild(element);
        }
        this.d = element;
    }

    @Override // com.hp.hpl.sparta.ParseSource
    public String toString() {
        if (this.f == null) {
            return null;
        }
        return "BuildDoc: " + this.f.toString();
    }

    public BuildDocument(ParseLog parseLog) {
        this.d = null;
        this.e = new Document();
        this.f = null;
        this.c = parseLog == null ? ParseSource.a : parseLog;
    }
}
