package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class rf5 extends tl2 {
    public int A;
    public List B;
    public boolean C;
    public int D;
    public sf5 E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public sf5 K;
    public int L;
    public sf5 M;
    public int N;
    public int O;

    public static rf5 h() {
        rf5 rf5Var = new rf5();
        rf5Var.B = Collections.EMPTY_LIST;
        sf5 sf5Var = sf5.Q;
        rf5Var.E = sf5Var;
        rf5Var.K = sf5Var;
        rf5Var.M = sf5Var;
        return rf5Var;
    }

    public final s3 a() {
        sf5 sf5VarG = g();
        if (sf5VarG.b()) {
            return sf5VarG;
        }
        throw new pl7();
    }

    public final Object clone() {
        rf5 rf5VarH = h();
        rf5VarH.j(g());
        return rf5VarH;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b */
    public final ql2 d(rk0 rk0Var, q02 q02Var) throws Throwable {
        Throwable th;
        sf5 sf5Var = null;
        try {
            try {
                sf5.R.getClass();
                j(new sf5(rk0Var, q02Var));
                return this;
            } catch (l83 e) {
                sf5 sf5Var2 = (sf5) e.x;
                try {
                    throw e;
                } catch (Throwable th2) {
                    th = th2;
                    sf5Var = sf5Var2;
                    if (sf5Var != null) {
                        j(sf5Var);
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            if (sf5Var != null) {
                j(sf5Var);
            }
            throw th;
        }
    }

    public final /* bridge */ /* synthetic */ ql2 e(xl2 xl2Var) {
        j((sf5) xl2Var);
        return this;
    }

    public final sf5 g() {
        sf5 sf5Var = new sf5(this);
        int i = this.A;
        if ((i & 1) == 1) {
            this.B = Collections.unmodifiableList(this.B);
            this.A &= -2;
        }
        sf5Var.A = this.B;
        int i2 = (i & 2) != 2 ? 0 : 1;
        sf5Var.B = this.C;
        if ((i & 4) == 4) {
            i2 |= 2;
        }
        sf5Var.C = this.D;
        if ((i & 8) == 8) {
            i2 |= 4;
        }
        sf5Var.D = this.E;
        if ((i & 16) == 16) {
            i2 |= 8;
        }
        sf5Var.E = this.F;
        if ((i & 32) == 32) {
            i2 |= 16;
        }
        sf5Var.F = this.G;
        if ((i & 64) == 64) {
            i2 |= 32;
        }
        sf5Var.G = this.H;
        if ((i & 128) == 128) {
            i2 |= 64;
        }
        sf5Var.H = this.I;
        if ((i & 256) == 256) {
            i2 |= 128;
        }
        sf5Var.I = this.J;
        if ((i & 512) == 512) {
            i2 |= 256;
        }
        sf5Var.J = this.K;
        if ((i & 1024) == 1024) {
            i2 |= 512;
        }
        sf5Var.K = this.L;
        if ((i & 2048) == 2048) {
            i2 |= 1024;
        }
        sf5Var.L = this.M;
        if ((i & 4096) == 4096) {
            i2 |= 2048;
        }
        sf5Var.M = this.N;
        if ((i & 8192) == 8192) {
            i2 |= 4096;
        }
        sf5Var.N = this.O;
        sf5Var.z = i2;
        return sf5Var;
    }

    public final rf5 j(sf5 sf5Var) {
        sf5 sf5Var2;
        sf5 sf5Var3;
        sf5 sf5Var4;
        sf5 sf5Var5 = sf5.Q;
        if (sf5Var == sf5Var5) {
            return this;
        }
        if (!sf5Var.A.isEmpty()) {
            if (this.B.isEmpty()) {
                this.B = sf5Var.A;
                this.A &= -2;
            } else {
                if ((this.A & 1) != 1) {
                    this.B = new ArrayList(this.B);
                    this.A |= 1;
                }
                this.B.addAll(sf5Var.A);
            }
        }
        int i = sf5Var.z;
        if ((i & 1) == 1) {
            boolean z = sf5Var.B;
            this.A |= 2;
            this.C = z;
        }
        if ((i & 2) == 2) {
            int i2 = sf5Var.C;
            this.A |= 4;
            this.D = i2;
        }
        if ((i & 4) == 4) {
            sf5 sf5Var6 = sf5Var.D;
            if ((this.A & 8) != 8 || (sf5Var4 = this.E) == sf5Var5) {
                this.E = sf5Var6;
            } else {
                rf5 rf5VarR = sf5.r(sf5Var4);
                rf5VarR.j(sf5Var6);
                this.E = rf5VarR.g();
            }
            this.A |= 8;
        }
        if ((sf5Var.z & 8) == 8) {
            int i3 = sf5Var.E;
            this.A |= 16;
            this.F = i3;
        }
        if (sf5Var.p()) {
            int i4 = sf5Var.F;
            this.A |= 32;
            this.G = i4;
        }
        int i5 = sf5Var.z;
        if ((i5 & 32) == 32) {
            int i6 = sf5Var.G;
            this.A |= 64;
            this.H = i6;
        }
        if ((i5 & 64) == 64) {
            int i7 = sf5Var.H;
            this.A |= 128;
            this.I = i7;
        }
        if ((i5 & 128) == 128) {
            int i8 = sf5Var.I;
            this.A |= 256;
            this.J = i8;
        }
        if ((i5 & 256) == 256) {
            sf5 sf5Var7 = sf5Var.J;
            if ((this.A & 512) != 512 || (sf5Var3 = this.K) == sf5Var5) {
                this.K = sf5Var7;
            } else {
                rf5 rf5VarR2 = sf5.r(sf5Var3);
                rf5VarR2.j(sf5Var7);
                this.K = rf5VarR2.g();
            }
            this.A |= 512;
        }
        int i9 = sf5Var.z;
        if ((i9 & 512) == 512) {
            int i10 = sf5Var.K;
            this.A |= 1024;
            this.L = i10;
        }
        if ((i9 & 1024) == 1024) {
            sf5 sf5Var8 = sf5Var.L;
            if ((this.A & 2048) != 2048 || (sf5Var2 = this.M) == sf5Var5) {
                this.M = sf5Var8;
            } else {
                rf5 rf5VarR3 = sf5.r(sf5Var2);
                rf5VarR3.j(sf5Var8);
                this.M = rf5VarR3.g();
            }
            this.A |= 2048;
        }
        int i11 = sf5Var.z;
        if ((i11 & 2048) == 2048) {
            int i12 = sf5Var.M;
            this.A |= 4096;
            this.N = i12;
        }
        if ((i11 & 4096) == 4096) {
            int i13 = sf5Var.N;
            this.A |= 8192;
            this.O = i13;
        }
        f(sf5Var);
        ((ql2) this).x = ((ql2) this).x.b(sf5Var.y);
        return this;
    }
}
