package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class uh0 {
    public final nf2 a;
    public final nf2 b;
    public final boolean c;

    public uh0(nf2 nf2Var, nf2 nf2Var2, boolean z) {
        nf2Var.getClass();
        nf2Var2.getClass();
        this.a = nf2Var;
        this.b = nf2Var2;
        this.c = z;
        nf2Var2.a.c();
    }

    public static final String c(nf2 nf2Var) {
        String str = nf2Var.a.a;
        return m17.k0(str, '/') ? d37.i('`', "`", str) : str;
    }

    public final nf2 a() {
        nf2 nf2Var = this.a;
        boolean zC = nf2Var.a.c();
        nf2 nf2Var2 = this.b;
        if (zC) {
            return nf2Var2;
        }
        return new nf2(nf2Var.a.a + '.' + nf2Var2.a.a);
    }

    public final String b() {
        nf2 nf2Var = this.a;
        boolean zC = nf2Var.a.c();
        nf2 nf2Var2 = this.b;
        if (zC) {
            return c(nf2Var2);
        }
        return u17.e0(nf2Var.a.a, '.', '/') + "/" + c(nf2Var2);
    }

    public final uh0 d(vi4 vi4Var) {
        vi4Var.getClass();
        return new uh0(this.a, this.b.a(vi4Var), this.c);
    }

    public final uh0 e() {
        nf2 nf2VarB = this.b.b();
        if (nf2VarB.a.c()) {
            return null;
        }
        return new uh0(this.a, nf2VarB, this.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uh0)) {
            return false;
        }
        uh0 uh0Var = (uh0) obj;
        return t73.d(this.a, uh0Var.a) && t73.d(this.b, uh0Var.b) && this.c == uh0Var.c;
    }

    public final vi4 f() {
        return this.b.a.f();
    }

    public final boolean g() {
        return !this.b.b().a.c();
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        boolean zC = this.a.a.c();
        String strB = b();
        return zC ? "/".concat(strB) : strB;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public uh0(nf2 nf2Var, vi4 vi4Var) {
        this(nf2Var, oc8.E(vi4Var), false);
        nf2Var.getClass();
        vi4Var.getClass();
        nf2 nf2Var2 = nf2.c;
    }
}
