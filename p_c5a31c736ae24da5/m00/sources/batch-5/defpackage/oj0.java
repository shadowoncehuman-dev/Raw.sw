package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class oj0 implements tc6 {
    public final tc6 x;
    public boolean y;
    public final /* synthetic */ pj0 z;

    public oj0(pj0 pj0Var, tc6 tc6Var) {
        this.z = pj0Var;
        this.x = tc6Var;
    }

    public final void b() {
        this.x.b();
    }

    public final boolean h() {
        return !this.z.a() && this.x.h();
    }

    public final int l(long j) {
        if (this.z.a()) {
            return -3;
        }
        return this.x.l(j);
    }

    public final int o(d68 d68Var, i61 i61Var, int i) {
        pj0 pj0Var = this.z;
        if (pj0Var.a()) {
            return -3;
        }
        if (this.y) {
            ((w50) i61Var).y = 4;
            return -4;
        }
        long jS = pj0Var.s();
        int iO = this.x.o(d68Var, i61Var, i);
        if (iO != -5) {
            long j = pj0Var.D;
            if (j == Long.MIN_VALUE || ((iO != -4 || i61Var.D < j) && !(iO == -3 && jS == Long.MIN_VALUE && !i61Var.C))) {
                return iO;
            }
            i61Var.x();
            ((w50) i61Var).y = 4;
            this.y = true;
            return -4;
        }
        ue2 ue2Var = (ue2) d68Var.z;
        ue2Var.getClass();
        int i2 = ue2Var.J;
        int i3 = ue2Var.I;
        if (i3 == 0 && i2 == 0) {
            return -5;
        }
        if (pj0Var.C != 0) {
            i3 = 0;
        }
        if (pj0Var.D != Long.MIN_VALUE) {
            i2 = 0;
        }
        te2 te2VarA = ue2Var.a();
        te2VarA.H = i3;
        te2VarA.I = i2;
        d68Var.z = new ue2(te2VarA);
        return -5;
    }
}
