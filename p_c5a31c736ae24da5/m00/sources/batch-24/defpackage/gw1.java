package defpackage;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class gw1 {
    public final qp1 a;
    public final u8 b;
    public final qv5 c;
    public final vu1 d;
    public sw e;
    public iv2 f;
    public int g;
    public int h;
    public int i;
    public i76 j;

    public gw1(qp1 qp1Var, u8 u8Var, qv5 qv5Var, vu1 vu1Var) {
        qp1Var.getClass();
        vu1Var.getClass();
        this.a = qp1Var;
        this.b = u8Var;
        this.c = qv5Var;
        this.d = vu1Var;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x0271 */
    /* JADX WARN: Code duplicated, block: B:123:0x028c */
    /* JADX WARN: Code duplicated, block: B:125:0x0298 */
    /* JADX WARN: Code duplicated, block: B:126:0x02a6 */
    /* JADX WARN: Code duplicated, block: B:128:0x02ac */
    /* JADX WARN: Code duplicated, block: B:137:0x02f1 */
    /* JADX WARN: Code duplicated, block: B:138:0x030a */
    /* JADX WARN: Code duplicated, block: B:180:0x02dd */
    /* JADX WARN: Code duplicated, block: B:188:0x030b */
    /* JADX WARN: Code duplicated, block: B:193:0x0376 */
    /* JADX WARN: Code duplicated, block: B:194:0x0249 */
    /* JADX WARN: Code duplicated, block: B:199:0x0370 */
    /* JADX WARN: Code duplicated, block: B:200:0x036c */
    /* JADX WARN: Code duplicated, block: B:35:0x0074 */
    /* JADX WARN: Code duplicated, block: B:36:0x0081 */
    /* JADX WARN: Code duplicated, block: B:38:0x0085 */
    /* JADX WARN: Code duplicated, block: B:40:0x008a */
    /* JADX WARN: Code duplicated, block: B:51:0x00b9 */
    /* JADX WARN: Code duplicated, block: B:54:0x00d0 */
    /* JADX WARN: Code duplicated, block: B:57:0x00e1 */
    /* JADX WARN: Code duplicated, block: B:59:0x00f3 */
    /* JADX WARN: Code duplicated, block: B:73:0x0151 */
    public final uv5 a(int i, int i2, int i3, boolean z, boolean z2) throws SocketException, UnknownHostException {
        i76 i76Var;
        sw swVar;
        iv2 iv2Var;
        ArrayList arrayList;
        sw swVar2;
        u8 u8Var;
        Proxy proxy;
        String hostAddress;
        int port;
        List listS;
        boolean zContains;
        uv5 uv5Var;
        rr5 rr5Var;
        Socket socketK;
        while (!this.c.M) {
            uv5 uv5Var2 = this.c.G;
            if (uv5Var2 != null) {
                synchronized (uv5Var2) {
                    try {
                        if (uv5Var2.j) {
                            socketK = this.c.k();
                        } else {
                            jv2 jv2Var = uv5Var2.b.a.i;
                            jv2Var.getClass();
                            jv2 jv2Var2 = this.b.i;
                            if (jv2Var.e == jv2Var2.e && t73.d(jv2Var.d, jv2Var2.d)) {
                                socketK = null;
                            } else {
                                socketK = this.c.k();
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (this.c.G == null) {
                    if (socketK != null) {
                        rq7.d(socketK);
                    }
                    this.d.getClass();
                    this.g = 0;
                    this.h = 0;
                    this.i = 0;
                    if (this.a.a(this.b, this.c, null, false)) {
                        uv5Var2 = this.c.G;
                        uv5Var2.getClass();
                        this.d.getClass();
                    } else {
                        i76Var = this.j;
                        try {
                            if (i76Var != null) {
                                this.j = null;
                            } else {
                                swVar = this.e;
                                if (swVar == null && swVar.t()) {
                                    sw swVar3 = this.e;
                                    swVar3.getClass();
                                    if (!swVar3.t()) {
                                        of7.c();
                                        return null;
                                    }
                                    ArrayList arrayList2 = (ArrayList) swVar3.z;
                                    int i4 = swVar3.y;
                                    swVar3.y = i4 + 1;
                                    i76Var = (i76) arrayList2.get(i4);
                                } else {
                                    iv2Var = this.f;
                                    if (iv2Var == null) {
                                        u8 u8Var2 = this.b;
                                        qv5 qv5Var = this.c;
                                        iv2Var = new iv2(u8Var2, qv5Var.x.Z, qv5Var, this.d);
                                        this.f = iv2Var;
                                    }
                                    if (iv2Var.e()) {
                                        of7.c();
                                        return null;
                                    }
                                    arrayList = new ArrayList();
                                    while (iv2Var.b < ((List) iv2Var.h).size()) {
                                        u8Var = (u8) iv2Var.d;
                                        if (iv2Var.b < ((List) iv2Var.h).size()) {
                                            throw new SocketException("No route to " + u8Var.i.d + "; exhausted proxy configurations: " + ((List) iv2Var.h));
                                        }
                                        List list = (List) iv2Var.h;
                                        int i5 = iv2Var.b;
                                        iv2Var.b = i5 + 1;
                                        proxy = (Proxy) list.get(i5);
                                        ya0 ya0Var = (ya0) iv2Var.f;
                                        vu1 vu1Var = (vu1) iv2Var.g;
                                        ArrayList arrayList3 = new ArrayList();
                                        iv2Var.i = arrayList3;
                                        if (proxy.type() != Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
                                            jv2 jv2Var3 = u8Var.i;
                                            hostAddress = jv2Var3.d;
                                            port = jv2Var3.e;
                                        } else {
                                            SocketAddress socketAddressAddress = proxy.address();
                                            if (!(socketAddressAddress instanceof InetSocketAddress)) {
                                                jf4.o(socketAddressAddress.getClass(), "Proxy.address() is not an InetSocketAddress: ");
                                                return null;
                                            }
                                            InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                                            InetAddress address = inetSocketAddress.getAddress();
                                            if (address == null) {
                                                hostAddress = inetSocketAddress.getHostName();
                                                hostAddress.getClass();
                                            } else {
                                                hostAddress = address.getHostAddress();
                                                hostAddress.getClass();
                                            }
                                            port = inetSocketAddress.getPort();
                                        }
                                        if (1 <= port || port >= 65536) {
                                            throw new SocketException("No route to " + hostAddress + ':' + port + "; port is out of range");
                                        }
                                        if (proxy.type() == Proxy.Type.SOCKS) {
                                            arrayList3.add(InetSocketAddress.createUnresolved(hostAddress, port));
                                        } else {
                                            byte[] bArr = rq7.a;
                                            hostAddress.getClass();
                                            if (rq7.f.b(hostAddress)) {
                                                listS = hl0.S(InetAddress.getByName(hostAddress));
                                            } else {
                                                vu1Var.h(ya0Var, hostAddress);
                                                u8Var.a.getClass();
                                                try {
                                                    InetAddress[] allByName = InetAddress.getAllByName(hostAddress);
                                                    allByName.getClass();
                                                    List listX0 = zk.x0(allByName);
                                                    if (listX0.isEmpty()) {
                                                        throw new UnknownHostException(u8Var.a + " returned no addresses for " + hostAddress);
                                                    }
                                                    vu1Var.g(ya0Var, hostAddress, listX0);
                                                    listS = listX0;
                                                } catch (NullPointerException e) {
                                                    UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of ".concat(hostAddress));
                                                    unknownHostException.initCause(e);
                                                    throw unknownHostException;
                                                }
                                            }
                                            Iterator it = listS.iterator();
                                            while (it.hasNext()) {
                                                arrayList3.add(new InetSocketAddress((InetAddress) it.next(), port));
                                            }
                                        }
                                        Iterator it2 = ((List) iv2Var.i).iterator();
                                        while (it2.hasNext()) {
                                            i76 i76Var2 = new i76((u8) iv2Var.d, proxy, (InetSocketAddress) it2.next());
                                            rr5 rr5Var2 = (rr5) iv2Var.e;
                                            synchronized (rr5Var2) {
                                                zContains = ((LinkedHashSet) rr5Var2.y).contains(i76Var2);
                                            }
                                            if (zContains) {
                                                ((ArrayList) iv2Var.c).add(i76Var2);
                                            } else {
                                                arrayList.add(i76Var2);
                                            }
                                        }
                                        if (!arrayList.isEmpty()) {
                                            break;
                                        }
                                    }
                                    if (arrayList.isEmpty()) {
                                        ml0.n0(arrayList, (ArrayList) iv2Var.c);
                                        ((ArrayList) iv2Var.c).clear();
                                    }
                                    swVar2 = new sw(arrayList);
                                    this.e = swVar2;
                                    if (!this.c.M) {
                                        c82.l("Canceled");
                                        return null;
                                    }
                                    if (this.a.a(this.b, this.c, arrayList, false)) {
                                        uv5Var2 = this.c.G;
                                        uv5Var2.getClass();
                                        this.d.getClass();
                                    } else {
                                        if (swVar2.t()) {
                                            of7.c();
                                            return null;
                                        }
                                        int i6 = swVar2.y;
                                        swVar2.y = i6 + 1;
                                        i76Var = (i76) arrayList.get(i6);
                                        uv5Var = new uv5(this.a, i76Var);
                                        this.c.O = uv5Var;
                                        try {
                                            uv5Var.c(i, i2, i3, z, this.c, this.d);
                                            this.c.O = null;
                                            rr5Var = this.c.x.Z;
                                            synchronized (rr5Var) {
                                                ((LinkedHashSet) rr5Var.y).remove(i76Var);
                                            }
                                            if (this.a.a(this.b, this.c, arrayList, true)) {
                                                uv5 uv5Var3 = this.c.G;
                                                uv5Var3.getClass();
                                                this.j = i76Var;
                                                Socket socket = uv5Var.d;
                                                socket.getClass();
                                                rq7.d(socket);
                                                this.d.getClass();
                                                uv5Var2 = uv5Var3;
                                            } else {
                                                synchronized (uv5Var) {
                                                    qp1 qp1Var = this.a;
                                                    qp1Var.getClass();
                                                    byte[] bArr2 = rq7.a;
                                                    ((ConcurrentLinkedQueue) qp1Var.e).add(uv5Var);
                                                    ((d87) qp1Var.c).c((dj1) qp1Var.d, 0L);
                                                    this.c.b(uv5Var);
                                                }
                                                this.d.getClass();
                                                uv5Var2 = uv5Var;
                                            }
                                        } catch (Throwable th2) {
                                            this.c.O = null;
                                            throw th2;
                                        }
                                    }
                                }
                            }
                            uv5Var.c(i, i2, i3, z, this.c, this.d);
                            this.c.O = null;
                            rr5Var = this.c.x.Z;
                            synchronized (rr5Var) {
                                ((LinkedHashSet) rr5Var.y).remove(i76Var);
                                if (this.a.a(this.b, this.c, arrayList, true)) {
                                    uv5 uv5Var4 = this.c.G;
                                    uv5Var4.getClass();
                                    this.j = i76Var;
                                    Socket socket2 = uv5Var.d;
                                    socket2.getClass();
                                    rq7.d(socket2);
                                    this.d.getClass();
                                    uv5Var2 = uv5Var4;
                                } else {
                                    synchronized (uv5Var) {
                                        qp1 qp1Var2 = this.a;
                                        qp1Var2.getClass();
                                        byte[] bArr3 = rq7.a;
                                        ((ConcurrentLinkedQueue) qp1Var2.e).add(uv5Var);
                                        ((d87) qp1Var2.c).c((dj1) qp1Var2.d, 0L);
                                        this.c.b(uv5Var);
                                        this.d.getClass();
                                        uv5Var2 = uv5Var;
                                    }
                                }
                            }
                        } catch (Throwable th3) {
                            this.c.O = null;
                            throw th3;
                        }
                        arrayList = null;
                        uv5Var = new uv5(this.a, i76Var);
                        this.c.O = uv5Var;
                    }
                } else if (socketK != null) {
                    a66.m("Check failed.");
                    return null;
                }
            } else {
                this.g = 0;
                this.h = 0;
                this.i = 0;
                if (this.a.a(this.b, this.c, null, false)) {
                    uv5Var2 = this.c.G;
                    uv5Var2.getClass();
                    this.d.getClass();
                } else {
                    i76Var = this.j;
                    try {
                        if (i76Var != null) {
                            this.j = null;
                        } else {
                            swVar = this.e;
                            if (swVar == null) {
                            }
                            iv2Var = this.f;
                            if (iv2Var == null) {
                                u8 u8Var3 = this.b;
                                qv5 qv5Var2 = this.c;
                                iv2Var = new iv2(u8Var3, qv5Var2.x.Z, qv5Var2, this.d);
                                this.f = iv2Var;
                            }
                            if (iv2Var.e()) {
                                of7.c();
                                return null;
                            }
                            arrayList = new ArrayList();
                            while (iv2Var.b < ((List) iv2Var.h).size()) {
                                u8Var = (u8) iv2Var.d;
                                if (iv2Var.b < ((List) iv2Var.h).size()) {
                                    throw new SocketException("No route to " + u8Var.i.d + "; exhausted proxy configurations: " + ((List) iv2Var.h));
                                }
                                List list2 = (List) iv2Var.h;
                                int i7 = iv2Var.b;
                                iv2Var.b = i7 + 1;
                                proxy = (Proxy) list2.get(i7);
                                ya0 ya0Var2 = (ya0) iv2Var.f;
                                vu1 vu1Var2 = (vu1) iv2Var.g;
                                ArrayList arrayList4 = new ArrayList();
                                iv2Var.i = arrayList4;
                                if (proxy.type() != Proxy.Type.DIRECT) {
                                    jv2 jv2Var4 = u8Var.i;
                                    hostAddress = jv2Var4.d;
                                    port = jv2Var4.e;
                                } else {
                                    jv2 jv2Var5 = u8Var.i;
                                    hostAddress = jv2Var5.d;
                                    port = jv2Var5.e;
                                }
                                if (1 <= port) {
                                }
                                throw new SocketException("No route to " + hostAddress + ':' + port + "; port is out of range");
                            }
                            if (arrayList.isEmpty()) {
                                ml0.n0(arrayList, (ArrayList) iv2Var.c);
                                ((ArrayList) iv2Var.c).clear();
                            }
                            swVar2 = new sw(arrayList);
                            this.e = swVar2;
                            if (!this.c.M) {
                                c82.l("Canceled");
                                return null;
                            }
                            if (this.a.a(this.b, this.c, arrayList, false)) {
                                uv5Var2 = this.c.G;
                                uv5Var2.getClass();
                                this.d.getClass();
                            } else {
                                if (swVar2.t()) {
                                    of7.c();
                                    return null;
                                }
                                int i8 = swVar2.y;
                                swVar2.y = i8 + 1;
                                i76Var = (i76) arrayList.get(i8);
                                uv5Var = new uv5(this.a, i76Var);
                                this.c.O = uv5Var;
                                try {
                                    uv5Var.c(i, i2, i3, z, this.c, this.d);
                                    this.c.O = null;
                                    rr5Var = this.c.x.Z;
                                    synchronized (rr5Var) {
                                        ((LinkedHashSet) rr5Var.y).remove(i76Var);
                                        if (this.a.a(this.b, this.c, arrayList, true)) {
                                            uv5 uv5Var5 = this.c.G;
                                            uv5Var5.getClass();
                                            this.j = i76Var;
                                            Socket socket3 = uv5Var.d;
                                            socket3.getClass();
                                            rq7.d(socket3);
                                            this.d.getClass();
                                            uv5Var2 = uv5Var5;
                                        } else {
                                            synchronized (uv5Var) {
                                                qp1 qp1Var3 = this.a;
                                                qp1Var3.getClass();
                                                byte[] bArr4 = rq7.a;
                                                ((ConcurrentLinkedQueue) qp1Var3.e).add(uv5Var);
                                                ((d87) qp1Var3.c).c((dj1) qp1Var3.d, 0L);
                                                this.c.b(uv5Var);
                                                this.d.getClass();
                                                uv5Var2 = uv5Var;
                                            }
                                        }
                                    }
                                } catch (Throwable th4) {
                                    this.c.O = null;
                                    throw th4;
                                }
                            }
                        }
                        uv5Var.c(i, i2, i3, z, this.c, this.d);
                        this.c.O = null;
                        rr5Var = this.c.x.Z;
                        synchronized (rr5Var) {
                            ((LinkedHashSet) rr5Var.y).remove(i76Var);
                            if (this.a.a(this.b, this.c, arrayList, true)) {
                                uv5 uv5Var6 = this.c.G;
                                uv5Var6.getClass();
                                this.j = i76Var;
                                Socket socket4 = uv5Var.d;
                                socket4.getClass();
                                rq7.d(socket4);
                                this.d.getClass();
                                uv5Var2 = uv5Var6;
                            } else {
                                synchronized (uv5Var) {
                                    qp1 qp1Var4 = this.a;
                                    qp1Var4.getClass();
                                    byte[] bArr5 = rq7.a;
                                    ((ConcurrentLinkedQueue) qp1Var4.e).add(uv5Var);
                                    ((d87) qp1Var4.c).c((dj1) qp1Var4.d, 0L);
                                    this.c.b(uv5Var);
                                    this.d.getClass();
                                    uv5Var2 = uv5Var;
                                }
                            }
                        }
                    } catch (Throwable th5) {
                        this.c.O = null;
                        throw th5;
                    }
                    arrayList = null;
                    uv5Var = new uv5(this.a, i76Var);
                    this.c.O = uv5Var;
                }
            }
            if (uv5Var2.i(z2)) {
                return uv5Var2;
            }
            uv5Var2.k();
            if (this.j == null) {
                sw swVar4 = this.e;
                if (swVar4 != null ? swVar4.t() : true) {
                    continue;
                } else {
                    iv2 iv2Var2 = this.f;
                    if (!(iv2Var2 != null ? iv2Var2.e() : true)) {
                        c82.l("exhausted all routes");
                        return null;
                    }
                }
            }
        }
        c82.l("Canceled");
        return null;
    }

    public final void b(IOException iOException) {
        iOException.getClass();
        this.j = null;
        if ((iOException instanceof v07) && ((v07) iOException).x == 8) {
            this.g++;
        } else if (iOException instanceof yp0) {
            this.h++;
        } else {
            this.i++;
        }
    }
}
