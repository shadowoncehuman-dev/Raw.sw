package defpackage;

import android.net.Uri;
import java.io.InterruptedIOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class da0 implements w21 {
    public final w21 A;
    public final ka0 B;
    public final boolean C;
    public final boolean D;
    public final boolean E;
    public Uri F;
    public f31 G;
    public f31 H;
    public w21 I;
    public long J;
    public long K;
    public long L;
    public rp6 M;
    public boolean N;
    public boolean O;
    public long P;
    public final pp6 x;
    public final w21 y;
    public final i87 z;

    public da0(pp6 pp6Var, w21 w21Var, w21 w21Var2, ca0 ca0Var, ka0 ka0Var, int i) {
        this.x = pp6Var;
        this.y = w21Var2;
        this.B = ka0Var == null ? ka0.c : ka0Var;
        this.C = false;
        this.D = (i & 2) != 0;
        this.E = false;
        if (w21Var != null) {
            this.A = w21Var;
            this.z = ca0Var != null ? new i87(w21Var, ca0Var) : null;
        } else {
            this.A = e45.x;
            this.z = null;
        }
    }

    public final void a() {
        pp6 pp6Var = this.x;
        w21 w21Var = this.I;
        if (w21Var == null) {
            return;
        }
        try {
            w21Var.close();
        } finally {
            this.H = null;
            this.I = null;
            rp6 rp6Var = this.M;
            if (rp6Var != null) {
                pp6Var.l(rp6Var);
                this.M = null;
            }
        }
    }

    public final Uri b() {
        return this.F;
    }

    public final void c(f31 f31Var, boolean z) throws InterruptedIOException {
        rp6 rp6VarO;
        long j;
        f31 f31VarA;
        w21 w21Var;
        String str = f31Var.h;
        String str2 = sq7.a;
        if (this.O) {
            rp6VarO = null;
        } else {
            boolean z2 = this.C;
            pp6 pp6Var = this.x;
            long j2 = this.K;
            if (z2) {
                try {
                    long j3 = this.L;
                    synchronized (pp6Var) {
                        t78.s(!pp6Var.i);
                        pp6Var.d();
                        while (true) {
                            rp6VarO = pp6Var.o(j2, str, j3);
                            if (rp6VarO != null) {
                                break;
                            } else {
                                pp6Var.wait();
                            }
                        }
                    }
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    throw new InterruptedIOException();
                }
            } else {
                rp6VarO = pp6Var.o(j2, str, this.L);
            }
        }
        if (rp6VarO == null) {
            w21Var = this.A;
            e31 e31VarA = f31Var.a();
            e31VarA.f = this.K;
            e31VarA.g = this.L;
            f31VarA = e31VarA.a();
            j = -1;
        } else if (rp6VarO.A) {
            Uri uriFromFile = Uri.fromFile(rp6VarO.B);
            long j4 = rp6VarO.y;
            long j5 = this.K - j4;
            long jMin = rp6VarO.z - j5;
            j = -1;
            long j6 = this.L;
            if (j6 != -1) {
                jMin = Math.min(jMin, j6);
            }
            e31 e31VarA2 = f31Var.a();
            e31VarA2.a = uriFromFile;
            e31VarA2.b = j4;
            e31VarA2.f = j5;
            e31VarA2.g = jMin;
            f31VarA = e31VarA2.a();
            w21Var = this.y;
        } else {
            j = -1;
            long jMin2 = rp6VarO.z;
            long j7 = this.L;
            if (jMin2 == -1) {
                jMin2 = j7;
            } else if (j7 != -1) {
                jMin2 = Math.min(jMin2, j7);
            }
            e31 e31VarA3 = f31Var.a();
            e31VarA3.f = this.K;
            e31VarA3.g = jMin2;
            f31VarA = e31VarA3.a();
            w21Var = this.z;
            if (w21Var == null) {
                w21Var = this.A;
                this.x.l(rp6VarO);
                rp6VarO = null;
            }
        }
        this.P = (this.O || w21Var != this.A) ? Long.MAX_VALUE : this.K + 102400;
        if (z) {
            t78.s(this.I == this.A);
            if (w21Var == this.A) {
                return;
            }
            try {
                a();
            } catch (Throwable th) {
                if (!rp6VarO.A) {
                    this.x.l(rp6VarO);
                }
                throw th;
            }
        }
        if (rp6VarO != null && !rp6VarO.A) {
            this.M = rp6VarO;
        }
        this.I = w21Var;
        this.H = f31VarA;
        this.J = 0L;
        long jE = w21Var.e(f31VarA);
        be1 be1Var = new be1(9);
        if (f31VarA.g == j && jE != j) {
            this.L = jE;
            be1Var.g(Long.valueOf(this.K + jE), "exo_len");
        }
        if (!(this.I == this.y)) {
            Uri uriB = w21Var.b();
            this.F = uriB;
            Uri uri = f31Var.a.equals(uriB) ? null : this.F;
            if (uri == null) {
                ((ArrayList) be1Var.z).add("exo_redir");
                ((HashMap) be1Var.y).remove("exo_redir");
            } else {
                be1Var.g(uri.toString(), "exo_redir");
            }
        }
        if (this.I == this.z) {
            this.x.c(str, be1Var);
        }
    }

    public final void close() {
        this.G = null;
        this.F = null;
        this.K = 0L;
        try {
            a();
        } catch (Throwable th) {
            if (this.I == this.y || (th instanceof t90)) {
                this.N = true;
            }
            throw th;
        }
    }

    public final long e(f31 f31Var) {
        pp6 pp6Var = this.x;
        try {
            String strA = this.B.a(f31Var);
            e31 e31VarA = f31Var.a();
            long j = f31Var.f;
            long j2 = f31Var.g;
            e31VarA.h = strA;
            f31 f31VarA = e31VarA.a();
            this.G = f31VarA;
            Uri uri = f31VarA.a;
            byte[] bArr = (byte[]) pp6Var.g(strA).b.get("exo_redir");
            Uri uri2 = null;
            String str = bArr != null ? new String(bArr, StandardCharsets.UTF_8) : null;
            if (str != null) {
                uri2 = Uri.parse(str);
            }
            if (uri2 != null) {
                uri = uri2;
            }
            this.F = uri;
            this.K = j;
            boolean z = (this.D && this.N) || (this.E && j2 == -1);
            this.O = z;
            if (z) {
                this.L = -1L;
            } else {
                long jA = vs0.a(pp6Var.g(strA));
                this.L = jA;
                if (jA != -1) {
                    long j3 = jA - j;
                    this.L = j3;
                    if (j3 < 0) {
                        throw new z21(2008);
                    }
                }
            }
            if (j2 != -1) {
                long j4 = this.L;
                this.L = j4 == -1 ? j2 : Math.min(j4, j2);
            }
            long j5 = this.L;
            if (j5 > 0 || j5 == -1) {
                c(f31VarA, false);
            }
            return j2 != -1 ? j2 : this.L;
        } catch (Throwable th) {
            if (this.I == this.y || (th instanceof t90)) {
                this.N = true;
            }
            throw th;
        }
    }

    public final Map q() {
        return !(this.I == this.y) ? this.A.q() : Collections.EMPTY_MAP;
    }

    public final int read(byte[] bArr, int i, int i2) {
        int i3;
        long j;
        w21 w21Var = this.y;
        if (i2 == 0) {
            return 0;
        }
        if (this.L == 0) {
            return -1;
        }
        f31 f31Var = this.G;
        f31Var.getClass();
        f31 f31Var2 = this.H;
        f31Var2.getClass();
        try {
            if (this.K >= this.P) {
                c(f31Var, true);
            }
            w21 w21Var2 = this.I;
            w21Var2.getClass();
            int i4 = w21Var2.read(bArr, i, i2);
            w21 w21Var3 = this.I;
            if (i4 != -1) {
                long j2 = i4;
                this.K += j2;
                this.J += j2;
                long j3 = this.L;
                if (j3 == -1) {
                    return i4;
                }
                this.L = j3 - j2;
                return i4;
            }
            if (!(w21Var3 == w21Var)) {
                j = -1;
                long j4 = f31Var2.g;
                if (j4 != -1) {
                    i3 = i4;
                    if (this.J < j4) {
                    }
                } else {
                    i3 = i4;
                }
                String str = f31Var.h;
                String str2 = sq7.a;
                this.L = 0L;
                if (!(w21Var3 == this.z)) {
                    return i3;
                }
                be1 be1Var = new be1(9);
                be1Var.g(Long.valueOf(this.K), "exo_len");
                this.x.c(str, be1Var);
                return i3;
            }
            i3 = i4;
            j = -1;
            long j5 = this.L;
            if (j5 <= 0 && j5 != j) {
                return i3;
            }
            a();
            c(f31Var, false);
            return read(bArr, i, i2);
        } catch (Throwable th) {
            if (this.I == w21Var || (th instanceof t90)) {
                this.N = true;
            }
            throw th;
        }
    }

    public final void w(h71 h71Var) {
        h71Var.getClass();
        this.y.w(h71Var);
        this.A.w(h71Var);
    }
}
