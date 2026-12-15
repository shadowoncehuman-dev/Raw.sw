package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zk1 extends za5 {
    public static final zk1 c = new zk1(dl1.a);

    public final int h(Object obj) {
        double[] dArr = (double[]) obj;
        dArr.getClass();
        return dArr.length;
    }

    public final void j(ho0 ho0Var, int i, Object obj) {
        yk1 yk1Var = (yk1) obj;
        yk1Var.getClass();
        double dY = ho0Var.y(((za5) this).b, i);
        xa5.c(yk1Var);
        double[] dArr = yk1Var.a;
        int i2 = yk1Var.b;
        yk1Var.b = i2 + 1;
        dArr[i2] = dY;
    }

    public final Object k(Object obj) {
        double[] dArr = (double[]) obj;
        dArr.getClass();
        yk1 yk1Var = new yk1();
        yk1Var.a = dArr;
        yk1Var.b = dArr.length;
        yk1Var.b(10);
        return yk1Var;
    }

    public final Object n() {
        return new double[0];
    }

    public final void o(io0 io0Var, Object obj, int i) {
        double[] dArr = (double[]) obj;
        io0Var.getClass();
        dArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            io0Var.p(((za5) this).b, i2, dArr[i2]);
        }
    }
}
