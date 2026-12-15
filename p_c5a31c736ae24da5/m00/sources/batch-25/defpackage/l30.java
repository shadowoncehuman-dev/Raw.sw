package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class l30 extends za5 {
    public static final l30 c = new l30(n30.a);

    public final int h(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        zArr.getClass();
        return zArr.length;
    }

    public final void j(ho0 ho0Var, int i, Object obj) {
        k30 k30Var = (k30) obj;
        k30Var.getClass();
        boolean zW = ho0Var.w(((za5) this).b, i);
        xa5.c(k30Var);
        boolean[] zArr = k30Var.a;
        int i2 = k30Var.b;
        k30Var.b = i2 + 1;
        zArr[i2] = zW;
    }

    public final Object k(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        zArr.getClass();
        k30 k30Var = new k30();
        k30Var.a = zArr;
        k30Var.b = zArr.length;
        k30Var.b(10);
        return k30Var;
    }

    public final Object n() {
        return new boolean[0];
    }

    public final void o(io0 io0Var, Object obj, int i) {
        boolean[] zArr = (boolean[]) obj;
        io0Var.getClass();
        zArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            io0Var.m(((za5) this).b, i2, zArr[i2]);
        }
    }
}
