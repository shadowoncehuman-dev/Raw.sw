package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class tf5 extends tl2 {
    public int A;
    public int B;
    public int C;
    public List D;
    public sf5 E;
    public int F;
    public sf5 G;
    public int H;
    public List I;
    public List J;
    public List K;

    public static tf5 h() {
        tf5 tf5Var = new tf5();
        tf5Var.B = 6;
        List list = Collections.EMPTY_LIST;
        tf5Var.D = list;
        sf5 sf5Var = sf5.Q;
        tf5Var.E = sf5Var;
        tf5Var.G = sf5Var;
        tf5Var.I = list;
        tf5Var.J = list;
        tf5Var.K = list;
        return tf5Var;
    }

    public final s3 a() {
        uf5 uf5VarG = g();
        if (uf5VarG.b()) {
            return uf5VarG;
        }
        throw new pl7();
    }

    public final Object clone() {
        tf5 tf5VarH = h();
        tf5VarH.j(g());
        return tf5VarH;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b */
    public final ql2 d(rk0 rk0Var, q02 q02Var) throws Throwable {
        Throwable th;
        uf5 uf5Var = null;
        try {
            try {
                uf5.N.getClass();
                j(new uf5(rk0Var, q02Var));
                return this;
            } catch (l83 e) {
                uf5 uf5Var2 = (uf5) e.x;
                try {
                    throw e;
                } catch (Throwable th2) {
                    th = th2;
                    uf5Var = uf5Var2;
                    if (uf5Var != null) {
                        j(uf5Var);
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            if (uf5Var != null) {
                j(uf5Var);
            }
            throw th;
        }
    }

    public final /* bridge */ /* synthetic */ ql2 e(xl2 xl2Var) {
        j((uf5) xl2Var);
        return this;
    }

    public final uf5 g() {
        uf5 uf5Var = new uf5(this);
        int i = this.A;
        int i2 = (i & 1) != 1 ? 0 : 1;
        uf5Var.A = this.B;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        uf5Var.B = this.C;
        if ((i & 4) == 4) {
            this.D = Collections.unmodifiableList(this.D);
            this.A &= -5;
        }
        uf5Var.C = this.D;
        if ((i & 8) == 8) {
            i2 |= 4;
        }
        uf5Var.D = this.E;
        if ((i & 16) == 16) {
            i2 |= 8;
        }
        uf5Var.E = this.F;
        if ((i & 32) == 32) {
            i2 |= 16;
        }
        uf5Var.F = this.G;
        if ((i & 64) == 64) {
            i2 |= 32;
        }
        uf5Var.G = this.H;
        if ((this.A & 128) == 128) {
            this.I = Collections.unmodifiableList(this.I);
            this.A &= -129;
        }
        uf5Var.H = this.I;
        if ((this.A & 256) == 256) {
            this.J = Collections.unmodifiableList(this.J);
            this.A &= -257;
        }
        uf5Var.I = this.J;
        if ((this.A & 512) == 512) {
            this.K = Collections.unmodifiableList(this.K);
            this.A &= -513;
        }
        uf5Var.J = this.K;
        uf5Var.z = i2;
        return uf5Var;
    }

    public final void j(uf5 uf5Var) {
        sf5 sf5Var;
        sf5 sf5Var2;
        if (uf5Var == uf5.M) {
            return;
        }
        int i = uf5Var.z;
        if ((i & 1) == 1) {
            int i2 = uf5Var.A;
            this.A = 1 | this.A;
            this.B = i2;
        }
        if ((i & 2) == 2) {
            int i3 = uf5Var.B;
            this.A = 2 | this.A;
            this.C = i3;
        }
        if (!uf5Var.C.isEmpty()) {
            if (this.D.isEmpty()) {
                this.D = uf5Var.C;
                this.A &= -5;
            } else {
                if ((this.A & 4) != 4) {
                    this.D = new ArrayList(this.D);
                    this.A |= 4;
                }
                this.D.addAll(uf5Var.C);
            }
        }
        if ((uf5Var.z & 4) == 4) {
            sf5 sf5Var3 = uf5Var.D;
            if ((this.A & 8) != 8 || (sf5Var2 = this.E) == sf5.Q) {
                this.E = sf5Var3;
            } else {
                rf5 rf5VarR = sf5.r(sf5Var2);
                rf5VarR.j(sf5Var3);
                this.E = rf5VarR.g();
            }
            this.A |= 8;
        }
        int i4 = uf5Var.z;
        if ((i4 & 8) == 8) {
            int i5 = uf5Var.E;
            this.A |= 16;
            this.F = i5;
        }
        if ((i4 & 16) == 16) {
            sf5 sf5Var4 = uf5Var.F;
            if ((this.A & 32) != 32 || (sf5Var = this.G) == sf5.Q) {
                this.G = sf5Var4;
            } else {
                rf5 rf5VarR2 = sf5.r(sf5Var);
                rf5VarR2.j(sf5Var4);
                this.G = rf5VarR2.g();
            }
            this.A |= 32;
        }
        if ((uf5Var.z & 32) == 32) {
            int i6 = uf5Var.G;
            this.A |= 64;
            this.H = i6;
        }
        if (!uf5Var.H.isEmpty()) {
            if (this.I.isEmpty()) {
                this.I = uf5Var.H;
                this.A &= -129;
            } else {
                if ((this.A & 128) != 128) {
                    this.I = new ArrayList(this.I);
                    this.A |= 128;
                }
                this.I.addAll(uf5Var.H);
            }
        }
        if (!uf5Var.I.isEmpty()) {
            if (this.J.isEmpty()) {
                this.J = uf5Var.I;
                this.A &= -257;
            } else {
                if ((this.A & 256) != 256) {
                    this.J = new ArrayList(this.J);
                    this.A |= 256;
                }
                this.J.addAll(uf5Var.I);
            }
        }
        if (!uf5Var.J.isEmpty()) {
            if (this.K.isEmpty()) {
                this.K = uf5Var.J;
                this.A &= -513;
            } else {
                if ((this.A & 512) != 512) {
                    this.K = new ArrayList(this.K);
                    this.A |= 512;
                }
                this.K.addAll(uf5Var.J);
            }
        }
        f(uf5Var);
        ((ql2) this).x = ((ql2) this).x.b(uf5Var.y);
    }
}
