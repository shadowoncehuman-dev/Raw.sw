package defpackage;

import android.graphics.Rect;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class v38 {
    public final h48 a;
    public n53[] b;
    public final Rect[][] c;
    public final Rect[][] d;

    public v38(h48 h48Var) {
        this.c = new Rect[10][];
        this.d = new Rect[10][];
        this.a = h48Var;
        c(h48Var);
    }

    public final void a() {
        n53[] n53VarArr = this.b;
        if (n53VarArr != null) {
            n53 n53VarH = n53VarArr[0];
            n53 n53VarH2 = n53VarArr[1];
            h48 h48Var = this.a;
            if (n53VarH2 == null) {
                n53VarH2 = h48Var.a.h(2);
            }
            if (n53VarH == null) {
                n53VarH = h48Var.a.h(1);
            }
            h(n53.a(n53VarH, n53VarH2));
            n53 n53Var = this.b[ak4.p(16)];
            if (n53Var != null) {
                g(n53Var);
            }
            n53 n53Var2 = this.b[ak4.p(32)];
            if (n53Var2 != null) {
                e(n53Var2);
            }
            n53 n53Var3 = this.b[ak4.p(64)];
            if (n53Var3 != null) {
                i(n53Var3);
            }
        }
    }

    public abstract h48 b();

    public void c(h48 h48Var) {
        for (int i = 1; i <= 512; i <<= 1) {
            List listE = h48Var.a.e(i);
            int iP = ak4.p(i);
            this.c[iP] = (Rect[]) listE.toArray(new Rect[listE.size()]);
            if (i != 8) {
                List listF = h48Var.a.f(i);
                this.d[iP] = (Rect[]) listF.toArray(new Rect[listF.size()]);
            }
        }
    }

    public void d(int i, n53 n53Var) {
        if (this.b == null) {
            this.b = new n53[10];
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.b[ak4.p(i2)] = n53Var;
            }
        }
    }

    public abstract void f(n53 n53Var);

    public abstract void h(n53 n53Var);

    public v38() {
        this(new h48());
    }

    public void e(n53 n53Var) {
    }

    public void g(n53 n53Var) {
    }

    public void i(n53 n53Var) {
    }
}
