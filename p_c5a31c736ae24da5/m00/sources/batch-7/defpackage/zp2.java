package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zp2 extends or0 {
    public float q0 = -1.0f;
    public int r0 = -1;
    public int s0 = -1;
    public sq0 t0 = ((or0) this).J;
    public int u0 = 0;
    public boolean v0;

    public zp2() {
        ((or0) this).R.clear();
        ((or0) this).R.add(this.t0);
        int length = ((or0) this).Q.length;
        for (int i = 0; i < length; i++) {
            ((or0) this).Q[i] = this.t0;
        }
    }

    public final boolean A() {
        return this.v0;
    }

    public final boolean B() {
        return this.v0;
    }

    public final void Q(as3 as3Var, boolean z) {
        if (((or0) this).T == null) {
            return;
        }
        sq0 sq0Var = this.t0;
        as3Var.getClass();
        int iN = as3.n(sq0Var);
        if (this.u0 == 1) {
            ((or0) this).Y = iN;
            ((or0) this).Z = 0;
            L(((or0) this).T.k());
            O(0);
            return;
        }
        ((or0) this).Y = 0;
        ((or0) this).Z = iN;
        O(((or0) this).T.q());
        L(0);
    }

    public final void R(int i) {
        this.t0.l(i);
        this.v0 = true;
    }

    public final void S(int i) {
        if (this.u0 == i) {
            return;
        }
        this.u0 = i;
        ArrayList arrayList = ((or0) this).R;
        arrayList.clear();
        if (this.u0 == 1) {
            this.t0 = ((or0) this).I;
        } else {
            this.t0 = ((or0) this).J;
        }
        arrayList.add(this.t0);
        sq0[] sq0VarArr = ((or0) this).Q;
        int length = sq0VarArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            sq0VarArr[i2] = this.t0;
        }
    }

    public final void b(as3 as3Var, boolean z) {
        pr0 pr0Var = (pr0) ((or0) this).T;
        if (pr0Var == null) {
            return;
        }
        Object objI = pr0Var.i(2);
        Object objI2 = pr0Var.i(4);
        or0 or0Var = ((or0) this).T;
        boolean z2 = or0Var != null && or0Var.p0[0] == 2;
        if (this.u0 == 0) {
            objI = pr0Var.i(3);
            objI2 = pr0Var.i(5);
            or0 or0Var2 = ((or0) this).T;
            z2 = or0Var2 != null && or0Var2.p0[1] == 2;
        }
        if (this.v0) {
            sq0 sq0Var = this.t0;
            if (sq0Var.c) {
                ts6 ts6VarK = as3Var.k(sq0Var);
                as3Var.d(ts6VarK, this.t0.d());
                if (this.r0 != -1) {
                    if (z2) {
                        as3Var.f(as3Var.k(objI2), ts6VarK, 0, 5);
                    }
                } else if (this.s0 != -1 && z2) {
                    ts6 ts6VarK2 = as3Var.k(objI2);
                    as3Var.f(ts6VarK, as3Var.k(objI), 0, 5);
                    as3Var.f(ts6VarK2, ts6VarK, 0, 5);
                }
                this.v0 = false;
                return;
            }
        }
        if (this.r0 != -1) {
            ts6 ts6VarK3 = as3Var.k(this.t0);
            as3Var.e(ts6VarK3, as3Var.k(objI), this.r0, 8);
            if (z2) {
                as3Var.f(as3Var.k(objI2), ts6VarK3, 0, 5);
                return;
            }
            return;
        }
        if (this.s0 != -1) {
            ts6 ts6VarK4 = as3Var.k(this.t0);
            ts6 ts6VarK5 = as3Var.k(objI2);
            as3Var.e(ts6VarK4, ts6VarK5, -this.s0, 8);
            if (z2) {
                as3Var.f(ts6VarK4, as3Var.k(objI), 0, 5);
                as3Var.f(ts6VarK5, ts6VarK4, 0, 5);
                return;
            }
            return;
        }
        if (this.q0 != -1.0f) {
            ts6 ts6VarK6 = as3Var.k(this.t0);
            ts6 ts6VarK7 = as3Var.k(objI2);
            float f = this.q0;
            sk skVarL = as3Var.l();
            skVarL.d.g(ts6VarK6, -1.0f);
            skVarL.d.g(ts6VarK7, f);
            as3Var.c(skVarL);
        }
    }

    public final boolean c() {
        return true;
    }

    public final sq0 i(int i) {
        int iY = bv0.y(i);
        if (iY != 1) {
            if (iY != 2) {
                if (iY != 3) {
                    if (iY != 4) {
                        return null;
                    }
                }
            }
            if (this.u0 == 0) {
                return this.t0;
            }
            return null;
        }
        if (this.u0 == 1) {
            return this.t0;
        }
        return null;
    }
}
