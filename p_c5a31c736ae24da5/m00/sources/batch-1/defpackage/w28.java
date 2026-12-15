package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class w28 implements yd1 {
    public int a;
    public or0 b;
    public n76 c;
    public int d;
    public final sh1 e = new sh1(this);
    public int f = 0;
    public boolean g = false;
    public final ee1 h = new ee1(this);
    public final ee1 i = new ee1(this);
    public int j = 1;

    public w28(or0 or0Var) {
        this.b = or0Var;
    }

    public static void b(ee1 ee1Var, ee1 ee1Var2, int i) {
        ee1Var.l.add(ee1Var2);
        ee1Var.f = i;
        ee1Var2.k.add(ee1Var);
    }

    public static ee1 h(sq0 sq0Var) {
        sq0 sq0Var2 = sq0Var.f;
        if (sq0Var2 == null) {
            return null;
        }
        or0 or0Var = sq0Var2.d;
        int iY = bv0.y(sq0Var2.e);
        if (iY == 1) {
            return or0Var.d.h;
        }
        if (iY == 2) {
            return or0Var.e.h;
        }
        if (iY == 3) {
            return or0Var.d.i;
        }
        if (iY == 4) {
            return or0Var.e.i;
        }
        if (iY != 5) {
            return null;
        }
        return or0Var.e.k;
    }

    public static ee1 i(sq0 sq0Var, int i) {
        sq0 sq0Var2 = sq0Var.f;
        if (sq0Var2 == null) {
            return null;
        }
        or0 or0Var = sq0Var2.d;
        w28 w28Var = i == 0 ? or0Var.d : or0Var.e;
        int iY = bv0.y(sq0Var2.e);
        if (iY == 1 || iY == 2) {
            return w28Var.h;
        }
        if (iY == 3 || iY == 4) {
            return w28Var.i;
        }
        return null;
    }

    public final void c(ee1 ee1Var, ee1 ee1Var2, int i, sh1 sh1Var) {
        ee1Var.l.add(ee1Var2);
        ee1Var.l.add(this.e);
        ee1Var.h = i;
        ee1Var.i = sh1Var;
        ee1Var2.k.add(ee1Var);
        ((ee1) sh1Var).k.add(ee1Var);
    }

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public final int g(int i, int i2) {
        or0 or0Var = this.b;
        if (i2 == 0) {
            int i3 = or0Var.v;
            int iMax = Math.max(or0Var.u, i);
            if (i3 > 0) {
                iMax = Math.min(i3, i);
            }
            if (iMax != i) {
                return iMax;
            }
        } else {
            int i4 = or0Var.y;
            int iMax2 = Math.max(or0Var.x, i);
            if (i4 > 0) {
                iMax2 = Math.min(i4, i);
            }
            if (iMax2 != i) {
                return iMax2;
            }
        }
        return i;
    }

    public long j() {
        sh1 sh1Var = this.e;
        if (((ee1) sh1Var).j) {
            return ((ee1) sh1Var).g;
        }
        return 0L;
    }

    public abstract boolean k();

    /* JADX WARN: Code duplicated, block: B:28:0x0054 */
    /* JADX WARN: Code duplicated, block: B:29:0x0056 */
    /* JADX WARN: Code duplicated, block: B:32:0x005e */
    /* JADX WARN: Code duplicated, block: B:34:0x0064 */
    /* JADX WARN: Code duplicated, block: B:35:0x0069 */
    public final void l(sq0 sq0Var, sq0 sq0Var2, int i) {
        sh1 sh1Var;
        float f;
        int i2;
        int i3;
        ee1 ee1VarH = h(sq0Var);
        ee1 ee1VarH2 = h(sq0Var2);
        if (ee1VarH.j && ee1VarH2.j) {
            int iE = sq0Var.e() + ee1VarH.g;
            int iE2 = ee1VarH2.g - sq0Var2.e();
            int i4 = iE2 - iE;
            sh1 sh1Var2 = this.e;
            if (!((ee1) sh1Var2).j && this.d == 3) {
                int i5 = this.a;
                if (i5 == 0) {
                    sh1Var2.d(g(i4, i));
                } else if (i5 == 1) {
                    sh1Var2.d(Math.min(g(sh1Var2.m, i), i4));
                } else if (i5 == 2) {
                    or0 or0Var = this.b;
                    or0 or0Var2 = or0Var.T;
                    if (or0Var2 != null) {
                        sh1 sh1Var3 = (i == 0 ? or0Var2.d : or0Var2.e).e;
                        if (((ee1) sh1Var3).j) {
                            sh1Var2.d(g((int) ((((ee1) sh1Var3).g * (i == 0 ? or0Var.w : or0Var.z)) + 0.5f), i));
                        }
                    }
                } else if (i5 == 3) {
                    or0 or0Var3 = this.b;
                    w28 w28Var = or0Var3.d;
                    if (w28Var.d == 3 && w28Var.a == 3) {
                        jt7 jt7Var = or0Var3.e;
                        if (jt7Var.d != 3 || jt7Var.a != 3) {
                            if (i == 0) {
                                w28Var = or0Var3.e;
                            }
                            sh1Var = w28Var.e;
                            if (((ee1) sh1Var).j) {
                                f = or0Var3.W;
                                i2 = ((ee1) sh1Var).g;
                                if (i == 1) {
                                    i3 = (int) ((i2 / f) + 0.5f);
                                } else {
                                    i3 = (int) ((f * i2) + 0.5f);
                                }
                                sh1Var2.d(i3);
                            }
                        }
                    } else {
                        if (i == 0) {
                            w28Var = or0Var3.e;
                        }
                        sh1Var = w28Var.e;
                        if (((ee1) sh1Var).j) {
                            f = or0Var3.W;
                            i2 = ((ee1) sh1Var).g;
                            if (i == 1) {
                                i3 = (int) ((i2 / f) + 0.5f);
                            } else {
                                i3 = (int) ((f * i2) + 0.5f);
                            }
                            sh1Var2.d(i3);
                        }
                    }
                }
            }
            if (((ee1) sh1Var2).j) {
                int i6 = ((ee1) sh1Var2).g;
                ee1 ee1Var = this.i;
                ee1 ee1Var2 = this.h;
                if (i6 == i4) {
                    ee1Var2.d(iE);
                    ee1Var.d(iE2);
                    return;
                }
                or0 or0Var4 = this.b;
                float f2 = i == 0 ? or0Var4.d0 : or0Var4.e0;
                if (ee1VarH == ee1VarH2) {
                    iE = ee1VarH.g;
                    iE2 = ee1VarH2.g;
                    f2 = 0.5f;
                }
                ee1Var2.d((int) ((((iE2 - iE) - i6) * f2) + iE + 0.5f));
                ee1Var.d(ee1Var2.g + ((ee1) sh1Var2).g);
            }
        }
    }
}
