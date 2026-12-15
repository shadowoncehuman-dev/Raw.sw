package defpackage;

import java.net.SocketTimeoutException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class uu2 extends wm {
    public final /* synthetic */ vu2 n;

    public uu2(vu2 vu2Var) {
        this.n = vu2Var;
    }

    public final void k() {
        this.n.e(9);
        ou2 ou2Var = this.n.b;
        synchronized (ou2Var) {
            long j = ou2Var.K;
            long j2 = ou2Var.J;
            if (j < j2) {
                return;
            }
            ou2Var.J = j2 + 1;
            ou2Var.L = System.nanoTime() + 1000000000;
            ou2Var.E.c(new dj1(bv0.j(new StringBuilder(), ou2Var.z, " ping"), ou2Var, 1), 0L);
        }
    }

    public final void l() {
        if (j()) {
            throw new SocketTimeoutException("timeout");
        }
    }
}
