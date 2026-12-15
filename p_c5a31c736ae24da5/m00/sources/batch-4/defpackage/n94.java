package defpackage;

import android.util.Pair;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class n94 implements g94, xm1 {
    public final p94 x;
    public final /* synthetic */ q94 y;

    public n94(q94 q94Var, p94 p94Var) {
        this.y = q94Var;
        this.x = p94Var;
    }

    @Override // defpackage.xm1
    public final void K(int i, z84 z84Var) {
        Pair pairA = a(i, z84Var);
        if (pairA != null) {
            ((p57) this.y.j).c(new l94(this, pairA, 0));
        }
    }

    public final void P(int i, z84 z84Var, au3 au3Var, b64 b64Var, int i2) {
        Pair pairA = a(i, z84Var);
        if (pairA != null) {
            ((p57) this.y.j).c(new s74(this, pairA, au3Var, b64Var, i2));
        }
    }

    public final Pair a(int i, z84 z84Var) {
        z84 z84VarA;
        p94 p94Var = this.x;
        z84 z84Var2 = null;
        if (z84Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= p94Var.c.size()) {
                    z84VarA = null;
                    break;
                }
                if (((z84) p94Var.c.get(i2)).d == z84Var.d) {
                    Object obj = z84Var.a;
                    Object obj2 = p94Var.b;
                    int i3 = r75.n;
                    z84VarA = z84Var.a(Pair.create(obj2, obj));
                    break;
                }
                i2++;
            }
            if (z84VarA == null) {
                return null;
            }
            z84Var2 = z84VarA;
        }
        return Pair.create(Integer.valueOf(i + p94Var.d), z84Var2);
    }

    @Override // defpackage.xm1
    public final void h(int i, z84 z84Var, Exception exc) {
        Pair pairA = a(i, z84Var);
        if (pairA != null) {
            ((p57) this.y.j).c(new cs(this, pairA, exc, 17));
        }
    }

    public final void i(int i, z84 z84Var, b64 b64Var) {
        Pair pairA = a(i, z84Var);
        if (pairA != null) {
            ((p57) this.y.j).c(new j94(this, pairA, b64Var, 1));
        }
    }

    public final void j(int i, z84 z84Var, b64 b64Var) {
        Pair pairA = a(i, z84Var);
        if (pairA != null) {
            ((p57) this.y.j).c(new j94(this, pairA, b64Var, 0));
        }
    }

    @Override // defpackage.xm1
    public final void m(int i, z84 z84Var, int i2) {
        Pair pairA = a(i, z84Var);
        if (pairA != null) {
            ((p57) this.y.j).c(new th(this, pairA, i2, 6));
        }
    }

    public final void r(int i, z84 z84Var, au3 au3Var, b64 b64Var) {
        Pair pairA = a(i, z84Var);
        if (pairA != null) {
            ((p57) this.y.j).c(new k94(this, pairA, au3Var, b64Var, 0));
        }
    }

    @Override // defpackage.xm1
    public final void t(int i, z84 z84Var, s9 s9Var) {
        Pair pairA = a(i, z84Var);
        if (pairA != null) {
            ((p57) this.y.j).c(new cs(this, pairA, s9Var, 16));
        }
    }

    public final void v(int i, z84 z84Var, au3 au3Var, b64 b64Var) {
        Pair pairA = a(i, z84Var);
        if (pairA != null) {
            ((p57) this.y.j).c(new k94(this, pairA, au3Var, b64Var, 1));
        }
    }

    public final void x(int i, z84 z84Var, final au3 au3Var, final b64 b64Var, final IOException iOException, final boolean z) {
        final Pair pairA = a(i, z84Var);
        if (pairA != null) {
            ((p57) this.y.j).c(new Runnable() { // from class: m94
                @Override // java.lang.Runnable
                public final void run() {
                    y61 y61Var = (y61) this.x.y.i;
                    Pair pair = pairA;
                    y61Var.x(((Integer) pair.first).intValue(), (z84) pair.second, au3Var, b64Var, iOException, z);
                }
            });
        }
    }

    @Override // defpackage.xm1
    public final void z(int i, z84 z84Var) {
        Pair pairA = a(i, z84Var);
        if (pairA != null) {
            ((p57) this.y.j).c(new l94(this, pairA, 1));
        }
    }
}
