package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class m50 extends InputStream {
    public final lz6 A;
    public final byte[] x;
    public int y;
    public int z;

    public m50(InputStream inputStream) throws IOException {
        lz6 lz6Var = new lz6();
        this.A = lz6Var;
        if (inputStream == null) {
            p70.s("source is null");
            throw null;
        }
        this.x = new byte[16384];
        this.y = 0;
        this.z = 0;
        try {
            lz6.a(lz6Var, inputStream);
        } catch (n50 e) {
            throw new IOException("Brotli decoder initialization failed", e);
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        lz6 lz6Var = this.A;
        int i = lz6Var.a;
        if (i == 0) {
            a66.m("State MUST be initialized");
            return;
        }
        if (i == 11) {
            return;
        }
        lz6Var.a = 11;
        z00 z00Var = lz6Var.c;
        InputStream inputStream = z00Var.d;
        z00Var.d = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        lz6 lz6Var = this.A;
        if (i < 0) {
            p70.s(pa3.g(i, "Bad offset: "));
            return 0;
        }
        if (i2 < 0) {
            p70.s(pa3.g(i2, "Bad length: "));
            return 0;
        }
        int i3 = i + i2;
        if (i3 > bArr.length) {
            StringBuilder sbL = d37.l("Buffer overflow: ", i3, " > ");
            sbL.append(bArr.length);
            throw new IllegalArgumentException(sbL.toString());
        }
        if (i2 == 0) {
            return 0;
        }
        int iMax = Math.max(this.y - this.z, 0);
        if (iMax != 0) {
            iMax = Math.min(iMax, i2);
            System.arraycopy(this.x, this.z, bArr, i, iMax);
            this.z += iMax;
            i += iMax;
            i2 -= iMax;
            if (i2 == 0) {
                return iMax;
            }
        }
        try {
            lz6Var.Y = bArr;
            lz6Var.T = i;
            lz6Var.U = i2;
            lz6Var.V = 0;
            j93.q(lz6Var);
            int i4 = lz6Var.V;
            if (i4 == 0) {
                return -1;
            }
            return i4 + iMax;
        } catch (n50 e) {
            throw new IOException("Brotli stream decoding failed", e);
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        int i = this.z;
        int i2 = this.y;
        byte[] bArr = this.x;
        if (i >= i2) {
            int i3 = read(bArr, 0, bArr.length);
            this.y = i3;
            this.z = 0;
            if (i3 == -1) {
                return -1;
            }
        }
        int i4 = this.z;
        this.z = i4 + 1;
        return bArr[i4] & 255;
    }
}
