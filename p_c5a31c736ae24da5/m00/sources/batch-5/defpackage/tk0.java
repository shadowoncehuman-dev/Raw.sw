package defpackage;

import java.nio.charset.Charset;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tk0 {
    public final sk0 a;
    public int b;
    public int c;
    public int d = 0;

    public tk0(sk0 sk0Var) {
        Charset charset = a73.a;
        this.a = sk0Var;
        sk0Var.b = this;
    }

    public final int a() {
        int i = this.d;
        if (i != 0) {
            this.b = i;
            this.d = 0;
        } else {
            this.b = this.a.u();
        }
        int i2 = this.b;
        if (i2 == 0 || i2 == this.c) {
            return Integer.MAX_VALUE;
        }
        return i2 >>> 3;
    }

    public final void b(Object obj, ud6 ud6Var, r02 r02Var) {
        int i = this.c;
        this.c = ((this.b >>> 3) << 3) | 4;
        try {
            ud6Var.f(obj, this, r02Var);
            if (this.b != this.c) {
                throw new k83("Failed to parse the message.");
            }
            this.c = i;
        } catch (Throwable th) {
            this.c = i;
            throw th;
        }
    }

    public final void c(Object obj, ud6 ud6Var, r02 r02Var) throws k83 {
        sk0 sk0Var = this.a;
        int iV = sk0Var.v();
        if (sk0Var.a >= 100) {
            throw new k83("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iE = sk0Var.e(iV);
        sk0Var.a++;
        ud6Var.f(obj, this, r02Var);
        sk0Var.a(0);
        sk0Var.a--;
        sk0Var.d(iE);
    }

    public final void d(y63 y63Var) throws k83 {
        int iU;
        int i = this.b & 7;
        sk0 sk0Var = this.a;
        if (i == 0) {
            do {
                ((sg5) y63Var).add(Boolean.valueOf(sk0Var.f()));
                if (sk0Var.c()) {
                    return;
                } else {
                    iU = sk0Var.u();
                }
            } while (iU == this.b);
            this.d = iU;
            return;
        }
        if (i != 2) {
            throw k83.b();
        }
        int iB = sk0Var.b() + sk0Var.v();
        do {
            ((sg5) y63Var).add(Boolean.valueOf(sk0Var.f()));
        } while (sk0Var.b() < iB);
        v(iB);
    }

    public final u80 e() throws a {
        w(2);
        return this.a.g();
    }

    public final void f(y63 y63Var) throws a {
        int iU;
        if ((this.b & 7) != 2) {
            throw k83.b();
        }
        do {
            ((sg5) y63Var).add(e());
            sk0 sk0Var = this.a;
            if (sk0Var.c()) {
                return;
            } else {
                iU = sk0Var.u();
            }
        } while (iU == this.b);
        this.d = iU;
    }

    public final void g(y63 y63Var) throws k83 {
        int iU;
        int i = this.b & 7;
        sk0 sk0Var = this.a;
        if (i == 1) {
            do {
                ((sg5) y63Var).add(Double.valueOf(sk0Var.h()));
                if (sk0Var.c()) {
                    return;
                } else {
                    iU = sk0Var.u();
                }
            } while (iU == this.b);
            this.d = iU;
            return;
        }
        if (i != 2) {
            throw k83.b();
        }
        int iV = sk0Var.v();
        if ((iV & 7) != 0) {
            throw new k83("Failed to parse the message.");
        }
        int iB = sk0Var.b() + iV;
        do {
            ((sg5) y63Var).add(Double.valueOf(sk0Var.h()));
        } while (sk0Var.b() < iB);
    }

    public final void h(y63 y63Var) throws k83 {
        int iU;
        int i = this.b & 7;
        sk0 sk0Var = this.a;
        if (i == 0) {
            do {
                ((sg5) y63Var).add(Integer.valueOf(sk0Var.i()));
                if (sk0Var.c()) {
                    return;
                } else {
                    iU = sk0Var.u();
                }
            } while (iU == this.b);
            this.d = iU;
            return;
        }
        if (i != 2) {
            throw k83.b();
        }
        int iB = sk0Var.b() + sk0Var.v();
        do {
            ((sg5) y63Var).add(Integer.valueOf(sk0Var.i()));
        } while (sk0Var.b() < iB);
        v(iB);
    }

    public final Object i(b58 b58Var, Class cls, r02 r02Var) throws k83 {
        int iOrdinal = b58Var.ordinal();
        sk0 sk0Var = this.a;
        switch (iOrdinal) {
            case 0:
                w(1);
                return Double.valueOf(sk0Var.h());
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                w(5);
                return Float.valueOf(sk0Var.l());
            case 2:
                w(0);
                return Long.valueOf(sk0Var.n());
            case 3:
                w(0);
                return Long.valueOf(sk0Var.w());
            case 4:
                w(0);
                return Integer.valueOf(sk0Var.m());
            case 5:
                w(1);
                return Long.valueOf(sk0Var.k());
            case 6:
                w(5);
                return Integer.valueOf(sk0Var.j());
            case 7:
                w(0);
                return Boolean.valueOf(sk0Var.f());
            case 8:
                w(2);
                return sk0Var.t();
            case 9:
            default:
                p70.s("unsupported field type.");
                return null;
            case 10:
                w(2);
                ud6 ud6VarA = rg5.c.a(cls);
                yl2 yl2VarA = ud6VarA.a();
                c(yl2VarA, ud6VarA, r02Var);
                ud6VarA.c(yl2VarA);
                return yl2VarA;
            case 11:
                return e();
            case 12:
                w(0);
                return Integer.valueOf(sk0Var.v());
            case 13:
                w(0);
                return Integer.valueOf(sk0Var.i());
            case 14:
                w(5);
                return Integer.valueOf(sk0Var.o());
            case 15:
                w(1);
                return Long.valueOf(sk0Var.p());
            case 16:
                w(0);
                return Integer.valueOf(sk0Var.q());
            case 17:
                w(0);
                return Long.valueOf(sk0Var.r());
        }
    }

    public final void j(y63 y63Var) throws k83 {
        int iU;
        int i = this.b & 7;
        sk0 sk0Var = this.a;
        if (i == 2) {
            int iV = sk0Var.v();
            if ((iV & 3) != 0) {
                throw new k83("Failed to parse the message.");
            }
            int iB = sk0Var.b() + iV;
            do {
                ((sg5) y63Var).add(Integer.valueOf(sk0Var.j()));
            } while (sk0Var.b() < iB);
            return;
        }
        if (i != 5) {
            throw k83.b();
        }
        do {
            ((sg5) y63Var).add(Integer.valueOf(sk0Var.j()));
            if (sk0Var.c()) {
                return;
            } else {
                iU = sk0Var.u();
            }
        } while (iU == this.b);
        this.d = iU;
    }

    public final void k(y63 y63Var) throws k83 {
        int iU;
        int i = this.b & 7;
        sk0 sk0Var = this.a;
        if (i == 1) {
            do {
                ((sg5) y63Var).add(Long.valueOf(sk0Var.k()));
                if (sk0Var.c()) {
                    return;
                } else {
                    iU = sk0Var.u();
                }
            } while (iU == this.b);
            this.d = iU;
            return;
        }
        if (i != 2) {
            throw k83.b();
        }
        int iV = sk0Var.v();
        if ((iV & 7) != 0) {
            throw new k83("Failed to parse the message.");
        }
        int iB = sk0Var.b() + iV;
        do {
            ((sg5) y63Var).add(Long.valueOf(sk0Var.k()));
        } while (sk0Var.b() < iB);
    }

    public final void l(y63 y63Var) throws k83 {
        int iU;
        int i = this.b & 7;
        sk0 sk0Var = this.a;
        if (i == 2) {
            int iV = sk0Var.v();
            if ((iV & 3) != 0) {
                throw new k83("Failed to parse the message.");
            }
            int iB = sk0Var.b() + iV;
            do {
                ((sg5) y63Var).add(Float.valueOf(sk0Var.l()));
            } while (sk0Var.b() < iB);
            return;
        }
        if (i != 5) {
            throw k83.b();
        }
        do {
            ((sg5) y63Var).add(Float.valueOf(sk0Var.l()));
            if (sk0Var.c()) {
                return;
            } else {
                iU = sk0Var.u();
            }
        } while (iU == this.b);
        this.d = iU;
    }

    public final void m(y63 y63Var) throws k83 {
        int iU;
        int i = this.b & 7;
        sk0 sk0Var = this.a;
        if (i == 0) {
            do {
                ((sg5) y63Var).add(Integer.valueOf(sk0Var.m()));
                if (sk0Var.c()) {
                    return;
                } else {
                    iU = sk0Var.u();
                }
            } while (iU == this.b);
            this.d = iU;
            return;
        }
        if (i != 2) {
            throw k83.b();
        }
        int iB = sk0Var.b() + sk0Var.v();
        do {
            ((sg5) y63Var).add(Integer.valueOf(sk0Var.m()));
        } while (sk0Var.b() < iB);
        v(iB);
    }

    public final void n(y63 y63Var) throws k83 {
        int iU;
        int i = this.b & 7;
        sk0 sk0Var = this.a;
        if (i == 0) {
            do {
                ((sg5) y63Var).add(Long.valueOf(sk0Var.n()));
                if (sk0Var.c()) {
                    return;
                } else {
                    iU = sk0Var.u();
                }
            } while (iU == this.b);
            this.d = iU;
            return;
        }
        if (i != 2) {
            throw k83.b();
        }
        int iB = sk0Var.b() + sk0Var.v();
        do {
            ((sg5) y63Var).add(Long.valueOf(sk0Var.n()));
        } while (sk0Var.b() < iB);
        v(iB);
    }

    public final void o(y63 y63Var) throws k83 {
        int iU;
        int i = this.b & 7;
        sk0 sk0Var = this.a;
        if (i == 2) {
            int iV = sk0Var.v();
            if ((iV & 3) != 0) {
                throw new k83("Failed to parse the message.");
            }
            int iB = sk0Var.b() + iV;
            do {
                ((sg5) y63Var).add(Integer.valueOf(sk0Var.o()));
            } while (sk0Var.b() < iB);
            return;
        }
        if (i != 5) {
            throw k83.b();
        }
        do {
            ((sg5) y63Var).add(Integer.valueOf(sk0Var.o()));
            if (sk0Var.c()) {
                return;
            } else {
                iU = sk0Var.u();
            }
        } while (iU == this.b);
        this.d = iU;
    }

    public final void p(y63 y63Var) throws k83 {
        int iU;
        int i = this.b & 7;
        sk0 sk0Var = this.a;
        if (i == 1) {
            do {
                ((sg5) y63Var).add(Long.valueOf(sk0Var.p()));
                if (sk0Var.c()) {
                    return;
                } else {
                    iU = sk0Var.u();
                }
            } while (iU == this.b);
            this.d = iU;
            return;
        }
        if (i != 2) {
            throw k83.b();
        }
        int iV = sk0Var.v();
        if ((iV & 7) != 0) {
            throw new k83("Failed to parse the message.");
        }
        int iB = sk0Var.b() + iV;
        do {
            ((sg5) y63Var).add(Long.valueOf(sk0Var.p()));
        } while (sk0Var.b() < iB);
    }

    public final void q(y63 y63Var) throws k83 {
        int iU;
        int i = this.b & 7;
        sk0 sk0Var = this.a;
        if (i == 0) {
            do {
                ((sg5) y63Var).add(Integer.valueOf(sk0Var.q()));
                if (sk0Var.c()) {
                    return;
                } else {
                    iU = sk0Var.u();
                }
            } while (iU == this.b);
            this.d = iU;
            return;
        }
        if (i != 2) {
            throw k83.b();
        }
        int iB = sk0Var.b() + sk0Var.v();
        do {
            ((sg5) y63Var).add(Integer.valueOf(sk0Var.q()));
        } while (sk0Var.b() < iB);
        v(iB);
    }

    public final void r(y63 y63Var) throws k83 {
        int iU;
        int i = this.b & 7;
        sk0 sk0Var = this.a;
        if (i == 0) {
            do {
                ((sg5) y63Var).add(Long.valueOf(sk0Var.r()));
                if (sk0Var.c()) {
                    return;
                } else {
                    iU = sk0Var.u();
                }
            } while (iU == this.b);
            this.d = iU;
            return;
        }
        if (i != 2) {
            throw k83.b();
        }
        int iB = sk0Var.b() + sk0Var.v();
        do {
            ((sg5) y63Var).add(Long.valueOf(sk0Var.r()));
        } while (sk0Var.b() < iB);
        v(iB);
    }

    public final void s(y63 y63Var, boolean z) throws a {
        String strS;
        int iU;
        if ((this.b & 7) != 2) {
            throw k83.b();
        }
        do {
            sk0 sk0Var = this.a;
            if (z) {
                w(2);
                strS = sk0Var.t();
            } else {
                w(2);
                strS = sk0Var.s();
            }
            ((sg5) y63Var).add(strS);
            if (sk0Var.c()) {
                return;
            } else {
                iU = sk0Var.u();
            }
        } while (iU == this.b);
        this.d = iU;
    }

    public final void t(y63 y63Var) throws k83 {
        int iU;
        int i = this.b & 7;
        sk0 sk0Var = this.a;
        if (i == 0) {
            do {
                ((sg5) y63Var).add(Integer.valueOf(sk0Var.v()));
                if (sk0Var.c()) {
                    return;
                } else {
                    iU = sk0Var.u();
                }
            } while (iU == this.b);
            this.d = iU;
            return;
        }
        if (i != 2) {
            throw k83.b();
        }
        int iB = sk0Var.b() + sk0Var.v();
        do {
            ((sg5) y63Var).add(Integer.valueOf(sk0Var.v()));
        } while (sk0Var.b() < iB);
        v(iB);
    }

    public final void u(y63 y63Var) throws k83 {
        int iU;
        int i = this.b & 7;
        sk0 sk0Var = this.a;
        if (i == 0) {
            do {
                ((sg5) y63Var).add(Long.valueOf(sk0Var.w()));
                if (sk0Var.c()) {
                    return;
                } else {
                    iU = sk0Var.u();
                }
            } while (iU == this.b);
            this.d = iU;
            return;
        }
        if (i != 2) {
            throw k83.b();
        }
        int iB = sk0Var.b() + sk0Var.v();
        do {
            ((sg5) y63Var).add(Long.valueOf(sk0Var.w()));
        } while (sk0Var.b() < iB);
        v(iB);
    }

    public final void v(int i) throws k83 {
        if (this.a.b() != i) {
            throw k83.e();
        }
    }

    public final void w(int i) throws a {
        if ((this.b & 7) != i) {
            throw k83.b();
        }
    }

    public final boolean x() {
        int i;
        sk0 sk0Var = this.a;
        if (sk0Var.c() || (i = this.b) == this.c) {
            return false;
        }
        return sk0Var.x(i);
    }
}
