package defpackage;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class cu2 extends au2 {
    public final jv2 A;
    public long B;
    public boolean C;
    public final /* synthetic */ fu2 D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cu2(fu2 fu2Var, jv2 jv2Var) {
        super(fu2Var);
        jv2Var.getClass();
        this.D = fu2Var;
        this.A = jv2Var;
        this.B = -1L;
        this.C = true;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean zT;
        if (this.y) {
            return;
        }
        if (this.C) {
            byte[] bArr = rq7.a;
            TimeUnit.MILLISECONDS.getClass();
            try {
                zT = rq7.t(this, 100);
            } catch (IOException unused) {
                zT = false;
            }
            if (!zT) {
                ((uv5) this.D.d).k();
                e();
            }
        }
        this.y = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00aa, code lost:
    
        if (r11.C == false) goto L31;
     */
    @Override // defpackage.au2, defpackage.at6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long read(v50 r12, long r13) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cu2.read(v50, long):long");
    }
}
