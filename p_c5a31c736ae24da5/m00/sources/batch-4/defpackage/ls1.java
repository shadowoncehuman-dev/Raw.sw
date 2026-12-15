package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ls1 implements p12 {
    public static final uo4 T = new uo4(23);
    public final c95 A;
    public final hs1 C;
    public final ao2 D;
    public final ao2 E;
    public final ao2 F;
    public ms1 H;
    public boolean I;
    public boolean J;
    public boolean K;
    public p36 L;
    public u21 M;
    public boolean N;
    public yn2 O;
    public boolean P;
    public ns1 Q;
    public s51 R;
    public volatile boolean S;
    public final hs1 z;
    public final ks1 x = new ks1(new ArrayList(2));
    public final yz6 y = new yz6();
    public final AtomicInteger G = new AtomicInteger();
    public final uo4 B = T;

    public ls1(ao2 ao2Var, ao2 ao2Var2, ao2 ao2Var3, ao2 ao2Var4, hs1 hs1Var, hs1 hs1Var2, t58 t58Var) {
        this.D = ao2Var;
        this.E = ao2Var2;
        this.F = ao2Var4;
        this.C = hs1Var;
        this.z = hs1Var2;
        this.A = t58Var;
    }

    public final synchronized void a(nq6 nq6Var, Executor executor) {
        try {
            this.y.a();
            this.x.x.add(new js1(nq6Var, executor));
            if (this.N) {
                d(1);
                executor.execute(new is1(this, nq6Var, 1));
            } else if (this.P) {
                d(1);
                executor.execute(new is1(this, nq6Var, 0));
            } else {
                xq7.g("Cannot add callbacks to a cancelled EngineJob", !this.S);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.p12
    public final yz6 b() {
        return this.y;
    }

    public final void c() {
        ns1 ns1Var;
        synchronized (this) {
            try {
                this.y.a();
                xq7.g("Not yet complete!", e());
                int iDecrementAndGet = this.G.decrementAndGet();
                xq7.g("Can't decrement below 0", iDecrementAndGet >= 0);
                if (iDecrementAndGet == 0) {
                    ns1Var = this.Q;
                    f();
                } else {
                    ns1Var = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (ns1Var != null) {
            ns1Var.c();
        }
    }

    public final synchronized void d(int i) {
        ns1 ns1Var;
        xq7.g("Not yet complete!", e());
        if (this.G.getAndAdd(i) == 0 && (ns1Var = this.Q) != null) {
            ns1Var.b();
        }
    }

    public final boolean e() {
        return this.P || this.N || this.S;
    }

    public final synchronized void f() {
        boolean zB;
        if (this.H == null) {
            throw new IllegalArgumentException();
        }
        this.x.x.clear();
        this.H = null;
        this.Q = null;
        this.L = null;
        this.P = false;
        this.S = false;
        this.N = false;
        s51 s51Var = this.R;
        cq cqVar = s51Var.D;
        synchronized (cqVar) {
            cqVar.a = true;
            zB = cqVar.b();
        }
        if (zB) {
            s51Var.k();
        }
        this.R = null;
        this.O = null;
        this.M = null;
        this.A.c(this);
    }

    public final synchronized void g(nq6 nq6Var) {
        try {
            this.y.a();
            this.x.x.remove(new js1(nq6Var, q58.b));
            if (this.x.x.isEmpty()) {
                if (!e()) {
                    this.S = true;
                    s51 s51Var = this.R;
                    s51Var.b0 = true;
                    k21 k21Var = s51Var.Z;
                    if (k21Var != null) {
                        k21Var.cancel();
                    }
                    hs1 hs1Var = this.C;
                    ms1 ms1Var = this.H;
                    synchronized (hs1Var) {
                        ba5 ba5Var = hs1Var.a;
                        ba5Var.getClass();
                        HashMap map = (HashMap) (this.K ? ba5Var.y : ba5Var.x);
                        if (this == map.get(ms1Var)) {
                            map.remove(ms1Var);
                        }
                    }
                }
                if (this.N || this.P) {
                    if (this.G.get() == 0) {
                        f();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
