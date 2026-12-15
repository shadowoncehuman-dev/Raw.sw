package defpackage;

import android.net.Uri;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pc5 implements iu3 {
    public final sc5 A;
    public final fp0 B;
    public volatile boolean D;
    public long F;
    public f31 G;
    public pd7 H;
    public boolean I;
    public final /* synthetic */ sc5 J;
    public final Uri x;
    public final h07 y;
    public final t58 z;
    public final ka2 C = new ka2(1);
    public boolean E = true;

    public pc5(sc5 sc5Var, Uri uri, w21 w21Var, t58 t58Var, sc5 sc5Var2, fp0 fp0Var) {
        this.J = sc5Var;
        this.x = uri;
        this.y = new h07(w21Var);
        this.z = t58Var;
        this.A = sc5Var2;
        this.B = fp0Var;
        au3.g.getAndIncrement();
        this.G = a(0L, null);
    }

    public final f31 a(long j, String str) {
        Map mapI = sc5.o0;
        if (str != null && !str.startsWith("W/")) {
            mapI = new qi2(4).T(mapI).Q("If-Range", str).i();
        }
        Map map = Collections.EMPTY_MAP;
        String str2 = this.J.F;
        Uri uri = this.x;
        t78.o(uri, "The uri must be set.");
        return new f31(uri, 0L, 1, null, mapI, j, -1L, str2, 6);
    }

    public final void b() {
        w21 my2Var;
        a12 a12Var;
        int i;
        int iB = 0;
        String str = null;
        while (iB == 0 && !this.D) {
            try {
                long j = this.C.b;
                f31 f31VarA = a(j, str);
                this.G = f31VarA;
                long jE = this.y.e(f31VarA);
                if (this.D) {
                    if (iB != 1 && this.z.D() != -1) {
                        this.C.b = this.z.D();
                    }
                    q58.y(this.y);
                    return;
                }
                List list = (List) this.y.x.q().get("ETag");
                str = (list == null || list.isEmpty()) ? null : (String) list.get(0);
                if (jE != -1) {
                    jE += j;
                    sc5 sc5Var = this.J;
                    sc5Var.O.post(new lc5(sc5Var, 0));
                }
                long j2 = jE;
                this.J.Q = oy2.d(this.y.x.q());
                h07 h07Var = this.y;
                oy2 oy2Var = this.J.Q;
                if (oy2Var == null || (i = oy2Var.f) == -1) {
                    my2Var = h07Var;
                } else {
                    my2Var = new my2(h07Var, i, this);
                    pd7 pd7VarD = this.J.D(new rc5(0, true));
                    this.H = pd7VarD;
                    pd7VarD.g(sc5.p0);
                }
                this.z.L(my2Var, this.x, this.y.x.q(), j, j2, this.A);
                if (this.J.Q != null && (a12Var = (a12) this.z.z) != null && (a12Var instanceof qg4)) {
                    ((qg4) a12Var).s = true;
                }
                if (this.E) {
                    t58 t58Var = this.z;
                    long j3 = this.F;
                    a12 a12Var2 = (a12) t58Var.z;
                    a12Var2.getClass();
                    a12Var2.d(j, j3);
                    this.E = false;
                }
                while (iB == 0 && !this.D) {
                    try {
                        fp0 fp0Var = this.B;
                        synchronized (fp0Var) {
                            while (!fp0Var.b) {
                                try {
                                    fp0Var.a.getClass();
                                    fp0Var.wait();
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                        t58 t58Var2 = this.z;
                        ka2 ka2Var = this.C;
                        a12 a12Var3 = (a12) t58Var2.z;
                        a12Var3.getClass();
                        q81 q81Var = (q81) t58Var2.A;
                        q81Var.getClass();
                        iB = a12Var3.b(q81Var, ka2Var);
                        long jD = this.z.D();
                        if (jD > this.J.G + j) {
                            fp0 fp0Var2 = this.B;
                            synchronized (fp0Var2) {
                                fp0Var2.b = false;
                            }
                            sc5 sc5Var2 = this.J;
                            sc5Var2.O.post(sc5Var2.N);
                            j = jD;
                        }
                    } catch (InterruptedException unused) {
                        throw new InterruptedIOException();
                    }
                }
                if (iB == 1) {
                    iB = 0;
                } else if (this.z.D() != -1) {
                    this.C.b = this.z.D();
                }
                q58.y(this.y);
            } catch (Throwable th2) {
                if (iB != 1 && this.z.D() != -1) {
                    this.C.b = this.z.D();
                }
                q58.y(this.y);
                throw th2;
            }
        }
    }

    public final void c() {
        this.D = true;
    }
}
