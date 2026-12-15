package defpackage;

import java.io.IOException;
import java.net.ProtocolException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class cw1 extends if2 {
    public boolean A;
    public final /* synthetic */ ew1 B;
    public final long x;
    public boolean y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cw1(ew1 ew1Var, yq6 yq6Var, long j) {
        super(yq6Var);
        yq6Var.getClass();
        this.B = ew1Var;
        this.x = j;
    }

    @Override // defpackage.if2, defpackage.yq6, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.A) {
            return;
        }
        this.A = true;
        long j = this.x;
        if (j != -1 && this.z != j) {
            throw new ProtocolException("unexpected end of stream");
        }
        try {
            super.close();
            e(null);
        } catch (IOException e) {
            throw e(e);
        }
    }

    public final IOException e(IOException iOException) {
        if (this.y) {
            return iOException;
        }
        this.y = true;
        return this.B.a(this.z, false, true, iOException);
    }

    @Override // defpackage.if2, defpackage.yq6, java.io.Flushable
    public final void flush() throws IOException {
        try {
            super.flush();
        } catch (IOException e) {
            throw e(e);
        }
    }

    @Override // defpackage.if2, defpackage.yq6
    public final void write(v50 v50Var, long j) throws IOException {
        v50Var.getClass();
        if (this.A) {
            a66.m("closed");
            return;
        }
        long j2 = this.x;
        if (j2 != -1 && this.z + j > j2) {
            StringBuilder sbL = bv0.l(j2, "expected ", " bytes but received ");
            sbL.append(this.z + j);
            throw new ProtocolException(sbL.toString());
        }
        try {
            super.write(v50Var, j);
            this.z += j;
        } catch (IOException e) {
            throw e(e);
        }
    }
}
