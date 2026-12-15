package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class lj7 extends za5 {
    public static final lj7 c = new lj7(mj7.a);

    public final int h(Object obj) {
        return ((jj7) obj).x.length;
    }

    public final void j(ho0 ho0Var, int i, Object obj) {
        kj7 kj7Var = (kj7) obj;
        kj7Var.getClass();
        byte bX = ho0Var.e(((za5) this).b, i).x();
        xa5.c(kj7Var);
        byte[] bArr = kj7Var.a;
        int i2 = kj7Var.b;
        kj7Var.b = i2 + 1;
        bArr[i2] = bX;
    }

    public final Object k(Object obj) {
        byte[] bArr = ((jj7) obj).x;
        kj7 kj7Var = new kj7();
        kj7Var.a = bArr;
        kj7Var.b = bArr.length;
        kj7Var.b(10);
        return kj7Var;
    }

    public final Object n() {
        return new jj7(new byte[0]);
    }

    public final void o(io0 io0Var, Object obj, int i) {
        byte[] bArr = ((jj7) obj).x;
        io0Var.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            io0Var.A(((za5) this).b, i2).j(bArr[i2]);
        }
    }
}
