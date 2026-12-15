package defpackage;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class q70 implements c12 {
    public static final ka2 H = new ka2(1);
    public final SparseArray A;
    public final p70 B;
    public boolean C;
    public d68 D;
    public long E;
    public zh6 F;
    public ue2[] G;
    public final a12 x;
    public final int y;
    public final ue2 z;

    public q70(a12 a12Var, int i, ue2 ue2Var) {
        p70 p70Var = p70.y;
        this.x = a12Var;
        this.y = i;
        this.z = ue2Var;
        this.A = new SparseArray();
        this.B = p70Var;
    }

    public final pg0 a() {
        zh6 zh6Var = this.F;
        if (zh6Var instanceof pg0) {
            return (pg0) zh6Var;
        }
        if (zh6Var instanceof t34) {
            return ((t34) zh6Var).a;
        }
        return null;
    }

    public final void b(d68 d68Var, long j, long j2) {
        this.D = d68Var;
        this.E = j2;
        boolean z = this.C;
        a12 a12Var = this.x;
        if (!z) {
            a12Var.f(this);
            if (j != -9223372036854775807L) {
                a12Var.d(0L, j);
            }
            this.C = true;
            return;
        }
        if (j == -9223372036854775807L) {
            j = 0;
        }
        a12Var.d(0L, j);
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.A;
            if (i >= sparseArray.size()) {
                return;
            }
            o70 o70Var = (o70) sparseArray.valueAt(i);
            if (d68Var == null) {
                o70Var.f = o70Var.c;
            } else {
                o70Var.g = j2;
                pd7 pd7VarH = d68Var.H(o70Var.a);
                o70Var.f = pd7VarH;
                ue2 ue2Var = o70Var.e;
                if (ue2Var != null) {
                    pd7VarH.g(ue2Var);
                }
            }
            i++;
        }
    }

    public final void o() {
        SparseArray sparseArray = this.A;
        ue2[] ue2VarArr = new ue2[sparseArray.size()];
        for (int i = 0; i < sparseArray.size(); i++) {
            ue2 ue2Var = ((o70) sparseArray.valueAt(i)).e;
            ue2Var.getClass();
            ue2VarArr[i] = ue2Var;
        }
        this.G = ue2VarArr;
    }

    public final pd7 u(int i, int i2) {
        SparseArray sparseArray = this.A;
        o70 o70Var = (o70) sparseArray.get(i);
        if (o70Var == null) {
            t78.s(this.G == null);
            o70Var = new o70(i, i2, i2 == this.y ? this.z : null, this.B);
            d68 d68Var = this.D;
            long j = this.E;
            if (d68Var == null) {
                o70Var.f = o70Var.c;
            } else {
                o70Var.g = j;
                pd7 pd7VarH = d68Var.H(i2);
                o70Var.f = pd7VarH;
                ue2 ue2Var = o70Var.e;
                if (ue2Var != null) {
                    pd7VarH.g(ue2Var);
                }
            }
            sparseArray.put(i, o70Var);
        }
        return o70Var;
    }

    public final void v(zh6 zh6Var) {
        this.F = zh6Var;
    }
}
