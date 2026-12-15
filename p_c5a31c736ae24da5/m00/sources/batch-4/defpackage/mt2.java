package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mt2 implements tc6 {
    public final int x;
    public final qt2 y;
    public int z = -1;

    public mt2(qt2 qt2Var, int i) {
        this.y = qt2Var;
        this.x = i;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002f */
    public final void a() {
        t78.g(this.z == -1);
        qt2 qt2Var = this.y;
        qt2Var.h();
        qt2Var.h0.getClass();
        int[] iArr = qt2Var.h0;
        int i = this.x;
        int i2 = iArr[i];
        if (i2 != -1) {
            boolean[] zArr = qt2Var.k0;
            if (zArr[i2]) {
                i2 = -2;
            } else {
                zArr[i2] = true;
            }
        } else if (qt2Var.g0.contains(qt2Var.f0.a(i))) {
            i2 = -3;
        } else {
            i2 = -2;
        }
        this.z = i2;
    }

    public final void b() throws sc6 {
        int i = this.z;
        qt2 qt2Var = this.y;
        if (i == -2) {
            qt2Var.h();
            throw new sc6(dr0.j("Unable to bind a sample queue to TrackGroup with MIME type ", qt2Var.f0.a(this.x).d[0].n, "."));
        }
        if (i == -1) {
            qt2Var.G();
        } else if (i != -3) {
            qt2Var.G();
            qt2Var.S[i].z();
        }
    }

    public final boolean c() {
        int i = this.z;
        return (i == -1 || i == -3 || i == -2) ? false : true;
    }

    public final boolean h() {
        if (this.z == -3) {
            return true;
        }
        if (!c()) {
            return false;
        }
        int i = this.z;
        qt2 qt2Var = this.y;
        return !qt2Var.E() && qt2Var.S[i].x(qt2Var.q0);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0042 */
    public final int l(long j) {
        Object next;
        Object objD;
        if (!c()) {
            return 0;
        }
        int i = this.z;
        qt2 qt2Var = this.y;
        if (qt2Var.E()) {
            return 0;
        }
        pt2 pt2Var = qt2Var.S[i];
        int iV = pt2Var.v(j, qt2Var.q0);
        ArrayList arrayList = qt2Var.K;
        if (arrayList == null) {
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                do {
                    next = it.next();
                } while (it.hasNext());
                objD = next;
            } else {
                objD = null;
            }
        } else if (arrayList.isEmpty()) {
            objD = null;
        } else {
            objD = bv0.d(1, arrayList);
        }
        qs2 qs2Var = (qs2) objD;
        if (qs2Var != null && !qs2Var.h()) {
            iV = Math.min(iV, qs2Var.g(i) - pt2Var.t());
        }
        pt2Var.G(iV);
        return iV;
    }

    public final int o(d68 d68Var, i61 i61Var, int i) {
        ue2 ue2Var;
        if (this.z == -3) {
            i61Var.a(4);
            return -4;
        }
        if (c()) {
            int i2 = this.z;
            qt2 qt2Var = this.y;
            ArrayList arrayList = qt2Var.K;
            if (!qt2Var.E()) {
                int i3 = 0;
                if (!arrayList.isEmpty()) {
                    int i4 = 0;
                    loop0: while (i4 < arrayList.size() - 1) {
                        int i5 = ((qs2) arrayList.get(i4)).H;
                        int length = qt2Var.S.length;
                        for (int i6 = 0; i6 < length; i6++) {
                            if (qt2Var.k0[i6] && qt2Var.S[i6].B() == i5) {
                                break loop0;
                            }
                        }
                        i4++;
                    }
                    sq7.T(arrayList, 0, i4);
                    qs2 qs2Var = (qs2) arrayList.get(0);
                    ue2 ue2Var2 = ((og0) qs2Var).A;
                    if (!ue2Var2.equals(qt2Var.d0)) {
                        qt2Var.H.q(qt2Var.y, ue2Var2, ((og0) qs2Var).B, ((og0) qs2Var).C, ((og0) qs2Var).D);
                    }
                    qt2Var.d0 = ue2Var2;
                }
                if (arrayList.isEmpty() || ((qs2) arrayList.get(0)).h()) {
                    int iC = qt2Var.S[i2].C(d68Var, i61Var, i, qt2Var.q0);
                    if (iC == -5) {
                        ue2 ue2VarD = (ue2) d68Var.z;
                        ue2VarD.getClass();
                        if (i2 == qt2Var.Y) {
                            int iC2 = ml6.c(qt2Var.S[i2].B());
                            while (i3 < arrayList.size() && ((qs2) arrayList.get(i3)).H != iC2) {
                                i3++;
                            }
                            if (i3 < arrayList.size()) {
                                ue2Var = ((og0) ((qs2) arrayList.get(i3))).A;
                            } else {
                                ue2Var = qt2Var.c0;
                                ue2Var.getClass();
                            }
                            ue2VarD = ue2VarD.d(ue2Var);
                        }
                        d68Var.z = ue2VarD;
                    }
                    return iC;
                }
            }
        }
        return -3;
    }
}
