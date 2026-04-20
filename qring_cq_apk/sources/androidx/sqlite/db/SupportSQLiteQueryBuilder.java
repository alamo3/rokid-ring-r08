package androidx.sqlite.db;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class SupportSQLiteQueryBuilder {
    public static final Pattern j = Pattern.compile("\\s*\\d+\\s*(,\\s*\\d+\\s*)?");
    public final String b;
    public String d;
    public Object[] e;
    public boolean a = false;
    public String[] c = null;
    public String f = null;
    public String g = null;
    public String h = null;
    public String i = null;

    private SupportSQLiteQueryBuilder(String str) {
        this.b = str;
    }

    private static void appendClause(StringBuilder sb, String str, String str2) {
        if (isEmpty(str2)) {
            return;
        }
        sb.append(str);
        sb.append(str2);
    }

    private static void appendColumns(StringBuilder sb, String[] strArr) {
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            String str = strArr[i];
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(str);
        }
        sb.append(' ');
    }

    public static SupportSQLiteQueryBuilder builder(String str) {
        return new SupportSQLiteQueryBuilder(str);
    }

    private static boolean isEmpty(String str) {
        return str == null || str.length() == 0;
    }

    public SupportSQLiteQueryBuilder columns(String[] strArr) {
        this.c = strArr;
        return this;
    }

    public SupportSQLiteQuery create() {
        if (isEmpty(this.f) && !isEmpty(this.g)) {
            throw new IllegalArgumentException("HAVING clauses are only permitted when using a groupBy clause");
        }
        StringBuilder sb = new StringBuilder(120);
        sb.append("SELECT ");
        if (this.a) {
            sb.append("DISTINCT ");
        }
        String[] strArr = this.c;
        if (strArr == null || strArr.length == 0) {
            sb.append(" * ");
        } else {
            appendColumns(sb, strArr);
        }
        sb.append(" FROM ");
        sb.append(this.b);
        appendClause(sb, " WHERE ", this.d);
        appendClause(sb, " GROUP BY ", this.f);
        appendClause(sb, " HAVING ", this.g);
        appendClause(sb, " ORDER BY ", this.h);
        appendClause(sb, " LIMIT ", this.i);
        return new SimpleSQLiteQuery(sb.toString(), this.e);
    }

    public SupportSQLiteQueryBuilder distinct() {
        this.a = true;
        return this;
    }

    public SupportSQLiteQueryBuilder groupBy(String str) {
        this.f = str;
        return this;
    }

    public SupportSQLiteQueryBuilder having(String str) {
        this.g = str;
        return this;
    }

    public SupportSQLiteQueryBuilder limit(String str) {
        if (isEmpty(str) || j.matcher(str).matches()) {
            this.i = str;
            return this;
        }
        throw new IllegalArgumentException("invalid LIMIT clauses:" + str);
    }

    public SupportSQLiteQueryBuilder orderBy(String str) {
        this.h = str;
        return this;
    }

    public SupportSQLiteQueryBuilder selection(String str, Object[] objArr) {
        this.d = str;
        this.e = objArr;
        return this;
    }
}
