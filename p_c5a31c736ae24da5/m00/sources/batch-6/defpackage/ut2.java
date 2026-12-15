package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ut2 extends w28 {
    public static final int[] k = new int[2];

    public static void m(int[] iArr, int i, int i2, int i3, int i4, float f, int i5) {
        int i6 = i2 - i;
        int i7 = i4 - i3;
        if (i5 != -1) {
            if (i5 == 0) {
                iArr[0] = (int) ((i7 * f) + 0.5f);
                iArr[1] = i7;
                return;
            } else {
                if (i5 != 1) {
                    return;
                }
                iArr[0] = i6;
                iArr[1] = (int) ((i6 * f) + 0.5f);
                return;
            }
        }
        int i8 = (int) ((i7 * f) + 0.5f);
        int i9 = (int) ((i6 / f) + 0.5f);
        if (i8 <= i6) {
            iArr[0] = i8;
            iArr[1] = i7;
        } else if (i9 <= i7) {
            iArr[0] = i6;
            iArr[1] = i9;
        }
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0268 */
    /* JADX WARN: Code duplicated, block: B:118:0x0278 */
    /* JADX WARN: Code duplicated, block: B:11:0x0026 */
    public final void a(yd1 yd1Var) {
        float f;
        int iG;
        int i;
        int iG2;
        float f2;
        float f3;
        float f4;
        int i2;
        if (bv0.y(((w28) this).j) == 3) {
            or0 or0Var = ((w28) this).b;
            l(or0Var.I, or0Var.K, 0);
            return;
        }
        sh1 sh1Var = ((w28) this).e;
        boolean z = ((ee1) sh1Var).j;
        ee1 ee1Var = ((w28) this).h;
        ee1 ee1Var2 = ((w28) this).i;
        if (z || ((w28) this).d != 3) {
            f = 0.5f;
        } else {
            or0 or0Var2 = ((w28) this).b;
            int i3 = or0Var2.r;
            if (i3 == 2) {
                f = 0.5f;
                or0 or0Var3 = or0Var2.T;
                if (or0Var3 != null) {
                    sh1 sh1Var2 = ((w28) or0Var3.d).e;
                    if (((ee1) sh1Var2).j) {
                        sh1Var.d((int) ((((ee1) sh1Var2).g * or0Var2.w) + 0.5f));
                    }
                }
            } else if (i3 == 3) {
                int i4 = or0Var2.s;
                if (i4 == 0 || i4 == 3) {
                    jt7 jt7Var = or0Var2.e;
                    ee1 ee1Var3 = ((w28) jt7Var).h;
                    ee1 ee1Var4 = ((w28) jt7Var).i;
                    boolean z2 = or0Var2.I.f != null;
                    boolean z3 = or0Var2.J.f != null;
                    boolean z4 = or0Var2.K.f != null;
                    boolean z5 = or0Var2.L.f != null;
                    f = 0.5f;
                    int i5 = or0Var2.X;
                    if (z2 && z3 && z4 && z5) {
                        float f5 = or0Var2.W;
                        boolean z6 = ee1Var3.j;
                        ArrayList arrayList = ee1Var3.l;
                        int[] iArr = k;
                        if (z6 && ee1Var4.j) {
                            if (ee1Var.c && ee1Var2.c) {
                                m(iArr, ((ee1) ee1Var.l.get(0)).g + ee1Var.f, ((ee1) ee1Var2.l.get(0)).g - ee1Var2.f, ee1Var3.g + ee1Var3.f, ee1Var4.g - ee1Var4.f, f5, i5);
                                sh1Var.d(iArr[0]);
                                ((w28) ((w28) this).b.e).e.d(iArr[1]);
                                return;
                            }
                            return;
                        }
                        if (ee1Var.j && ee1Var2.j) {
                            if (!ee1Var3.c || !ee1Var4.c) {
                                return;
                            }
                            m(iArr, ee1Var.g + ee1Var.f, ee1Var2.g - ee1Var2.f, ((ee1) arrayList.get(0)).g + ee1Var3.f, ((ee1) ee1Var4.l.get(0)).g - ee1Var4.f, f5, i5);
                            sh1Var.d(iArr[0]);
                            ((w28) ((w28) this).b.e).e.d(iArr[1]);
                        }
                        if (!ee1Var.c || !ee1Var2.c || !ee1Var3.c || !ee1Var4.c) {
                            return;
                        }
                        m(iArr, ((ee1) ee1Var.l.get(0)).g + ee1Var.f, ((ee1) ee1Var2.l.get(0)).g - ee1Var2.f, ((ee1) arrayList.get(0)).g + ee1Var3.f, ((ee1) ee1Var4.l.get(0)).g - ee1Var4.f, f5, i5);
                        sh1Var.d(iArr[0]);
                        ((w28) ((w28) this).b.e).e.d(iArr[1]);
                    } else if (z2 && z4) {
                        if (!ee1Var.c || !ee1Var2.c) {
                            return;
                        }
                        float f6 = or0Var2.W;
                        int i6 = ((ee1) ee1Var.l.get(0)).g + ee1Var.f;
                        int i7 = ((ee1) ee1Var2.l.get(0)).g - ee1Var2.f;
                        if (i5 == -1 || i5 == 0) {
                            int iG3 = g(i7 - i6, 0);
                            int i8 = (int) ((iG3 * f6) + 0.5f);
                            int iG4 = g(i8, 1);
                            if (i8 != iG4) {
                                iG3 = (int) ((iG4 / f6) + 0.5f);
                            }
                            sh1Var.d(iG3);
                            ((w28) ((w28) this).b.e).e.d(iG4);
                        } else if (i5 == 1) {
                            int iG5 = g(i7 - i6, 0);
                            int i9 = (int) ((iG5 / f6) + 0.5f);
                            int iG6 = g(i9, 1);
                            if (i9 != iG6) {
                                iG5 = (int) ((iG6 * f6) + 0.5f);
                            }
                            sh1Var.d(iG5);
                            ((w28) ((w28) this).b.e).e.d(iG6);
                        }
                    } else if (z3 && z5) {
                        if (!ee1Var3.c || !ee1Var4.c) {
                            return;
                        }
                        float f7 = or0Var2.W;
                        int i10 = ((ee1) ee1Var3.l.get(0)).g + ee1Var3.f;
                        int i11 = ((ee1) ee1Var4.l.get(0)).g - ee1Var4.f;
                        if (i5 == -1) {
                            iG = g(i11 - i10, 1);
                            i = (int) ((iG / f7) + 0.5f);
                            iG2 = g(i, 0);
                            if (i != iG2) {
                                iG = (int) ((iG2 * f7) + 0.5f);
                            }
                            sh1Var.d(iG2);
                            ((w28) ((w28) this).b.e).e.d(iG);
                        } else if (i5 == 0) {
                            int iG7 = g(i11 - i10, 1);
                            int i12 = (int) ((iG7 * f7) + 0.5f);
                            int iG8 = g(i12, 0);
                            if (i12 != iG8) {
                                iG7 = (int) ((iG8 / f7) + 0.5f);
                            }
                            sh1Var.d(iG8);
                            ((w28) ((w28) this).b.e).e.d(iG7);
                        } else if (i5 == 1) {
                            iG = g(i11 - i10, 1);
                            i = (int) ((iG / f7) + 0.5f);
                            iG2 = g(i, 0);
                            if (i != iG2) {
                                iG = (int) ((iG2 * f7) + 0.5f);
                            }
                            sh1Var.d(iG2);
                            ((w28) ((w28) this).b.e).e.d(iG);
                        }
                    }
                } else {
                    int i13 = or0Var2.X;
                    if (i13 != -1) {
                        if (i13 == 0) {
                            f4 = ((ee1) ((w28) or0Var2.e).e).g / or0Var2.W;
                            i2 = (int) (f4 + 0.5f);
                        } else if (i13 != 1) {
                            i2 = 0;
                        } else {
                            f2 = ((ee1) ((w28) or0Var2.e).e).g;
                            f3 = or0Var2.W;
                        }
                        sh1Var.d(i2);
                        f = 0.5f;
                    } else {
                        f2 = ((ee1) ((w28) or0Var2.e).e).g;
                        f3 = or0Var2.W;
                    }
                    f4 = f2 * f3;
                    i2 = (int) (f4 + 0.5f);
                    sh1Var.d(i2);
                    f = 0.5f;
                }
            } else {
                f = 0.5f;
            }
        }
        boolean z7 = ee1Var.c;
        ArrayList arrayList2 = ee1Var.l;
        if (z7) {
            boolean z8 = ee1Var2.c;
            ArrayList arrayList3 = ee1Var2.l;
            if (z8) {
                if (ee1Var.j && ee1Var2.j && ((ee1) sh1Var).j) {
                    return;
                }
                if (!((ee1) sh1Var).j && ((w28) this).d == 3) {
                    or0 or0Var4 = ((w28) this).b;
                    if (or0Var4.r == 0 && !or0Var4.x()) {
                        ee1 ee1Var5 = (ee1) arrayList2.get(0);
                        ee1 ee1Var6 = (ee1) arrayList3.get(0);
                        int i14 = ee1Var5.g + ee1Var.f;
                        int i15 = ee1Var6.g + ee1Var2.f;
                        ee1Var.d(i14);
                        ee1Var2.d(i15);
                        sh1Var.d(i15 - i14);
                        return;
                    }
                }
                if (!((ee1) sh1Var).j && ((w28) this).d == 3 && ((w28) this).a == 1 && arrayList2.size() > 0 && arrayList3.size() > 0) {
                    int iMin = Math.min((((ee1) arrayList3.get(0)).g + ee1Var2.f) - (((ee1) arrayList2.get(0)).g + ee1Var.f), sh1Var.m);
                    or0 or0Var5 = ((w28) this).b;
                    int i16 = or0Var5.v;
                    int iMax = Math.max(or0Var5.u, iMin);
                    if (i16 > 0) {
                        iMax = Math.min(i16, iMax);
                    }
                    sh1Var.d(iMax);
                }
                if (((ee1) sh1Var).j) {
                    ee1 ee1Var7 = (ee1) arrayList2.get(0);
                    ee1 ee1Var8 = (ee1) arrayList3.get(0);
                    int i17 = ee1Var7.g;
                    int i18 = ee1Var.f + i17;
                    int i19 = ee1Var8.g;
                    int i20 = ee1Var2.f + i19;
                    float f8 = ((w28) this).b.d0;
                    if (ee1Var7 == ee1Var8) {
                        f8 = f;
                    } else {
                        i17 = i18;
                        i19 = i20;
                    }
                    ee1Var.d((int) ((((i19 - i17) - ((ee1) sh1Var).g) * f8) + i17 + f));
                    ee1Var2.d(ee1Var.g + ((ee1) sh1Var).g);
                }
            }
        }
    }

    public final void d() {
        or0 or0Var;
        or0 or0Var2;
        int i;
        or0 or0Var3;
        or0 or0Var4;
        int i2;
        or0 or0Var5 = ((w28) this).b;
        boolean z = or0Var5.a;
        sh1 sh1Var = ((w28) this).e;
        if (z) {
            sh1Var.d(or0Var5.q());
        }
        boolean z2 = ((ee1) sh1Var).j;
        ArrayList arrayList = ((ee1) sh1Var).k;
        ArrayList arrayList2 = ((ee1) sh1Var).l;
        ee1 ee1Var = ((w28) this).i;
        ee1 ee1Var2 = ((w28) this).h;
        if (!z2) {
            or0 or0Var6 = ((w28) this).b;
            int i3 = or0Var6.p0[0];
            ((w28) this).d = i3;
            if (i3 != 3) {
                if (i3 == 4 && (or0Var4 = or0Var6.T) != null && ((i2 = or0Var4.p0[0]) == 1 || i2 == 4)) {
                    int iQ = (or0Var4.q() - ((w28) this).b.I.e()) - ((w28) this).b.K.e();
                    w28.b(ee1Var2, ((w28) or0Var4.d).h, ((w28) this).b.I.e());
                    w28.b(ee1Var, ((w28) or0Var4.d).i, -((w28) this).b.K.e());
                    sh1Var.d(iQ);
                    return;
                }
                if (i3 == 1) {
                    sh1Var.d(or0Var6.q());
                }
            }
        } else if (((w28) this).d == 4 && (or0Var2 = (or0Var = ((w28) this).b).T) != null && ((i = or0Var2.p0[0]) == 1 || i == 4)) {
            w28.b(ee1Var2, ((w28) or0Var2.d).h, or0Var.I.e());
            w28.b(ee1Var, ((w28) or0Var2.d).i, -((w28) this).b.K.e());
            return;
        }
        if (((ee1) sh1Var).j) {
            or0 or0Var7 = ((w28) this).b;
            if (or0Var7.a) {
                sq0[] sq0VarArr = or0Var7.Q;
                sq0 sq0Var = sq0VarArr[0];
                sq0 sq0Var2 = sq0Var.f;
                if (sq0Var2 != null && sq0VarArr[1].f != null) {
                    boolean zX = or0Var7.x();
                    or0 or0Var8 = ((w28) this).b;
                    if (zX) {
                        ee1Var2.f = or0Var8.Q[0].e();
                        ee1Var.f = -((w28) this).b.Q[1].e();
                        return;
                    }
                    ee1 ee1VarH = w28.h(or0Var8.Q[0]);
                    if (ee1VarH != null) {
                        w28.b(ee1Var2, ee1VarH, ((w28) this).b.Q[0].e());
                    }
                    ee1 ee1VarH2 = w28.h(((w28) this).b.Q[1]);
                    if (ee1VarH2 != null) {
                        w28.b(ee1Var, ee1VarH2, -((w28) this).b.Q[1].e());
                    }
                    ee1Var2.b = true;
                    ee1Var.b = true;
                    return;
                }
                if (sq0Var2 != null) {
                    ee1 ee1VarH3 = w28.h(sq0Var);
                    if (ee1VarH3 != null) {
                        w28.b(ee1Var2, ee1VarH3, ((w28) this).b.Q[0].e());
                        w28.b(ee1Var, ee1Var2, ((ee1) sh1Var).g);
                        return;
                    }
                    return;
                }
                sq0 sq0Var3 = sq0VarArr[1];
                if (sq0Var3.f != null) {
                    ee1 ee1VarH4 = w28.h(sq0Var3);
                    if (ee1VarH4 != null) {
                        w28.b(ee1Var, ee1VarH4, -((w28) this).b.Q[1].e());
                        w28.b(ee1Var2, ee1Var, -((ee1) sh1Var).g);
                        return;
                    }
                    return;
                }
                if ((or0Var7 instanceof zr2) || or0Var7.T == null || or0Var7.i(7).f != null) {
                    return;
                }
                or0 or0Var9 = ((w28) this).b;
                w28.b(ee1Var2, ((w28) or0Var9.T.d).h, or0Var9.r());
                w28.b(ee1Var, ee1Var2, ((ee1) sh1Var).g);
                return;
            }
        }
        if (((w28) this).d == 3) {
            or0 or0Var10 = ((w28) this).b;
            int i4 = or0Var10.r;
            if (i4 == 2) {
                or0 or0Var11 = or0Var10.T;
                if (or0Var11 != null) {
                    sh1 sh1Var2 = ((w28) or0Var11.e).e;
                    arrayList2.add(sh1Var2);
                    ((ee1) sh1Var2).k.add(sh1Var);
                    ((ee1) sh1Var).b = true;
                    arrayList.add(ee1Var2);
                    arrayList.add(ee1Var);
                }
            } else if (i4 == 3) {
                if (or0Var10.s == 3) {
                    ee1Var2.a = this;
                    ee1Var.a = this;
                    jt7 jt7Var = or0Var10.e;
                    ((w28) jt7Var).h.a = this;
                    ((w28) jt7Var).i.a = this;
                    ((ee1) sh1Var).a = this;
                    if (or0Var10.y()) {
                        arrayList2.add(((w28) ((w28) this).b.e).e);
                        ((ee1) ((w28) ((w28) this).b.e).e).k.add(sh1Var);
                        jt7 jt7Var2 = ((w28) this).b.e;
                        ((ee1) ((w28) jt7Var2).e).a = this;
                        arrayList2.add(((w28) jt7Var2).h);
                        arrayList2.add(((w28) ((w28) this).b.e).i);
                        ((w28) ((w28) this).b.e).h.k.add(sh1Var);
                        ((w28) ((w28) this).b.e).i.k.add(sh1Var);
                    } else {
                        boolean zX2 = ((w28) this).b.x();
                        or0 or0Var12 = ((w28) this).b;
                        if (zX2) {
                            ((ee1) ((w28) or0Var12.e).e).l.add(sh1Var);
                            arrayList.add(((w28) ((w28) this).b.e).e);
                        } else {
                            ((ee1) ((w28) or0Var12.e).e).l.add(sh1Var);
                        }
                    }
                } else {
                    sh1 sh1Var3 = ((w28) or0Var10.e).e;
                    arrayList2.add(sh1Var3);
                    ((ee1) sh1Var3).k.add(sh1Var);
                    ((w28) ((w28) this).b.e).h.k.add(sh1Var);
                    ((w28) ((w28) this).b.e).i.k.add(sh1Var);
                    ((ee1) sh1Var).b = true;
                    arrayList.add(ee1Var2);
                    arrayList.add(ee1Var);
                    ee1Var2.l.add(sh1Var);
                    ee1Var.l.add(sh1Var);
                }
            }
        }
        or0 or0Var13 = ((w28) this).b;
        sq0[] sq0VarArr2 = or0Var13.Q;
        sq0 sq0Var4 = sq0VarArr2[0];
        sq0 sq0Var5 = sq0Var4.f;
        if (sq0Var5 != null && sq0VarArr2[1].f != null) {
            boolean zX3 = or0Var13.x();
            or0 or0Var14 = ((w28) this).b;
            if (zX3) {
                ee1Var2.f = or0Var14.Q[0].e();
                ee1Var.f = -((w28) this).b.Q[1].e();
                return;
            }
            ee1 ee1VarH5 = w28.h(or0Var14.Q[0]);
            ee1 ee1VarH6 = w28.h(((w28) this).b.Q[1]);
            if (ee1VarH5 != null) {
                ee1VarH5.b(this);
            }
            if (ee1VarH6 != null) {
                ee1VarH6.b(this);
            }
            ((w28) this).j = 4;
            return;
        }
        if (sq0Var5 != null) {
            ee1 ee1VarH7 = w28.h(sq0Var4);
            if (ee1VarH7 != null) {
                w28.b(ee1Var2, ee1VarH7, ((w28) this).b.Q[0].e());
                c(ee1Var, ee1Var2, 1, sh1Var);
                return;
            }
            return;
        }
        sq0 sq0Var6 = sq0VarArr2[1];
        if (sq0Var6.f != null) {
            ee1 ee1VarH8 = w28.h(sq0Var6);
            if (ee1VarH8 != null) {
                w28.b(ee1Var, ee1VarH8, -((w28) this).b.Q[1].e());
                c(ee1Var2, ee1Var, -1, sh1Var);
                return;
            }
            return;
        }
        if ((or0Var13 instanceof zr2) || (or0Var3 = or0Var13.T) == null) {
            return;
        }
        w28.b(ee1Var2, ((w28) or0Var3.d).h, or0Var13.r());
        c(ee1Var, ee1Var2, 1, sh1Var);
    }

    public final void e() {
        ee1 ee1Var = ((w28) this).h;
        if (ee1Var.j) {
            ((w28) this).b.Y = ee1Var.g;
        }
    }

    public final void f() {
        ((w28) this).c = null;
        ((w28) this).h.c();
        ((w28) this).i.c();
        ((w28) this).e.c();
        ((w28) this).g = false;
    }

    public final boolean k() {
        return ((w28) this).d != 3 || ((w28) this).b.r == 0;
    }

    public final void n() {
        ((w28) this).g = false;
        ee1 ee1Var = ((w28) this).h;
        ee1Var.c();
        ee1Var.j = false;
        ee1 ee1Var2 = ((w28) this).i;
        ee1Var2.c();
        ee1Var2.j = false;
        ((ee1) ((w28) this).e).j = false;
    }

    public final String toString() {
        return "HorizontalRun " + ((w28) this).b.h0;
    }
}
