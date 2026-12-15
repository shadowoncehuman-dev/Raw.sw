package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class dk7 extends za5 {
    public static final dk7 c = new dk7(ek7.a);

    @Override // defpackage.j1
    public final int h(Object obj) {
        return ((bk7) obj).x.length;
    }

    @Override // defpackage.el0, defpackage.j1
    public final void j(ho0 ho0Var, int i, Object obj) {
        ck7 ck7Var = (ck7) obj;
        ck7Var.getClass();
        long jT = ho0Var.e(this.b, i).t();
        ck7Var.b(ck7Var.d() + 1);
        long[] jArr = ck7Var.a;
        int i2 = ck7Var.b;
        ck7Var.b = i2 + 1;
        jArr[i2] = jT;
    }

    @Override // defpackage.j1
    public final Object k(Object obj) {
        long[] jArr = ((bk7) obj).x;
        ck7 ck7Var = new ck7();
        ck7Var.a = jArr;
        ck7Var.b = jArr.length;
        ck7Var.b(10);
        return ck7Var;
    }

    @Override // defpackage.za5
    public final Object n() {
        return new bk7(new long[0]);
    }

    @Override // defpackage.za5
    public final void o(io0 io0Var, Object obj, int i) {
        long[] jArr = ((bk7) obj).x;
        io0Var.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            io0Var.A(this.b, i2).z(jArr[i2]);
        }
    }
}
