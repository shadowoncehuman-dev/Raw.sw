package defpackage;

import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class a07 implements Runnable {
    public final ky A;
    public final String B;
    public final AtomicInteger x;
    public final ax y;
    public final xb5 z;

    public a07(ax axVar, xb5 xb5Var, ky kyVar, String str) {
        axVar.getClass();
        xb5Var.getClass();
        kyVar.getClass();
        str.getClass();
        this.x = new AtomicInteger(0);
        this.y = axVar;
        this.z = xb5Var;
        this.A = kyVar;
        this.B = str;
        xb5Var.c(kyVar, str);
    }

    public final void a() {
        if (this.x.compareAndSet(0, 2)) {
            e();
        }
    }

    public abstract void b(Object obj);

    public Map c(Object obj) {
        return null;
    }

    public abstract Object d();

    public void e() {
        xb5 xb5Var = this.z;
        ky kyVar = this.A;
        String str = this.B;
        xb5Var.f(kyVar, str);
        xb5Var.d(kyVar, str);
        this.y.a();
    }

    public void f(Exception exc) {
        xb5 xb5Var = this.z;
        ky kyVar = this.A;
        String str = this.B;
        xb5Var.f(kyVar, str);
        xb5Var.e(kyVar, str, exc, null);
        this.y.c(exc);
    }

    public void g(Object obj) {
        xb5 xb5Var = this.z;
        ky kyVar = this.A;
        String str = this.B;
        xb5Var.g(kyVar, str, xb5Var.f(kyVar, str) ? c(obj) : null);
        this.y.e(1, obj);
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicInteger atomicInteger = this.x;
        if (atomicInteger.compareAndSet(0, 1)) {
            try {
                Object objD = d();
                atomicInteger.set(3);
                try {
                    g(objD);
                } finally {
                    b(objD);
                }
            } catch (Exception e) {
                atomicInteger.set(4);
                f(e);
            }
        }
    }
}
