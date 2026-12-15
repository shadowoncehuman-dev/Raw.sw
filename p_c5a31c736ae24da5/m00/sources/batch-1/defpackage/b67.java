package defpackage;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b67 {
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final String e;
    public final int f;
    public final int g;

    public b67(int i, int i2, String str, String str2, String str3, boolean z) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
        this.e = str3;
        this.f = i2;
        String upperCase = str2.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        this.g = m17.j0(upperCase, "INT", false) ? 3 : (m17.j0(upperCase, "CHAR", false) || m17.j0(upperCase, "CLOB", false) || m17.j0(upperCase, "TEXT", false)) ? 2 : m17.j0(upperCase, "BLOB", false) ? 5 : (m17.j0(upperCase, "REAL", false) || m17.j0(upperCase, "FLOA", false) || m17.j0(upperCase, "DOUB", false)) ? 4 : 1;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof b67) {
                boolean z = this.d > 0;
                b67 b67Var = (b67) obj;
                int i = b67Var.f;
                if (z == (b67Var.d > 0) && t73.d(this.a, b67Var.a) && this.c == b67Var.c) {
                    String str = b67Var.e;
                    int i2 = this.f;
                    String str2 = this.e;
                    if ((i2 != 1 || i != 2 || str2 == null || ml6.j(str2, str)) && ((i2 != 2 || i != 1 || str == null || ml6.j(str, str2)) && ((i2 == 0 || i2 != i || (str2 == null ? str == null : ml6.j(str2, str))) && this.g == b67Var.g))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (((((this.a.hashCode() * 31) + this.g) * 31) + (this.c ? 1231 : 1237)) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n            |Column {\n            |   name = '");
        sb.append(this.a);
        sb.append("',\n            |   type = '");
        sb.append(this.b);
        sb.append("',\n            |   affinity = '");
        sb.append(this.g);
        sb.append("',\n            |   notNull = '");
        sb.append(this.c);
        sb.append("',\n            |   primaryKeyPosition = '");
        sb.append(this.d);
        sb.append("',\n            |   defaultValue = '");
        String str = this.e;
        if (str == null) {
            str = "undefined";
        }
        sb.append(str);
        sb.append("'\n            |}\n        ");
        return n17.S(n17.U(sb.toString()));
    }
}
