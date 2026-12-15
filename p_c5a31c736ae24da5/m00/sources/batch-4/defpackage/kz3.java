package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class kz3 implements nz3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ oz3 b;
    public final /* synthetic */ float c;

    public /* synthetic */ kz3(oz3 oz3Var, float f, int i) {
        this.a = i;
        this.b = oz3Var;
        this.c = f;
    }

    public final void run() {
        int i = this.a;
        float f = this.c;
        oz3 oz3Var = this.b;
        switch (i) {
            case 0:
                zy3 zy3Var = oz3Var.x;
                if (zy3Var != null) {
                    zz3 zz3Var = oz3Var.y;
                    zz3Var.j(zz3Var.G, le4.f(zy3Var.l, zy3Var.m, f));
                } else {
                    oz3Var.C.add(new kz3(oz3Var, f, 0));
                }
                break;
            case 1:
                zy3 zy3Var2 = oz3Var.x;
                if (zy3Var2 != null) {
                    oz3Var.u((int) le4.f(zy3Var2.l, zy3Var2.m, f));
                } else {
                    oz3Var.C.add(new kz3(oz3Var, f, 1));
                }
                break;
            default:
                oz3Var.w(f);
                break;
        }
    }
}
