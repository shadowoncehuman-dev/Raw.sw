package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class rc1 extends or3 {
    public static final byte[] B = new byte[0];
    public int A;
    public final int z;

    public rc1(InputStream inputStream, int i, int i2) {
        super(inputStream, i2);
        if (i <= 0) {
            if (i < 0) {
                p70.s("negative lengths not allowed");
                throw null;
            }
            e();
        }
        this.z = i;
        this.A = i;
    }

    public final byte[] i() throws IOException {
        int i = this.A;
        if (i == 0) {
            return B;
        }
        int i2 = this.y;
        if (i >= i2) {
            throw new IOException("corrupted stream - out of bounds length found: " + this.A + " >= " + i2);
        }
        byte[] bArr = new byte[i];
        int iE = i - ek8.E(this.x, bArr, i);
        this.A = iE;
        if (iE == 0) {
            e();
            return bArr;
        }
        p70.c(this.z, this.A);
        return null;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.A;
        if (i3 == 0) {
            return -1;
        }
        int i4 = this.x.read(bArr, i, Math.min(i2, i3));
        if (i4 < 0) {
            p70.c(this.z, this.A);
            return 0;
        }
        int i5 = this.A - i4;
        this.A = i5;
        if (i5 == 0) {
            e();
        }
        return i4;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (this.A == 0) {
            return -1;
        }
        int i = this.x.read();
        if (i < 0) {
            p70.c(this.z, this.A);
            return 0;
        }
        int i2 = this.A - 1;
        this.A = i2;
        if (i2 == 0) {
            e();
        }
        return i;
    }
}
