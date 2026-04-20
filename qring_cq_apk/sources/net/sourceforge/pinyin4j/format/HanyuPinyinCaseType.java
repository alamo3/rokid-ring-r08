package net.sourceforge.pinyin4j.format;

/* JADX INFO: loaded from: classes5.dex */
public class HanyuPinyinCaseType {
    public static final HanyuPinyinCaseType b = new HanyuPinyinCaseType("UPPERCASE");
    public static final HanyuPinyinCaseType c = new HanyuPinyinCaseType("LOWERCASE");
    public String a;

    public HanyuPinyinCaseType(String str) {
        setName(str);
    }

    public String getName() {
        return this.a;
    }

    public void setName(String str) {
        this.a = str;
    }
}
