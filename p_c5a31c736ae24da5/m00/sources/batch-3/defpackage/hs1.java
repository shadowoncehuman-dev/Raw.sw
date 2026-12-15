package defpackage;

import android.os.SystemClock;
import android.util.Log;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hs1 {
    public static final boolean i = Log.isLoggable("Engine", 2);
    public final ba5 a;
    public final vo4 b;
    public final h04 c;
    public final oc7 d;
    public final b40 e;
    public final ep2 f;
    public final qi2 g;
    public final fk6 h;

    public hs1(h04 h04Var, ki1 ki1Var, ao2 ao2Var, ao2 ao2Var2, ao2 ao2Var3, ao2 ao2Var4) throws Throwable {
        Throwable th;
        this.c = h04Var;
        ep2 ep2Var = new ep2(ki1Var);
        this.f = ep2Var;
        fk6 fk6Var = new fk6(3);
        this.h = fk6Var;
        synchronized (this) {
            try {
                try {
                    synchronized (fk6Var) {
                        try {
                            fk6Var.A = this;
                        } catch (Throwable th2) {
                            Throwable th3 = th2;
                            while (true) {
                                try {
                                    throw th3;
                                } catch (Throwable th4) {
                                    th3 = th4;
                                }
                            }
                        }
                    }
                    this.b = new vo4(23);
                    this.a = new ba5(18);
                    this.d = new oc7(ao2Var, ao2Var2, ao2Var3, ao2Var4, this, this);
                    this.g = new qi2(ep2Var);
                    this.e = new b40(9);
                    h04Var.d = this;
                } catch (Throwable th5) {
                    th = th5;
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
                throw th;
            }
        }
    }

    public static void c(String str, long j, ms1 ms1Var) {
        StringBuilder sbO = pa3.o(str, " in ");
        sbO.append(hx3.a(j));
        sbO.append("ms, key: ");
        sbO.append(ms1Var);
        Log.v("Engine", sbO.toString());
    }

    public static void f(p36 p36Var) {
        if (p36Var instanceof ns1) {
            ((ns1) p36Var).c();
        } else {
            p70.s("Cannot release anything but an EngineResource");
        }
    }

    public final n21 a(wn2 wn2Var, Object obj, rk3 rk3Var, int i2, int i3, Class cls, Class cls2, ib5 ib5Var, qi1 qi1Var, sa0 sa0Var, boolean z, boolean z2, hy4 hy4Var, boolean z3, boolean z4, boolean z5, nq6 nq6Var, Executor executor) {
        long jElapsedRealtimeNanos;
        if (i) {
            int i4 = hx3.b;
            jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        } else {
            jElapsedRealtimeNanos = 0;
        }
        this.b.getClass();
        ms1 ms1Var = new ms1(obj, rk3Var, i2, i3, sa0Var, cls, cls2, hy4Var);
        synchronized (this) {
            try {
                ns1 ns1VarB = b(ms1Var, z3, jElapsedRealtimeNanos);
                if (ns1VarB == null) {
                    return g(wn2Var, obj, rk3Var, i2, i3, cls, cls2, ib5Var, qi1Var, sa0Var, z, z2, hy4Var, z3, z4, z5, nq6Var, executor, ms1Var, jElapsedRealtimeNanos);
                }
                nq6Var.e(ns1VarB, u21.B);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final ns1 b(ms1 ms1Var, boolean z, long j) {
        ns1 ns1Var;
        Object obj;
        hs1 hs1Var;
        ms1 ms1Var2;
        ns1 ns1Var2;
        if (z) {
            fk6 fk6Var = this.h;
            synchronized (fk6Var) {
                d7 d7Var = (d7) ((HashMap) fk6Var.y).get(ms1Var);
                if (d7Var == null) {
                    ns1Var = null;
                } else {
                    ns1Var = (ns1) d7Var.get();
                    if (ns1Var == null) {
                        fk6Var.t(d7Var);
                    }
                }
            }
            if (ns1Var != null) {
                ns1Var.b();
            }
            if (ns1Var != null) {
                if (i) {
                    c("Loaded resource from active resources", j, ms1Var);
                }
                return ns1Var;
            }
            h04 h04Var = this.c;
            synchronized (h04Var) {
                f04 f04Var = (f04) ((LinkedHashMap) ((e71) h04Var).c).remove(ms1Var);
                if (f04Var == null) {
                    obj = null;
                } else {
                    ((e71) h04Var).b -= (long) f04Var.b;
                    obj = f04Var.a;
                }
            }
            p36 p36Var = (p36) obj;
            if (p36Var == null) {
                hs1Var = this;
                ms1Var2 = ms1Var;
                ns1Var2 = null;
            } else if (p36Var instanceof ns1) {
                ns1Var2 = (ns1) p36Var;
                hs1Var = this;
                ms1Var2 = ms1Var;
            } else {
                hs1Var = this;
                ms1Var2 = ms1Var;
                ns1Var2 = new ns1(p36Var, true, true, ms1Var2, hs1Var);
            }
            if (ns1Var2 != null) {
                ns1Var2.b();
                hs1Var.h.b(ms1Var2, ns1Var2);
            }
            if (ns1Var2 != null) {
                if (i) {
                    c("Loaded resource from cache", j, ms1Var2);
                }
                return ns1Var2;
            }
        }
        return null;
    }

    public final synchronized void d(ls1 ls1Var, ms1 ms1Var, ns1 ns1Var) {
        try {
            if (ns1Var != null && ns1Var.x) {
                this.h.b(ms1Var, ns1Var);
            }
            ba5 ba5Var = this.a;
            ba5Var.getClass();
            HashMap map = (HashMap) (ls1Var.K ? ba5Var.y : ba5Var.x);
            if (ls1Var == map.get(ms1Var)) {
                map.remove(ms1Var);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void e(rk3 rk3Var, ns1 ns1Var) {
        fk6 fk6Var = this.h;
        synchronized (fk6Var) {
            d7 d7Var = (d7) ((HashMap) fk6Var.y).remove(rk3Var);
            if (d7Var != null) {
                d7Var.c = null;
                d7Var.clear();
            }
        }
        if (ns1Var.x) {
        } else {
            this.e.t(ns1Var, false);
        }
    }

    public final n21 g(wn2 wn2Var, Object obj, rk3 rk3Var, int i2, int i3, Class cls, Class cls2, ib5 ib5Var, qi1 qi1Var, Map map, boolean z, boolean z2, hy4 hy4Var, boolean z3, boolean z4, boolean z5, nq6 nq6Var, Executor executor, ms1 ms1Var, long j) {
        ao2 ao2Var;
        ba5 ba5Var = this.a;
        ls1 ls1Var = (ls1) ((HashMap) (z5 ? ba5Var.y : ba5Var.x)).get(ms1Var);
        if (ls1Var != null) {
            ls1Var.a(nq6Var, executor);
            if (i) {
                c("Added to existing load", j, ms1Var);
            }
            return new n21(this, nq6Var, ls1Var);
        }
        ls1 ls1Var2 = (ls1) ((t58) this.d.h).f();
        synchronized (ls1Var2) {
            ls1Var2.H = ms1Var;
            ls1Var2.I = z3;
            ls1Var2.J = z4;
            ls1Var2.K = z5;
        }
        qi2 qi2Var = this.g;
        s51 s51Var = (s51) ((t58) qi2Var.A).f();
        int i4 = qi2Var.y;
        qi2Var.y = i4 + 1;
        r51 r51Var = s51Var.x;
        ep2 ep2Var = s51Var.A;
        r51Var.c = wn2Var;
        r51Var.d = obj;
        r51Var.n = rk3Var;
        r51Var.e = i2;
        r51Var.f = i3;
        r51Var.p = qi1Var;
        r51Var.g = cls;
        r51Var.h = ep2Var;
        r51Var.k = cls2;
        r51Var.o = ib5Var;
        r51Var.i = hy4Var;
        r51Var.j = map;
        r51Var.q = z;
        r51Var.r = z2;
        s51Var.E = wn2Var;
        s51Var.F = rk3Var;
        s51Var.G = ib5Var;
        s51Var.H = ms1Var;
        s51Var.I = i2;
        s51Var.J = i3;
        s51Var.K = qi1Var;
        s51Var.P = z5;
        s51Var.L = hy4Var;
        s51Var.M = ls1Var2;
        s51Var.N = i4;
        s51Var.e0 = 1;
        s51Var.Q = obj;
        s51Var.R = wn2Var.g;
        s51Var.S = (Supplier) hy4Var.c(s51.f0);
        ba5 ba5Var2 = this.a;
        ba5Var2.getClass();
        ((HashMap) (ls1Var2.K ? ba5Var2.y : ba5Var2.x)).put(ms1Var, ls1Var2);
        ls1Var2.a(nq6Var, executor);
        synchronized (ls1Var2) {
            ls1Var2.R = s51Var;
            int iH = s51Var.h(1);
            if (iH == 2 || iH == 3) {
                ao2Var = ls1Var2.D;
            } else {
                ao2Var = ls1Var2.J ? ls1Var2.F : ls1Var2.E;
            }
            ao2Var.execute(s51Var);
        }
        if (i) {
            c("Started new load", j, ms1Var);
        }
        return new n21(this, nq6Var, ls1Var2);
    }
}
