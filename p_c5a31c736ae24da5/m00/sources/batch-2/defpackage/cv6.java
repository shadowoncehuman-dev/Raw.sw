package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class cv6 extends u53 {
    public final y05 p = new y05();
    public final be0 q = new be0();
    public qb7 r;

    /* JADX WARN: Code duplicated, block: B:14:0x001a */
    public final jd4 m(od4 od4Var, ByteBuffer byteBuffer) {
        fd4 ev6Var;
        long j;
        long j2;
        y05 y05Var = this.p;
        be0 be0Var = this.q;
        qb7 qb7Var = this.r;
        if (qb7Var != null) {
            long j3 = od4Var.G;
            synchronized (qb7Var) {
                j2 = qb7Var.b;
            }
            if (j3 != j2) {
                qb7 qb7Var2 = new qb7(od4Var.D);
                this.r = qb7Var2;
                qb7Var2.a(od4Var.D - od4Var.G);
            }
        } else {
            qb7 qb7Var3 = new qb7(od4Var.D);
            this.r = qb7Var3;
            qb7Var3.a(od4Var.D - od4Var.G);
        }
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        y05Var.L(bArrArray, iLimit);
        be0Var.p(bArrArray, iLimit);
        be0Var.t(39);
        long jI = (((long) be0Var.i(1)) << 32) | ((long) be0Var.i(32));
        be0Var.t(20);
        int i = be0Var.i(12);
        int i2 = be0Var.i(8);
        y05Var.O(14);
        if (i2 == 0) {
            ev6Var = new ev6();
        } else if (i2 == 255) {
            long jC = y05Var.C();
            int i3 = i - 4;
            y05Var.k(new byte[i3], 0, i3);
            ev6Var = new mb5(jC, jI, 0);
        } else if (i2 == 4) {
            int iA = y05Var.A();
            ArrayList arrayList = new ArrayList(iA);
            for (int i4 = 0; i4 < iA; i4++) {
                y05Var.C();
                boolean z = (y05Var.A() & 128) != 0;
                ArrayList arrayList2 = new ArrayList();
                if (!z) {
                    int iA2 = y05Var.A();
                    boolean z2 = (iA2 & 64) != 0;
                    boolean z3 = (iA2 & 32) != 0;
                    if (z2) {
                        y05Var.C();
                    }
                    if (!z2) {
                        int iA3 = y05Var.A();
                        ArrayList arrayList3 = new ArrayList(iA3);
                        for (int i5 = 0; i5 < iA3; i5++) {
                            y05Var.A();
                            y05Var.C();
                            arrayList3.add(new kl4(7));
                        }
                        arrayList2 = arrayList3;
                    }
                    if (z3) {
                        y05Var.A();
                        y05Var.C();
                    }
                    y05Var.H();
                    y05Var.A();
                    y05Var.A();
                }
                fv6 fv6Var = new fv6();
                fv6Var.x = Collections.unmodifiableList(arrayList2);
                arrayList.add(fv6Var);
            }
            ev6Var = new gv6(arrayList);
        } else if (i2 == 5) {
            qb7 qb7Var4 = this.r;
            y05Var.C();
            boolean z4 = (y05Var.A() & 128) != 0;
            List list = Collections.EMPTY_LIST;
            if (z4) {
                j = -9223372036854775807L;
            } else {
                int iA4 = y05Var.A();
                boolean z5 = (iA4 & 64) != 0;
                boolean z6 = (iA4 & 32) != 0;
                boolean z7 = (iA4 & 16) != 0;
                long jD = (!z5 || z7) ? -9223372036854775807L : mb5.d(jI, y05Var);
                if (!z5) {
                    int iA5 = y05Var.A();
                    ArrayList arrayList4 = new ArrayList(iA5);
                    for (int i6 = 0; i6 < iA5; i6++) {
                        y05Var.A();
                        qb7Var4.b(!z7 ? mb5.d(jI, y05Var) : -9223372036854775807L);
                        arrayList4.add(new yk4(7));
                    }
                    list = arrayList4;
                }
                if (z6) {
                    y05Var.A();
                    y05Var.C();
                }
                y05Var.H();
                y05Var.A();
                y05Var.A();
                j = jD;
            }
            ev6Var = new dv6(j, qb7Var4.b(j), list);
        } else if (i2 != 6) {
            ev6Var = null;
        } else {
            qb7 qb7Var5 = this.r;
            long jD2 = mb5.d(jI, y05Var);
            ev6Var = new mb5(jD2, qb7Var5.b(jD2), 1);
        }
        return ev6Var == null ? new jd4(new fd4[0]) : new jd4(new fd4[]{ev6Var});
    }
}
