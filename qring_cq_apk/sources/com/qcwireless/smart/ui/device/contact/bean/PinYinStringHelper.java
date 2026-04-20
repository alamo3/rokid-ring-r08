package com.qcwireless.smart.ui.device.contact.bean;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
import net.sourceforge.pinyin4j.PinyinHelper;
import net.sourceforge.pinyin4j.format.HanyuPinyinCaseType;
import net.sourceforge.pinyin4j.format.HanyuPinyinOutputFormat;
import net.sourceforge.pinyin4j.format.HanyuPinyinToneType;
import net.sourceforge.pinyin4j.format.HanyuPinyinVCharType;
import net.sourceforge.pinyin4j.format.exception.BadHanyuPinyinOutputFormatCombination;

/* JADX INFO: loaded from: classes4.dex */
public class PinYinStringHelper {
    public static Map a;

    static {
        HashMap map = new HashMap();
        a = map;
        map.put("重", "虫");
        a.put("贾", "甲");
        a.put("瞿", "渠");
        a.put("单", "擅");
        a.put("沈", "审");
        a.put("解", "谢");
        a.put("俞", "于");
        a.put("曾", "增");
    }

    public static String getAlpha(String str) {
        if (str == null || str.trim().length() == 0) {
            return "#";
        }
        if (!isHanzi(str) && !isLetter(str)) {
            return "#";
        }
        char cCharAt = str.trim().substring(0, 1).charAt(0);
        if (!Pattern.compile("^[A-Za-z]+$").matcher(cCharAt + "").matches()) {
            String headChar = getHeadChar(str);
            return (headChar == null || headChar.length() <= 0) ? "#" : headChar.substring(0, 1);
        }
        return (cCharAt + "").toUpperCase();
    }

    public static String getFirstPingYin(String str) {
        if (str.length() < 1) {
            return null;
        }
        if (!isHanzi(str)) {
            return str.substring(0, 1).toUpperCase();
        }
        String strSubstring = str.substring(0, 1);
        if (a.containsKey(strSubstring)) {
            strSubstring = (String) a.get(strSubstring);
        }
        char[] charArray = strSubstring.toCharArray();
        String[] strArr = new String[charArray.length];
        HanyuPinyinOutputFormat hanyuPinyinOutputFormat = new HanyuPinyinOutputFormat();
        hanyuPinyinOutputFormat.setCaseType(HanyuPinyinCaseType.c);
        hanyuPinyinOutputFormat.setToneType(HanyuPinyinToneType.c);
        hanyuPinyinOutputFormat.setVCharType(HanyuPinyinVCharType.c);
        int length = charArray.length;
        String str2 = "";
        for (int i = 0; i < length; i++) {
            try {
                str2 = Character.toString(charArray[i]).matches("[\\u4E00-\\u9FA5]+") ? str2 + PinyinHelper.toHanyuPinyinStringArray(charArray[i], hanyuPinyinOutputFormat)[0] : str2 + Character.toString(charArray[i]);
            } catch (BadHanyuPinyinOutputFormatCombination e) {
                e.printStackTrace();
                return str2.toUpperCase();
            }
        }
        return str2.toUpperCase();
    }

    public static String getHeadChar(String str) {
        String str2;
        if (str == null) {
            return "#";
        }
        try {
            if (str.trim().length() < 1) {
                return "#";
            }
            String strSubstring = str.trim().substring(0, 1);
            if (a.containsKey(strSubstring)) {
                str = (String) a.get(strSubstring);
            }
            char cCharAt = str.charAt(0);
            String[] hanyuPinyinStringArray = PinyinHelper.toHanyuPinyinStringArray(cCharAt);
            if (hanyuPinyinStringArray != null) {
                str2 = "" + hanyuPinyinStringArray[0].charAt(0);
            } else {
                str2 = "" + cCharAt;
            }
            return str2.toUpperCase();
        } catch (Exception e) {
            e.printStackTrace();
            return "#";
        }
    }

    public static String getPinYinHeadChar(String str) {
        if (str.trim().length() < 1) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            String[] hanyuPinyinStringArray = PinyinHelper.toHanyuPinyinStringArray(cCharAt);
            if (hanyuPinyinStringArray != null) {
                sb.append(hanyuPinyinStringArray[0].charAt(0));
            } else {
                sb.append(cCharAt);
            }
        }
        return sb.toString().toUpperCase();
    }

    public static String getPingYin(String str) {
        if (str.trim().length() < 1) {
            return null;
        }
        String strSubstring = str.trim().substring(0, 1);
        if (a.containsKey(strSubstring)) {
            str = str.replace(strSubstring, (CharSequence) a.get(strSubstring));
        }
        char[] charArray = str.toCharArray();
        String[] strArr = new String[charArray.length];
        HanyuPinyinOutputFormat hanyuPinyinOutputFormat = new HanyuPinyinOutputFormat();
        hanyuPinyinOutputFormat.setCaseType(HanyuPinyinCaseType.c);
        hanyuPinyinOutputFormat.setToneType(HanyuPinyinToneType.c);
        hanyuPinyinOutputFormat.setVCharType(HanyuPinyinVCharType.c);
        int length = charArray.length;
        String str2 = "";
        for (int i = 0; i < length; i++) {
            try {
                str2 = Character.toString(charArray[i]).matches("[\\u4E00-\\u9FA5]+") ? str2 + PinyinHelper.toHanyuPinyinStringArray(charArray[i], hanyuPinyinOutputFormat)[0] : str2 + Character.toString(charArray[i]);
            } catch (BadHanyuPinyinOutputFormatCombination e) {
                e.printStackTrace();
                return str2.toUpperCase();
            }
        }
        return str2.toUpperCase();
    }

    public static boolean isHanzi(String str) {
        char cCharAt = str.charAt(0);
        Pattern patternCompile = Pattern.compile("[\\u4E00-\\u9FA5]+");
        StringBuilder sb = new StringBuilder();
        sb.append(cCharAt);
        sb.append("");
        return patternCompile.matcher(sb.toString()).matches();
    }

    public static boolean isLetter(String str) {
        char cCharAt = str.charAt(0);
        Pattern patternCompile = Pattern.compile("^[A-Za-z]+$");
        StringBuilder sb = new StringBuilder();
        sb.append(cCharAt);
        sb.append("");
        return patternCompile.matcher(sb.toString()).matches();
    }
}
