package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class tg3 extends ql2 implements rc4 {
    public sg3 A;
    public sg3 B;
    public sg3 C;
    public sg3 D;
    public int y;
    public rg3 z;

    public static tg3 g() {
        tg3 tg3Var = new tg3();
        tg3Var.z = rg3.D;
        sg3 sg3Var = sg3.D;
        tg3Var.A = sg3Var;
        tg3Var.B = sg3Var;
        tg3Var.C = sg3Var;
        tg3Var.D = sg3Var;
        return tg3Var;
    }

    public final s3 a() {
        ug3 ug3VarF = f();
        ug3VarF.b();
        return ug3VarF;
    }

    public final Object clone() {
        tg3 tg3VarG = g();
        tg3VarG.h(f());
        return tg3VarG;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b */
    public final ql2 d(rk0 rk0Var, q02 q02Var) throws Throwable {
        Throwable th;
        ug3 ug3Var = null;
        try {
            try {
                ug3.H.getClass();
                h(new ug3(rk0Var, q02Var));
                return this;
            } catch (l83 e) {
                ug3 ug3Var2 = (ug3) e.x;
                try {
                    throw e;
                } catch (Throwable th2) {
                    th = th2;
                    ug3Var = ug3Var2;
                    if (ug3Var != null) {
                        h(ug3Var);
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            if (ug3Var != null) {
                h(ug3Var);
            }
            throw th;
        }
    }

    public final /* bridge */ /* synthetic */ ql2 e(xl2 xl2Var) {
        h((ug3) xl2Var);
        return this;
    }

    public final ug3 f() {
        ug3 ug3Var = new ug3(this);
        int i = this.y;
        int i2 = (i & 1) != 1 ? 0 : 1;
        ug3Var.z = this.z;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        ug3Var.A = this.A;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        ug3Var.B = this.B;
        if ((i & 8) == 8) {
            i2 |= 8;
        }
        ug3Var.C = this.C;
        if ((i & 16) == 16) {
            i2 |= 16;
        }
        ug3Var.D = this.D;
        ug3Var.y = i2;
        return ug3Var;
    }

    public final void h(ug3 ug3Var) {
        sg3 sg3Var;
        sg3 sg3Var2;
        sg3 sg3Var3;
        sg3 sg3Var4;
        rg3 rg3Var;
        if (ug3Var == ug3.G) {
            return;
        }
        if ((ug3Var.y & 1) == 1) {
            rg3 rg3Var2 = ug3Var.z;
            if ((this.y & 1) != 1 || (rg3Var = this.z) == rg3.D) {
                this.z = rg3Var2;
            } else {
                qg3 qg3Var = new qg3(0);
                qg3Var.h(rg3Var);
                qg3Var.h(rg3Var2);
                this.z = qg3Var.f();
            }
            this.y |= 1;
        }
        if ((ug3Var.y & 2) == 2) {
            sg3 sg3Var5 = ug3Var.A;
            if ((this.y & 2) != 2 || (sg3Var4 = this.A) == sg3.D) {
                this.A = sg3Var5;
            } else {
                qg3 qg3VarI = sg3.i(sg3Var4);
                qg3VarI.j(sg3Var5);
                this.A = qg3VarI.g();
            }
            this.y |= 2;
        }
        if (ug3Var.i()) {
            sg3 sg3Var6 = ug3Var.B;
            if ((this.y & 4) != 4 || (sg3Var3 = this.B) == sg3.D) {
                this.B = sg3Var6;
            } else {
                qg3 qg3VarI2 = sg3.i(sg3Var3);
                qg3VarI2.j(sg3Var6);
                this.B = qg3VarI2.g();
            }
            this.y |= 4;
        }
        if ((ug3Var.y & 8) == 8) {
            sg3 sg3Var7 = ug3Var.C;
            if ((this.y & 8) != 8 || (sg3Var2 = this.C) == sg3.D) {
                this.C = sg3Var7;
            } else {
                qg3 qg3VarI3 = sg3.i(sg3Var2);
                qg3VarI3.j(sg3Var7);
                this.C = qg3VarI3.g();
            }
            this.y |= 8;
        }
        if ((ug3Var.y & 16) == 16) {
            sg3 sg3Var8 = ug3Var.D;
            if ((this.y & 16) != 16 || (sg3Var = this.D) == sg3.D) {
                this.D = sg3Var8;
            } else {
                qg3 qg3VarI4 = sg3.i(sg3Var);
                qg3VarI4.j(sg3Var8);
                this.D = qg3VarI4.g();
            }
            this.y |= 16;
        }
        ((ql2) this).x = ((ql2) this).x.b(ug3Var.x);
    }
}
