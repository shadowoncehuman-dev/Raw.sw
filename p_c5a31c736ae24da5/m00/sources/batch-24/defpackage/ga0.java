package defpackage;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ga0 implements at6 {
    public final /* synthetic */ lv5 A;
    public boolean x;
    public final /* synthetic */ q60 y;
    public final /* synthetic */ hb z;

    public ga0(q60 q60Var, hb hbVar, lv5 lv5Var) {
        this.y = q60Var;
        this.z = hbVar;
        this.A = lv5Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        boolean zT;
        if (!this.x) {
            byte[] bArr = rq7.a;
            TimeUnit.MILLISECONDS.getClass();
            try {
                zT = rq7.t(this, 100);
            } catch (IOException unused) {
                zT = false;
            }
            if (!zT) {
                this.x = true;
                this.z.m();
            }
        }
        this.y.close();
    }

    @Override // defpackage.at6
    public final long read(v50 v50Var, long j) throws IOException {
        v50Var.getClass();
        try {
            long j2 = this.y.read(v50Var, j);
            lv5 lv5Var = this.A;
            if (j2 != -1) {
                v50Var.q(lv5Var.y, v50Var.y - j2, j2);
                lv5Var.L();
                return j2;
            }
            if (!this.x) {
                this.x = true;
                lv5Var.close();
            }
            return -1L;
        } catch (IOException e) {
            if (this.x) {
                throw e;
            }
            this.x = true;
            this.z.m();
            throw e;
        }
    }

    @Override // defpackage.at6
    public final nb7 timeout() {
        return this.y.timeout();
    }
}
