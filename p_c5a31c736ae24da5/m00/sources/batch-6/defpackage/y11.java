package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y11 extends xx {
    public final boolean E;
    public final t21 F;
    public final qi2 G;
    public final o71 H;
    public final an1 I;
    public final wo4 J;
    public final fk6 K;
    public final long L;
    public final long M;
    public final qi2 N;
    public final c15 O;
    public final pm4 P;
    public final Object Q;
    public final SparseArray R;
    public final u11 S;
    public final u11 T;
    public final jm4 U;
    public final su3 V;
    public w21 W;
    public t58 X;
    public h71 Y;
    public IOException Z;
    public Handler a0;
    public Uri b0;
    public final Uri c0;
    public o11 d0;
    public boolean e0;
    public long f0;
    public long g0;
    public long h0;
    public int i0;
    public long j0;
    public int k0;
    public y54 l0;
    public t54 m0;

    static {
        z54.a("media3.exoplayer.dash");
    }

    public y11(y54 y54Var, t21 t21Var, c15 c15Var, qi2 qi2Var, o71 o71Var, an1 an1Var, wo4 wo4Var, long j, long j2) {
        this.l0 = y54Var;
        this.m0 = y54Var.c;
        u54 u54Var = y54Var.b;
        u54Var.getClass();
        Uri uri = u54Var.a;
        this.b0 = uri;
        this.c0 = uri;
        this.d0 = null;
        this.F = t21Var;
        this.O = c15Var;
        this.G = qi2Var;
        this.I = an1Var;
        this.J = wo4Var;
        this.L = j;
        this.M = j2;
        this.H = o71Var;
        this.K = new fk6(6);
        this.E = false;
        this.N = k(null);
        this.Q = new Object();
        this.R = new SparseArray();
        this.U = new jm4(11, this);
        this.j0 = -9223372036854775807L;
        this.h0 = -9223372036854775807L;
        this.P = new pm4(9, this);
        this.V = new rr5(11, this);
        this.S = new u11(this, 0);
        this.T = new u11(this, 1);
    }

    public static boolean y(m25 m25Var) {
        List list = m25Var.c;
        for (int i = 0; i < list.size(); i++) {
            int i2 = ((i8) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(d15 d15Var, long j, long j2) {
        long j3 = d15Var.x;
        f31 f31Var = d15Var.y;
        h07 h07Var = d15Var.A;
        au3 au3Var = new au3(f31Var, h07Var.z, h07Var.A, j, j2, h07Var.y);
        this.J.getClass();
        this.N.G(au3Var, d15Var.z, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void B(IOException iOException) {
        q40.m("DashMediaSource", "Failed to resolve time offset.", iOException);
        this.h0 = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        C(true);
    }

    /* JADX WARN: Code duplicated, block: B:118:0x028e */
    /* JADX WARN: Code duplicated, block: B:133:0x02d6 */
    /* JADX WARN: Code duplicated, block: B:166:0x0340 */
    /* JADX WARN: Code duplicated, block: B:169:0x0347 */
    public final void C(boolean z) {
        long j;
        long j2;
        boolean z2;
        long jMax;
        boolean z3;
        long j3;
        long j4;
        long j5;
        t54 t54Var;
        int i;
        long jMin;
        t54 t54Var2;
        long j6;
        float f;
        t54 t54Var3;
        SparseArray sparseArray;
        int i2;
        boolean z4;
        pz e;
        SparseArray sparseArray2;
        sg0[] sg0VarArr;
        u11 u11Var = this.T;
        long j7 = this.M;
        SparseArray sparseArray3 = this.R;
        boolean z5 = false;
        int i3 = 0;
        while (i3 < sparseArray3.size()) {
            int iKeyAt = sparseArray3.keyAt(i3);
            if (iKeyAt >= this.k0) {
                t11 t11Var = (t11) sparseArray3.valueAt(i3);
                o11 o11Var = this.d0;
                int i4 = iKeyAt - this.k0;
                t11Var.R = o11Var;
                t11Var.S = i4;
                m65 m65Var = t11Var.J;
                m65Var.E = z5;
                m65Var.C = o11Var;
                Iterator it = m65Var.B.entrySet().iterator();
                while (it.hasNext()) {
                    int i5 = i3;
                    if (((Long) ((Map.Entry) it.next()).getKey()).longValue() < m65Var.C.h) {
                        it.remove();
                    }
                    i3 = i5;
                }
                i2 = i3;
                sg0[] sg0VarArr2 = t11Var.O;
                if (sg0VarArr2 != null) {
                    int length = sg0VarArr2.length;
                    int i6 = 0;
                    while (i6 < length) {
                        z71 z71Var = (z71) sg0VarArr2[i6].B;
                        x71[] x71VarArr = z71Var.i;
                        try {
                            z71Var.k = o11Var;
                            z71Var.l = i4;
                            long jD = o11Var.d(i4);
                            try {
                                ArrayList arrayListI = z71Var.i();
                                sparseArray2 = sparseArray3;
                                sg0VarArr = sg0VarArr2;
                                int i7 = 0;
                                while (i7 < x71VarArr.length) {
                                    try {
                                        x71[] x71VarArr2 = x71VarArr;
                                        x71VarArr2[i7] = x71VarArr2[i7].a(jD, (g26) arrayListI.get(z71Var.j.i(i7)));
                                        i7++;
                                        x71VarArr = x71VarArr2;
                                    } catch (pz e2) {
                                        e = e2;
                                        z71Var.m = e;
                                    }
                                }
                            } catch (pz e3) {
                                e = e3;
                                sparseArray2 = sparseArray3;
                                sg0VarArr = sg0VarArr2;
                            }
                        } catch (pz e4) {
                            e = e4;
                            sparseArray2 = sparseArray3;
                            sg0VarArr = sg0VarArr2;
                        }
                        i6++;
                        sparseArray3 = sparseArray2;
                        sg0VarArr2 = sg0VarArr;
                    }
                    sparseArray = sparseArray3;
                    z4 = true;
                    t11Var.N.h(t11Var);
                } else {
                    sparseArray = sparseArray3;
                    z4 = true;
                }
                t11Var.T = o11Var.b(i4).d;
                for (kv1 kv1Var : t11Var.P) {
                    for (lv1 lv1Var : t11Var.T) {
                        if (lv1Var.a().equals(kv1Var.B.a())) {
                            kv1Var.a(lv1Var, (o11Var.d && i4 == o11Var.m.size() + (-1)) ? z4 : false);
                            break;
                        }
                    }
                }
            } else {
                sparseArray = sparseArray3;
                i2 = i3;
            }
            i3 = i2 + 1;
            sparseArray3 = sparseArray;
            z5 = false;
        }
        int i8 = 1;
        m25 m25VarB = this.d0.b(0);
        int size = this.d0.m.size() - 1;
        m25 m25VarB2 = this.d0.b(size);
        long jD2 = this.d0.d(size);
        long jO = sq7.O(sq7.A(this.h0));
        long jD3 = this.d0.d(0);
        long j8 = m25VarB.b;
        List list = m25VarB.c;
        long jO2 = sq7.O(j8);
        boolean zY = y(m25VarB);
        int i9 = 0;
        while (true) {
            m25 m25Var = m25VarB;
            if (i9 >= list.size()) {
                j = 0;
                break;
            }
            i8 i8Var = (i8) list.get(i9);
            j = 0;
            List list2 = i8Var.c;
            int i10 = i8Var.b;
            boolean z6 = (i10 == i8 || i10 == 2) ? false : true;
            if ((!zY || !z6) && !list2.isEmpty()) {
                z11 z11VarB = ((g26) list2.get(0)).b();
                if (z11VarB == null || z11VarB.F(jD3, jO) == 0) {
                    jO2 = jO2;
                    break;
                }
                jO2 = Math.max(jO2, z11VarB.c(z11VarB.j(jD3, jO)) + jO2);
            }
            i9++;
            i8 = 1;
            m25VarB = m25Var;
        }
        long j9 = m25VarB2.b;
        List list3 = m25VarB2.c;
        long jO3 = sq7.O(j9);
        boolean zY2 = y(m25VarB2);
        long jMin2 = Long.MAX_VALUE;
        int i11 = 0;
        while (true) {
            if (i11 >= list3.size()) {
                j2 = jMin2;
                break;
            }
            i8 i8Var2 = (i8) list3.get(i11);
            long j10 = jO3;
            List list4 = i8Var2.c;
            int i12 = i8Var2.b;
            boolean z7 = (i12 == 1 || i12 == 2) ? false : true;
            if ((!zY2 || !z7) && !list4.isEmpty()) {
                z11 z11VarB2 = ((g26) list4.get(0)).b();
                if (z11VarB2 == null) {
                    j2 = j10 + jD2;
                    break;
                }
                long jF = z11VarB2.F(jD2, jO);
                if (jF == j) {
                    j2 = j10;
                    break;
                } else {
                    long j11 = (z11VarB2.j(jD2, jO) + jF) - 1;
                    jMin2 = Math.min(jMin2, z11VarB2.g(j11, jD2) + z11VarB2.c(j11) + j10);
                }
            }
            i11++;
            jO3 = j10;
            jO2 = jO2;
        }
        if (!this.d0.d) {
            z2 = false;
            break;
        }
        int i13 = 0;
        while (true) {
            if (i13 >= list3.size()) {
                z2 = true;
                break;
            }
            z11 z11VarB3 = ((g26) ((i8) list3.get(i13)).c.get(0)).b();
            if (z11VarB3 == null || z11VarB3.A()) {
                z2 = false;
                break;
            }
            i13++;
        }
        if (z2) {
            long j12 = this.d0.f;
            if (j12 != -9223372036854775807L) {
                jMax = Math.max(jO2, j2 - sq7.O(j12));
            } else {
                jMax = jO2;
            }
        } else {
            jMax = jO2;
        }
        long j13 = j2 - jMax;
        o11 o11Var2 = this.d0;
        if (o11Var2.d) {
            t78.s(o11Var2.a != -9223372036854775807L);
            long jO4 = (jO - sq7.O(this.d0.a)) - jMax;
            t54 t54Var4 = c().c;
            long jC0 = sq7.c0(jO4);
            j3 = -9223372036854775807L;
            long j14 = t54Var4.c;
            if (j14 != -9223372036854775807L) {
                jMin = Math.min(jC0, j14);
            } else {
                s54 s54Var = this.d0.j;
                if (s54Var != null) {
                    long j15 = s54Var.c;
                    if (j15 != -9223372036854775807L) {
                        jMin = Math.min(jC0, j15);
                    } else {
                        jMin = jC0;
                    }
                } else {
                    jMin = jC0;
                }
            }
            long jC1 = sq7.c0(jO4 - j13);
            if (jC1 < j && jMin > j) {
                jC1 = j;
            }
            boolean z8 = z2;
            long j16 = this.d0.c;
            if (j16 != -9223372036854775807L) {
                jC1 = Math.min(jC1 + j16, jC0);
            }
            long jK = jC1;
            long j17 = t54Var4.b;
            if (j17 != -9223372036854775807L) {
                jK = sq7.k(j17, jK, jC0);
            } else {
                s54 s54Var2 = this.d0.j;
                if (s54Var2 != null) {
                    long j18 = s54Var2.b;
                    if (j18 != -9223372036854775807L) {
                        jK = sq7.k(j18, jK, jC0);
                    }
                }
            }
            long j19 = jK;
            long j20 = j19 > jMin ? j19 : jMin;
            synchronized (this) {
                t54Var2 = this.m0;
            }
            long jK2 = t54Var2.a;
            if (jK2 == -9223372036854775807L) {
                o11 o11Var3 = this.d0;
                s54 s54Var3 = o11Var3.j;
                if (s54Var3 != null) {
                    long j21 = s54Var3.a;
                    if (j21 != -9223372036854775807L) {
                        jK2 = j21;
                    } else {
                        jK2 = o11Var3.g;
                        if (jK2 == -9223372036854775807L) {
                            jK2 = this.L;
                        }
                    }
                } else {
                    jK2 = o11Var3.g;
                    if (jK2 == -9223372036854775807L) {
                        jK2 = this.L;
                    }
                }
            }
            if (jK2 < j19) {
                jK2 = j19;
            }
            if (jK2 > j20) {
                jK2 = sq7.k(sq7.c0(jO4 - Math.min(j7, j13 / 2)), j19, j20);
            }
            long j22 = j20;
            float f2 = t54Var4.d;
            if (f2 == -3.4028235E38f) {
                s54 s54Var4 = this.d0.j;
                f2 = s54Var4 != null ? s54Var4.d : -3.4028235E38f;
            }
            float f3 = t54Var4.e;
            if (f3 == -3.4028235E38f) {
                s54 s54Var5 = this.d0.j;
                f3 = s54Var5 != null ? s54Var5.e : -3.4028235E38f;
            }
            if (f2 == -3.4028235E38f && f3 == -3.4028235E38f) {
                s54 s54Var6 = this.d0.j;
                j6 = jO4;
                z3 = z8;
                if (s54Var6 == null || s54Var6.a == -9223372036854775807L) {
                    f2 = 1.0f;
                    f = 1.0f;
                } else {
                    f = f3;
                }
            } else {
                j6 = jO4;
                z3 = z8;
                f = f3;
            }
            s54 s54Var7 = new s54();
            s54Var7.a = jK2;
            s54Var7.b = j19;
            s54Var7.c = j22;
            s54Var7.d = f2;
            s54Var7.e = f;
            t54 t54Var5 = new t54(s54Var7);
            synchronized (this) {
                this.m0 = t54Var5;
            }
            long jC2 = sq7.c0(jMax) + this.d0.a;
            synchronized (this) {
                t54Var3 = this.m0;
            }
            long jO5 = j6 - sq7.O(t54Var3.a);
            long jMin3 = Math.min(j7, j13 / 2);
            j5 = jO5 < jMin3 ? jMin3 : jO5;
            j4 = jC2;
        } else {
            z3 = z2;
            j3 = -9223372036854775807L;
            j4 = -9223372036854775807L;
            j5 = j;
        }
        long jO6 = jMax - sq7.O(m25VarB.b);
        o11 o11Var4 = this.d0;
        long j23 = o11Var4.a;
        long j24 = this.h0;
        int i14 = this.k0;
        y54 y54VarC = c();
        if (this.d0.d) {
            synchronized (this) {
                t54Var = this.m0;
            }
        } else {
            t54Var = null;
        }
        s(new v11(j23, j4, j24, i14, jO6, j13, j5, o11Var4, y54VarC, t54Var));
        if (this.E) {
            return;
        }
        this.a0.removeCallbacks(u11Var);
        if (z3) {
            Handler handler = this.a0;
            o11 o11Var5 = this.d0;
            long jA = sq7.A(this.h0);
            int size2 = o11Var5.m.size() - 1;
            m25 m25VarB3 = o11Var5.b(size2);
            long j25 = m25VarB3.b;
            List list5 = m25VarB3.c;
            long jO7 = sq7.O(j25);
            long jD4 = o11Var5.d(size2);
            long jO8 = sq7.O(jA);
            long jO9 = sq7.O(o11Var5.a);
            long jO10 = sq7.O(o11Var5.e);
            if (jO10 == j3 || jO10 >= 5000000) {
                jO10 = 5000000;
            }
            int i15 = 0;
            while (i15 < list5.size()) {
                List list6 = ((i8) list5.get(i15)).c;
                if (list6.isEmpty()) {
                    i = i15;
                } else {
                    i = i15;
                    z11 z11VarB4 = ((g26) list6.get(0)).b();
                    if (z11VarB4 != null) {
                        long jL = (z11VarB4.l(jD4, jO8) + (jO9 + jO7)) - jO8;
                        if (jL > j && (jL < jO10 - 100000 || (jL > jO10 && jL < jO10 + 100000))) {
                            jO10 = jL;
                        }
                    }
                }
                i15 = i + 1;
            }
            handler.postDelayed(u11Var, pb6.l(jO10, 1000L, RoundingMode.CEILING));
        }
        if (this.e0) {
            E();
            return;
        }
        if (z) {
            o11 o11Var6 = this.d0;
            if (o11Var6.d) {
                long j26 = o11Var6.e;
                if (j26 != j3) {
                    if (j26 == j) {
                        j26 = 5000;
                    }
                    this.a0.postDelayed(this.S, Math.max(j, (this.f0 + j26) - SystemClock.elapsedRealtime()));
                }
            }
        }
    }

    public final void D(hi4 hi4Var, c15 c15Var) {
        w21 w21Var = this.W;
        Uri uri = Uri.parse(hi4Var.c);
        Map map = Collections.EMPTY_MAP;
        t78.o(uri, "The uri must be set.");
        this.X.Q(new d15(w21Var, new f31(uri, 0L, 1, null, map, 0L, -1L, null, 1), 5, c15Var), new x11(0, this), 1);
    }

    public final void E() {
        Uri uri;
        this.a0.removeCallbacks(this.S);
        if (this.X.I()) {
            return;
        }
        if (this.X.M()) {
            this.e0 = true;
            return;
        }
        synchronized (this.Q) {
            uri = this.b0;
        }
        this.e0 = false;
        Map map = Collections.EMPTY_MAP;
        t78.o(uri, "The uri must be set.");
        d15 d15Var = new d15(this.W, new f31(uri, 0L, 1, null, map, 0L, -1L, null, 1), 4, this.O);
        pm4 pm4Var = this.P;
        this.J.getClass();
        this.X.Q(d15Var, pm4Var, 3);
    }

    public final boolean a(y54 y54Var) {
        u54 u54Var = c().b;
        u54Var.getClass();
        u54 u54Var2 = y54Var.b;
        return u54Var2 != null && u54Var2.a.equals(u54Var.a) && u54Var2.e.equals(u54Var.e) && Objects.equals(u54Var2.c, u54Var.c);
    }

    public final k64 b(z84 z84Var, r9 r9Var, long j) {
        int iIntValue = ((Integer) z84Var.a).intValue() - this.k0;
        qi2 qi2VarK = k(z84Var);
        wm1 wm1Var = new wm1(((xx) this).A.c, 0, z84Var);
        int i = this.k0 + iIntValue;
        o11 o11Var = this.d0;
        h71 h71Var = this.Y;
        long j2 = this.h0;
        g75 g75Var = ((xx) this).D;
        g75Var.getClass();
        t11 t11Var = new t11(i, o11Var, this.K, iIntValue, this.G, h71Var, this.I, wm1Var, this.J, qi2VarK, j2, this.V, r9Var, this.H, this.U, g75Var);
        this.R.put(i, t11Var);
        return t11Var;
    }

    public final synchronized y54 c() {
        return this.l0;
    }

    public final void d() {
        this.V.b();
    }

    public final synchronized void h(y54 y54Var) {
        this.l0 = y54Var;
        this.m0 = y54Var.c;
    }

    public final void i(k64 k64Var) {
        t11 t11Var = (t11) k64Var;
        m65 m65Var = t11Var.J;
        m65Var.F = true;
        m65Var.A.removeCallbacksAndMessages(null);
        for (sg0 sg0Var : t11Var.O) {
            sg0Var.C(t11Var);
        }
        t11Var.N = null;
        this.R.remove(t11Var.x);
    }

    public final void r(h71 h71Var) {
        this.Y = h71Var;
        Looper looperMyLooper = Looper.myLooper();
        g75 g75Var = ((xx) this).D;
        g75Var.getClass();
        an1 an1Var = this.I;
        an1Var.e(looperMyLooper, g75Var);
        an1Var.b();
        if (this.E) {
            C(false);
            return;
        }
        this.W = this.F.m();
        this.X = new t58("DashMediaSource", 2);
        this.a0 = sq7.p(null);
        E();
    }

    public final void u() {
        this.e0 = false;
        this.W = null;
        t58 t58Var = this.X;
        if (t58Var != null) {
            t58Var.O(null);
            this.X = null;
        }
        t54 t54Var = c().c;
        synchronized (this) {
            this.m0 = t54Var;
        }
        this.f0 = 0L;
        this.g0 = 0L;
        this.b0 = this.c0;
        this.Z = null;
        Handler handler = this.a0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.a0 = null;
        }
        this.h0 = -9223372036854775807L;
        this.i0 = 0;
        this.j0 = -9223372036854775807L;
        this.R.clear();
        fk6 fk6Var = this.K;
        ((HashMap) fk6Var.x).clear();
        ((HashMap) fk6Var.y).clear();
        ((HashMap) fk6Var.z).clear();
        this.I.a();
    }

    public final void z() {
        boolean z;
        t58 t58Var = this.X;
        no2 no2Var = new no2(this);
        synchronized (hj7.d) {
            z = hj7.e;
        }
        if (z) {
            no2Var.a0();
            return;
        }
        if (t58Var == null) {
            t58Var = new t58("SntpClient", 2);
        }
        t58Var.Q(new ph4(7), new x11(1, no2Var), 1);
    }
}
