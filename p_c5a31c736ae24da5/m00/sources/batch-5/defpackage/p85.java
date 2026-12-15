package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class p85 extends InputStream {
    public int A = 0;
    public int B = 0;
    public boolean C = false;
    public final InputStream x;
    public final byte[] y;
    public final e46 z;

    public p85(InputStream inputStream, byte[] bArr, e46 e46Var) {
        this.x = inputStream;
        this.y = bArr;
        this.z = e46Var;
    }

    @Override // java.io.InputStream
    public final int available() {
        q58.w(this.B <= this.A);
        e();
        return this.x.available() + (this.A - this.B);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.C) {
            return;
        }
        this.C = true;
        this.z.c(this.y);
        super.close();
    }

    public final void e() {
        if (this.C) {
            c82.l("stream already closed");
        }
    }

    public final void finalize() throws Throwable {
        if (!this.C) {
            g12.g("PooledByteInputStream", "Finalized without closing");
            close();
        }
        super.finalize();
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        q58.w(this.B <= this.A);
        e();
        int i3 = this.B;
        int i4 = this.A;
        byte[] bArr2 = this.y;
        if (i3 >= i4) {
            int i5 = this.x.read(bArr2);
            if (i5 <= 0) {
                return -1;
            }
            this.A = i5;
            this.B = 0;
        }
        int iMin = Math.min(this.A - this.B, i2);
        System.arraycopy(bArr2, this.B, bArr, i, iMin);
        this.B += iMin;
        return iMin;
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        q58.w(this.B <= this.A);
        e();
        int i = this.A;
        int i2 = this.B;
        long j2 = i - i2;
        if (j2 >= j) {
            this.B = (int) (((long) i2) + j);
            return j;
        }
        this.B = i;
        return this.x.skip(j - j2) + j2;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        q58.w(this.B <= this.A);
        e();
        int i = this.B;
        int i2 = this.A;
        byte[] bArr = this.y;
        if (i >= i2) {
            int i3 = this.x.read(bArr);
            if (i3 <= 0) {
                return -1;
            }
            this.A = i3;
            this.B = 0;
        }
        int i4 = this.B;
        this.B = i4 + 1;
        return bArr[i4] & 255;
    }
}
