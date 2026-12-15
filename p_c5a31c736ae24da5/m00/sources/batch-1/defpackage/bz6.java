package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bz6 extends hf2 {
    public final /* synthetic */ zh6 b;
    public final /* synthetic */ eg0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bz6(eg0 eg0Var, zh6 zh6Var, zh6 zh6Var2) {
        super(zh6Var);
        this.c = eg0Var;
        this.b = zh6Var2;
    }

    @Override // defpackage.hf2, defpackage.zh6
    public final yh6 d(long j) {
        yh6 yh6VarD = this.b.d(j);
        bi6 bi6Var = yh6VarD.a;
        long j2 = bi6Var.a;
        long j3 = bi6Var.b;
        long j4 = this.c.y;
        bi6 bi6Var2 = new bi6(j2, j3 + j4);
        bi6 bi6Var3 = yh6VarD.b;
        return new yh6(bi6Var2, new bi6(bi6Var3.a, bi6Var3.b + j4));
    }
}
