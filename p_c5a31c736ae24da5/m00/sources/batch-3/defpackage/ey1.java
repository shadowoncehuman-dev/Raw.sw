package defpackage;

import android.content.Context;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import expo.modules.notifications.service.NotificationsService;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ey1 implements Handler.Callback, j64, xt7 {
    public static final long E0 = sq7.c0(10000L);
    public final cc1 A;
    public ix1 A0;
    public final wd7 B;
    public long B0;
    public final yt3 C;
    public boolean C0;
    public final h71 D;
    public float D0;
    public final p57 E;
    public final mr8 F;
    public final Looper G;
    public final jb7 H;
    public final hb7 I;
    public final long J;
    public final boolean K;
    public final ba1 L;
    public final ArrayList M;
    public final j57 N;
    public final ox1 O;
    public final n64 P;
    public final q94 Q;
    public final w91 R;
    public final long S;
    public final g75 T;
    public final y61 U;
    public final p57 V;
    public final boolean W;
    public final oo X;
    public final boolean Y;
    public ai6 Z;
    public qg6 a0;
    public boolean b0;
    public boolean c0;
    public dy1 d0;
    public int e0;
    public v45 f0;
    public by1 g0;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public int n0;
    public boolean o0;
    public boolean p0;
    public boolean q0;
    public boolean r0;
    public int s0;
    public dy1 t0;
    public long u0;
    public long v0;
    public int w0;
    public final r16[] x;
    public boolean x0;
    public final py[] y;
    public fx1 y0;
    public final boolean[] z;
    public long z0;

    public ey1(Context context, py[] pyVarArr, py[] pyVarArr2, cc1 cc1Var, wd7 wd7Var, yt3 yt3Var, h71 h71Var, int i, boolean z, y61 y61Var, ai6 ai6Var, w91 w91Var, long j, Looper looper, j57 j57Var, ox1 ox1Var, g75 g75Var, xt7 xt7Var, boolean z2) {
        Looper looper2;
        ix1 ix1Var = ix1.a;
        this.B0 = -9223372036854775807L;
        this.O = ox1Var;
        this.A = cc1Var;
        this.B = wd7Var;
        this.C = yt3Var;
        this.D = h71Var;
        this.n0 = i;
        this.o0 = z;
        this.Z = ai6Var;
        this.R = w91Var;
        this.S = j;
        boolean z3 = false;
        this.i0 = false;
        this.N = j57Var;
        this.T = g75Var;
        this.A0 = ix1Var;
        this.U = y61Var;
        this.D0 = 1.0f;
        this.a0 = qg6.g;
        this.Y = z2;
        this.z0 = -9223372036854775807L;
        this.l0 = -9223372036854775807L;
        this.J = yt3Var.f();
        this.K = yt3Var.b();
        gb7 gb7Var = kb7.a;
        v45 v45VarK = v45.k(wd7Var);
        this.f0 = v45VarK;
        this.g0 = new by1(v45VarK);
        this.y = new py[pyVarArr.length];
        this.z = new boolean[pyVarArr.length];
        cc1Var.getClass();
        this.x = new r16[pyVarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < pyVarArr.length; i2++) {
            py pyVar = pyVarArr[i2];
            pyVar.B = i2;
            pyVar.C = g75Var;
            pyVar.D = j57Var;
            this.y[i2] = pyVar;
            py pyVar2 = this.y[i2];
            synchronized (pyVar2.x) {
                pyVar2.O = cc1Var;
            }
            py pyVar3 = pyVarArr2[i2];
            if (pyVar3 != null) {
                pyVar3.B = i2;
                pyVar3.C = g75Var;
                pyVar3.D = j57Var;
                z4 = true;
            }
            r16[] r16VarArr = this.x;
            py pyVar4 = pyVarArr[i2];
            r16 r16Var = new r16();
            r16Var.e = pyVar4;
            r16Var.c = i2;
            r16Var.f = pyVar3;
            r16Var.d = 0;
            r16Var.a = false;
            r16Var.b = false;
            r16VarArr[i2] = r16Var;
        }
        this.W = z4;
        this.L = new ba1(this, j57Var);
        this.M = new ArrayList();
        this.H = new jb7();
        this.I = new hb7();
        t78.s(cc1Var.a == null);
        cc1Var.a = this;
        cc1Var.b = h71Var;
        this.x0 = true;
        p57 p57VarA = j57Var.a(looper, null);
        this.V = p57VarA;
        this.P = new n64(y61Var, p57VarA, new js(17, this));
        this.Q = new q94(this, y61Var, p57VarA, g75Var);
        mr8 mr8Var = new mr8();
        mr8Var.b = new Object();
        mr8Var.c = null;
        mr8Var.d = null;
        mr8Var.a = 0;
        this.F = mr8Var;
        synchronized (mr8Var.b) {
            try {
                if (((Looper) mr8Var.c) == null) {
                    if (mr8Var.a == 0 && ((HandlerThread) mr8Var.d) == null) {
                        z3 = true;
                    }
                    t78.s(z3);
                    HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
                    mr8Var.d = handlerThread;
                    handlerThread.start();
                    mr8Var.c = ((HandlerThread) mr8Var.d).getLooper();
                }
                mr8Var.a++;
                looper2 = (Looper) mr8Var.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.G = looper2;
        p57 p57VarA2 = j57Var.a(looper2, this);
        this.E = p57VarA2;
        this.X = new oo(context, looper2, this);
        p57VarA2.a(35, new xx1(this, xt7Var)).b();
    }

    public static Pair S(kb7 kb7Var, dy1 dy1Var, boolean z, int i, boolean z2, jb7 jb7Var, hb7 hb7Var) {
        int iT;
        kb7 kb7Var2 = dy1Var.a;
        if (kb7Var.p()) {
            return null;
        }
        kb7 kb7Var3 = kb7Var2.p() ? kb7Var : kb7Var2;
        try {
            Pair pairI = kb7Var3.i(jb7Var, hb7Var, dy1Var.b, dy1Var.c);
            if (!kb7Var.equals(kb7Var3)) {
                if (kb7Var.b(pairI.first) == -1) {
                    if (!z || (iT = T(jb7Var, hb7Var, i, z2, pairI.first, kb7Var3, kb7Var)) == -1) {
                        return null;
                    }
                    return kb7Var.i(jb7Var, hb7Var, iT, -9223372036854775807L);
                }
                if (kb7Var3.g(pairI.first, hb7Var).f && kb7Var3.m(hb7Var.c, jb7Var, 0L).m == kb7Var3.b(pairI.first)) {
                    return kb7Var.i(jb7Var, hb7Var, kb7Var.g(pairI.first, hb7Var).c, dy1Var.c);
                }
            }
            return pairI;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public static int T(jb7 jb7Var, hb7 hb7Var, int i, boolean z, Object obj, kb7 kb7Var, kb7 kb7Var2) {
        kb7 kb7Var3 = kb7Var;
        Object obj2 = kb7Var3.m(kb7Var3.g(obj, hb7Var).c, jb7Var, 0L).a;
        for (int i2 = 0; i2 < kb7Var2.o(); i2++) {
            if (kb7Var2.m(i2, jb7Var, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int iB = kb7Var3.b(obj);
        int iH = kb7Var3.h();
        int iB2 = -1;
        int i3 = 0;
        while (i3 < iH && iB2 == -1) {
            kb7 kb7Var4 = kb7Var3;
            int iD = kb7Var4.d(iB, hb7Var, jb7Var, i, z);
            if (iD == -1) {
                break;
            }
            iB2 = kb7Var2.b(kb7Var4.l(iD));
            i3++;
            kb7Var3 = kb7Var4;
            iB = iD;
        }
        if (iB2 == -1) {
            return -1;
        }
        return kb7Var2.f(iB2, hb7Var, false).c;
    }

    public static boolean z(l64 l64Var) {
        if (l64Var != null) {
            try {
                k64 k64Var = l64Var.a;
                if (l64Var.e) {
                    for (tc6 tc6Var : l64Var.c) {
                        if (tc6Var != null) {
                            tc6Var.b();
                        }
                    }
                } else {
                    k64Var.i();
                }
                if ((!l64Var.e ? 0L : k64Var.g()) != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A(int i, z84 z84Var) {
        n64 n64Var = this.P;
        l64 l64Var = n64Var.k;
        if (l64Var != null && l64Var.g.a.equals(z84Var)) {
            r16 r16Var = this.x[i];
            l64 l64Var2 = n64Var.k;
            int i2 = r16Var.d;
            boolean z = (i2 == 2 || i2 == 4) && r16Var.d(l64Var2) == ((py) r16Var.e);
            boolean z2 = r16Var.d == 3 && r16Var.d(l64Var2) == ((py) r16Var.f);
            if (z || z2) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00c2 */
    public final void A0() {
        b55 b55VarE;
        long j;
        float f;
        l64 l64Var = this.P.i;
        if (l64Var == null) {
            return;
        }
        long jN = l64Var.e ? l64Var.a.n() : -9223372036854775807L;
        if (jN != -9223372036854775807L) {
            if (!l64Var.g()) {
                this.P.n(l64Var);
                u(false);
                C();
            }
            Q(jN, true);
            if (jN != this.f0.s) {
                v45 v45Var = this.f0;
                this.f0 = y(v45Var.b, jN, v45Var.c, jN, true, 5);
            }
        } else {
            ba1 ba1Var = this.L;
            boolean z = l64Var != this.P.j;
            py6 py6Var = ba1Var.x;
            py pyVar = ba1Var.z;
            if (pyVar == null || pyVar.m() || ((z && ba1Var.z.E != 2) || (!ba1Var.z.o() && (z || ba1Var.z.l())))) {
                ba1Var.B = true;
                if (ba1Var.C) {
                    py6Var.c();
                }
            } else {
                f44 f44Var = ba1Var.A;
                f44Var.getClass();
                long jF = f44Var.f();
                if (!ba1Var.B) {
                    py6Var.b(jF);
                    b55VarE = f44Var.e();
                    if (!b55VarE.equals((b55) py6Var.B)) {
                        py6Var.a(b55VarE);
                        ba1Var.y.E.a(16, b55VarE).b();
                    }
                } else if (jF >= py6Var.f()) {
                    ba1Var.B = false;
                    if (ba1Var.C) {
                        py6Var.c();
                    }
                    py6Var.b(jF);
                    b55VarE = f44Var.e();
                    if (!b55VarE.equals((b55) py6Var.B)) {
                        py6Var.a(b55VarE);
                        ba1Var.y.E.a(16, b55VarE).b();
                    }
                } else if (py6Var.z) {
                    py6Var.b(py6Var.f());
                    py6Var.z = false;
                }
            }
            long jF2 = ba1Var.f();
            this.u0 = jF2;
            long j2 = jF2 - l64Var.p;
            long j3 = this.f0.s;
            if (!this.M.isEmpty() && !this.f0.b.b()) {
                if (this.x0) {
                    this.x0 = false;
                }
                v45 v45Var2 = this.f0;
                v45Var2.a.b(v45Var2.b.a);
                int iMin = Math.min(this.w0, this.M.size());
                if (iMin > 0 && this.M.get(iMin - 1) != null) {
                    q80.b();
                    return;
                } else {
                    if (iMin < this.M.size() && this.M.get(iMin) != null) {
                        q80.b();
                        return;
                    }
                    this.w0 = iMin;
                }
            }
            if (this.L.g()) {
                boolean z2 = !this.g0.e;
                v45 v45Var3 = this.f0;
                this.f0 = y(v45Var3.b, j2, v45Var3.c, j2, z2, 6);
            } else {
                v45 v45Var4 = this.f0;
                v45Var4.s = j2;
                v45Var4.t = SystemClock.elapsedRealtime();
            }
        }
        this.f0.q = this.P.l.d();
        v45 v45Var5 = this.f0;
        v45Var5.r = p(v45Var5.q);
        v45 v45Var6 = this.f0;
        if (v45Var6.l && v45Var6.e == 3 && r0(v45Var6.a, v45Var6.b)) {
            v45 v45Var7 = this.f0;
            float f2 = 1.0f;
            if (v45Var7.o.a == 1.0f) {
                w91 w91Var = this.R;
                long jM = m(v45Var7.a, v45Var7.b.a, v45Var7.s);
                long j4 = this.f0.r;
                if (w91Var.c != -9223372036854775807L) {
                    long j5 = jM - j4;
                    long j6 = w91Var.m;
                    if (j6 == -9223372036854775807L) {
                        w91Var.m = j5;
                        w91Var.n = 0L;
                    } else {
                        long jMax = Math.max(j5, (long) ((j5 * 9.999871E-4f) + (j6 * 0.999f)));
                        w91Var.m = jMax;
                        w91Var.n = (long) ((9.999871E-4f * Math.abs(j5 - jMax)) + (w91Var.n * 0.999f));
                    }
                    if (w91Var.l != -9223372036854775807L) {
                        j = 1000;
                        if (SystemClock.elapsedRealtime() - w91Var.l < 1000) {
                            f2 = w91Var.k;
                        }
                    } else {
                        j = 1000;
                    }
                    w91Var.l = SystemClock.elapsedRealtime();
                    long j7 = (w91Var.n * 3) + w91Var.m;
                    if (w91Var.h > j7) {
                        float fO = sq7.O(j);
                        f = 1.0E-7f;
                        long[] jArr = {j7, w91Var.e, w91Var.h - (((long) ((w91Var.k - 1.0f) * fO)) + ((long) ((w91Var.i - 1.0f) * fO)))};
                        long j8 = jArr[0];
                        for (int i = 1; i < 3; i++) {
                            long j9 = jArr[i];
                            if (j9 > j8) {
                                j8 = j9;
                            }
                        }
                        w91Var.h = j8;
                    } else {
                        f = 1.0E-7f;
                        long jK = sq7.k(jM - ((long) (Math.max(0.0f, w91Var.k - 1.0f) / 1.0E-7f)), w91Var.h, j7);
                        w91Var.h = jK;
                        long j10 = w91Var.g;
                        if (j10 != -9223372036854775807L && jK > j10) {
                            w91Var.h = j10;
                        }
                    }
                    long j11 = jM - w91Var.h;
                    if (Math.abs(j11) < w91Var.a) {
                        w91Var.k = 1.0f;
                    } else {
                        w91Var.k = sq7.i((f * j11) + 1.0f, w91Var.j, w91Var.i);
                    }
                    f2 = w91Var.k;
                }
                if (this.L.e().a != f2) {
                    b55 b55Var = new b55(f2, this.f0.o.b);
                    this.E.d(16);
                    this.L.a(b55Var);
                    x(this.f0.o, this.L.e().a, false, false);
                }
            }
        }
    }

    public final boolean B() {
        l64 l64Var = this.P.i;
        long j = l64Var.g.e;
        if (l64Var.e) {
            return j == -9223372036854775807L || this.f0.s < j || !q0();
        }
        return false;
    }

    public final void B0(kb7 kb7Var, z84 z84Var, kb7 kb7Var2, z84 z84Var2, long j, boolean z) {
        boolean zR0 = r0(kb7Var, z84Var);
        Object obj = z84Var.a;
        if (!zR0) {
            b55 b55Var = z84Var.b() ? b55.d : this.f0.o;
            ba1 ba1Var = this.L;
            if (ba1Var.e().equals(b55Var)) {
                return;
            }
            this.E.d(16);
            ba1Var.a(b55Var);
            x(this.f0.o, b55Var.a, false, false);
            return;
        }
        hb7 hb7Var = this.I;
        int i = kb7Var.g(obj, hb7Var).c;
        jb7 jb7Var = this.H;
        kb7Var.n(i, jb7Var);
        t54 t54Var = jb7Var.i;
        w91 w91Var = this.R;
        w91Var.getClass();
        w91Var.c = sq7.O(t54Var.a);
        w91Var.f = sq7.O(t54Var.b);
        w91Var.g = sq7.O(t54Var.c);
        float f = t54Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        w91Var.j = f;
        float f2 = t54Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        w91Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            w91Var.c = -9223372036854775807L;
        }
        w91Var.a();
        if (j != -9223372036854775807L) {
            w91Var.d = m(kb7Var, obj, j);
            w91Var.a();
            return;
        }
        if (!Objects.equals(!kb7Var2.p() ? kb7Var2.m(kb7Var2.g(z84Var2.a, hb7Var).c, jb7Var, 0L).a : null, jb7Var.a) || z) {
            w91Var.d = -9223372036854775807L;
            w91Var.a();
        }
    }

    public final void C() {
        boolean zI;
        if (z(this.P.l)) {
            l64 l64Var = this.P.l;
            long jP = p(!l64Var.e ? 0L : l64Var.a.g());
            l64 l64Var2 = this.P.i;
            long j = r0(this.f0.a, l64Var.g.a) ? this.R.h : -9223372036854775807L;
            g75 g75Var = this.T;
            kb7 kb7Var = this.f0.a;
            z84 z84Var = l64Var.g.a;
            float f = this.L.e().a;
            boolean z = this.f0.l;
            xt3 xt3Var = new xt3(g75Var, kb7Var, z84Var, jP, f, this.k0, j);
            zI = this.C.i(xt3Var);
            l64 l64Var3 = this.P.i;
            if (!zI && l64Var3.e && jP < 500000 && (this.J > 0 || this.K)) {
                l64Var3.a.t(this.f0.s, false);
                zI = this.C.i(xt3Var);
            }
        } else {
            zI = false;
        }
        this.m0 = zI;
        if (zI) {
            l64 l64Var4 = this.P.l;
            l64Var4.getClass();
            gv3 gv3Var = new gv3();
            gv3Var.a = this.u0 - l64Var4.p;
            float f2 = this.L.e().a;
            t78.g(f2 > 0.0f || f2 == -3.4028235E38f);
            gv3Var.b = f2;
            long j2 = this.l0;
            t78.g(j2 >= 0 || j2 == -9223372036854775807L);
            gv3Var.c = j2;
            hv3 hv3Var = new hv3(gv3Var);
            t78.s(l64Var4.m == null);
            l64Var4.a.r(hv3Var);
        }
        v0();
    }

    public final void C0(boolean z, boolean z2) {
        long jElapsedRealtime;
        this.k0 = z;
        if (!z || z2) {
            jElapsedRealtime = -9223372036854775807L;
        } else {
            this.N.getClass();
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        this.l0 = jElapsedRealtime;
    }

    public final void D() {
        n64 n64Var = this.P;
        n64Var.k();
        l64 l64Var = n64Var.m;
        if (l64Var != null) {
            k64 k64Var = l64Var.a;
            if ((!l64Var.d || l64Var.e) && !k64Var.d()) {
                kb7 kb7Var = this.f0.a;
                if (l64Var.e) {
                    k64Var.s();
                }
                if (this.C.c()) {
                    if (!l64Var.d) {
                        long j = l64Var.g.b;
                        l64Var.d = true;
                        k64Var.p(this, j);
                        return;
                    }
                    gv3 gv3Var = new gv3();
                    gv3Var.a = this.u0 - l64Var.p;
                    float f = this.L.e().a;
                    t78.g(f > 0.0f || f == -3.4028235E38f);
                    gv3Var.b = f;
                    long j2 = this.l0;
                    t78.g(j2 >= 0 || j2 == -9223372036854775807L);
                    gv3Var.c = j2;
                    hv3 hv3Var = new hv3(gv3Var);
                    t78.s(l64Var.m == null);
                    k64Var.r(hv3Var);
                }
            }
        }
    }

    public final void E() {
        by1 by1Var = this.g0;
        v45 v45Var = this.f0;
        boolean z = by1Var.d | (((v45) by1Var.f) != v45Var);
        by1Var.d = z;
        by1Var.f = v45Var;
        if (z) {
            wx1 wx1Var = this.O.y;
            wx1Var.k.c(new e(wx1Var, 25, by1Var));
            this.g0 = new by1(this.f0);
        }
    }

    public final void F(int i) {
        r16 r16Var = this.x[i];
        try {
            l64 l64Var = this.P.i;
            l64Var.getClass();
            py pyVarD = r16Var.d(l64Var);
            pyVarD.getClass();
            tc6 tc6Var = pyVarD.F;
            tc6Var.getClass();
            tc6Var.b();
        } catch (IOException | RuntimeException e) {
            int i2 = ((py) r16Var.e).y;
            if (i2 != 3 && i2 != 5) {
                throw e;
            }
            wd7 wd7Var = this.P.i.o;
            q40.m("ExoPlayerImplInternal", "Disabling track due to error: ".concat(ue2.c(((jy1[]) wd7Var.A)[i].l())), e);
            wd7 wd7Var2 = new wd7((q16[]) ((q16[]) wd7Var.z).clone(), (jy1[]) ((jy1[]) wd7Var.A).clone(), (zd7) wd7Var.B, wd7Var.C);
            ((q16[]) wd7Var2.z)[i] = null;
            ((jy1[]) wd7Var2.A)[i] = null;
            i(i);
            l64 l64Var2 = this.P.i;
            l64Var2.a(wd7Var2, this.f0.s, false, new boolean[l64Var2.j.length]);
        }
    }

    public final void G(int i, boolean z) {
        boolean[] zArr = this.z;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.V.c(new po(this, i, z));
        }
    }

    public final void H() throws Throwable {
        v(this.Q.c(), true);
    }

    public final void I(ay1 ay1Var) throws Throwable {
        kb7 kb7VarC;
        this.g0.e(1);
        int i = ay1Var.a;
        int i2 = ay1Var.b;
        int i3 = ay1Var.c;
        cp6 cp6Var = ay1Var.d;
        q94 q94Var = this.Q;
        ArrayList arrayList = (ArrayList) q94Var.c;
        t78.g(i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0);
        q94Var.k = cp6Var;
        if (i == i2 || i == i3) {
            kb7VarC = q94Var.c();
        } else {
            int iMin = Math.min(i, i3);
            int iMax = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int iO = ((p94) arrayList.get(iMin)).d;
            sq7.N(arrayList, i, i2, i3);
            while (iMin <= iMax) {
                p94 p94Var = (p94) arrayList.get(iMin);
                p94Var.d = iO;
                iO += ((kf2) p94Var.a.L).e.o();
                iMin++;
            }
            kb7VarC = q94Var.c();
        }
        v(kb7VarC, false);
    }

    public final void J() {
        this.g0.e(1);
        O(false, false, false, true);
        this.C.g(this.T);
        m0(this.f0.a.p() ? 4 : 2);
        v45 v45Var = this.f0;
        boolean z = v45Var.l;
        z0(this.X.c(v45Var.e, z), v45Var.n, v45Var.m, z);
        h71 h71Var = this.D;
        h71Var.getClass();
        q94 q94Var = this.Q;
        ArrayList arrayList = (ArrayList) q94Var.c;
        t78.s(!q94Var.a);
        q94Var.l = h71Var;
        for (int i = 0; i < arrayList.size(); i++) {
            p94 p94Var = (p94) arrayList.get(i);
            q94Var.g(p94Var);
            ((HashSet) q94Var.h).add(p94Var);
        }
        q94Var.a = true;
        this.E.e(2);
    }

    public final void K(fp0 fp0Var) {
        mr8 mr8Var = this.F;
        p57 p57Var = this.E;
        try {
            O(true, false, true, false);
            L();
            this.C.d(this.T);
            oo ooVar = this.X;
            ooVar.c = null;
            ooVar.a();
            ooVar.b(0);
            this.A.g();
            m0(1);
        } finally {
            p57Var.a.removeCallbacksAndMessages(null);
            mr8Var.d();
            fp0Var.c();
        }
    }

    public final void L() {
        for (int i = 0; i < this.x.length; i++) {
            py pyVar = this.y[i];
            synchronized (pyVar.x) {
                pyVar.O = null;
            }
            r16 r16Var = this.x[i];
            py pyVar2 = (py) r16Var.e;
            t78.s(pyVar2.E == 0);
            pyVar2.s();
            r16Var.a = false;
            py pyVar3 = (py) r16Var.f;
            if (pyVar3 != null) {
                t78.s(pyVar3.E == 0);
                pyVar3.s();
                r16Var.b = false;
            }
        }
    }

    public final void M(int i, int i2, cp6 cp6Var) throws Throwable {
        this.g0.e(1);
        q94 q94Var = this.Q;
        q94Var.getClass();
        t78.g(i >= 0 && i <= i2 && i2 <= ((ArrayList) q94Var.c).size());
        q94Var.k = cp6Var;
        q94Var.i(i, i2);
        v(q94Var.c(), false);
    }

    /* JADX WARN: Code duplicated, block: B:78:0x0170 */
    /* JADX WARN: Code duplicated, block: B:91:? */
    public final void N() {
        int i;
        int i2;
        float f = this.L.e().a;
        n64 n64Var = this.P;
        l64 l64Var = n64Var.i;
        l64 l64Var2 = n64Var.j;
        wd7 wd7Var = null;
        l64 l64Var3 = l64Var;
        boolean z = true;
        while (l64Var3 != null && l64Var3.e) {
            v45 v45Var = this.f0;
            wd7 wd7VarJ = l64Var3.j(f, v45Var.a, v45Var.l);
            wd7 wd7Var2 = l64Var3 == this.P.i ? wd7VarJ : wd7Var;
            wd7 wd7Var3 = l64Var3.o;
            jy1[] jy1VarArr = (jy1[]) wd7VarJ.A;
            if (wd7Var3 != null && ((jy1[]) wd7Var3.A).length == jy1VarArr.length) {
                int i3 = 0;
                while (true) {
                    if (i3 >= jy1VarArr.length) {
                        if (l64Var3 == l64Var2) {
                            z = false;
                        }
                        l64Var3 = l64Var3.m;
                        wd7Var = wd7Var2;
                    } else if (wd7VarJ.t(wd7Var3, i3)) {
                        i3++;
                    }
                }
            }
            n64 n64Var2 = this.P;
            if (!z) {
                i = 4;
                n64Var2.n(l64Var3);
                if (l64Var3.e) {
                    long jMax = Math.max(l64Var3.g.b, this.u0 - l64Var3.p);
                    if (this.W && e() && this.P.k == l64Var3) {
                        g();
                    }
                    i2 = 4;
                    l64Var3.a(wd7VarJ, jMax, false, new boolean[l64Var3.j.length]);
                }
                u(true);
                if (this.f0.e != i2) {
                    C();
                    A0();
                    this.E.e(2);
                    return;
                }
                return;
            }
            l64 l64Var4 = n64Var2.i;
            boolean z2 = (n64Var2.n(l64Var4) & 1) != 0;
            boolean[] zArr = new boolean[this.x.length];
            wd7Var2.getClass();
            long jA = l64Var4.a(wd7Var2, this.f0.s, z2, zArr);
            v45 v45Var2 = this.f0;
            boolean z3 = (v45Var2.e == 4 || jA == v45Var2.s) ? false : true;
            v45 v45Var3 = this.f0;
            i = 4;
            this.f0 = y(v45Var3.b, jA, v45Var3.c, v45Var3.d, z3, 5);
            if (z3) {
                Q(jA, true);
            }
            g();
            boolean[] zArr2 = new boolean[this.x.length];
            int i4 = 0;
            while (true) {
                r16[] r16VarArr = this.x;
                if (i4 >= r16VarArr.length) {
                    break;
                }
                int iC = r16VarArr[i4].c();
                zArr2[i4] = this.x[i4].g();
                r16 r16Var = this.x[i4];
                tc6 tc6Var = l64Var4.c[i4];
                ba1 ba1Var = this.L;
                long j = this.u0;
                boolean z4 = zArr[i4];
                py pyVar = (py) r16Var.e;
                if (r16.h(pyVar)) {
                    if (tc6Var != pyVar.F) {
                        r16Var.a(pyVar, ba1Var);
                    } else if (z4) {
                        pyVar.B(false, true, j);
                    }
                }
                py pyVar2 = (py) r16Var.f;
                if (pyVar2 != null && r16.h(pyVar2)) {
                    if (tc6Var != pyVar2.F) {
                        r16Var.a(pyVar2, ba1Var);
                    } else if (z4) {
                        pyVar2.B(false, true, j);
                    }
                }
                if (iC - this.x[i4].c() > 0) {
                    G(i4, false);
                }
                this.s0 -= iC - this.x[i4].c();
                i4++;
            }
            l(zArr2, this.u0);
            l64Var4.h = true;
            i2 = i;
            u(true);
            if (this.f0.e != i2) {
                C();
                A0();
                this.E.e(2);
                return;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:? */
    /* JADX WARN: Code duplicated, block: B:37:0x009d */
    /* JADX WARN: Code duplicated, block: B:61:0x0137 */
    /* JADX WARN: Code duplicated, block: B:62:0x0139 */
    /* JADX WARN: Code duplicated, block: B:64:0x013e */
    /* JADX WARN: Code duplicated, block: B:66:0x0143 */
    /* JADX WARN: Code duplicated, block: B:68:0x0148 */
    /* JADX WARN: Code duplicated, block: B:70:0x014d */
    /* JADX WARN: Code duplicated, block: B:72:0x0152 */
    /* JADX WARN: Code duplicated, block: B:74:0x0159 */
    /* JADX WARN: Code duplicated, block: B:77:0x0180 */
    /* JADX WARN: Code duplicated, block: B:79:0x018a */
    /* JADX WARN: Code duplicated, block: B:82:0x0198 */
    /* JADX WARN: Code duplicated, block: B:87:0x01c2 */
    public final void O(boolean z, boolean z2, boolean z3, boolean z4) {
        Throwable e;
        long j;
        long j2;
        long j3;
        boolean z5;
        kb7 kb7Var;
        z84 z84Var;
        kb7 kb7Var2;
        v45 v45Var;
        fx1 fx1Var;
        nd7 nd7Var;
        wd7 wd7Var;
        List list;
        n64 n64Var;
        int i;
        this.E.d(2);
        this.c0 = false;
        if (this.d0 != null) {
            this.g0.e(1);
            this.d0 = null;
        }
        this.y0 = null;
        C0(false, true);
        ba1 ba1Var = this.L;
        ba1Var.C = false;
        py6 py6Var = ba1Var.x;
        if (py6Var.z) {
            py6Var.b(py6Var.f());
            py6Var.z = false;
        }
        this.u0 = 1000000000000L;
        for (int i2 = 0; i2 < this.x.length; i2++) {
            try {
                i(i2);
            } catch (fx1 e2) {
                e = e2;
                q40.m("ExoPlayerImplInternal", "Disable failed.", e);
            } catch (RuntimeException e3) {
                e = e3;
                q40.m("ExoPlayerImplInternal", "Disable failed.", e);
            }
        }
        this.B0 = -9223372036854775807L;
        if (z) {
            for (r16 r16Var : this.x) {
                try {
                    r16Var.k();
                } catch (RuntimeException e4) {
                    q40.m("ExoPlayerImplInternal", "Reset failed.", e4);
                }
            }
        }
        this.s0 = 0;
        v45 v45Var2 = this.f0;
        z84 z84Var2 = v45Var2.b;
        long j4 = v45Var2.s;
        if (this.f0.b.b()) {
            j = this.f0.c;
        } else {
            v45 v45Var3 = this.f0;
            hb7 hb7Var = this.I;
            z84 z84Var3 = v45Var3.b;
            kb7 kb7Var3 = v45Var3.a;
            if (kb7Var3.p() || kb7Var3.g(z84Var3.a, hb7Var).f) {
                j = this.f0.c;
            } else {
                j = this.f0.s;
            }
        }
        if (z2) {
            this.t0 = null;
            Pair pairO = o(this.f0.a);
            z84Var2 = (z84) pairO.first;
            long jLongValue = ((Long) pairO.second).longValue();
            z5 = z84Var2.equals(this.f0.b) ? false : true;
            j2 = jLongValue;
            j3 = -9223372036854775807L;
        } else {
            j2 = j4;
            j3 = j;
            z5 = false;
        }
        this.P.b();
        this.m0 = false;
        kb7 kb7Var4 = this.f0.a;
        if (z3 && (kb7Var4 instanceof r75)) {
            r75 r75Var = (r75) kb7Var4;
            cp6 cp6Var = (cp6) this.Q.k;
            kb7[] kb7VarArr = r75Var.k;
            kb7[] kb7VarArr2 = new kb7[kb7VarArr.length];
            for (int i3 = 0; i3 < kb7VarArr.length; i3++) {
                kb7VarArr2[i3] = new q75(kb7VarArr[i3]);
            }
            r75 r75Var2 = new r75(kb7VarArr2, r75Var.l, cp6Var);
            kb7Var = r75Var2;
            if (z84Var2.b != -1) {
                r75Var2.g(z84Var2.a, this.I);
                int i4 = this.I.c;
                jb7 jb7Var = this.H;
                r75Var2.m(i4, jb7Var, 0L);
                kb7Var = r75Var2;
                if (jb7Var.a()) {
                    z84Var = new z84(z84Var2.d, z84Var2.a);
                    kb7Var2 = r75Var2;
                }
            }
            v45Var = this.f0;
            int i5 = v45Var.e;
            if (z4) {
                fx1Var = null;
            } else {
                fx1Var = v45Var.f;
            }
            if (z5) {
                nd7Var = nd7.d;
            } else {
                nd7Var = v45Var.h;
            }
            nd7 nd7Var2 = nd7Var;
            if (z5) {
                wd7Var = this.B;
            } else {
                wd7Var = v45Var.i;
            }
            wd7 wd7Var2 = wd7Var;
            if (z5) {
                c33 c33Var = e33.y;
                list = g06.B;
            } else {
                list = v45Var.j;
            }
            this.f0 = new v45(kb7Var2, z84Var, j3, j2, i5, fx1Var, false, nd7Var2, wd7Var2, list, z84Var, v45Var.l, v45Var.m, v45Var.n, v45Var.o, j2, 0L, j2, 0L, false);
            if (z3) {
                n64Var = this.P;
                if (!n64Var.q.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    for (i = 0; i < n64Var.q.size(); i++) {
                        ((l64) n64Var.q.get(i)).i();
                    }
                    n64Var.q = arrayList;
                    n64Var.m = null;
                    n64Var.k();
                }
                q94 q94Var = this.Q;
                HashMap map = (HashMap) q94Var.f;
                for (o94 o94Var : map.values()) {
                    try {
                        ((xx) o94Var.a).t(o94Var.b);
                    } catch (RuntimeException e5) {
                        q40.m("MediaSourceList", "Failed to release child source.", e5);
                    }
                    b94 b94Var = o94Var.a;
                    n94 n94Var = o94Var.c;
                    ((xx) b94Var).x(n94Var);
                    ((xx) o94Var.a).v(n94Var);
                }
                map.clear();
                ((HashSet) q94Var.h).clear();
                q94Var.a = false;
            }
        }
        kb7Var = kb7Var4;
        z84Var = z84Var2;
        kb7Var2 = kb7Var;
        v45Var = this.f0;
        int i6 = v45Var.e;
        if (z4) {
            fx1Var = null;
        } else {
            fx1Var = v45Var.f;
        }
        if (z5) {
            nd7Var = nd7.d;
        } else {
            nd7Var = v45Var.h;
        }
        nd7 nd7Var3 = nd7Var;
        if (z5) {
            wd7Var = this.B;
        } else {
            wd7Var = v45Var.i;
        }
        wd7 wd7Var3 = wd7Var;
        if (z5) {
            c33 c33Var2 = e33.y;
            list = g06.B;
        } else {
            list = v45Var.j;
        }
        this.f0 = new v45(kb7Var2, z84Var, j3, j2, i6, fx1Var, false, nd7Var3, wd7Var3, list, z84Var, v45Var.l, v45Var.m, v45Var.n, v45Var.o, j2, 0L, j2, 0L, false);
        if (z3) {
            n64Var = this.P;
            if (!n64Var.q.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                while (i < n64Var.q.size()) {
                    ((l64) n64Var.q.get(i)).i();
                }
                n64Var.q = arrayList2;
                n64Var.m = null;
                n64Var.k();
            }
            q94 q94Var2 = this.Q;
            HashMap map2 = (HashMap) q94Var2.f;
            while (r4.hasNext()) {
                try {
                    ((xx) o94Var.a).t(o94Var.b);
                } catch (RuntimeException e6) {
                    q40.m("MediaSourceList", "Failed to release child source.", e6);
                }
                b94 b94Var2 = o94Var.a;
                n94 n94Var2 = o94Var.c;
                ((xx) b94Var2).x(n94Var2);
                ((xx) o94Var.a).v(n94Var2);
            }
            map2.clear();
            ((HashSet) q94Var2.h).clear();
            q94Var2.a = false;
        }
    }

    public final void P() {
        l64 l64Var = this.P.i;
        this.j0 = l64Var != null && l64Var.g.i && this.i0;
    }

    public final void Q(long j, boolean z) {
        l64 l64Var = this.P.i;
        long j2 = j + (l64Var == null ? 1000000000000L : l64Var.p);
        this.u0 = j2;
        this.L.x.b(j2);
        for (r16 r16Var : this.x) {
            long j3 = this.u0;
            py pyVarD = r16Var.d(l64Var);
            if (pyVarD != null) {
                pyVarD.B(false, z, j3);
            }
        }
        for (l64 l64Var2 = r0.i; l64Var2 != null; l64Var2 = l64Var2.m) {
            for (jy1 jy1Var : (jy1[]) l64Var2.o.A) {
                if (jy1Var != null) {
                    jy1Var.q();
                }
            }
        }
    }

    public final void R(kb7 kb7Var, kb7 kb7Var2) {
        if (kb7Var.p() && kb7Var2.p()) {
            return;
        }
        ArrayList arrayList = this.M;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            dr0.q(arrayList.get(size));
            throw null;
        }
    }

    public final void U(long j) {
        boolean z = this.b0 && this.a0.d;
        v45 v45Var = this.f0;
        long jMin = 1000;
        long j2 = E0;
        if (z) {
            jMin = v45Var.e != 3 ? j2 : 1000L;
            for (r16 r16Var : this.x) {
                long j3 = this.u0;
                long j4 = this.v0;
                py pyVar = (py) r16Var.f;
                py pyVar2 = (py) r16Var.e;
                long jI = r16.h(pyVar2) ? pyVar2.i(j3, j4) : Long.MAX_VALUE;
                if (pyVar != null && pyVar.E != 0) {
                    jI = Math.min(jI, pyVar.i(j3, j4));
                }
                jMin = Math.min(jMin, sq7.c0(jI));
            }
            if (this.f0.m()) {
                l64 l64Var = this.P.i;
                l64 l64Var2 = l64Var != null ? l64Var.m : null;
                if (l64Var2 != null) {
                    if ((sq7.O(jMin) * this.f0.o.a) + this.u0 >= l64Var2.e()) {
                        jMin = Math.min(jMin, j2);
                    }
                }
            }
        } else if (v45Var.e != 3 || q0()) {
            jMin = j2;
        }
        this.E.a.sendEmptyMessageAtTime(2, j + jMin);
    }

    public final void V(boolean z) {
        z84 z84Var = this.P.i.g.a;
        long jX = X(z84Var, this.f0.s, true, false);
        if (jX != this.f0.s) {
            v45 v45Var = this.f0;
            this.f0 = y(z84Var, jX, v45Var.c, v45Var.d, z, 5);
        }
    }

    public final void W(dy1 dy1Var) throws Throwable {
        long jLongValue;
        long jMax;
        z84 z84VarP;
        long j;
        boolean z;
        Throwable th;
        boolean z2;
        long j2;
        long jC;
        long j3;
        v45 v45Var;
        int i;
        long j4;
        int i2;
        long j5;
        ey1 ey1Var = this;
        if (ey1Var.c0) {
            if (ey1Var.d0 != null) {
                ey1Var.e0++;
                ey1Var.g0.e(1);
            }
            ey1Var.d0 = dy1Var;
            return;
        }
        ey1Var.g0.e(1);
        Pair pairS = S(ey1Var.f0.a, dy1Var, true, ey1Var.n0, ey1Var.o0, ey1Var.H, ey1Var.I);
        if (pairS == null) {
            Pair pairO = ey1Var.o(ey1Var.f0.a);
            z84VarP = (z84) pairO.first;
            jLongValue = ((Long) pairO.second).longValue();
            z = !ey1Var.f0.a.p();
            j = 0;
            jMax = -9223372036854775807L;
        } else {
            Object obj = pairS.first;
            jLongValue = ((Long) pairS.second).longValue();
            jMax = dy1Var.c == -9223372036854775807L ? -9223372036854775807L : jLongValue;
            z84VarP = ey1Var.P.p(ey1Var.f0.a, obj, jLongValue);
            if (z84VarP.b()) {
                ey1Var.f0.a.g(z84VarP.a, ey1Var.I);
                if (ey1Var.I.e(z84VarP.b) == z84VarP.c) {
                    ey1Var.I.g.getClass();
                }
                ey1Var.I.g.a(z84VarP.b).getClass();
                jMax = Math.max(jMax, 0L);
                jLongValue = 0;
                j = 0;
                z = true;
            } else {
                j = 0;
                if (dy1Var.c == -9223372036854775807L) {
                    z = true;
                } else {
                    z = false;
                }
            }
        }
        try {
            try {
                if (!ey1Var.f0.a.p()) {
                    v45 v45Var2 = ey1Var.f0;
                    if (pairS == null) {
                        if (v45Var2.e != 1) {
                            ey1Var.m0(4);
                        }
                        ey1Var.O(false, true, false, true);
                    } else {
                        if (z84VarP.equals(v45Var2.b)) {
                            try {
                                l64 l64Var = ey1Var.P.i;
                                if (l64Var == null || !l64Var.e || jLongValue == j) {
                                    jC = jLongValue;
                                } else {
                                    k64 k64Var = l64Var.a;
                                    long j6 = ey1Var.H.l;
                                    if (ey1Var.b0 && j6 != -9223372036854775807L) {
                                        ey1Var.a0.getClass();
                                    }
                                    jC = k64Var.c(jLongValue, ey1Var.Z);
                                }
                                long j7 = jC;
                                if (sq7.c0(jC) == sq7.c0(ey1Var.f0.s) && ((i = (v45Var = ey1Var.f0).e) == 2 || i == 3)) {
                                    j4 = v45Var.s;
                                    z2 = z;
                                    z84VarP = z84VarP;
                                    i2 = 2;
                                    j5 = j4;
                                    jMax = jMax;
                                } else {
                                    j3 = j7;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                z = z;
                                z84VarP = z84VarP;
                                z2 = z;
                                j2 = jLongValue;
                                jMax = jMax;
                                ey1Var.f0 = ey1Var.y(z84VarP, j2, jMax, j2, z2, 2);
                                throw th;
                            }
                        } else {
                            j3 = jLongValue;
                        }
                        try {
                            if (ey1Var.b0) {
                                try {
                                    for (r16 r16Var : ey1Var.x) {
                                        if (r16Var.g() && ((py) r16Var.e).y == 2) {
                                            ey1Var.c0 = true;
                                            break;
                                        }
                                        ey1Var.f0 = ey1Var.y(z84VarP, j2, jMax, j2, z2, 2);
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    z2 = z;
                                    j2 = jLongValue;
                                    jMax = jMax;
                                }
                            }
                            boolean z3 = ey1Var.f0.e == 4;
                            try {
                                n64 n64Var = ey1Var.P;
                                long jX = ey1Var.X(z84VarP, j3, n64Var.i != n64Var.j, z3);
                                z2 = (jLongValue != jX) | z;
                                try {
                                    v45 v45Var3 = ey1Var.f0;
                                    z84 z84Var = z84VarP;
                                    try {
                                        kb7 kb7Var = v45Var3.a;
                                        try {
                                            ey1Var.B0(kb7Var, z84Var, kb7Var, v45Var3.b, jMax, true);
                                            j4 = jX;
                                            i2 = 2;
                                            j5 = j4;
                                            ey1Var = this;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            z84VarP = z84Var;
                                            j2 = jX;
                                            ey1Var.f0 = ey1Var.y(z84VarP, j2, jMax, j2, z2, 2);
                                            throw th;
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        z84VarP = z84Var;
                                        j2 = jX;
                                        ey1Var.f0 = ey1Var.y(z84VarP, j2, jMax, j2, z2, 2);
                                        throw th;
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                jMax = jMax;
                                z2 = z;
                                j2 = jLongValue;
                            }
                        } catch (Throwable th8) {
                            th = th8;
                        }
                    }
                    ey1Var.f0 = ey1Var.y(z84VarP, j4, jMax, j5, z2, i2);
                }
                ey1Var.t0 = dy1Var;
                z2 = z;
                j4 = jLongValue;
                i2 = 2;
                j5 = j4;
                ey1Var = this;
                ey1Var.f0 = ey1Var.y(z84VarP, j4, jMax, j5, z2, i2);
            } catch (Throwable th9) {
                th = th9;
                z2 = z;
                z84VarP = z84VarP;
            }
        } catch (Throwable th10) {
            th = th10;
            z = z;
            z84VarP = z84VarP;
        }
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00f3 */
    public final long X(z84 z84Var, long j, boolean z, boolean z2) {
        n64 n64Var;
        u0();
        boolean z3 = true;
        C0(false, true);
        if (z2 || this.f0.e == 3) {
            m0(2);
        }
        l64 l64Var = this.P.i;
        l64 l64Var2 = l64Var;
        while (l64Var2 != null && !z84Var.equals(l64Var2.g.a)) {
            l64Var2 = l64Var2.m;
        }
        if (z || l64Var != l64Var2 || (l64Var2 != null && l64Var2.p + j < 0)) {
            for (int i = 0; i < this.x.length; i++) {
                i(i);
            }
            this.B0 = -9223372036854775807L;
            if (l64Var2 != null) {
                while (true) {
                    n64Var = this.P;
                    if (n64Var.i == l64Var2) {
                        break;
                    }
                    n64Var.a();
                }
                n64Var.n(l64Var2);
                l64Var2.p = 1000000000000L;
                l(new boolean[this.x.length], this.P.j.e());
                l64Var2.h = true;
            }
        }
        g();
        n64 n64Var2 = this.P;
        if (l64Var2 != null) {
            n64Var2.n(l64Var2);
            if (!l64Var2.e) {
                l64Var2.g = l64Var2.g.b(j);
            } else if (l64Var2.f) {
                if (this.b0 && this.a0.f && !this.f0.a.p() && l64Var2.g.a.equals(this.f0.b)) {
                    long j2 = l64Var2.p + j;
                    boolean z4 = true;
                    for (r16 r16Var : this.x) {
                        if (r16Var.g()) {
                            py pyVarD = r16Var.d(l64Var2);
                            z4 &= pyVarD != null && pyVarD.F(j2);
                        }
                    }
                    if (z4) {
                        k64 k64Var = l64Var2.a;
                        long j3 = this.f0.s;
                        ai6 ai6Var = ai6.c;
                        if (k64Var.c(j3, ai6Var) == l64Var2.a.c(j, ai6Var)) {
                            z3 = false;
                        } else {
                            j = l64Var2.a.k(j);
                            l64Var2.a.t(j - this.J, this.K);
                        }
                    } else {
                        j = l64Var2.a.k(j);
                        l64Var2.a.t(j - this.J, this.K);
                    }
                } else {
                    j = l64Var2.a.k(j);
                    l64Var2.a.t(j - this.J, this.K);
                }
            }
            Q(j, z3);
            C();
        } else {
            n64Var2.b();
            Q(j, true);
        }
        u(false);
        this.E.e(2);
        return j;
    }

    public final void Y(k75 k75Var) {
        k75Var.getClass();
        p57 p57Var = this.E;
        if (k75Var.e != this.G) {
            p57Var.a(15, k75Var).b();
            return;
        }
        synchronized (k75Var) {
        }
        try {
            k75Var.a.c(k75Var.c, k75Var.d);
            k75Var.a(true);
            int i = this.f0.e;
            if (i == 3 || i == 2) {
                p57Var.e(2);
            }
        } catch (Throwable th) {
            k75Var.a(true);
            throw th;
        }
    }

    public final void Z(k75 k75Var) {
        Looper looper = k75Var.e;
        if (looper.getThread().isAlive()) {
            this.N.a(looper, null).c(new lt1(this, k75Var));
        } else {
            q40.I("TAG", "Trying to send message on a dead thread.");
            k75Var.a(false);
        }
    }

    public final void a(zx1 zx1Var, int i) throws Throwable {
        this.g0.e(1);
        q94 q94Var = this.Q;
        if (i == -1) {
            i = ((ArrayList) q94Var.c).size();
        }
        v(q94Var.a(i, zx1Var.a, zx1Var.b), false);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:13:0x0024 */
    /* JADX WARN: Code duplicated, block: B:20:0x003b */
    public final void a0(yn ynVar, boolean z) {
        int i;
        cc1 cc1Var = this.A;
        if (!cc1Var.i.equals(ynVar)) {
            cc1Var.i = ynVar;
            cc1Var.e();
        }
        if (!z) {
            ynVar = null;
        }
        oo ooVar = this.X;
        if (!Objects.equals(ooVar.d, ynVar)) {
            ooVar.d = ynVar;
            if (ynVar != null) {
                int i2 = ynVar.c;
                i = 3;
                switch (i2) {
                    case NotificationsService.SUCCESS_CODE /* 0 */:
                        q40.I("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
                        i = 1;
                        break;
                    case NotificationsService.ERROR_CODE /* 1 */:
                    case 14:
                        i = 1;
                        break;
                    case 2:
                    case 4:
                        i = 2;
                        break;
                    case 3:
                        i = 0;
                        break;
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 13:
                        break;
                    case 11:
                        if (ynVar.a == 1) {
                            i = 2;
                        }
                        break;
                    case 15:
                    default:
                        bv0.t("Unidentified audio usage: ", i2, "AudioFocusManager");
                        i = 0;
                        break;
                    case 16:
                        i = 4;
                        break;
                }
            } else {
                i = 0;
            }
            ooVar.f = i;
            t78.f("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", i == 1 || i == 0);
        }
        v45 v45Var = this.f0;
        boolean z2 = v45Var.l;
        z0(ooVar.c(v45Var.e, z2), v45Var.n, v45Var.m, z2);
    }

    public final void b(k64 k64Var) {
        this.E.a(8, k64Var).b();
    }

    public final void b0(boolean z, fp0 fp0Var) {
        if (this.p0 != z) {
            this.p0 = z;
            if (!z) {
                for (r16 r16Var : this.x) {
                    r16Var.k();
                }
            }
        }
        if (fp0Var != null) {
            fp0Var.c();
        }
    }

    public final void c() {
        for (r16 r16Var : this.x) {
            qg6 qg6Var = this.b0 ? this.a0 : null;
            ((py) r16Var.e).c(18, qg6Var);
            py pyVar = (py) r16Var.f;
            if (pyVar != null) {
                pyVar.c(18, qg6Var);
            }
        }
    }

    public final void c0(zx1 zx1Var) throws Throwable {
        this.g0.e(1);
        int i = zx1Var.c;
        cp6 cp6Var = zx1Var.b;
        ArrayList arrayList = zx1Var.a;
        if (i != -1) {
            this.t0 = new dy1(new r75(arrayList, cp6Var), zx1Var.c, zx1Var.d);
        }
        q94 q94Var = this.Q;
        ArrayList arrayList2 = (ArrayList) q94Var.c;
        q94Var.i(0, arrayList2.size());
        v(q94Var.a(arrayList2.size(), arrayList, cp6Var), false);
    }

    @Override // defpackage.xt7
    public final void d(long j, long j2, ue2 ue2Var, MediaFormat mediaFormat) {
        if (this.c0) {
            p57 p57Var = this.E;
            p57Var.getClass();
            o57 o57VarB = p57.b();
            o57VarB.a = p57Var.a.obtainMessage(37);
            o57VarB.b();
        }
    }

    public final void d0(boolean z) {
        this.i0 = z;
        P();
        if (this.j0) {
            n64 n64Var = this.P;
            if (n64Var.j != n64Var.i) {
                V(true);
                u(false);
            }
        }
    }

    public final boolean e() {
        if (!this.W) {
            return false;
        }
        for (r16 r16Var : this.x) {
            if (r16Var.f()) {
                return true;
            }
        }
        return false;
    }

    public final void e0(b55 b55Var) {
        this.E.d(16);
        ba1 ba1Var = this.L;
        ba1Var.a(b55Var);
        b55 b55VarE = ba1Var.e();
        x(b55VarE, b55VarE.a, true, true);
    }

    public final void f() {
        N();
        V(true);
    }

    public final void f0(ix1 ix1Var) {
        this.A0 = ix1Var;
        kb7 kb7Var = this.f0.a;
        n64 n64Var = this.P;
        n64Var.getClass();
        ix1Var.getClass();
        if (n64Var.q.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < n64Var.q.size(); i++) {
            ((l64) n64Var.q.get(i)).i();
        }
        n64Var.q = arrayList;
        n64Var.m = null;
        n64Var.k();
    }

    public final void g() {
        py pyVar;
        if (this.W && e()) {
            for (r16 r16Var : this.x) {
                int iC = r16Var.c();
                if (r16Var.f()) {
                    int i = r16Var.d;
                    boolean z = i == 4 || i == 2;
                    int i2 = i != 4 ? 0 : 1;
                    if (z) {
                        pyVar = (py) r16Var.e;
                    } else {
                        pyVar = (py) r16Var.f;
                        pyVar.getClass();
                    }
                    r16Var.a(pyVar, this.L);
                    r16Var.i(z);
                    r16Var.d = i2;
                }
                this.s0 -= iC - r16Var.c();
            }
            this.B0 = -9223372036854775807L;
        }
    }

    public final void g0(int i) {
        this.n0 = i;
        kb7 kb7Var = this.f0.a;
        n64 n64Var = this.P;
        n64Var.g = i;
        int iR = n64Var.r(kb7Var);
        if ((iR & 1) != 0) {
            V(true);
        } else if ((iR & 2) != 0) {
            g();
        }
        u(false);
    }

    public final void h(gj6 gj6Var) {
        this.E.a(9, (k64) gj6Var).b();
    }

    public final void h0(boolean z) throws Throwable {
        if (!z) {
            dy1 dy1Var = this.d0;
            p57 p57Var = this.E;
            if (dy1Var != null && this.c0 && !p57Var.a.hasMessages(37)) {
                this.e0++;
            }
            int i = this.e0;
            if (i > 0) {
                this.V.c(new lt1(this, i));
            }
            this.e0 = 0;
            this.c0 = false;
            p57Var.d(37);
            dy1 dy1Var2 = this.d0;
            if (dy1Var2 != null) {
                W(dy1Var2);
                this.d0 = null;
                this.c0 = false;
            }
        }
        this.b0 = z;
        c();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) throws Throwable {
        int i;
        l64 l64Var;
        z84 z84Var;
        l64 l64Var2;
        int i2;
        int i3 = 1000;
        try {
            switch (message.what) {
                case NotificationsService.ERROR_CODE /* 1 */:
                    boolean z = message.arg1 != 0;
                    int i4 = message.arg2;
                    this.g0.e(1);
                    z0(this.X.c(this.f0.e, z), i4 >> 4, i4 & 15, z);
                    break;
                case 2:
                    j();
                    break;
                case 3:
                    W((dy1) message.obj);
                    break;
                case 4:
                    e0((b55) message.obj);
                    break;
                case 5:
                    j0((ai6) message.obj);
                    break;
                case 6:
                    t0(false, true);
                    break;
                case 7:
                    K((fp0) message.obj);
                    return true;
                case 8:
                    w((k64) message.obj);
                    break;
                case 9:
                    s((k64) message.obj);
                    break;
                case 10:
                    N();
                    break;
                case 11:
                    g0(message.arg1);
                    break;
                case 12:
                    k0(message.arg1 != 0);
                    break;
                case 13:
                    b0(message.arg1 != 0, (fp0) message.obj);
                    break;
                case 14:
                    Y((k75) message.obj);
                    break;
                case 15:
                    Z((k75) message.obj);
                    break;
                case 16:
                    b55 b55Var = (b55) message.obj;
                    x(b55Var, b55Var.a, true, false);
                    break;
                case 17:
                    c0((zx1) message.obj);
                    break;
                case 18:
                    a((zx1) message.obj, message.arg1);
                    break;
                case 19:
                    I((ay1) message.obj);
                    break;
                case 20:
                    M(message.arg1, message.arg2, (cp6) message.obj);
                    break;
                case 21:
                    l0((cp6) message.obj);
                    break;
                case 22:
                    H();
                    break;
                case 23:
                    d0(message.arg1 != 0);
                    break;
                case 24:
                default:
                    return false;
                case 25:
                    f();
                    break;
                case 26:
                    N();
                    V(true);
                    break;
                case 27:
                    x0(message.arg1, message.arg2, (List) message.obj);
                    break;
                case 28:
                    f0((ix1) message.obj);
                    break;
                case 29:
                    J();
                    break;
                case 30:
                    Pair pair = (Pair) message.obj;
                    o0(pair.first, (fp0) pair.second);
                    break;
                case 31:
                    a0((yn) message.obj, message.arg1 != 0);
                    break;
                case 32:
                    p0(((Float) message.obj).floatValue());
                    break;
                case 33:
                    q(message.arg1);
                    break;
                case 34:
                    r();
                    break;
                case 35:
                    n0((xt7) message.obj);
                    break;
                case 36:
                    h0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.c0 = false;
                    dy1 dy1Var = this.d0;
                    if (dy1Var != null) {
                        W(dy1Var);
                        this.d0 = null;
                    }
                    break;
                case 38:
                    i0((qg6) message.obj);
                    break;
            }
        } catch (b15 e) {
            boolean z2 = e.x;
            int i5 = e.y;
            if (i5 == 1) {
                i2 = z2 ? 3001 : 3003;
                i3 = i2;
            } else if (i5 == 4) {
                i2 = z2 ? 3002 : 3004;
                i3 = i2;
            }
            t(i3, e);
        } catch (fx1 e2) {
            fx1 e3 = e2;
            int i6 = e3.G;
            n64 n64Var = this.P;
            if (i6 == 1 && (l64Var2 = n64Var.j) != null && e3.L == null) {
                e3 = e3.a(l64Var2.g.a);
            }
            int i7 = e3.G;
            p57 p57Var = this.E;
            if (i7 == 1 && (z84Var = e3.L) != null && A(e3.I, z84Var)) {
                this.C0 = true;
                g();
                l64 l64VarG = n64Var.g();
                l64 l64Var3 = n64Var.i;
                if (l64Var3 != l64VarG) {
                    while (l64Var3 != null) {
                        l64 l64Var4 = l64Var3.m;
                        if (l64Var4 == l64VarG) {
                            break;
                        }
                        l64Var3 = l64Var4;
                    }
                }
                n64Var.n(l64Var3);
                if (this.f0.e != 4) {
                    C();
                    p57Var.e(2);
                }
            } else {
                fx1 fx1Var = this.y0;
                if (fx1Var != null) {
                    fx1Var.addSuppressed(e3);
                    e3 = this.y0;
                }
                if (e3.G == 1 && n64Var.i != n64Var.j) {
                    while (true) {
                        l64Var = n64Var.i;
                        if (l64Var == n64Var.j) {
                            break;
                        }
                        n64Var.a();
                    }
                    t78.n(l64Var);
                    E();
                    m64 m64Var = l64Var.g;
                    z84 z84Var2 = m64Var.a;
                    long j = m64Var.b;
                    this.f0 = y(z84Var2, j, m64Var.c, j, true, 0);
                }
                if (e3.M && (this.y0 == null || (i = e3.x) == 5004 || i == 5003)) {
                    q40.J("ExoPlayerImplInternal", "Recoverable renderer error", e3);
                    if (this.y0 == null) {
                        this.y0 = e3;
                    }
                    o57 o57VarA = p57Var.a(25, e3);
                    Handler handler = p57Var.a;
                    Message message2 = o57VarA.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    o57VarA.a();
                } else {
                    q40.m("ExoPlayerImplInternal", "Playback error", e3);
                    t0(true, false);
                    this.f0 = this.f0.f(e3);
                }
            }
        } catch (RuntimeException e4) {
            fx1 fx1Var2 = new fx1(2, e4, ((e4 instanceof IllegalStateException) || (e4 instanceof IllegalArgumentException)) ? 1004 : 1000);
            q40.m("ExoPlayerImplInternal", "Playback error", fx1Var2);
            t0(true, false);
            this.f0 = this.f0.f(fx1Var2);
        } catch (pz e5) {
            t(1002, e5);
        } catch (sm1 e6) {
            t(e6.x, e6);
        } catch (z21 e7) {
            t(e7.x, e7);
        } catch (IOException e8) {
            t(2000, e8);
        }
        E();
        return true;
    }

    public final void i(int i) {
        r16[] r16VarArr = this.x;
        int iC = r16VarArr[i].c();
        r16 r16Var = r16VarArr[i];
        py pyVar = (py) r16Var.e;
        ba1 ba1Var = this.L;
        r16Var.a(pyVar, ba1Var);
        py pyVar2 = (py) r16Var.f;
        if (pyVar2 != null) {
            boolean z = (pyVar2.E == 0 || r16Var.d == 3) ? false : true;
            r16Var.a(pyVar2, ba1Var);
            r16Var.i(false);
            if (z) {
                py pyVar3 = (py) r16Var.e;
                pyVar2.getClass();
                pyVar2.c(17, pyVar3);
            }
        }
        r16Var.d = 0;
        G(i, false);
        this.s0 -= iC;
    }

    public final void i0(qg6 qg6Var) {
        this.a0 = qg6Var;
        c();
    }

    /* JADX WARN: Code duplicated, block: B:118:0x01f2 */
    /* JADX WARN: Code duplicated, block: B:128:0x0215 */
    /* JADX WARN: Code duplicated, block: B:130:0x021b */
    /* JADX WARN: Code duplicated, block: B:132:0x0225 */
    /* JADX WARN: Code duplicated, block: B:134:0x0229 */
    /* JADX WARN: Code duplicated, block: B:140:0x023b */
    /* JADX WARN: Code duplicated, block: B:149:0x0258 */
    /* JADX WARN: Code duplicated, block: B:152:0x025e */
    /* JADX WARN: Code duplicated, block: B:154:0x0266 */
    /* JADX WARN: Code duplicated, block: B:172:0x02b6 */
    /* JADX WARN: Code duplicated, block: B:178:0x02c6 */
    /* JADX WARN: Code duplicated, block: B:185:0x02d2 */
    /* JADX WARN: Code duplicated, block: B:188:0x02d9 */
    /* JADX WARN: Code duplicated, block: B:207:0x026c */
    /* JADX WARN: Code duplicated, block: B:209:0x0269 */
    /* JADX WARN: Code duplicated, block: B:213:0x022c */
    /* JADX WARN: Code duplicated, block: B:43:0x00b7 */
    /* JADX WARN: Code duplicated, block: B:93:0x015b */
    /* JADX WARN: Instruction removed from duplicated block: B:130:0x021b, please report this as an issue */
    public final void j() {
        boolean z;
        boolean z2;
        boolean z3;
        l64 l64Var;
        w91 w91Var;
        long j;
        long j2;
        int i;
        boolean zJ;
        boolean z4;
        v45 v45Var;
        int i2;
        int i3;
        r16[] r16VarArr;
        v45 v45Var2;
        this.N.getClass();
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.E.d(2);
        if (!this.Y) {
            y0();
        }
        int i4 = this.f0.e;
        if (i4 == 1 || i4 == 4) {
            return;
        }
        if (this.Y) {
            y0();
        }
        l64 l64Var2 = this.P.i;
        if (l64Var2 == null) {
            U(jUptimeMillis);
            return;
        }
        Trace.beginSection("doSomeWork");
        A0();
        if (l64Var2.e) {
            this.N.getClass();
            this.v0 = sq7.O(SystemClock.elapsedRealtime());
            l64Var2.a.t(this.f0.s - this.J, this.K);
            z = true;
            z2 = true;
            int i5 = 0;
            while (true) {
                r16[] r16VarArr2 = this.x;
                if (i5 >= r16VarArr2.length) {
                    break;
                }
                r16 r16Var = r16VarArr2[i5];
                if (r16Var.c() == 0) {
                    G(i5, false);
                } else {
                    long j3 = this.u0;
                    long j4 = this.v0;
                    py pyVar = (py) r16Var.f;
                    py pyVar2 = (py) r16Var.e;
                    if (r16.h(pyVar2)) {
                        pyVar2.z(j3, j4);
                    }
                    if (pyVar != null && pyVar.E != 0) {
                        pyVar.z(j3, j4);
                    }
                    if (z) {
                        py pyVar3 = (py) r16Var.f;
                        py pyVar4 = (py) r16Var.e;
                        boolean zM = r16.h(pyVar4) ? pyVar4.m() : true;
                        if (pyVar3 != null && pyVar3.E != 0) {
                            zM &= pyVar3.m();
                        }
                        if (zM) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    py pyVarD = r16Var.d(l64Var2);
                    boolean z5 = pyVarD == null || pyVarD.l() || pyVarD.o() || pyVarD.m();
                    G(i5, z5);
                    z2 = z2 && z5;
                    if (!z5) {
                        F(i5);
                    }
                }
                i5++;
            }
        } else {
            l64Var2.a.i();
            z = true;
            z2 = true;
        }
        long j5 = l64Var2.g.e;
        boolean z6 = z && l64Var2.e && (j5 == -9223372036854775807L || j5 <= this.f0.s);
        if (z6 && this.j0) {
            this.j0 = false;
            int i6 = this.f0.n;
            this.g0.e(0);
            z0(this.X.c(this.f0.e, false), i6, 5, false);
        }
        if (!z6 || !l64Var2.g.j) {
            v45 v45Var3 = this.f0;
            if (v45Var3.e == 2) {
                n64 n64Var = this.P;
                if (this.s0 == 0) {
                    zJ = B();
                } else if (!z2) {
                    zJ = false;
                } else if (v45Var3.g) {
                    l64 l64Var3 = n64Var.i;
                    long j6 = r0(v45Var3.a, l64Var3.g.a) ? this.R.h : -9223372036854775807L;
                    l64 l64Var4 = n64Var.l;
                    boolean z7 = l64Var4.g() && l64Var4.g.j;
                    boolean z8 = l64Var4.g.a.b() && !l64Var4.e;
                    if (z7 || z8) {
                        zJ = true;
                    } else {
                        long jP = p(l64Var4.d());
                        yt3 yt3Var = this.C;
                        g75 g75Var = this.T;
                        kb7 kb7Var = this.f0.a;
                        z84 z84Var = l64Var3.g.a;
                        float f = this.L.e().a;
                        boolean z9 = this.f0.l;
                        zJ = yt3Var.j(new xt3(g75Var, kb7Var, z84Var, jP, f, this.k0, j6));
                    }
                } else {
                    zJ = true;
                }
                if (zJ) {
                    m0(3);
                    this.y0 = null;
                    if (q0()) {
                        C0(false, false);
                        ba1 ba1Var = this.L;
                        z3 = true;
                        ba1Var.C = true;
                        ba1Var.x.c();
                        s0();
                    }
                } else {
                    z3 = true;
                    if (this.f0.e == 3 && (this.s0 != 0 ? !z2 : !B())) {
                        C0(q0(), false);
                        m0(2);
                        if (this.k0) {
                            for (l64Var = this.P.i; l64Var != null; l64Var = l64Var.m) {
                                for (jy1 jy1Var : (jy1[]) l64Var.o.A) {
                                    if (jy1Var != null) {
                                        jy1Var.r();
                                    }
                                }
                            }
                            w91Var = this.R;
                            j = w91Var.h;
                            if (j != -9223372036854775807L) {
                                long j7 = j + w91Var.b;
                                w91Var.h = j7;
                                j2 = w91Var.g;
                                if (j2 != -9223372036854775807L && j7 > j2) {
                                    w91Var.h = j2;
                                }
                                w91Var.l = -9223372036854775807L;
                            }
                        }
                        u0();
                    }
                }
            } else {
                z3 = true;
                if (this.f0.e == 3) {
                    C0(q0(), false);
                    m0(2);
                    if (this.k0) {
                        while (l64Var != null) {
                            while (i < r10) {
                                if (jy1Var != null) {
                                    jy1Var.r();
                                }
                            }
                        }
                        w91Var = this.R;
                        j = w91Var.h;
                        if (j != -9223372036854775807L) {
                            long j8 = j + w91Var.b;
                            w91Var.h = j8;
                            j2 = w91Var.g;
                            if (j2 != -9223372036854775807L) {
                                w91Var.h = j2;
                            }
                            w91Var.l = -9223372036854775807L;
                        }
                    }
                    u0();
                }
            }
            if (this.f0.e == 2) {
                i3 = 0;
                while (true) {
                    r16VarArr = this.x;
                    if (i3 < r16VarArr.length) {
                        break;
                    }
                    if (r16VarArr[i3].d(l64Var2) != null) {
                        F(i3);
                    }
                    i3++;
                }
                v45Var2 = this.f0;
                if (v45Var2.g && v45Var2.r < 500000 && z(this.P.l) && q0()) {
                    long j9 = this.z0;
                    j57 j57Var = this.N;
                    if (j9 == -9223372036854775807L) {
                        j57Var.getClass();
                        this.z0 = SystemClock.elapsedRealtime();
                    } else {
                        j57Var.getClass();
                        if (SystemClock.elapsedRealtime() - this.z0 >= 4000) {
                            throw new c27(0, 4000);
                        }
                    }
                } else {
                    this.z0 = -9223372036854775807L;
                }
            } else {
                this.z0 = -9223372036854775807L;
            }
            if (q0() || this.f0.e != 3) {
                z4 = false;
            } else {
                z4 = z3;
            }
            if (this.r0 || !this.q0 || !z4) {
                z3 = false;
            }
            v45Var = this.f0;
            if (v45Var.p != z3) {
                this.f0 = v45Var.i(z3);
            }
            this.q0 = false;
            if (!z3 && (i2 = this.f0.e) != 4 && (z4 || i2 == 2 || (i2 == 3 && this.s0 != 0))) {
                U(jUptimeMillis);
            }
            Trace.endSection();
        }
        m0(4);
        u0();
        z3 = true;
        if (this.f0.e == 2) {
            i3 = 0;
            while (true) {
                r16VarArr = this.x;
                if (i3 < r16VarArr.length) {
                    break;
                    break;
                } else {
                    if (r16VarArr[i3].d(l64Var2) != null) {
                        F(i3);
                    }
                    i3++;
                }
            }
            v45Var2 = this.f0;
            if (v45Var2.g) {
                this.z0 = -9223372036854775807L;
            } else {
                this.z0 = -9223372036854775807L;
            }
        } else {
            this.z0 = -9223372036854775807L;
        }
        if (q0()) {
            z4 = false;
        } else {
            z4 = false;
        }
        if (this.r0) {
            z3 = false;
        } else {
            z3 = false;
        }
        v45Var = this.f0;
        if (v45Var.p != z3) {
            this.f0 = v45Var.i(z3);
        }
        this.q0 = false;
        if (!z3) {
            U(jUptimeMillis);
        }
        Trace.endSection();
    }

    public final void j0(ai6 ai6Var) {
        this.Z = ai6Var;
    }

    public final void k(l64 l64Var, int i, boolean z, long j) {
        r16 r16Var = this.x[i];
        boolean zG = r16Var.g();
        py pyVar = (py) r16Var.e;
        if (zG) {
            return;
        }
        boolean z2 = l64Var == this.P.i;
        wd7 wd7Var = l64Var.o;
        q16 q16Var = ((q16[]) wd7Var.z)[i];
        jy1 jy1Var = ((jy1[]) wd7Var.A)[i];
        boolean z3 = q0() && this.f0.e == 3;
        boolean z4 = !z && z3;
        this.s0++;
        tc6 tc6Var = l64Var.c[i];
        long j2 = l64Var.p;
        z84 z84Var = l64Var.g.a;
        py pyVar2 = (py) r16Var.f;
        int length = jy1Var != null ? jy1Var.length() : 0;
        ue2[] ue2VarArr = new ue2[length];
        for (int i2 = 0; i2 < length; i2++) {
            jy1Var.getClass();
            ue2VarArr[i2] = jy1Var.h(i2);
        }
        int i3 = r16Var.d;
        ba1 ba1Var = this.L;
        if (i3 == 0 || i3 == 2 || i3 == 4) {
            r16Var.a = true;
            t78.s(pyVar.E == 0);
            pyVar.A = q16Var;
            pyVar.N = z84Var;
            pyVar.E = 1;
            pyVar.q(z4, z2);
            pyVar.A(ue2VarArr, tc6Var, j, j2, z84Var);
            pyVar.B(z4, true, j);
            ba1Var.b(pyVar);
        } else {
            r16Var.b = true;
            pyVar2.getClass();
            t78.s(pyVar2.E == 0);
            pyVar2.A = q16Var;
            pyVar2.N = z84Var;
            pyVar2.E = 1;
            pyVar2.q(z4, z2);
            pyVar2.A(ue2VarArr, tc6Var, j, j2, z84Var);
            pyVar2.B(z4, true, j);
            ba1Var.b(pyVar2);
        }
        yx1 yx1Var = new yx1(this);
        py pyVarD = r16Var.d(l64Var);
        pyVarD.getClass();
        pyVarD.c(11, yx1Var);
        if (z3 && z2) {
            r16Var.m();
        }
    }

    public final void k0(boolean z) {
        this.o0 = z;
        kb7 kb7Var = this.f0.a;
        n64 n64Var = this.P;
        n64Var.h = z;
        int iR = n64Var.r(kb7Var);
        if ((iR & 1) != 0) {
            V(true);
        } else if ((iR & 2) != 0) {
            g();
        }
        u(false);
    }

    public final void l(boolean[] zArr, long j) {
        r16[] r16VarArr;
        ey1 ey1Var;
        long j2;
        l64 l64Var = this.P.j;
        wd7 wd7Var = l64Var.o;
        int i = 0;
        while (true) {
            r16VarArr = this.x;
            if (i >= r16VarArr.length) {
                break;
            }
            if (!wd7Var.u(i)) {
                r16VarArr[i].k();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < r16VarArr.length) {
            if (wd7Var.u(i2) && r16VarArr[i2].d(l64Var) == null) {
                ey1Var = this;
                j2 = j;
                ey1Var.k(l64Var, i2, zArr[i2], j2);
            } else {
                ey1Var = this;
                j2 = j;
            }
            i2++;
            this = ey1Var;
            j = j2;
        }
    }

    public final void l0(cp6 cp6Var) throws Throwable {
        this.g0.e(1);
        q94 q94Var = this.Q;
        int size = ((ArrayList) q94Var.c).size();
        if (cp6Var.b.length != size) {
            cp6Var = new cp6(new Random(cp6Var.a.nextLong())).a(0, size);
        }
        q94Var.k = cp6Var;
        v(q94Var.c(), false);
    }

    public final long m(kb7 kb7Var, Object obj, long j) {
        hb7 hb7Var = this.I;
        int i = kb7Var.g(obj, hb7Var).c;
        jb7 jb7Var = this.H;
        kb7Var.n(i, jb7Var);
        if (jb7Var.e != -9223372036854775807L && jb7Var.a() && jb7Var.h) {
            return sq7.O(sq7.A(jb7Var.f) - jb7Var.e) - (j + hb7Var.e);
        }
        return -9223372036854775807L;
    }

    public final void m0(int i) {
        v45 v45Var = this.f0;
        if (v45Var.e != i) {
            if (i != 2) {
                this.z0 = -9223372036854775807L;
            }
            if (i != 3 && v45Var.p) {
                this.f0 = v45Var.i(false);
            }
            this.f0 = this.f0.h(i);
        }
    }

    public final long n(l64 l64Var) {
        if (l64Var == null) {
            return 0L;
        }
        long jMax = l64Var.p;
        if (!l64Var.e) {
            return jMax;
        }
        int i = 0;
        while (true) {
            r16[] r16VarArr = this.x;
            if (i >= r16VarArr.length) {
                return jMax;
            }
            if (r16VarArr[i].d(l64Var) != null) {
                py pyVarD = r16VarArr[i].d(l64Var);
                Objects.requireNonNull(pyVarD);
                long j = pyVarD.J;
                if (j == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                jMax = Math.max(j, jMax);
            }
            i++;
        }
    }

    public final void n0(xt7 xt7Var) {
        for (r16 r16Var : this.x) {
            py pyVar = (py) r16Var.e;
            int i = pyVar.y;
            if (i == 2 || i == 4) {
                pyVar.c(7, xt7Var);
                py pyVar2 = (py) r16Var.f;
                if (pyVar2 != null) {
                    pyVar2.c(7, xt7Var);
                }
            }
        }
    }

    public final Pair o(kb7 kb7Var) {
        long j = 0;
        if (kb7Var.p()) {
            return Pair.create(v45.u, 0L);
        }
        int iA = kb7Var.a(this.o0);
        Pair pairI = kb7Var.i(this.H, this.I, iA, -9223372036854775807L);
        z84 z84VarP = this.P.p(kb7Var, pairI.first, 0L);
        long jLongValue = ((Long) pairI.second).longValue();
        if (z84VarP.b()) {
            Object obj = z84VarP.a;
            hb7 hb7Var = this.I;
            kb7Var.g(obj, hb7Var);
            if (z84VarP.c == hb7Var.e(z84VarP.b)) {
                hb7Var.g.getClass();
            }
        } else {
            j = jLongValue;
        }
        return Pair.create(z84VarP, Long.valueOf(j));
    }

    public final void o0(Object obj, fp0 fp0Var) {
        for (r16 r16Var : this.x) {
            py pyVar = (py) r16Var.e;
            if (pyVar.y == 2) {
                int i = r16Var.d;
                if (i == 4 || i == 1) {
                    py pyVar2 = (py) r16Var.f;
                    pyVar2.getClass();
                    pyVar2.c(1, obj);
                } else {
                    pyVar.c(1, obj);
                }
            }
        }
        int i2 = this.f0.e;
        if (i2 == 3 || i2 == 2) {
            this.E.e(2);
        }
        if (fp0Var != null) {
            fp0Var.c();
        }
    }

    public final long p(long j) {
        l64 l64Var = this.P.l;
        if (l64Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.u0 - l64Var.p));
    }

    public final void p0(float f) {
        this.D0 = f;
        float f2 = f * this.X.g;
        for (r16 r16Var : this.x) {
            py pyVar = (py) r16Var.e;
            if (pyVar.y == 1) {
                pyVar.c(2, Float.valueOf(f2));
                py pyVar2 = (py) r16Var.f;
                if (pyVar2 != null) {
                    pyVar2.c(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void q(int i) {
        v45 v45Var = this.f0;
        z0(i, v45Var.n, v45Var.m, v45Var.l);
    }

    public final boolean q0() {
        v45 v45Var = this.f0;
        return v45Var.l && v45Var.n == 0;
    }

    public final void r() {
        p0(this.D0);
    }

    public final boolean r0(kb7 kb7Var, z84 z84Var) {
        if (z84Var.b() || kb7Var.p()) {
            return false;
        }
        int i = kb7Var.g(z84Var.a, this.I).c;
        jb7 jb7Var = this.H;
        kb7Var.n(i, jb7Var);
        return jb7Var.a() && jb7Var.h && jb7Var.e != -9223372036854775807L;
    }

    public final void s(k64 k64Var) {
        n64 n64Var = this.P;
        l64 l64Var = n64Var.l;
        if (l64Var != null && l64Var.a == k64Var) {
            n64Var.m(this.u0);
            C();
            return;
        }
        l64 l64Var2 = n64Var.m;
        if (l64Var2 == null || l64Var2.a != k64Var) {
            return;
        }
        D();
    }

    public final void s0() {
        l64 l64Var = this.P.i;
        if (l64Var == null) {
            return;
        }
        wd7 wd7Var = l64Var.o;
        int i = 0;
        while (true) {
            r16[] r16VarArr = this.x;
            if (i >= r16VarArr.length) {
                return;
            }
            if (wd7Var.u(i)) {
                r16VarArr[i].m();
            }
            i++;
        }
    }

    public final void t(int i, IOException iOException) {
        fx1 fx1Var = new fx1(0, iOException, i);
        l64 l64Var = this.P.i;
        if (l64Var != null) {
            fx1Var = fx1Var.a(l64Var.g.a);
        }
        q40.m("ExoPlayerImplInternal", "Playback error", fx1Var);
        t0(false, false);
        this.f0 = this.f0.f(fx1Var);
    }

    public final void t0(boolean z, boolean z2) {
        O(z || !this.p0, false, true, false);
        this.g0.e(z2 ? 1 : 0);
        this.C.e(this.T);
        this.X.c(1, this.f0.l);
        m0(1);
    }

    public final void u(boolean z) {
        l64 l64Var = this.P.l;
        z84 z84Var = l64Var == null ? this.f0.b : l64Var.g.a;
        boolean zEquals = this.f0.k.equals(z84Var);
        if (!zEquals) {
            this.f0 = this.f0.c(z84Var);
        }
        v45 v45Var = this.f0;
        v45Var.q = l64Var == null ? v45Var.s : l64Var.d();
        v45 v45Var2 = this.f0;
        v45Var2.r = p(v45Var2.q);
        if ((!zEquals || z) && l64Var != null && l64Var.e) {
            w0(l64Var.g.a, l64Var.n, l64Var.o);
        }
    }

    public final void u0() {
        ba1 ba1Var = this.L;
        ba1Var.C = false;
        py6 py6Var = ba1Var.x;
        if (py6Var.z) {
            py6Var.b(py6Var.f());
            py6Var.z = false;
        }
        for (r16 r16Var : this.x) {
            py pyVar = (py) r16Var.f;
            py pyVar2 = (py) r16Var.e;
            if (r16.h(pyVar2)) {
                r16.b(pyVar2);
            }
            if (pyVar != null && pyVar.E != 0) {
                r16.b(pyVar);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:113:0x024e */
    /* JADX WARN: Code duplicated, block: B:115:0x0254 */
    /* JADX WARN: Code duplicated, block: B:117:0x025b */
    /* JADX WARN: Code duplicated, block: B:119:0x0265 */
    /* JADX WARN: Code duplicated, block: B:121:0x0271 */
    /* JADX WARN: Code duplicated, block: B:122:0x0273 */
    /* JADX WARN: Code duplicated, block: B:223:0x03c8 */
    /* JADX WARN: Code duplicated, block: B:224:0x03ca */
    /* JADX WARN: Code duplicated, block: B:229:0x03df */
    /* JADX WARN: Code duplicated, block: B:231:0x03e9 */
    /* JADX WARN: Code duplicated, block: B:237:0x03fe */
    /* JADX WARN: Code duplicated, block: B:239:0x0401 */
    /* JADX WARN: Code duplicated, block: B:240:0x0403 */
    /* JADX WARN: Code duplicated, block: B:243:0x040f */
    /* JADX WARN: Code duplicated, block: B:245:0x0415 */
    /* JADX WARN: Code duplicated, block: B:249:0x0436 */
    /* JADX WARN: Code duplicated, block: B:256:0x045a */
    /* JADX WARN: Code duplicated, block: B:257:0x045c */
    /* JADX WARN: Code duplicated, block: B:260:0x0467 */
    /* JADX WARN: Code duplicated, block: B:262:0x046f */
    /* JADX WARN: Code duplicated, block: B:264:0x0479 */
    /* JADX WARN: Code duplicated, block: B:270:0x048e */
    /* JADX WARN: Code duplicated, block: B:272:0x0491 */
    /* JADX WARN: Code duplicated, block: B:273:0x0493 */
    /* JADX WARN: Code duplicated, block: B:276:0x049f */
    /* JADX WARN: Code duplicated, block: B:278:0x04a5 */
    /* JADX WARN: Code duplicated, block: B:282:0x04c6 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10, types: [int] */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13, types: [int] */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15, types: [kb7] */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v7, types: [long] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9, types: [dy1] */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v10 */
    /* JADX WARN: Type inference failed for: r20v11 */
    /* JADX WARN: Type inference failed for: r20v12 */
    /* JADX WARN: Type inference failed for: r20v16 */
    /* JADX WARN: Type inference failed for: r20v20 */
    /* JADX WARN: Type inference failed for: r20v21 */
    /* JADX WARN: Type inference failed for: r20v23 */
    /* JADX WARN: Type inference failed for: r20v24 */
    /* JADX WARN: Type inference failed for: r20v25 */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r20v6 */
    /* JADX WARN: Type inference failed for: r20v8 */
    /* JADX WARN: Type inference failed for: r20v9 */
    /* JADX WARN: Type inference failed for: r22v10 */
    /* JADX WARN: Type inference failed for: r22v11 */
    /* JADX WARN: Type inference failed for: r22v12 */
    /* JADX WARN: Type inference failed for: r22v13 */
    /* JADX WARN: Type inference failed for: r22v14 */
    /* JADX WARN: Type inference failed for: r22v15, types: [long] */
    /* JADX WARN: Type inference failed for: r22v16 */
    /* JADX WARN: Type inference failed for: r22v17 */
    /* JADX WARN: Type inference failed for: r22v19 */
    /* JADX WARN: Type inference failed for: r22v23 */
    /* JADX WARN: Type inference failed for: r22v24 */
    /* JADX WARN: Type inference failed for: r22v25 */
    /* JADX WARN: Type inference failed for: r22v26 */
    /* JADX WARN: Type inference failed for: r22v27 */
    /* JADX WARN: Type inference failed for: r22v28 */
    /* JADX WARN: Type inference failed for: r22v29 */
    /* JADX WARN: Type inference failed for: r22v30 */
    /* JADX WARN: Type inference failed for: r22v31 */
    /* JADX WARN: Type inference failed for: r22v32 */
    /* JADX WARN: Type inference failed for: r22v6 */
    /* JADX WARN: Type inference failed for: r22v7 */
    /* JADX WARN: Type inference failed for: r22v8, types: [long] */
    /* JADX WARN: Type inference failed for: r22v9 */
    /* JADX WARN: Type inference failed for: r24v1 */
    /* JADX WARN: Type inference failed for: r24v11 */
    /* JADX WARN: Type inference failed for: r24v12 */
    /* JADX WARN: Type inference failed for: r24v13 */
    /* JADX WARN: Type inference failed for: r24v14 */
    /* JADX WARN: Type inference failed for: r24v15 */
    /* JADX WARN: Type inference failed for: r24v16 */
    /* JADX WARN: Type inference failed for: r24v17 */
    /* JADX WARN: Type inference failed for: r24v18 */
    /* JADX WARN: Type inference failed for: r24v19 */
    /* JADX WARN: Type inference failed for: r24v2 */
    /* JADX WARN: Type inference failed for: r24v20 */
    /* JADX WARN: Type inference failed for: r24v21 */
    /* JADX WARN: Type inference failed for: r24v22 */
    /* JADX WARN: Type inference failed for: r24v23 */
    /* JADX WARN: Type inference failed for: r24v24 */
    /* JADX WARN: Type inference failed for: r24v25 */
    /* JADX WARN: Type inference failed for: r24v3 */
    /* JADX WARN: Type inference failed for: r24v4 */
    /* JADX WARN: Type inference failed for: r24v5 */
    /* JADX WARN: Type inference failed for: r24v6 */
    /* JADX WARN: Type inference failed for: r24v7 */
    /* JADX WARN: Type inference failed for: r2v10, types: [kb7] */
    /* JADX WARN: Type inference failed for: r2v15, types: [v45] */
    /* JADX WARN: Type inference failed for: r2v22, types: [n64] */
    /* JADX WARN: Type inference failed for: r2v33, types: [n64] */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r43v0, types: [ey1] */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r4v42 */
    /* JADX WARN: Type inference failed for: r4v43 */
    /* JADX WARN: Type inference failed for: r4v44 */
    /* JADX WARN: Type inference failed for: r4v55 */
    /* JADX WARN: Type inference failed for: r4v56 */
    /* JADX WARN: Type inference failed for: r4v57 */
    /* JADX WARN: Type inference failed for: r4v58 */
    /* JADX WARN: Type inference failed for: r4v59 */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r4v62 */
    /* JADX WARN: Type inference failed for: r4v63 */
    /* JADX WARN: Type inference failed for: r4v64 */
    /* JADX WARN: Type inference failed for: r4v65 */
    /* JADX WARN: Type inference failed for: r4v66 */
    /* JADX WARN: Type inference failed for: r4v67 */
    /* JADX WARN: Type inference failed for: r4v68 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v39, types: [long] */
    /* JADX WARN: Type inference failed for: r5v43 */
    /* JADX WARN: Type inference failed for: r5v44 */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v49 */
    /* JADX WARN: Type inference failed for: r5v51, types: [long] */
    /* JADX WARN: Type inference failed for: r5v56 */
    /* JADX WARN: Type inference failed for: r5v57 */
    /* JADX WARN: Type inference failed for: r5v58 */
    /* JADX WARN: Type inference failed for: r5v59 */
    /* JADX WARN: Type inference failed for: r5v60 */
    /* JADX WARN: Type inference failed for: r5v61 */
    /* JADX WARN: Type inference failed for: r5v62 */
    /* JADX WARN: Type inference failed for: r5v63 */
    /* JADX WARN: Type inference failed for: r5v64 */
    /* JADX WARN: Type inference failed for: r5v65 */
    /* JADX WARN: Type inference failed for: r5v66 */
    /* JADX WARN: Type inference failed for: r6v38 */
    /* JADX WARN: Type inference failed for: r6v39, types: [long] */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14, types: [long] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v21, types: [kb7] */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [int] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public final void v(kb7 kb7Var, boolean z) throws Throwable {
        z84 z84Var;
        int i;
        long j;
        jb7 jb7Var;
        int iA;
        long jK;
        long j2;
        boolean z2;
        boolean z3;
        boolean z4;
        int iA2;
        boolean z5;
        boolean z6;
        long j3;
        ?? r4;
        kb7 kb7Var2;
        ?? r5;
        ?? r6;
        ?? r7;
        kb7 kb7Var3;
        long jLongValue;
        long j4;
        ?? r8;
        long j5;
        long j6;
        ?? r9;
        long j7;
        long j8;
        int i2;
        int i3;
        int i4;
        long j9;
        long jMin;
        long j10;
        ?? r10;
        cy1 cy1Var;
        int i5;
        boolean z7;
        long jLongValue2;
        boolean z8;
        boolean z9;
        boolean z10;
        long j11;
        ?? r24;
        ?? r22;
        ?? r20;
        ?? r11;
        kb7 kb7Var4;
        Throwable th;
        ?? r12;
        z84 z84Var2;
        ?? r23;
        ?? r13;
        ?? r21;
        ?? r25;
        long j12;
        z84 z84Var3;
        Object obj;
        ?? r14;
        long j13;
        ?? r15;
        char c;
        ?? r26;
        ?? r27;
        ?? r28;
        ?? r16;
        ?? r17;
        kb7 kb7Var5;
        l64 l64Var;
        ?? r29;
        ?? r210;
        boolean z11;
        dy1 dy1Var;
        long j14;
        z84 z84Var4;
        Object obj2;
        boolean z12;
        long j15;
        ?? r18;
        ?? r211;
        ?? r212;
        v45 v45Var = this.f0;
        dy1 dy1Var2 = this.t0;
        n64 n64Var = this.P;
        int i6 = this.n0;
        boolean z13 = this.o0;
        jb7 jb7Var2 = this.H;
        hb7 hb7Var = this.I;
        if (kb7Var.p()) {
            r20 = 0;
            r24 = 0;
            kb7Var4 = kb7Var;
            cy1Var = new cy1(v45.u, 0L, -9223372036854775807L, false, true, false);
            r22 = 0;
            r11 = i6;
            r24 = z13;
        } else {
            z84 z84Var5 = v45Var.b;
            Object obj3 = z84Var5.a;
            kb7 kb7Var6 = v45Var.a;
            boolean zP = kb7Var6.p();
            boolean z14 = zP || kb7Var6.g(z84Var5.a, hb7Var).f;
            long j16 = (v45Var.b.b() || z14) ? v45Var.c : v45Var.s;
            long j17 = j16;
            if (dy1Var2 != null) {
                z84Var = z84Var5;
                i = -1;
                j = 1;
                kb7 kb7Var7 = kb7Var;
                Pair pairS = S(kb7Var7, dy1Var2, true, i6, z13, jb7Var2, hb7Var);
                if (pairS == null) {
                    iA = kb7Var7.a(z13);
                    j11 = j17;
                    z10 = true;
                    z8 = false;
                    z9 = false;
                } else {
                    long j18 = dy1Var2.c;
                    Object obj4 = pairS.first;
                    if (j18 == -9223372036854775807L) {
                        iA = kb7Var7.g(obj4, hb7Var).c;
                        jLongValue2 = j17;
                        z7 = false;
                    } else {
                        obj3 = obj4;
                        iA = -1;
                        z7 = true;
                        jLongValue2 = ((Long) pairS.second).longValue();
                    }
                    z8 = v45Var.e == 4;
                    z9 = z7;
                    z10 = false;
                    j11 = jLongValue2;
                }
                z3 = z10;
                z2 = z8;
                z4 = z9;
                long j19 = j11;
                jb7Var = jb7Var2;
                j2 = j19;
                kb7Var3 = kb7Var7;
                r7 = pairS;
            } else {
                z84Var = z84Var5;
                i = -1;
                j = 1;
                kb7 kb7Var8 = kb7Var;
                if (v45Var.a.p()) {
                    iA = kb7Var8.a(z13);
                    jb7Var = jb7Var2;
                    r6 = i6;
                    r5 = r6;
                    z2 = false;
                    z6 = false;
                    kb7Var2 = kb7Var8;
                    r4 = r5;
                    j3 = j16;
                    z4 = false;
                    kb7Var3 = kb7Var2;
                    r7 = r4;
                    j2 = j3;
                    z3 = z6;
                } else if (kb7Var8.b(obj3) == -1) {
                    int iT = T(jb7Var2, hb7Var, i6, z13, obj3, v45Var.a, kb7Var8);
                    jb7Var = jb7Var2;
                    kb7 kb7Var9 = kb7Var8;
                    hb7Var = hb7Var;
                    if (iT == -1) {
                        iA2 = kb7Var9.a(z13);
                        z5 = true;
                    } else {
                        iA2 = iT;
                        z5 = false;
                    }
                    z6 = z5;
                    obj3 = obj3;
                    iA = iA2;
                    j3 = j17;
                    z2 = false;
                    kb7Var2 = kb7Var9;
                    r4 = z5;
                    z4 = false;
                    kb7Var3 = kb7Var2;
                    r7 = r4;
                    j2 = j3;
                    z3 = z6;
                } else {
                    jb7Var = jb7Var2;
                    int i7 = (j17 > (-9223372036854775807L) ? 1 : (j17 == (-9223372036854775807L) ? 0 : -1));
                    if (i7 == 0) {
                        hb7 hb7VarG = kb7Var8.g(obj3, hb7Var);
                        obj3 = obj3;
                        iA = hb7VarG.c;
                        r6 = hb7VarG;
                        r5 = r6;
                        z2 = false;
                        z6 = false;
                        kb7Var2 = kb7Var8;
                        r4 = r5;
                        j3 = j16;
                        z4 = false;
                        kb7Var3 = kb7Var2;
                        r7 = r4;
                        j2 = j3;
                        z3 = z6;
                    } else if (z14) {
                        v45Var.a.g(z84Var.a, hb7Var);
                        if (v45Var.a.m(hb7Var.c, jb7Var, 0L).m == v45Var.a.b(z84Var.a)) {
                            Pair pairI = kb7Var8.i(jb7Var, hb7Var, kb7Var8.g(obj3, hb7Var).c, j17 + hb7Var.e);
                            obj3 = pairI.first;
                            jK = ((Long) pairI.second).longValue();
                        } else if (kb7Var8.g(obj3, hb7Var).d != -9223372036854775807L) {
                            obj3 = obj3;
                            jK = sq7.k(j17, 0L, hb7Var.d - 1);
                        } else {
                            obj3 = obj3;
                            jK = j17;
                        }
                        j2 = jK;
                        iA = -1;
                        i = -1;
                        z2 = false;
                        z3 = false;
                        z4 = true;
                        kb7Var3 = kb7Var8;
                        r7 = jK;
                    } else {
                        obj3 = obj3;
                        iA = -1;
                        i = -1;
                        r5 = i7;
                        z2 = false;
                        z6 = false;
                        kb7Var2 = kb7Var8;
                        r4 = r5;
                        j3 = j16;
                        z4 = false;
                        kb7Var3 = kb7Var2;
                        r7 = r4;
                        j2 = j3;
                        z3 = z6;
                    }
                }
            }
            if (iA != i) {
                hb7 hb7Var2 = hb7Var;
                Pair pairI2 = kb7Var3.i(jb7Var, hb7Var2, iA, -9223372036854775807L);
                obj3 = pairI2.first;
                j4 = -9223372036854775807L;
                jLongValue = ((Long) pairI2.second).longValue();
                r8 = hb7Var2;
            } else {
                jLongValue = j2;
                r8 = r7;
                j4 = j2;
            }
            z84 z84VarP = n64Var.p(kb7Var3, obj3, jLongValue);
            int i8 = z84VarP.e;
            boolean z15 = i8 == i || ((i5 = z84Var.e) != i && i8 >= i5);
            boolean zEquals = z84Var.a.equals(obj3);
            boolean z16 = zEquals && !z84Var.b() && !z84VarP.b() && z15;
            hb7 hb7VarG2 = kb7Var3.g(obj3, hb7Var);
            if (z14 || j17 != j4) {
                j5 = j4;
            } else {
                Object obj5 = z84Var.a;
                int i9 = z84Var.b;
                long j20 = j4;
                j5 = j20;
                if (obj5.equals(z84VarP.a)) {
                    if (z84Var.b()) {
                        hb7VarG2.g(i9);
                    }
                    j5 = j20;
                    if (z84VarP.b()) {
                        hb7VarG2.g(z84VarP.b);
                        j5 = j20;
                    }
                }
            }
            z84 z84Var6 = !z16 ? z84VarP : z84Var;
            boolean zB = z84Var6.b();
            boolean z17 = zB;
            if (zB) {
                if (z84Var6.equals(z84Var)) {
                    j7 = v45Var.s;
                    j8 = j5;
                    j10 = 0;
                    r10 = zB;
                } else {
                    kb7Var3.g(z84Var6.a, hb7Var);
                    if (z84Var6.c == hb7Var.e(z84Var6.b)) {
                        hb7Var.g.getClass();
                    }
                    j8 = j5;
                    j10 = 0;
                    j7 = 0;
                    r10 = zB;
                }
            } else if (zEquals) {
                boolean zB2 = z84Var.b();
                z17 = zB2;
                if (zB2) {
                    d8 d8VarA = kb7Var3.g(obj3, hb7Var).g.a(z84Var.b);
                    d8VarA.getClass();
                    long j21 = v45Var.c;
                    j6 = 0;
                    j6 = 0;
                    j10 = 0;
                    j6 = 0;
                    if (j21 != -9223372036854775807L) {
                        r9 = d8VarA;
                        if (0 <= j21) {
                            j7 = jLongValue;
                            j8 = j5;
                            r10 = r9;
                            j10 = j6;
                        } else {
                            i2 = d8VarA.a;
                            i3 = z84Var.c;
                            r9 = d8VarA;
                            if (i2 > i3) {
                                i4 = d8VarA.e[i3];
                                r9 = 2;
                                r10 = 2;
                                if (i4 == 2) {
                                    j9 = kb7Var3.g(obj3, hb7Var).d;
                                    jMin = jLongValue;
                                    if (j9 != -9223372036854775807L) {
                                        jMin = Math.min(j9 - j, jLongValue);
                                    }
                                    long j22 = jMin;
                                    j8 = j22;
                                    j7 = j22;
                                } else {
                                    j7 = jLongValue;
                                    j8 = j5;
                                    r10 = r9;
                                    j10 = j6;
                                }
                            } else {
                                j7 = jLongValue;
                                j8 = j5;
                                r10 = r9;
                                j10 = j6;
                            }
                        }
                    } else {
                        i2 = d8VarA.a;
                        i3 = z84Var.c;
                        r9 = d8VarA;
                        if (i2 > i3) {
                            i4 = d8VarA.e[i3];
                            r9 = 2;
                            r10 = 2;
                            if (i4 == 2) {
                                j9 = kb7Var3.g(obj3, hb7Var).d;
                                jMin = jLongValue;
                                if (j9 != -9223372036854775807L) {
                                    jMin = Math.min(j9 - j, jLongValue);
                                }
                                long j23 = jMin;
                                j8 = j23;
                                j7 = j23;
                            } else {
                                j7 = jLongValue;
                                j8 = j5;
                                r10 = r9;
                                j10 = j6;
                            }
                        } else {
                            j7 = jLongValue;
                            j8 = j5;
                            r10 = r9;
                            j10 = j6;
                        }
                    }
                } else {
                    j6 = 0;
                    r9 = z17;
                    j7 = jLongValue;
                    j8 = j5;
                    r10 = r9;
                    j10 = j6;
                }
            } else {
                j6 = 0;
                r9 = z17;
                j7 = jLongValue;
                j8 = j5;
                r10 = r9;
                j10 = j6;
            }
            cy1Var = new cy1(z84Var6, j7, j8, z2, z3, z4);
            kb7Var4 = kb7Var3;
            r11 = r8;
            r24 = r10;
            r20 = zP;
            r22 = j10;
            r24 = j17;
        }
        z84 z84Var7 = cy1Var.a;
        ?? r19 = cy1Var.c;
        boolean z18 = cy1Var.d;
        long jX = cy1Var.b;
        boolean z19 = (this.f0.b.equals(z84Var7) && jX == this.f0.s) ? false : true;
        try {
            try {
                if (cy1Var.e) {
                    try {
                        r11 = 1;
                        if (this.f0.e != 1) {
                            c = 4;
                            m0(4);
                        } else {
                            c = 4;
                        }
                        O(false, false, false, true);
                        r24 = c;
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = 1;
                        r24 = 4;
                        r12 = kb7Var4;
                        z84Var2 = z84Var7;
                        r21 = r11;
                        r25 = r24;
                        r23 = r19;
                        r13 = 0;
                    }
                } else {
                    r11 = 1;
                    r24 = 4;
                }
                r16[] r16VarArr = this.x;
                int length = r16VarArr.length;
                ?? r30 = 0;
                while (r30 < length) {
                    try {
                        r16 r16Var = r16VarArr[r30];
                        py pyVar = (py) r16Var.e;
                        if (!Objects.equals(pyVar.M, kb7Var4)) {
                            pyVar.M = kb7Var4;
                            pyVar.x();
                        }
                        py pyVar2 = (py) r16Var.f;
                        if (pyVar2 != null && !Objects.equals(pyVar2.M, kb7Var4)) {
                            pyVar2.M = kb7Var4;
                            pyVar2.x();
                        }
                        r30++;
                    } catch (Throwable th3) {
                        th = th3;
                        r12 = kb7Var4;
                        z84Var2 = z84Var7;
                        r25 = r24;
                        r23 = r19;
                        r13 = 0;
                        r21 = 1;
                    }
                }
                try {
                    if (z19) {
                        r30 = kb7Var4;
                        r24 = r24;
                        r22 = r19;
                        dy1Var = null;
                        dy1Var = null;
                        r16 = 0;
                        r19 = 0;
                        z11 = true;
                        z11 = true;
                        r28 = 1;
                        r20 = 1;
                        r212 = r22;
                        r211 = r24;
                        if (r30.p()) {
                            z84Var2 = z84Var7;
                            r210 = r212;
                            r29 = r211;
                        } else {
                            for (l64 l64Var2 = this.P.i; l64Var2 != null; l64Var2 = l64Var2.m) {
                                if (l64Var2.g.a.equals(z84Var7)) {
                                    l64Var2.g = this.P.h(r30, l64Var2.g);
                                    l64Var2.k();
                                }
                            }
                            try {
                                n64 n64Var2 = this.P;
                                z84Var2 = z84Var7;
                                try {
                                    jX = X(z84Var2, jX, n64Var2.i != n64Var2.j, z18);
                                    r210 = r22;
                                    r29 = r24;
                                } catch (Throwable th4) {
                                    th = th4;
                                    jX = jX;
                                    r17 = r30;
                                    r27 = r22;
                                    r26 = r24;
                                    r12 = r17;
                                    r13 = r16;
                                    r21 = r28;
                                    r23 = r27;
                                    r25 = r26;
                                    v45 v45Var2 = this.f0;
                                    kb7 kb7Var10 = v45Var2.a;
                                    z84 z84Var8 = v45Var2.b;
                                    if (cy1Var.f) {
                                        j12 = jX;
                                    } else {
                                        j12 = -9223372036854775807L;
                                    }
                                    z84Var3 = z84Var2;
                                    B0(r12, z84Var3, kb7Var10, z84Var8, j12, false);
                                    if (z19) {
                                        v45 v45Var3 = this.f0;
                                        obj = v45Var3.b.a;
                                        kb7 kb7Var11 = v45Var3.a;
                                        if (z19) {
                                            r14 = 0;
                                        } else {
                                            r14 = 0;
                                        }
                                        if (r14 != 0) {
                                            j13 = jX;
                                        } else {
                                            j13 = this.f0.d;
                                        }
                                        if (r12.b(obj) == -1) {
                                            r15 = r25;
                                        } else {
                                            r15 = 3;
                                        }
                                        this.f0 = y(z84Var3, jX, r23, j13, r14, r15);
                                    } else {
                                        v45 v45Var4 = this.f0;
                                        obj = v45Var4.b.a;
                                        kb7 kb7Var12 = v45Var4.a;
                                        if (z19) {
                                            r14 = 0;
                                        } else {
                                            r14 = 0;
                                        }
                                        if (r14 != 0) {
                                            j13 = jX;
                                        } else {
                                            j13 = this.f0.d;
                                        }
                                        if (r12.b(obj) == -1) {
                                            r15 = r25;
                                        } else {
                                            r15 = 3;
                                        }
                                        this.f0 = y(z84Var3, jX, r23, j13, r14, r15);
                                    }
                                    P();
                                    R(r12, this.f0.a);
                                    this.f0 = this.f0.j(r12);
                                    if (!r12.p()) {
                                        this.t0 = r13;
                                    }
                                    u(false);
                                    this.E.e(2);
                                    throw th;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                z84Var2 = z84Var7;
                                r17 = r30;
                                r16 = r19;
                                r28 = r20;
                                r27 = r22;
                                r26 = r24;
                                r12 = r17;
                                r13 = r16;
                                r21 = r28;
                                r23 = r27;
                                r25 = r26;
                                v45 v45Var5 = this.f0;
                                kb7 kb7Var13 = v45Var5.a;
                                z84 z84Var9 = v45Var5.b;
                                if (cy1Var.f) {
                                    j12 = jX;
                                } else {
                                    j12 = -9223372036854775807L;
                                }
                                z84Var3 = z84Var2;
                                B0(r12, z84Var3, kb7Var13, z84Var9, j12, false);
                                if (z19) {
                                    v45 v45Var6 = this.f0;
                                    obj = v45Var6.b.a;
                                    kb7 kb7Var14 = v45Var6.a;
                                    if (z19) {
                                        r14 = 0;
                                    } else {
                                        r14 = 0;
                                    }
                                    if (r14 != 0) {
                                        j13 = jX;
                                    } else {
                                        j13 = this.f0.d;
                                    }
                                    if (r12.b(obj) == -1) {
                                        r15 = r25;
                                    } else {
                                        r15 = 3;
                                    }
                                    this.f0 = y(z84Var3, jX, r23, j13, r14, r15);
                                } else {
                                    v45 v45Var7 = this.f0;
                                    obj = v45Var7.b.a;
                                    kb7 kb7Var15 = v45Var7.a;
                                    if (z19) {
                                        r14 = 0;
                                    } else {
                                        r14 = 0;
                                    }
                                    if (r14 != 0) {
                                        j13 = jX;
                                    } else {
                                        j13 = this.f0.d;
                                    }
                                    if (r12.b(obj) == -1) {
                                        r15 = r25;
                                    } else {
                                        r15 = 3;
                                    }
                                    this.f0 = y(z84Var3, jX, r23, j13, r14, r15);
                                }
                                P();
                                R(r12, this.f0.a);
                                this.f0 = this.f0.j(r12);
                                if (!r12.p()) {
                                    this.t0 = r13;
                                }
                                u(false);
                                this.E.e(2);
                                throw th;
                            }
                        }
                        v45 v45Var8 = this.f0;
                        kb7 kb7Var16 = v45Var8.a;
                        z84 z84Var10 = v45Var8.b;
                        if (cy1Var.f) {
                            j14 = jX;
                        } else {
                            j14 = -9223372036854775807L;
                        }
                        z84Var4 = z84Var2;
                        B0(kb7Var, z84Var4, kb7Var16, z84Var10, j14, false);
                        if (z19) {
                            v45 v45Var9 = this.f0;
                            obj2 = v45Var9.b.a;
                            kb7 kb7Var17 = v45Var9.a;
                            if (z19) {
                                z12 = false;
                            } else {
                                z12 = false;
                            }
                            if (z12) {
                                j15 = jX;
                            } else {
                                j15 = this.f0.d;
                            }
                            if (kb7Var.b(obj2) == -1) {
                                r18 = r29;
                            } else {
                                r18 = 3;
                            }
                            this.f0 = y(z84Var4, jX, r210, j15, z12, r18);
                        } else {
                            v45 v45Var10 = this.f0;
                            obj2 = v45Var10.b.a;
                            kb7 kb7Var18 = v45Var10.a;
                            if (z19) {
                                z12 = false;
                            } else {
                                z12 = false;
                            }
                            if (z12) {
                                j15 = jX;
                            } else {
                                j15 = this.f0.d;
                            }
                            if (kb7Var.b(obj2) == -1) {
                                r18 = r29;
                            } else {
                                r18 = 3;
                            }
                            this.f0 = y(z84Var4, jX, r210, j15, z12, r18);
                        }
                        P();
                        R(kb7Var, this.f0.a);
                        this.f0 = this.f0.j(kb7Var);
                        if (!kb7Var.p()) {
                            this.t0 = dy1Var;
                        }
                        u(false);
                        this.E.e(2);
                        return;
                    }
                    try {
                        l64 l64Var3 = this.P.j;
                        ?? N = l64Var3 == null ? r22 : n(l64Var3);
                        ?? N2 = (!e() || (l64Var = this.P.k) == null) ? r22 : n(l64Var);
                        try {
                            ?? r2 = this.P;
                            ?? r3 = r24;
                            try {
                                long j24 = this.u0;
                                r24 = r3 == true ? 1 : 0;
                                r22 = r19;
                                r19 = 0;
                                dy1Var = null;
                                dy1Var = null;
                                dy1Var = null;
                                r20 = 1;
                                z11 = true;
                                z11 = true;
                                z11 = true;
                                try {
                                    int iS = r2.s(kb7Var, j24, N, N2);
                                    if ((iS & 1) != 0) {
                                        V(false);
                                        r212 = r22;
                                        r211 = r24;
                                    } else {
                                        r212 = r22;
                                        r211 = r24;
                                        if ((iS & 2) != 0) {
                                            g();
                                            r212 = r22;
                                            r211 = r24;
                                        }
                                    }
                                    z84Var2 = z84Var7;
                                    r210 = r212;
                                    r29 = r211;
                                    v45 v45Var11 = this.f0;
                                    kb7 kb7Var19 = v45Var11.a;
                                    z84 z84Var11 = v45Var11.b;
                                    if (cy1Var.f) {
                                        j14 = jX;
                                    } else {
                                        j14 = -9223372036854775807L;
                                    }
                                    z84Var4 = z84Var2;
                                    B0(kb7Var, z84Var4, kb7Var19, z84Var11, j14, false);
                                    if (z19 || r210 != this.f0.c) {
                                        v45 v45Var12 = this.f0;
                                        obj2 = v45Var12.b.a;
                                        kb7 kb7Var110 = v45Var12.a;
                                        if (z19 || !z || kb7Var110.p() || kb7Var110.g(obj2, this.I).f) {
                                            z12 = false;
                                        } else {
                                            z12 = z11;
                                        }
                                        if (z12) {
                                            j15 = jX;
                                        } else {
                                            j15 = this.f0.d;
                                        }
                                        if (kb7Var.b(obj2) == -1) {
                                            r18 = r29;
                                        } else {
                                            r18 = 3;
                                        }
                                        this.f0 = y(z84Var4, jX, r210, j15, z12, r18);
                                    }
                                    P();
                                    R(kb7Var, this.f0.a);
                                    this.f0 = this.f0.j(kb7Var);
                                    if (!kb7Var.p()) {
                                        this.t0 = dy1Var;
                                    }
                                    u(false);
                                    this.E.e(2);
                                    return;
                                } catch (Throwable th6) {
                                    th = th6;
                                    r30 = kb7Var;
                                    z84Var2 = z84Var7;
                                    r17 = r30;
                                    r16 = r19;
                                    r28 = r20;
                                    r27 = r22;
                                    r26 = r24;
                                    r12 = r17;
                                    r13 = r16;
                                    r21 = r28;
                                    r23 = r27;
                                    r25 = r26;
                                    v45 v45Var13 = this.f0;
                                    kb7 kb7Var111 = v45Var13.a;
                                    z84 z84Var12 = v45Var13.b;
                                    if (cy1Var.f) {
                                        j12 = jX;
                                    } else {
                                        j12 = -9223372036854775807L;
                                    }
                                    z84Var3 = z84Var2;
                                    B0(r12, z84Var3, kb7Var111, z84Var12, j12, false);
                                    if (z19) {
                                        v45 v45Var14 = this.f0;
                                        obj = v45Var14.b.a;
                                        kb7 kb7Var112 = v45Var14.a;
                                        if (z19) {
                                            r14 = 0;
                                        } else {
                                            r14 = 0;
                                        }
                                        if (r14 != 0) {
                                            j13 = jX;
                                        } else {
                                            j13 = this.f0.d;
                                        }
                                        if (r12.b(obj) == -1) {
                                            r15 = r25;
                                        } else {
                                            r15 = 3;
                                        }
                                        this.f0 = y(z84Var3, jX, r23, j13, r14, r15);
                                    } else {
                                        v45 v45Var15 = this.f0;
                                        obj = v45Var15.b.a;
                                        kb7 kb7Var113 = v45Var15.a;
                                        if (z19) {
                                            r14 = 0;
                                        } else {
                                            r14 = 0;
                                        }
                                        if (r14 != 0) {
                                            j13 = jX;
                                        } else {
                                            j13 = this.f0.d;
                                        }
                                        if (r12.b(obj) == -1) {
                                            r15 = r25;
                                        } else {
                                            r15 = 3;
                                        }
                                        this.f0 = y(z84Var3, jX, r23, j13, r14, r15);
                                    }
                                    P();
                                    R(r12, this.f0.a);
                                    this.f0 = this.f0.j(r12);
                                    if (!r12.p()) {
                                        this.t0 = r13;
                                    }
                                    u(false);
                                    this.E.e(2);
                                    throw th;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                r30 = kb7Var;
                                r22 = r19;
                                r19 = 0;
                                r20 = 1;
                                z84Var2 = z84Var7;
                                r17 = r30;
                                r16 = r19;
                                r28 = r20;
                                r27 = r22;
                                r26 = r24;
                                r12 = r17;
                                r13 = r16;
                                r21 = r28;
                                r23 = r27;
                                r25 = r26;
                                v45 v45Var16 = this.f0;
                                kb7 kb7Var114 = v45Var16.a;
                                z84 z84Var13 = v45Var16.b;
                                if (cy1Var.f) {
                                    j12 = jX;
                                } else {
                                    j12 = -9223372036854775807L;
                                }
                                z84Var3 = z84Var2;
                                B0(r12, z84Var3, kb7Var114, z84Var13, j12, false);
                                if (z19) {
                                    v45 v45Var17 = this.f0;
                                    obj = v45Var17.b.a;
                                    kb7 kb7Var115 = v45Var17.a;
                                    if (z19) {
                                        r14 = 0;
                                    } else {
                                        r14 = 0;
                                    }
                                    if (r14 != 0) {
                                        j13 = jX;
                                    } else {
                                        j13 = this.f0.d;
                                    }
                                    if (r12.b(obj) == -1) {
                                        r15 = r25;
                                    } else {
                                        r15 = 3;
                                    }
                                    this.f0 = y(z84Var3, jX, r23, j13, r14, r15);
                                } else {
                                    v45 v45Var18 = this.f0;
                                    obj = v45Var18.b.a;
                                    kb7 kb7Var116 = v45Var18.a;
                                    if (z19) {
                                        r14 = 0;
                                    } else {
                                        r14 = 0;
                                    }
                                    if (r14 != 0) {
                                        j13 = jX;
                                    } else {
                                        j13 = this.f0.d;
                                    }
                                    if (r12.b(obj) == -1) {
                                        r15 = r25;
                                    } else {
                                        r15 = 3;
                                    }
                                    this.f0 = y(z84Var3, jX, r23, j13, r14, r15);
                                }
                                P();
                                R(r12, this.f0.a);
                                this.f0 = this.f0.j(r12);
                                if (!r12.p()) {
                                    this.t0 = r13;
                                }
                                u(false);
                                this.E.e(2);
                                throw th;
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            kb7Var5 = kb7Var;
                            r30 = kb7Var5;
                            r22 = r19;
                            r19 = 0;
                            r20 = 1;
                            z84Var2 = z84Var7;
                            r17 = r30;
                            r16 = r19;
                            r28 = r20;
                            r27 = r22;
                            r26 = r24;
                            r12 = r17;
                            r13 = r16;
                            r21 = r28;
                            r23 = r27;
                            r25 = r26;
                            v45 v45Var19 = this.f0;
                            kb7 kb7Var117 = v45Var19.a;
                            z84 z84Var14 = v45Var19.b;
                            if (cy1Var.f) {
                                j12 = jX;
                            } else {
                                j12 = -9223372036854775807L;
                            }
                            z84Var3 = z84Var2;
                            B0(r12, z84Var3, kb7Var117, z84Var14, j12, false);
                            if (z19) {
                                v45 v45Var110 = this.f0;
                                obj = v45Var110.b.a;
                                kb7 kb7Var118 = v45Var110.a;
                                if (z19) {
                                    r14 = 0;
                                } else {
                                    r14 = 0;
                                }
                                if (r14 != 0) {
                                    j13 = jX;
                                } else {
                                    j13 = this.f0.d;
                                }
                                if (r12.b(obj) == -1) {
                                    r15 = r25;
                                } else {
                                    r15 = 3;
                                }
                                this.f0 = y(z84Var3, jX, r23, j13, r14, r15);
                            } else {
                                v45 v45Var111 = this.f0;
                                obj = v45Var111.b.a;
                                kb7 kb7Var119 = v45Var111.a;
                                if (z19) {
                                    r14 = 0;
                                } else {
                                    r14 = 0;
                                }
                                if (r14 != 0) {
                                    j13 = jX;
                                } else {
                                    j13 = this.f0.d;
                                }
                                if (r12.b(obj) == -1) {
                                    r15 = r25;
                                } else {
                                    r15 = 3;
                                }
                                this.f0 = y(z84Var3, jX, r23, j13, r14, r15);
                            }
                            P();
                            R(r12, this.f0.a);
                            this.f0 = this.f0.j(r12);
                            if (!r12.p()) {
                                this.t0 = r13;
                            }
                            u(false);
                            this.E.e(2);
                            throw th;
                        }
                    } catch (Throwable th9) {
                        th = th9;
                        kb7Var5 = kb7Var4;
                    }
                } catch (Throwable th10) {
                    th = th10;
                }
            } catch (Throwable th11) {
                th = th11;
            }
        } catch (Throwable th12) {
            th = th12;
            r12 = kb7Var4;
            z84Var2 = z84Var7;
            r23 = r19;
            r13 = 0;
            r21 = 1;
            r25 = 4;
        }
        v45 v45Var112 = this.f0;
        kb7 kb7Var1110 = v45Var112.a;
        z84 z84Var15 = v45Var112.b;
        if (cy1Var.f) {
            j12 = jX;
        } else {
            j12 = -9223372036854775807L;
        }
        z84Var3 = z84Var2;
        B0(r12, z84Var3, kb7Var1110, z84Var15, j12, false);
        if (z19 || r23 != this.f0.c) {
            v45 v45Var113 = this.f0;
            obj = v45Var113.b.a;
            kb7 kb7Var1111 = v45Var113.a;
            if (z19 || !z || kb7Var1111.p() || kb7Var1111.g(obj, this.I).f) {
                r14 = 0;
            } else {
                r14 = r21;
            }
            if (r14 != 0) {
                j13 = jX;
            } else {
                j13 = this.f0.d;
            }
            if (r12.b(obj) == -1) {
                r15 = r25;
            } else {
                r15 = 3;
            }
            this.f0 = y(z84Var3, jX, r23, j13, r14, r15);
        }
        P();
        R(r12, this.f0.a);
        this.f0 = this.f0.j(r12);
        if (!r12.p()) {
            this.t0 = r13;
        }
        u(false);
        this.E.e(2);
        throw th;
    }

    public final void v0() {
        l64 l64Var = this.P.l;
        boolean z = this.m0 || (l64Var != null && l64Var.a.d());
        v45 v45Var = this.f0;
        if (z != v45Var.g) {
            this.f0 = v45Var.b(z);
        }
    }

    public final void w(k64 k64Var) {
        l64 l64Var;
        ey1 ey1Var;
        n64 n64Var = this.P;
        l64 l64Var2 = n64Var.l;
        ba1 ba1Var = this.L;
        if (l64Var2 != null && l64Var2.a == k64Var) {
            l64Var2.getClass();
            if (!l64Var2.e) {
                float f = ba1Var.e().a;
                v45 v45Var = this.f0;
                l64Var2.f(f, v45Var.a, v45Var.l);
            }
            w0(l64Var2.g.a, l64Var2.n, l64Var2.o);
            if (l64Var2 == n64Var.i) {
                Q(l64Var2.g.b, true);
                l(new boolean[this.x.length], n64Var.j.e());
                l64Var2.h = true;
                v45 v45Var2 = this.f0;
                z84 z84Var = v45Var2.b;
                long j = l64Var2.g.b;
                ey1Var = this;
                ey1Var.f0 = y(z84Var, j, v45Var2.c, j, false, 5);
            } else {
                ey1Var = this;
            }
            ey1Var.C();
            return;
        }
        int i = 0;
        while (true) {
            if (i >= n64Var.q.size()) {
                l64Var = null;
                break;
            }
            l64Var = (l64) n64Var.q.get(i);
            if (l64Var.a == k64Var) {
                break;
            } else {
                i++;
            }
        }
        if (l64Var != null) {
            t78.s(!l64Var.e);
            float f2 = ba1Var.e().a;
            v45 v45Var3 = this.f0;
            l64Var.f(f2, v45Var3.a, v45Var3.l);
            l64 l64Var3 = n64Var.m;
            if (l64Var3 == null || l64Var3.a != k64Var) {
                return;
            }
            D();
        }
    }

    public final void w0(z84 z84Var, nd7 nd7Var, wd7 wd7Var) {
        l64 l64Var = this.P.l;
        l64Var.getClass();
        long jP = p(l64Var.d());
        long j = r0(this.f0.a, l64Var.g.a) ? this.R.h : -9223372036854775807L;
        kb7 kb7Var = this.f0.a;
        float f = this.L.e().a;
        boolean z = this.f0.l;
        this.C.a(new xt3(this.T, kb7Var, z84Var, jP, f, this.k0, j), (jy1[]) wd7Var.A);
    }

    public final void x(b55 b55Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.g0.e(1);
            }
            this.f0 = this.f0.g(b55Var);
        }
        float f2 = b55Var.a;
        l64 l64Var = this.P.i;
        while (true) {
            i = 0;
            if (l64Var == null) {
                break;
            }
            jy1[] jy1VarArr = (jy1[]) l64Var.o.A;
            int length = jy1VarArr.length;
            while (i < length) {
                jy1 jy1Var = jy1VarArr[i];
                if (jy1Var != null) {
                    jy1Var.o(f2);
                }
                i++;
            }
            l64Var = l64Var.m;
        }
        r16[] r16VarArr = this.x;
        int length2 = r16VarArr.length;
        while (i < length2) {
            r16 r16Var = r16VarArr[i];
            float f3 = b55Var.a;
            ((py) r16Var.e).C(f, f3);
            py pyVar = (py) r16Var.f;
            if (pyVar != null) {
                pyVar.C(f, f3);
            }
            i++;
        }
    }

    public final void x0(int i, int i2, List list) throws Throwable {
        this.g0.e(1);
        q94 q94Var = this.Q;
        q94Var.getClass();
        ArrayList arrayList = (ArrayList) q94Var.c;
        t78.g(i >= 0 && i <= i2 && i2 <= arrayList.size());
        t78.g(list.size() == i2 - i);
        for (int i3 = i; i3 < i2; i3++) {
            ((p94) arrayList.get(i3)).a.h((y54) list.get(i3 - i));
        }
        v(q94Var.c(), false);
    }

    public final v45 y(z84 z84Var, long j, long j2, long j3, boolean z, int i) {
        g06 g06VarG;
        boolean z2;
        this.x0 = (!this.x0 && j == this.f0.s && z84Var.equals(this.f0.b)) ? false : true;
        P();
        v45 v45Var = this.f0;
        nd7 nd7Var = v45Var.h;
        wd7 wd7Var = v45Var.i;
        List list = v45Var.j;
        if (this.Q.a) {
            l64 l64Var = this.P.i;
            nd7Var = l64Var == null ? nd7.d : l64Var.n;
            wd7Var = l64Var == null ? this.B : l64Var.o;
            jy1[] jy1VarArr = (jy1[]) wd7Var.A;
            b33 b33Var = new b33(4);
            boolean z3 = false;
            for (jy1 jy1Var : jy1VarArr) {
                if (jy1Var != null) {
                    jd4 jd4Var = jy1Var.h(0).l;
                    if (jd4Var == null) {
                        b33Var.c(new jd4(new fd4[0]));
                    } else {
                        b33Var.c(jd4Var);
                        z3 = true;
                    }
                }
            }
            if (z3) {
                g06VarG = b33Var.g();
            } else {
                c33 c33Var = e33.y;
                g06VarG = g06.B;
            }
            list = g06VarG;
            if (l64Var != null) {
                m64 m64Var = l64Var.g;
                if (m64Var.c != j2) {
                    l64Var.g = m64Var.a(j2);
                }
            }
            r16[] r16VarArr = this.x;
            n64 n64Var = this.P;
            l64 l64Var2 = n64Var.i;
            if (l64Var2 == n64Var.j && l64Var2 != null) {
                wd7 wd7Var2 = l64Var2.o;
                int i2 = 0;
                boolean z4 = false;
                while (true) {
                    if (i2 >= r16VarArr.length) {
                        z2 = true;
                        break;
                    }
                    if (wd7Var2.u(i2)) {
                        if (((py) r16VarArr[i2].e).y != 1) {
                            z2 = false;
                            break;
                        }
                        if (((q16[]) wd7Var2.z)[i2].a != 0) {
                            z4 = true;
                        }
                    }
                    i2++;
                }
                boolean z5 = z4 && z2;
                if (z5 != this.r0) {
                    this.r0 = z5;
                    if (!z5 && this.f0.p) {
                        this.E.e(2);
                    }
                }
            }
        } else if (!z84Var.equals(v45Var.b)) {
            nd7Var = nd7.d;
            wd7Var = this.B;
            list = g06.B;
        }
        wd7 wd7Var3 = wd7Var;
        List list2 = list;
        nd7 nd7Var2 = nd7Var;
        if (z) {
            by1 by1Var = this.g0;
            if (!by1Var.e || by1Var.c == 5) {
                by1Var.d = true;
                by1Var.e = true;
                by1Var.c = i;
            } else {
                t78.g(i == 5);
            }
        }
        v45 v45Var2 = this.f0;
        return v45Var2.d(z84Var, j, j2, j3, p(v45Var2.q), nd7Var2, wd7Var3, list2);
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0202 */
    /* JADX WARN: Code duplicated, block: B:117:0x0235 */
    /* JADX WARN: Code duplicated, block: B:202:0x0399 */
    /* JADX WARN: Code duplicated, block: B:204:0x039e */
    /* JADX WARN: Code duplicated, block: B:211:0x03c5 */
    /* JADX WARN: Code duplicated, block: B:227:0x03f4 */
    /* JADX WARN: Code duplicated, block: B:314:0x0531 */
    public final void y0() {
        l64 l64Var;
        int i;
        int i2;
        int length;
        int i3;
        py pyVar;
        boolean zU;
        py pyVar2;
        byte b;
        int i4;
        int i5;
        l64 l64Var2;
        l64 l64Var3;
        boolean z;
        boolean z2;
        l64 l64Var4;
        l64 l64Var5;
        boolean z3;
        l64 l64Var6;
        int i6;
        if (this.f0.a.p() || !this.Q.a) {
            return;
        }
        this.P.m(this.u0);
        n64 n64Var = this.P;
        l64 l64Var7 = n64Var.l;
        if (l64Var7 == null || (!l64Var7.g.j && l64Var7.g() && n64Var.l.g.e != -9223372036854775807L && n64Var.n < 100)) {
            n64 n64Var2 = this.P;
            long j = this.u0;
            v45 v45Var = this.f0;
            l64 l64Var8 = n64Var2.l;
            m64 m64VarD = l64Var8 == null ? n64Var2.d(v45Var.a, v45Var.b, v45Var.c, v45Var.s) : n64Var2.c(v45Var.a, l64Var8, j);
            if (m64VarD != null) {
                n64 n64Var3 = this.P;
                l64 l64Var9 = n64Var3.l;
                long j2 = l64Var9 == null ? 1000000000000L : (l64Var9.p + l64Var9.g.e) - m64VarD.b;
                int i7 = 0;
                while (true) {
                    if (i7 >= n64Var3.q.size()) {
                        l64Var = null;
                        break;
                    }
                    m64 m64Var = ((l64) n64Var3.q.get(i7)).g;
                    long j3 = m64Var.e;
                    long j4 = m64VarD.e;
                    if ((j3 == -9223372036854775807L || j3 == j4) && m64Var.b == m64VarD.b && m64Var.a.equals(m64VarD.a)) {
                        l64Var = (l64) n64Var3.q.remove(i7);
                        break;
                    }
                    i7++;
                }
                if (l64Var == null) {
                    ey1 ey1Var = (ey1) n64Var3.e.y;
                    py[] pyVarArr = ey1Var.y;
                    cc1 cc1Var = ey1Var.A;
                    r9 r9VarH = ey1Var.C.h(ey1Var.T);
                    q94 q94Var = ey1Var.Q;
                    wd7 wd7Var = ey1Var.B;
                    ey1Var.A0.getClass();
                    l64Var = new l64(pyVarArr, j2, cc1Var, r9VarH, q94Var, m64VarD, wd7Var);
                } else {
                    l64Var.g = m64VarD;
                    l64Var.p = j2;
                }
                l64 l64Var10 = n64Var3.l;
                if (l64Var10 == null) {
                    n64Var3.i = l64Var;
                    n64Var3.j = l64Var;
                    n64Var3.k = l64Var;
                } else if (l64Var != l64Var10.m) {
                    l64Var10.b();
                    l64Var10.m = l64Var;
                    l64Var10.c();
                }
                n64Var3.o = null;
                n64Var3.l = l64Var;
                n64Var3.n++;
                n64Var3.l();
                if (!l64Var.d) {
                    long j5 = m64VarD.b;
                    l64Var.d = true;
                    l64Var.a.p(this, j5);
                } else if (l64Var.e) {
                    this.E.a(8, l64Var.a).b();
                }
                if (this.P.i == l64Var) {
                    Q(m64VarD.b, true);
                }
                u(false);
            }
        }
        if (this.m0) {
            this.m0 = z(this.P.l);
            v0();
        } else {
            C();
        }
        n64 n64Var4 = this.P;
        if (!this.j0 && this.W && !this.C0 && !e() && (l64Var4 = n64Var4.k) != null && l64Var4 == n64Var4.j && (l64Var5 = l64Var4.m) != null && (z3 = l64Var5.e)) {
            t78.s(z3);
            if (((long) ((l64Var5.e() - this.u0) / this.L.e().a)) <= 10000000) {
                l64 l64Var11 = n64Var4.k;
                l64Var11.getClass();
                n64Var4.k = l64Var11.m;
                n64Var4.l();
                n64Var4.k.getClass();
                r16[] r16VarArr = this.x;
                l64 l64Var12 = n64Var4.k;
                if (l64Var12 != null) {
                    wd7 wd7Var2 = l64Var12.o;
                    l64 l64Var13 = l64Var12;
                    int i8 = 0;
                    while (i8 < r16VarArr.length) {
                        if (wd7Var2.u(i8)) {
                            r16 r16Var = r16VarArr[i8];
                            if (((py) r16Var.f) == null || r16Var.f()) {
                                l64Var6 = l64Var13;
                            } else {
                                r16 r16Var2 = r16VarArr[i8];
                                t78.s(!r16Var2.f());
                                if (r16.h((py) r16Var2.e)) {
                                    i6 = 3;
                                } else {
                                    py pyVar3 = (py) r16Var2.f;
                                    i6 = (pyVar3 == null || pyVar3.E == 0) ? 2 : 4;
                                }
                                r16Var2.d = i6;
                                l64Var6 = l64Var13;
                                k(l64Var6, i8, false, l64Var6.e());
                            }
                        } else {
                            l64Var6 = l64Var13;
                        }
                        i8++;
                        l64Var13 = l64Var6;
                        r16VarArr = r16VarArr;
                        wd7Var2 = wd7Var2;
                    }
                    l64 l64Var14 = l64Var13;
                    if (e()) {
                        this.B0 = l64Var14.a.n();
                        if (!l64Var14.g()) {
                            n64Var4.n(l64Var14);
                            u(false);
                            C();
                        }
                    }
                }
            }
        }
        boolean z4 = this.W;
        r16[] r16VarArr2 = this.x;
        n64 n64Var5 = this.P;
        l64 l64Var15 = n64Var5.j;
        if (l64Var15 == null) {
            i = 2;
            break;
        }
        if (l64Var15.m != null && !this.j0) {
            if (!l64Var15.e) {
                i = 2;
                break;
            }
            int i9 = 0;
            while (true) {
                if (i9 < r16VarArr2.length) {
                    r16 r16Var3 = r16VarArr2[i9];
                    if (r16Var3.e(l64Var15, (py) r16Var3.e) && r16Var3.e(l64Var15, (py) r16Var3.f)) {
                        i9++;
                        continue;
                    }
                } else if (!e() || n64Var5.k != n64Var5.j) {
                    l64 l64Var16 = l64Var15.m;
                    if (l64Var16.e || this.u0 >= l64Var16.e()) {
                        l64 l64Var17 = l64Var15.m;
                        boolean z5 = l64Var17.e;
                        if (z5) {
                            t78.s(z5);
                            if (((long) ((l64Var17.e() - this.u0) / this.L.e().a)) > 10000000) {
                                break;
                            }
                        }
                        wd7 wd7Var3 = l64Var15.o;
                        l64 l64Var18 = n64Var5.k;
                        l64 l64Var19 = n64Var5.j;
                        if (l64Var18 == l64Var19) {
                            l64Var19.getClass();
                            n64Var5.k = l64Var19.m;
                        }
                        l64 l64Var20 = n64Var5.j;
                        l64Var20.getClass();
                        n64Var5.j = l64Var20.m;
                        n64Var5.l();
                        l64 l64Var21 = n64Var5.j;
                        l64Var21.getClass();
                        wd7 wd7Var4 = l64Var21.o;
                        kb7 kb7Var = this.f0.a;
                        B0(kb7Var, l64Var21.g.a, kb7Var, l64Var15.g.a, -9223372036854775807L, false);
                        if (!l64Var21.e || ((!z4 || this.B0 == -9223372036854775807L) && l64Var21.a.n() == -9223372036854775807L)) {
                            i2 = 2;
                            length = r16VarArr2.length;
                            i3 = 0;
                            while (i3 < length) {
                                r16 r16Var4 = r16VarArr2[i3];
                                long jE = l64Var21.e();
                                pyVar = (py) r16Var4.e;
                                int i10 = r16Var4.c;
                                zU = wd7Var3.u(i10);
                                boolean zU2 = wd7Var4.u(i10);
                                pyVar2 = (py) r16Var4.f;
                                if (pyVar2 != null || (i4 = r16Var4.d) == 3 || (i4 == 0 && r16.h(pyVar))) {
                                    pyVar2 = pyVar;
                                }
                                if (zU || pyVar2.K) {
                                    b = -2;
                                } else {
                                    int i11 = pyVar.y;
                                    b = -2;
                                    boolean z6 = i11 == -2;
                                    q16 q16Var = ((q16[]) wd7Var3.z)[i10];
                                    q16 q16Var2 = ((q16[]) wd7Var4.z)[i10];
                                    if (!zU2 || !Objects.equals(q16Var2, q16Var) || z6 || r16Var4.f()) {
                                        r16.l(pyVar2, jE);
                                    }
                                }
                                i3++;
                                i2 = 2;
                            }
                        } else {
                            this.B0 = -9223372036854775807L;
                            boolean z7 = z4 && !this.C0;
                            if (z7) {
                                for (int i12 = 0; i12 < r16VarArr2.length; i12++) {
                                    boolean zU3 = wd7Var4.u(i12);
                                    jy1[] jy1VarArr = (jy1[]) wd7Var4.A;
                                    if (zU3 && ((py) r16VarArr2[i12].e).y != -2 && !je4.a(jy1VarArr[i12].l().n, jy1VarArr[i12].l().k) && !r16VarArr2[i12].f()) {
                                        z7 = false;
                                        break;
                                    }
                                }
                            }
                            if (z7) {
                                i2 = 2;
                                length = r16VarArr2.length;
                                i3 = 0;
                                while (i3 < length) {
                                    r16 r16Var5 = r16VarArr2[i3];
                                    long jE2 = l64Var21.e();
                                    pyVar = (py) r16Var5.e;
                                    int i13 = r16Var5.c;
                                    zU = wd7Var3.u(i13);
                                    boolean zU4 = wd7Var4.u(i13);
                                    pyVar2 = (py) r16Var5.f;
                                    if (pyVar2 != null) {
                                        pyVar2 = pyVar;
                                    } else {
                                        pyVar2 = pyVar;
                                    }
                                    if (zU) {
                                        b = -2;
                                    } else {
                                        b = -2;
                                    }
                                    i3++;
                                    i2 = 2;
                                }
                            } else {
                                long jE3 = l64Var21.e();
                                for (r16 r16Var6 : r16VarArr2) {
                                    py pyVar4 = (py) r16Var6.f;
                                    py pyVar5 = (py) r16Var6.e;
                                    if (r16.h(pyVar5) && (i5 = r16Var6.d) != 4) {
                                        if (i5 != 2) {
                                            r16.l(pyVar5, jE3);
                                        }
                                    }
                                    if (pyVar4 != null && pyVar4.E != 0 && r16Var6.d != 3) {
                                        r16.l(pyVar4, jE3);
                                    }
                                }
                                i2 = 2;
                                if (!l64Var21.g()) {
                                    n64Var5.n(l64Var21);
                                    u(false);
                                    C();
                                }
                            }
                        }
                        i = i2;
                        break;
                    }
                }
                i = 2;
                break;
            }
        }
        i = 2;
        if (l64Var15.g.j || this.j0) {
            for (r16 r16Var7 : r16VarArr2) {
                if (r16Var7.d(l64Var15) != null) {
                    py pyVarD = r16Var7.d(l64Var15);
                    pyVarD.getClass();
                    if (pyVarD.l()) {
                        long j6 = l64Var15.g.e;
                        long j7 = (j6 == -9223372036854775807L || j6 == Long.MIN_VALUE) ? -9223372036854775807L : l64Var15.p + j6;
                        py pyVarD2 = r16Var7.d(l64Var15);
                        pyVarD2.getClass();
                        r16.l(pyVarD2, j7);
                    }
                }
            }
        }
        n64 n64Var6 = this.P;
        l64 l64Var22 = n64Var6.j;
        if (l64Var22 != null && n64Var6.i != l64Var22 && !l64Var22.h) {
            r16[] r16VarArr3 = this.x;
            wd7 wd7Var5 = l64Var22.o;
            boolean z8 = true;
            for (int i14 = 0; i14 < r16VarArr3.length; i14++) {
                int iC = r16VarArr3[i14].c();
                r16 r16Var8 = r16VarArr3[i14];
                ba1 ba1Var = this.L;
                int iJ = r16Var8.j((py) r16Var8.e, l64Var22, wd7Var5, ba1Var);
                int iJ2 = r16Var8.j((py) r16Var8.f, l64Var22, wd7Var5, ba1Var);
                if (iJ == 1) {
                    iJ = iJ2;
                }
                if ((iJ & 2) != 0 && (z2 = this.r0) && z2) {
                    this.r0 = false;
                    if (this.f0.p) {
                        this.E.e(i);
                    }
                }
                this.s0 -= iC - r16VarArr3[i14].c();
                z8 &= (iJ & 1) != 0;
            }
            if (z8) {
                for (int i15 = 0; i15 < r16VarArr3.length; i15++) {
                    if (wd7Var5.u(i15) && r16VarArr3[i15].d(l64Var22) == null) {
                        k(l64Var22, i15, false, l64Var22.e());
                    }
                }
            }
            if (z8) {
                n64Var6.j.h = true;
            }
        }
        r16[] r16VarArr4 = this.x;
        n64 n64Var7 = this.P;
        boolean z9 = false;
        while (q0() && !this.j0 && (l64Var2 = n64Var7.i) != null && (l64Var3 = l64Var2.m) != null && this.u0 >= l64Var3.e() && l64Var3.h) {
            if (z9) {
                E();
            }
            this.C0 = false;
            l64 l64VarA = n64Var7.a();
            l64VarA.getClass();
            if (this.f0.b.a.equals(l64VarA.g.a.a)) {
                z84 z84Var = this.f0.b;
                if (z84Var.b == -1) {
                    z84 z84Var2 = l64VarA.g.a;
                    if (z84Var2.b != -1 || z84Var.e == z84Var2.e) {
                        z = false;
                    } else {
                        z = true;
                    }
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            m64 m64Var2 = l64VarA.g;
            boolean z10 = z;
            z84 z84Var3 = m64Var2.a;
            long j8 = m64Var2.b;
            this.f0 = y(z84Var3, j8, m64Var2.c, j8, !z10, 0);
            P();
            A0();
            if (e() && l64VarA == n64Var7.k) {
                for (r16 r16Var9 : r16VarArr4) {
                    int i16 = r16Var9.d;
                    if (i16 == 3 || i16 == 4) {
                        boolean z11 = i16 == 4;
                        py pyVar6 = (py) r16Var9.e;
                        py pyVar7 = (py) r16Var9.f;
                        if (z11) {
                            pyVar7.getClass();
                            pyVar7.c(17, pyVar6);
                        } else {
                            pyVar7.getClass();
                            pyVar6.c(17, pyVar7);
                        }
                        r16Var9.d = r16Var9.d == 4 ? 0 : 1;
                    } else if (i16 == i) {
                        r16Var9.d = 0;
                    }
                }
            }
            if (this.f0.e == 3) {
                s0();
            }
            wd7 wd7Var6 = n64Var7.i.o;
            for (int i17 = 0; i17 < r16VarArr4.length; i17++) {
                if (wd7Var6.u(i17)) {
                    r16 r16Var10 = r16VarArr4[i17];
                    py pyVar8 = (py) r16Var10.f;
                    py pyVar9 = (py) r16Var10.e;
                    if (r16.h(pyVar9)) {
                        pyVar9.h();
                    } else if (pyVar8 != null && pyVar8.E != 0) {
                        pyVar8.h();
                    }
                }
            }
            z9 = true;
        }
        this.A0.getClass();
    }

    public final void z0(int i, int i2, int i3, boolean z) {
        boolean z2 = z && i != -1;
        if (i == -1) {
            i3 = 2;
        } else if (i3 == 2) {
            i3 = 1;
        }
        boolean z3 = this.b0;
        if (i == 0) {
            i2 = 1;
        } else if (i2 == 1) {
            i2 = z3 ? 4 : 0;
        }
        v45 v45Var = this.f0;
        if (v45Var.l == z2 && v45Var.n == i2 && v45Var.m == i3) {
            return;
        }
        this.f0 = v45Var.e(i3, i2, z2);
        C0(false, false);
        n64 n64Var = this.P;
        for (l64 l64Var = n64Var.i; l64Var != null; l64Var = l64Var.m) {
            for (jy1 jy1Var : (jy1[]) l64Var.o.A) {
                if (jy1Var != null) {
                    jy1Var.g(z2);
                }
            }
        }
        if (!q0()) {
            u0();
            A0();
            v45 v45Var2 = this.f0;
            if (v45Var2.p) {
                this.f0 = v45Var2.i(false);
            }
            n64Var.m(this.u0);
            return;
        }
        int i4 = this.f0.e;
        p57 p57Var = this.E;
        if (i4 != 3) {
            if (i4 == 2) {
                p57Var.e(2);
            }
        } else {
            ba1 ba1Var = this.L;
            ba1Var.C = true;
            ba1Var.x.c();
            s0();
            p57Var.e(2);
        }
    }
}
