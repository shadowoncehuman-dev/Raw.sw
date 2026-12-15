package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class bg5 extends ql2 implements rc4 {
    public int A;
    public cg5 B;
    public int C;
    public int D;
    public dg5 E;
    public int y;
    public int z;

    public static bg5 g() {
        bg5 bg5Var = new bg5();
        bg5Var.B = cg5.ERROR;
        bg5Var.E = dg5.LANGUAGE_VERSION;
        return bg5Var;
    }

    @Override // defpackage.ql2
    public final s3 a() {
        eg5 eg5VarF = f();
        eg5VarF.b();
        return eg5VarF;
    }

    public final Object clone() {
        bg5 bg5VarG = g();
        bg5VarG.h(f());
        return bg5VarG;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b */
    @Override // defpackage.ql2
    public final ql2 d(rk0 rk0Var, q02 q02Var) throws Throwable {
        Throwable th;
        eg5 eg5Var = null;
        try {
            try {
                eg5.I.getClass();
                h(new eg5(rk0Var));
                return this;
            } catch (l83 e) {
                eg5 eg5Var2 = (eg5) e.x;
                try {
                    throw e;
                } catch (Throwable th2) {
                    th = th2;
                    eg5Var = eg5Var2;
                    if (eg5Var != null) {
                        h(eg5Var);
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            if (eg5Var != null) {
                h(eg5Var);
            }
            throw th;
        }
    }

    @Override // defpackage.ql2
    public final /* bridge */ /* synthetic */ ql2 e(xl2 xl2Var) {
        h((eg5) xl2Var);
        return this;
    }

    public final eg5 f() {
        eg5 eg5Var = new eg5(this);
        int i = this.y;
        int i2 = (i & 1) != 1 ? 0 : 1;
        eg5Var.z = this.z;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        eg5Var.A = this.A;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        eg5Var.B = this.B;
        if ((i & 8) == 8) {
            i2 |= 8;
        }
        eg5Var.C = this.C;
        if ((i & 16) == 16) {
            i2 |= 16;
        }
        eg5Var.D = this.D;
        if ((i & 32) == 32) {
            i2 |= 32;
        }
        eg5Var.E = this.E;
        eg5Var.y = i2;
        return eg5Var;
    }

    public final void h(eg5 eg5Var) {
        if (eg5Var == eg5.H) {
            return;
        }
        int i = eg5Var.y;
        if ((i & 1) == 1) {
            int i2 = eg5Var.z;
            this.y = 1 | this.y;
            this.z = i2;
        }
        if ((i & 2) == 2) {
            int i3 = eg5Var.A;
            this.y = 2 | this.y;
            this.A = i3;
        }
        if ((i & 4) == 4) {
            cg5 cg5Var = eg5Var.B;
            cg5Var.getClass();
            this.y = 4 | this.y;
            this.B = cg5Var;
        }
        int i4 = eg5Var.y;
        if ((i4 & 8) == 8) {
            int i5 = eg5Var.C;
            this.y = 8 | this.y;
            this.C = i5;
        }
        if ((i4 & 16) == 16) {
            int i6 = eg5Var.D;
            this.y = 16 | this.y;
            this.D = i6;
        }
        if ((i4 & 32) == 32) {
            dg5 dg5Var = eg5Var.E;
            dg5Var.getClass();
            this.y = 32 | this.y;
            this.E = dg5Var;
        }
        this.x = this.x.b(eg5Var.x);
    }
}
