package defpackage;

import java.io.Closeable;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b17 implements Closeable {
    public int A;
    public int B;
    public final FileInputStream x;
    public final Charset y;
    public byte[] z;

    public b17(FileInputStream fileInputStream, Charset charset) {
        if (charset == null) {
            throw null;
        }
        if (!charset.equals(qq7.a)) {
            p70.s("Unsupported encoding");
            throw null;
        }
        this.x = fileInputStream;
        this.y = charset;
        this.z = new byte[8192];
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.x) {
            try {
                if (this.z != null) {
                    this.z = null;
                    this.x.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0040 */
    public final String e() {
        int i;
        synchronized (this.x) {
            try {
                byte[] bArr = this.z;
                if (bArr == null) {
                    throw new IOException("LineReader is closed");
                }
                if (this.A >= this.B) {
                    int i2 = this.x.read(bArr, 0, bArr.length);
                    if (i2 == -1) {
                        throw new EOFException();
                    }
                    this.A = 0;
                    this.B = i2;
                }
                for (int i3 = this.A; i3 != this.B; i3++) {
                    byte[] bArr2 = this.z;
                    if (bArr2[i3] == 10) {
                        int i4 = this.A;
                        if (i3 != i4) {
                            i = i3 - 1;
                            if (bArr2[i] != 13) {
                                i = i3;
                            }
                        } else {
                            i = i3;
                        }
                        String str = new String(bArr2, i4, i - i4, this.y.name());
                        this.A = i3 + 1;
                        return str;
                    }
                }
                a17 a17Var = new a17(this, (this.B - this.A) + 80);
                while (true) {
                    byte[] bArr3 = this.z;
                    int i5 = this.A;
                    a17Var.write(bArr3, i5, this.B - i5);
                    this.B = -1;
                    FileInputStream fileInputStream = this.x;
                    byte[] bArr4 = this.z;
                    int i6 = fileInputStream.read(bArr4, 0, bArr4.length);
                    if (i6 == -1) {
                        throw new EOFException();
                    }
                    this.A = 0;
                    this.B = i6;
                    for (int i7 = 0; i7 != this.B; i7++) {
                        byte[] bArr5 = this.z;
                        if (bArr5[i7] == 10) {
                            int i8 = this.A;
                            if (i7 != i8) {
                                a17Var.write(bArr5, i8, i7 - i8);
                            }
                            this.A = i7 + 1;
                            return a17Var.toString();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
