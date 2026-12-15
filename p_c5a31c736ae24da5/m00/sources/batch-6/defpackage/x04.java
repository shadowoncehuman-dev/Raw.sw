package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x04 implements qc4 {
    public qc4[] a;

    public final wl5 a(Class cls) {
        for (qc4 qc4Var : this.a) {
            if (qc4Var.b(cls)) {
                return qc4Var.a(cls);
            }
        }
        c82.r("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    public final boolean b(Class cls) {
        for (qc4 qc4Var : this.a) {
            if (qc4Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
