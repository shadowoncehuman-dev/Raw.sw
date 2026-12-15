package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class vg3 extends ql2 implements rc4 {
    public List A;
    public int y;
    public List z;

    public final s3 a() {
        zg3 zg3VarF = f();
        zg3VarF.b();
        return zg3VarF;
    }

    public final Object clone() {
        vg3 vg3Var = new vg3();
        List list = Collections.EMPTY_LIST;
        vg3Var.z = list;
        vg3Var.A = list;
        vg3Var.g(f());
        return vg3Var;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b */
    public final ql2 d(rk0 rk0Var, q02 q02Var) throws Throwable {
        Throwable th;
        zg3 zg3Var = null;
        try {
            try {
                zg3.E.getClass();
                g(new zg3(rk0Var, q02Var));
                return this;
            } catch (l83 e) {
                zg3 zg3Var2 = (zg3) e.x;
                try {
                    throw e;
                } catch (Throwable th2) {
                    th = th2;
                    zg3Var = zg3Var2;
                    if (zg3Var != null) {
                        g(zg3Var);
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            if (zg3Var != null) {
                g(zg3Var);
            }
            throw th;
        }
    }

    public final /* bridge */ /* synthetic */ ql2 e(xl2 xl2Var) {
        g((zg3) xl2Var);
        return this;
    }

    public final zg3 f() {
        zg3 zg3Var = new zg3(this);
        if ((this.y & 1) == 1) {
            this.z = Collections.unmodifiableList(this.z);
            this.y &= -2;
        }
        zg3Var.y = this.z;
        if ((this.y & 2) == 2) {
            this.A = Collections.unmodifiableList(this.A);
            this.y &= -3;
        }
        zg3Var.z = this.A;
        return zg3Var;
    }

    public final void g(zg3 zg3Var) {
        if (zg3Var == zg3.D) {
            return;
        }
        if (!zg3Var.y.isEmpty()) {
            if (this.z.isEmpty()) {
                this.z = zg3Var.y;
                this.y &= -2;
            } else {
                if ((this.y & 1) != 1) {
                    this.z = new ArrayList(this.z);
                    this.y |= 1;
                }
                this.z.addAll(zg3Var.y);
            }
        }
        if (!zg3Var.z.isEmpty()) {
            if (this.A.isEmpty()) {
                this.A = zg3Var.z;
                this.y &= -3;
            } else {
                if ((this.y & 2) != 2) {
                    this.A = new ArrayList(this.A);
                    this.y |= 2;
                }
                this.A.addAll(zg3Var.z);
            }
        }
        ((ql2) this).x = ((ql2) this).x.b(zg3Var.x);
    }
}
