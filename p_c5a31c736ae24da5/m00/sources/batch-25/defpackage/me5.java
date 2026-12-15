package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class me5 extends tl2 {
    public int A;
    public int B;
    public List C;
    public List D;
    public List E;
    public List F;

    public static me5 h() {
        me5 me5Var = new me5();
        me5Var.B = 6;
        List list = Collections.EMPTY_LIST;
        me5Var.C = list;
        me5Var.D = list;
        me5Var.E = list;
        me5Var.F = list;
        return me5Var;
    }

    public final s3 a() {
        ne5 ne5VarG = g();
        if (ne5VarG.b()) {
            return ne5VarG;
        }
        throw new pl7();
    }

    public final Object clone() {
        me5 me5VarH = h();
        me5VarH.j(g());
        return me5VarH;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b */
    public final ql2 d(rk0 rk0Var, q02 q02Var) throws Throwable {
        Throwable th;
        ne5 ne5Var = null;
        try {
            try {
                ne5.I.getClass();
                j(new ne5(rk0Var, q02Var));
                return this;
            } catch (l83 e) {
                ne5 ne5Var2 = (ne5) e.x;
                try {
                    throw e;
                } catch (Throwable th2) {
                    th = th2;
                    ne5Var = ne5Var2;
                    if (ne5Var != null) {
                        j(ne5Var);
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            if (ne5Var != null) {
                j(ne5Var);
            }
            throw th;
        }
    }

    public final /* bridge */ /* synthetic */ ql2 e(xl2 xl2Var) {
        j((ne5) xl2Var);
        return this;
    }

    public final ne5 g() {
        ne5 ne5Var = new ne5(this);
        int i = this.A;
        int i2 = (i & 1) != 1 ? 0 : 1;
        ne5Var.A = this.B;
        if ((i & 2) == 2) {
            this.C = Collections.unmodifiableList(this.C);
            this.A &= -3;
        }
        ne5Var.B = this.C;
        if ((this.A & 4) == 4) {
            this.D = Collections.unmodifiableList(this.D);
            this.A &= -5;
        }
        ne5Var.C = this.D;
        if ((this.A & 8) == 8) {
            this.E = Collections.unmodifiableList(this.E);
            this.A &= -9;
        }
        ne5Var.D = this.E;
        if ((this.A & 16) == 16) {
            this.F = Collections.unmodifiableList(this.F);
            this.A &= -17;
        }
        ne5Var.E = this.F;
        ne5Var.z = i2;
        return ne5Var;
    }

    public final void j(ne5 ne5Var) {
        if (ne5Var == ne5.H) {
            return;
        }
        if ((ne5Var.z & 1) == 1) {
            int i = ne5Var.A;
            this.A = 1 | this.A;
            this.B = i;
        }
        if (!ne5Var.B.isEmpty()) {
            if (this.C.isEmpty()) {
                this.C = ne5Var.B;
                this.A &= -3;
            } else {
                if ((this.A & 2) != 2) {
                    this.C = new ArrayList(this.C);
                    this.A |= 2;
                }
                this.C.addAll(ne5Var.B);
            }
        }
        if (!ne5Var.C.isEmpty()) {
            if (this.D.isEmpty()) {
                this.D = ne5Var.C;
                this.A &= -5;
            } else {
                if ((this.A & 4) != 4) {
                    this.D = new ArrayList(this.D);
                    this.A |= 4;
                }
                this.D.addAll(ne5Var.C);
            }
        }
        if (!ne5Var.D.isEmpty()) {
            if (this.E.isEmpty()) {
                this.E = ne5Var.D;
                this.A &= -9;
            } else {
                if ((this.A & 8) != 8) {
                    this.E = new ArrayList(this.E);
                    this.A |= 8;
                }
                this.E.addAll(ne5Var.D);
            }
        }
        if (!ne5Var.E.isEmpty()) {
            if (this.F.isEmpty()) {
                this.F = ne5Var.E;
                this.A &= -17;
            } else {
                if ((this.A & 16) != 16) {
                    this.F = new ArrayList(this.F);
                    this.A |= 16;
                }
                this.F.addAll(ne5Var.E);
            }
        }
        f(ne5Var);
        ((ql2) this).x = ((ql2) this).x.b(ne5Var.y);
    }
}
