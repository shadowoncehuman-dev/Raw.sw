package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ue5 extends tl2 {
    public int A;
    public int B;
    public List C;

    public final s3 a() {
        ve5 ve5VarG = g();
        if (ve5VarG.b()) {
            return ve5VarG;
        }
        throw new pl7();
    }

    public final Object clone() {
        ue5 ue5Var = new ue5();
        ue5Var.C = Collections.EMPTY_LIST;
        ue5Var.h(g());
        return ue5Var;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b */
    public final ql2 d(rk0 rk0Var, q02 q02Var) throws Throwable {
        Throwable th;
        ve5 ve5Var = null;
        try {
            try {
                ve5.F.getClass();
                h(new ve5(rk0Var, q02Var));
                return this;
            } catch (l83 e) {
                ve5 ve5Var2 = (ve5) e.x;
                try {
                    throw e;
                } catch (Throwable th2) {
                    th = th2;
                    ve5Var = ve5Var2;
                    if (ve5Var != null) {
                        h(ve5Var);
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            if (ve5Var != null) {
                h(ve5Var);
            }
            throw th;
        }
    }

    public final /* bridge */ /* synthetic */ ql2 e(xl2 xl2Var) {
        h((ve5) xl2Var);
        return this;
    }

    public final ve5 g() {
        ve5 ve5Var = new ve5(this);
        int i = this.A;
        int i2 = (i & 1) != 1 ? 0 : 1;
        ve5Var.A = this.B;
        if ((i & 2) == 2) {
            this.C = Collections.unmodifiableList(this.C);
            this.A &= -3;
        }
        ve5Var.B = this.C;
        ve5Var.z = i2;
        return ve5Var;
    }

    public final void h(ve5 ve5Var) {
        if (ve5Var == ve5.E) {
            return;
        }
        if ((ve5Var.z & 1) == 1) {
            int i = ve5Var.A;
            this.A = 1 | this.A;
            this.B = i;
        }
        if (!ve5Var.B.isEmpty()) {
            if (this.C.isEmpty()) {
                this.C = ve5Var.B;
                this.A &= -3;
            } else {
                if ((this.A & 2) != 2) {
                    this.C = new ArrayList(this.C);
                    this.A |= 2;
                }
                this.C.addAll(ve5Var.B);
            }
        }
        f(ve5Var);
        ((ql2) this).x = ((ql2) this).x.b(ve5Var.y);
    }
}
