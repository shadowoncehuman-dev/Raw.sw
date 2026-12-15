package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class df0 extends za5 {
    public static final df0 c = new df0(nf0.a);

    @Override // defpackage.j1
    public final int h(Object obj) {
        char[] cArr = (char[]) obj;
        cArr.getClass();
        return cArr.length;
    }

    @Override // defpackage.el0, defpackage.j1
    public final void j(ho0 ho0Var, int i, Object obj) {
        bf0 bf0Var = (bf0) obj;
        bf0Var.getClass();
        char cI = ho0Var.i(this.b, i);
        bf0Var.b(bf0Var.d() + 1);
        char[] cArr = bf0Var.a;
        int i2 = bf0Var.b;
        bf0Var.b = i2 + 1;
        cArr[i2] = cI;
    }

    @Override // defpackage.j1
    public final Object k(Object obj) {
        char[] cArr = (char[]) obj;
        cArr.getClass();
        bf0 bf0Var = new bf0();
        bf0Var.a = cArr;
        bf0Var.b = cArr.length;
        bf0Var.b(10);
        return bf0Var;
    }

    @Override // defpackage.za5
    public final Object n() {
        return new char[0];
    }

    @Override // defpackage.za5
    public final void o(io0 io0Var, Object obj, int i) {
        char[] cArr = (char[]) obj;
        io0Var.getClass();
        cArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            io0Var.w(this.b, i2, cArr[i2]);
        }
    }
}
