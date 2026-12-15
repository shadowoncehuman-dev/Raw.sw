package defpackage;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class jv2 {
    public static final char[] k = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final ArrayList f;
    public final List g;
    public final String h;
    public final String i;
    public final boolean j;

    public jv2(String str, String str2, String str3, String str4, int i, ArrayList arrayList, ArrayList arrayList2, String str5, String str6) {
        str.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
        this.f = arrayList;
        this.g = arrayList2;
        this.h = str5;
        this.i = str6;
        this.j = str.equals("https");
    }

    public final String a() {
        if (this.c.length() == 0) {
            return "";
        }
        int length = this.a.length() + 3;
        String str = this.i;
        return str.substring(m17.p0(str, ':', length, 4) + 1, m17.p0(str, '@', 0, 6));
    }

    public final String b() {
        int length = this.a.length() + 3;
        String str = this.i;
        int iP0 = m17.p0(str, '/', length, 4);
        return str.substring(iP0, rq7.f(str, iP0, str.length(), "?#"));
    }

    public final ArrayList c() {
        int length = this.a.length() + 3;
        String str = this.i;
        int iP0 = m17.p0(str, '/', length, 4);
        int iF = rq7.f(str, iP0, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (iP0 < iF) {
            int i = iP0 + 1;
            int iE = rq7.e(str, '/', i, iF);
            arrayList.add(str.substring(i, iE));
            iP0 = iE;
        }
        return arrayList;
    }

    public final String d() {
        if (this.g == null) {
            return null;
        }
        String str = this.i;
        int iP0 = m17.p0(str, '?', 0, 6) + 1;
        return str.substring(iP0, rq7.e(str, '#', iP0, str.length()));
    }

    public final String e() {
        if (this.b.length() == 0) {
            return "";
        }
        int length = this.a.length() + 3;
        String str = this.i;
        return str.substring(length, rq7.f(str, length, str.length(), ":@"));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof jv2) && ((jv2) obj).i.equals(this.i);
    }

    public final iv2 f() {
        int i;
        String strSubstring;
        iv2 iv2Var = new iv2(0);
        ArrayList arrayList = (ArrayList) iv2Var.c;
        String str = this.a;
        iv2Var.d = str;
        iv2Var.e = e();
        iv2Var.f = a();
        iv2Var.g = this.d;
        str.getClass();
        if (str.equals("http")) {
            i = 80;
        } else {
            i = str.equals("https") ? 443 : -1;
        }
        int i2 = this.e;
        iv2Var.b = i2 != i ? i2 : -1;
        arrayList.clear();
        arrayList.addAll(c());
        iv2Var.d(d());
        if (this.h == null) {
            strSubstring = null;
        } else {
            String str2 = this.i;
            strSubstring = str2.substring(m17.p0(str2, '#', 0, 6) + 1);
        }
        iv2Var.h = strSubstring;
        return iv2Var;
    }

    public final String g() {
        iv2 iv2Var;
        try {
            iv2Var = new iv2(0);
            iv2Var.g(this, "/...");
        } catch (IllegalArgumentException unused) {
            iv2Var = null;
        }
        iv2Var.getClass();
        iv2Var.e = wo4.i("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", 251);
        iv2Var.f = wo4.i("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", 251);
        return iv2Var.b().i;
    }

    public final jv2 h(String str) {
        iv2 iv2Var;
        str.getClass();
        try {
            iv2Var = new iv2(0);
            iv2Var.g(this, str);
        } catch (IllegalArgumentException unused) {
            iv2Var = null;
        }
        if (iv2Var != null) {
            return iv2Var.b();
        }
        return null;
    }

    public final int hashCode() {
        return this.i.hashCode();
    }

    public final URI i() {
        String strReplaceAll;
        iv2 iv2VarF = f();
        ArrayList arrayList = (ArrayList) iv2VarF.c;
        String str = (String) iv2VarF.g;
        if (str != null) {
            Pattern patternCompile = Pattern.compile("[\"<>^`{|}]");
            patternCompile.getClass();
            strReplaceAll = patternCompile.matcher(str).replaceAll("");
            strReplaceAll.getClass();
        } else {
            strReplaceAll = null;
        }
        iv2VarF.g = strReplaceAll;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            arrayList.set(i, wo4.i((String) arrayList.get(i), 0, 0, "[]", 227));
        }
        ArrayList arrayList2 = (ArrayList) iv2VarF.i;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                String str2 = (String) arrayList2.get(i2);
                arrayList2.set(i2, str2 != null ? wo4.i(str2, 0, 0, "\\^`{|}", 195) : null);
            }
        }
        String str3 = (String) iv2VarF.h;
        iv2VarF.h = str3 != null ? wo4.i(str3, 0, 0, " \"#<>\\^`{|}", 163) : null;
        String string = iv2VarF.toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e) {
            try {
                Pattern patternCompile2 = Pattern.compile("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]");
                patternCompile2.getClass();
                String strReplaceAll2 = patternCompile2.matcher(string).replaceAll("");
                strReplaceAll2.getClass();
                URI uriCreate = URI.create(strReplaceAll2);
                uriCreate.getClass();
                return uriCreate;
            } catch (Exception unused) {
                c82.o(e);
                return null;
            }
        }
    }

    public final String toString() {
        return this.i;
    }
}
