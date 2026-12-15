package defpackage;

import android.util.Pair;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class n64 {
    public final y61 c;
    public final p57 d;
    public final js e;
    public long f;
    public int g;
    public boolean h;
    public l64 i;
    public l64 j;
    public l64 k;
    public l64 l;
    public l64 m;
    public int n;
    public Object o;
    public long p;
    public final hb7 a = new hb7();
    public final jb7 b = new jb7();
    public ArrayList q = new ArrayList();

    public n64(y61 y61Var, p57 p57Var, js jsVar) {
        this.c = y61Var;
        this.d = p57Var;
        this.e = jsVar;
    }

    public static z84 o(kb7 kb7Var, Object obj, long j, long j2, jb7 jb7Var, hb7 hb7Var) {
        kb7Var.g(obj, hb7Var);
        kb7Var.n(hb7Var.c, jb7Var);
        kb7Var.b(obj);
        int i = hb7Var.g.a;
        if (i != 0) {
            if (i == 1) {
                hb7Var.f(0);
            }
            hb7Var.g.getClass();
            hb7Var.g(0);
        }
        kb7Var.g(obj, hb7Var);
        int iC = hb7Var.c(j);
        return iC == -1 ? new z84(obj, j2, hb7Var.b(j)) : new z84(obj, iC, hb7Var.e(iC), j2, -1);
    }

    public final l64 a() {
        l64 l64Var = this.i;
        if (l64Var == null) {
            return null;
        }
        if (l64Var == this.j) {
            this.j = l64Var.m;
        }
        if (l64Var == this.k) {
            this.k = l64Var.m;
        }
        l64Var.i();
        int i = this.n - 1;
        this.n = i;
        if (i == 0) {
            this.l = null;
            l64 l64Var2 = this.i;
            this.o = l64Var2.b;
            this.p = l64Var2.g.a.d;
        }
        this.i = this.i.m;
        l();
        return this.i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        l64 l64Var = this.i;
        l64Var.getClass();
        this.o = l64Var.b;
        this.p = l64Var.g.a.d;
        while (l64Var != null) {
            l64Var.i();
            l64Var = l64Var.m;
        }
        this.i = null;
        this.l = null;
        this.j = null;
        this.k = null;
        this.n = 0;
        l();
    }

    public final m64 c(kb7 kb7Var, l64 l64Var, long j) {
        kb7 kb7Var2;
        Object obj;
        long j2;
        long jLongValue;
        long j3;
        m64 m64Var = l64Var.g;
        long j4 = (l64Var.p + m64Var.e) - j;
        if (!m64Var.h) {
            z84 z84Var = m64Var.a;
            Object obj2 = z84Var.a;
            int i = z84Var.e;
            hb7 hb7Var = this.a;
            kb7Var.g(obj2, hb7Var);
            boolean z = m64Var.g;
            if (!z84Var.b()) {
                if (i != -1) {
                    hb7Var.f(i);
                }
                int iE = hb7Var.e(i);
                hb7Var.g(i);
                if (iE != hb7Var.g.a(i).a) {
                    return e(kb7Var, z84Var.a, z84Var.e, iE, m64Var.e, z84Var.d, z);
                }
                kb7Var.g(obj2, hb7Var);
                hb7Var.d(i);
                hb7Var.g.a(i).getClass();
                return f(kb7Var, z84Var.a, 0L, m64Var.e, z84Var.d, false);
            }
            int i2 = z84Var.b;
            int i3 = hb7Var.g.a(i2).a;
            if (i3 != -1) {
                int iA = hb7Var.g.a(i2).a(z84Var.c);
                if (iA < i3) {
                    return e(kb7Var, z84Var.a, i2, iA, m64Var.c, z84Var.d, z);
                }
                long jLongValue2 = m64Var.c;
                if (jLongValue2 == -9223372036854775807L) {
                    kb7Var2 = kb7Var;
                    Pair pairJ = kb7Var2.j(this.b, hb7Var, hb7Var.c, -9223372036854775807L, Math.max(0L, j4));
                    if (pairJ != null) {
                        jLongValue2 = ((Long) pairJ.second).longValue();
                    }
                } else {
                    kb7Var2 = kb7Var;
                }
                int i4 = z84Var.b;
                kb7Var2.g(obj2, hb7Var);
                hb7Var.d(i4);
                hb7Var.g.a(i4).getClass();
                return f(kb7Var2, z84Var.a, Math.max(0L, jLongValue2), m64Var.c, z84Var.d, z);
            }
            return null;
        }
        m64 m64Var2 = l64Var.g;
        z84 z84Var2 = m64Var2.a;
        long j5 = m64Var2.c;
        long j6 = 0;
        int iD = kb7Var.d(kb7Var.b(z84Var2.a), this.a, this.b, this.g, this.h);
        if (iD == -1) {
            return null;
        }
        hb7 hb7Var2 = this.a;
        int i5 = kb7Var.f(iD, hb7Var2, true).c;
        Object obj3 = hb7Var2.b;
        obj3.getClass();
        long j7 = z84Var2.d;
        if (kb7Var.m(i5, this.b, 0L).m == iD) {
            Pair pairJ2 = kb7Var.j(this.b, this.a, i5, -9223372036854775807L, Math.max(0L, j4));
            if (pairJ2 == null) {
                return null;
            }
            Object obj4 = pairJ2.first;
            jLongValue = ((Long) pairJ2.second).longValue();
            l64 l64Var2 = l64Var.m;
            if (l64Var2 == null || !l64Var2.b.equals(obj4)) {
                long jQ = q(obj4);
                if (jQ == -1) {
                    jQ = this.f;
                    this.f = 1 + jQ;
                }
                j3 = jQ;
            } else {
                j3 = l64Var2.g.a.d;
            }
            j6 = -9223372036854775807L;
            obj = obj4;
            j2 = j3;
        } else {
            obj = obj3;
            j2 = j7;
            jLongValue = 0;
        }
        z84 z84VarO = o(kb7Var, obj, jLongValue, j2, this.b, this.a);
        if (j6 != -9223372036854775807L && j5 != -9223372036854775807L) {
            int i6 = kb7Var.g(z84Var2.a, hb7Var2).g.a;
            hb7Var2.g.getClass();
            if (i6 > 0) {
                hb7Var2.g(0);
            }
        }
        return d(kb7Var, z84VarO, j6, jLongValue);
    }

    public final m64 d(kb7 kb7Var, z84 z84Var, long j, long j2) {
        kb7Var.g(z84Var.a, this.a);
        boolean zB = z84Var.b();
        Object obj = z84Var.a;
        return zB ? e(kb7Var, obj, z84Var.b, z84Var.c, j, z84Var.d, false) : f(kb7Var, obj, j2, j, z84Var.d, false);
    }

    public final m64 e(kb7 kb7Var, Object obj, int i, int i2, long j, long j2, boolean z) {
        z84 z84Var = new z84(obj, i, i2, j2, -1);
        hb7 hb7Var = this.a;
        long jA = kb7Var.g(obj, hb7Var).a(i, i2);
        if (i2 == hb7Var.e(i)) {
            hb7Var.g.getClass();
        }
        hb7Var.g(i);
        long jMax = 0;
        if (jA != -9223372036854775807L && 0 >= jA) {
            jMax = Math.max(0L, jA - 1);
        }
        return new m64(z84Var, jMax, j, -9223372036854775807L, jA, z, false, false, false, false);
    }

    public final m64 f(kb7 kb7Var, Object obj, long j, long j2, long j3, boolean z) {
        long j4;
        hb7 hb7Var = this.a;
        kb7Var.g(obj, hb7Var);
        int iB = hb7Var.b(j);
        boolean z2 = false;
        if (iB != -1) {
            hb7Var.g(iB);
        } else if (hb7Var.g.a > 0) {
            hb7Var.g(0);
        }
        z84 z84Var = new z84(obj, j3, iB);
        if (!z84Var.b() && iB == -1) {
            z2 = true;
        }
        boolean zJ = j(kb7Var, z84Var);
        boolean zI = i(kb7Var, z84Var, z2);
        if (iB != -1) {
            hb7Var.g(iB);
        }
        if (iB != -1) {
            hb7Var.f(iB);
        }
        if (iB != -1) {
            hb7Var.d(iB);
            j4 = 0;
        } else {
            j4 = -9223372036854775807L;
        }
        long j5 = (j4 == -9223372036854775807L || j4 == Long.MIN_VALUE) ? hb7Var.d : j4;
        return new m64(z84Var, (j5 == -9223372036854775807L || j < j5) ? j : Math.max(0L, j5 - 1), j2, j4, j5, z, false, z2, zJ, zI);
    }

    public final l64 g() {
        return this.k;
    }

    public final m64 h(kb7 kb7Var, m64 m64Var) {
        long j;
        long jA;
        z84 z84Var = m64Var.a;
        boolean zB = z84Var.b();
        int i = z84Var.e;
        boolean z = !zB && i == -1;
        int i2 = z84Var.b;
        boolean zJ = j(kb7Var, z84Var);
        boolean zI = i(kb7Var, z84Var, z);
        Object obj = z84Var.a;
        hb7 hb7Var = this.a;
        kb7Var.g(obj, hb7Var);
        if (z84Var.b() || i == -1) {
            j = -9223372036854775807L;
        } else {
            hb7Var.d(i);
            j = 0;
        }
        if (z84Var.b()) {
            jA = hb7Var.a(i2, z84Var.c);
        } else {
            jA = (j == -9223372036854775807L || j == Long.MIN_VALUE) ? hb7Var.d : j;
        }
        if (z84Var.b()) {
            hb7Var.g(i2);
        } else if (i != -1) {
            hb7Var.g(i);
        }
        return new m64(z84Var, m64Var.b, m64Var.c, j, jA, m64Var.f, false, z, zJ, zI);
    }

    public final boolean i(kb7 kb7Var, z84 z84Var, boolean z) {
        int iB = kb7Var.b(z84Var.a);
        if (!kb7Var.m(kb7Var.f(iB, this.a, false).c, this.b, 0L).h) {
            if (kb7Var.d(iB, this.a, this.b, this.g, this.h) == -1 && z) {
                return true;
            }
        }
        return false;
    }

    public final boolean j(kb7 kb7Var, z84 z84Var) {
        boolean z = !z84Var.b() && z84Var.e == -1;
        Object obj = z84Var.a;
        if (z) {
            if (kb7Var.m(kb7Var.g(obj, this.a).c, this.b, 0L).n == kb7Var.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void k() {
        l64 l64Var = this.m;
        if (l64Var == null || l64Var.h()) {
            this.m = null;
            for (int i = 0; i < this.q.size(); i++) {
                l64 l64Var2 = (l64) this.q.get(i);
                if (!l64Var2.h()) {
                    this.m = l64Var2;
                    return;
                }
            }
        }
    }

    public final void l() {
        b33 b33VarJ = e33.j();
        for (l64 l64Var = this.i; l64Var != null; l64Var = l64Var.m) {
            b33VarJ.c(l64Var.g.a);
        }
        l64 l64Var2 = this.j;
        this.d.c(new cs(this, b33VarJ, l64Var2 == null ? null : l64Var2.g.a, 13));
    }

    public final void m(long j) {
        l64 l64Var = this.l;
        if (l64Var != null) {
            t78.s(l64Var.m == null);
            if (l64Var.e) {
                l64Var.a.x(j - l64Var.p);
            }
        }
    }

    public final int n(l64 l64Var) {
        l64Var.getClass();
        int i = 0;
        if (l64Var != this.l) {
            this.l = l64Var;
            while (true) {
                l64Var = l64Var.m;
                if (l64Var == null) {
                    break;
                }
                if (l64Var == this.j) {
                    l64 l64Var2 = this.i;
                    this.j = l64Var2;
                    this.k = l64Var2;
                    i = 3;
                }
                if (l64Var == this.k) {
                    this.k = this.j;
                    i |= 2;
                }
                l64Var.i();
                this.n--;
            }
            l64 l64Var3 = this.l;
            l64Var3.getClass();
            if (l64Var3.m != null) {
                l64Var3.b();
                l64Var3.m = null;
                l64Var3.c();
            }
            l();
        }
        return i;
    }

    public final z84 p(kb7 kb7Var, Object obj, long j) {
        long jQ;
        int iB;
        Object obj2 = obj;
        hb7 hb7Var = this.a;
        int i = kb7Var.g(obj2, hb7Var).c;
        Object obj3 = this.o;
        if (obj3 == null || (iB = kb7Var.b(obj3)) == -1 || kb7Var.f(iB, hb7Var, false).c != i) {
            l64 l64Var = this.i;
            while (true) {
                if (l64Var == null) {
                    l64 l64Var2 = this.i;
                    while (true) {
                        if (l64Var2 == null) {
                            jQ = q(obj2);
                            if (jQ != -1) {
                                break;
                            }
                            jQ = this.f;
                            this.f = 1 + jQ;
                            if (this.i != null) {
                                break;
                            }
                            this.o = obj2;
                            this.p = jQ;
                            break;
                        }
                        int iB2 = kb7Var.b(l64Var2.b);
                        if (iB2 != -1 && kb7Var.f(iB2, hb7Var, false).c == i) {
                            jQ = l64Var2.g.a.d;
                            break;
                        }
                        l64Var2 = l64Var2.m;
                    }
                } else {
                    if (l64Var.b.equals(obj2)) {
                        jQ = l64Var.g.a.d;
                        break;
                    }
                    l64Var = l64Var.m;
                }
            }
        } else {
            jQ = this.p;
        }
        kb7Var.g(obj2, hb7Var);
        int i2 = hb7Var.c;
        jb7 jb7Var = this.b;
        kb7Var.n(i2, jb7Var);
        boolean z = false;
        for (int iB3 = kb7Var.b(obj); iB3 >= jb7Var.m; iB3--) {
            kb7Var.f(iB3, hb7Var, true);
            boolean z2 = hb7Var.g.a > 0;
            z |= z2;
            if (hb7Var.c(hb7Var.d) != -1) {
                obj2 = hb7Var.b;
                obj2.getClass();
            }
            if (z && (!z2 || hb7Var.d != 0)) {
                break;
            }
        }
        return o(kb7Var, obj2, j, jQ, this.b, this.a);
    }

    public final long q(Object obj) {
        for (int i = 0; i < this.q.size(); i++) {
            l64 l64Var = (l64) this.q.get(i);
            if (l64Var.b.equals(obj)) {
                return l64Var.g.a.d;
            }
        }
        return -1L;
    }

    public final int r(kb7 kb7Var) {
        kb7 kb7Var2;
        l64 l64Var;
        l64 l64Var2 = this.i;
        if (l64Var2 == null) {
            return 0;
        }
        int iB = kb7Var.b(l64Var2.b);
        while (true) {
            kb7Var2 = kb7Var;
            iB = kb7Var2.d(iB, this.a, this.b, this.g, this.h);
            while (true) {
                l64Var = l64Var2.m;
                if (l64Var == null || l64Var2.g.h) {
                    break;
                }
                l64Var2 = l64Var;
            }
            if (iB == -1 || l64Var == null || kb7Var2.b(l64Var.b) != iB) {
                break;
            }
            l64Var2 = l64Var;
            kb7Var = kb7Var2;
        }
        int iN = n(l64Var2);
        l64Var2.g = h(kb7Var2, l64Var2.g);
        return iN;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0099 */
    public final int s(kb7 kb7Var, long j, long j2, long j3) {
        m64 m64VarH;
        boolean z;
        l64 l64Var = this.i;
        l64 l64Var2 = null;
        while (true) {
            int i = 0;
            if (l64Var == null) {
                return 0;
            }
            m64 m64Var = l64Var.g;
            if (l64Var2 == null) {
                m64VarH = h(kb7Var, m64Var);
            } else {
                m64 m64VarC = c(kb7Var, l64Var2, j);
                if (m64VarC == null || m64Var.b != m64VarC.b || !m64Var.a.equals(m64VarC.a)) {
                    return n(l64Var2);
                }
                m64VarH = m64VarC;
            }
            long j4 = m64VarH.e;
            long j5 = m64Var.c;
            long j6 = m64Var.e;
            l64Var.g = m64VarH.a(j5);
            if (j6 != j4) {
                l64Var.k();
                long j7 = j4 == -9223372036854775807L ? Long.MAX_VALUE : j4 + l64Var.p;
                boolean z2 = l64Var == this.j && !l64Var.g.g && (j2 == Long.MIN_VALUE || j2 >= j7);
                boolean z3 = l64Var == this.k && (j3 == Long.MIN_VALUE || j3 >= j7);
                int iN = n(l64Var);
                if (iN != 0) {
                    return iN;
                }
                if (j6 == -9223372036854775807L && m64Var.d == Long.MIN_VALUE) {
                    long j8 = m64VarH.d;
                    if (j8 == -9223372036854775807L || j8 == Long.MIN_VALUE) {
                        z = false;
                    } else {
                        z = true;
                    }
                } else {
                    z = false;
                }
                if (z2 && (j6 != -9223372036854775807L || z)) {
                    i = 1;
                }
                return z3 ? i | 2 : i;
            }
            l64Var2 = l64Var;
            l64Var = l64Var.m;
        }
    }
}
