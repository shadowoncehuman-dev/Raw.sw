package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yu implements a12 {
    public final /* synthetic */ int a;
    public final y05 b;
    public final oq6 c;

    public yu(int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = new y05(4);
                this.c = new oq6(-1, -1, "image/webp");
                break;
            default:
                this.b = new y05(4);
                this.c = new oq6(-1, -1, "image/avif");
                break;
        }
    }

    public final void a() {
        int i = this.a;
    }

    public final int b(b12 b12Var, ka2 ka2Var) {
        switch (this.a) {
            case 0:
                break;
        }
        return this.c.b(b12Var, ka2Var);
    }

    public final boolean c(b12 b12Var) {
        int i = this.a;
        y05 y05Var = this.b;
        switch (i) {
            case 0:
                q81 q81Var = (q81) b12Var;
                q81Var.a(4, false);
                y05Var.K(4);
                q81Var.h(y05Var.a, 0, 4, false);
                if (y05Var.C() == 1718909296) {
                    y05Var.K(4);
                    q81Var.h(y05Var.a, 0, 4, false);
                    if (y05Var.C() == 1635150182) {
                        return true;
                    }
                }
                return false;
            default:
                y05Var.K(4);
                q81 q81Var2 = (q81) b12Var;
                q81Var2.h(y05Var.a, 0, 4, false);
                if (y05Var.C() == 1380533830) {
                    q81Var2.a(4, false);
                    y05Var.K(4);
                    q81Var2.h(y05Var.a, 0, 4, false);
                    if (y05Var.C() == 1464156752) {
                        return true;
                    }
                }
                return false;
        }
    }

    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                this.c.d(j, j2);
                break;
            default:
                this.c.d(j, j2);
                break;
        }
    }

    public final void f(c12 c12Var) {
        int i = this.a;
        oq6 oq6Var = this.c;
        switch (i) {
            case 0:
                oq6Var.f(c12Var);
                break;
            default:
                oq6Var.f(c12Var);
                break;
        }
    }

    private final void g() {
    }

    private final void h() {
    }
}
