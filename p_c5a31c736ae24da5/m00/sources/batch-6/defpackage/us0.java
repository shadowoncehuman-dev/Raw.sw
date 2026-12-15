package defpackage;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class us0 extends FilterInputStream {
    public final long x;
    public int y;

    public us0(InputStream inputStream, long j) {
        super(inputStream);
        this.x = j;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int available() {
        return (int) Math.max(this.x - ((long) this.y), ((FilterInputStream) this).in.available());
    }

    public final void e(int i) throws IOException {
        int i2 = this.y;
        if (i >= 0) {
            this.y = i2 + i;
            return;
        }
        long j = this.x;
        if (j - ((long) i2) <= 0) {
            return;
        }
        StringBuilder sbL = bv0.l(j, "Failed to read all expected data, expected: ", ", but read: ");
        sbL.append(this.y);
        throw new IOException(sbL.toString());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read() {
        int i;
        i = super.read();
        e(i >= 0 ? 1 : -1);
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read(byte[] bArr, int i, int i2) {
        int i3;
        i3 = super.read(bArr, i, i2);
        e(i3);
        return i3;
    }
}
