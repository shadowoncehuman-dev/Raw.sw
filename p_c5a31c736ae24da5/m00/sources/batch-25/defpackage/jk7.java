package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class jk7 extends za5 {
    public static final jk7 c = new jk7(kk7.a);

    public final int h(Object obj) {
        return ((hk7) obj).x.length;
    }

    public final void j(ho0 ho0Var, int i, Object obj) {
        ik7 ik7Var = (ik7) obj;
        ik7Var.getClass();
        short sZ = ho0Var.e(((za5) this).b, i).z();
        xa5.c(ik7Var);
        short[] sArr = ik7Var.a;
        int i2 = ik7Var.b;
        ik7Var.b = i2 + 1;
        sArr[i2] = sZ;
    }

    public final Object k(Object obj) {
        short[] sArr = ((hk7) obj).x;
        ik7 ik7Var = new ik7();
        ik7Var.a = sArr;
        ik7Var.b = sArr.length;
        ik7Var.b(10);
        return ik7Var;
    }

    public final Object n() {
        return new hk7(new short[0]);
    }

    public final void o(io0 io0Var, Object obj, int i) {
        short[] sArr = ((hk7) obj).x;
        io0Var.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            io0Var.A(((za5) this).b, i2).h(sArr[i2]);
        }
    }
}
