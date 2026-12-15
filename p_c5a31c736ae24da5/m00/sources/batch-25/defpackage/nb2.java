package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class nb2 extends za5 {
    public static final nb2 c = new nb2(pb2.a);

    public final int h(Object obj) {
        float[] fArr = (float[]) obj;
        fArr.getClass();
        return fArr.length;
    }

    public final void j(ho0 ho0Var, int i, Object obj) {
        mb2 mb2Var = (mb2) obj;
        mb2Var.getClass();
        float fJ = ho0Var.j(((za5) this).b, i);
        xa5.c(mb2Var);
        float[] fArr = mb2Var.a;
        int i2 = mb2Var.b;
        mb2Var.b = i2 + 1;
        fArr[i2] = fJ;
    }

    public final Object k(Object obj) {
        float[] fArr = (float[]) obj;
        fArr.getClass();
        mb2 mb2Var = new mb2();
        mb2Var.a = fArr;
        mb2Var.b = fArr.length;
        mb2Var.b(10);
        return mb2Var;
    }

    public final Object n() {
        return new float[0];
    }

    public final void o(io0 io0Var, Object obj, int i) {
        float[] fArr = (float[]) obj;
        io0Var.getClass();
        fArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            io0Var.s(((za5) this).b, i2, fArr[i2]);
        }
    }
}
