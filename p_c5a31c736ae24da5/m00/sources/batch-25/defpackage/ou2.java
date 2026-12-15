package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ou2 implements Closeable {
    public static final ql6 W;
    public int A;
    public int B;
    public boolean C;
    public final e87 D;
    public final d87 E;
    public final d87 F;
    public final d87 G;
    public final wo4 H;
    public long I;
    public long J;
    public long K;
    public long L;
    public final ql6 M;
    public ql6 N;
    public long O;
    public long P;
    public long Q;
    public long R;
    public final Socket S;
    public final wu2 T;
    public final t4 U;
    public final LinkedHashSet V;
    public final iu2 x;
    public final LinkedHashMap y = new LinkedHashMap();
    public final String z;

    static {
        ql6 ql6Var = new ql6();
        ql6Var.b(7, 65535);
        ql6Var.b(5, 16384);
        W = ql6Var;
    }

    public ou2(sa6 sa6Var) {
        this.x = (iu2) sa6Var.D;
        String str = (String) sa6Var.A;
        if (str == null) {
            t73.J("connectionName");
            throw null;
        }
        this.z = str;
        this.B = 3;
        e87 e87Var = (e87) sa6Var.y;
        this.D = e87Var;
        this.E = e87Var.e();
        this.F = e87Var.e();
        this.G = e87Var.e();
        this.H = wo4.H;
        ql6 ql6Var = new ql6();
        ql6Var.b(7, 16777216);
        this.M = ql6Var;
        ql6 ql6Var2 = W;
        this.N = ql6Var2;
        this.R = ql6Var2.a();
        Socket socket = (Socket) sa6Var.z;
        if (socket == null) {
            t73.J("socket");
            throw null;
        }
        this.S = socket;
        lv5 lv5Var = (lv5) sa6Var.C;
        if (lv5Var == null) {
            t73.J("sink");
            throw null;
        }
        this.T = new wu2(lv5Var);
        mv5 mv5Var = (mv5) sa6Var.B;
        if (mv5Var == null) {
            t73.J("source");
            throw null;
        }
        this.U = new t4(this, 9, new ru2(mv5Var));
        this.V = new LinkedHashSet();
    }

    public final void B(int i, boolean z, v50 v50Var, long j) {
        long j2;
        long j3;
        int iMin;
        long j4;
        if (j == 0) {
            this.T.i(z, i, v50Var, 0);
            return;
        }
        while (j > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        try {
                            j2 = this.Q;
                            j3 = this.R;
                            if (j2 >= j3) {
                                if (!this.y.containsKey(Integer.valueOf(i))) {
                                    throw new IOException("stream closed");
                                }
                                wait();
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                iMin = Math.min((int) Math.min(j, j3 - j2), this.T.z);
                j4 = iMin;
                this.Q += j4;
            }
            j -= j4;
            this.T.i(z && j == 0, i, v50Var, iMin);
        }
    }

    public final void G(int i, int i2) {
        if (i2 == 0) {
            throw null;
        }
        this.E.c(new ku2(this.z + '[' + i + "] writeSynReset", this, i, i2, 2), 0L);
    }

    public final void J(int i, long j) {
        this.E.c(new nu2(this.z + '[' + i + "] windowUpdate", this, i, j), 0L);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        e(1, 9, null);
    }

    public final void e(int i, int i2, IOException iOException) {
        int i3;
        Object[] array = null;
        if (i == 0 || i2 == 0) {
            throw null;
        }
        byte[] bArr = rq7.a;
        try {
            q(i);
        } catch (IOException unused) {
        }
        synchronized (this) {
            if (!this.y.isEmpty()) {
                array = this.y.values().toArray(new vu2[0]);
                this.y.clear();
            }
        }
        vu2[] vu2VarArr = (vu2[]) array;
        if (vu2VarArr != null) {
            for (vu2 vu2Var : vu2VarArr) {
                try {
                    vu2Var.c(i2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.T.close();
        } catch (IOException unused3) {
        }
        try {
            this.S.close();
        } catch (IOException unused4) {
        }
        this.E.f();
        this.F.f();
        this.G.f();
    }

    public final void flush() {
        this.T.flush();
    }

    public final synchronized vu2 i(int i) {
        return (vu2) this.y.get(Integer.valueOf(i));
    }

    public final synchronized vu2 p(int i) {
        vu2 vu2Var;
        vu2Var = (vu2) this.y.remove(Integer.valueOf(i));
        notifyAll();
        return vu2Var;
    }

    public final void q(int i) {
        if (i == 0) {
            throw null;
        }
        synchronized (this.T) {
            synchronized (this) {
                if (this.C) {
                    return;
                }
                this.C = true;
                this.T.q(rq7.a, this.A, i);
            }
        }
    }

    public final synchronized void w(long j) {
        long j2 = this.O + j;
        this.O = j2;
        long j3 = j2 - this.P;
        if (j3 >= this.M.a() / 2) {
            J(0, j3);
            this.P += j3;
        }
    }
}
