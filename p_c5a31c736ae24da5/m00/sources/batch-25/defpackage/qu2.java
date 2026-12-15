package defpackage;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class qu2 implements at6 {
    public int A;
    public int B;
    public int C;
    public final q60 x;
    public int y;
    public int z;

    public qu2(q60 q60Var) {
        q60Var.getClass();
        this.x = q60Var;
    }

    public final long read(v50 v50Var, long j) throws IOException {
        int i;
        int i2;
        v50Var.getClass();
        do {
            int i3 = this.B;
            q60 q60Var = this.x;
            if (i3 == 0) {
                q60Var.skip(this.C);
                this.C = 0;
                if ((this.z & 4) == 0) {
                    i = this.A;
                    int iS = rq7.s(q60Var);
                    this.B = iS;
                    this.y = iS;
                    int i4 = q60Var.readByte() & 255;
                    this.z = q60Var.readByte() & 255;
                    Logger logger = ru2.A;
                    if (logger.isLoggable(Level.FINE)) {
                        x80 x80Var = gu2.a;
                        logger.fine(gu2.a(true, this.A, this.y, i4, this.z));
                    }
                    i2 = q60Var.readInt() & Integer.MAX_VALUE;
                    this.A = i2;
                    if (i4 != 9) {
                        throw new IOException(i4 + " != TYPE_CONTINUATION");
                    }
                }
            } else {
                long j2 = q60Var.read(v50Var, Math.min(j, i3));
                if (j2 != -1) {
                    this.B -= (int) j2;
                    return j2;
                }
            }
            return -1L;
        } while (i2 == i);
        c82.l("TYPE_CONTINUATION streamId changed");
        return 0L;
    }

    public final nb7 timeout() {
        return this.x.timeout();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
