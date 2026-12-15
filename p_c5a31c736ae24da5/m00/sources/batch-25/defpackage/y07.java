package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class y07 extends hm5 implements sd3 {
    public final b40 e;
    public final sc3 f;
    public final r68 g;
    public final sd3[] h;
    public final bd3 i;
    public boolean j;
    public String k;
    public String l;

    public y07(b40 b40Var, sc3 sc3Var, r68 r68Var, sd3[] sd3VarArr) {
        b40Var.getClass();
        this.e = b40Var;
        this.f = sc3Var;
        this.g = r68Var;
        this.h = sd3VarArr;
        this.i = sc3Var.a;
        int iOrdinal = r68Var.ordinal();
        if (sd3VarArr != null) {
            sd3 sd3Var = sd3VarArr[iOrdinal];
            if (sd3Var == null && sd3Var == this) {
                return;
            }
            sd3VarArr[iOrdinal] = this;
        }
    }

    public final void B(ge3 ge3Var) {
        f(qd3.a, ge3Var);
    }

    @Override // defpackage.sr1
    public final void C(String str) {
        str.getClass();
        this.e.r(str);
    }

    public final void L(pj6 pj6Var, int i) {
        pj6Var.getClass();
        int iOrdinal = this.g.ordinal();
        b40 b40Var = this.e;
        boolean z = true;
        if (iOrdinal == 1) {
            if (!b40Var.y) {
                b40Var.n(',');
            }
            b40Var.k();
            return;
        }
        if (iOrdinal == 2) {
            if (b40Var.y) {
                this.j = true;
                b40Var.k();
                return;
            }
            if (i % 2 == 0) {
                b40Var.n(',');
                b40Var.k();
            } else {
                b40Var.n(':');
                b40Var.u();
                z = false;
            }
            this.j = z;
            return;
        }
        if (iOrdinal != 3) {
            if (!b40Var.y) {
                b40Var.n(',');
            }
            b40Var.k();
            vv.A(this.f, pj6Var);
            C(pj6Var.e(i));
            b40Var.n(':');
            b40Var.u();
            return;
        }
        if (i == 0) {
            this.j = true;
        }
        if (i == 1) {
            b40Var.n(',');
            b40Var.u();
            this.j = false;
        }
    }

    @Override // defpackage.io0
    public final void a(pj6 pj6Var) {
        pj6Var.getClass();
        b40 b40Var = this.e;
        b40Var.v();
        b40Var.l();
        b40Var.n(this.g.y);
    }

    @Override // defpackage.sr1
    public final io0 b(pj6 pj6Var) {
        sd3 sd3Var;
        pj6Var.getClass();
        sc3 sc3Var = this.f;
        r68 r68VarB = f66.B(sc3Var, pj6Var);
        char c = r68VarB.x;
        b40 b40Var = this.e;
        b40Var.n(c);
        b40Var.i();
        String str = this.k;
        if (str != null) {
            String strA = this.l;
            if (strA == null) {
                strA = pj6Var.a();
            }
            b40Var.k();
            b40Var.r(str);
            b40Var.n(':');
            b40Var.u();
            C(strA);
            this.k = null;
            this.l = null;
        }
        if (this.g == r68VarB) {
            return this;
        }
        sd3[] sd3VarArr = this.h;
        return (sd3VarArr == null || (sd3Var = sd3VarArr[r68VarB.ordinal()]) == null) ? new y07(b40Var, sc3Var, r68VarB, sd3VarArr) : sd3Var;
    }

    public final sc3 c() {
        return this.f;
    }

    @Override // defpackage.sr1
    public final void d() {
        b40 b40Var = this.e;
        b40Var.getClass();
        ((sw) b40Var.z).N("null");
    }

    @Override // defpackage.io0
    public final boolean e(pj6 pj6Var) {
        pj6Var.getClass();
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003c */
    @Override // defpackage.sr1
    public final void f(ek3 ek3Var, Object obj) {
        String strH;
        ek3Var.getClass();
        sc3 sc3Var = this.f;
        boolean z = ek3Var instanceof tg6;
        th0 th0Var = sc3Var.a.g;
        if (!z) {
            int iOrdinal = th0Var.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    a51 a51VarK = ek3Var.d().k();
                    if (t73.d(a51VarK, w17.r) || t73.d(a51VarK, w17.u)) {
                        strH = hj7.h(sc3Var, ek3Var.d());
                    }
                } else if (iOrdinal != 2) {
                    c82.b();
                    return;
                }
            }
            strH = null;
        } else if (th0Var != th0.x) {
            strH = hj7.h(sc3Var, ek3Var.d());
        } else {
            strH = null;
        }
        if (z) {
            dr0.q(ek3Var);
            obj.getClass();
            throw null;
        }
        if (strH != null) {
            String strA = ek3Var.d().a();
            this.k = strH;
            this.l = strA;
        }
        ek3Var.a(this, obj);
    }

    @Override // defpackage.sr1
    public final void g(double d) {
        boolean z = this.j;
        b40 b40Var = this.e;
        if (z) {
            C(String.valueOf(d));
        } else {
            ((sw) b40Var.z).N(String.valueOf(d));
        }
        if (Math.abs(d) > Double.MAX_VALUE) {
            throw pb6.a(Double.valueOf(d), ((sw) b40Var.z).toString());
        }
    }

    @Override // defpackage.sr1
    public final void h(short s) {
        if (this.j) {
            C(String.valueOf((int) s));
        } else {
            this.e.q(s);
        }
    }

    @Override // defpackage.sr1
    public final void j(byte b) {
        if (this.j) {
            C(String.valueOf((int) b));
        } else {
            this.e.m(b);
        }
    }

    @Override // defpackage.sr1
    public final void k(boolean z) {
        if (this.j) {
            C(String.valueOf(z));
        } else {
            ((sw) this.e.z).N(String.valueOf(z));
        }
    }

    @Override // defpackage.sr1
    public final sr1 l(pj6 pj6Var) {
        pj6Var.getClass();
        boolean zA = z07.a(pj6Var);
        r68 r68Var = this.g;
        sc3 sc3Var = this.f;
        b40 co0Var = this.e;
        if (zA) {
            if (!(co0Var instanceof do0)) {
                co0Var = new do0((sw) co0Var.z, this.j);
            }
            return new y07(co0Var, sc3Var, r68Var, null);
        }
        if (pj6Var.isInline() && pj6Var.equals(od3.a)) {
            if (!(co0Var instanceof co0)) {
                co0Var = new co0((sw) co0Var.z, this.j);
            }
            return new y07(co0Var, sc3Var, r68Var, null);
        }
        if (this.k != null) {
            this.l = pj6Var.a();
        }
        return this;
    }

    @Override // defpackage.sr1
    public final void o(float f) {
        boolean z = this.j;
        b40 b40Var = this.e;
        if (z) {
            C(String.valueOf(f));
        } else {
            ((sw) b40Var.z).N(String.valueOf(f));
        }
        if (Math.abs(f) > Float.MAX_VALUE) {
            throw pb6.a(Float.valueOf(f), ((sw) b40Var.z).toString());
        }
    }

    @Override // defpackage.sr1
    public final void r(char c) {
        C(String.valueOf(c));
    }

    @Override // defpackage.sr1
    public final void x(int i) {
        if (this.j) {
            C(String.valueOf(i));
        } else {
            this.e.o(i);
        }
    }

    @Override // defpackage.io0
    public final void y(pj6 pj6Var, int i, ek3 ek3Var, Object obj) {
        pj6Var.getClass();
        ek3Var.getClass();
        if (obj != null || this.i.c) {
            super.y(pj6Var, i, ek3Var, obj);
        }
    }

    @Override // defpackage.sr1
    public final void z(long j) {
        if (this.j) {
            C(String.valueOf(j));
        } else {
            this.e.p(j);
        }
    }
}
