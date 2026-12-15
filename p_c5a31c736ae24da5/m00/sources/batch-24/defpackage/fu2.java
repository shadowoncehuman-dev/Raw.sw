package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class fu2 implements fw1 {
    public final /* synthetic */ int a = 1;
    public int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public Object h;

    public fu2(yv4 yv4Var, uv5 uv5Var, mv5 mv5Var, lv5 lv5Var) {
        mv5Var.getClass();
        lv5Var.getClass();
        this.c = yv4Var;
        this.d = uv5Var;
        this.e = mv5Var;
        this.f = lv5Var;
        this.g = new eg0(mv5Var);
    }

    @Override // defpackage.fw1
    public at6 a(m46 m46Var) {
        if (!ev2.a(m46Var)) {
            return i(0L);
        }
        String strA = m46Var.C.a("Transfer-Encoding");
        if (strA == null) {
            strA = null;
        }
        if ("chunked".equalsIgnoreCase(strA)) {
            jv2 jv2Var = (jv2) m46Var.x.y;
            if (this.b == 4) {
                this.b = 5;
                return new cu2(this, jv2Var);
            }
            jf4.d(this.b, "state: ");
            return null;
        }
        long j = rq7.j(m46Var);
        if (j != -1) {
            return i(j);
        }
        if (this.b != 4) {
            jf4.d(this.b, "state: ");
            return null;
        }
        this.b = 5;
        ((uv5) this.d).k();
        return new eu2(this);
    }

    @Override // defpackage.fw1
    public void b() {
        ((p60) this.f).flush();
    }

    @Override // defpackage.fw1
    public long c(m46 m46Var) {
        if (!ev2.a(m46Var)) {
            return 0L;
        }
        String strA = m46Var.C.a("Transfer-Encoding");
        if (strA == null) {
            strA = null;
        }
        if ("chunked".equalsIgnoreCase(strA)) {
            return -1L;
        }
        return rq7.j(m46Var);
    }

    @Override // defpackage.fw1
    public void cancel() {
        Socket socket = ((uv5) this.d).c;
        if (socket != null) {
            rq7.d(socket);
        }
    }

    @Override // defpackage.fw1
    public void d(sa6 sa6Var) {
        sa6Var.getClass();
        Proxy.Type type = ((uv5) this.d).b.b.type();
        type.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append((String) sa6Var.z);
        sb.append(' ');
        jv2 jv2Var = (jv2) sa6Var.y;
        if (jv2Var.j || type != Proxy.Type.HTTP) {
            String strB = jv2Var.b();
            String strD = jv2Var.d();
            if (strD != null) {
                strB = strB + '?' + strD;
            }
            sb.append(strB);
        } else {
            sb.append(jv2Var);
        }
        sb.append(" HTTP/1.1");
        j((fr2) sa6Var.A, sb.toString());
    }

    @Override // defpackage.fw1
    public k46 e(boolean z) throws IOException {
        eg0 eg0Var = (eg0) this.g;
        int i = this.b;
        if (i != 1 && i != 2 && i != 3) {
            jf4.d(this.b, "state: ");
            return null;
        }
        try {
            String strO = ((q60) eg0Var.z).O(eg0Var.y);
            eg0Var.y -= (long) strO.length();
            qi2 qi2VarY = oc8.y(strO);
            int i2 = qi2VarY.y;
            k46 k46Var = new k46();
            k46Var.b = (vg5) qi2VarY.z;
            k46Var.c = i2;
            k46Var.d = (String) qi2VarY.A;
            rr5 rr5Var = new rr5(18);
            while (true) {
                String strO2 = ((q60) eg0Var.z).O(eg0Var.y);
                eg0Var.y -= (long) strO2.length();
                if (strO2.length() == 0) {
                    break;
                }
                rr5Var.H(strO2);
            }
            k46Var.f = rr5Var.K().c();
            if (z && i2 == 100) {
                return null;
            }
            if (i2 == 100) {
                this.b = 3;
                return k46Var;
            }
            if (102 > i2 || i2 >= 200) {
                this.b = 4;
                return k46Var;
            }
            this.b = 3;
            return k46Var;
        } catch (EOFException e) {
            throw new IOException("unexpected end of stream on ".concat(((uv5) this.d).b.a.i.g()), e);
        }
    }

    @Override // defpackage.fw1
    public uv5 f() {
        return (uv5) this.d;
    }

    @Override // defpackage.fw1
    public void g() {
        ((p60) this.f).flush();
    }

    @Override // defpackage.fw1
    public yq6 h(sa6 sa6Var, long j) throws ProtocolException {
        sa6Var.getClass();
        k26 k26Var = (k26) sa6Var.B;
        if (k26Var != null && k26Var.isDuplex()) {
            throw new ProtocolException("Duplex connections are not supported for HTTP/1");
        }
        if ("chunked".equalsIgnoreCase(((fr2) sa6Var.A).a("Transfer-Encoding"))) {
            if (this.b == 1) {
                this.b = 2;
                return new bu2(this);
            }
            jf4.d(this.b, "state: ");
            return null;
        }
        if (j == -1) {
            a66.m("Cannot stream a request body without chunked encoding or a known content length!");
            return null;
        }
        if (this.b == 1) {
            this.b = 2;
            return new uc1(this);
        }
        jf4.d(this.b, "state: ");
        return null;
    }

    public du2 i(long j) {
        if (this.b == 4) {
            this.b = 5;
            return new du2(this, j);
        }
        jf4.d(this.b, "state: ");
        return null;
    }

    public void j(fr2 fr2Var, String str) {
        p60 p60Var = (p60) this.f;
        if (this.b != 0) {
            jf4.d(this.b, "state: ");
            return;
        }
        p60Var.T(str).T("\r\n");
        int size = fr2Var.size();
        for (int i = 0; i < size; i++) {
            p60Var.T(fr2Var.b(i)).T(": ").T(fr2Var.f(i)).T("\r\n");
        }
        p60Var.T("\r\n");
        this.b = 1;
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return ((hn3) this.c) + " version=" + ((td4) this.d);
            default:
                return super.toString();
        }
    }

    public fu2(hn3 hn3Var, td4 td4Var, String[] strArr, String[] strArr2, String[] strArr3, String str, int i) {
        hn3Var.getClass();
        this.c = hn3Var;
        this.d = td4Var;
        this.e = strArr;
        this.f = strArr2;
        this.g = strArr3;
        this.h = str;
        this.b = i;
    }
}
