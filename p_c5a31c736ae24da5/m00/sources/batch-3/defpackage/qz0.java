package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class qz0 implements h77 {
    public final int x;
    public final int y;
    public h26 z;

    public qz0(int i, int i2) {
        if (!hl0.R(i, i2)) {
            p70.s(bv0.f("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: ", i, i2, " and height: "));
            throw null;
        }
        this.x = i;
        this.y = i2;
    }

    @Override // defpackage.h77
    public final h26 c() {
        return this.z;
    }

    @Override // defpackage.h77
    public final void f(nq6 nq6Var) {
        nq6Var.g(this.x, this.y);
    }

    @Override // defpackage.h77
    public final void g(h26 h26Var) {
        this.z = h26Var;
    }

    public final void a() {
    }

    public final void b() {
    }

    @Override // defpackage.h77
    public void j() {
    }

    public final void l() {
    }

    @Override // defpackage.h77
    public final void e(nq6 nq6Var) {
    }
}
