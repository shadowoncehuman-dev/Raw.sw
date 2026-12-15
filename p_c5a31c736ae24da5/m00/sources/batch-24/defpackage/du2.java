package defpackage;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class du2 extends au2 {
    public long A;
    public final /* synthetic */ fu2 B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public du2(fu2 fu2Var, long j) {
        super(fu2Var);
        this.B = fu2Var;
        this.A = j;
        if (j == 0) {
            e();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean zT;
        if (this.y) {
            return;
        }
        if (this.A != 0) {
            byte[] bArr = rq7.a;
            TimeUnit.MILLISECONDS.getClass();
            try {
                zT = rq7.t(this, 100);
            } catch (IOException unused) {
                zT = false;
            }
            if (!zT) {
                ((uv5) this.B.d).k();
                e();
            }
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
        long j2 = this.A;
        if (j2 == 0) {
            return -1L;
        }
        long j3 = super.read(v50Var, Math.min(j2, j));
        if (j3 == -1) {
            ((uv5) this.B.d).k();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            e();
            throw protocolException;
        }
        long j4 = this.A - j3;
        this.A = j4;
        if (j4 == 0) {
            e();
        }
        return j3;
    }
}
