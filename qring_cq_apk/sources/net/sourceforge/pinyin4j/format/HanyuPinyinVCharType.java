package net.sourceforge.pinyin4j.format;

/* JADX INFO: loaded from: classes5.dex */
public class HanyuPinyinVCharType {
    public static final HanyuPinyinVCharType b = new HanyuPinyinVCharType("WITH_U_AND_COLON");
    public static final HanyuPinyinVCharType c = new HanyuPinyinVCharType("WITH_V");
    public static final HanyuPinyinVCharType d = new HanyuPinyinVCharType("WITH_U_UNICODE");
    public String a;

    public HanyuPinyinVCharType(String str) {
        setName(str);
    }

    public String getName() {
        return this.a;
    }

    public void setName(String str) {
        this.a = str;
    }
}
