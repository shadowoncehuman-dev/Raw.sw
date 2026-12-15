package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ii1 implements pd7 {
    public final byte[] a = new byte[4096];

    @Override // defpackage.pd7
    public final void b(y05 y05Var, int i, int i2) {
        y05Var.O(i);
    }

    @Override // defpackage.pd7
    public final int c(o21 o21Var, int i, boolean z) {
        byte[] bArr = this.a;
        int i2 = o21Var.read(bArr, 0, Math.min(bArr.length, i));
        if (i2 != -1) {
            return i2;
        }
        if (z) {
            return -1;
        }
        p70.p();
        return 0;
    }

    @Override // defpackage.pd7
    public final void g(ue2 ue2Var) {
    }

    @Override // defpackage.pd7
    public final void a(long j, int i, int i2, int i3, od7 od7Var) {
    }
}
