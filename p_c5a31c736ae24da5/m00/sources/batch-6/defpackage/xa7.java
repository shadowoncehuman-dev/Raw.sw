package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xa7 implements tc6 {
    public final tc6 x;
    public final long y;

    public xa7(tc6 tc6Var, long j) {
        this.x = tc6Var;
        this.y = j;
    }

    public final void b() {
        this.x.b();
    }

    public final boolean h() {
        return this.x.h();
    }

    public final int l(long j) {
        return this.x.l(j - this.y);
    }

    public final int o(d68 d68Var, i61 i61Var, int i) {
        int iO = this.x.o(d68Var, i61Var, i);
        if (iO == -4) {
            i61Var.D += this.y;
        }
        return iO;
    }
}
