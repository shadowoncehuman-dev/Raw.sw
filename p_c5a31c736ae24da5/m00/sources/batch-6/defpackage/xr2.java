package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xr2 implements a12 {
    public final a12 a;
    public final boolean b;

    public xr2(int i) {
        boolean z = (i & 1) != 0;
        this.b = z;
        if (z) {
            this.a = new oq6(-1, -1, "image/heif");
        } else {
            this.a = new wr2();
        }
    }

    public final void a() {
        this.a.a();
    }

    public final int b(b12 b12Var, ka2 ka2Var) {
        return this.a.b(b12Var, ka2Var);
    }

    public final boolean c(b12 b12Var) {
        return this.b ? t73.I((q81) b12Var, false) : this.a.c(b12Var);
    }

    public final void d(long j, long j2) {
        this.a.d(j, j2);
    }

    public final void f(c12 c12Var) {
        this.a.f(c12Var);
    }
}
