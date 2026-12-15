package io.sentry;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class z1 implements c2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ k2 y;

    public /* synthetic */ z1(i2 i2Var, k2 k2Var) {
        this.x = 1;
        this.y = k2Var;
    }

    public final Object a() {
        int i = this.x;
        k2 k2Var = this.y;
        switch (i) {
            case 0:
                return k2Var.nextString();
            case 1:
                double dNextDouble = k2Var.nextDouble();
                int i2 = (int) dNextDouble;
                return ((double) i2) == dNextDouble ? Integer.valueOf(i2) : Double.valueOf(dNextDouble);
            default:
                return Boolean.valueOf(k2Var.p());
        }
    }

    public /* synthetic */ z1(k2 k2Var, int i) {
        this.x = i;
        this.y = k2Var;
    }
}
