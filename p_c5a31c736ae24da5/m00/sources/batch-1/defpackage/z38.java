package defpackage;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class z38 extends y38 {
    public n53 s;
    public n53 t;
    public n53 u;

    public z38(h48 h48Var, WindowInsets windowInsets) {
        super(h48Var, windowInsets);
        this.s = null;
        this.t = null;
        this.u = null;
    }

    @Override // defpackage.e48
    public n53 j() {
        if (this.t == null) {
            this.t = n53.d(vy7.i(this.c));
        }
        return this.t;
    }

    @Override // defpackage.e48
    public n53 l() {
        if (this.s == null) {
            this.s = n53.d(vy7.l(this.c));
        }
        return this.s;
    }

    @Override // defpackage.e48
    public n53 n() {
        if (this.u == null) {
            this.u = n53.d(vy7.a(this.c));
        }
        return this.u;
    }

    @Override // defpackage.w38, defpackage.e48
    public h48 q(int i, int i2, int i3, int i4) {
        return h48.g(null, vy7.d(this.c, i, i2, i3, i4));
    }

    @Override // defpackage.x38, defpackage.e48
    public void x(n53 n53Var) {
    }
}
