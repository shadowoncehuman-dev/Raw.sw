package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o70 implements pd7 {
    public final int a;
    public final ue2 b;
    public final ii1 c = new ii1();
    public final p70 d;
    public ue2 e;
    public pd7 f;
    public long g;

    public o70(int i, int i2, ue2 ue2Var, p70 p70Var) {
        this.a = i2;
        this.b = ue2Var;
        this.d = p70Var;
    }

    public final void a(long j, int i, int i2, int i3, od7 od7Var) {
        long j2 = this.g;
        if (j2 != -9223372036854775807L && j >= j2) {
            this.f = this.c;
        }
        pd7 pd7Var = this.f;
        String str = sq7.a;
        pd7Var.a(j, i, i2, i3, od7Var);
    }

    public final void b(y05 y05Var, int i, int i2) {
        pd7 pd7Var = this.f;
        String str = sq7.a;
        pd7Var.e(i, y05Var);
    }

    public final int c(o21 o21Var, int i, boolean z) {
        pd7 pd7Var = this.f;
        String str = sq7.a;
        return pd7Var.f(o21Var, i, z);
    }

    public final void g(ue2 ue2Var) {
        this.d.getClass();
        ue2 ue2Var2 = this.b;
        if (ue2Var2 != null) {
            ue2Var = ue2Var.d(ue2Var2);
        }
        this.e = ue2Var;
        pd7 pd7Var = this.f;
        String str = sq7.a;
        pd7Var.g(ue2Var);
    }
}
