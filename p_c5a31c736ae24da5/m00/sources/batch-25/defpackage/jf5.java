package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class jf5 extends ql2 implements rc4 {
    public int A;
    public kf5 B;
    public int y;
    public int z;

    public static jf5 g() {
        jf5 jf5Var = new jf5();
        jf5Var.z = -1;
        jf5Var.B = kf5.PACKAGE;
        return jf5Var;
    }

    public final s3 a() {
        lf5 lf5VarF = f();
        if (lf5VarF.b()) {
            return lf5VarF;
        }
        throw new pl7();
    }

    public final Object clone() {
        jf5 jf5VarG = g();
        jf5VarG.h(f());
        return jf5VarG;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b */
    public final ql2 d(rk0 rk0Var, q02 q02Var) throws Throwable {
        Throwable th;
        lf5 lf5Var = null;
        try {
            try {
                lf5.F.getClass();
                h(new lf5(rk0Var));
                return this;
            } catch (l83 e) {
                lf5 lf5Var2 = (lf5) e.x;
                try {
                    throw e;
                } catch (Throwable th2) {
                    th = th2;
                    lf5Var = lf5Var2;
                    if (lf5Var != null) {
                        h(lf5Var);
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            if (lf5Var != null) {
                h(lf5Var);
            }
            throw th;
        }
    }

    public final /* bridge */ /* synthetic */ ql2 e(xl2 xl2Var) {
        h((lf5) xl2Var);
        return this;
    }

    public final lf5 f() {
        lf5 lf5Var = new lf5(this);
        int i = this.y;
        int i2 = (i & 1) != 1 ? 0 : 1;
        lf5Var.z = this.z;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        lf5Var.A = this.A;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        lf5Var.B = this.B;
        lf5Var.y = i2;
        return lf5Var;
    }

    public final void h(lf5 lf5Var) {
        if (lf5Var == lf5.E) {
            return;
        }
        int i = lf5Var.y;
        if ((i & 1) == 1) {
            int i2 = lf5Var.z;
            this.y = 1 | this.y;
            this.z = i2;
        }
        if ((i & 2) == 2) {
            int i3 = lf5Var.A;
            this.y = 2 | this.y;
            this.A = i3;
        }
        if ((i & 4) == 4) {
            kf5 kf5Var = lf5Var.B;
            kf5Var.getClass();
            this.y = 4 | this.y;
            this.B = kf5Var;
        }
        ((ql2) this).x = ((ql2) this).x.b(lf5Var.x);
    }
}
