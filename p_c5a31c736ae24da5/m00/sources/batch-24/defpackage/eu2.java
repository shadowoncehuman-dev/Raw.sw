package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class eu2 extends au2 {
    public boolean A;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.y) {
            return;
        }
        if (!this.A) {
            e();
        }
        this.y = true;
    }

    @Override // defpackage.au2, defpackage.at6
    public final long read(v50 v50Var, long j) throws IOException {
        v50Var.getClass();
        if (j < 0) {
            p70.q(dr0.g(j, "byteCount < 0: "));
            return 0L;
        }
        if (this.y) {
            a66.m("closed");
            return 0L;
        }
        if (this.A) {
            return -1L;
        }
        long j2 = super.read(v50Var, j);
        if (j2 != -1) {
            return j2;
        }
        this.A = true;
        e();
        return -1L;
    }
}
