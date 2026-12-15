package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f0 extends l0 {
    public final p01 x;

    public f0(p01 p01Var) {
        this.x = p01Var;
    }

    @Override // defpackage.l0
    public final boolean g(l0 l0Var) {
        if (l0Var instanceof f0) {
            return this.x.g(((f0) l0Var).x);
        }
        return false;
    }

    @Override // defpackage.l0
    public final void h(no2 no2Var, boolean z) throws IOException {
        no2Var.m0(7, z);
        no2Var.j0(25, false, this.x.x);
    }

    @Override // defpackage.l0
    public final int hashCode() {
        return ~bj2.j(this.x.x);
    }

    @Override // defpackage.l0
    public final boolean i() {
        return false;
    }

    @Override // defpackage.l0
    public final int j(boolean z) {
        return this.x.j(z);
    }

    @Override // defpackage.l0
    public final l0 m() {
        return this;
    }

    @Override // defpackage.l0
    public final l0 n() {
        return this;
    }
}
