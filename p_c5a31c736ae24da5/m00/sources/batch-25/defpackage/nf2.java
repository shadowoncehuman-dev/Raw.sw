package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class nf2 {
    public static final nf2 c = new nf2("");
    public final of2 a;
    public transient nf2 b;

    public nf2(String str) {
        str.getClass();
        this.a = new of2(this, str);
    }

    public final nf2 a(vi4 vi4Var) {
        vi4Var.getClass();
        return new nf2(this.a.a(vi4Var), this);
    }

    public final nf2 b() {
        nf2 nf2Var = this.b;
        if (nf2Var != null) {
            return nf2Var;
        }
        of2 of2Var = this.a;
        if (of2Var.c()) {
            a66.m("root");
            return null;
        }
        of2 of2Var2 = of2Var.c;
        if (of2Var2 == null) {
            if (of2Var.c()) {
                a66.m("root");
                return null;
            }
            of2Var.b();
            of2Var2 = of2Var.c;
            of2Var2.getClass();
        }
        nf2 nf2Var2 = new nf2(of2Var2);
        this.b = nf2Var2;
        return nf2Var2;
    }

    public final boolean c(vi4 vi4Var) {
        vi4Var.getClass();
        of2 of2Var = this.a;
        of2Var.getClass();
        String str = of2Var.a;
        if (!of2Var.c()) {
            int iP0 = m17.p0(str, '.', 0, 6);
            if (iP0 == -1) {
                iP0 = str.length();
            }
            int i = iP0;
            String strB = vi4Var.b();
            strB.getClass();
            if (i == strB.length() && u17.c0(0, 0, i, of2Var.a, strB, false)) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof nf2) {
            return t73.d(this.a, ((nf2) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }

    public nf2(of2 of2Var) {
        this.a = of2Var;
    }

    public nf2(of2 of2Var, nf2 nf2Var) {
        this.a = of2Var;
        this.b = nf2Var;
    }
}
