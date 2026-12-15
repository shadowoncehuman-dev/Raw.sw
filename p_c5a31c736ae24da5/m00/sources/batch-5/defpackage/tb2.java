package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tb2 extends zr2 {
    public int A0;
    public gz B0;
    public yc5 C0;
    public int D0;
    public int E0;
    public int F0;
    public int G0;
    public int H0;
    public int I0;
    public float J0;
    public float K0;
    public float L0;
    public float M0;
    public float N0;
    public float O0;
    public int P0;
    public int Q0;
    public int R0;
    public int S0;
    public int T0;
    public int U0;
    public int V0;
    public ArrayList W0;
    public or0[] X0;
    public or0[] Y0;
    public int[] Z0;
    public or0[] a1;
    public int b1;
    public int s0;
    public int t0;
    public int u0;
    public int v0;
    public int w0;
    public int x0;
    public boolean y0;
    public int z0;

    @Override // defpackage.zr2
    public final void S() {
        for (int i = 0; i < this.r0; i++) {
            or0 or0Var = this.q0[i];
            if (or0Var != null) {
                or0Var.F = true;
            }
        }
    }

    public final int T(or0 or0Var, int i) {
        or0 or0Var2;
        if (or0Var != null) {
            int[] iArr = or0Var.p0;
            if (iArr[1] == 3) {
                int i2 = or0Var.s;
                if (i2 != 0) {
                    if (i2 == 2) {
                        int i3 = (int) (or0Var.z * i);
                        if (i3 != or0Var.k()) {
                            or0Var.g = true;
                            V(iArr[0], or0Var.q(), 1, i3, or0Var);
                        }
                        return i3;
                    }
                    or0Var2 = or0Var;
                    if (i2 == 1) {
                        return or0Var2.k();
                    }
                    if (i2 == 3) {
                        return (int) ((or0Var2.q() * or0Var2.W) + 0.5f);
                    }
                }
            } else {
                or0Var2 = or0Var;
            }
            return or0Var2.k();
        }
        return 0;
    }

    public final int U(or0 or0Var, int i) {
        or0 or0Var2;
        if (or0Var != null) {
            int[] iArr = or0Var.p0;
            if (iArr[0] == 3) {
                int i2 = or0Var.r;
                if (i2 != 0) {
                    if (i2 == 2) {
                        int i3 = (int) (or0Var.w * i);
                        if (i3 != or0Var.q()) {
                            or0Var.g = true;
                            V(1, i3, iArr[1], or0Var.k(), or0Var);
                        }
                        return i3;
                    }
                    or0Var2 = or0Var;
                    if (i2 == 1) {
                        return or0Var2.q();
                    }
                    if (i2 == 3) {
                        return (int) ((or0Var2.k() * or0Var2.W) + 0.5f);
                    }
                }
            } else {
                or0Var2 = or0Var;
            }
            return or0Var2.q();
        }
        return 0;
    }

    public final void V(int i, int i2, int i3, int i4, or0 or0Var) {
        yc5 yc5Var;
        or0 or0Var2;
        gz gzVar = this.B0;
        while (true) {
            yc5Var = this.C0;
            if (yc5Var != null || (or0Var2 = this.T) == null) {
                break;
            } else {
                this.C0 = ((pr0) or0Var2).u0;
            }
        }
        gzVar.a = i;
        gzVar.b = i3;
        gzVar.c = i2;
        gzVar.d = i4;
        yc5Var.d(or0Var, gzVar);
        or0Var.O(gzVar.e);
        or0Var.L(gzVar.f);
        or0Var.E = gzVar.h;
        or0Var.I(gzVar.g);
    }

    @Override // defpackage.or0
    public final void b(as3 as3Var, boolean z) {
        or0 or0Var;
        float f;
        int i;
        ArrayList arrayList = this.W0;
        super.b(as3Var, z);
        or0 or0Var2 = this.T;
        boolean z2 = or0Var2 != null && ((pr0) or0Var2).v0;
        int i2 = this.T0;
        if (i2 != 0) {
            if (i2 == 1) {
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    ((rb2) arrayList.get(i3)).b(i3, z2, i3 == size + (-1));
                    i3++;
                }
            } else if (i2 != 2) {
                if (i2 == 3) {
                    int size2 = arrayList.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        ((rb2) arrayList.get(i4)).b(i4, z2, i4 == size2 + (-1));
                        i4++;
                    }
                }
            } else if (this.Z0 != null && this.Y0 != null && this.X0 != null) {
                for (int i5 = 0; i5 < this.b1; i5++) {
                    this.a1[i5].D();
                }
                int[] iArr = this.Z0;
                int i6 = iArr[0];
                int i7 = iArr[1];
                float f2 = this.J0;
                or0 or0Var3 = null;
                int i8 = 0;
                while (i8 < i6) {
                    if (z2) {
                        i = (i6 - i8) - 1;
                        f = 1.0f - this.J0;
                    } else {
                        f = f2;
                        i = i8;
                    }
                    or0 or0Var4 = this.Y0[i];
                    if (or0Var4 != null) {
                        sq0 sq0Var = or0Var4.I;
                        if (or0Var4.g0 != 8) {
                            if (i8 == 0) {
                                or0Var4.f(sq0Var, this.I, this.w0);
                                or0Var4.i0 = this.D0;
                                or0Var4.d0 = f;
                            }
                            if (i8 == i6 - 1) {
                                or0Var4.f(or0Var4.K, this.K, this.x0);
                            }
                            if (i8 > 0 && or0Var3 != null) {
                                sq0 sq0Var2 = or0Var3.K;
                                or0Var4.f(sq0Var, sq0Var2, this.P0);
                                or0Var3.f(sq0Var2, sq0Var, 0);
                            }
                            or0Var3 = or0Var4;
                        }
                    }
                    i8++;
                    f2 = f;
                }
                for (int i9 = 0; i9 < i7; i9++) {
                    or0 or0Var5 = this.X0[i9];
                    if (or0Var5 != null) {
                        sq0 sq0Var3 = or0Var5.J;
                        if (or0Var5.g0 != 8) {
                            if (i9 == 0) {
                                or0Var5.f(sq0Var3, this.J, this.s0);
                                or0Var5.j0 = this.E0;
                                or0Var5.e0 = this.K0;
                            }
                            if (i9 == i7 - 1) {
                                or0Var5.f(or0Var5.L, this.L, this.t0);
                            }
                            if (i9 > 0 && or0Var3 != null) {
                                sq0 sq0Var4 = or0Var3.L;
                                or0Var5.f(sq0Var3, sq0Var4, this.Q0);
                                or0Var3.f(sq0Var4, sq0Var3, 0);
                            }
                            or0Var3 = or0Var5;
                        }
                    }
                }
                for (int i10 = 0; i10 < i6; i10++) {
                    for (int i11 = 0; i11 < i7; i11++) {
                        int i12 = (i11 * i6) + i10;
                        if (this.V0 == 1) {
                            i12 = (i10 * i7) + i11;
                        }
                        or0[] or0VarArr = this.a1;
                        if (i12 < or0VarArr.length && (or0Var = or0VarArr[i12]) != null && or0Var.g0 != 8) {
                            or0 or0Var6 = this.Y0[i10];
                            or0 or0Var7 = this.X0[i11];
                            if (or0Var != or0Var6) {
                                or0Var.f(or0Var.I, or0Var6.I, 0);
                                or0Var.f(or0Var.K, or0Var6.K, 0);
                            }
                            if (or0Var != or0Var7) {
                                or0Var.f(or0Var.J, or0Var7.J, 0);
                                or0Var.f(or0Var.L, or0Var7.L, 0);
                            }
                        }
                    }
                }
            }
        } else if (arrayList.size() > 0) {
            ((rb2) arrayList.get(0)).b(0, z2, true);
        }
        this.y0 = false;
    }
}
