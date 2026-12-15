package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class qg3 extends ql2 implements rc4 {
    public int A;
    public int B;
    public final /* synthetic */ int y;
    public int z;

    public /* synthetic */ qg3(int i) {
        this.y = i;
    }

    public final s3 a() {
        switch (this.y) {
            case 0:
                rg3 rg3VarF = f();
                rg3VarF.b();
                return rg3VarF;
            default:
                sg3 sg3VarG = g();
                sg3VarG.b();
                return sg3VarG;
        }
    }

    public final Object clone() {
        switch (this.y) {
            case 0:
                qg3 qg3Var = new qg3(0);
                qg3Var.h(f());
                return qg3Var;
            default:
                qg3 qg3Var2 = new qg3(1);
                qg3Var2.j(g());
                return qg3Var2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0020 */
    public final ql2 d(rk0 rk0Var, q02 q02Var) throws Throwable {
        Throwable th;
        Throwable th2;
        sg3 sg3Var = null;
        rg3 rg3Var = null;
        try {
            try {
                switch (this.y) {
                    case 0:
                        try {
                            rg3.E.getClass();
                            h(new rg3(rk0Var));
                            return this;
                        } catch (l83 e) {
                            rg3 rg3Var2 = (rg3) e.x;
                            try {
                                throw e;
                            } catch (Throwable th3) {
                                th2 = th3;
                                rg3Var = rg3Var2;
                                if (rg3Var != null) {
                                    h(rg3Var);
                                }
                                throw th2;
                            }
                        }
                    default:
                        try {
                            sg3.E.getClass();
                            j(new sg3(rk0Var));
                            return this;
                        } catch (l83 e2) {
                            sg3 sg3Var2 = (sg3) e2.x;
                            try {
                                throw e2;
                            } catch (Throwable th4) {
                                th = th4;
                                sg3Var = sg3Var2;
                                if (sg3Var != null) {
                                    j(sg3Var);
                                }
                                throw th;
                            }
                        }
                }
            } catch (Throwable th5) {
                th2 = th5;
            }
        } catch (Throwable th6) {
            th = th6;
            if (sg3Var != null) {
                j(sg3Var);
            }
            throw th;
        }
    }

    public final /* bridge */ /* synthetic */ ql2 e(xl2 xl2Var) {
        switch (this.y) {
            case 0:
                h((rg3) xl2Var);
                break;
            default:
                j((sg3) xl2Var);
                break;
        }
        return this;
    }

    public rg3 f() {
        rg3 rg3Var = new rg3(this);
        int i = this.z;
        int i2 = (i & 1) != 1 ? 0 : 1;
        rg3Var.z = this.A;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        rg3Var.A = this.B;
        rg3Var.y = i2;
        return rg3Var;
    }

    public sg3 g() {
        sg3 sg3Var = new sg3(this);
        int i = this.z;
        int i2 = (i & 1) != 1 ? 0 : 1;
        sg3Var.z = this.A;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        sg3Var.A = this.B;
        sg3Var.y = i2;
        return sg3Var;
    }

    public void h(rg3 rg3Var) {
        if (rg3Var == rg3.D) {
            return;
        }
        int i = rg3Var.y;
        if ((i & 1) == 1) {
            int i2 = rg3Var.z;
            this.z = 1 | this.z;
            this.A = i2;
        }
        if ((i & 2) == 2) {
            int i3 = rg3Var.A;
            this.z = 2 | this.z;
            this.B = i3;
        }
        ((ql2) this).x = ((ql2) this).x.b(rg3Var.x);
    }

    public void j(sg3 sg3Var) {
        if (sg3Var == sg3.D) {
            return;
        }
        int i = sg3Var.y;
        if ((i & 1) == 1) {
            int i2 = sg3Var.z;
            this.z = 1 | this.z;
            this.A = i2;
        }
        if ((i & 2) == 2) {
            int i3 = sg3Var.A;
            this.z = 2 | this.z;
            this.B = i3;
        }
        ((ql2) this).x = ((ql2) this).x.b(sg3Var.x);
    }
}
