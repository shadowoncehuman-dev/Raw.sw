package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class z70 extends za5 {
    public static final z70 c = new z70(m80.a);

    public final int h(Object obj) {
        byte[] bArr = (byte[]) obj;
        bArr.getClass();
        return bArr.length;
    }

    public final void j(ho0 ho0Var, int i, Object obj) {
        u70 u70Var = (u70) obj;
        u70Var.getClass();
        byte bL = ho0Var.l(((za5) this).b, i);
        xa5.c(u70Var);
        byte[] bArr = u70Var.a;
        int i2 = u70Var.b;
        u70Var.b = i2 + 1;
        bArr[i2] = bL;
    }

    public final Object k(Object obj) {
        byte[] bArr = (byte[]) obj;
        bArr.getClass();
        u70 u70Var = new u70();
        u70Var.a = bArr;
        u70Var.b = bArr.length;
        u70Var.b(10);
        return u70Var;
    }

    public final Object n() {
        return new byte[0];
    }

    public final void o(io0 io0Var, Object obj, int i) {
        byte[] bArr = (byte[]) obj;
        io0Var.getClass();
        bArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            io0Var.q(((za5) this).b, i2, bArr[i2]);
        }
    }
}
