package net.sourceforge.pinyin4j;

import com.hp.hpl.sparta.Element;
import com.hp.hpl.sparta.ParseException;

/* JADX INFO: loaded from: classes5.dex */
class GwoyeuRomatzyhTranslator {
    public static String[] a = {"_I", "_II", "_III", "_IV", "_V"};

    public static String convertHanyuPinyinToGwoyeuRomatzyh(String str) {
        String strExtractPinyinString = TextHelper.extractPinyinString(str);
        String strExtractToneNumber = TextHelper.extractToneNumber(str);
        try {
            Element elementXpathSelectElement = GwoyeuRomatzyhResource.getInstance().getPinyinToGwoyeuMappingDoc().xpathSelectElement("//" + PinyinRomanizationType.b.getTagName() + "[text()='" + strExtractPinyinString + "']");
            if (elementXpathSelectElement == null) {
                return null;
            }
            return elementXpathSelectElement.xpathSelectString("../" + PinyinRomanizationType.g.getTagName() + a[Integer.parseInt(strExtractToneNumber) - 1] + "/text()");
        } catch (ParseException e) {
            e.printStackTrace();
            return null;
        }
    }
}
