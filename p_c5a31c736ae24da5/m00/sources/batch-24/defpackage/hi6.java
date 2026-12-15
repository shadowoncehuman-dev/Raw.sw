package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class hi6 {
    public final byte[] a;
    public int b;
    public int c;
    public boolean d;
    public final boolean e;
    public hi6 f;
    public hi6 g;

    public hi6(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        bArr.getClass();
        this.a = bArr;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = z2;
    }

    public final hi6 a() {
        hi6 hi6Var = this.f;
        if (hi6Var == this) {
            hi6Var = null;
        }
        hi6 hi6Var2 = this.g;
        hi6Var2.getClass();
        hi6Var2.f = this.f;
        hi6 hi6Var3 = this.f;
        hi6Var3.getClass();
        hi6Var3.g = this.g;
        this.f = null;
        this.g = null;
        return hi6Var;
    }

    public final void b(hi6 hi6Var) {
        hi6Var.getClass();
        hi6Var.g = this;
        hi6Var.f = this.f;
        hi6 hi6Var2 = this.f;
        hi6Var2.getClass();
        hi6Var2.g = hi6Var;
        this.f = hi6Var;
    }

    public final hi6 c() {
        this.d = true;
        return new hi6(this.a, this.b, this.c, true, false);
    }

    public final void d(hi6 hi6Var, int i) {
        hi6Var.getClass();
        byte[] bArr = hi6Var.a;
        if (!hi6Var.e) {
            a66.m("only owner can write");
            return;
        }
        int i2 = hi6Var.c;
        int i3 = i2 + i;
        if (i3 > 8192) {
            if (hi6Var.d) {
                a66.i();
                return;
            }
            int i4 = hi6Var.b;
            if (i3 - i4 > 8192) {
                a66.i();
                return;
            } else {
                zk.U(bArr, bArr, 0, i4, i2);
                hi6Var.c -= hi6Var.b;
                hi6Var.b = 0;
            }
        }
        int i5 = hi6Var.c;
        int i6 = this.b;
        zk.U(this.a, bArr, i5, i6, i6 + i);
        hi6Var.c += i;
        this.b += i;
    }

    public hi6() {
        this.a = new byte[8192];
        this.e = true;
        this.d = false;
    }
}
