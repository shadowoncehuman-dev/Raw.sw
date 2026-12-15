package defpackage;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o60 extends OutputStream {
    public int A;
    public final FileOutputStream x;
    public byte[] y;
    public final c71 z;

    public o60(FileOutputStream fileOutputStream, c71 c71Var) {
        this.x = fileOutputStream;
        this.z = c71Var;
        this.y = (byte[]) c71Var.h(65536, byte[].class);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        FileOutputStream fileOutputStream = this.x;
        try {
            flush();
            fileOutputStream.close();
            byte[] bArr = this.y;
            if (bArr != null) {
                this.z.m(bArr);
                this.y = null;
            }
        } catch (Throwable th) {
            fileOutputStream.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        int i = this.A;
        FileOutputStream fileOutputStream = this.x;
        if (i > 0) {
            fileOutputStream.write(this.y, 0, i);
            this.A = 0;
        }
        fileOutputStream.flush();
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        do {
            int i4 = i2 - i3;
            int i5 = i + i3;
            int i6 = this.A;
            FileOutputStream fileOutputStream = this.x;
            if (i6 == 0 && i4 >= this.y.length) {
                fileOutputStream.write(bArr, i5, i4);
                return;
            }
            int iMin = Math.min(i4, this.y.length - i6);
            System.arraycopy(bArr, i5, this.y, this.A, iMin);
            int i7 = this.A + iMin;
            this.A = i7;
            i3 += iMin;
            byte[] bArr2 = this.y;
            if (i7 == bArr2.length && i7 > 0) {
                fileOutputStream.write(bArr2, 0, i7);
                this.A = 0;
            }
        } while (i3 < i2);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public final void write(int i) throws IOException {
        byte[] bArr = this.y;
        int i2 = this.A;
        int i3 = i2 + 1;
        this.A = i3;
        bArr[i2] = (byte) i;
        if (i3 != bArr.length || i3 <= 0) {
            return;
        }
        this.x.write(bArr, 0, i3);
        this.A = 0;
    }
}
