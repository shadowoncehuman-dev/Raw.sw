package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class of5 extends ql2 implements rc4 {
    public sf5 A;
    public int B;
    public int y;
    public pf5 z;

    public static of5 g() {
        of5 of5Var = new of5();
        of5Var.z = pf5.INV;
        of5Var.A = sf5.Q;
        return of5Var;
    }

    public final s3 a() {
        qf5 qf5VarF = f();
        if (qf5VarF.b()) {
            return qf5VarF;
        }
        throw new pl7();
    }

    public final Object clone() {
        of5 of5VarG = g();
        of5VarG.h(f());
        return of5VarG;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b */
    public final ql2 d(rk0 rk0Var, q02 q02Var) throws Throwable {
        Throwable th;
        qf5 qf5Var = null;
        try {
            try {
                qf5.F.getClass();
                h(new qf5(rk0Var, q02Var));
                return this;
            } catch (l83 e) {
                qf5 qf5Var2 = (qf5) e.x;
                try {
                    throw e;
                } catch (Throwable th2) {
                    th = th2;
                    qf5Var = qf5Var2;
                    if (qf5Var != null) {
                        h(qf5Var);
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            if (qf5Var != null) {
                h(qf5Var);
            }
            throw th;
        }
    }

    public final /* bridge */ /* synthetic */ ql2 e(xl2 xl2Var) {
        h((qf5) xl2Var);
        return this;
    }

    public final qf5 f() {
        qf5 qf5Var = new qf5(this);
        int i = this.y;
        int i2 = (i & 1) != 1 ? 0 : 1;
        qf5Var.z = this.z;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        qf5Var.A = this.A;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        qf5Var.B = this.B;
        qf5Var.y = i2;
        return qf5Var;
    }

    public final void h(qf5 qf5Var) {
        sf5 sf5Var;
        if (qf5Var == qf5.E) {
            return;
        }
        if ((qf5Var.y & 1) == 1) {
            pf5 pf5Var = qf5Var.z;
            pf5Var.getClass();
            this.y = 1 | this.y;
            this.z = pf5Var;
        }
        if ((qf5Var.y & 2) == 2) {
            sf5 sf5Var2 = qf5Var.A;
            if ((this.y & 2) != 2 || (sf5Var = this.A) == sf5.Q) {
                this.A = sf5Var2;
            } else {
                rf5 rf5VarR = sf5.r(sf5Var);
                rf5VarR.j(sf5Var2);
                this.A = rf5VarR.g();
            }
            this.y |= 2;
        }
        if ((qf5Var.y & 4) == 4) {
            int i = qf5Var.B;
            this.y = 4 | this.y;
            this.B = i;
        }
        ((ql2) this).x = ((ql2) this).x.b(qf5Var.x);
    }
}
