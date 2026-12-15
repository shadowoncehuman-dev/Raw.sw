package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class uv5 extends iu2 {
    public final i76 b;
    public Socket c;
    public Socket d;
    public sq2 e;
    public vg5 f;
    public ou2 g;
    public mv5 h;
    public lv5 i;
    public boolean j;
    public boolean k;
    public int l;
    public int m;
    public int n;
    public int o;
    public final ArrayList p;
    public long q;

    public uv5(qp1 qp1Var, i76 i76Var) {
        qp1Var.getClass();
        i76Var.getClass();
        this.b = i76Var;
        this.o = 1;
        this.p = new ArrayList();
        this.q = Long.MAX_VALUE;
    }

    public static void d(yv4 yv4Var, i76 i76Var, IOException iOException) {
        yv4Var.getClass();
        i76Var.getClass();
        iOException.getClass();
        if (i76Var.b.type() != Proxy.Type.DIRECT) {
            u8 u8Var = i76Var.a;
            u8Var.h.connectFailed(u8Var.i.i(), i76Var.b.address(), iOException);
        }
        rr5 rr5Var = yv4Var.Z;
        synchronized (rr5Var) {
            ((LinkedHashSet) rr5Var.y).add(i76Var);
        }
    }

    public final synchronized void a(ou2 ou2Var, ql6 ql6Var) {
        ql6Var.getClass();
        this.o = (ql6Var.a & 16) != 0 ? ql6Var.b[4] : Integer.MAX_VALUE;
    }

    public final void b(vu2 vu2Var) {
        vu2Var.c(8, null);
    }

    public final void c(int i, int i2, int i3, boolean z, ya0 ya0Var, vu1 vu1Var) throws Throwable {
        IOException e;
        ya0 ya0Var2;
        vu1 vu1Var2;
        vu1Var.getClass();
        if (this.f != null) {
            a66.m("already connected");
            return;
        }
        List list = this.b.a.k;
        a20 a20Var = new a20(list);
        u8 u8Var = this.b.a;
        if (u8Var.c == null) {
            if (!list.contains(aq0.f)) {
                throw new j76(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String str = this.b.a.i.d;
            j45 j45Var = j45.a;
            if (!j45.a.h(str)) {
                throw new j76(new UnknownServiceException(dr0.j("CLEARTEXT communication to ", str, " not permitted by network security policy")));
            }
        } else if (u8Var.j.contains(vg5.H2_PRIOR_KNOWLEDGE)) {
            throw new j76(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        j76 j76Var = null;
        while (true) {
            try {
                i76 i76Var = this.b;
                try {
                    if (!(i76Var.a.c != null && i76Var.b.type() == Proxy.Type.HTTP)) {
                        ya0Var2 = ya0Var;
                        vu1Var2 = vu1Var;
                        e(i, i2, ya0Var2, vu1Var2);
                        g(a20Var, ya0Var2, vu1Var2);
                        i76 i76Var2 = this.b;
                        vu1Var2.e(ya0Var2, i76Var2.c, i76Var2.b);
                        break;
                        break;
                    }
                    ya0Var2 = ya0Var;
                    vu1Var2 = vu1Var;
                    f(i, i2, i3, ya0Var2, vu1Var2);
                    if (this.c != null) {
                        g(a20Var, ya0Var2, vu1Var2);
                        i76 i76Var3 = this.b;
                        vu1Var2.e(ya0Var2, i76Var3.c, i76Var3.b);
                        break;
                    }
                    break;
                } catch (IOException e2) {
                    e = e2;
                    Socket socket = this.d;
                    if (socket != null) {
                        rq7.d(socket);
                    }
                    Socket socket2 = this.c;
                    if (socket2 != null) {
                        rq7.d(socket2);
                    }
                    this.d = null;
                    this.c = null;
                    this.h = null;
                    this.i = null;
                    this.e = null;
                    this.f = null;
                    this.g = null;
                    this.o = 1;
                    this.b.c.getClass();
                    if (j76Var == null) {
                        j76Var = new j76(e);
                    } else {
                        hl0.d(j76Var.x, e);
                        j76Var.y = e;
                    }
                    if (!z) {
                        throw j76Var;
                    }
                    a20Var.c = true;
                    if (!a20Var.b) {
                        throw j76Var;
                    }
                    if (e instanceof ProtocolException) {
                        throw j76Var;
                    }
                    if (e instanceof InterruptedIOException) {
                        throw j76Var;
                    }
                    if ((e instanceof SSLHandshakeException) && (e.getCause() instanceof CertificateException)) {
                        throw j76Var;
                    }
                    if (e instanceof SSLPeerUnverifiedException) {
                        throw j76Var;
                    }
                    if (!(e instanceof SSLException)) {
                        throw j76Var;
                    }
                }
            } catch (IOException e3) {
                e = e3;
            }
        }
        i76 i76Var4 = this.b;
        if (i76Var4.a.c != null && i76Var4.b.type() == Proxy.Type.HTTP && this.c == null) {
            throw new j76(new ProtocolException("Too many tunnel connections attempted: 21"));
        }
        this.q = System.nanoTime();
    }

    public final void e(int i, int i2, ya0 ya0Var, vu1 vu1Var) throws IOException {
        Socket socketCreateSocket;
        i76 i76Var = this.b;
        Proxy proxy = i76Var.b;
        u8 u8Var = i76Var.a;
        Proxy.Type type = proxy.type();
        int i3 = type == null ? -1 : rv5.a[type.ordinal()];
        int i4 = 1;
        if (i3 == 1 || i3 == 2) {
            socketCreateSocket = u8Var.b.createSocket();
            socketCreateSocket.getClass();
        } else {
            socketCreateSocket = new Socket(proxy);
        }
        this.c = socketCreateSocket;
        vu1Var.f(ya0Var, this.b.c, proxy);
        socketCreateSocket.setSoTimeout(i2);
        try {
            j45 j45Var = j45.a;
            j45.a.e(socketCreateSocket, this.b.c, i);
            try {
                ms6 ms6Var = new ms6(socketCreateSocket);
                InputStream inputStream = socketCreateSocket.getInputStream();
                inputStream.getClass();
                this.h = new mv5(new vm(ms6Var, new vm(inputStream, ms6Var)));
                ms6 ms6Var2 = new ms6(socketCreateSocket);
                OutputStream outputStream = socketCreateSocket.getOutputStream();
                outputStream.getClass();
                this.i = new lv5(new um(ms6Var2, 0, new um(outputStream, i4, ms6Var2)));
            } catch (NullPointerException e) {
                if (t73.d(e.getMessage(), "throw with null exception")) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.b.c);
            connectException.initCause(e2);
            throw connectException;
        }
    }

    public final void f(int i, int i2, int i3, ya0 ya0Var, vu1 vu1Var) throws IOException {
        nc1 nc1Var = new nc1(5);
        i76 i76Var = this.b;
        jv2 jv2Var = i76Var.a.i;
        jv2Var.getClass();
        nc1Var.y = jv2Var;
        nc1Var.m("CONNECT", null);
        u8 u8Var = i76Var.a;
        nc1Var.l("Host", rq7.v(u8Var.i, true));
        nc1Var.l("Proxy-Connection", "Keep-Alive");
        nc1Var.l("User-Agent", "okhttp/4.12.0");
        sa6 sa6VarC = nc1Var.c();
        rr5 rr5Var = new rr5(18);
        un2.h("Proxy-Authenticate");
        un2.i("OkHttp-Preemptive", "Proxy-Authenticate");
        rr5Var.S("Proxy-Authenticate");
        rr5Var.I("Proxy-Authenticate", "OkHttp-Preemptive");
        rr5Var.K();
        u8Var.f.getClass();
        jv2 jv2Var2 = (jv2) sa6VarC.y;
        e(i, i2, ya0Var, vu1Var);
        String str = "CONNECT " + rq7.v(jv2Var2, true) + " HTTP/1.1";
        mv5 mv5Var = this.h;
        mv5Var.getClass();
        lv5 lv5Var = this.i;
        lv5Var.getClass();
        fu2 fu2Var = new fu2(null, this, mv5Var, lv5Var);
        nb7 nb7VarTimeout = mv5Var.x.timeout();
        long j = i2;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        nb7VarTimeout.g(j, timeUnit);
        lv5Var.x.timeout().g(i3, timeUnit);
        fu2Var.j((fr2) sa6VarC.A, str);
        fu2Var.b();
        k46 k46VarE = fu2Var.e(false);
        k46VarE.getClass();
        k46VarE.a = sa6VarC;
        m46 m46VarA = k46VarE.a();
        int i4 = m46VarA.A;
        long j2 = rq7.j(m46VarA);
        if (j2 != -1) {
            du2 du2VarI = fu2Var.i(j2);
            rq7.t(du2VarI, Integer.MAX_VALUE);
            du2VarI.close();
        }
        if (i4 == 200) {
            if (mv5Var.y.F() && lv5Var.y.F()) {
                return;
            }
            c82.l("TLS tunnel buffered too many bytes!");
            return;
        }
        if (i4 != 407) {
            c82.l(pa3.g(i4, "Unexpected response code for CONNECT: "));
        } else {
            u8Var.f.getClass();
            c82.l("Failed to authenticate with proxy");
        }
    }

    public final void g(a20 a20Var, ya0 ya0Var, vu1 vu1Var) throws Throwable {
        Throwable th;
        SSLSocket sSLSocket;
        String strF;
        vg5 vg5VarG = vg5.HTTP_1_1;
        u8 u8Var = this.b.a;
        if (u8Var.c == null) {
            List list = u8Var.j;
            vg5 vg5Var = vg5.H2_PRIOR_KNOWLEDGE;
            boolean zContains = list.contains(vg5Var);
            Socket socket = this.c;
            if (!zContains) {
                this.d = socket;
                this.f = vg5VarG;
                return;
            } else {
                this.d = socket;
                this.f = vg5Var;
                l();
                return;
            }
        }
        vu1Var.q(ya0Var);
        u8 u8Var2 = this.b.a;
        SSLSocketFactory sSLSocketFactory = u8Var2.c;
        try {
            sSLSocketFactory.getClass();
            Socket socket2 = this.c;
            jv2 jv2Var = u8Var2.i;
            int i = 1;
            Socket socketCreateSocket = sSLSocketFactory.createSocket(socket2, jv2Var.d, jv2Var.e, true);
            socketCreateSocket.getClass();
            SSLSocket sSLSocket2 = (SSLSocket) socketCreateSocket;
            try {
                aq0 aq0VarA = a20Var.a(sSLSocket2);
                if (aq0VarA.b) {
                    j45 j45Var = j45.a;
                    j45.a.d(sSLSocket2, u8Var2.i.d, u8Var2.j);
                }
                sSLSocket2.startHandshake();
                SSLSession session = sSLSocket2.getSession();
                session.getClass();
                sq2 sq2VarQ = ml6.q(session);
                HostnameVerifier hostnameVerifier = u8Var2.d;
                hostnameVerifier.getClass();
                boolean zVerify = hostnameVerifier.verify(u8Var2.i.d, session);
                int i2 = 0;
                if (!zVerify) {
                    List listA = sq2VarQ.a();
                    if (listA.isEmpty()) {
                        throw new SSLPeerUnverifiedException("Hostname " + u8Var2.i.d + " not verified (no certificates)");
                    }
                    Object obj = listA.get(0);
                    obj.getClass();
                    X509Certificate x509Certificate = (X509Certificate) obj;
                    StringBuilder sb = new StringBuilder("\n              |Hostname ");
                    sb.append(u8Var2.i.d);
                    sb.append(" not verified:\n              |    certificate: ");
                    he0 he0Var = he0.c;
                    StringBuilder sb2 = new StringBuilder("sha256/");
                    x80 x80Var = x80.A;
                    byte[] encoded = x509Certificate.getPublicKey().getEncoded();
                    encoded.getClass();
                    sb2.append(pr2.r(encoded).b("SHA-256").a());
                    sb.append(sb2.toString());
                    sb.append("\n              |    DN: ");
                    sb.append(x509Certificate.getSubjectDN().getName());
                    sb.append("\n              |    subjectAltNames: ");
                    sb.append(gl0.N0(uv4.a(x509Certificate, 7), uv4.a(x509Certificate, 2)));
                    sb.append("\n              ");
                    throw new SSLPeerUnverifiedException(n17.U(sb.toString()));
                }
                he0 he0Var2 = u8Var2.e;
                he0Var2.getClass();
                this.e = new sq2(sq2VarQ.a, sq2VarQ.b, sq2VarQ.c, new sv5(he0Var2, sq2VarQ, u8Var2, 0));
                u8Var2.i.d.getClass();
                Iterator it = he0Var2.a.iterator();
                if (it.hasNext()) {
                    it.next().getClass();
                    throw new ClassCastException();
                }
                if (aq0VarA.b) {
                    j45 j45Var2 = j45.a;
                    strF = j45.a.f(sSLSocket2);
                } else {
                    strF = null;
                }
                this.d = sSLSocket2;
                ms6 ms6Var = new ms6(sSLSocket2);
                InputStream inputStream = sSLSocket2.getInputStream();
                inputStream.getClass();
                this.h = new mv5(new vm(ms6Var, new vm(inputStream, ms6Var)));
                ms6 ms6Var2 = new ms6(sSLSocket2);
                OutputStream outputStream = sSLSocket2.getOutputStream();
                outputStream.getClass();
                this.i = new lv5(new um(ms6Var2, i2, new um(outputStream, i, ms6Var2)));
                if (strF != null) {
                    vg5VarG = a51.g(strF);
                }
                this.f = vg5VarG;
                j45 j45Var3 = j45.a;
                j45.a.a(sSLSocket2);
                vu1Var.p(ya0Var);
                if (this.f == vg5.HTTP_2) {
                    l();
                }
            } catch (Throwable th2) {
                th = th2;
                sSLSocket = sSLSocket2;
                if (sSLSocket != null) {
                    j45 j45Var4 = j45.a;
                    j45.a.a(sSLSocket);
                }
                if (sSLSocket != null) {
                    rq7.d(sSLSocket);
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            sSLSocket = null;
        }
    }

    public final boolean h(u8 u8Var, List list) {
        sq2 sq2Var;
        jv2 jv2Var = u8Var.i;
        byte[] bArr = rq7.a;
        if (this.p.size() < this.o && !this.j) {
            i76 i76Var = this.b;
            u8 u8Var2 = i76Var.a;
            u8 u8Var3 = i76Var.a;
            if (u8Var2.a(u8Var)) {
                String str = jv2Var.d;
                String str2 = jv2Var.d;
                if (!t73.d(str, u8Var3.i.d)) {
                    if (this.g != null && list != null && !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            i76 i76Var2 = (i76) it.next();
                            Proxy.Type type = i76Var2.b.type();
                            Proxy.Type type2 = Proxy.Type.DIRECT;
                            if (type == type2 && i76Var.b.type() == type2 && t73.d(i76Var.c, i76Var2.c)) {
                                if (u8Var.d != uv4.a) {
                                    break;
                                }
                                byte[] bArr2 = rq7.a;
                                jv2 jv2Var2 = u8Var3.i;
                                if (jv2Var.e != jv2Var2.e) {
                                    break;
                                }
                                if (!t73.d(str2, jv2Var2.d)) {
                                    if (!this.k && (sq2Var = this.e) != null) {
                                        List listA = sq2Var.a();
                                        if (!listA.isEmpty()) {
                                            Object obj = listA.get(0);
                                            obj.getClass();
                                            if (!uv4.c(str2, (X509Certificate) obj)) {
                                                break;
                                            }
                                        } else {
                                            break;
                                        }
                                    } else {
                                        break;
                                        break;
                                    }
                                }
                                try {
                                    he0 he0Var = u8Var.e;
                                    he0Var.getClass();
                                    sq2 sq2Var2 = this.e;
                                    sq2Var2.getClass();
                                    List listA2 = sq2Var2.a();
                                    str2.getClass();
                                    listA2.getClass();
                                    Iterator it2 = he0Var.a.iterator();
                                    if (!it2.hasNext()) {
                                        return true;
                                    }
                                    it2.next().getClass();
                                    throw new ClassCastException();
                                } catch (SSLPeerUnverifiedException unused) {
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean i(boolean z) {
        long j;
        byte[] bArr = rq7.a;
        long jNanoTime = System.nanoTime();
        Socket socket = this.c;
        socket.getClass();
        Socket socket2 = this.d;
        socket2.getClass();
        mv5 mv5Var = this.h;
        mv5Var.getClass();
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        ou2 ou2Var = this.g;
        if (ou2Var != null) {
            synchronized (ou2Var) {
                if (ou2Var.C) {
                    return false;
                }
                return ou2Var.K >= ou2Var.J || jNanoTime < ou2Var.L;
            }
        }
        synchronized (this) {
            j = jNanoTime - this.q;
        }
        if (j < 10000000000L || !z) {
            return true;
        }
        try {
            int soTimeout = socket2.getSoTimeout();
            try {
                socket2.setSoTimeout(1);
                return !mv5Var.F();
            } finally {
                socket2.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    public final fw1 j(yv4 yv4Var, vv5 vv5Var) throws SocketException {
        yv4Var.getClass();
        int i = vv5Var.g;
        Socket socket = this.d;
        socket.getClass();
        mv5 mv5Var = this.h;
        mv5Var.getClass();
        lv5 lv5Var = this.i;
        lv5Var.getClass();
        ou2 ou2Var = this.g;
        if (ou2Var != null) {
            return new pu2(yv4Var, this, vv5Var, ou2Var);
        }
        socket.setSoTimeout(i);
        nb7 nb7VarTimeout = mv5Var.x.timeout();
        long j = i;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        nb7VarTimeout.g(j, timeUnit);
        lv5Var.x.timeout().g(vv5Var.h, timeUnit);
        return new fu2(yv4Var, this, mv5Var, lv5Var);
    }

    public final synchronized void k() {
        this.j = true;
    }

    public final void l() throws SocketException {
        Socket socket = this.d;
        socket.getClass();
        mv5 mv5Var = this.h;
        mv5Var.getClass();
        lv5 lv5Var = this.i;
        lv5Var.getClass();
        socket.setSoTimeout(0);
        e87 e87Var = e87.h;
        sa6 sa6Var = new sa6(e87Var);
        String str = this.b.a.i.d;
        str.getClass();
        sa6Var.z = socket;
        sa6Var.A = rq7.g + ' ' + str;
        sa6Var.B = mv5Var;
        sa6Var.C = lv5Var;
        sa6Var.D = this;
        ou2 ou2Var = new ou2(sa6Var);
        this.g = ou2Var;
        ql6 ql6Var = ou2.W;
        this.o = (ql6Var.a & 16) != 0 ? ql6Var.b[4] : Integer.MAX_VALUE;
        wu2 wu2Var = ou2Var.T;
        synchronized (wu2Var) {
            try {
                if (wu2Var.A) {
                    throw new IOException("closed");
                }
                Logger logger = wu2.C;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(rq7.h(">> CONNECTION " + gu2.a.d(), new Object[0]));
                }
                wu2Var.x.s0(gu2.a);
                wu2Var.x.flush();
            } catch (Throwable th) {
                throw th;
            }
        }
        wu2 wu2Var2 = ou2Var.T;
        ql6 ql6Var2 = ou2Var.M;
        synchronized (wu2Var2) {
            try {
                ql6Var2.getClass();
                if (wu2Var2.A) {
                    throw new IOException("closed");
                }
                wu2Var2.p(0, Integer.bitCount(ql6Var2.a) * 6, 4, 0);
                int i = 0;
                while (true) {
                    int i2 = 3;
                    if (i >= 10) {
                        break;
                    }
                    boolean z = true;
                    if (((1 << i) & ql6Var2.a) == 0) {
                        z = false;
                    }
                    if (z) {
                        if (i != 4) {
                            i2 = i != 7 ? i : 4;
                        }
                        wu2Var2.x.writeShort(i2);
                        wu2Var2.x.writeInt(ql6Var2.b[i]);
                    }
                    i++;
                }
                wu2Var2.x.flush();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        int iA = ou2Var.M.a();
        if (iA != 65535) {
            ou2Var.T.J(0, iA - 65535);
        }
        e87Var.e().c(new dj1(ou2Var.z, ou2Var.U, 3), 0L);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Connection{");
        i76 i76Var = this.b;
        sb.append(i76Var.a.i.d);
        sb.append(':');
        sb.append(i76Var.a.i.e);
        sb.append(", proxy=");
        sb.append(i76Var.b);
        sb.append(" hostAddress=");
        sb.append(i76Var.c);
        sb.append(" cipherSuite=");
        sq2 sq2Var = this.e;
        sb.append(sq2Var != null ? sq2Var.b : "none");
        sb.append(" protocol=");
        sb.append(this.f);
        sb.append('}');
        return sb.toString();
    }
}
