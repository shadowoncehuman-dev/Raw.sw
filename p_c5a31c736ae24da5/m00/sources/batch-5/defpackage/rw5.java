package defpackage;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rw5 extends FilterInputStream {
    public int A;
    public int B;
    public final c71 C;
    public volatile byte[] x;
    public int y;
    public int z;

    public rw5(InputStream inputStream, c71 c71Var) {
        super(inputStream);
        this.A = -1;
        this.C = c71Var;
        this.x = (byte[]) c71Var.h(65536, byte[].class);
    }

    public static void p() throws IOException {
        throw new IOException("BufferedInputStream is closed");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int available() {
        InputStream inputStream;
        inputStream = ((FilterInputStream) this).in;
        if (this.x == null || inputStream == null) {
            p();
            throw null;
        }
        return (this.y - this.B) + inputStream.available();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.x != null) {
            this.C.m(this.x);
            this.x = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    public final int e(InputStream inputStream, byte[] bArr) throws IOException {
        int i = this.A;
        if (i != -1) {
            int i2 = this.B - i;
            int i3 = this.z;
            if (i2 < i3) {
                if (i == 0 && i3 > bArr.length && this.y == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i3) {
                        i3 = length;
                    }
                    byte[] bArr2 = (byte[]) this.C.h(i3, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.x = bArr2;
                    this.C.m(bArr);
                    bArr = bArr2;
                } else if (i > 0) {
                    System.arraycopy(bArr, i, bArr, 0, bArr.length - i);
                }
                int i4 = this.B - this.A;
                this.B = i4;
                this.A = 0;
                this.y = 0;
                int i5 = inputStream.read(bArr, i4, bArr.length - i4);
                int i6 = this.B;
                if (i5 > 0) {
                    i6 += i5;
                }
                this.y = i6;
                return i5;
            }
        }
        int i7 = inputStream.read(bArr);
        if (i7 > 0) {
            this.A = -1;
            this.B = 0;
            this.y = i7;
        }
        return i7;
    }

    public final synchronized void i() {
        if (this.x != null) {
            this.C.m(this.x);
            this.x = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i) {
        this.z = Math.max(this.z, i);
        this.A = this.B;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read(byte[] bArr, int i, int i2) {
        int i3;
        int i4;
        byte[] bArr2 = this.x;
        if (bArr2 == null) {
            p();
            throw null;
        }
        if (i2 == 0) {
            return 0;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            p();
            throw null;
        }
        int i5 = this.B;
        int i6 = this.y;
        if (i5 < i6) {
            int i7 = i6 - i5;
            if (i7 >= i2) {
                i7 = i2;
            }
            System.arraycopy(bArr2, i5, bArr, i, i7);
            this.B += i7;
            if (i7 == i2 || inputStream.available() == 0) {
                return i7;
            }
            i += i7;
            i3 = i2 - i7;
        } else {
            i3 = i2;
        }
        while (true) {
            if (this.A == -1 && i3 >= bArr2.length) {
                i4 = inputStream.read(bArr, i, i3);
                if (i4 == -1) {
                    return i3 != i2 ? i2 - i3 : -1;
                }
            } else {
                if (e(inputStream, bArr2) == -1) {
                    return i3 != i2 ? i2 - i3 : -1;
                }
                if (bArr2 != this.x && (bArr2 = this.x) == null) {
                    p();
                    throw null;
                }
                int i8 = this.y;
                int i9 = this.B;
                i4 = i8 - i9;
                if (i4 >= i3) {
                    i4 = i3;
                }
                System.arraycopy(bArr2, i9, bArr, i, i4);
                this.B += i4;
            }
            i3 -= i4;
            if (i3 == 0) {
                return i2;
            }
            if (inputStream.available() == 0) {
                return i2 - i3;
            }
            i += i4;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
        if (this.x == null) {
            throw new IOException("Stream is closed");
        }
        int i = this.A;
        if (-1 == i) {
            throw new qw5("Mark has been invalidated, pos: " + this.B + " markLimit: " + this.z);
        }
        this.B = i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized long skip(long j) {
        if (j < 1) {
            return 0L;
        }
        byte[] bArr = this.x;
        if (bArr == null) {
            p();
            throw null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            p();
            throw null;
        }
        int i = this.y;
        int i2 = this.B;
        if (i - i2 >= j) {
            this.B = (int) (((long) i2) + j);
            return j;
        }
        long j2 = ((long) i) - ((long) i2);
        this.B = i;
        if (this.A == -1 || j > this.z) {
            long jSkip = inputStream.skip(j - j2);
            if (jSkip > 0) {
                this.A = -1;
            }
            return j2 + jSkip;
        }
        if (e(inputStream, bArr) == -1) {
            return j2;
        }
        int i3 = this.y;
        int i4 = this.B;
        if (i3 - i4 >= j - j2) {
            this.B = (int) ((((long) i4) + j) - j2);
            return j;
        }
        long j3 = (j2 + ((long) i3)) - ((long) i4);
        this.B = i3;
        return j3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read() {
        byte[] bArr = this.x;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr != null && inputStream != null) {
            if (this.B >= this.y && e(inputStream, bArr) == -1) {
                return -1;
            }
            if (bArr != this.x && (bArr = this.x) == null) {
                p();
                throw null;
            }
            int i = this.y;
            int i2 = this.B;
            if (i - i2 <= 0) {
                return -1;
            }
            this.B = i2 + 1;
            return bArr[i2] & 255;
        }
        p();
        throw null;
    }
}
