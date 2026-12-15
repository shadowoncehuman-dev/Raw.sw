package defpackage;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f77 extends FilterInputStream {
    public final byte[] x;
    public int y;
    public int z;

    public f77(InputStream inputStream, byte[] bArr) {
        super(inputStream);
        this.x = bArr;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void mark(int i) {
        if (((FilterInputStream) this).in.markSupported()) {
            super.mark(i);
            this.z = this.y;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3;
        bArr.getClass();
        int i4 = ((FilterInputStream) this).in.read(bArr, i, i2);
        if (i4 != -1) {
            return i4;
        }
        int i5 = 0;
        if (i2 == 0) {
            return 0;
        }
        while (i5 < i2) {
            int i6 = this.y;
            byte[] bArr2 = this.x;
            if (i6 >= bArr2.length) {
                i3 = -1;
            } else {
                this.y = i6 + 1;
                i3 = bArr2[i6] & 255;
            }
            if (i3 == -1) {
                break;
            }
            bArr[i + i5] = (byte) i3;
            i5++;
        }
        if (i5 > 0) {
            return i5;
        }
        return -1;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void reset() throws IOException {
        if (!((FilterInputStream) this).in.markSupported()) {
            c82.l("mark is not supported");
        } else {
            ((FilterInputStream) this).in.reset();
            this.y = this.z;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) {
        bArr.getClass();
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        int i = ((FilterInputStream) this).in.read();
        if (i != -1) {
            return i;
        }
        int i2 = this.y;
        byte[] bArr = this.x;
        if (i2 >= bArr.length) {
            return -1;
        }
        this.y = i2 + 1;
        return bArr[i2] & 255;
    }
}
