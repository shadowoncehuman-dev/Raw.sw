package defpackage;

import java.net.ProtocolException;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class bw5 {
    public static final List w = hl0.S(vg5.z);
    public final t73 a;
    public final Random b;
    public final long c;
    public r18 d;
    public final long e;
    public final String f;
    public qv5 g;
    public zv5 h;
    public v18 i;
    public w18 j;
    public final d87 k;
    public String l;
    public tv5 m;
    public final ArrayDeque n;
    public final ArrayDeque o;
    public long p;
    public boolean q;
    public int r;
    public String s;
    public boolean t;
    public int u;
    public boolean v;

    public bw5(e87 e87Var, sa6 sa6Var, t73 t73Var, Random random, long j, long j2) {
        e87Var.getClass();
        this.a = t73Var;
        this.b = random;
        this.c = j;
        this.d = null;
        this.e = j2;
        this.k = e87Var.e();
        this.n = new ArrayDeque();
        this.o = new ArrayDeque();
        this.r = -1;
        String str = (String) sa6Var.z;
        if (!"GET".equals(str)) {
            p70.q(dr0.i("Request must be GET: ", str));
            throw null;
        }
        x80 x80Var = x80.A;
        byte[] bArr = new byte[16];
        random.nextBytes(bArr);
        this.f = pr2.r(bArr).a();
    }

    public final void a(m46 m46Var, ew1 ew1Var) throws ProtocolException {
        fr2 fr2Var = m46Var.C;
        int i = m46Var.A;
        if (i != 101) {
            StringBuilder sb = new StringBuilder("Expected HTTP 101 response but was '");
            sb.append(i);
            sb.append(' ');
            throw new ProtocolException(d37.k(sb, m46Var.z, '\''));
        }
        String strA = fr2Var.a("Connection");
        if (strA == null) {
            strA = null;
        }
        if (!"Upgrade".equalsIgnoreCase(strA)) {
            throw new ProtocolException(d37.i('\'', "Expected 'Connection' header value 'Upgrade' but was '", strA));
        }
        String strA2 = fr2Var.a("Upgrade");
        if (strA2 == null) {
            strA2 = null;
        }
        if (!"websocket".equalsIgnoreCase(strA2)) {
            throw new ProtocolException(d37.i('\'', "Expected 'Upgrade' header value 'websocket' but was '", strA2));
        }
        String strA3 = fr2Var.a("Sec-WebSocket-Accept");
        String str = strA3 != null ? strA3 : null;
        x80 x80Var = x80.A;
        String strA4 = pr2.j(this.f + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").b("SHA-1").a();
        if (t73.d(strA4, str)) {
            if (ew1Var == null) {
                throw new ProtocolException("Web Socket exchange missing: bad interceptor?");
            }
            return;
        }
        throw new ProtocolException("Expected 'Sec-WebSocket-Accept' header value '" + strA4 + "' but was '" + str + '\'');
    }

    public final void b(int i, String str) {
        String str2;
        synchronized (this) {
            x80 x80VarJ = null;
            try {
                if (i < 1000 || i >= 5000) {
                    str2 = "Code must be in range [1000,5000): " + i;
                } else if ((1004 > i || i >= 1007) && (1015 > i || i >= 3000)) {
                    str2 = null;
                } else {
                    str2 = "Code " + i + " is reserved and may not be used.";
                }
                if (str2 != null) {
                    throw new IllegalArgumentException(str2.toString());
                }
                if (str != null) {
                    x80 x80Var = x80.A;
                    x80VarJ = pr2.j(str);
                    if (x80VarJ.x.length > 123) {
                        throw new IllegalArgumentException("reason.size() > 123: ".concat(str).toString());
                    }
                }
                if (!this.t && !this.q) {
                    this.q = true;
                    this.o.add(new xv5(x80VarJ, i));
                    f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(Exception exc, m46 m46Var) {
        synchronized (this) {
            if (this.t) {
                return;
            }
            this.t = true;
            tv5 tv5Var = this.m;
            this.m = null;
            v18 v18Var = this.i;
            this.i = null;
            w18 w18Var = this.j;
            this.j = null;
            this.k.f();
            try {
                this.a.A(this, exc);
            } finally {
                if (tv5Var != null) {
                    rq7.c(tv5Var);
                }
                if (v18Var != null) {
                    rq7.c(v18Var);
                }
                if (w18Var != null) {
                    rq7.c(w18Var);
                }
            }
        }
    }

    public final void d(String str, tv5 tv5Var) {
        r18 r18Var = this.d;
        r18Var.getClass();
        synchronized (this) {
            try {
                this.l = str;
                this.m = tv5Var;
                this.j = new w18(tv5Var.y, this.b, r18Var.a, r18Var.c, this.e);
                this.h = new zv5(this);
                long j = this.c;
                if (j != 0) {
                    long nanos = TimeUnit.MILLISECONDS.toNanos(j);
                    this.k.c(new aw5(str.concat(" ping"), this, nanos), nanos);
                }
                if (!this.o.isEmpty()) {
                    f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.i = new v18(tv5Var.x, this, r18Var.a, r18Var.e);
    }

    public final void e() throws ProtocolException {
        while (this.r == -1) {
            v18 v18Var = this.i;
            v18Var.getClass();
            v18Var.i();
            if (v18Var.F) {
                v18Var.e();
            } else {
                v50 v50Var = v18Var.I;
                int i = v18Var.C;
                if (i != 1 && i != 2) {
                    byte[] bArr = rq7.a;
                    String hexString = Integer.toHexString(i);
                    hexString.getClass();
                    throw new ProtocolException("Unknown opcode: ".concat(hexString));
                }
                while (true) {
                    if (!v18Var.B) {
                        long j = v18Var.D;
                        if (j > 0) {
                            v18Var.x.C0(v50Var, j);
                        }
                        if (v18Var.E) {
                            if (v18Var.G) {
                                oc4 oc4Var = v18Var.J;
                                if (oc4Var == null) {
                                    oc4Var = new oc4(1, v18Var.A);
                                    v18Var.J = oc4Var;
                                }
                                Inflater inflater = (Inflater) oc4Var.A;
                                v50 v50Var2 = oc4Var.z;
                                if (v50Var2.y != 0) {
                                    p70.s("Failed requirement.");
                                    return;
                                }
                                if (oc4Var.y) {
                                    inflater.reset();
                                }
                                v50Var2.D(v50Var);
                                v50Var2.I0(65535);
                                long bytesRead = inflater.getBytesRead() + v50Var2.y;
                                do {
                                    ((r43) oc4Var.B).e(v50Var, Long.MAX_VALUE);
                                } while (inflater.getBytesRead() < bytesRead);
                            }
                            bw5 bw5Var = v18Var.y;
                            if (i != 1) {
                                x80 x80VarT = v50Var.t(v50Var.y);
                                bw5Var.getClass();
                                x80VarT.getClass();
                                bw5Var.a.B(bw5Var, x80VarT);
                                break;
                            }
                            String strU0 = v50Var.u0();
                            bw5Var.getClass();
                            bw5Var.a.C(bw5Var, strU0);
                            break;
                        }
                        while (!v18Var.B) {
                            v18Var.i();
                            if (!v18Var.F) {
                                break;
                            } else {
                                v18Var.e();
                            }
                        }
                        if (v18Var.C != 0) {
                            int i2 = v18Var.C;
                            byte[] bArr2 = rq7.a;
                            String hexString2 = Integer.toHexString(i2);
                            hexString2.getClass();
                            throw new ProtocolException("Expected continuation opcode. Got: ".concat(hexString2));
                        }
                    } else {
                        c82.l("closed");
                        return;
                    }
                }
            }
        }
    }

    public final void f() {
        byte[] bArr = rq7.a;
        zv5 zv5Var = this.h;
        if (zv5Var != null) {
            this.k.c(zv5Var, 0L);
        }
    }

    public final synchronized boolean g(x80 x80Var, int i) {
        if (!this.t && !this.q) {
            if (this.p + ((long) x80Var.c()) > 16777216) {
                b(1001, null);
                return false;
            }
            this.p += (long) x80Var.c();
            this.o.add(new yv5(x80Var, i));
            f();
            return true;
        }
        return false;
    }

    public final boolean h(String str) {
        str.getClass();
        x80 x80Var = x80.A;
        return g(pr2.j(str), 1);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0090 */
    /* JADX WARN: Code duplicated, block: B:28:0x0070 */
    /* JADX WARN: Code duplicated, block: B:31:0x007f */
    /* JADX WARN: Code duplicated, block: B:33:0x0083 */
    /* JADX WARN: Code duplicated, block: B:41:0x00a2 */
    /* JADX WARN: Code duplicated, block: B:43:0x00a6 */
    /* JADX WARN: Code duplicated, block: B:46:0x00b5 */
    /* JADX WARN: Code duplicated, block: B:47:0x00b7 */
    /* JADX WARN: Code duplicated, block: B:49:0x00bb */
    /* JADX WARN: Code duplicated, block: B:62:0x00e5 */
    /* JADX WARN: Code duplicated, block: B:64:0x00f5 */
    /* JADX WARN: Code duplicated, block: B:65:0x00f6 */
    /* JADX WARN: Code duplicated, block: B:69:0x010a */
    /* JADX WARN: Code duplicated, block: B:75:0x011c */
    /* JADX WARN: Code duplicated, block: B:77:0x0126 */
    /* JADX WARN: Code duplicated, block: B:79:0x012b */
    /* JADX WARN: Code duplicated, block: B:81:0x0130 */
    /* JADX WARN: Code duplicated, block: B:86:0x0138 */
    /* JADX WARN: Instruction removed from duplicated block: B:62:0x00e5, please report this as an issue */
    public final boolean i() {
        Object objPoll;
        v18 v18Var;
        w18 w18Var;
        int i;
        tv5 tv5Var;
        int i2;
        x80 x80Var;
        x80 x80VarT;
        v50 v50Var;
        yv5 yv5Var;
        synchronized (this) {
            try {
                if (this.t) {
                    return false;
                }
                w18 w18Var2 = this.j;
                Object objPoll2 = this.n.poll();
                String str = null;
                try {
                    if (objPoll2 == null) {
                        objPoll = this.o.poll();
                        if (objPoll instanceof xv5) {
                            i = this.r;
                            str = this.s;
                            if (i != -1) {
                                tv5Var = this.m;
                                this.m = null;
                                v18Var = this.i;
                                this.i = null;
                                w18Var = this.j;
                                this.j = null;
                                this.k.f();
                            } else {
                                this.k.c(new zv5(this, this.l + " cancel"), 60000000000L);
                                tv5Var = null;
                                v18Var = null;
                                w18Var = null;
                            }
                        } else if (objPoll == null) {
                            return false;
                        }
                        try {
                            if (objPoll2 != null) {
                                w18Var2.getClass();
                                w18Var2.e((x80) objPoll2, 10);
                            } else if (objPoll instanceof yv5) {
                                yv5Var = (yv5) objPoll;
                                w18Var2.getClass();
                                w18Var2.i(yv5Var.b, yv5Var.a);
                                synchronized (this) {
                                    this.p -= (long) yv5Var.b.c();
                                }
                            } else {
                                if (objPoll instanceof xv5) {
                                    throw new AssertionError();
                                }
                                xv5 xv5Var = (xv5) objPoll;
                                w18Var2.getClass();
                                i2 = xv5Var.a;
                                x80Var = xv5Var.b;
                                x80VarT = x80.A;
                                if (i2 == 0 || x80Var != null) {
                                    if (i2 != 0) {
                                        if (i2 >= 1000 || i2 >= 5000) {
                                            str = "Code must be in range [1000,5000): " + i2;
                                        } else if ((1004 <= i2 && i2 < 1007) || (1015 <= i2 && i2 < 3000)) {
                                            str = "Code " + i2 + " is reserved and may not be used.";
                                        }
                                        if (str != null) {
                                            throw new IllegalArgumentException(str.toString());
                                        }
                                    }
                                    v50Var = new v50();
                                    v50Var.J0(i2);
                                    if (x80Var != null) {
                                        v50Var.E0(x80Var);
                                    }
                                    x80VarT = v50Var.t(v50Var.y);
                                }
                                try {
                                    w18Var2.e(x80VarT, 8);
                                    w18Var2.E = true;
                                    if (tv5Var != null) {
                                        t73 t73Var = this.a;
                                        str.getClass();
                                        t73Var.y(this, i, str);
                                    }
                                } catch (Throwable th) {
                                    w18Var2.E = true;
                                    throw th;
                                }
                            }
                            if (tv5Var != null) {
                                rq7.c(tv5Var);
                            }
                            if (v18Var != null) {
                                rq7.c(v18Var);
                            }
                            if (w18Var != null) {
                                rq7.c(w18Var);
                            }
                            return true;
                        } catch (Throwable th2) {
                            if (tv5Var != null) {
                                rq7.c(tv5Var);
                            }
                            if (v18Var != null) {
                                rq7.c(v18Var);
                            }
                            if (w18Var != null) {
                                rq7.c(w18Var);
                            }
                            throw th2;
                        }
                    }
                    objPoll = null;
                    if (objPoll2 != null) {
                        w18Var2.getClass();
                        w18Var2.e((x80) objPoll2, 10);
                    } else if (objPoll instanceof yv5) {
                        yv5Var = (yv5) objPoll;
                        w18Var2.getClass();
                        w18Var2.i(yv5Var.b, yv5Var.a);
                        synchronized (this) {
                            this.p -= (long) yv5Var.b.c();
                        }
                    } else {
                        if (objPoll instanceof xv5) {
                            throw new AssertionError();
                        }
                        xv5 xv5Var2 = (xv5) objPoll;
                        w18Var2.getClass();
                        i2 = xv5Var2.a;
                        x80Var = xv5Var2.b;
                        x80VarT = x80.A;
                        if (i2 == 0) {
                            if (i2 != 0) {
                                if (i2 >= 1000) {
                                    str = "Code must be in range [1000,5000): " + i2;
                                } else {
                                    str = "Code must be in range [1000,5000): " + i2;
                                }
                                if (str != null) {
                                    throw new IllegalArgumentException(str.toString());
                                }
                            }
                            v50Var = new v50();
                            v50Var.J0(i2);
                            if (x80Var != null) {
                                v50Var.E0(x80Var);
                            }
                            x80VarT = v50Var.t(v50Var.y);
                        } else {
                            if (i2 != 0) {
                                if (i2 >= 1000) {
                                    str = "Code must be in range [1000,5000): " + i2;
                                } else {
                                    str = "Code must be in range [1000,5000): " + i2;
                                }
                                if (str != null) {
                                    throw new IllegalArgumentException(str.toString());
                                }
                            }
                            v50Var = new v50();
                            v50Var.J0(i2);
                            if (x80Var != null) {
                                v50Var.E0(x80Var);
                            }
                            x80VarT = v50Var.t(v50Var.y);
                        }
                        try {
                            w18Var2.e(x80VarT, 8);
                            w18Var2.E = true;
                            if (tv5Var != null) {
                                t73 t73Var2 = this.a;
                                str.getClass();
                                t73Var2.y(this, i, str);
                            }
                        } catch (Throwable th3) {
                            w18Var2.E = true;
                            throw th3;
                        }
                    }
                    if (tv5Var != null) {
                        rq7.c(tv5Var);
                    }
                    if (v18Var != null) {
                        rq7.c(v18Var);
                    }
                    if (w18Var != null) {
                        rq7.c(w18Var);
                    }
                    return true;
                } catch (Throwable th4) {
                    if (tv5Var != null) {
                        rq7.c(tv5Var);
                    }
                    if (v18Var != null) {
                        rq7.c(v18Var);
                    }
                    if (w18Var != null) {
                        rq7.c(w18Var);
                    }
                    throw th4;
                }
                v18Var = null;
                w18Var = null;
                i = -1;
                tv5Var = null;
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }
}
