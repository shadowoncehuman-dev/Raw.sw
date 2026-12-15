package defpackage;

import android.os.SystemClock;
import android.os.Trace;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fu7 {
    public final s58 a;
    public final zt7 b;
    public final v40 c = new v40();
    public final z40 d = new z40();
    public final z40 e = new z40();
    public final a50 f;
    public final au7 g;
    public long h;
    public long i;
    public long j;
    public nv7 k;
    public long l;

    public fu7(s58 s58Var, zt7 zt7Var, au7 au7Var) {
        this.a = s58Var;
        this.b = zt7Var;
        this.g = au7Var;
        a50 a50Var = new a50();
        int iHighestOneBit = Integer.bitCount(16) != 1 ? Integer.highestOneBit(15) << 1 : 16;
        a50Var.x = 0;
        a50Var.y = -1;
        a50Var.z = 0;
        a50Var.B = new long[iHighestOneBit];
        a50Var.A = iHighestOneBit - 1;
        this.f = a50Var;
        this.h = -9223372036854775807L;
        this.k = nv7.d;
        this.i = -9223372036854775807L;
        this.j = -9223372036854775807L;
    }

    public final void a(long j, long j2) {
        s58 s58Var = this.a;
        kc1 kc1Var = (kc1) s58Var.z;
        while (true) {
            a50 a50Var = this.f;
            int i = a50Var.z;
            if (i == 0) {
                return;
            }
            if (i == 0) {
                of7.c();
                return;
            }
            long j3 = ((long[]) a50Var.B)[a50Var.x];
            Long l = (Long) this.e.L(j3);
            zt7 zt7Var = this.b;
            if (l != null && l.longValue() != this.l) {
                this.l = l.longValue();
                zt7Var.e(2);
            }
            long j4 = this.l;
            zt7 zt7Var2 = this.b;
            v40 v40Var = this.c;
            int iA = zt7Var2.a(j3, j, j2, j4, false, false, v40Var);
            if (iA != 5 && iA != 4) {
                this.g.a(j3, v40Var.a);
            }
            if (iA == 0 || iA == 1) {
                this.i = j3;
                boolean z = iA == 0;
                long jD = a50Var.d();
                nv7 nv7Var = (nv7) this.d.L(jD);
                if (nv7Var != null && !nv7Var.equals(nv7.d) && !nv7Var.equals(this.k)) {
                    this.k = nv7Var;
                    te2 te2Var = new te2();
                    te2Var.t = nv7Var.a;
                    te2Var.u = nv7Var.b;
                    te2Var.m = je4.p("video/raw");
                    s58Var.y = new ue2(te2Var);
                    kc1Var.i.execute(new e(s58Var, 20, nv7Var));
                }
                long jNanoTime = z ? System.nanoTime() : v40Var.b;
                boolean z2 = zt7Var.e != 3;
                zt7Var.e = 3;
                zt7Var.l.getClass();
                zt7Var.g = sq7.O(SystemClock.elapsedRealtime());
                if (z2 && kc1Var.e != null) {
                    kc1Var.i.execute(new jc1(s58Var, 0));
                }
                ue2 ue2Var = (ue2) s58Var.y;
                kc1Var.j.d(jD, jNanoTime, ue2Var == null ? new ue2(new te2()) : ue2Var, null);
                v44 v44Var = (v44) kc1Var.d.remove();
                v44Var.c.M0(v44Var.a, v44Var.b, jNanoTime);
            } else if (iA == 2 || iA == 3) {
                this.i = j3;
                a50Var.d();
                kc1Var.i.execute(new jc1(s58Var, 1));
                v44 v44Var2 = (v44) kc1Var.d.remove();
                y44 y44Var = v44Var2.c;
                h44 h44Var = v44Var2.a;
                int i2 = v44Var2.b;
                Trace.beginSection("dropVideoBuffer");
                h44Var.e(i2);
                Trace.endSection();
                y44Var.R0(0, 1);
            } else {
                if (iA != 4) {
                    if (iA == 5) {
                        return;
                    }
                    a66.m(String.valueOf(iA));
                    return;
                }
                this.i = j3;
            }
        }
    }
}
