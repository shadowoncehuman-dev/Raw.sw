package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class vf5 extends tl2 {
    public int A;
    public int B;
    public int C;
    public boolean D;
    public wf5 E;
    public List F;
    public List G;

    public static vf5 h() {
        vf5 vf5Var = new vf5();
        vf5Var.E = wf5.INV;
        List list = Collections.EMPTY_LIST;
        vf5Var.F = list;
        vf5Var.G = list;
        return vf5Var;
    }

    public final s3 a() {
        xf5 xf5VarG = g();
        if (xf5VarG.b()) {
            return xf5VarG;
        }
        throw new pl7();
    }

    public final Object clone() {
        vf5 vf5VarH = h();
        vf5VarH.j(g());
        return vf5VarH;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b */
    public final ql2 d(rk0 rk0Var, q02 q02Var) throws Throwable {
        Throwable th;
        xf5 xf5Var = null;
        try {
            try {
                xf5.K.getClass();
                j(new xf5(rk0Var, q02Var));
                return this;
            } catch (l83 e) {
                xf5 xf5Var2 = (xf5) e.x;
                try {
                    throw e;
                } catch (Throwable th2) {
                    th = th2;
                    xf5Var = xf5Var2;
                    if (xf5Var != null) {
                        j(xf5Var);
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            if (xf5Var != null) {
                j(xf5Var);
            }
            throw th;
        }
    }

    public final /* bridge */ /* synthetic */ ql2 e(xl2 xl2Var) {
        j((xf5) xl2Var);
        return this;
    }

    public final xf5 g() {
        xf5 xf5Var = new xf5(this);
        int i = this.A;
        int i2 = (i & 1) != 1 ? 0 : 1;
        xf5Var.A = this.B;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        xf5Var.B = this.C;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        xf5Var.C = this.D;
        if ((i & 8) == 8) {
            i2 |= 8;
        }
        xf5Var.D = this.E;
        if ((i & 16) == 16) {
            this.F = Collections.unmodifiableList(this.F);
            this.A &= -17;
        }
        xf5Var.E = this.F;
        if ((this.A & 32) == 32) {
            this.G = Collections.unmodifiableList(this.G);
            this.A &= -33;
        }
        xf5Var.F = this.G;
        xf5Var.z = i2;
        return xf5Var;
    }

    public final void j(xf5 xf5Var) {
        if (xf5Var == xf5.J) {
            return;
        }
        int i = xf5Var.z;
        if ((i & 1) == 1) {
            int i2 = xf5Var.A;
            this.A = 1 | this.A;
            this.B = i2;
        }
        if ((i & 2) == 2) {
            int i3 = xf5Var.B;
            this.A = 2 | this.A;
            this.C = i3;
        }
        if ((i & 4) == 4) {
            boolean z = xf5Var.C;
            this.A = 4 | this.A;
            this.D = z;
        }
        if ((i & 8) == 8) {
            wf5 wf5Var = xf5Var.D;
            wf5Var.getClass();
            this.A = 8 | this.A;
            this.E = wf5Var;
        }
        if (!xf5Var.E.isEmpty()) {
            if (this.F.isEmpty()) {
                this.F = xf5Var.E;
                this.A &= -17;
            } else {
                if ((this.A & 16) != 16) {
                    this.F = new ArrayList(this.F);
                    this.A |= 16;
                }
                this.F.addAll(xf5Var.E);
            }
        }
        if (!xf5Var.F.isEmpty()) {
            if (this.G.isEmpty()) {
                this.G = xf5Var.F;
                this.A &= -33;
            } else {
                if ((this.A & 32) != 32) {
                    this.G = new ArrayList(this.G);
                    this.A |= 32;
                }
                this.G.addAll(xf5Var.F);
            }
        }
        f(xf5Var);
        ((ql2) this).x = ((ql2) this).x.b(xf5Var.y);
    }
}
