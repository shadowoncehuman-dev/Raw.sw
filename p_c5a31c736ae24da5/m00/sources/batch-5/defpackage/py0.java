package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class py0 implements l27 {
    public static final s70 z = new s70(new q80(9), hl4.y);
    public final e33 x;
    public final long[] y;

    /* JADX WARN: Code duplicated, block: B:37:0x00cf */
    public py0(g06 g06Var) {
        int i = g06Var.A;
        long j = -9223372036854775807L;
        int i2 = 0;
        if (i == 1) {
            c33 c33VarM = g06Var.m(0);
            Object next = c33VarM.next();
            if (c33VarM.hasNext()) {
                StringBuilder sb = new StringBuilder("expected one element but was: <");
                sb.append(next);
                while (i2 < 4 && c33VarM.hasNext()) {
                    sb.append(", ");
                    sb.append(c33VarM.next());
                    i2++;
                }
                if (c33VarM.hasNext()) {
                    sb.append(", ...");
                }
                sb.append('>');
                throw new IllegalArgumentException(sb.toString());
            }
            oy0 oy0Var = (oy0) next;
            long j2 = oy0Var.b;
            long j3 = oy0Var.c;
            long j4 = j2 == -9223372036854775807L ? 0L : j2;
            e33 e33Var = oy0Var.a;
            if (j3 == -9223372036854775807L) {
                this.x = e33.o(e33Var);
                this.y = new long[]{j4};
                return;
            } else {
                c33 c33Var = e33.y;
                this.x = e33.r(e33Var, g06.B);
                this.y = new long[]{j4, j3 + j4};
                return;
            }
        }
        long[] jArr = new long[i * 2];
        this.y = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        g06 g06VarT = e33.t(z, g06Var);
        int i3 = 0;
        while (i2 < g06VarT.A) {
            oy0 oy0Var2 = (oy0) g06VarT.get(i2);
            long j5 = oy0Var2.b;
            long j6 = oy0Var2.c;
            e33 e33Var2 = oy0Var2.a;
            j5 = j5 == j ? 0L : j5;
            long j7 = j5 + j6;
            if (i3 != 0) {
                int i4 = i3 - 1;
                long j8 = this.y[i4];
                if (j8 < j5) {
                    this.y[i3] = j5;
                    arrayList.add(e33Var2);
                    i3++;
                } else if (j8 == j5 && ((e33) arrayList.get(i4)).isEmpty()) {
                    arrayList.set(i4, e33Var2);
                } else {
                    q40.I("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
                    this.y[i4] = j5;
                    arrayList.set(i4, e33Var2);
                }
            } else {
                this.y[i3] = j5;
                arrayList.add(e33Var2);
                i3++;
            }
            if (j6 != j) {
                this.y[i3] = j7;
                arrayList.add(g06.B);
                i3++;
            }
            i2++;
            j = j;
        }
        this.x = e33.k(arrayList);
    }

    public final int d(long j) {
        int iB = sq7.b(this.y, j, false);
        if (iB < this.x.size()) {
            return iB;
        }
        return -1;
    }

    public final long e(int i) {
        t78.g(i < this.x.size());
        return this.y[i];
    }

    public final List h(long j) {
        int iF = sq7.f(this.y, j, false);
        if (iF != -1) {
            return (e33) this.x.get(iF);
        }
        c33 c33Var = e33.y;
        return g06.B;
    }

    public final int j() {
        return this.x.size();
    }
}
