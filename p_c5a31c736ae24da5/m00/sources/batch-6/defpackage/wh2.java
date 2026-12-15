package defpackage;

import android.graphics.Bitmap;
import java.util.Date;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wh2 implements k10 {
    public final boolean A;
    public final String B;
    public final int C;
    public final int D;
    public z50 E;
    public final int F;
    public int G;
    public boolean H;
    public final vh2 I;
    public final pm4 x;
    public final hb y;
    public final th2 z;

    public wh2(String str, pm4 pm4Var, hb hbVar, th2 th2Var, boolean z) {
        this.x = pm4Var;
        this.y = hbVar;
        this.z = th2Var;
        this.A = z;
        this.B = str == null ? String.valueOf(hashCode()) : str;
        this.C = ((ib) pm4Var.y).c.k();
        this.D = ((ib) pm4Var.y).c.h();
        long jP = 1000 / ((long) (((ib) pm4Var.y).f / pm4Var.p()));
        int i = (int) (jP < 1 ? 1L : jP);
        this.F = i;
        this.G = i;
        this.H = true;
        this.I = new vh2(this);
    }

    public final jl a(int i, int i2) {
        int i3 = this.D;
        boolean z = this.A;
        int i4 = this.C;
        if (!z) {
            return new jl(i4, i3);
        }
        if (i < i4 || i2 < i3) {
            double d = ((double) i4) / ((double) i3);
            if (i2 > i) {
                if (i2 > i3) {
                    i2 = i3;
                }
                i4 = (int) (((double) i2) * d);
                i3 = i2;
            } else {
                if (i > i4) {
                    i = i4;
                }
                i3 = (int) (((double) i) / d);
                i4 = i;
            }
        }
        return new jl(i4, i3);
    }

    public final void b() {
        c();
        f();
    }

    public final z50 c() {
        z50 z50Var;
        if (this.E == null) {
            th2 th2Var = this.z;
            String str = this.B;
            hb hbVar = this.y;
            pm4 pm4Var = this.x;
            str.getClass();
            ConcurrentHashMap concurrentHashMap = th2.f;
            synchronized (concurrentHashMap) {
                kn7 kn7Var = (kn7) concurrentHashMap.get(str);
                if (kn7Var != null) {
                    concurrentHashMap.remove(str);
                    z50Var = kn7Var.a;
                } else {
                    z50Var = new z50(th2Var.a, hbVar, new fa2(th2Var.b, false), pm4Var, th2Var.c, th2Var.d, th2Var.e);
                }
            }
            this.E = z50Var;
        }
        return this.E;
    }

    public final s71 e(int i, int i2, int i3) {
        s58 s58VarD;
        s71 s71VarP;
        ci2 ci2Var = ci2.x;
        jl jlVarA = a(i2, i3);
        z50 z50VarC = c();
        if (z50VarC != null) {
            int i4 = jlVarA.a;
            int i5 = jlVarA.b;
            if (z50VarC.g) {
                s71 s71Var = z50VarC.h;
                if (s71Var != null && (s71VarP = s71Var.p()) != null) {
                    s58VarD = new s58(s71VarP, 14, ci2Var);
                } else if (i4 == 0 || i5 == 0) {
                    s58VarD = new s58(null, 14, ci2.z);
                } else {
                    s71 s71VarA = z50VarC.a.a(i4, i5, Bitmap.Config.ARGB_8888);
                    z50VarC.b.w(0, (Bitmap) s71VarA.J());
                    z50VarC.h = s71VarA;
                    s58VarD = new s58(s71VarA.e(), 14, ci2Var);
                }
            } else {
                Integer num = (Integer) z50VarC.n.get(Integer.valueOf(i));
                if ((z50VarC.e && (i4 == 0 || i5 == 0)) || num == null) {
                    s58VarD = z50VarC.d(i);
                } else {
                    z50VarC.m = num.intValue();
                    y50 y50Var = (y50) z50VarC.i.get(num);
                    if (y50Var == null || y50Var.b || !y50Var.a.K()) {
                        y50Var = null;
                    }
                    if (y50Var != null) {
                        fa2 fa2Var = z50VarC.l;
                        int i6 = z50VarC.j;
                        int iIntValue = num.intValue();
                        int iN = fa2Var.n(z50VarC.f + i6);
                        if (i6 >= iN ? !((i6 > iIntValue || iIntValue > fa2Var.x) && (iIntValue < 0 || iIntValue > iN)) : !(i6 > iIntValue || iIntValue > iN)) {
                            z50VarC.f(i4, i5);
                        }
                        s58VarD = new s58(y50Var.a.e(), 14, ci2Var);
                    } else {
                        z50VarC.f(i4, i5);
                        s58VarD = z50VarC.d(num.intValue());
                    }
                }
            }
        } else {
            s58VarD = null;
        }
        if (s58VarD != null) {
            AtomicInteger atomicInteger = yb.a;
            vh2 vh2Var = this.I;
            vh2Var.getClass();
            ConcurrentHashMap concurrentHashMap = yb.d;
            if (!concurrentHashMap.contains(vh2Var)) {
                concurrentHashMap.put(vh2Var, Integer.valueOf((int) (vh2Var.a * 0.2f)));
            }
            int iOrdinal = ((ci2) s58VarD.z).ordinal();
            if (iOrdinal == 0) {
                yb.a.incrementAndGet();
            } else if (iOrdinal == 1) {
                yb.b.incrementAndGet();
            } else {
                if (iOrdinal != 2) {
                    c82.b();
                    return null;
                }
                yb.c.incrementAndGet();
            }
        }
        this.H = true;
        if (s58VarD != null) {
            return (s71) s58VarD.y;
        }
        return null;
    }

    public final void f() {
        z50 z50VarC = c();
        if (z50VarC != null) {
            ConcurrentHashMap concurrentHashMap = th2.f;
            String str = this.B;
            str.getClass();
            th2.f.put(str, new kn7(z50VarC, new Date()));
        }
        this.E = null;
        this.H = false;
    }

    public final void g(k71 k71Var, j10 j10Var, a10 a10Var, int i) {
        k71Var.getClass();
    }

    public final void h(int i, int i2) {
        if (i <= 0 || i2 <= 0 || this.C <= 0 || this.D <= 0) {
            return;
        }
        this.H = true;
        jl jlVarA = a(i, i2);
        z50 z50VarC = c();
        if (z50VarC != null) {
            int i3 = jlVarA.a;
            int i4 = jlVarA.b;
            if (z50VarC.g) {
                return;
            }
            z50VarC.f(i3, i4);
        }
    }
}
