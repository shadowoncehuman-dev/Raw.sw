package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e56 extends ac3 {
    public final ec3 E;

    public e56(ec3 ec3Var) {
        this.E = ec3Var;
    }

    @Override // defpackage.ac3
    public final boolean r() {
        return false;
    }

    @Override // defpackage.ac3
    public final void s(Throwable th) {
        Object objF = q().F();
        boolean z = objF instanceof fn0;
        ec3 ec3Var = this.E;
        if (z) {
            ec3Var.resumeWith(tn2.f(((fn0) objF).a));
        } else {
            ec3Var.resumeWith(to.G(objF));
        }
    }
}
