package com.qcwireless.smart.ui.device.ebook.bean;

import com.qcwireless.smart.ui.device.contact.bean.PinYinStringHelper;
import java.util.Comparator;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public class EbookSortComparator implements Comparator {
    public int a = 0;

    private int compareString(String str, String str2) {
        int iCompareTo;
        int iCompareTo2;
        int iCompareTo3;
        this.a++;
        if (str.length() == 0 && str2.length() == 0) {
            return 0;
        }
        if (str.length() == 0) {
            return -1;
        }
        if (str2.length() == 0) {
            return 1;
        }
        String strSubstring = str.substring(0, 1);
        String strSubstring2 = str2.substring(0, 1);
        int firstCharType = getFirstCharType(str);
        int firstCharType2 = getFirstCharType(str2);
        if (firstCharType > firstCharType2) {
            return -1;
        }
        if (firstCharType < firstCharType2) {
            return 1;
        }
        if (firstCharType < 9 && firstCharType2 < 9) {
            int iCompareTo4 = strSubstring.compareTo(strSubstring2);
            return iCompareTo4 != 0 ? iCompareTo4 : compareString(str.substring(1), str2.substring(1));
        }
        String strSubstring3 = PinYinStringHelper.getFirstPingYin(str).substring(0, 1);
        String strSubstring4 = PinYinStringHelper.getFirstPingYin(str2).substring(0, 1);
        if (this.a == 1 && (iCompareTo3 = strSubstring3.compareTo(strSubstring4)) != 0) {
            return iCompareTo3;
        }
        int firstCharType22 = getFirstCharType2(str);
        int firstCharType23 = getFirstCharType2(str2);
        if (firstCharType22 > firstCharType23) {
            return -1;
        }
        if (firstCharType22 < firstCharType23) {
            return 1;
        }
        if (this.a != 1 && (iCompareTo2 = strSubstring3.compareTo(strSubstring4)) != 0) {
            return iCompareTo2;
        }
        if (isLetter(str) && isLetter(str2) && (iCompareTo = strSubstring.compareTo(strSubstring2)) != 0) {
            return iCompareTo;
        }
        if (isHanzi(str) && isHanzi(str2)) {
            int iCompareTo5 = PinYinStringHelper.getFirstPingYin(str).compareTo(PinYinStringHelper.getFirstPingYin(str2));
            if (iCompareTo5 != 0) {
                return iCompareTo5;
            }
            int iCompareTo6 = strSubstring.compareTo(strSubstring2);
            if (iCompareTo6 != 0) {
                return iCompareTo6;
            }
        }
        return compareString(str.substring(1), str2.substring(1));
    }

    private int getFirstCharType(String str) {
        if (isHanzi(str) || isLetter(str)) {
            return 10;
        }
        return isNumber(str) ? 8 : 0;
    }

    private int getFirstCharType2(String str) {
        if (isHanzi(str)) {
            return 10;
        }
        if (isLetter(str)) {
            return 9;
        }
        return isNumber(str) ? 8 : 0;
    }

    private boolean isHanzi(String str) {
        char cCharAt = str.charAt(0);
        return Pattern.compile("[\\u4E00-\\u9FA5]+").matcher(cCharAt + "").matches();
    }

    private boolean isLetter(String str) {
        char cCharAt = str.charAt(0);
        return Pattern.compile("^[A-Za-z]+$").matcher(cCharAt + "").matches();
    }

    private boolean isNumber(String str) {
        char cCharAt = str.charAt(0);
        return Pattern.compile("^[1-9]+$").matcher(cCharAt + "").matches();
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        Ebook ebook = (Ebook) obj;
        if (ebook.getFirstName().equals("#") && !((Ebook) obj2).getFirstName().equals("#")) {
            return 1;
        }
        if (ebook.getFirstName().equals("#") || !((Ebook) obj2).getFirstName().equals("#")) {
            return ebook.getFirstName().compareToIgnoreCase(((Ebook) obj2).getFirstName());
        }
        return -1;
    }
}
