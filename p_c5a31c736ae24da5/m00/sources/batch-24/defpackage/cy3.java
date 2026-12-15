package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class cy3 extends za5 {
    public static final cy3 c = new cy3(jy3.a);

    @Override // defpackage.j1
    public final int h(Object obj) {
        long[] jArr = (long[]) obj;
        jArr.getClass();
        return jArr.length;
    }

    @Override // defpackage.el0, defpackage.j1
    public final void j(ho0 ho0Var, int i, Object obj) {
        by3 by3Var = (by3) obj;
        by3Var.getClass();
        long jB = ho0Var.B(this.b, i);
        by3Var.b(by3Var.d() + 1);
        long[] jArr = by3Var.a;
        int i2 = by3Var.b;
        by3Var.b = i2 + 1;
        jArr[i2] = jB;
    }

    @Override // defpackage.j1
    public final Object k(Object obj) {
        long[] jArr = (long[]) obj;
        jArr.getClass();
        by3 by3Var = new by3();
        by3Var.a = jArr;
        by3Var.b = jArr.length;
        by3Var.b(10);
        return by3Var;
    }

    @Override // defpackage.za5
    public final Object n() {
        return new long[0];
    }

    @Override // defpackage.za5
    public final void o(io0 io0Var, Object obj, int i) {
        long[] jArr = (long[]) obj;
        io0Var.getClass();
        jArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            io0Var.i(this.b, i2, jArr[i2]);
        }
    }
}
