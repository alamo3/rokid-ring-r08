package com.hp.hpl.sparta;

import com.realsil.sdk.bbpro.equalizer.EqConstants;
import java.io.IOException;
import java.io.Reader;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes4.dex */
class ParseCharStream implements ParseSource {
    public static final char[] A;
    public static final char[] B;
    public static final char[] C;
    public static final char[] D;
    public static final char[] E;
    public static final char[] F;
    public static final char[] G;
    public static final char[] H;
    public static final char[] I;
    public static final char[] J;
    public static final char[] K;
    public static final char[] L;
    public static final char[] M;
    public static final char[] N;
    public static final char[] O;
    public static final char[] u = {'.', '-', '_', ':'};
    public static final boolean[] v = new boolean[128];
    public static final char[] w;
    public static final char[] x;
    public static final char[] y;
    public static final char[] z;
    public String c;
    public String d;
    public final Reader e;
    public final Hashtable f;
    public final Hashtable g;
    public final ParseLog h;
    public final String i;
    public int j;
    public boolean k;
    public final int l;
    public final char[] m;
    public int n;
    public int o;
    public boolean p;
    public final char[] q;
    public int r;
    public final CharCircBuffer s;
    public final ParseHandler t;

    static {
        for (char c = 0; c < 128; c = (char) (c + 1)) {
            v[c] = isNameChar(c);
        }
        w = "<!--".toCharArray();
        x = "-->".toCharArray();
        y = "<?".toCharArray();
        z = "?>".toCharArray();
        A = "<!DOCTYPE".toCharArray();
        B = "<?xml".toCharArray();
        C = "encoding".toCharArray();
        D = "version".toCharArray();
        E = new char[]{'_', '.', ':', '-'};
        F = "<!".toCharArray();
        G = "&#".toCharArray();
        H = "<!ENTITY".toCharArray();
        I = "NDATA".toCharArray();
        J = "SYSTEM".toCharArray();
        K = "PUBLIC".toCharArray();
        L = "<![CDATA[".toCharArray();
        M = "]]>".toCharArray();
        N = "/>".toCharArray();
        O = "</".toCharArray();
    }

    public ParseCharStream(String str, char[] cArr, ParseLog parseLog, String str2, ParseHandler parseHandler) throws ParseException, IOException {
        this(str, null, cArr, parseLog, str2, parseHandler);
    }

    private int fillBuf() throws IOException {
        if (this.p) {
            return -1;
        }
        int i = this.o;
        char[] cArr = this.m;
        if (i == cArr.length) {
            this.o = 0;
            this.n = 0;
        }
        Reader reader = this.e;
        int i2 = this.o;
        int i3 = reader.read(cArr, i2, cArr.length - i2);
        if (i3 <= 0) {
            this.p = true;
            return -1;
        }
        this.o += i3;
        return i3;
    }

    private boolean isCdSect() throws ParseException, IOException {
        return isSymbol(L);
    }

    private final boolean isChar(char c) throws ParseException, IOException {
        if (this.n < this.o || fillBuf() != -1) {
            return this.m[this.n] == c;
        }
        throw new ParseException(this, "unexpected end of expression.");
    }

    private final boolean isComment() throws ParseException, IOException {
        return isSymbol(w);
    }

    private boolean isDeclSep() throws ParseException, IOException {
        return isPeReference() || isS();
    }

    private boolean isDocTypeDecl() throws ParseException, IOException {
        return isSymbol(A);
    }

    private boolean isETag() throws ParseException, IOException {
        return isSymbol(O);
    }

    private boolean isEncodingDecl() throws ParseException, IOException {
        return isSymbol(C);
    }

    private boolean isEntityDecl() throws ParseException, IOException {
        return isSymbol(H);
    }

    private final boolean isEntityValue() throws ParseException, IOException {
        return isChar('\'', '\"');
    }

    private static boolean isExtender(char c) {
        if (c == 183 || c == 903 || c == 1600 || c == 3654 || c == 3782 || c == 12293 || c == 720 || c == 721 || c == 12445 || c == 12446) {
            return true;
        }
        switch (c) {
            case 12337:
            case 12338:
            case 12339:
            case 12340:
            case 12341:
                return true;
            default:
                switch (c) {
                    case 12540:
                    case 12541:
                    case 12542:
                        return true;
                    default:
                        return false;
                }
        }
    }

    private boolean isExternalId() throws ParseException, IOException {
        return isSymbol(J) || isSymbol(K);
    }

    private static final boolean isIn(char c, char[] cArr) {
        for (char c2 : cArr) {
            if (c == c2) {
                return true;
            }
        }
        return false;
    }

    private static boolean isLetter(char c) {
        return "abcdefghijklmnopqrstuvwxyz".indexOf(Character.toLowerCase(c)) != -1;
    }

    private boolean isMisc() throws ParseException, IOException {
        return isComment() || isPi() || isS();
    }

    private boolean isNameChar() throws ParseException, IOException {
        char cPeekChar = peekChar();
        return cPeekChar < 128 ? v[cPeekChar] : isNameChar(cPeekChar);
    }

    private boolean isPeReference() throws ParseException, IOException {
        return isChar('%');
    }

    private final boolean isPi() throws ParseException, IOException {
        return isSymbol(y);
    }

    private final boolean isReference() throws ParseException, IOException {
        return isChar('&');
    }

    private final boolean isS() throws ParseException, IOException {
        return isChar(' ', '\t', '\r', '\n');
    }

    private final boolean isSymbol(char[] cArr) throws ParseException, IOException {
        int length = cArr.length;
        if (this.o - this.n < length && fillBuf(length) <= 0) {
            this.j = -1;
            return false;
        }
        char[] cArr2 = this.m;
        int i = this.o;
        this.j = cArr2[i - 1];
        if (i - this.n < length) {
            return false;
        }
        for (int i2 = 0; i2 < length; i2++) {
            if (this.m[this.n + i2] != cArr[i2]) {
                return false;
            }
        }
        return true;
    }

    private boolean isVersionNumChar() throws ParseException, IOException {
        char cPeekChar = peekChar();
        return Character.isDigit(cPeekChar) || ('a' <= cPeekChar && cPeekChar <= 'z') || (('Z' <= cPeekChar && cPeekChar <= 'Z') || isIn(cPeekChar, E));
    }

    private boolean isXmlDecl() throws ParseException, IOException {
        return isSymbol(B);
    }

    private final char peekChar() throws ParseException, IOException {
        if (this.n < this.o || fillBuf() != -1) {
            return this.m[this.n];
        }
        throw new ParseException(this, "unexpected end of expression.");
    }

    private String readAttValue() throws ParseException, IOException {
        char c = readChar('\'', '\"');
        StringBuffer stringBuffer = new StringBuffer();
        while (!isChar(c)) {
            if (isReference()) {
                stringBuffer.append(readReference());
            } else {
                stringBuffer.append(readChar());
            }
        }
        readChar(c);
        return stringBuffer.toString();
    }

    private void readAttribute(Element element) throws ParseException, IOException {
        String name = readName();
        readEq();
        String attValue = readAttValue();
        if (element.getAttribute(name) != null) {
            this.h.warning("Element " + this + " contains attribute " + name + "more than once", this.c, getLineNumber());
        }
        element.setAttribute(name, attValue);
    }

    private void readCdSect() throws ParseException, IOException {
        char[] cArr;
        readSymbol(L);
        StringBuffer stringBuffer = null;
        int i = 0;
        while (true) {
            cArr = M;
            if (isSymbol(cArr)) {
                break;
            }
            if (i >= 255) {
                if (stringBuffer == null) {
                    stringBuffer = new StringBuffer(i);
                    stringBuffer.append(this.q, 0, i);
                } else {
                    stringBuffer.append(this.q, 0, i);
                }
                i = 0;
            }
            this.q[i] = readChar();
            i++;
        }
        readSymbol(cArr);
        if (stringBuffer == null) {
            this.t.characters(this.q, 0, i);
            return;
        }
        stringBuffer.append(this.q, 0, i);
        char[] charArray = stringBuffer.toString().toCharArray();
        this.t.characters(charArray, 0, charArray.length);
    }

    private final char readChar() throws ParseException, IOException {
        if (this.n >= this.o && fillBuf() == -1) {
            throw new ParseException(this, "unexpected end of expression.");
        }
        char[] cArr = this.m;
        int i = this.n;
        char c = cArr[i];
        if (c == '\n') {
            this.r++;
        }
        this.n = i + 1;
        return c;
    }

    private char readCharRef() throws ParseException, IOException {
        int i;
        readSymbol(G);
        if (isChar('x')) {
            readChar();
            i = 16;
        } else {
            i = 10;
        }
        int i2 = 0;
        while (!isChar(';')) {
            int i3 = i2 + 1;
            this.q[i2] = readChar();
            if (i3 >= 255) {
                this.h.warning("Tmp buffer overflow on readCharRef", this.c, getLineNumber());
                return ' ';
            }
            i2 = i3;
        }
        readChar(';');
        String str = new String(this.q, 0, i2);
        try {
            return (char) Integer.parseInt(str, i);
        } catch (NumberFormatException unused) {
            ParseLog parseLog = this.h;
            StringBuilder sb = new StringBuilder();
            sb.append("\"");
            sb.append(str);
            sb.append("\" is not a valid ");
            sb.append(i == 16 ? "hexadecimal" : "decimal");
            sb.append(" number");
            parseLog.warning(sb.toString(), this.c, getLineNumber());
            return ' ';
        }
    }

    private final void readComment() throws ParseException, IOException {
        readSymbol(w);
        while (true) {
            char[] cArr = x;
            if (isSymbol(cArr)) {
                readSymbol(cArr);
                return;
            }
            readChar();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void readContent() throws com.hp.hpl.sparta.ParseException, java.io.IOException {
        /*
            r5 = this;
            r5.readPossibleCharData()
            r0 = 1
        L4:
            if (r0 == 0) goto L4d
            boolean r1 = r5.isETag()
            r2 = 0
            if (r1 == 0) goto Lf
        Ld:
            r0 = r2
            goto L49
        Lf:
            boolean r1 = r5.isReference()
            if (r1 == 0) goto L20
            char[] r1 = r5.readReference()
            com.hp.hpl.sparta.ParseHandler r3 = r5.t
            int r4 = r1.length
            r3.characters(r1, r2, r4)
            goto L49
        L20:
            boolean r1 = r5.isCdSect()
            if (r1 == 0) goto L2a
            r5.readCdSect()
            goto L49
        L2a:
            boolean r1 = r5.isPi()
            if (r1 == 0) goto L34
            r5.readPi()
            goto L49
        L34:
            boolean r1 = r5.isComment()
            if (r1 == 0) goto L3e
            r5.readComment()
            goto L49
        L3e:
            r1 = 60
            boolean r1 = r5.isChar(r1)
            if (r1 == 0) goto Ld
            r5.readElement()
        L49:
            r5.readPossibleCharData()
            goto L4
        L4d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hp.hpl.sparta.ParseCharStream.readContent():void");
    }

    private void readDeclSep() throws ParseException, IOException {
        if (isPeReference()) {
            readPeReference();
        } else {
            readS();
        }
    }

    private void readDocTypeDecl() throws ParseException, IOException {
        readSymbol(A);
        readS();
        this.d = readName();
        if (isS()) {
            readS();
            if (!isChar('>') && !isChar('[')) {
                this.k = true;
                readExternalId();
                if (isS()) {
                    readS();
                }
            }
        }
        if (isChar('[')) {
            readChar();
            while (!isChar(']')) {
                if (isDeclSep()) {
                    readDeclSep();
                } else {
                    readMarkupDecl();
                }
            }
            readChar(']');
            if (isS()) {
                readS();
            }
        }
        readChar('>');
    }

    private void readETag(Element element) throws ParseException, IOException {
        readSymbol(O);
        String name = readName();
        if (!name.equals(element.getTagName())) {
            this.h.warning("end tag (" + name + ") does not match begin tag (" + element.getTagName() + ")", this.c, getLineNumber());
        }
        if (isS()) {
            readS();
        }
        readChar('>');
    }

    private final Element readElement() throws ParseException, IOException {
        Element element = new Element();
        boolean emptyElementTagOrSTag = readEmptyElementTagOrSTag(element);
        this.t.startElement(element);
        if (emptyElementTagOrSTag) {
            readContent();
            readETag(element);
        }
        this.t.endElement(element);
        return element;
    }

    private boolean readEmptyElementTagOrSTag(Element element) throws ParseException, IOException {
        readChar('<');
        element.setTagName(readName());
        while (isS()) {
            readS();
            if (!isChar('/', '>')) {
                readAttribute(element);
            }
        }
        if (isS()) {
            readS();
        }
        boolean zIsChar = isChar('>');
        if (zIsChar) {
            readChar('>');
        } else {
            readSymbol(N);
        }
        return zIsChar;
    }

    private String readEncodingDecl() throws ParseException, IOException {
        readSymbol(C);
        readEq();
        char c = readChar('\'', '\"');
        StringBuffer stringBuffer = new StringBuffer();
        while (!isChar(c)) {
            stringBuffer.append(readChar());
        }
        readChar(c);
        return stringBuffer.toString();
    }

    private void readEntityDecl() throws ParseException, IOException {
        String externalId;
        readSymbol(H);
        readS();
        if (isChar('%')) {
            readChar('%');
            readS();
            String name = readName();
            readS();
            this.g.put(name, isEntityValue() ? readEntityValue() : readExternalId());
        } else {
            String name2 = readName();
            readS();
            if (isEntityValue()) {
                externalId = readEntityValue();
            } else {
                if (!isExternalId()) {
                    throw new ParseException(this, "expecting double-quote, \"PUBLIC\" or \"SYSTEM\" while reading entity declaration");
                }
                externalId = readExternalId();
                if (isS()) {
                    readS();
                }
                char[] cArr = I;
                if (isSymbol(cArr)) {
                    readSymbol(cArr);
                    readS();
                    readName();
                }
            }
            this.f.put(name2, externalId);
        }
        if (isS()) {
            readS();
        }
        readChar('>');
    }

    private String readEntityRef() throws ParseException, IOException {
        readChar('&');
        String name = readName();
        String str = (String) this.f.get(name);
        if (str == null) {
            if (this.k) {
                this.h.warning("&" + name + "; not found -- possibly defined in external DTD)", this.c, getLineNumber());
            } else {
                this.h.warning("No declaration of &" + name + ";", this.c, getLineNumber());
            }
            str = "";
        }
        readChar(';');
        return str;
    }

    private final String readEntityValue() throws ParseException, IOException {
        char c = readChar('\'', '\"');
        StringBuffer stringBuffer = new StringBuffer();
        while (!isChar(c)) {
            if (isPeReference()) {
                stringBuffer.append(readPeReference());
            } else if (isReference()) {
                stringBuffer.append(readReference());
            } else {
                stringBuffer.append(readChar());
            }
        }
        readChar(c);
        return stringBuffer.toString();
    }

    private final void readEq() throws ParseException, IOException {
        if (isS()) {
            readS();
        }
        readChar('=');
        if (isS()) {
            readS();
        }
    }

    private String readExternalId() throws ParseException, IOException {
        char[] cArr = J;
        if (isSymbol(cArr)) {
            readSymbol(cArr);
        } else {
            char[] cArr2 = K;
            if (!isSymbol(cArr2)) {
                throw new ParseException(this, "expecting \"SYSTEM\" or \"PUBLIC\" while reading external ID");
            }
            readSymbol(cArr2);
            readS();
            readPubidLiteral();
        }
        readS();
        readSystemLiteral();
        return "(WARNING: external ID not read)";
    }

    private void readMarkupDecl() throws ParseException, IOException {
        if (isPi()) {
            readPi();
            return;
        }
        if (isComment()) {
            readComment();
            return;
        }
        if (isEntityDecl()) {
            readEntityDecl();
            return;
        }
        if (!isSymbol(F)) {
            throw new ParseException(this, "expecting processing instruction, comment, or \"<!\"");
        }
        while (!isChar('>')) {
            if (isChar('\'', '\"')) {
                char c = readChar();
                while (!isChar(c)) {
                    readChar();
                }
                readChar(c);
            } else {
                readChar();
            }
        }
        readChar('>');
    }

    private void readMisc() throws ParseException, IOException {
        if (isComment()) {
            readComment();
        } else if (isPi()) {
            readPi();
        } else {
            if (!isS()) {
                throw new ParseException(this, "expecting comment or processing instruction or space");
            }
            readS();
        }
    }

    private final String readName() throws ParseException, IOException {
        this.q[0] = readNameStartChar();
        StringBuffer stringBuffer = null;
        int i = 1;
        while (isNameChar()) {
            if (i >= 255) {
                if (stringBuffer == null) {
                    stringBuffer = new StringBuffer(i);
                    stringBuffer.append(this.q, 0, i);
                } else {
                    stringBuffer.append(this.q, 0, i);
                }
                i = 0;
            }
            this.q[i] = readChar();
            i++;
        }
        if (stringBuffer == null) {
            return Sparta.intern(new String(this.q, 0, i));
        }
        stringBuffer.append(this.q, 0, i);
        return stringBuffer.toString();
    }

    private char readNameStartChar() throws ParseException, IOException {
        char c = readChar();
        if (isLetter(c) || c == '_' || c == ':') {
            return c;
        }
        throw new ParseException(this, c, "letter, underscore, colon");
    }

    private String readPeReference() throws ParseException, IOException {
        readChar('%');
        String name = readName();
        String str = (String) this.g.get(name);
        if (str == null) {
            this.h.warning("No declaration of %" + name + ";", this.c, getLineNumber());
            str = "";
        }
        readChar(';');
        return str;
    }

    private final void readPi() throws ParseException, IOException {
        readSymbol(y);
        while (true) {
            char[] cArr = z;
            if (isSymbol(cArr)) {
                readSymbol(cArr);
                return;
            }
            readChar();
        }
    }

    private void readPossibleCharData() throws ParseException, IOException {
        int i;
        loop0: while (true) {
            i = 0;
            while (!isChar('<') && !isChar('&') && !isSymbol(M)) {
                this.q[i] = readChar();
                if (this.q[i] == '\r' && peekChar() == '\n') {
                    this.q[i] = readChar();
                }
                i++;
                if (i == 255) {
                    break;
                }
            }
            this.t.characters(this.q, 0, 255);
        }
        if (i > 0) {
            this.t.characters(this.q, 0, i);
        }
    }

    private void readProlog() throws ParseException, IOException {
        if (isXmlDecl()) {
            readXmlDecl();
        }
        while (isMisc()) {
            readMisc();
        }
        if (isDocTypeDecl()) {
            readDocTypeDecl();
            while (isMisc()) {
                readMisc();
            }
        }
    }

    private final void readPubidLiteral() throws ParseException, IOException {
        readSystemLiteral();
    }

    private final char[] readReference() throws ParseException, IOException {
        return isSymbol(G) ? new char[]{readCharRef()} : readEntityRef().toCharArray();
    }

    private final void readS() throws ParseException, IOException {
        readChar(' ', '\t', '\r', '\n');
        while (isChar(' ', '\t', '\r', '\n')) {
            readChar();
        }
    }

    private final void readSymbol(char[] cArr) throws ParseException, IOException {
        int length = cArr.length;
        if (this.o - this.n < length && fillBuf(length) <= 0) {
            this.j = -1;
            throw new ParseException(this, "end of XML file", cArr);
        }
        char[] cArr2 = this.m;
        int i = this.o;
        this.j = cArr2[i - 1];
        if (i - this.n < length) {
            throw new ParseException(this, "end of XML file", cArr);
        }
        for (int i2 = 0; i2 < length; i2++) {
            if (this.m[this.n + i2] != cArr[i2]) {
                throw new ParseException(this, new String(this.m, this.n, length), cArr);
            }
        }
        this.n += length;
    }

    private final void readSystemLiteral() throws ParseException, IOException {
        char c = readChar();
        while (peekChar() != c) {
            readChar();
        }
        readChar(c);
    }

    private void readVersionInfo() throws ParseException, IOException {
        readS();
        readSymbol(D);
        readEq();
        char c = readChar('\'', '\"');
        readVersionNum();
        readChar(c);
    }

    private void readVersionNum() throws ParseException, IOException {
        readChar();
        while (isVersionNumChar()) {
            readChar();
        }
    }

    private void readXmlDecl() throws ParseException, IOException {
        readSymbol(B);
        readVersionInfo();
        if (isS()) {
            readS();
        }
        if (isEncodingDecl()) {
            String encodingDecl = readEncodingDecl();
            if (this.i != null && !encodingDecl.toLowerCase().equals(this.i)) {
                throw new EncodingMismatchException(this.c, encodingDecl, this.i);
            }
        }
        while (true) {
            char[] cArr = z;
            if (isSymbol(cArr)) {
                readSymbol(cArr);
                return;
            }
            readChar();
        }
    }

    public final String getHistory() {
        return "";
    }

    public int getLastCharRead() {
        return this.j;
    }

    @Override // com.hp.hpl.sparta.ParseSource
    public int getLineNumber() {
        return this.r;
    }

    public ParseLog getLog() {
        return this.h;
    }

    @Override // com.hp.hpl.sparta.ParseSource
    public String getSystemId() {
        return this.c;
    }

    @Override // com.hp.hpl.sparta.ParseSource
    public String toString() {
        return this.c;
    }

    public ParseCharStream(String str, Reader reader, ParseLog parseLog, String str2, ParseHandler parseHandler) throws ParseException, IOException {
        this(str, reader, null, parseLog, str2, parseHandler);
    }

    public ParseCharStream(String str, Reader reader, char[] cArr, ParseLog parseLog, String str2, ParseHandler parseHandler) throws ParseException, IOException {
        this.d = null;
        Hashtable hashtable = new Hashtable();
        this.f = hashtable;
        this.g = new Hashtable();
        this.j = -2;
        this.k = false;
        this.l = EqConstants.CodeIndex.REALTIME_EQ_2;
        this.n = 0;
        this.o = 0;
        this.p = false;
        this.q = new char[255];
        this.r = 1;
        this.s = null;
        parseLog = parseLog == null ? ParseSource.a : parseLog;
        this.h = parseLog;
        this.i = str2 == null ? null : str2.toLowerCase();
        hashtable.put("lt", "<");
        hashtable.put("gt", ">");
        hashtable.put("amp", "&");
        hashtable.put("apos", "'");
        hashtable.put("quot", "\"");
        if (cArr != null) {
            this.m = cArr;
            this.n = 0;
            this.o = cArr.length;
            this.p = true;
            this.e = null;
        } else {
            this.e = reader;
            this.m = new char[EqConstants.CodeIndex.REALTIME_EQ_2];
            fillBuf();
        }
        this.c = str;
        this.t = parseHandler;
        parseHandler.setParseSource(this);
        readProlog();
        parseHandler.startDocument();
        Element element = readElement();
        String str3 = this.d;
        if (str3 != null && !str3.equals(element.getTagName())) {
            parseLog.warning("DOCTYPE name \"" + this.d + "\" not same as tag name, \"" + element.getTagName() + "\" of root element", this.c, getLineNumber());
        }
        while (isMisc()) {
            readMisc();
        }
        Reader reader2 = this.e;
        if (reader2 != null) {
            reader2.close();
        }
        this.t.endDocument();
    }

    private static boolean isNameChar(char c) {
        return Character.isDigit(c) || isLetter(c) || isIn(c, u) || isExtender(c);
    }

    private final boolean isChar(char c, char c2) throws ParseException, IOException {
        if (this.n >= this.o && fillBuf() == -1) {
            return false;
        }
        char c3 = this.m[this.n];
        return c3 == c || c3 == c2;
    }

    private final void readChar(char c) throws ParseException, IOException {
        char c2 = readChar();
        if (c2 != c) {
            throw new ParseException(this, c2, c);
        }
    }

    private final boolean isChar(char c, char c2, char c3, char c4) throws ParseException, IOException {
        if (this.n >= this.o && fillBuf() == -1) {
            return false;
        }
        char c5 = this.m[this.n];
        return c5 == c || c5 == c2 || c5 == c3 || c5 == c4;
    }

    private int fillBuf(int i) throws IOException {
        int i2;
        int i3;
        if (this.p) {
            return -1;
        }
        int i4 = 0;
        if (this.m.length - this.n < i) {
            int i5 = 0;
            while (true) {
                i2 = this.n;
                int i6 = i2 + i5;
                i3 = this.o;
                if (i6 >= i3) {
                    break;
                }
                char[] cArr = this.m;
                cArr[i5] = cArr[i2 + i5];
                i5++;
            }
            int i7 = i3 - i2;
            this.o = i7;
            this.n = 0;
            i4 = i7;
        }
        int iFillBuf = fillBuf();
        if (iFillBuf != -1) {
            return i4 + iFillBuf;
        }
        if (i4 == 0) {
            return -1;
        }
        return i4;
    }

    private final char readChar(char c, char c2) throws ParseException, IOException {
        char c3 = readChar();
        if (c3 == c || c3 == c2) {
            return c3;
        }
        throw new ParseException(this, c3, new char[]{c, c2});
    }

    private final char readChar(char c, char c2, char c3, char c4) throws ParseException, IOException {
        char c5 = readChar();
        if (c5 == c || c5 == c2 || c5 == c3 || c5 == c4) {
            return c5;
        }
        throw new ParseException(this, c5, new char[]{c, c2, c3, c4});
    }
}
