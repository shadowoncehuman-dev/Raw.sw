package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class yj7 extends za5 {
    public static final yj7 c = new yj7(zj7.a);

    public final int h(Object obj) {
        return ((wj7) obj).x.length;
    }

    public final void j(ho0 ho0Var, int i, Object obj) {
        xj7 xj7Var = (xj7) obj;
        xj7Var.getClass();
        int iN = ho0Var.e(((za5) this).b, i).n();
        xa5.c(xj7Var);
        int[] iArr = xj7Var.a;
        int i2 = xj7Var.b;
        xj7Var.b = i2 + 1;
        iArr[i2] = iN;
    }

    public final Object k(Object obj) {
        int[] iArr = ((wj7) obj).x;
        xj7 xj7Var = new xj7();
        xj7Var.a = iArr;
        xj7Var.b = iArr.length;
        xj7Var.b(10);
        return xj7Var;
    }

    public final Object n() {
        return new wj7(new int[0]);
    }

    public final void o(io0 io0Var, Object obj, int i) {
        int[] iArr = ((wj7) obj).x;
        io0Var.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            io0Var.A(((za5) this).b, i2).x(iArr[i2]);
        }
    }
}
