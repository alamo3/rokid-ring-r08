package net.sourceforge.pinyin4j.format;

/* JADX INFO: loaded from: classes5.dex */
public final class HanyuPinyinOutputFormat {
    public HanyuPinyinVCharType a;
    public HanyuPinyinCaseType b;
    public HanyuPinyinToneType c;

    public HanyuPinyinOutputFormat() {
        restoreDefault();
    }

    public HanyuPinyinCaseType getCaseType() {
        return this.b;
    }

    public HanyuPinyinToneType getToneType() {
        return this.c;
    }

    public HanyuPinyinVCharType getVCharType() {
        return this.a;
    }

    public void restoreDefault() {
        this.a = HanyuPinyinVCharType.b;
        this.b = HanyuPinyinCaseType.c;
        this.c = HanyuPinyinToneType.b;
    }

    public void setCaseType(HanyuPinyinCaseType hanyuPinyinCaseType) {
        this.b = hanyuPinyinCaseType;
    }

    public void setToneType(HanyuPinyinToneType hanyuPinyinToneType) {
        this.c = hanyuPinyinToneType;
    }

    public void setVCharType(HanyuPinyinVCharType hanyuPinyinVCharType) {
        this.a = hanyuPinyinVCharType;
    }
}
