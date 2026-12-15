package defpackage;

import android.os.Looper;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class gi4 {
    public static final Object k = new Object();
    public final Object a = new Object();
    public final jc6 b = new jc6();
    public int c = 0;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final c7 j;

    public gi4() {
        Object obj = k;
        this.f = obj;
        this.j = new c7(19, this);
        this.e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        xj.E().l.getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        a66.m(dr0.j("Cannot invoke ", str, " on a background thread"));
    }

    public final void b(wt3 wt3Var) {
        if (wt3Var.y) {
            if (!wt3Var.d()) {
                wt3Var.a(false);
                return;
            }
            int i = wt3Var.z;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            wt3Var.z = i2;
            wt3Var.x.T(this.e);
        }
    }

    public final void c(wt3 wt3Var) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (wt3Var != null) {
                b(wt3Var);
                wt3Var = null;
            } else {
                jc6 jc6Var = this.b;
                jc6Var.getClass();
                hc6 hc6Var = new hc6(jc6Var);
                jc6Var.z.put(hc6Var, Boolean.FALSE);
                while (hc6Var.hasNext()) {
                    b((wt3) ((Map.Entry) hc6Var.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public final void d(gr3 gr3Var, jv4 jv4Var) {
        Object obj;
        a("observe");
        if (gr3Var.j().d == vq3.x) {
            return;
        }
        vt3 vt3Var = new vt3(this, gr3Var, jv4Var);
        jc6 jc6Var = this.b;
        gc6 gc6VarA = jc6Var.a(jv4Var);
        if (gc6VarA != null) {
            obj = gc6VarA.y;
        } else {
            gc6 gc6Var = new gc6(jv4Var, vt3Var);
            jc6Var.A++;
            gc6 gc6Var2 = jc6Var.y;
            if (gc6Var2 == null) {
                jc6Var.x = gc6Var;
                jc6Var.y = gc6Var;
            } else {
                gc6Var2.z = gc6Var;
                gc6Var.A = gc6Var2;
                jc6Var.y = gc6Var;
            }
            obj = null;
        }
        wt3 wt3Var = (wt3) obj;
        if (wt3Var != null && !wt3Var.c(gr3Var)) {
            p70.s("Cannot add the same observer with different lifecycles");
        } else {
            if (wt3Var != null) {
                return;
            }
            gr3Var.j().a(vt3Var);
        }
    }

    public final void g(Object obj) {
        boolean z;
        synchronized (this.a) {
            z = this.f == k;
            this.f = obj;
        }
        if (z) {
            xj xjVarE = xj.E();
            c7 c7Var = this.j;
            nb1 nb1Var = xjVarE.l;
            if (nb1Var.n == null) {
                synchronized (nb1Var.l) {
                    try {
                        if (nb1Var.n == null) {
                            nb1Var.n = nb1.E(Looper.getMainLooper());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            nb1Var.n.post(c7Var);
        }
    }

    public void h(jv4 jv4Var) {
        a("removeObserver");
        wt3 wt3Var = (wt3) this.b.b(jv4Var);
        if (wt3Var == null) {
            return;
        }
        wt3Var.b();
        wt3Var.a(false);
    }

    public void i(Object obj) {
        a("setValue");
        this.g++;
        this.e = obj;
        c(null);
    }

    public void e() {
    }

    public void f() {
    }
}
