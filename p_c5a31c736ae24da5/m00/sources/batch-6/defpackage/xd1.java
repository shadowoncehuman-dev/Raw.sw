package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xd1 {
    public final nh5 a;
    public final int b;
    public final int c;

    public xd1(nh5 nh5Var, int i, int i2) {
        this.a = nh5Var;
        this.b = i;
        this.c = i2;
    }

    public static xd1 a(Class cls) {
        return new xd1(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xd1)) {
            return false;
        }
        xd1 xd1Var = (xd1) obj;
        return this.a.equals(xd1Var.a) && this.b == xd1Var.b && this.c == xd1Var.c;
    }

    public final int hashCode() {
        return this.c ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003);
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.a);
        sb.append(", type=");
        int i = this.b;
        if (i == 1) {
            str = "required";
        } else {
            str = i == 0 ? "optional" : "set";
        }
        sb.append(str);
        sb.append(", injection=");
        int i2 = this.c;
        if (i2 == 0) {
            str2 = "direct";
        } else if (i2 == 1) {
            str2 = "provider";
        } else {
            if (i2 != 2) {
                p70.g(pa3.g(i2, "Unsupported injection: "));
                return null;
            }
            str2 = "deferred";
        }
        return bv0.j(sb, str2, "}");
    }

    public xd1(int i, int i2, Class cls) {
        this(nh5.a(cls), i, i2);
    }
}
