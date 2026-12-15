package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class df5 extends tl2 {
    public int A;
    public List B;
    public List C;
    public List D;
    public yf5 E;
    public fg5 F;

    public static df5 h() {
        df5 df5Var = new df5();
        List list = Collections.EMPTY_LIST;
        df5Var.B = list;
        df5Var.C = list;
        df5Var.D = list;
        df5Var.E = yf5.D;
        df5Var.F = fg5.B;
        return df5Var;
    }

    @Override // defpackage.ql2
    public final s3 a() {
        ef5 ef5VarG = g();
        if (ef5VarG.b()) {
            return ef5VarG;
        }
        throw new pl7();
    }

    public final Object clone() {
        df5 df5VarH = h();
        df5VarH.j(g());
        return df5VarH;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b */
    @Override // defpackage.ql2
    public final ql2 d(rk0 rk0Var, q02 q02Var) throws Throwable {
        Throwable th;
        ef5 ef5Var = null;
        try {
            try {
                ef5.I.getClass();
                j(new ef5(rk0Var, q02Var));
                return this;
            } catch (l83 e) {
                ef5 ef5Var2 = (ef5) e.x;
                try {
                    throw e;
                } catch (Throwable th2) {
                    th = th2;
                    ef5Var = ef5Var2;
                    if (ef5Var != null) {
                        j(ef5Var);
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            if (ef5Var != null) {
                j(ef5Var);
            }
            throw th;
        }
    }

    @Override // defpackage.ql2
    public final /* bridge */ /* synthetic */ ql2 e(xl2 xl2Var) {
        j((ef5) xl2Var);
        return this;
    }

    public final ef5 g() {
        ef5 ef5Var = new ef5(this);
        int i = this.A;
        if ((i & 1) == 1) {
            this.B = Collections.unmodifiableList(this.B);
            this.A &= -2;
        }
        ef5Var.A = this.B;
        if ((this.A & 2) == 2) {
            this.C = Collections.unmodifiableList(this.C);
            this.A &= -3;
        }
        ef5Var.B = this.C;
        if ((this.A & 4) == 4) {
            this.D = Collections.unmodifiableList(this.D);
            this.A &= -5;
        }
        ef5Var.C = this.D;
        int i2 = (i & 8) != 8 ? 0 : 1;
        ef5Var.D = this.E;
        if ((i & 16) == 16) {
            i2 |= 2;
        }
        ef5Var.E = this.F;
        ef5Var.z = i2;
        return ef5Var;
    }

    public final void j(ef5 ef5Var) {
        fg5 fg5Var;
        yf5 yf5Var;
        if (ef5Var == ef5.H) {
            return;
        }
        if (!ef5Var.A.isEmpty()) {
            if (this.B.isEmpty()) {
                this.B = ef5Var.A;
                this.A &= -2;
            } else {
                if ((this.A & 1) != 1) {
                    this.B = new ArrayList(this.B);
                    this.A |= 1;
                }
                this.B.addAll(ef5Var.A);
            }
        }
        if (!ef5Var.B.isEmpty()) {
            if (this.C.isEmpty()) {
                this.C = ef5Var.B;
                this.A &= -3;
            } else {
                if ((this.A & 2) != 2) {
                    this.C = new ArrayList(this.C);
                    this.A |= 2;
                }
                this.C.addAll(ef5Var.B);
            }
        }
        if (!ef5Var.C.isEmpty()) {
            if (this.D.isEmpty()) {
                this.D = ef5Var.C;
                this.A &= -5;
            } else {
                if ((this.A & 4) != 4) {
                    this.D = new ArrayList(this.D);
                    this.A |= 4;
                }
                this.D.addAll(ef5Var.C);
            }
        }
        if ((ef5Var.z & 1) == 1) {
            yf5 yf5Var2 = ef5Var.D;
            if ((this.A & 8) != 8 || (yf5Var = this.E) == yf5.D) {
                this.E = yf5Var2;
            } else {
                ge5 ge5VarI = yf5.i(yf5Var);
                ge5VarI.k(yf5Var2);
                this.E = ge5VarI.g();
            }
            this.A |= 8;
        }
        if ((ef5Var.z & 2) == 2) {
            fg5 fg5Var2 = ef5Var.E;
            if ((this.A & 16) != 16 || (fg5Var = this.F) == fg5.B) {
                this.F = fg5Var2;
            } else {
                oe5 oe5Var = new oe5(2);
                oe5Var.A = Collections.EMPTY_LIST;
                oe5Var.n(fg5Var);
                oe5Var.n(fg5Var2);
                this.F = oe5Var.j();
            }
            this.A |= 16;
        }
        f(ef5Var);
        this.x = this.x.b(ef5Var.y);
    }
}
