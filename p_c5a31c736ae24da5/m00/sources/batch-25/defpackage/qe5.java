package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class qe5 extends ql2 implements rc4 {
    public List A;
    public ye5 B;
    public se5 C;
    public int y;
    public re5 z;

    public static qe5 g() {
        qe5 qe5Var = new qe5();
        qe5Var.z = re5.RETURNS_CONSTANT;
        qe5Var.A = Collections.EMPTY_LIST;
        qe5Var.B = ye5.I;
        qe5Var.C = se5.AT_MOST_ONCE;
        return qe5Var;
    }

    public final s3 a() {
        te5 te5VarF = f();
        if (te5VarF.b()) {
            return te5VarF;
        }
        throw new pl7();
    }

    public final Object clone() {
        qe5 qe5VarG = g();
        qe5VarG.h(f());
        return qe5VarG;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b */
    public final ql2 d(rk0 rk0Var, q02 q02Var) throws Throwable {
        Throwable th;
        te5 te5Var = null;
        try {
            try {
                te5.G.getClass();
                h(new te5(rk0Var, q02Var));
                return this;
            } catch (l83 e) {
                te5 te5Var2 = (te5) e.x;
                try {
                    throw e;
                } catch (Throwable th2) {
                    th = th2;
                    te5Var = te5Var2;
                    if (te5Var != null) {
                        h(te5Var);
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            if (te5Var != null) {
                h(te5Var);
            }
            throw th;
        }
    }

    public final /* bridge */ /* synthetic */ ql2 e(xl2 xl2Var) {
        h((te5) xl2Var);
        return this;
    }

    public final te5 f() {
        te5 te5Var = new te5(this);
        int i = this.y;
        int i2 = (i & 1) != 1 ? 0 : 1;
        te5Var.z = this.z;
        if ((i & 2) == 2) {
            this.A = Collections.unmodifiableList(this.A);
            this.y &= -3;
        }
        te5Var.A = this.A;
        if ((i & 4) == 4) {
            i2 |= 2;
        }
        te5Var.B = this.B;
        if ((i & 8) == 8) {
            i2 |= 4;
        }
        te5Var.C = this.C;
        te5Var.y = i2;
        return te5Var;
    }

    public final void h(te5 te5Var) {
        ye5 ye5Var;
        if (te5Var == te5.F) {
            return;
        }
        if ((te5Var.y & 1) == 1) {
            re5 re5Var = te5Var.z;
            re5Var.getClass();
            this.y = 1 | this.y;
            this.z = re5Var;
        }
        if (!te5Var.A.isEmpty()) {
            if (this.A.isEmpty()) {
                this.A = te5Var.A;
                this.y &= -3;
            } else {
                if ((this.y & 2) != 2) {
                    this.A = new ArrayList(this.A);
                    this.y |= 2;
                }
                this.A.addAll(te5Var.A);
            }
        }
        if ((te5Var.y & 2) == 2) {
            ye5 ye5Var2 = te5Var.B;
            if ((this.y & 4) != 4 || (ye5Var = this.B) == ye5.I) {
                this.B = ye5Var2;
            } else {
                we5 we5VarG = we5.g();
                we5VarG.h(ye5Var);
                we5VarG.h(ye5Var2);
                this.B = we5VarG.f();
            }
            this.y |= 4;
        }
        if ((te5Var.y & 4) == 4) {
            se5 se5Var = te5Var.C;
            se5Var.getClass();
            this.y |= 8;
            this.C = se5Var;
        }
        ((ql2) this).x = ((ql2) this).x.b(te5Var.x);
    }
}
