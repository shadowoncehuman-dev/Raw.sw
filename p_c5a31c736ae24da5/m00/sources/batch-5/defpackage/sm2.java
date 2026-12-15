package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sm2 implements vz6 {
    public final t77 a;

    public sm2(t77 t77Var) {
        this.a = t77Var;
    }

    @Override // defpackage.vz6
    public final boolean a(Exception exc) {
        return false;
    }

    @Override // defpackage.vz6
    public final boolean b(ju juVar) {
        int i = juVar.b;
        if (i != 3 && i != 4 && i != 5) {
            return false;
        }
        this.a.d(juVar.a);
        return true;
    }
}
