package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class pz4 extends i51 implements oz4 {
    public final nf2 C;
    public final String D;

    /* JADX WARN: Illegal instructions before constructor call */
    public pz4(nf4 nf4Var, nf2 nf2Var) {
        nf4Var.getClass();
        nf2Var.getClass();
        bd bdVar = pr2.y;
        of2 of2Var = nf2Var.a;
        super(nf4Var, bdVar, of2Var.c() ? of2.e : of2Var.f(), dt6.l);
        this.C = nf2Var;
        this.D = "package " + nf2Var + " of " + nf4Var;
    }

    @Override // defpackage.f51
    public final Object H(j51 j51Var, Object obj) {
        return j51Var.O(this, obj);
    }

    @Override // defpackage.i51, defpackage.h51
    public dt6 e() {
        return dt6.l;
    }

    @Override // defpackage.i51, defpackage.f51
    /* JADX INFO: renamed from: j1, reason: from bridge method before code generation */
    public final nf4 h() {
        f51 f51VarH = super.h();
        f51VarH.getClass();
        return (nf4) f51VarH;
    }

    @Override // defpackage.g51
    public String toString() {
        return this.D;
    }
}
