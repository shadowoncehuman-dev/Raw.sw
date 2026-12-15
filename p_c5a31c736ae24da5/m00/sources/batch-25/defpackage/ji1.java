package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ji1 extends hi7 {
    public final hi7 b;
    public final hi7 c;

    public ji1(hi7 hi7Var, hi7 hi7Var2) {
        this.b = hi7Var;
        this.c = hi7Var2;
    }

    public final boolean a() {
        return this.b.a() || this.c.a();
    }

    public final boolean b() {
        return this.b.b() || this.c.b();
    }

    public final cd c(cd cdVar) {
        cdVar.getClass();
        return this.c.c(this.b.c(cdVar));
    }

    public final ei7 d(vn3 vn3Var) {
        ei7 ei7VarD = this.b.d(vn3Var);
        return ei7VarD == null ? this.c.d(vn3Var) : ei7VarD;
    }

    public final vn3 f(vn3 vn3Var, fs7 fs7Var) {
        vn3Var.getClass();
        fs7Var.getClass();
        return this.c.f(this.b.f(vn3Var, fs7Var), fs7Var);
    }
}
