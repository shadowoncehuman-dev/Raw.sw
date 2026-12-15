package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jt7 extends w28 {
    public ee1 k;
    public dz l;

    public final void a(yd1 yd1Var) {
        float f;
        float f2;
        float f3;
        int i;
        if (bv0.y(((w28) this).j) == 3) {
            or0 or0Var = ((w28) this).b;
            l(or0Var.J, or0Var.L, 1);
            return;
        }
        sh1 sh1Var = ((w28) this).e;
        if (((ee1) sh1Var).c && !((ee1) sh1Var).j && ((w28) this).d == 3) {
            or0 or0Var2 = ((w28) this).b;
            int i2 = or0Var2.s;
            if (i2 == 2) {
                or0 or0Var3 = or0Var2.T;
                if (or0Var3 != null) {
                    sh1 sh1Var2 = ((w28) or0Var3.e).e;
                    if (((ee1) sh1Var2).j) {
                        sh1Var.d((int) ((((ee1) sh1Var2).g * or0Var2.z) + 0.5f));
                    }
                }
            } else if (i2 == 3) {
                sh1 sh1Var3 = ((w28) or0Var2.d).e;
                if (((ee1) sh1Var3).j) {
                    int i3 = or0Var2.X;
                    if (i3 != -1) {
                        if (i3 == 0) {
                            f3 = ((ee1) sh1Var3).g * or0Var2.W;
                            i = (int) (f3 + 0.5f);
                        } else if (i3 != 1) {
                            i = 0;
                        } else {
                            f = ((ee1) sh1Var3).g;
                            f2 = or0Var2.W;
                        }
                        sh1Var.d(i);
                    } else {
                        f = ((ee1) sh1Var3).g;
                        f2 = or0Var2.W;
                    }
                    f3 = f / f2;
                    i = (int) (f3 + 0.5f);
                    sh1Var.d(i);
                }
            }
        }
        ee1 ee1Var = ((w28) this).h;
        boolean z = ee1Var.c;
        ArrayList arrayList = ee1Var.l;
        if (z) {
            ee1 ee1Var2 = ((w28) this).i;
            boolean z2 = ee1Var2.c;
            ArrayList arrayList2 = ee1Var2.l;
            if (z2) {
                if (ee1Var.j && ee1Var2.j && ((ee1) sh1Var).j) {
                    return;
                }
                if (!((ee1) sh1Var).j && ((w28) this).d == 3) {
                    or0 or0Var4 = ((w28) this).b;
                    if (or0Var4.r == 0 && !or0Var4.y()) {
                        ee1 ee1Var3 = (ee1) arrayList.get(0);
                        ee1 ee1Var4 = (ee1) arrayList2.get(0);
                        int i4 = ee1Var3.g + ee1Var.f;
                        int i5 = ee1Var4.g + ee1Var2.f;
                        ee1Var.d(i4);
                        ee1Var2.d(i5);
                        sh1Var.d(i5 - i4);
                        return;
                    }
                }
                if (!((ee1) sh1Var).j && ((w28) this).d == 3 && ((w28) this).a == 1 && arrayList.size() > 0 && arrayList2.size() > 0) {
                    ee1 ee1Var5 = (ee1) arrayList.get(0);
                    int i6 = (((ee1) arrayList2.get(0)).g + ee1Var2.f) - (ee1Var5.g + ee1Var.f);
                    int i7 = sh1Var.m;
                    if (i6 < i7) {
                        sh1Var.d(i6);
                    } else {
                        sh1Var.d(i7);
                    }
                }
                if (((ee1) sh1Var).j && arrayList.size() > 0 && arrayList2.size() > 0) {
                    ee1 ee1Var6 = (ee1) arrayList.get(0);
                    ee1 ee1Var7 = (ee1) arrayList2.get(0);
                    int i8 = ee1Var6.g;
                    int i9 = ee1Var.f + i8;
                    int i10 = ee1Var7.g;
                    int i11 = ee1Var2.f + i10;
                    float f4 = ((w28) this).b.e0;
                    if (ee1Var6 == ee1Var7) {
                        f4 = 0.5f;
                    } else {
                        i8 = i9;
                        i10 = i11;
                    }
                    ee1Var.d((int) ((((i10 - i8) - ((ee1) sh1Var).g) * f4) + i8 + 0.5f));
                    ee1Var2.d(ee1Var.g + ((ee1) sh1Var).g);
                }
            }
        }
    }

    public final void d() {
        or0 or0Var;
        or0 or0Var2;
        or0 or0Var3;
        or0 or0Var4;
        ee1 ee1Var = this.k;
        or0 or0Var5 = ((w28) this).b;
        boolean z = or0Var5.a;
        sh1 sh1Var = ((w28) this).e;
        if (z) {
            sh1Var.d(or0Var5.k());
        }
        boolean z2 = ((ee1) sh1Var).j;
        ArrayList arrayList = ((ee1) sh1Var).k;
        ArrayList arrayList2 = ((ee1) sh1Var).l;
        ee1 ee1Var2 = ((w28) this).i;
        ee1 ee1Var3 = ((w28) this).h;
        if (!z2) {
            or0 or0Var6 = ((w28) this).b;
            ((w28) this).d = or0Var6.p0[1];
            if (or0Var6.E) {
                this.l = new dz(this);
            }
            int i = ((w28) this).d;
            if (i != 3) {
                if (i == 4 && (or0Var4 = ((w28) this).b.T) != null && or0Var4.p0[1] == 1) {
                    int iK = (or0Var4.k() - ((w28) this).b.J.e()) - ((w28) this).b.L.e();
                    w28.b(ee1Var3, ((w28) or0Var4.e).h, ((w28) this).b.J.e());
                    w28.b(ee1Var2, ((w28) or0Var4.e).i, -((w28) this).b.L.e());
                    sh1Var.d(iK);
                    return;
                }
                if (i == 1) {
                    sh1Var.d(((w28) this).b.k());
                }
            }
        } else if (((w28) this).d == 4 && (or0Var2 = (or0Var = ((w28) this).b).T) != null && or0Var2.p0[1] == 1) {
            w28.b(ee1Var3, ((w28) or0Var2.e).h, or0Var.J.e());
            w28.b(ee1Var2, ((w28) or0Var2.e).i, -((w28) this).b.L.e());
            return;
        }
        boolean z3 = ((ee1) sh1Var).j;
        if (z3) {
            or0 or0Var7 = ((w28) this).b;
            if (or0Var7.a) {
                sq0[] sq0VarArr = or0Var7.Q;
                sq0 sq0Var = sq0VarArr[2];
                sq0 sq0Var2 = sq0Var.f;
                if (sq0Var2 != null && sq0VarArr[3].f != null) {
                    boolean zY = or0Var7.y();
                    or0 or0Var8 = ((w28) this).b;
                    if (zY) {
                        ee1Var3.f = or0Var8.Q[2].e();
                        ee1Var2.f = -((w28) this).b.Q[3].e();
                    } else {
                        ee1 ee1VarH = w28.h(or0Var8.Q[2]);
                        if (ee1VarH != null) {
                            w28.b(ee1Var3, ee1VarH, ((w28) this).b.Q[2].e());
                        }
                        ee1 ee1VarH2 = w28.h(((w28) this).b.Q[3]);
                        if (ee1VarH2 != null) {
                            w28.b(ee1Var2, ee1VarH2, -((w28) this).b.Q[3].e());
                        }
                        ee1Var3.b = true;
                        ee1Var2.b = true;
                    }
                    or0 or0Var9 = ((w28) this).b;
                    if (or0Var9.E) {
                        w28.b(ee1Var, ee1Var3, or0Var9.a0);
                        return;
                    }
                    return;
                }
                if (sq0Var2 != null) {
                    ee1 ee1VarH3 = w28.h(sq0Var);
                    if (ee1VarH3 != null) {
                        w28.b(ee1Var3, ee1VarH3, ((w28) this).b.Q[2].e());
                        w28.b(ee1Var2, ee1Var3, ((ee1) sh1Var).g);
                        or0 or0Var10 = ((w28) this).b;
                        if (or0Var10.E) {
                            w28.b(ee1Var, ee1Var3, or0Var10.a0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                sq0 sq0Var3 = sq0VarArr[3];
                if (sq0Var3.f != null) {
                    ee1 ee1VarH4 = w28.h(sq0Var3);
                    if (ee1VarH4 != null) {
                        w28.b(ee1Var2, ee1VarH4, -((w28) this).b.Q[3].e());
                        w28.b(ee1Var3, ee1Var2, -((ee1) sh1Var).g);
                    }
                    or0 or0Var11 = ((w28) this).b;
                    if (or0Var11.E) {
                        w28.b(ee1Var, ee1Var3, or0Var11.a0);
                        return;
                    }
                    return;
                }
                sq0 sq0Var4 = sq0VarArr[4];
                if (sq0Var4.f != null) {
                    ee1 ee1VarH5 = w28.h(sq0Var4);
                    if (ee1VarH5 != null) {
                        w28.b(ee1Var, ee1VarH5, 0);
                        w28.b(ee1Var3, ee1Var, -((w28) this).b.a0);
                        w28.b(ee1Var2, ee1Var3, ((ee1) sh1Var).g);
                        return;
                    }
                    return;
                }
                if ((or0Var7 instanceof zr2) || or0Var7.T == null || or0Var7.i(7).f != null) {
                    return;
                }
                or0 or0Var12 = ((w28) this).b;
                w28.b(ee1Var3, ((w28) or0Var12.T.e).h, or0Var12.s());
                w28.b(ee1Var2, ee1Var3, ((ee1) sh1Var).g);
                or0 or0Var13 = ((w28) this).b;
                if (or0Var13.E) {
                    w28.b(ee1Var, ee1Var3, or0Var13.a0);
                    return;
                }
                return;
            }
        }
        if (z3 || ((w28) this).d != 3) {
            sh1Var.b(this);
        } else {
            or0 or0Var14 = ((w28) this).b;
            int i2 = or0Var14.s;
            if (i2 == 2) {
                or0 or0Var15 = or0Var14.T;
                if (or0Var15 != null) {
                    sh1 sh1Var2 = ((w28) or0Var15.e).e;
                    arrayList2.add(sh1Var2);
                    ((ee1) sh1Var2).k.add(sh1Var);
                    ((ee1) sh1Var).b = true;
                    arrayList.add(ee1Var3);
                    arrayList.add(ee1Var2);
                }
            } else if (i2 == 3 && !or0Var14.y()) {
                or0 or0Var16 = ((w28) this).b;
                if (or0Var16.r != 3) {
                    sh1 sh1Var3 = ((w28) or0Var16.d).e;
                    arrayList2.add(sh1Var3);
                    ((ee1) sh1Var3).k.add(sh1Var);
                    ((ee1) sh1Var).b = true;
                    arrayList.add(ee1Var3);
                    arrayList.add(ee1Var2);
                }
            }
        }
        or0 or0Var17 = ((w28) this).b;
        sq0[] sq0VarArr2 = or0Var17.Q;
        sq0 sq0Var5 = sq0VarArr2[2];
        sq0 sq0Var6 = sq0Var5.f;
        if (sq0Var6 != null && sq0VarArr2[3].f != null) {
            boolean zY2 = or0Var17.y();
            or0 or0Var18 = ((w28) this).b;
            if (zY2) {
                ee1Var3.f = or0Var18.Q[2].e();
                ee1Var2.f = -((w28) this).b.Q[3].e();
            } else {
                ee1 ee1VarH6 = w28.h(or0Var18.Q[2]);
                ee1 ee1VarH7 = w28.h(((w28) this).b.Q[3]);
                if (ee1VarH6 != null) {
                    ee1VarH6.b(this);
                }
                if (ee1VarH7 != null) {
                    ee1VarH7.b(this);
                }
                ((w28) this).j = 4;
            }
            if (((w28) this).b.E) {
                c(ee1Var, ee1Var3, 1, this.l);
            }
        } else if (sq0Var6 != null) {
            ee1 ee1VarH8 = w28.h(sq0Var5);
            if (ee1VarH8 != null) {
                w28.b(ee1Var3, ee1VarH8, ((w28) this).b.Q[2].e());
                c(ee1Var2, ee1Var3, 1, sh1Var);
                if (((w28) this).b.E) {
                    c(ee1Var, ee1Var3, 1, this.l);
                }
                if (((w28) this).d == 3) {
                    or0 or0Var19 = ((w28) this).b;
                    if (or0Var19.W > 0.0f) {
                        ut2 ut2Var = or0Var19.d;
                        if (((w28) ut2Var).d == 3) {
                            ((ee1) ((w28) ut2Var).e).k.add(sh1Var);
                            arrayList2.add(((w28) ((w28) this).b.d).e);
                            ((ee1) sh1Var).a = this;
                        }
                    }
                }
            }
        } else {
            sq0 sq0Var7 = sq0VarArr2[3];
            if (sq0Var7.f != null) {
                ee1 ee1VarH9 = w28.h(sq0Var7);
                if (ee1VarH9 != null) {
                    w28.b(ee1Var2, ee1VarH9, -((w28) this).b.Q[3].e());
                    c(ee1Var3, ee1Var2, -1, sh1Var);
                    if (((w28) this).b.E) {
                        c(ee1Var, ee1Var3, 1, this.l);
                    }
                }
            } else {
                sq0 sq0Var8 = sq0VarArr2[4];
                if (sq0Var8.f != null) {
                    ee1 ee1VarH10 = w28.h(sq0Var8);
                    if (ee1VarH10 != null) {
                        w28.b(ee1Var, ee1VarH10, 0);
                        c(ee1Var3, ee1Var, -1, this.l);
                        c(ee1Var2, ee1Var3, 1, sh1Var);
                    }
                } else if (!(or0Var17 instanceof zr2) && (or0Var3 = or0Var17.T) != null) {
                    w28.b(ee1Var3, ((w28) or0Var3.e).h, or0Var17.s());
                    c(ee1Var2, ee1Var3, 1, sh1Var);
                    if (((w28) this).b.E) {
                        c(ee1Var, ee1Var3, 1, this.l);
                    }
                    if (((w28) this).d == 3) {
                        or0 or0Var20 = ((w28) this).b;
                        if (or0Var20.W > 0.0f) {
                            ut2 ut2Var2 = or0Var20.d;
                            if (((w28) ut2Var2).d == 3) {
                                ((ee1) ((w28) ut2Var2).e).k.add(sh1Var);
                                arrayList2.add(((w28) ((w28) this).b.d).e);
                                ((ee1) sh1Var).a = this;
                            }
                        }
                    }
                }
            }
        }
        if (arrayList2.size() == 0) {
            ((ee1) sh1Var).c = true;
        }
    }

    public final void e() {
        ee1 ee1Var = ((w28) this).h;
        if (ee1Var.j) {
            ((w28) this).b.Z = ee1Var.g;
        }
    }

    public final void f() {
        ((w28) this).c = null;
        ((w28) this).h.c();
        ((w28) this).i.c();
        this.k.c();
        ((w28) this).e.c();
        ((w28) this).g = false;
    }

    public final boolean k() {
        return ((w28) this).d != 3 || ((w28) this).b.s == 0;
    }

    public final void m() {
        ((w28) this).g = false;
        ee1 ee1Var = ((w28) this).h;
        ee1Var.c();
        ee1Var.j = false;
        ee1 ee1Var2 = ((w28) this).i;
        ee1Var2.c();
        ee1Var2.j = false;
        ee1 ee1Var3 = this.k;
        ee1Var3.c();
        ee1Var3.j = false;
        ((ee1) ((w28) this).e).j = false;
    }

    public final String toString() {
        return "VerticalRun " + ((w28) this).b.h0;
    }
}
