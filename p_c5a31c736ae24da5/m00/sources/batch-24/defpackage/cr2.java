package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class cr2 {
    public static final x80 d;
    public static final x80 e;
    public static final x80 f;
    public static final x80 g;
    public static final x80 h;
    public static final x80 i;
    public final x80 a;
    public final x80 b;
    public final int c;

    static {
        x80 x80Var = x80.A;
        d = pr2.j(":");
        e = pr2.j(":status");
        f = pr2.j(":method");
        g = pr2.j(":path");
        h = pr2.j(":scheme");
        i = pr2.j(":authority");
    }

    public cr2(x80 x80Var, x80 x80Var2) {
        x80Var.getClass();
        x80Var2.getClass();
        this.a = x80Var;
        this.b = x80Var2;
        this.c = x80Var2.c() + x80Var.c() + 32;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cr2)) {
            return false;
        }
        cr2 cr2Var = (cr2) obj;
        return t73.d(this.a, cr2Var.a) && t73.d(this.b, cr2Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return this.a.k() + ": " + this.b.k();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public cr2(String str, String str2) {
        this(pr2.j(str), pr2.j(str2));
        str.getClass();
        str2.getClass();
        x80 x80Var = x80.A;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public cr2(String str, x80 x80Var) {
        this(x80Var, pr2.j(str));
        x80Var.getClass();
        str.getClass();
        x80 x80Var2 = x80.A;
    }
}
