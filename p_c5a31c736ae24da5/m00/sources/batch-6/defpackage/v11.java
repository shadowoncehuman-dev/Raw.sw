package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class v11 extends kb7 {
    public final long e;
    public final long f;
    public final long g;
    public final int h;
    public final long i;
    public final long j;
    public final long k;
    public final o11 l;
    public final y54 m;
    public final t54 n;

    public v11(long j, long j2, long j3, int i, long j4, long j5, long j6, o11 o11Var, y54 y54Var, t54 t54Var) {
        t78.s(o11Var.d == (t54Var != null));
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = i;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = o11Var;
        this.m = y54Var;
        this.n = t54Var;
    }

    public final int b(Object obj) {
        int iIntValue;
        if ((obj instanceof Integer) && (iIntValue = ((Integer) obj).intValue() - this.h) >= 0 && iIntValue < h()) {
            return iIntValue;
        }
        return -1;
    }

    public final hb7 f(int i, hb7 hb7Var, boolean z) {
        t78.l(i, h());
        o11 o11Var = this.l;
        String str = z ? o11Var.b(i).a : null;
        Integer numValueOf = z ? Integer.valueOf(this.h + i) : null;
        long jD = o11Var.d(i);
        long jO = sq7.O(o11Var.b(i).b - o11Var.b(0).b) - this.i;
        hb7Var.getClass();
        hb7Var.h(str, numValueOf, 0, jD, jO, f8.c, false);
        return hb7Var;
    }

    public final int h() {
        return this.l.m.size();
    }

    public final Object l(int i) {
        t78.l(i, h());
        return Integer.valueOf(this.h + i);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00c8 */
    public final jb7 m(int i, jb7 jb7Var, long j) {
        boolean z;
        long j2;
        boolean z2;
        long j3;
        z11 z11VarB;
        t78.l(i, 1);
        o11 o11Var = this.l;
        boolean z3 = o11Var.d;
        long jC = this.k;
        if (z3 && o11Var.e != -9223372036854775807L && o11Var.b == -9223372036854775807L) {
            long j4 = 0;
            if (j > 0) {
                jC += j;
                if (jC > this.j) {
                    z = true;
                    jC = -9223372036854775807L;
                    j2 = -9223372036854775807L;
                }
                Object obj = jb7.p;
                if (o11Var.d || o11Var.e == j2 || o11Var.b != j2) {
                    z2 = false;
                } else {
                    z2 = z;
                }
                jb7Var.b(obj, this.m, o11Var, this.e, this.f, this.g, true, z2, this.n, jC, this.j, 0, h() - 1, this.i);
                return jb7Var;
            }
            long j5 = this.i + jC;
            long jD = o11Var.d(0);
            int i2 = 0;
            while (i2 < o11Var.m.size() - 1 && j5 >= jD) {
                j5 -= jD;
                i2++;
                jD = o11Var.d(i2);
            }
            m25 m25VarB = o11Var.b(i2);
            List list = m25VarB.c;
            z = true;
            int size = list.size();
            j2 = -9223372036854775807L;
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    j3 = j4;
                    i3 = -1;
                    break;
                }
                j3 = j4;
                if (((i8) list.get(i3)).b == 2) {
                    break;
                }
                i3++;
                j4 = j3;
            }
            if (i3 != -1 && (z11VarB = ((g26) ((i8) m25VarB.c.get(i3)).c.get(0)).b()) != null && z11VarB.E(jD) != j3) {
                jC = (z11VarB.c(z11VarB.s(j5, jD)) + jC) - j5;
            }
        } else {
            z = true;
            j2 = -9223372036854775807L;
        }
        Object obj2 = jb7.p;
        if (o11Var.d) {
            z2 = false;
        } else {
            z2 = false;
        }
        jb7Var.b(obj2, this.m, o11Var, this.e, this.f, this.g, true, z2, this.n, jC, this.j, 0, h() - 1, this.i);
        return jb7Var;
    }

    public final int o() {
        return 1;
    }
}
