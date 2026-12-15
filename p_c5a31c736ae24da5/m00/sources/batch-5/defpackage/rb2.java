package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rb2 {
    public int a;
    public sq0 d;
    public sq0 e;
    public sq0 f;
    public sq0 g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int q;
    public final /* synthetic */ tb2 r;
    public or0 b = null;
    public int c = 0;
    public int l = 0;
    public int m = 0;
    public int n = 0;
    public int o = 0;
    public int p = 0;

    public rb2(tb2 tb2Var, int i, sq0 sq0Var, sq0 sq0Var2, sq0 sq0Var3, sq0 sq0Var4, int i2) {
        this.r = tb2Var;
        this.a = i;
        this.d = sq0Var;
        this.e = sq0Var2;
        this.f = sq0Var3;
        this.g = sq0Var4;
        this.h = tb2Var.w0;
        this.i = tb2Var.s0;
        this.j = tb2Var.x0;
        this.k = tb2Var.t0;
        this.q = i2;
    }

    public final void a(or0 or0Var) {
        int i = this.a;
        int i2 = this.q;
        tb2 tb2Var = this.r;
        if (i == 0) {
            int iU = tb2Var.U(or0Var, i2);
            if (or0Var.p0[0] == 3) {
                this.p++;
                iU = 0;
            }
            this.l = iU + (or0Var.g0 != 8 ? tb2Var.P0 : 0) + this.l;
            int iT = tb2Var.T(or0Var, this.q);
            if (this.b == null || this.c < iT) {
                this.b = or0Var;
                this.c = iT;
                this.m = iT;
            }
        } else {
            int iU2 = tb2Var.U(or0Var, i2);
            int iT2 = tb2Var.T(or0Var, this.q);
            if (or0Var.p0[1] == 3) {
                this.p++;
                iT2 = 0;
            }
            this.m = iT2 + (or0Var.g0 != 8 ? tb2Var.Q0 : 0) + this.m;
            if (this.b == null || this.c < iU2) {
                this.b = or0Var;
                this.c = iU2;
                this.l = iU2;
            }
        }
        this.o++;
    }

    /* JADX WARN: Code duplicated, block: B:89:0x0105 */
    public final void b(int i, boolean z, boolean z2) {
        tb2 tb2Var;
        int i2;
        int i3;
        or0 or0Var;
        boolean z3;
        char c;
        int i4;
        float f;
        int i5;
        int i6 = this.o;
        int i7 = 0;
        while (true) {
            tb2Var = this.r;
            if (i7 >= i6 || (i5 = this.n + i7) >= tb2Var.b1) {
                break;
            }
            or0 or0Var2 = tb2Var.a1[i5];
            if (or0Var2 != null) {
                or0Var2.D();
            }
            i7++;
        }
        if (i6 == 0 || this.b == null) {
            return;
        }
        boolean z4 = z2 && i == 0;
        int i8 = -1;
        int i9 = -1;
        for (int i10 = 0; i10 < i6; i10++) {
            int i11 = this.n + (z ? (i6 - 1) - i10 : i10);
            if (i11 >= tb2Var.b1) {
                break;
            }
            or0 or0Var3 = tb2Var.a1[i11];
            if (or0Var3 != null && or0Var3.g0 == 0) {
                if (i8 == -1) {
                    i8 = i10;
                }
                i9 = i10;
            }
        }
        int i12 = this.a;
        or0 or0Var4 = this.b;
        if (i12 == 0) {
            or0Var4.j0 = tb2Var.E0;
            sq0 sq0Var = or0Var4.L;
            sq0 sq0Var2 = or0Var4.J;
            int i13 = this.i;
            if (i > 0) {
                i13 += tb2Var.Q0;
            }
            sq0Var2.a(this.e, i13);
            if (z2) {
                sq0Var.a(this.g, this.k);
            }
            if (i > 0) {
                this.e.d.L.a(sq0Var2, 0);
            }
            if (tb2Var.S0 != 3 || or0Var4.E) {
                or0Var = or0Var4;
                break;
            }
            int i14 = 0;
            while (true) {
                if (i14 < i6) {
                    int i15 = this.n + (z ? (i6 - 1) - i14 : i14);
                    if (i15 < tb2Var.b1) {
                        or0Var = tb2Var.a1[i15];
                        if (or0Var.E) {
                            break;
                        } else {
                            i14++;
                        }
                    }
                }
                or0Var = or0Var4;
                break;
            }
            int i16 = 0;
            or0 or0Var5 = null;
            while (i16 < i6) {
                int i17 = z ? (i6 - 1) - i16 : i16;
                int i18 = this.n + i17;
                if (i18 >= tb2Var.b1) {
                    return;
                }
                or0 or0Var6 = tb2Var.a1[i18];
                if (or0Var6 == null) {
                    i6 = i6;
                    z3 = z4;
                    i9 = i9;
                    c = 3;
                } else {
                    sq0 sq0Var3 = or0Var6.J;
                    sq0 sq0Var4 = or0Var6.L;
                    sq0 sq0Var5 = or0Var6.I;
                    z3 = z4;
                    if (i16 == 0) {
                        or0Var6.f(sq0Var5, this.d, this.h);
                    }
                    if (i17 == 0) {
                        int i19 = tb2Var.D0;
                        float f2 = tb2Var.J0;
                        if (z) {
                            f2 = 1.0f - f2;
                        }
                        if (this.n == 0 && (i4 = tb2Var.F0) != -1) {
                            f = tb2Var.L0;
                            if (z) {
                                f = 1.0f - f;
                            }
                        } else if (!z2 || (i4 = tb2Var.H0) == -1) {
                            i4 = i19;
                            f = f2;
                        } else {
                            f = tb2Var.N0;
                            if (z) {
                                f = 1.0f - f;
                            }
                        }
                        or0Var6.i0 = i4;
                        or0Var6.d0 = f;
                    }
                    if (i16 == i6 - 1) {
                        or0Var6.f(or0Var6.K, this.f, this.j);
                    }
                    if (or0Var5 != null) {
                        sq0 sq0Var6 = or0Var5.K;
                        sq0Var5.a(sq0Var6, tb2Var.P0);
                        if (i16 == i8) {
                            int i20 = this.h;
                            if (sq0Var5.h()) {
                                sq0Var5.h = i20;
                            }
                        }
                        sq0Var6.a(sq0Var5, 0);
                        if (i16 == i9 + 1) {
                            int i21 = this.j;
                            if (sq0Var6.h()) {
                                sq0Var6.h = i21;
                            }
                        }
                    }
                    if (or0Var6 != or0Var4) {
                        int i22 = tb2Var.S0;
                        c = 3;
                        if (i22 == 3 && or0Var.E && or0Var6 != or0Var && or0Var6.E) {
                            or0Var6.M.a(or0Var.M, 0);
                        } else if (i22 == 0) {
                            sq0Var3.a(sq0Var2, 0);
                        } else if (i22 == 1) {
                            sq0Var4.a(sq0Var, 0);
                        } else if (z3) {
                            sq0Var3.a(this.e, this.i);
                            sq0Var4.a(this.g, this.k);
                        } else {
                            sq0Var3.a(sq0Var2, 0);
                            sq0Var4.a(sq0Var, 0);
                        }
                    } else {
                        c = 3;
                    }
                    or0Var5 = or0Var6;
                }
                i16++;
                z4 = z3;
                i9 = i9;
                i6 = i6;
            }
            return;
        }
        int i23 = i6;
        boolean z5 = z4;
        int i24 = i9;
        or0Var4.i0 = tb2Var.D0;
        sq0 sq0Var7 = or0Var4.I;
        sq0 sq0Var8 = or0Var4.K;
        int i25 = this.h;
        if (i > 0) {
            i25 += tb2Var.P0;
        }
        if (z) {
            sq0Var8.a(this.f, i25);
            if (z2) {
                sq0Var7.a(this.d, this.j);
            }
            if (i > 0) {
                this.f.d.I.a(sq0Var8, 0);
            }
        } else {
            sq0Var7.a(this.d, i25);
            if (z2) {
                sq0Var8.a(this.f, this.j);
            }
            if (i > 0) {
                this.d.d.K.a(sq0Var7, 0);
            }
        }
        int i26 = 0;
        or0 or0Var7 = null;
        while (true) {
            int i27 = i23;
            if (i26 >= i27 || (i2 = this.n + i26) >= tb2Var.b1) {
                return;
            }
            or0 or0Var8 = tb2Var.a1[i2];
            if (or0Var8 == null) {
                i23 = i27;
            } else {
                sq0 sq0Var9 = or0Var8.I;
                sq0 sq0Var10 = or0Var8.J;
                sq0 sq0Var11 = or0Var8.K;
                if (i26 == 0) {
                    or0Var8.f(sq0Var10, this.e, this.i);
                    int i28 = tb2Var.E0;
                    float f3 = tb2Var.K0;
                    if (this.n == 0) {
                        int i29 = tb2Var.G0;
                        i23 = i27;
                        i3 = -1;
                        if (i29 != -1) {
                            f3 = tb2Var.M0;
                        }
                        i28 = i29;
                        or0Var8.j0 = i28;
                        or0Var8.e0 = f3;
                    } else {
                        i23 = i27;
                        i3 = -1;
                    }
                    if (z2 && (i29 = tb2Var.I0) != i3) {
                        f3 = tb2Var.O0;
                        i28 = i29;
                    }
                    or0Var8.j0 = i28;
                    or0Var8.e0 = f3;
                } else {
                    i23 = i27;
                }
                if (i26 == i23 - 1) {
                    or0Var8.f(or0Var8.L, this.g, this.k);
                }
                if (or0Var7 != null) {
                    sq0 sq0Var12 = or0Var7.L;
                    sq0Var10.a(sq0Var12, tb2Var.Q0);
                    if (i26 == i8) {
                        int i30 = this.i;
                        if (sq0Var10.h()) {
                            sq0Var10.h = i30;
                        }
                    }
                    sq0Var12.a(sq0Var10, 0);
                    if (i26 == i24 + 1) {
                        int i31 = this.k;
                        if (sq0Var12.h()) {
                            sq0Var12.h = i31;
                        }
                    }
                }
                if (or0Var8 != or0Var4) {
                    int i32 = tb2Var.R0;
                    if (z) {
                        if (i32 == 0) {
                            sq0Var11.a(sq0Var8, 0);
                        } else if (i32 == 1) {
                            sq0Var9.a(sq0Var7, 0);
                        } else if (i32 == 2) {
                            sq0Var9.a(sq0Var7, 0);
                            sq0Var11.a(sq0Var8, 0);
                        }
                    } else if (i32 == 0) {
                        sq0Var9.a(sq0Var7, 0);
                    } else if (i32 == 1) {
                        sq0Var11.a(sq0Var8, 0);
                    } else if (i32 == 2) {
                        if (z5) {
                            sq0Var9.a(this.d, this.h);
                            sq0Var11.a(this.f, this.j);
                        } else {
                            sq0Var9.a(sq0Var7, 0);
                            sq0Var11.a(sq0Var8, 0);
                        }
                    }
                }
                or0Var7 = or0Var8;
            }
            i26++;
        }
    }

    public final int c() {
        int i = this.a;
        int i2 = this.m;
        return i == 1 ? i2 - this.r.Q0 : i2;
    }

    public final int d() {
        int i = this.a;
        int i2 = this.l;
        return i == 0 ? i2 - this.r.P0 : i2;
    }

    public final void e(int i) {
        tb2 tb2Var;
        int i2;
        int i3 = this.p;
        if (i3 == 0) {
            return;
        }
        int i4 = this.o;
        int i5 = i / i3;
        int i6 = 0;
        while (true) {
            tb2Var = this.r;
            if (i6 >= i4 || (i2 = this.n + i6) >= tb2Var.b1) {
                break;
            }
            or0 or0Var = tb2Var.a1[i2];
            if (this.a == 0) {
                if (or0Var != null) {
                    int[] iArr = or0Var.p0;
                    if (iArr[0] == 3 && or0Var.r == 0) {
                        tb2Var.V(1, i5, iArr[1], or0Var.k(), or0Var);
                    }
                }
            } else if (or0Var != null) {
                int[] iArr2 = or0Var.p0;
                if (iArr2[1] == 3 && or0Var.s == 0) {
                    int i7 = i5;
                    tb2Var.V(iArr2[0], or0Var.q(), 1, i7, or0Var);
                    i5 = i7;
                }
            }
            i6++;
        }
        this.l = 0;
        this.m = 0;
        this.b = null;
        this.c = 0;
        int i8 = this.o;
        for (int i9 = 0; i9 < i8; i9++) {
            int i10 = this.n + i9;
            if (i10 >= tb2Var.b1) {
                return;
            }
            or0 or0Var2 = tb2Var.a1[i10];
            if (this.a == 0) {
                int iQ = or0Var2.q();
                int i11 = tb2Var.P0;
                if (or0Var2.g0 == 8) {
                    i11 = 0;
                }
                this.l = iQ + i11 + this.l;
                int iT = tb2Var.T(or0Var2, this.q);
                if (this.b == null || this.c < iT) {
                    this.b = or0Var2;
                    this.c = iT;
                    this.m = iT;
                }
            } else {
                int iU = tb2Var.U(or0Var2, this.q);
                int iT2 = tb2Var.T(or0Var2, this.q);
                int i12 = tb2Var.Q0;
                if (or0Var2.g0 == 8) {
                    i12 = 0;
                }
                this.m = iT2 + i12 + this.m;
                if (this.b == null || this.c < iU) {
                    this.b = or0Var2;
                    this.c = iU;
                    this.l = iU;
                }
            }
        }
    }

    public final void f(int i, sq0 sq0Var, sq0 sq0Var2, sq0 sq0Var3, sq0 sq0Var4, int i2, int i3, int i4, int i5, int i6) {
        this.a = i;
        this.d = sq0Var;
        this.e = sq0Var2;
        this.f = sq0Var3;
        this.g = sq0Var4;
        this.h = i2;
        this.i = i3;
        this.j = i4;
        this.k = i5;
        this.q = i6;
    }
}
