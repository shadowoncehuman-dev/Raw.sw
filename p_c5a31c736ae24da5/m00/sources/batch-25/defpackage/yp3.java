package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class yp3 extends g51 {
    public static final /* synthetic */ wj3[] F;
    public final of4 A;
    public final nf2 B;
    public final gw3 C;
    public final gw3 D;
    public final zp3 E;

    static {
        vd5 vd5Var = new vd5(yp3.class, "fragments", "getFragments()Ljava/util/List;", 0);
        jz5 jz5Var = iz5.a;
        F = new wj3[]{jz5Var.f(vd5Var), dr0.d(yp3.class, "empty", "getEmpty()Z", 0, jz5Var)};
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public yp3(of4 of4Var, nf2 nf2Var, iw3 iw3Var) {
        nf2Var.getClass();
        iw3Var.getClass();
        bd bdVar = pr2.y;
        of2 of2Var = nf2Var.a;
        super(bdVar, of2Var.c() ? of2.e : of2Var.f());
        this.A = of4Var;
        this.B = nf2Var;
        this.C = new gw3(iw3Var, new xp3(this, 0));
        this.D = new gw3(iw3Var, new xp3(this, 1));
        this.E = new zp3(iw3Var, new xp3(this, 2));
    }

    public final Object H(j51 j51Var, Object obj) {
        return j51Var.s(this, obj);
    }

    public final boolean equals(Object obj) {
        yp3 yp3Var = obj instanceof yp3 ? (yp3) obj : null;
        return yp3Var != null && t73.d(this.B, yp3Var.B) && t73.d(this.A, yp3Var.A);
    }

    public final f51 h() {
        nf2 nf2Var = this.B;
        if (nf2Var.a.c()) {
            return null;
        }
        return this.A.e0(nf2Var.b());
    }

    public final int hashCode() {
        return this.B.hashCode() + (this.A.hashCode() * 31);
    }
}
