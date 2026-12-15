package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class cl8 extends el8 {
    public final int A;

    public cl8(byte[] bArr, int i) {
        super(bArr);
        el8.f(0, i, bArr.length);
        this.A = i;
    }

    @Override // defpackage.el8
    public final byte a(int i) {
        int i2 = this.A;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.y[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(dr0.m(new StringBuilder(String.valueOf(i).length() + 11), "Index < 0: ", i));
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 18 + String.valueOf(i2).length());
        sb.append("Index > length: ");
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        throw new ArrayIndexOutOfBoundsException(sb.toString());
    }

    @Override // defpackage.el8
    public final byte b(int i) {
        return this.y[i];
    }

    @Override // defpackage.el8
    public final int c() {
        return this.A;
    }
}
