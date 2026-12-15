package defpackage;

import android.net.Uri;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class u54 {
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public static final String n;
    public static final String o;
    public static final String p;
    public final Uri a;
    public final String b;
    public final r54 c;
    public final n54 d;
    public final List e;
    public final String f;
    public final e33 g;
    public final long h;

    static {
        String str = sq7.a;
        i = Integer.toString(0, 36);
        j = Integer.toString(1, 36);
        k = Integer.toString(2, 36);
        l = Integer.toString(3, 36);
        m = Integer.toString(4, 36);
        n = Integer.toString(5, 36);
        o = Integer.toString(6, 36);
        p = Integer.toString(7, 36);
    }

    public u54(Uri uri, String str, r54 r54Var, n54 n54Var, List list, String str2, e33 e33Var, long j2) {
        this.a = uri;
        this.b = je4.p(str);
        this.c = r54Var;
        this.d = n54Var;
        this.e = list;
        this.f = str2;
        this.g = e33Var;
        b33 b33VarJ = e33.j();
        for (int i2 = 0; i2 < e33Var.size(); i2++) {
            x54 x54Var = (x54) e33Var.get(i2);
            jn0 jn0Var = new jn0();
            jn0Var.d = x54Var.a;
            jn0Var.a = x54Var.b;
            jn0Var.e = x54Var.c;
            jn0Var.b = x54Var.d;
            jn0Var.c = x54Var.e;
            jn0Var.f = x54Var.f;
            jn0Var.g = x54Var.g;
            b33VarJ.c(new w54(jn0Var));
        }
        b33VarJ.g();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u54)) {
            return false;
        }
        u54 u54Var = (u54) obj;
        return this.a.equals(u54Var.a) && Objects.equals(this.b, u54Var.b) && Objects.equals(this.c, u54Var.c) && Objects.equals(this.d, u54Var.d) && this.e.equals(u54Var.e) && Objects.equals(this.f, u54Var.f) && this.g.equals(u54Var.g) && this.h == u54Var.h;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        r54 r54Var = this.c;
        int iHashCode3 = (iHashCode2 + (r54Var == null ? 0 : r54Var.hashCode())) * 31;
        n54 n54Var = this.d;
        int iHashCode4 = (this.e.hashCode() + ((iHashCode3 + (n54Var == null ? 0 : n54Var.hashCode())) * 31)) * 31;
        String str2 = this.f;
        return (int) ((((long) ((this.g.hashCode() + ((iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31)) * 31)) * 31) + this.h);
    }
}
