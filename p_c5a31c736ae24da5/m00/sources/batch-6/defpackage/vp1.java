package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vp1 implements tp1 {
    public final long A;
    public boolean B = true;
    public long C = 0L;
    public InputStream x;
    public final ZipEntry y;
    public final ZipFile z;

    public vp1(ZipFile zipFile, ZipEntry zipEntry) throws IOException {
        this.z = zipFile;
        this.y = zipEntry;
        this.A = zipEntry.getSize();
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        this.x = inputStream;
        if (inputStream != null) {
            return;
        }
        throw new IOException(zipEntry.getName() + "'s InputStream is null");
    }

    public final int Q(ByteBuffer byteBuffer, long j) throws IOException {
        if (this.x == null) {
            c82.l("InputStream is null");
            return 0;
        }
        int iRemaining = byteBuffer.remaining();
        long j2 = this.A;
        long j3 = j2 - j;
        if (j3 <= 0) {
            return -1;
        }
        int i = (int) j3;
        if (iRemaining > i) {
            iRemaining = i;
        }
        InputStream inputStream = this.x;
        ZipEntry zipEntry = this.y;
        if (inputStream == null) {
            throw new IOException(zipEntry.getName() + "'s InputStream is null");
        }
        long j4 = this.C;
        if (j != j4) {
            if (j > j2) {
                j = j2;
            }
            if (j >= j4) {
                inputStream.skip(j - j4);
            } else {
                inputStream.close();
                InputStream inputStream2 = this.z.getInputStream(zipEntry);
                this.x = inputStream2;
                if (inputStream2 == null) {
                    throw new IOException(zipEntry.getName() + "'s InputStream is null");
                }
                inputStream2.skip(j);
            }
            this.C = j;
        }
        if (byteBuffer.hasArray()) {
            this.x.read(byteBuffer.array(), 0, iRemaining);
            byteBuffer.position(byteBuffer.position() + iRemaining);
        } else {
            byte[] bArr = new byte[iRemaining];
            this.x.read(bArr, 0, iRemaining);
            byteBuffer.put(bArr, 0, iRemaining);
        }
        this.C += (long) iRemaining;
        return iRemaining;
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        InputStream inputStream = this.x;
        if (inputStream != null) {
            inputStream.close();
            this.B = false;
        }
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return this.B;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        return Q(byteBuffer, this.C);
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        throw new UnsupportedOperationException("ElfZipFileChannel doesn't support write");
    }
}
