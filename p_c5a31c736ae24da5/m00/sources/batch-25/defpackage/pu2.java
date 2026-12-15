package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class pu2 implements fw1 {
    public static final List g = rq7.k("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");
    public static final List h = rq7.k("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");
    public final uv5 a;
    public final vv5 b;
    public final ou2 c;
    public volatile vu2 d;
    public final vg5 e;
    public volatile boolean f;

    public pu2(yv4 yv4Var, uv5 uv5Var, vv5 vv5Var, ou2 ou2Var) {
        yv4Var.getClass();
        ou2Var.getClass();
        this.a = uv5Var;
        this.b = vv5Var;
        this.c = ou2Var;
        List list = yv4Var.Q;
        vg5 vg5Var = vg5.H2_PRIOR_KNOWLEDGE;
        this.e = list.contains(vg5Var) ? vg5Var : vg5.HTTP_2;
    }

    public final at6 a(m46 m46Var) {
        vu2 vu2Var = this.d;
        vu2Var.getClass();
        return vu2Var.i;
    }

    public final void b() {
        vu2 vu2Var = this.d;
        vu2Var.getClass();
        vu2Var.f().close();
    }

    public final long c(m46 m46Var) {
        if (ev2.a(m46Var)) {
            return rq7.j(m46Var);
        }
        return 0L;
    }

    public final void cancel() {
        this.f = true;
        vu2 vu2Var = this.d;
        if (vu2Var != null) {
            vu2Var.e(9);
        }
    }

    public final void d(sa6 sa6Var) {
        int i;
        vu2 vu2Var;
        boolean z;
        sa6Var.getClass();
        if (this.d != null) {
            return;
        }
        boolean z2 = ((k26) sa6Var.B) != null;
        fr2 fr2Var = (fr2) sa6Var.A;
        ArrayList arrayList = new ArrayList(fr2Var.size() + 4);
        arrayList.add(new cr2((String) sa6Var.z, cr2.f));
        x80 x80Var = cr2.g;
        jv2 jv2Var = (jv2) sa6Var.y;
        jv2Var.getClass();
        String strB = jv2Var.b();
        String strD = jv2Var.d();
        if (strD != null) {
            strB = strB + '?' + strD;
        }
        arrayList.add(new cr2(strB, x80Var));
        String strA = fr2Var.a("Host");
        if (strA != null) {
            arrayList.add(new cr2(strA, cr2.i));
        }
        arrayList.add(new cr2(jv2Var.a, cr2.h));
        int size = fr2Var.size();
        for (int i2 = 0; i2 < size; i2++) {
            String strB2 = fr2Var.b(i2);
            Locale locale = Locale.US;
            locale.getClass();
            String lowerCase = strB2.toLowerCase(locale);
            lowerCase.getClass();
            if (!g.contains(lowerCase) || (lowerCase.equals("te") && t73.d(fr2Var.f(i2), "trailers"))) {
                arrayList.add(new cr2(lowerCase, fr2Var.f(i2)));
            }
        }
        ou2 ou2Var = this.c;
        ou2Var.getClass();
        boolean z3 = !z2;
        synchronized (ou2Var.T) {
            synchronized (ou2Var) {
                try {
                    if (ou2Var.B > 1073741823) {
                        ou2Var.q(8);
                    }
                    if (ou2Var.C) {
                        throw new yp0();
                    }
                    i = ou2Var.B;
                    ou2Var.B = i + 2;
                    vu2Var = new vu2(i, ou2Var, z3, false, null);
                    z = !z2 || ou2Var.Q >= ou2Var.R || vu2Var.e >= vu2Var.f;
                    if (vu2Var.h()) {
                        ou2Var.y.put(Integer.valueOf(i), vu2Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            ou2Var.T.w(z3, i, arrayList);
        }
        if (z) {
            ou2Var.T.flush();
        }
        this.d = vu2Var;
        boolean z4 = this.f;
        vu2 vu2Var2 = this.d;
        if (z4) {
            vu2Var2.getClass();
            vu2Var2.e(9);
            c82.l("Canceled");
            return;
        }
        vu2Var2.getClass();
        uu2 uu2Var = vu2Var2.k;
        long j = this.b.g;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        uu2Var.g(j, timeUnit);
        vu2 vu2Var3 = this.d;
        vu2Var3.getClass();
        vu2Var3.l.g(this.b.h, timeUnit);
    }

    public final k46 e(boolean z) throws ProtocolException {
        fr2 fr2Var;
        vu2 vu2Var = this.d;
        if (vu2Var == null) {
            c82.l("stream wasn't created");
            return null;
        }
        synchronized (vu2Var) {
            vu2Var.k.i();
            while (vu2Var.g.isEmpty() && vu2Var.m == 0) {
                try {
                    try {
                        vu2Var.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                } catch (Throwable th) {
                    vu2Var.k.l();
                    throw th;
                }
            }
            vu2Var.k.l();
            if (vu2Var.g.isEmpty()) {
                IOException iOException = vu2Var.n;
                if (iOException != null) {
                    throw iOException;
                }
                int i = vu2Var.m;
                if (i != 0) {
                    throw new v07(i);
                }
                throw null;
            }
            Object objRemoveFirst = vu2Var.g.removeFirst();
            objRemoveFirst.getClass();
            fr2Var = (fr2) objRemoveFirst;
        }
        vg5 vg5Var = this.e;
        vg5Var.getClass();
        ArrayList arrayList = new ArrayList(20);
        int size = fr2Var.size();
        qi2 qi2VarY = null;
        for (int i2 = 0; i2 < size; i2++) {
            String strB = fr2Var.b(i2);
            String strF = fr2Var.f(i2);
            if (t73.d(strB, ":status")) {
                qi2VarY = oc8.y("HTTP/1.1 " + strF);
            } else if (!h.contains(strB)) {
                strB.getClass();
                strF.getClass();
                arrayList.add(strB);
                arrayList.add(m17.O0(strF).toString());
            }
        }
        if (qi2VarY == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        k46 k46Var = new k46();
        k46Var.b = vg5Var;
        k46Var.c = qi2VarY.y;
        k46Var.d = (String) qi2VarY.A;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        rr5 rr5Var = new rr5(18);
        ml0.m0((ArrayList) rr5Var.y, strArr);
        k46Var.f = rr5Var;
        if (z && k46Var.c == 100) {
            return null;
        }
        return k46Var;
    }

    public final uv5 f() {
        return this.a;
    }

    public final void g() {
        this.c.flush();
    }

    public final yq6 h(sa6 sa6Var, long j) {
        sa6Var.getClass();
        vu2 vu2Var = this.d;
        vu2Var.getClass();
        return vu2Var.f();
    }
}
