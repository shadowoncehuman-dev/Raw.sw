package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class be5 extends ql2 implements rc4 {
    public int A;
    public Object B;
    public final /* synthetic */ int y;
    public int z;

    public /* synthetic */ be5(int i) {
        this.y = i;
    }

    @Override // defpackage.ql2
    public final s3 a() {
        switch (this.y) {
            case BinaryTag.BOOLEAN /* 0 */:
                fe5 fe5VarF = f();
                if (fe5VarF.b()) {
                    return fe5VarF;
                }
                throw new pl7();
            default:
                le5 le5VarG = g();
                if (le5VarG.b()) {
                    return le5VarG;
                }
                throw new pl7();
        }
    }

    public final Object clone() {
        switch (this.y) {
            case BinaryTag.BOOLEAN /* 0 */:
                be5 be5Var = new be5(0);
                be5Var.B = ee5.M;
                be5Var.h(f());
                return be5Var;
            default:
                be5 be5Var2 = new be5(1);
                be5Var2.B = w80.x;
                be5Var2.j(g());
                return be5Var2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0020 */
    @Override // defpackage.ql2
    public final ql2 d(rk0 rk0Var, q02 q02Var) throws Throwable {
        Throwable th;
        Throwable th2;
        le5 le5Var = null;
        fe5 fe5Var = null;
        try {
            try {
                switch (this.y) {
                    case BinaryTag.BOOLEAN /* 0 */:
                        try {
                            fe5.E.getClass();
                            h(new fe5(rk0Var, q02Var));
                            return this;
                        } catch (l83 e) {
                            fe5 fe5Var2 = (fe5) e.x;
                            try {
                                throw e;
                            } catch (Throwable th3) {
                                th2 = th3;
                                fe5Var = fe5Var2;
                                if (fe5Var != null) {
                                    h(fe5Var);
                                }
                                throw th2;
                            }
                        }
                    default:
                        try {
                            le5.E.getClass();
                            j(new le5(rk0Var));
                            return this;
                        } catch (l83 e2) {
                            le5 le5Var2 = (le5) e2.x;
                            try {
                                throw e2;
                            } catch (Throwable th4) {
                                th = th4;
                                le5Var = le5Var2;
                                if (le5Var != null) {
                                    j(le5Var);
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
            if (le5Var != null) {
                j(le5Var);
            }
            throw th;
        }
    }

    @Override // defpackage.ql2
    public final /* bridge */ /* synthetic */ ql2 e(xl2 xl2Var) {
        switch (this.y) {
            case BinaryTag.BOOLEAN /* 0 */:
                h((fe5) xl2Var);
                break;
            default:
                j((le5) xl2Var);
                break;
        }
        return this;
    }

    public fe5 f() {
        fe5 fe5Var = new fe5(this);
        int i = this.z;
        int i2 = (i & 1) != 1 ? 0 : 1;
        fe5Var.z = this.A;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        fe5Var.A = (ee5) this.B;
        fe5Var.y = i2;
        return fe5Var;
    }

    public le5 g() {
        le5 le5Var = new le5(this);
        int i = this.z;
        int i2 = (i & 1) != 1 ? 0 : 1;
        le5Var.z = this.A;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        le5Var.A = (tt3) this.B;
        le5Var.y = i2;
        return le5Var;
    }

    public void h(fe5 fe5Var) {
        ee5 ee5Var;
        if (fe5Var == fe5.D) {
            return;
        }
        int i = fe5Var.y;
        if ((i & 1) == 1) {
            int i2 = fe5Var.z;
            this.z = 1 | this.z;
            this.A = i2;
        }
        if ((i & 2) == 2) {
            ee5 ee5Var2 = fe5Var.A;
            if ((this.z & 2) != 2 || (ee5Var = (ee5) this.B) == ee5.M) {
                this.B = ee5Var2;
            } else {
                ce5 ce5VarJ = ee5.j(ee5Var);
                ce5VarJ.h(ee5Var2);
                this.B = ce5VarJ.f();
            }
            this.z |= 2;
        }
        this.x = this.x.b(fe5Var.x);
    }

    public void j(le5 le5Var) {
        if (le5Var == le5.D) {
            return;
        }
        int i = le5Var.y;
        if ((i & 1) == 1) {
            int i2 = le5Var.z;
            this.z = 1 | this.z;
            this.A = i2;
        }
        if ((i & 2) == 2) {
            tt3 tt3Var = le5Var.A;
            tt3Var.getClass();
            this.z = 2 | this.z;
            this.B = tt3Var;
        }
        this.x = this.x.b(le5Var.x);
    }
}
