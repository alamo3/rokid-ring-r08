package net.sourceforge.pinyin4j;

/* JADX INFO: loaded from: classes5.dex */
class PinyinRomanizationType {
    public static final PinyinRomanizationType b = new PinyinRomanizationType("Hanyu");
    public static final PinyinRomanizationType c = new PinyinRomanizationType("Wade");
    public static final PinyinRomanizationType d = new PinyinRomanizationType("MPSII");
    public static final PinyinRomanizationType e = new PinyinRomanizationType("Yale");
    public static final PinyinRomanizationType f = new PinyinRomanizationType("Tongyong");
    public static final PinyinRomanizationType g = new PinyinRomanizationType("Gwoyeu");
    public String a;

    public PinyinRomanizationType(String str) {
        setTagName(str);
    }

    public String getTagName() {
        return this.a;
    }

    public void setTagName(String str) {
        this.a = str;
    }
}
