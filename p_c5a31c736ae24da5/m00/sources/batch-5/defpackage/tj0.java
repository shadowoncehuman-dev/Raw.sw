package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tj0 extends n68 {
    public final long I;
    public final long J;
    public final boolean K;
    public final boolean L;
    public final boolean M;
    public final boolean N;
    public final ArrayList O;
    public final jb7 P;
    public rj0 Q;
    public sj0 R;
    public long S;
    public long T;

    public tj0(qj0 qj0Var) {
        super(qj0Var.a);
        this.I = qj0Var.b;
        this.J = qj0Var.c;
        this.K = qj0Var.d;
        this.L = qj0Var.e;
        this.M = qj0Var.f;
        this.N = qj0Var.g;
        this.O = new ArrayList();
        this.P = new jb7();
    }

    public final void E(kb7 kb7Var) {
        if (this.R != null) {
            return;
        }
        H(kb7Var);
    }

    public final void H(kb7 kb7Var) {
        long j;
        long j2;
        long j3;
        jb7 jb7Var = this.P;
        kb7Var.n(0, jb7Var);
        long j4 = jb7Var.o;
        rj0 rj0Var = this.Q;
        long j5 = this.J;
        ArrayList arrayList = this.O;
        if (rj0Var == null || arrayList.isEmpty() || this.L) {
            boolean z = this.M;
            j = this.I;
            if (z) {
                long j6 = jb7Var.k;
                j += j6;
                j2 = j6 + j5;
            } else {
                j2 = j5;
            }
            this.S = j4 + j;
            this.T = j5 != Long.MIN_VALUE ? j4 + j2 : Long.MIN_VALUE;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                pj0 pj0Var = (pj0) arrayList.get(i);
                long j7 = this.S;
                long j8 = this.T;
                pj0Var.C = j7;
                pj0Var.D = j8;
            }
            j3 = j2;
        } else {
            j = this.S - j4;
            j3 = j5 != Long.MIN_VALUE ? this.T - j4 : Long.MIN_VALUE;
        }
        try {
            rj0 rj0Var2 = new rj0(kb7Var, j, j3, this.N);
            this.Q = rj0Var2;
            s(rj0Var2);
        } catch (sj0 e) {
            this.R = e;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((pj0) arrayList.get(i2)).E = this.R;
            }
        }
    }

    public final boolean a(y54 y54Var) {
        b94 b94Var = ((n68) this).H;
        return b94Var.c().e.equals(y54Var.e) && b94Var.a(y54Var);
    }

    public final k64 b(z84 z84Var, r9 r9Var, long j) {
        pj0 pj0Var = new pj0(((n68) this).H.b(z84Var, r9Var, j), this.K, this.S, this.T);
        this.O.add(pj0Var);
        return pj0Var;
    }

    public final void d() throws sj0 {
        sj0 sj0Var = this.R;
        if (sj0Var != null) {
            throw sj0Var;
        }
        super.d();
    }

    public final void i(k64 k64Var) {
        ArrayList arrayList = this.O;
        t78.s(arrayList.remove(k64Var));
        ((n68) this).H.i(((pj0) k64Var).x);
        if (!arrayList.isEmpty() || this.L) {
            return;
        }
        rj0 rj0Var = this.Q;
        rj0Var.getClass();
        H(((kf2) rj0Var).e);
    }

    public final void u() {
        super.u();
        this.R = null;
        this.Q = null;
    }
}
