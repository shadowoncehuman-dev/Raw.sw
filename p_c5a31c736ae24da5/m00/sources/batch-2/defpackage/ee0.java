package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ee0 extends j61 implements l27 {
    public l27 B;
    public long C;
    public final /* synthetic */ int D = 0;
    public Object E;

    public ee0(ld1 ld1Var) {
        this.E = ld1Var;
    }

    public final int d(long j) {
        l27 l27Var = this.B;
        l27Var.getClass();
        return l27Var.d(j - this.C);
    }

    public final long e(int i) {
        l27 l27Var = this.B;
        l27Var.getClass();
        return l27Var.e(i) + this.C;
    }

    public final List h(long j) {
        l27 l27Var = this.B;
        l27Var.getClass();
        return l27Var.h(j - this.C);
    }

    public final int j() {
        l27 l27Var = this.B;
        l27Var.getClass();
        return l27Var.j();
    }

    @Override // defpackage.j61
    public final void x() {
        this.y = 0;
        this.z = 0L;
        this.A = false;
        this.B = null;
    }

    @Override // defpackage.j61
    public final void y() {
        switch (this.D) {
            case 0:
                fe0 fe0Var = (fe0) ((js) this.E).y;
                x();
                fe0Var.b.add(this);
                break;
            default:
                ((ld1) this.E).n(this);
                break;
        }
    }

    public /* synthetic */ ee0() {
    }
}
