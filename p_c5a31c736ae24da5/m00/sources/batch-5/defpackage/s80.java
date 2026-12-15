package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s80 extends u80 {
    public final int B;
    public final int C;

    public s80(byte[] bArr, int i, int i2) {
        super(bArr);
        u80.b(i, i + i2, bArr.length);
        this.B = i;
        this.C = i2;
    }

    @Override // defpackage.u80
    public final byte a(int i) {
        int i2 = this.C;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.y[this.B + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(pa3.g(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(bv0.f("Index > length: ", i, i2, ", "));
    }

    @Override // defpackage.u80
    public final void d(byte[] bArr, int i) {
        System.arraycopy(this.y, this.B, bArr, 0, i);
    }

    @Override // defpackage.u80
    public final int f() {
        return this.B;
    }

    @Override // defpackage.u80
    public final byte g(int i) {
        return this.y[this.B + i];
    }

    @Override // defpackage.u80
    public final int size() {
        return this.C;
    }
}
