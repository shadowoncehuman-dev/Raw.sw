package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ov1 extends InputStream {
    public static final ArrayDeque z = new ArrayDeque(0);
    public rw5 x;
    public IOException y;

    @Override // java.io.InputStream
    public final int available() {
        return this.x.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.x.close();
    }

    @Override // java.io.InputStream
    public final void mark(int i) {
        this.x.mark(i);
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        this.x.getClass();
        return true;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        try {
            return this.x.read();
        } catch (IOException e) {
            this.y = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public final synchronized void reset() {
        this.x.reset();
    }

    @Override // java.io.InputStream
    public final long skip(long j) throws IOException {
        try {
            return this.x.skip(j);
        } catch (IOException e) {
            this.y = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        try {
            return this.x.read(bArr);
        } catch (IOException e) {
            this.y = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        try {
            return this.x.read(bArr, i, i2);
        } catch (IOException e) {
            this.y = e;
            throw e;
        }
    }
}
