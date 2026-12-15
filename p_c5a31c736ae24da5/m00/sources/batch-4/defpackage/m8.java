package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m8 extends vy {
    public final h71 g;
    public final long h;
    public final long i;
    public final long j;
    public final int k;
    public final int l;
    public final float m;
    public final float n;
    public final e33 o;
    public final j57 p;
    public float q;
    public int r;
    public int s;
    public long t;
    public d44 u;

    public m8(md7 md7Var, int[] iArr, h71 h71Var, e33 e33Var) {
        super(md7Var, iArr);
        this.g = h71Var;
        this.h = 10000000L;
        this.i = 25000000L;
        this.j = 25000000L;
        this.k = 1279;
        this.l = 719;
        this.m = 0.7f;
        this.n = 0.75f;
        this.o = e33.k(e33Var);
        this.p = j57.a;
        this.q = 1.0f;
        this.s = 0;
        this.t = -9223372036854775807L;
    }

    public static void t(ArrayList arrayList, long[] jArr) {
        long j = 0;
        for (long j2 : jArr) {
            j += j2;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            b33 b33Var = (b33) arrayList.get(i);
            if (b33Var != null) {
                b33Var.c(new l8(j, jArr[i]));
            }
        }
    }

    public static long v(List list) {
        if (!list.isEmpty()) {
            d44 d44Var = (d44) sn2.m(list);
            long j = ((og0) d44Var).D;
            if (j != -9223372036854775807L) {
                long j2 = ((og0) d44Var).E;
                if (j2 != -9223372036854775807L) {
                    return j2 - j;
                }
            }
        }
        return -9223372036854775807L;
    }

    public final void b(long j, long j2, long j3, List list, e44[] e44VarArr) {
        long jV;
        this.p.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int i = this.r;
        if (i >= e44VarArr.length || !e44VarArr[i].next()) {
            int length = e44VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    jV = v(list);
                    break;
                }
                e44 e44Var = e44VarArr[i2];
                if (e44Var.next()) {
                    jV = e44Var.e() - e44Var.b();
                    break;
                }
                i2++;
            }
        } else {
            e44 e44Var2 = e44VarArr[this.r];
            jV = e44Var2.e() - e44Var2.b();
        }
        int i3 = this.s;
        if (i3 == 0) {
            this.s = 1;
            this.r = u(jElapsedRealtime);
            return;
        }
        int i4 = this.r;
        int iE = list.isEmpty() ? -1 : e(((og0) ((d44) sn2.m(list))).A);
        if (iE != -1) {
            i3 = ((og0) ((d44) sn2.m(list))).B;
            i4 = iE;
        }
        int iU = u(jElapsedRealtime);
        if (iU != i4 && !a(i4, jElapsedRealtime)) {
            ue2[] ue2VarArr = ((vy) this).d;
            ue2 ue2Var = ue2VarArr[i4];
            ue2 ue2Var2 = ue2VarArr[iU];
            long jMin = this.h;
            if (j3 != -9223372036854775807L) {
                jMin = Math.min((long) ((jV != -9223372036854775807L ? j3 - jV : j3) * this.n), jMin);
            }
            int i5 = ue2Var2.j;
            int i6 = ue2Var.j;
            if ((i5 > i6 && j2 < jMin) || (i5 < i6 && j2 >= this.i)) {
                iU = i4;
            }
        }
        if (iU != i4) {
            i3 = 3;
        }
        this.s = i3;
        this.r = iU;
    }

    public final int d() {
        return this.r;
    }

    public final void disable() {
        this.u = null;
    }

    public final void enable() {
        this.t = -9223372036854775807L;
        this.u = null;
    }

    public final int j(long j, List list) {
        int i;
        int i2;
        this.p.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = this.t;
        if (j2 != -9223372036854775807L && jElapsedRealtime - j2 < 1000 && (list.isEmpty() || ((d44) sn2.m(list)).equals(this.u))) {
            return list.size();
        }
        this.t = jElapsedRealtime;
        this.u = list.isEmpty() ? null : (d44) sn2.m(list);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long jC = sq7.C(((og0) ((d44) list.get(size - 1))).D - j, this.q);
        long j3 = this.j;
        if (jC >= j3) {
            v(list);
            ue2 ue2Var = ((vy) this).d[u(jElapsedRealtime)];
            for (int i3 = 0; i3 < size; i3++) {
                d44 d44Var = (d44) list.get(i3);
                ue2 ue2Var2 = ((og0) d44Var).A;
                if (sq7.C(((og0) d44Var).D - j, this.q) >= j3 && ue2Var2.j < ue2Var.j && (i = ue2Var2.v) != -1 && i <= this.l && (i2 = ue2Var2.u) != -1 && i2 <= this.k && i < ue2Var.v) {
                    return i3;
                }
            }
        }
        return size;
    }

    public final int m() {
        return this.s;
    }

    public final void o(float f) {
        this.q = f;
    }

    public final Object p() {
        return null;
    }

    public final int u(long j) {
        long j2;
        h71 h71Var = this.g;
        synchronized (h71Var) {
            j2 = h71Var.l;
        }
        long j3 = (long) (j2 * this.m);
        this.g.getClass();
        long j4 = (long) (j3 / this.q);
        if (!this.o.isEmpty()) {
            int i = 1;
            while (i < this.o.size() - 1 && ((l8) this.o.get(i)).a < j4) {
                i++;
            }
            l8 l8Var = (l8) this.o.get(i - 1);
            l8 l8Var2 = (l8) this.o.get(i);
            long j5 = l8Var.a;
            float f = (j4 - j5) / (l8Var2.a - j5);
            long j6 = l8Var.b;
            j4 = j6 + ((long) (f * (l8Var2.b - j6)));
        }
        int i2 = 0;
        for (int i3 = 0; i3 < ((vy) this).b; i3++) {
            if (j == Long.MIN_VALUE || !a(i3, j)) {
                if (((vy) this).d[i3].j <= j4) {
                    return i3;
                }
                i2 = i3;
            }
        }
        return i2;
    }
}
