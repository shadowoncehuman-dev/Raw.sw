package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class wg3 extends ql2 implements rc4 {
    public int A;
    public Object B;
    public xg3 C;
    public List D;
    public List E;
    public int y;
    public int z;

    public static wg3 g() {
        wg3 wg3Var = new wg3();
        wg3Var.z = 1;
        wg3Var.B = "";
        wg3Var.C = xg3.NONE;
        List list = Collections.EMPTY_LIST;
        wg3Var.D = list;
        wg3Var.E = list;
        return wg3Var;
    }

    public final s3 a() {
        yg3 yg3VarF = f();
        yg3VarF.b();
        return yg3VarF;
    }

    public final Object clone() {
        wg3 wg3VarG = g();
        wg3VarG.h(f());
        return wg3VarG;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b */
    public final ql2 d(rk0 rk0Var, q02 q02Var) throws Throwable {
        Throwable th;
        yg3 yg3Var = null;
        try {
            try {
                yg3.K.getClass();
                h(new yg3(rk0Var));
                return this;
            } catch (l83 e) {
                yg3 yg3Var2 = (yg3) e.x;
                try {
                    throw e;
                } catch (Throwable th2) {
                    th = th2;
                    yg3Var = yg3Var2;
                    if (yg3Var != null) {
                        h(yg3Var);
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            if (yg3Var != null) {
                h(yg3Var);
            }
            throw th;
        }
    }

    public final /* bridge */ /* synthetic */ ql2 e(xl2 xl2Var) {
        h((yg3) xl2Var);
        return this;
    }

    public final yg3 f() {
        yg3 yg3Var = new yg3(this);
        int i = this.y;
        int i2 = (i & 1) != 1 ? 0 : 1;
        yg3Var.z = this.z;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        yg3Var.A = this.A;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        yg3Var.B = this.B;
        if ((i & 8) == 8) {
            i2 |= 8;
        }
        yg3Var.C = this.C;
        if ((i & 16) == 16) {
            this.D = Collections.unmodifiableList(this.D);
            this.y &= -17;
        }
        yg3Var.D = this.D;
        if ((this.y & 32) == 32) {
            this.E = Collections.unmodifiableList(this.E);
            this.y &= -33;
        }
        yg3Var.F = this.E;
        yg3Var.y = i2;
        return yg3Var;
    }

    public final void h(yg3 yg3Var) {
        if (yg3Var == yg3.J) {
            return;
        }
        int i = yg3Var.y;
        if ((i & 1) == 1) {
            int i2 = yg3Var.z;
            this.y = 1 | this.y;
            this.z = i2;
        }
        if ((i & 2) == 2) {
            int i3 = yg3Var.A;
            this.y = 2 | this.y;
            this.A = i3;
        }
        if ((i & 4) == 4) {
            this.y |= 4;
            this.B = yg3Var.B;
        }
        if ((i & 8) == 8) {
            xg3 xg3Var = yg3Var.C;
            xg3Var.getClass();
            this.y = 8 | this.y;
            this.C = xg3Var;
        }
        if (!yg3Var.D.isEmpty()) {
            if (this.D.isEmpty()) {
                this.D = yg3Var.D;
                this.y &= -17;
            } else {
                if ((this.y & 16) != 16) {
                    this.D = new ArrayList(this.D);
                    this.y |= 16;
                }
                this.D.addAll(yg3Var.D);
            }
        }
        if (!yg3Var.F.isEmpty()) {
            if (this.E.isEmpty()) {
                this.E = yg3Var.F;
                this.y &= -33;
            } else {
                if ((this.y & 32) != 32) {
                    this.E = new ArrayList(this.E);
                    this.y |= 32;
                }
                this.E.addAll(yg3Var.F);
            }
        }
        ((ql2) this).x = ((ql2) this).x.b(yg3Var.x);
    }
}
