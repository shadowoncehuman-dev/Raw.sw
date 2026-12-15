package defpackage;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class xv4 {
    public int A;
    public long B;
    public rr5 C;
    public c71 a = new c71();
    public pm4 b = new pm4(7);
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public uu1 e = new of7(6);
    public boolean f = true;
    public so4 g;
    public boolean h;
    public boolean i;
    public du0 j;
    public x90 k;
    public so4 l;
    public Proxy m;
    public ProxySelector n;
    public so4 o;
    public SocketFactory p;
    public SSLSocketFactory q;
    public X509TrustManager r;
    public List s;
    public List t;
    public uv4 u;
    public he0 v;
    public ak4 w;
    public int x;
    public int y;
    public int z;

    public xv4() {
        so4 so4Var = so4.z;
        this.g = so4Var;
        this.h = true;
        this.i = true;
        this.j = du0.e;
        this.l = so4.B;
        this.o = so4Var;
        SocketFactory socketFactory = SocketFactory.getDefault();
        socketFactory.getClass();
        this.p = socketFactory;
        this.s = yv4.b0;
        this.t = yv4.a0;
        this.u = uv4.a;
        this.v = he0.c;
        this.y = 10000;
        this.z = 10000;
        this.A = 10000;
        this.B = 1024L;
    }

    public final void a(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        this.y = rq7.b(j, timeUnit);
    }

    public final void b(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        this.z = rq7.b(j, timeUnit);
    }

    public final void c(SocketFactory socketFactory) {
        socketFactory.getClass();
        if (socketFactory instanceof SSLSocketFactory) {
            p70.s("socketFactory instanceof SSLSocketFactory");
            return;
        }
        if (!socketFactory.equals(this.p)) {
            this.C = null;
        }
        this.p = socketFactory;
    }
}
