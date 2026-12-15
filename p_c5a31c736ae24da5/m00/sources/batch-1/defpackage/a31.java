package defpackage;

import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a31 extends InputStream {
    public final w21 x;
    public final f31 y;
    public boolean A = false;
    public boolean B = false;
    public final byte[] z = new byte[1];

    public a31(w21 w21Var, f31 f31Var) {
        this.x = w21Var;
        this.y = f31Var;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.B) {
            return;
        }
        this.x.close();
        this.B = true;
    }

    public final void e() {
        if (this.A) {
            return;
        }
        this.x.e(this.y);
        this.A = true;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        t78.s(!this.B);
        e();
        int i3 = this.x.read(bArr, i, i2);
        if (i3 == -1) {
            return -1;
        }
        return i3;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = this.z;
        if (read(bArr, 0, bArr.length) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }
}
