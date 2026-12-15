package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ij4 extends fj4 {
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ ij4(int i, int i2, int i3) {
        this.b = i3;
        this.c = i;
        this.d = i2;
    }

    public final void a(pj4 pj4Var) {
        int i = this.b;
        int i2 = this.d;
        int i3 = this.c;
        pj4Var.getClass();
        switch (i) {
            case 0:
                pj4Var.b(i3, i2);
                break;
            case 1:
                pj4Var.c(i3, i2);
                break;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                pj4Var.e(i3, i2);
                break;
            default:
                pj4Var.f(i3, i2);
                break;
        }
    }
}
