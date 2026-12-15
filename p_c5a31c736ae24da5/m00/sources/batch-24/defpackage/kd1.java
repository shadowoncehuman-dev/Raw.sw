package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class kd1 extends jd1 {
    public final bq6 y;

    public kd1(bq6 bq6Var) {
        this.y = bq6Var;
    }

    @Override // defpackage.bq6
    /* JADX INFO: renamed from: o0 */
    public final bq6 h0(boolean z) {
        return z == N() ? this : this.y.h0(z).k0(J());
    }

    @Override // defpackage.bq6
    /* JADX INFO: renamed from: q0 */
    public final bq6 k0(zg7 zg7Var) {
        zg7Var.getClass();
        return zg7Var != J() ? new eq6(this, zg7Var) : this;
    }

    @Override // defpackage.jd1
    public final bq6 r0() {
        return this.y;
    }
}
