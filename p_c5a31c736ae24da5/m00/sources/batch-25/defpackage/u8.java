package defpackage;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class u8 {
    public final so4 a;
    public final SocketFactory b;
    public final SSLSocketFactory c;
    public final HostnameVerifier d;
    public final he0 e;
    public final so4 f;
    public final Proxy g;
    public final ProxySelector h;
    public final jv2 i;
    public final List j;
    public final List k;

    public u8(String str, int i, so4 so4Var, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, he0 he0Var, so4 so4Var2, Proxy proxy, List list, List list2, ProxySelector proxySelector) {
        str.getClass();
        so4Var.getClass();
        socketFactory.getClass();
        so4Var2.getClass();
        list.getClass();
        list2.getClass();
        proxySelector.getClass();
        this.a = so4Var;
        this.b = socketFactory;
        this.c = sSLSocketFactory;
        this.d = hostnameVerifier;
        this.e = he0Var;
        this.f = so4Var2;
        this.g = proxy;
        this.h = proxySelector;
        iv2 iv2Var = new iv2(0);
        String str2 = sSLSocketFactory != null ? "https" : "http";
        if (str2.equalsIgnoreCase("http")) {
            iv2Var.d = "http";
        } else {
            if (!str2.equalsIgnoreCase("https")) {
                p70.s("unexpected scheme: ".concat(str2));
                throw null;
            }
            iv2Var.d = "https";
        }
        String strH = zj4.H(wo4.y(str, 0, 0, 7));
        if (strH == null) {
            p70.s("unexpected host: ".concat(str));
            throw null;
        }
        iv2Var.g = strH;
        if (1 > i || i >= 65536) {
            p70.q(pa3.g(i, "unexpected port: "));
            throw null;
        }
        iv2Var.b = i;
        this.i = iv2Var.b();
        this.j = rq7.w(list);
        this.k = rq7.w(list2);
    }

    public final boolean a(u8 u8Var) {
        u8Var.getClass();
        return t73.d(this.a, u8Var.a) && t73.d(this.f, u8Var.f) && t73.d(this.j, u8Var.j) && t73.d(this.k, u8Var.k) && t73.d(this.h, u8Var.h) && t73.d(this.g, u8Var.g) && t73.d(this.c, u8Var.c) && t73.d(this.d, u8Var.d) && t73.d(this.e, u8Var.e) && this.i.e == u8Var.i.e;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof u8)) {
            return false;
        }
        u8 u8Var = (u8) obj;
        return t73.d(this.i, u8Var.i) && a(u8Var);
    }

    public final int hashCode() {
        return Objects.hashCode(this.e) + ((Objects.hashCode(this.d) + ((Objects.hashCode(this.c) + ((Objects.hashCode(this.g) + ((this.h.hashCode() + d37.g(d37.g((this.f.hashCode() + ((this.a.hashCode() + dr0.c(527, 31, this.i.i)) * 31)) * 31, 31, this.j), 31, this.k)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Address{");
        jv2 jv2Var = this.i;
        sb.append(jv2Var.d);
        sb.append(':');
        sb.append(jv2Var.e);
        sb.append(", ");
        Proxy proxy = this.g;
        if (proxy != null) {
            str = "proxy=" + proxy;
        } else {
            str = "proxySelector=" + this.h;
        }
        return d37.k(sb, str, '}');
    }
}
