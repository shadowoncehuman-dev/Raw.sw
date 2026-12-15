package defpackage;

import java.net.ProtocolException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class yv4 implements Cloneable {
    public static final List a0 = rq7.k(vg5.HTTP_2, vg5.HTTP_1_1);
    public static final List b0 = rq7.k(aq0.e, aq0.f);
    public final List A;
    public final uu1 B;
    public final boolean C;
    public final so4 D;
    public final boolean E;
    public final boolean F;
    public final du0 G;
    public final x90 H;
    public final so4 I;
    public final Proxy J;
    public final ProxySelector K;
    public final so4 L;
    public final SocketFactory M;
    public final SSLSocketFactory N;
    public final X509TrustManager O;
    public final List P;
    public final List Q;
    public final uv4 R;
    public final he0 S;
    public final ak4 T;
    public final int U;
    public final int V;
    public final int W;
    public final int X;
    public final long Y;
    public final rr5 Z;
    public final c71 x;
    public final pm4 y;
    public final List z;

    public yv4(xv4 xv4Var) {
        ProxySelector proxySelector;
        this.x = xv4Var.a;
        this.y = xv4Var.b;
        this.z = rq7.w(xv4Var.c);
        this.A = rq7.w(xv4Var.d);
        this.B = xv4Var.e;
        this.C = xv4Var.f;
        this.D = xv4Var.g;
        this.E = xv4Var.h;
        this.F = xv4Var.i;
        this.G = xv4Var.j;
        this.H = xv4Var.k;
        this.I = xv4Var.l;
        Proxy proxy = xv4Var.m;
        this.J = proxy;
        if (proxy != null) {
            proxySelector = tq4.a;
        } else {
            proxySelector = xv4Var.n;
            proxySelector = proxySelector == null ? ProxySelector.getDefault() : proxySelector;
            if (proxySelector == null) {
                proxySelector = tq4.a;
            }
        }
        this.K = proxySelector;
        this.L = xv4Var.o;
        this.M = xv4Var.p;
        List list = xv4Var.s;
        this.P = list;
        this.Q = xv4Var.t;
        this.R = xv4Var.u;
        this.U = xv4Var.x;
        this.V = xv4Var.y;
        this.W = xv4Var.z;
        this.X = xv4Var.A;
        this.Y = xv4Var.B;
        rr5 rr5Var = xv4Var.C;
        this.Z = rr5Var == null ? new rr5(28) : rr5Var;
        if (list != null && list.isEmpty()) {
            this.N = null;
            this.T = null;
            this.O = null;
            this.S = he0.c;
            break;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                this.N = null;
                this.T = null;
                this.O = null;
                this.S = he0.c;
                break;
            }
            if (((aq0) it.next()).a) {
                SSLSocketFactory sSLSocketFactory = xv4Var.q;
                if (sSLSocketFactory == null) {
                    j45 j45Var = j45.a;
                    X509TrustManager x509TrustManagerM = j45.a.m();
                    this.O = x509TrustManagerM;
                    this.N = j45.a.l(x509TrustManagerM);
                    ak4 ak4VarB = j45.a.b(x509TrustManagerM);
                    this.T = ak4VarB;
                    he0 he0Var = xv4Var.v;
                    he0Var.getClass();
                    this.S = t73.d(he0Var.b, ak4VarB) ? he0Var : new he0(he0Var.a, ak4VarB);
                    break;
                }
                this.N = sSLSocketFactory;
                ak4 ak4Var = xv4Var.w;
                ak4Var.getClass();
                this.T = ak4Var;
                X509TrustManager x509TrustManager = xv4Var.r;
                x509TrustManager.getClass();
                this.O = x509TrustManager;
                he0 he0Var2 = xv4Var.v;
                he0Var2.getClass();
                this.S = t73.d(he0Var2.b, ak4Var) ? he0Var2 : new he0(he0Var2.a, ak4Var);
                break;
            }
        }
        X509TrustManager x509TrustManager2 = this.O;
        ak4 ak4Var2 = this.T;
        SSLSocketFactory sSLSocketFactory2 = this.N;
        List list2 = this.A;
        List list3 = this.z;
        list3.getClass();
        if (list3.contains(null)) {
            jf4.i(list3, "Null interceptor: ");
            throw null;
        }
        list2.getClass();
        if (list2.contains(null)) {
            jf4.i(list2, "Null network interceptor: ");
            throw null;
        }
        List list4 = this.P;
        if (list4 == null || !list4.isEmpty()) {
            Iterator it2 = list4.iterator();
            while (it2.hasNext()) {
                if (((aq0) it2.next()).a) {
                    if (sSLSocketFactory2 == null) {
                        a66.m("sslSocketFactory == null");
                        throw null;
                    }
                    if (ak4Var2 == null) {
                        a66.m("certificateChainCleaner == null");
                        throw null;
                    }
                    if (x509TrustManager2 != null) {
                        return;
                    }
                    a66.m("x509TrustManager == null");
                    throw null;
                }
            }
        }
        if (sSLSocketFactory2 != null) {
            a66.m("Check failed.");
            throw null;
        }
        if (ak4Var2 != null) {
            a66.m("Check failed.");
            throw null;
        }
        if (x509TrustManager2 != null) {
            a66.m("Check failed.");
            throw null;
        }
        if (t73.d(this.S, he0.c)) {
            return;
        }
        a66.m("Check failed.");
        throw null;
    }

    public final xv4 a() {
        xv4 xv4Var = new xv4();
        xv4Var.a = this.x;
        xv4Var.b = this.y;
        ml0.n0(xv4Var.c, this.z);
        ml0.n0(xv4Var.d, this.A);
        xv4Var.e = this.B;
        xv4Var.f = this.C;
        xv4Var.g = this.D;
        xv4Var.h = this.E;
        xv4Var.i = this.F;
        xv4Var.j = this.G;
        xv4Var.k = this.H;
        xv4Var.l = this.I;
        xv4Var.m = this.J;
        xv4Var.n = this.K;
        xv4Var.o = this.L;
        xv4Var.p = this.M;
        xv4Var.q = this.N;
        xv4Var.r = this.O;
        xv4Var.s = this.P;
        xv4Var.t = this.Q;
        xv4Var.u = this.R;
        xv4Var.v = this.S;
        xv4Var.w = this.T;
        xv4Var.x = this.U;
        xv4Var.y = this.V;
        xv4Var.z = this.W;
        xv4Var.A = this.X;
        xv4Var.B = this.Y;
        xv4Var.C = this.Z;
        return xv4Var;
    }

    public final bw5 b(sa6 sa6Var, t73 t73Var) {
        bw5 bw5Var = new bw5(e87.h, sa6Var, t73Var, new Random(), 0L, this.Y);
        if (((fr2) sa6Var.A).a("Sec-WebSocket-Extensions") != null) {
            bw5Var.c(new ProtocolException("Request header not permitted: 'Sec-WebSocket-Extensions'"), null);
            return bw5Var;
        }
        xv4 xv4VarA = a();
        byte[] bArr = rq7.a;
        xv4VarA.e = new of7(6);
        List list = bw5.w;
        list.getClass();
        ArrayList arrayList = new ArrayList(list);
        vg5 vg5Var = vg5.H2_PRIOR_KNOWLEDGE;
        if (!arrayList.contains(vg5Var) && !arrayList.contains(vg5.HTTP_1_1)) {
            jf4.o(arrayList, "protocols must contain h2_prior_knowledge or http/1.1: ");
            return null;
        }
        if (arrayList.contains(vg5Var) && arrayList.size() > 1) {
            jf4.o(arrayList, "protocols containing h2_prior_knowledge cannot use other protocols: ");
            return null;
        }
        if (arrayList.contains(vg5.HTTP_1_0)) {
            jf4.o(arrayList, "protocols must not contain http/1.0: ");
            return null;
        }
        if (arrayList.contains(null)) {
            p70.s("protocols must not contain null");
            return null;
        }
        arrayList.remove(vg5.SPDY_3);
        if (!arrayList.equals(xv4VarA.t)) {
            xv4VarA.C = null;
        }
        List listUnmodifiableList = Collections.unmodifiableList(arrayList);
        listUnmodifiableList.getClass();
        xv4VarA.t = listUnmodifiableList;
        yv4 yv4Var = new yv4(xv4VarA);
        nc1 nc1VarS0 = sa6Var.s0();
        nc1VarS0.l("Upgrade", "websocket");
        nc1VarS0.l("Connection", "Upgrade");
        nc1VarS0.l("Sec-WebSocket-Key", bw5Var.f);
        nc1VarS0.l("Sec-WebSocket-Version", "13");
        nc1VarS0.l("Sec-WebSocket-Extensions", "permessage-deflate");
        sa6 sa6VarC = nc1VarS0.c();
        qv5 qv5Var = new qv5(yv4Var, sa6VarC, true);
        bw5Var.g = qv5Var;
        qv5Var.d(new d74(bw5Var, sa6VarC, 27, false));
        return bw5Var;
    }

    public final Object clone() {
        return super.clone();
    }

    public yv4() {
        this(new xv4());
    }
}
