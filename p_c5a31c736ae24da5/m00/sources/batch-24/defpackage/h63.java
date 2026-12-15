package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h63 extends za5 {
    public static final h63 c = new h63(m63.a);

    @Override // defpackage.j1
    public final int h(Object obj) {
        int[] iArr = (int[]) obj;
        iArr.getClass();
        return iArr.length;
    }

    @Override // defpackage.el0, defpackage.j1
    public final void j(ho0 ho0Var, int i, Object obj) {
        g63 g63Var = (g63) obj;
        g63Var.getClass();
        int iR = ho0Var.r(this.b, i);
        g63Var.b(g63Var.d() + 1);
        int[] iArr = g63Var.a;
        int i2 = g63Var.b;
        g63Var.b = i2 + 1;
        iArr[i2] = iR;
    }

    @Override // defpackage.j1
    public final Object k(Object obj) {
        int[] iArr = (int[]) obj;
        iArr.getClass();
        g63 g63Var = new g63();
        g63Var.a = iArr;
        g63Var.b = iArr.length;
        g63Var.b(10);
        return g63Var;
    }

    @Override // defpackage.za5
    public final Object n() {
        return new int[0];
    }

    @Override // defpackage.za5
    public final void o(io0 io0Var, Object obj, int i) {
        int[] iArr = (int[]) obj;
        io0Var.getClass();
        iArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            io0Var.u(i2, iArr[i2], this.b);
        }
    }
}
