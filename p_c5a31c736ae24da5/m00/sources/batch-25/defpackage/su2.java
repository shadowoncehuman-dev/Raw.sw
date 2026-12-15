package defpackage;

import java.io.InterruptedIOException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class su2 implements yq6 {
    public final /* synthetic */ vu2 A;
    public final boolean x;
    public final v50 y = new v50();
    public boolean z;

    public su2(vu2 vu2Var, boolean z) {
        this.A = vu2Var;
        this.x = z;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean z;
        vu2 vu2Var = this.A;
        byte[] bArr = rq7.a;
        synchronized (vu2Var) {
            if (this.z) {
                return;
            }
            synchronized (vu2Var) {
                z = vu2Var.m == 0;
            }
            vu2 vu2Var2 = this.A;
            if (!vu2Var2.j.x) {
                if (this.y.y > 0) {
                    while (this.y.y > 0) {
                        e(true);
                    }
                } else if (z) {
                    vu2Var2.b.B(vu2Var2.a, true, null, 0L);
                }
            }
            synchronized (this.A) {
                this.z = true;
            }
            this.A.b.flush();
            this.A.a();
        }
    }

    public final void e(boolean z) {
        long jMin;
        boolean z2;
        vu2 vu2Var = this.A;
        synchronized (vu2Var) {
            vu2Var.l.i();
            while (vu2Var.e >= vu2Var.f && !this.x && !this.z) {
                try {
                    synchronized (vu2Var) {
                        int i = vu2Var.m;
                        if (i != 0) {
                            break;
                        }
                        try {
                            vu2Var.wait();
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    }
                } catch (Throwable th) {
                    vu2Var.l.l();
                    throw th;
                }
            }
            vu2Var.l.l();
            vu2Var.b();
            jMin = Math.min(vu2Var.f - vu2Var.e, this.y.y);
            vu2Var.e += jMin;
            z2 = z && jMin == this.y.y;
        }
        this.A.l.i();
        try {
            vu2 vu2Var2 = this.A;
            vu2Var2.b.B(vu2Var2.a, z2, this.y, jMin);
        } finally {
            this.A.l.l();
        }
    }

    @Override // java.io.Flushable
    public final void flush() {
        vu2 vu2Var = this.A;
        byte[] bArr = rq7.a;
        synchronized (vu2Var) {
            vu2Var.b();
        }
        while (this.y.y > 0) {
            e(false);
            this.A.b.flush();
        }
    }

    public final nb7 timeout() {
        return this.A.l;
    }

    public final void write(v50 v50Var, long j) {
        v50Var.getClass();
        byte[] bArr = rq7.a;
        v50 v50Var2 = this.y;
        v50Var2.write(v50Var, j);
        while (v50Var2.y >= 16384) {
            e(false);
        }
    }
}
