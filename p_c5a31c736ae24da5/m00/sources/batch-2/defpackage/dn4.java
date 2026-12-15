package defpackage;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.Date;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class dn4 extends vu1 {
    public static final WeakHashMap c = new WeakHashMap();
    public static final jf4 d = new jf4(6);
    public final bn4 b;

    public dn4() {
        bn4 bn4Var = new bn4();
        bn4Var.a = null;
        bn4Var.b = null;
        bn4Var.c = null;
        bn4Var.d = null;
        bn4Var.e = null;
        bn4Var.f = null;
        bn4Var.g = null;
        bn4Var.h = null;
        bn4Var.i = null;
        bn4Var.j = null;
        bn4Var.k = null;
        bn4Var.l = null;
        bn4Var.m = null;
        bn4Var.n = null;
        bn4Var.o = null;
        bn4Var.p = null;
        bn4Var.q = null;
        this.b = bn4Var;
    }

    public final void a(qv5 qv5Var) {
        r(qv5Var);
    }

    public final void b(qv5 qv5Var, IOException iOException) {
        this.b.q = iOException;
        r(qv5Var);
    }

    public final void c(qv5 qv5Var) {
        this.b.a = new Date();
    }

    public final void d(qv5 qv5Var) {
        r(qv5Var);
    }

    public final void e(ya0 ya0Var, InetSocketAddress inetSocketAddress, Proxy proxy) {
        inetSocketAddress.getClass();
        this.b.e = new Date();
    }

    public final void f(ya0 ya0Var, InetSocketAddress inetSocketAddress, Proxy proxy) {
        inetSocketAddress.getClass();
        this.b.d = new Date();
    }

    public final void g(ya0 ya0Var, String str, List list) {
        this.b.c = new Date();
    }

    public final void h(ya0 ya0Var, String str) {
        this.b.b = new Date();
    }

    public final void i(ya0 ya0Var, long j) {
        this.b.k = new Date();
        this.b.o = Long.valueOf(j);
    }

    public final void j(ya0 ya0Var) {
        this.b.j = new Date();
    }

    public final void k(ya0 ya0Var, sa6 sa6Var) {
        sa6Var.getClass();
        this.b.i = new Date();
    }

    public final void l(ya0 ya0Var) {
        this.b.h = new Date();
    }

    public final void m(ya0 ya0Var, long j) {
        this.b.n = new Date();
        this.b.p = Long.valueOf(j);
    }

    public final void n(ya0 ya0Var, m46 m46Var) {
        this.b.m = new Date();
    }

    public final void o(ya0 ya0Var) {
        this.b.l = new Date();
    }

    public final void p(ya0 ya0Var) {
        this.b.g = new Date();
    }

    public final void q(ya0 ya0Var) {
        this.b.f = new Date();
    }

    public final void r(qv5 qv5Var) {
        WeakHashMap weakHashMap = c;
        synchronized (weakHashMap) {
            weakHashMap.put(qv5Var, this.b.a());
        }
    }
}
