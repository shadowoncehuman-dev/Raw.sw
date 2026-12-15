package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class wo6 extends za5 {
    public static final wo6 c = new wo6(xo6.a);

    public final int h(Object obj) {
        short[] sArr = (short[]) obj;
        sArr.getClass();
        return sArr.length;
    }

    public final void j(ho0 ho0Var, int i, Object obj) {
        vo6 vo6Var = (vo6) obj;
        vo6Var.getClass();
        short sO = ho0Var.o(((za5) this).b, i);
        xa5.c(vo6Var);
        short[] sArr = vo6Var.a;
        int i2 = vo6Var.b;
        vo6Var.b = i2 + 1;
        sArr[i2] = sO;
    }

    public final Object k(Object obj) {
        short[] sArr = (short[]) obj;
        sArr.getClass();
        vo6 vo6Var = new vo6();
        vo6Var.a = sArr;
        vo6Var.b = sArr.length;
        vo6Var.b(10);
        return vo6Var;
    }

    public final Object n() {
        return new short[0];
    }

    public final void o(io0 io0Var, Object obj, int i) {
        short[] sArr = (short[]) obj;
        io0Var.getClass();
        sArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            io0Var.t(((za5) this).b, i2, sArr[i2]);
        }
    }
}
