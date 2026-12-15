package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class gq3 extends vn3 {
    public final gw3 A;
    public final iw3 y;
    public final pj2 z;

    public gq3(iw3 iw3Var, pj2 pj2Var) {
        iw3Var.getClass();
        this.y = iw3Var;
        this.z = pj2Var;
        this.A = new gw3(iw3Var, pj2Var);
    }

    @Override // defpackage.vn3
    public final ja4 I() {
        return h0().I();
    }

    @Override // defpackage.vn3
    public final zg7 J() {
        return h0().J();
    }

    @Override // defpackage.vn3
    public final eh7 L() {
        return h0().L();
    }

    @Override // defpackage.vn3
    public final boolean N() {
        return h0().N();
    }

    @Override // defpackage.vn3
    /* JADX INFO: renamed from: S */
    public final vn3 i0(bo3 bo3Var) {
        bo3Var.getClass();
        return new gq3(this.y, new t4(bo3Var, this, 20, false));
    }

    @Override // defpackage.vn3
    public final ln7 d0() {
        vn3 vn3VarH0 = h0();
        while (vn3VarH0 instanceof gq3) {
            vn3VarH0 = ((gq3) vn3VarH0).h0();
        }
        vn3VarH0.getClass();
        return (ln7) vn3VarH0;
    }

    public final vn3 h0() {
        return (vn3) this.A.invoke();
    }

    public final String toString() {
        gw3 gw3Var = this.A;
        return (gw3Var.z == hw3.x || gw3Var.z == hw3.y) ? "<Not computed yet>" : h0().toString();
    }

    @Override // defpackage.vn3
    public final List z() {
        return h0().z();
    }
}
