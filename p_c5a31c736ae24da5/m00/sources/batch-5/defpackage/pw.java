package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pw extends zr2 {
    public int s0;
    public boolean t0;
    public int u0;
    public boolean v0;

    @Override // defpackage.or0
    public final boolean A() {
        return this.v0;
    }

    @Override // defpackage.or0
    public final boolean B() {
        return this.v0;
    }

    public final boolean T() {
        int i;
        int i2;
        int i3;
        boolean z = true;
        int i4 = 0;
        while (true) {
            i = this.r0;
            if (i4 >= i) {
                break;
            }
            or0 or0Var = this.q0[i4];
            if ((this.t0 || or0Var.c()) && ((((i2 = this.s0) == 0 || i2 == 1) && !or0Var.A()) || (((i3 = this.s0) == 2 || i3 == 3) && !or0Var.B()))) {
                z = false;
            }
            i4++;
        }
        if (!z || i <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z2 = false;
        for (int i5 = 0; i5 < this.r0; i5++) {
            or0 or0Var2 = this.q0[i5];
            if (this.t0 || or0Var2.c()) {
                if (!z2) {
                    int i6 = this.s0;
                    if (i6 == 0) {
                        iMax = or0Var2.i(2).d();
                    } else if (i6 == 1) {
                        iMax = or0Var2.i(4).d();
                    } else if (i6 == 2) {
                        iMax = or0Var2.i(3).d();
                    } else if (i6 == 3) {
                        iMax = or0Var2.i(5).d();
                    }
                    z2 = true;
                }
                int i7 = this.s0;
                if (i7 == 0) {
                    iMax = Math.min(iMax, or0Var2.i(2).d());
                } else if (i7 == 1) {
                    iMax = Math.max(iMax, or0Var2.i(4).d());
                } else if (i7 == 2) {
                    iMax = Math.min(iMax, or0Var2.i(3).d());
                } else if (i7 == 3) {
                    iMax = Math.max(iMax, or0Var2.i(5).d());
                }
            }
        }
        int i8 = iMax + this.u0;
        int i9 = this.s0;
        if (i9 == 0 || i9 == 1) {
            J(i8, i8);
        } else {
            K(i8, i8);
        }
        this.v0 = true;
        return true;
    }

    public final int U() {
        int i = this.s0;
        if (i == 0 || i == 1) {
            return 0;
        }
        return (i == 2 || i == 3) ? 1 : -1;
    }

    @Override // defpackage.or0
    public final void b(as3 as3Var, boolean z) {
        boolean z2;
        int i;
        int i2;
        sq0[] sq0VarArr = this.Q;
        sq0 sq0Var = this.I;
        sq0VarArr[0] = sq0Var;
        int i3 = 2;
        sq0 sq0Var2 = this.J;
        sq0VarArr[2] = sq0Var2;
        sq0 sq0Var3 = this.K;
        sq0VarArr[1] = sq0Var3;
        sq0 sq0Var4 = this.L;
        sq0VarArr[3] = sq0Var4;
        for (sq0 sq0Var5 : sq0VarArr) {
            sq0Var5.i = as3Var.k(sq0Var5);
        }
        int i4 = this.s0;
        if (i4 < 0 || i4 >= 4) {
            return;
        }
        sq0 sq0Var6 = sq0VarArr[i4];
        if (!this.v0) {
            T();
        }
        if (this.v0) {
            this.v0 = false;
            int i5 = this.s0;
            if (i5 == 0 || i5 == 1) {
                as3Var.d(sq0Var.i, this.Y);
                as3Var.d(sq0Var3.i, this.Y);
                return;
            } else {
                if (i5 == 2 || i5 == 3) {
                    as3Var.d(sq0Var2.i, this.Z);
                    as3Var.d(sq0Var4.i, this.Z);
                    return;
                }
                return;
            }
        }
        int i6 = 0;
        while (true) {
            if (i6 >= this.r0) {
                z2 = false;
                break;
            }
            or0 or0Var = this.q0[i6];
            if ((this.t0 || or0Var.c()) && ((((i2 = this.s0) == 0 || i2 == 1) && or0Var.p0[0] == 3 && or0Var.I.f != null && or0Var.K.f != null) || ((i2 == 2 || i2 == 3) && or0Var.p0[1] == 3 && or0Var.J.f != null && or0Var.L.f != null))) {
                z2 = true;
                break;
            }
            i6++;
        }
        boolean z3 = sq0Var.g() || sq0Var3.g();
        boolean z4 = sq0Var2.g() || sq0Var4.g();
        int i7 = !(!z2 && (((i = this.s0) == 0 && z3) || ((i == 2 && z4) || ((i == 1 && z3) || (i == 3 && z4))))) ? 4 : 5;
        int i8 = 0;
        while (i8 < this.r0) {
            or0 or0Var2 = this.q0[i8];
            if (this.t0 || or0Var2.c()) {
                ts6 ts6VarK = as3Var.k(or0Var2.Q[this.s0]);
                sq0[] sq0VarArr2 = or0Var2.Q;
                int i9 = this.s0;
                sq0 sq0Var7 = sq0VarArr2[i9];
                sq0Var7.i = ts6VarK;
                sq0 sq0Var8 = sq0Var7.f;
                int i10 = (sq0Var8 == null || sq0Var8.d != this) ? 0 : sq0Var7.g;
                if (i9 == 0 || i9 == i3) {
                    ts6 ts6Var = sq0Var6.i;
                    int i11 = this.u0 - i10;
                    sk skVarL = as3Var.l();
                    ts6 ts6VarM = as3Var.m();
                    ts6VarM.A = 0;
                    skVarL.c(ts6Var, ts6VarK, ts6VarM, i11);
                    as3Var.c(skVarL);
                } else {
                    ts6 ts6Var2 = sq0Var6.i;
                    int i12 = this.u0 + i10;
                    sk skVarL2 = as3Var.l();
                    ts6 ts6VarM2 = as3Var.m();
                    ts6VarM2.A = 0;
                    skVarL2.b(ts6Var2, ts6VarK, ts6VarM2, i12);
                    as3Var.c(skVarL2);
                }
                as3Var.e(sq0Var6.i, ts6VarK, this.u0 + i10, i7);
            }
            i8++;
            i3 = 2;
        }
        int i13 = this.s0;
        if (i13 == 0) {
            as3Var.e(sq0Var3.i, sq0Var.i, 0, 8);
            as3Var.e(sq0Var.i, this.T.K.i, 0, 4);
            as3Var.e(sq0Var.i, this.T.I.i, 0, 0);
            return;
        }
        if (i13 == 1) {
            as3Var.e(sq0Var.i, sq0Var3.i, 0, 8);
            as3Var.e(sq0Var.i, this.T.I.i, 0, 4);
            as3Var.e(sq0Var.i, this.T.K.i, 0, 0);
        } else if (i13 == 2) {
            as3Var.e(sq0Var4.i, sq0Var2.i, 0, 8);
            as3Var.e(sq0Var2.i, this.T.L.i, 0, 4);
            as3Var.e(sq0Var2.i, this.T.J.i, 0, 0);
        } else if (i13 == 3) {
            as3Var.e(sq0Var2.i, sq0Var4.i, 0, 8);
            as3Var.e(sq0Var2.i, this.T.J.i, 0, 4);
            as3Var.e(sq0Var2.i, this.T.L.i, 0, 0);
        }
    }

    @Override // defpackage.or0
    public final boolean c() {
        return true;
    }

    @Override // defpackage.or0
    public final String toString() {
        String strJ = bv0.j(new StringBuilder("[Barrier] "), this.h0, " {");
        for (int i = 0; i < this.r0; i++) {
            or0 or0Var = this.q0[i];
            if (i > 0) {
                strJ = strJ.concat(", ");
            }
            StringBuilder sbM = bv0.m(strJ);
            sbM.append(or0Var.h0);
            strJ = sbM.toString();
        }
        return strJ.concat("}");
    }
}
