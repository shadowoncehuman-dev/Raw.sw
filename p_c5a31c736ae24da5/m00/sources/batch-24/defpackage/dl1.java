package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class dl1 implements ek3 {
    public static final dl1 a = new dl1();
    public static final bb5 b = new bb5("kotlin.Double", ab5.u);

    @Override // defpackage.ek3
    public final void a(sr1 sr1Var, Object obj) {
        sr1Var.g(((Number) obj).doubleValue());
    }

    @Override // defpackage.ek3
    public final Object c(d61 d61Var) {
        return Double.valueOf(d61Var.C());
    }

    @Override // defpackage.ek3
    public final pj6 d() {
        return b;
    }
}
