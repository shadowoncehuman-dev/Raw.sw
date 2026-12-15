package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kj4 extends fj4 {
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ kj4(int i, int i2) {
        this.b = i2;
        this.c = i;
    }

    public final void a(pj4 pj4Var) {
        int i = this.b;
        int i2 = this.c;
        pj4Var.getClass();
        switch (i) {
            case 0:
                pj4Var.b.remove(i2);
                pj4Var.d.remove(i2);
                break;
            case 1:
                pj4Var.g(i2);
                break;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                pj4Var.h(i2);
                break;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                rb rbVar = (rb) pj4Var.b.get(i2);
                if (rbVar != null && !(rbVar instanceof zd5)) {
                    jf4.p("Animated node connected to view [?] should be of type PropsAnimatedNode");
                }
                break;
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                pj4Var.r(i2);
                break;
            default:
                pj4Var.t(i2);
                break;
        }
    }
}
