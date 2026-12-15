package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class we5 extends ql2 implements rc4 {
    public int A;
    public xe5 B;
    public sf5 C;
    public int D;
    public List E;
    public List F;
    public int y;
    public int z;

    public static we5 g() {
        we5 we5Var = new we5();
        we5Var.B = xe5.TRUE;
        we5Var.C = sf5.Q;
        List list = Collections.EMPTY_LIST;
        we5Var.E = list;
        we5Var.F = list;
        return we5Var;
    }

    public final s3 a() {
        ye5 ye5VarF = f();
        if (ye5VarF.b()) {
            return ye5VarF;
        }
        throw new pl7();
    }

    public final Object clone() {
        we5 we5VarG = g();
        we5VarG.h(f());
        return we5VarG;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b */
    public final ql2 d(rk0 rk0Var, q02 q02Var) throws Throwable {
        Throwable th;
        ye5 ye5Var = null;
        try {
            try {
                ye5.J.getClass();
                h(new ye5(rk0Var, q02Var));
                return this;
            } catch (l83 e) {
                ye5 ye5Var2 = (ye5) e.x;
                try {
                    throw e;
                } catch (Throwable th2) {
                    th = th2;
                    ye5Var = ye5Var2;
                    if (ye5Var != null) {
                        h(ye5Var);
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            if (ye5Var != null) {
                h(ye5Var);
            }
            throw th;
        }
    }

    public final /* bridge */ /* synthetic */ ql2 e(xl2 xl2Var) {
        h((ye5) xl2Var);
        return this;
    }

    public final ye5 f() {
        ye5 ye5Var = new ye5(this);
        int i = this.y;
        int i2 = (i & 1) != 1 ? 0 : 1;
        ye5Var.z = this.z;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        ye5Var.A = this.A;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        ye5Var.B = this.B;
        if ((i & 8) == 8) {
            i2 |= 8;
        }
        ye5Var.C = this.C;
        if ((i & 16) == 16) {
            i2 |= 16;
        }
        ye5Var.D = this.D;
        if ((i & 32) == 32) {
            this.E = Collections.unmodifiableList(this.E);
            this.y &= -33;
        }
        ye5Var.E = this.E;
        if ((this.y & 64) == 64) {
            this.F = Collections.unmodifiableList(this.F);
            this.y &= -65;
        }
        ye5Var.F = this.F;
        ye5Var.y = i2;
        return ye5Var;
    }

    public final void h(ye5 ye5Var) {
        sf5 sf5Var;
        if (ye5Var == ye5.I) {
            return;
        }
        int i = ye5Var.y;
        if ((i & 1) == 1) {
            int i2 = ye5Var.z;
            this.y = 1 | this.y;
            this.z = i2;
        }
        if ((i & 2) == 2) {
            int i3 = ye5Var.A;
            this.y = 2 | this.y;
            this.A = i3;
        }
        if ((i & 4) == 4) {
            xe5 xe5Var = ye5Var.B;
            xe5Var.getClass();
            this.y = 4 | this.y;
            this.B = xe5Var;
        }
        if ((ye5Var.y & 8) == 8) {
            sf5 sf5Var2 = ye5Var.C;
            if ((this.y & 8) != 8 || (sf5Var = this.C) == sf5.Q) {
                this.C = sf5Var2;
            } else {
                rf5 rf5VarR = sf5.r(sf5Var);
                rf5VarR.j(sf5Var2);
                this.C = rf5VarR.g();
            }
            this.y |= 8;
        }
        if ((ye5Var.y & 16) == 16) {
            int i4 = ye5Var.D;
            this.y = 16 | this.y;
            this.D = i4;
        }
        if (!ye5Var.E.isEmpty()) {
            if (this.E.isEmpty()) {
                this.E = ye5Var.E;
                this.y &= -33;
            } else {
                if ((this.y & 32) != 32) {
                    this.E = new ArrayList(this.E);
                    this.y |= 32;
                }
                this.E.addAll(ye5Var.E);
            }
        }
        if (!ye5Var.F.isEmpty()) {
            if (this.F.isEmpty()) {
                this.F = ye5Var.F;
                this.y &= -65;
            } else {
                if ((this.y & 64) != 64) {
                    this.F = new ArrayList(this.F);
                    this.y |= 64;
                }
                this.F.addAll(ye5Var.F);
            }
        }
        ((ql2) this).x = ((ql2) this).x.b(ye5Var.x);
    }
}
