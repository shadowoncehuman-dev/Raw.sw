package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rm2 implements vz6 {
    public final br7 a;
    public final t77 b;

    public rm2(br7 br7Var, t77 t77Var) {
        this.a = br7Var;
        this.b = t77Var;
    }

    @Override // defpackage.vz6
    public final boolean a(Exception exc) {
        this.b.c(exc);
        return true;
    }

    @Override // defpackage.vz6
    public final boolean b(ju juVar) {
        if (juVar.b == 4 && !this.a.a(juVar)) {
            String str = juVar.c;
            if (str != null) {
                this.b.b(new bu(juVar.e, str, juVar.f));
                return true;
            }
            of7.p("Null token");
        }
        return false;
    }
}
