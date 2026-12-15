package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ff5 extends tl2 {
    public int A;
    public nf5 B;
    public mf5 C;
    public ef5 D;
    public List E;

    public static ff5 h() {
        ff5 ff5Var = new ff5();
        ff5Var.B = nf5.B;
        ff5Var.C = mf5.B;
        ff5Var.D = ef5.H;
        ff5Var.E = Collections.EMPTY_LIST;
        return ff5Var;
    }

    @Override // defpackage.ql2
    public final s3 a() {
        gf5 gf5VarG = g();
        if (gf5VarG.b()) {
            return gf5VarG;
        }
        throw new pl7();
    }

    public final Object clone() {
        ff5 ff5VarH = h();
        ff5VarH.j(g());
        return ff5VarH;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b */
    @Override // defpackage.ql2
    public final ql2 d(rk0 rk0Var, q02 q02Var) throws Throwable {
        Throwable th;
        gf5 gf5Var = null;
        try {
            try {
                gf5.H.getClass();
                j(new gf5(rk0Var, q02Var));
                return this;
            } catch (l83 e) {
                gf5 gf5Var2 = (gf5) e.x;
                try {
                    throw e;
                } catch (Throwable th2) {
                    th = th2;
                    gf5Var = gf5Var2;
                    if (gf5Var != null) {
                        j(gf5Var);
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            if (gf5Var != null) {
                j(gf5Var);
            }
            throw th;
        }
    }

    @Override // defpackage.ql2
    public final /* bridge */ /* synthetic */ ql2 e(xl2 xl2Var) {
        j((gf5) xl2Var);
        return this;
    }

    public final gf5 g() {
        gf5 gf5Var = new gf5(this);
        int i = this.A;
        int i2 = (i & 1) != 1 ? 0 : 1;
        gf5Var.A = this.B;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        gf5Var.B = this.C;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        gf5Var.C = this.D;
        if ((i & 8) == 8) {
            this.E = Collections.unmodifiableList(this.E);
            this.A &= -9;
        }
        gf5Var.D = this.E;
        gf5Var.z = i2;
        return gf5Var;
    }

    public final void j(gf5 gf5Var) {
        ef5 ef5Var;
        mf5 mf5Var;
        nf5 nf5Var;
        if (gf5Var == gf5.G) {
            return;
        }
        if ((gf5Var.z & 1) == 1) {
            nf5 nf5Var2 = gf5Var.A;
            if ((this.A & 1) != 1 || (nf5Var = this.B) == nf5.B) {
                this.B = nf5Var2;
            } else {
                oe5 oe5Var = new oe5(3);
                oe5Var.A = cq3.y;
                oe5Var.m(nf5Var);
                oe5Var.m(nf5Var2);
                this.B = oe5Var.h();
            }
            this.A |= 1;
        }
        if ((gf5Var.z & 2) == 2) {
            mf5 mf5Var2 = gf5Var.B;
            if ((this.A & 2) != 2 || (mf5Var = this.C) == mf5.B) {
                this.C = mf5Var2;
            } else {
                oe5 oe5Var2 = new oe5(1);
                oe5Var2.A = Collections.EMPTY_LIST;
                oe5Var2.l(mf5Var);
                oe5Var2.l(mf5Var2);
                this.C = oe5Var2.g();
            }
            this.A |= 2;
        }
        if ((gf5Var.z & 4) == 4) {
            ef5 ef5Var2 = gf5Var.C;
            if ((this.A & 4) != 4 || (ef5Var = this.D) == ef5.H) {
                this.D = ef5Var2;
            } else {
                df5 df5VarH = df5.h();
                df5VarH.j(ef5Var);
                df5VarH.j(ef5Var2);
                this.D = df5VarH.g();
            }
            this.A |= 4;
        }
        if (!gf5Var.D.isEmpty()) {
            if (this.E.isEmpty()) {
                this.E = gf5Var.D;
                this.A &= -9;
            } else {
                if ((this.A & 8) != 8) {
                    this.E = new ArrayList(this.E);
                    this.A |= 8;
                }
                this.E.addAll(gf5Var.D);
            }
        }
        f(gf5Var);
        this.x = this.x.b(gf5Var.y);
    }
}
