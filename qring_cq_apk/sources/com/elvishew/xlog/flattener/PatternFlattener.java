package com.elvishew.xlog.flattener;

import com.elvishew.xlog.LogLevel;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public class PatternFlattener implements Flattener, Flattener2 {
    public static final Pattern c = Pattern.compile("\\{([^{}]*)\\}");
    public String a;
    public List b;

    public static class DateFiller extends ParameterFiller {
        public String c;
        public ThreadLocal d;

        public DateFiller(String str, String str2, String str3) {
            super(str, str2);
            ThreadLocal<SimpleDateFormat> threadLocal = new ThreadLocal<SimpleDateFormat>() { // from class: com.elvishew.xlog.flattener.PatternFlattener.DateFiller.1
                @Override // java.lang.ThreadLocal
                public SimpleDateFormat initialValue() {
                    return new SimpleDateFormat(DateFiller.this.c, Locale.US);
                }
            };
            this.d = threadLocal;
            this.c = str3;
            try {
                threadLocal.get().format(new Date());
            } catch (Exception e) {
                throw new IllegalArgumentException("Bad date pattern: " + str3, e);
            }
        }

        @Override // com.elvishew.xlog.flattener.PatternFlattener.ParameterFiller
        public String fill(String str, long j, int i, String str2, String str3) {
            return str.replace(this.a, ((SimpleDateFormat) this.d.get()).format(new Date(j)));
        }
    }

    public static class LevelFiller extends ParameterFiller {
        public boolean c;

        public LevelFiller(String str, String str2, boolean z) {
            super(str, str2);
            this.c = z;
        }

        @Override // com.elvishew.xlog.flattener.PatternFlattener.ParameterFiller
        public String fill(String str, long j, int i, String str2, String str3) {
            return this.c ? str.replace(this.a, LogLevel.getLevelName(i)) : str.replace(this.a, LogLevel.getShortLevelName(i));
        }
    }

    public static class MessageFiller extends ParameterFiller {
        public MessageFiller(String str, String str2) {
            super(str, str2);
        }

        @Override // com.elvishew.xlog.flattener.PatternFlattener.ParameterFiller
        public String fill(String str, long j, int i, String str2, String str3) {
            return str.replace(this.a, str3);
        }
    }

    public static abstract class ParameterFiller {
        public String a;
        public String b;

        public ParameterFiller(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        public abstract String fill(String str, long j, int i, String str2, String str3);
    }

    public static class TagFiller extends ParameterFiller {
        public TagFiller(String str, String str2) {
            super(str, str2);
        }

        @Override // com.elvishew.xlog.flattener.PatternFlattener.ParameterFiller
        public String fill(String str, long j, int i, String str2, String str3) {
            return str.replace(this.a, str2);
        }
    }

    public PatternFlattener(String str) {
        if (str == null) {
            throw new NullPointerException("Pattern should not be null");
        }
        this.a = str;
        List<ParameterFiller> parameters = parseParameters(parsePattern(str));
        this.b = parameters;
        if (parameters.size() != 0) {
            return;
        }
        throw new IllegalArgumentException("No recognizable parameter found in the pattern " + str);
    }

    public static DateFiller parseDateParameter(String str, String str2) {
        if (str2.startsWith("d ") && str2.length() > 2) {
            return new DateFiller(str, str2, str2.substring(2));
        }
        if (str2.equals("d")) {
            return new DateFiller(str, str2, "yyyy-MM-dd HH:mm:ss.SSS");
        }
        return null;
    }

    public static LevelFiller parseLevelParameter(String str, String str2) {
        if (str2.equals("l")) {
            return new LevelFiller(str, str2, false);
        }
        if (str2.equals("L")) {
            return new LevelFiller(str, str2, true);
        }
        return null;
    }

    public static MessageFiller parseMessageParameter(String str, String str2) {
        if (str2.equals("m")) {
            return new MessageFiller(str, str2);
        }
        return null;
    }

    private static ParameterFiller parseParameter(String str) {
        String str2 = "{" + str + "}";
        String strTrim = str.trim();
        DateFiller dateParameter = parseDateParameter(str2, strTrim);
        if (dateParameter != null) {
            return dateParameter;
        }
        LevelFiller levelParameter = parseLevelParameter(str2, strTrim);
        if (levelParameter != null) {
            return levelParameter;
        }
        TagFiller tagParameter = parseTagParameter(str2, strTrim);
        if (tagParameter != null) {
            return tagParameter;
        }
        MessageFiller messageParameter = parseMessageParameter(str2, strTrim);
        if (messageParameter != null) {
            return messageParameter;
        }
        return null;
    }

    private static List<ParameterFiller> parseParameters(List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            ParameterFiller parameter = parseParameter(it.next());
            if (parameter != null) {
                arrayList.add(parameter);
            }
        }
        return arrayList;
    }

    public static List<String> parsePattern(String str) {
        ArrayList arrayList = new ArrayList(4);
        Matcher matcher = c.matcher(str);
        while (matcher.find()) {
            arrayList.add(matcher.group(1));
        }
        return arrayList;
    }

    public static TagFiller parseTagParameter(String str, String str2) {
        if (str2.equals("t")) {
            return new TagFiller(str, str2);
        }
        return null;
    }

    @Override // com.elvishew.xlog.flattener.Flattener
    public CharSequence flatten(int i, String str, String str2) {
        return flatten(System.currentTimeMillis(), i, str, str2);
    }

    @Override // com.elvishew.xlog.flattener.Flattener2
    public CharSequence flatten(long j, int i, String str, String str2) {
        String str3 = this.a;
        Iterator it = this.b.iterator();
        String strFill = str3;
        while (it.hasNext()) {
            strFill = ((ParameterFiller) it.next()).fill(strFill, j, i, str, str2);
        }
        return strFill;
    }
}
