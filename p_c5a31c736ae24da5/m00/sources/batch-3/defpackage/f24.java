package defpackage;

import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f24 extends n68 {
    public final boolean I;
    public final jb7 J;
    public final hb7 K;
    public d24 L;
    public c24 M;
    public boolean N;
    public boolean O;
    public boolean P;

    public f24(b94 b94Var, boolean z) {
        super(b94Var);
        this.I = z && b94Var.f();
        this.J = new jb7();
        this.K = new hb7();
        kb7 kb7VarG = b94Var.g();
        if (kb7VarG == null) {
            this.L = new d24(new e24(b94Var.c()), jb7.p, d24.h);
        } else {
            this.L = new d24(kb7VarG, null, null);
            this.P = true;
        }
    }

    @Override // defpackage.n68
    public final z84 D(z84 z84Var) {
        Object obj = z84Var.a;
        Object obj2 = this.L.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = d24.h;
        }
        return z84Var.a(obj);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006d */
    /* JADX WARN: Code duplicated, block: B:37:0x00cc */
    /* JADX WARN: Code duplicated, block: B:39:? */
    @Override // defpackage.n68
    public final void E(kb7 kb7Var) {
        long j;
        d24 d24Var;
        z84 z84VarA;
        d24 d24Var2;
        if (this.O) {
            d24 d24Var3 = this.L;
            this.L = new d24(kb7Var, d24Var3.f, d24Var3.g);
            c24 c24Var = this.M;
            if (c24Var != null) {
                I(c24Var.D);
            }
        } else {
            if (!kb7Var.p()) {
                jb7 jb7Var = this.J;
                kb7Var.n(0, jb7Var);
                long j2 = jb7Var.k;
                Object obj = jb7Var.a;
                c24 c24Var2 = this.M;
                if (c24Var2 != null) {
                    long j3 = c24Var2.y;
                    d24 d24Var4 = this.L;
                    Object obj2 = c24Var2.x.a;
                    hb7 hb7Var = this.K;
                    d24Var4.g(obj2, hb7Var);
                    long j4 = hb7Var.e + j3;
                    this.L.m(0, jb7Var, 0L);
                    if (j4 != jb7Var.k) {
                        j = j4;
                    } else {
                        j = j2;
                    }
                } else {
                    j = j2;
                }
                Pair pairI = kb7Var.i(this.J, this.K, 0, j);
                Object obj3 = pairI.first;
                long jLongValue = ((Long) pairI.second).longValue();
                if (this.P) {
                    d24 d24Var5 = this.L;
                    d24Var = new d24(kb7Var, d24Var5.f, d24Var5.g);
                } else {
                    d24Var = new d24(kb7Var, obj, obj3);
                }
                this.L = d24Var;
                c24 c24Var3 = this.M;
                if (c24Var3 != null && I(jLongValue)) {
                    z84 z84Var = c24Var3.x;
                    Object obj4 = z84Var.a;
                    if (this.L.g != null && obj4.equals(d24.h)) {
                        obj4 = this.L.g;
                    }
                    z84VarA = z84Var.a(obj4);
                }
                this.P = true;
                this.O = true;
                s(this.L);
                if (z84VarA != null) {
                    c24 c24Var4 = this.M;
                    c24Var4.getClass();
                    c24Var4.a(z84VarA);
                }
            }
            if (this.P) {
                d24 d24Var6 = this.L;
                d24Var2 = new d24(kb7Var, d24Var6.f, d24Var6.g);
            } else {
                d24Var2 = new d24(kb7Var, jb7.p, d24.h);
            }
            this.L = d24Var2;
        }
        z84VarA = null;
        this.P = true;
        this.O = true;
        s(this.L);
        if (z84VarA != null) {
            c24 c24Var5 = this.M;
            c24Var5.getClass();
            c24Var5.a(z84VarA);
        }
    }

    @Override // defpackage.n68
    public final void G() {
        if (this.I) {
            return;
        }
        this.N = true;
        F();
    }

    /* JADX INFO: renamed from: H, reason: from bridge method before code generation */
    public final c24 b(z84 z84Var, r9 r9Var, long j) {
        c24 c24Var = new c24(z84Var, r9Var, j);
        t78.s(c24Var.A == null);
        c24Var.A = this.H;
        if (!this.O) {
            this.M = c24Var;
            if (!this.N) {
                this.N = true;
                F();
            }
            return c24Var;
        }
        Object obj = z84Var.a;
        if (this.L.g != null && obj.equals(d24.h)) {
            obj = this.L.g;
        }
        c24Var.a(z84Var.a(obj));
        return c24Var;
    }

    public final boolean I(long j) {
        c24 c24Var = this.M;
        int iB = this.L.b(c24Var.x.a);
        if (iB == -1) {
            return false;
        }
        d24 d24Var = this.L;
        hb7 hb7Var = this.K;
        d24Var.f(iB, hb7Var, false);
        long j2 = hb7Var.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        c24Var.D = j;
        return true;
    }

    public final boolean a(y54 y54Var) {
        return this.H.a(y54Var);
    }

    @Override // defpackage.n68
    public final void h(y54 y54Var) {
        if (this.P) {
            d24 d24Var = this.L;
            kb7 kb7Var = ((kf2) d24Var).e;
            this.L = new d24(kb7Var instanceof lb7 ? new lb7(((kf2) ((lb7) kb7Var)).e, y54Var) : new lb7(kb7Var, y54Var), d24Var.f, d24Var.g);
        } else {
            this.L = new d24(new e24(y54Var), jb7.p, d24.h);
        }
        this.H.h(y54Var);
    }

    public final void i(k64 k64Var) {
        c24 c24Var = (c24) k64Var;
        if (c24Var.B != null) {
            b94 b94Var = c24Var.A;
            b94Var.getClass();
            b94Var.i(c24Var.B);
        }
        if (k64Var == this.M) {
            this.M = null;
        }
    }

    @Override // defpackage.mo0
    public final void u() {
        this.O = false;
        this.N = false;
        super.u();
    }
}
