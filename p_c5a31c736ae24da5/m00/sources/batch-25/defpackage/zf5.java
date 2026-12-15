package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zf5 extends tl2 {
    public int A;
    public int B;
    public int C;
    public sf5 D;
    public int E;
    public sf5 F;
    public int G;
    public List H;
    public ee5 I;

    public static zf5 h() {
        zf5 zf5Var = new zf5();
        sf5 sf5Var = sf5.Q;
        zf5Var.D = sf5Var;
        zf5Var.F = sf5Var;
        zf5Var.H = Collections.EMPTY_LIST;
        zf5Var.I = ee5.M;
        return zf5Var;
    }

    public final s3 a() {
        ag5 ag5VarG = g();
        if (ag5VarG.b()) {
            return ag5VarG;
        }
        throw new pl7();
    }

    public final Object clone() {
        zf5 zf5VarH = h();
        zf5VarH.j(g());
        return zf5VarH;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b */
    public final ql2 d(rk0 rk0Var, q02 q02Var) throws Throwable {
        Throwable th;
        ag5 ag5Var = null;
        try {
            try {
                ag5.L.getClass();
                j(new ag5(rk0Var, q02Var));
                return this;
            } catch (l83 e) {
                ag5 ag5Var2 = (ag5) e.x;
                try {
                    throw e;
                } catch (Throwable th2) {
                    th = th2;
                    ag5Var = ag5Var2;
                    if (ag5Var != null) {
                        j(ag5Var);
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            if (ag5Var != null) {
                j(ag5Var);
            }
            throw th;
        }
    }

    public final /* bridge */ /* synthetic */ ql2 e(xl2 xl2Var) {
        j((ag5) xl2Var);
        return this;
    }

    public final ag5 g() {
        ag5 ag5Var = new ag5(this);
        int i = this.A;
        int i2 = (i & 1) != 1 ? 0 : 1;
        ag5Var.A = this.B;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        ag5Var.B = this.C;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        ag5Var.C = this.D;
        if ((i & 8) == 8) {
            i2 |= 8;
        }
        ag5Var.D = this.E;
        if ((i & 16) == 16) {
            i2 |= 16;
        }
        ag5Var.E = this.F;
        if ((i & 32) == 32) {
            i2 |= 32;
        }
        ag5Var.F = this.G;
        if ((i & 64) == 64) {
            this.H = Collections.unmodifiableList(this.H);
            this.A &= -65;
        }
        ag5Var.G = this.H;
        if ((i & 128) == 128) {
            i2 |= 64;
        }
        ag5Var.H = this.I;
        ag5Var.z = i2;
        return ag5Var;
    }

    public final void j(ag5 ag5Var) {
        ee5 ee5Var;
        sf5 sf5Var;
        sf5 sf5Var2;
        if (ag5Var == ag5.K) {
            return;
        }
        int i = ag5Var.z;
        if ((i & 1) == 1) {
            int i2 = ag5Var.A;
            this.A = 1 | this.A;
            this.B = i2;
        }
        if ((i & 2) == 2) {
            int i3 = ag5Var.B;
            this.A = 2 | this.A;
            this.C = i3;
        }
        if ((i & 4) == 4) {
            sf5 sf5Var3 = ag5Var.C;
            if ((this.A & 4) != 4 || (sf5Var2 = this.D) == sf5.Q) {
                this.D = sf5Var3;
            } else {
                rf5 rf5VarR = sf5.r(sf5Var2);
                rf5VarR.j(sf5Var3);
                this.D = rf5VarR.g();
            }
            this.A |= 4;
        }
        int i4 = ag5Var.z;
        if ((i4 & 8) == 8) {
            int i5 = ag5Var.D;
            this.A = 8 | this.A;
            this.E = i5;
        }
        if ((i4 & 16) == 16) {
            sf5 sf5Var4 = ag5Var.E;
            if ((this.A & 16) != 16 || (sf5Var = this.F) == sf5.Q) {
                this.F = sf5Var4;
            } else {
                rf5 rf5VarR2 = sf5.r(sf5Var);
                rf5VarR2.j(sf5Var4);
                this.F = rf5VarR2.g();
            }
            this.A |= 16;
        }
        if ((ag5Var.z & 32) == 32) {
            int i6 = ag5Var.F;
            this.A = 32 | this.A;
            this.G = i6;
        }
        if (!ag5Var.G.isEmpty()) {
            if (this.H.isEmpty()) {
                this.H = ag5Var.G;
                this.A &= -65;
            } else {
                if ((this.A & 64) != 64) {
                    this.H = new ArrayList(this.H);
                    this.A |= 64;
                }
                this.H.addAll(ag5Var.G);
            }
        }
        if ((ag5Var.z & 64) == 64) {
            ee5 ee5Var2 = ag5Var.H;
            if ((this.A & 128) != 128 || (ee5Var = this.I) == ee5.M) {
                this.I = ee5Var2;
            } else {
                ce5 ce5VarJ = ee5.j(ee5Var);
                ce5VarJ.h(ee5Var2);
                this.I = ce5VarJ.f();
            }
            this.A |= 128;
        }
        f(ag5Var);
        ((ql2) this).x = ((ql2) this).x.b(ag5Var.y);
    }
}
