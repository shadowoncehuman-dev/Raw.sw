package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class tu2 implements at6 {
    public boolean B;
    public final /* synthetic */ vu2 C;
    public final long x;
    public boolean y;
    public final v50 z = new v50();
    public final v50 A = new v50();

    public tu2(vu2 vu2Var, long j, boolean z) {
        this.C = vu2Var;
        this.x = j;
        this.y = z;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        long j;
        vu2 vu2Var = this.C;
        synchronized (vu2Var) {
            this.B = true;
            v50 v50Var = this.A;
            j = v50Var.y;
            v50Var.e();
            vu2Var.notifyAll();
        }
        if (j > 0) {
            vu2 vu2Var2 = this.C;
            byte[] bArr = rq7.a;
            vu2Var2.b.w(j);
        }
        this.C.a();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x003c */
    /* JADX WARN: Code duplicated, block: B:33:0x0047 */
    /* JADX WARN: Code duplicated, block: B:38:0x0078 */
    /* JADX WARN: Code duplicated, block: B:49:0x009d */
    /* JADX WARN: Code duplicated, block: B:52:0x00a5 */
    /* JADX WARN: Code duplicated, block: B:53:0x00a6 */
    /* JADX WARN: Code duplicated, block: B:54:0x00a8 */
    /* JADX WARN: Code duplicated, block: B:55:0x00a9 */
    /* JADX WARN: Code duplicated, block: B:78:0x00ac */
    /* JADX WARN: Code duplicated, block: B:79:0x00a1 */
    public final long read(v50 v50Var, long j) throws Throwable {
        int i;
        Throwable th;
        v50 v50Var2;
        long j2;
        boolean z;
        long j3;
        long j4;
        long j5;
        v50Var.getClass();
        long j6 = 0;
        if (j < 0) {
            p70.q(dr0.g(j, "byteCount < 0: "));
            return 0L;
        }
        while (true) {
            vu2 vu2Var = this.C;
            synchronized (vu2Var) {
                vu2Var.k.i();
                try {
                    synchronized (vu2Var) {
                        i = vu2Var.m;
                    }
                    if (!z) {
                        if (j4 != -1) {
                            return j4;
                        }
                        if (th == null) {
                            return -1L;
                        }
                        throw th;
                    }
                    j6 = j3;
                } catch (Throwable th2) {
                    vu2Var.k.l();
                    throw th2;
                }
            }
            th = null;
            if (i != 0 && !this.y) {
                Throwable v07Var = vu2Var.n;
                if (v07Var == null) {
                    synchronized (vu2Var) {
                        int i2 = vu2Var.m;
                        if (i2 == 0) {
                            throw null;
                        }
                        v07Var = new v07(i2);
                    }
                }
                th = v07Var;
                if (!this.B) {
                    throw new IOException("stream closed");
                }
                v50Var2 = this.A;
                j2 = v50Var2.y;
                z = false;
                if (j2 > j6) {
                    j4 = v50Var2.read(v50Var, Math.min(j, j2));
                    long j7 = vu2Var.c + j4;
                    vu2Var.c = j7;
                    j3 = j6;
                    j5 = j7 - vu2Var.d;
                    if (th == null) {
                        vu2Var.b.J(vu2Var.a, j5);
                        vu2Var.d = vu2Var.c;
                    }
                } else {
                    j3 = j6;
                    if (!this.y) {
                        try {
                            vu2Var.wait();
                            z = true;
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    }
                    j4 = -1;
                }
                vu2Var.k.l();
                if (!z) {
                    if (j4 != -1) {
                        return j4;
                    }
                    if (th == null) {
                        return -1L;
                    }
                    throw th;
                }
                j6 = j3;
            } else {
                if (!this.B) {
                    throw new IOException("stream closed");
                }
                v50Var2 = this.A;
                j2 = v50Var2.y;
                z = false;
                if (j2 > j6) {
                    j4 = v50Var2.read(v50Var, Math.min(j, j2));
                    long j8 = vu2Var.c + j4;
                    vu2Var.c = j8;
                    j3 = j6;
                    j5 = j8 - vu2Var.d;
                    if (th == null && j5 >= vu2Var.b.M.a() / 2) {
                        vu2Var.b.J(vu2Var.a, j5);
                        vu2Var.d = vu2Var.c;
                    }
                } else {
                    j3 = j6;
                    if (!this.y && th == null) {
                        try {
                            vu2Var.wait();
                            z = true;
                        } catch (InterruptedException unused2) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    }
                    j4 = -1;
                }
                vu2Var.k.l();
                if (!z) {
                    if (j4 != -1) {
                        return j4;
                    }
                    if (th == null) {
                        return -1L;
                    }
                    throw th;
                }
                j6 = j3;
            }
            throw th;
        }
    }

    public final nb7 timeout() {
        return this.C.k;
    }
}
