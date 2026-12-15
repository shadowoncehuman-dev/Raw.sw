package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jc4 implements k64, j64 {
    public final o71 A;
    public final ArrayList B = new ArrayList();
    public final HashMap C = new HashMap();
    public j64 D;
    public nd7 E;
    public k64[] F;
    public po0 G;
    public final k64[] x;
    public final boolean[] y;
    public final IdentityHashMap z;

    public jc4(o71 o71Var, long[] jArr, k64... k64VarArr) {
        this.A = o71Var;
        this.x = k64VarArr;
        o71Var.getClass();
        c33 c33Var = e33.y;
        g06 g06Var = g06.B;
        this.G = new po0(g06Var, g06Var);
        this.z = new IdentityHashMap();
        this.F = new k64[0];
        this.y = new boolean[k64VarArr.length];
        for (int i = 0; i < k64VarArr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.y[i] = true;
                this.x[i] = new ya7(k64VarArr[i], j);
            }
        }
    }

    public final void b(k64 k64Var) {
        ArrayList arrayList = this.B;
        arrayList.remove(k64Var);
        if (arrayList.isEmpty()) {
            k64[] k64VarArr = this.x;
            int i = 0;
            for (k64 k64Var2 : k64VarArr) {
                i += k64Var2.q().a;
            }
            md7[] md7VarArr = new md7[i];
            int i2 = 0;
            for (int i3 = 0; i3 < k64VarArr.length; i3++) {
                nd7 nd7VarQ = k64VarArr[i3].q();
                int i4 = nd7VarQ.a;
                int i5 = 0;
                while (i5 < i4) {
                    md7 md7VarA = nd7VarQ.a(i5);
                    int i6 = md7VarA.a;
                    ue2[] ue2VarArr = new ue2[i6];
                    for (int i7 = 0; i7 < i6; i7++) {
                        ue2 ue2Var = md7VarA.d[i7];
                        te2 te2VarA = ue2Var.a();
                        StringBuilder sb = new StringBuilder();
                        sb.append(i3);
                        sb.append(":");
                        String str = ue2Var.a;
                        if (str == null) {
                            str = "";
                        }
                        sb.append(str);
                        te2VarA.a = sb.toString();
                        ue2VarArr[i7] = new ue2(te2VarA);
                    }
                    md7 md7Var = new md7(i3 + ":" + md7VarA.b, ue2VarArr);
                    this.C.put(md7Var, md7VarA);
                    md7VarArr[i2] = md7Var;
                    i5++;
                    i2++;
                }
            }
            this.E = new nd7(md7VarArr);
            j64 j64Var = this.D;
            j64Var.getClass();
            j64Var.b(this);
        }
    }

    public final long c(long j, ai6 ai6Var) {
        k64[] k64VarArr = this.F;
        return (k64VarArr.length > 0 ? k64VarArr[0] : this.x[0]).c(j, ai6Var);
    }

    public final boolean d() {
        return this.G.d();
    }

    public final long f(jy1[] jy1VarArr, boolean[] zArr, tc6[] tc6VarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        int[] iArr = new int[jy1VarArr.length];
        int[] iArr2 = new int[jy1VarArr.length];
        int i = 0;
        int i2 = 0;
        while (true) {
            int length = jy1VarArr.length;
            identityHashMap = this.z;
            if (i2 >= length) {
                break;
            }
            tc6 tc6Var = tc6VarArr[i2];
            Integer num = tc6Var == null ? null : (Integer) identityHashMap.get(tc6Var);
            iArr[i2] = num == null ? -1 : num.intValue();
            jy1 jy1Var = jy1VarArr[i2];
            if (jy1Var != null) {
                String str = jy1Var.c().b;
                iArr2[i2] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr2[i2] = -1;
            }
            i2++;
        }
        identityHashMap.clear();
        int length2 = jy1VarArr.length;
        tc6[] tc6VarArr2 = new tc6[length2];
        tc6[] tc6VarArr3 = new tc6[jy1VarArr.length];
        jy1[] jy1VarArr2 = new jy1[jy1VarArr.length];
        k64[] k64VarArr = this.x;
        ArrayList arrayList = new ArrayList(k64VarArr.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < k64VarArr.length) {
            int i4 = i;
            while (i4 < jy1VarArr.length) {
                tc6VarArr3[i4] = iArr[i4] == i3 ? tc6VarArr[i4] : null;
                if (iArr2[i4] == i3) {
                    jy1 jy1Var2 = jy1VarArr[i4];
                    jy1Var2.getClass();
                    md7 md7Var = (md7) this.C.get(jy1Var2.c());
                    md7Var.getClass();
                    jy1VarArr2[i4] = new ic4(jy1Var2, md7Var);
                } else {
                    jy1VarArr2[i4] = null;
                }
                i4++;
                iArr = iArr;
            }
            int[] iArr3 = iArr;
            k64[] k64VarArr2 = k64VarArr;
            int i5 = i3;
            long jF = k64VarArr2[i3].f(jy1VarArr2, zArr, tc6VarArr3, zArr2, j2);
            if (i5 == 0) {
                j2 = jF;
            } else if (jF != j2) {
                a66.m("Children enabled at different positions.");
                return 0L;
            }
            boolean z = false;
            for (int i6 = 0; i6 < jy1VarArr.length; i6++) {
                if (iArr2[i6] == i5) {
                    tc6 tc6Var2 = tc6VarArr3[i6];
                    tc6Var2.getClass();
                    tc6VarArr2[i6] = tc6VarArr3[i6];
                    identityHashMap.put(tc6Var2, Integer.valueOf(i5));
                    z = true;
                } else if (iArr3[i6] == i5) {
                    t78.s(tc6VarArr3[i6] == null);
                }
            }
            if (z) {
                arrayList.add(k64VarArr2[i5]);
            }
            i3 = i5 + 1;
            k64VarArr = k64VarArr2;
            iArr = iArr3;
            i = 0;
        }
        int i7 = i;
        System.arraycopy(tc6VarArr2, i7, tc6VarArr, i7, length2);
        this.F = (k64[]) arrayList.toArray(new k64[i7]);
        AbstractList abstractListE = e74.E(arrayList, new g84(28));
        this.A.getClass();
        this.G = new po0(arrayList, abstractListE);
        return j2;
    }

    public final long g() {
        return this.G.g();
    }

    public final void h(gj6 gj6Var) {
        j64 j64Var = this.D;
        j64Var.getClass();
        j64Var.h(this);
    }

    public final void i() {
        for (k64 k64Var : this.x) {
            k64Var.i();
        }
    }

    public final long k(long j) {
        long jK = this.F[0].k(j);
        int i = 1;
        while (true) {
            k64[] k64VarArr = this.F;
            if (i >= k64VarArr.length) {
                return jK;
            }
            if (k64VarArr[i].k(jK) != jK) {
                a66.m("Unexpected child seekToUs result.");
                return 0L;
            }
            i++;
        }
    }

    public final long n() {
        long j;
        k64 k64Var;
        k64[] k64VarArr = this.F;
        int length = k64VarArr.length;
        long j2 = -9223372036854775807L;
        long j3 = -9223372036854775807L;
        int i = 0;
        while (i < length) {
            k64 k64Var2 = k64VarArr[i];
            long jN = k64Var2.n();
            if (jN == j2) {
                j = j2;
                if (j3 != j && k64Var2.k(j3) != j3) {
                    a66.m("Unexpected child seekToUs result.");
                    return 0L;
                }
            } else if (j3 == j2) {
                k64[] k64VarArr2 = this.F;
                int length2 = k64VarArr2.length;
                int i2 = 0;
                while (true) {
                    j = j2;
                    if (i2 >= length2 || (k64Var = k64VarArr2[i2]) == k64Var2) {
                        break;
                    }
                    if (k64Var.k(jN) != jN) {
                        a66.m("Unexpected child seekToUs result.");
                        return 0L;
                    }
                    i2++;
                    j2 = j;
                }
                j3 = jN;
            } else {
                j = j2;
                if (jN != j3) {
                    a66.m("Conflicting discontinuities.");
                    return 0L;
                }
            }
            i++;
            j2 = j;
        }
        return j3;
    }

    public final void p(j64 j64Var, long j) {
        this.D = j64Var;
        ArrayList arrayList = this.B;
        k64[] k64VarArr = this.x;
        Collections.addAll(arrayList, k64VarArr);
        for (k64 k64Var : k64VarArr) {
            k64Var.p(this, j);
        }
    }

    public final nd7 q() {
        nd7 nd7Var = this.E;
        nd7Var.getClass();
        return nd7Var;
    }

    public final boolean r(hv3 hv3Var) {
        ArrayList arrayList = this.B;
        if (arrayList.isEmpty()) {
            return this.G.r(hv3Var);
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((k64) arrayList.get(i)).r(hv3Var);
        }
        return false;
    }

    public final long s() {
        return this.G.s();
    }

    public final void t(long j, boolean z) {
        for (k64 k64Var : this.F) {
            k64Var.t(j, z);
        }
    }

    public final void x(long j) {
        this.G.x(j);
    }
}
