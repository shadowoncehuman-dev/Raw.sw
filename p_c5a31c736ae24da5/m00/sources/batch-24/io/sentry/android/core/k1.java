package io.sentry.android.core;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class k1 extends InputStream {
    public final BufferedInputStream x;
    public long y;

    public k1(BufferedInputStream bufferedInputStream, int i) {
        this.x = bufferedInputStream;
        this.y = i;
    }

    @Override // java.io.InputStream
    public final int available() {
        return Math.min(this.x.available(), (int) this.y);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        m1.d(this.x, this.y);
        this.y = 0L;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        long j = this.y;
        if (j <= 0) {
            return -1;
        }
        int i3 = this.x.read(bArr, i, Math.min(i2, (int) j));
        if (i3 > 0) {
            this.y -= (long) i3;
        }
        return i3;
    }

    @Override // java.io.InputStream
    public final long skip(long j) throws IOException {
        long jSkip = this.x.skip(Math.min(j, this.y));
        this.y -= jSkip;
        return jSkip;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (this.y <= 0) {
            return -1;
        }
        int i = this.x.read();
        if (i != -1) {
            this.y--;
        }
        return i;
    }
}
