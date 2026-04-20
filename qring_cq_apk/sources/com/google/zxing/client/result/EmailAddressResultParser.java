package com.google.zxing.client.result;

import com.google.zxing.Result;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class EmailAddressResultParser extends ResultParser {
    public static final Pattern f = Pattern.compile(",");

    @Override // com.google.zxing.client.result.ResultParser
    public EmailAddressParsedResult parse(Result result) {
        String[] strArr;
        String[] strArr2;
        String[] strArr3;
        String str;
        String str2;
        String str3;
        String massagedText = ResultParser.getMassagedText(result);
        if (!massagedText.startsWith("mailto:") && !massagedText.startsWith("MAILTO:")) {
            if (EmailDoCoMoResultParser.isBasicallyValidEmailAddress(massagedText)) {
                return new EmailAddressParsedResult(massagedText);
            }
            return null;
        }
        String strSubstring = massagedText.substring(7);
        int iIndexOf = strSubstring.indexOf(63);
        if (iIndexOf >= 0) {
            strSubstring = strSubstring.substring(0, iIndexOf);
        }
        try {
            String strUrlDecode = ResultParser.urlDecode(strSubstring);
            String[] strArrSplit = !strUrlDecode.isEmpty() ? f.split(strUrlDecode) : null;
            Map<String, String> nameValuePairs = ResultParser.parseNameValuePairs(massagedText);
            if (nameValuePairs != null) {
                if (strArrSplit == null && (str3 = nameValuePairs.get("to")) != null) {
                    strArrSplit = f.split(str3);
                }
                String str4 = nameValuePairs.get("cc");
                String[] strArrSplit2 = str4 != null ? f.split(str4) : null;
                String str5 = nameValuePairs.get("bcc");
                String[] strArrSplit3 = str5 != null ? f.split(str5) : null;
                String str6 = nameValuePairs.get("subject");
                str2 = nameValuePairs.get("body");
                strArr = strArrSplit;
                strArr3 = strArrSplit3;
                strArr2 = strArrSplit2;
                str = str6;
            } else {
                strArr = strArrSplit;
                strArr2 = null;
                strArr3 = null;
                str = null;
                str2 = null;
            }
            return new EmailAddressParsedResult(strArr, strArr2, strArr3, str, str2);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }
}
