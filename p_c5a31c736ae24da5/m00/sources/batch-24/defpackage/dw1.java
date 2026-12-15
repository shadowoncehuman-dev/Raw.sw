package defpackage;

import java.io.IOException;
import java.net.ProtocolException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class dw1 extends jf2 {
    public boolean A;
    public boolean B;
    public boolean C;
    public final /* synthetic */ ew1 D;
    public final long y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dw1(ew1 ew1Var, at6 at6Var, long j) {
        super(at6Var);
        at6Var.getClass();
        this.D = ew1Var;
        this.y = j;
        this.A = true;
        if (j == 0) {
            e(null);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.C) {
            return;
        }
        this.C = true;
        try {
            super.close();
            e(null);
        } catch (IOException e) {
            throw e(e);
        }
    }

    public final IOException e(IOException iOException) {
        if (this.B) {
            return iOException;
        }
        this.B = true;
        ew1 ew1Var = this.D;
        if (iOException == null && this.A) {
            this.A = false;
            ((vu1) ew1Var.d).getClass();
        }
        return ew1Var.a(this.z, true, false, iOException);
    }

    @Override // defpackage.at6
    public final long read(v50 v50Var, long j) throws IOException {
        v50Var.getClass();
        if (this.C) {
            a66.m("closed");
            return 0L;
        }
        try {
            long j2 = ((jf2) this).x.read(v50Var, j);
            if (this.A) {
                this.A = false;
                ((vu1) this.D.d).getClass();
            }
            if (j2 == -1) {
                e(null);
                return -1L;
            }
            long j3 = this.z + j2;
            long j4 = this.y;
            if (j4 == -1 || j3 <= j4) {
                this.z = j3;
                if (j3 == j4) {
                    e(null);
                }
                return j2;
            }
            throw new ProtocolException("expected " + j4 + " bytes but received " + j3);
        } catch (IOException e) {
            throw e(e);
        }
    }
}
