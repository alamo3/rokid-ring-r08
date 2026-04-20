package net.sourceforge.pinyin4j.format;

/* JADX INFO: loaded from: classes5.dex */
public class HanyuPinyinToneType {
    public static final HanyuPinyinToneType b = new HanyuPinyinToneType("WITH_TONE_NUMBER");
    public static final HanyuPinyinToneType c = new HanyuPinyinToneType("WITHOUT_TONE");
    public static final HanyuPinyinToneType d = new HanyuPinyinToneType("WITH_TONE_MARK");
    public String a;

    public HanyuPinyinToneType(String str) {
        setName(str);
    }

    public String getName() {
        return this.a;
    }

    public void setName(String str) {
        this.a = str;
    }
}
