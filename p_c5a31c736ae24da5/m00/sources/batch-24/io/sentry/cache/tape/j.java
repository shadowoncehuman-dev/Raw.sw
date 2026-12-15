package io.sentry.cache.tape;

import io.github.expo.kolibri.binary.StringScratchKt;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class j implements Closeable, Iterable {
    public static final byte[] I = new byte[StringScratchKt.MAX_RETAINED_STRING_UNITS];
    public int A;
    public h B;
    public h C;
    public final byte[] D = new byte[32];
    public int E = 0;
    public final int F;
    public final boolean G;
    public boolean H;
    public RandomAccessFile x;
    public final File y;
    public long z;

    public j(File file, RandomAccessFile randomAccessFile, int i, boolean z) throws IOException {
        this.y = file;
        this.x = randomAccessFile;
        this.F = i;
        this.G = z;
        q0();
    }

    public static long D0(byte[] bArr, int i) {
        return ((((long) bArr[i]) & 255) << 56) + ((((long) bArr[i + 1]) & 255) << 48) + ((((long) bArr[i + 2]) & 255) << 40) + ((((long) bArr[i + 3]) & 255) << 32) + ((((long) bArr[i + 4]) & 255) << 24) + ((((long) bArr[i + 5]) & 255) << 16) + ((((long) bArr[i + 6]) & 255) << 8) + (((long) bArr[i + 7]) & 255);
    }

    public static void K0(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) (i2 >> 24);
        bArr[i + 1] = (byte) (i2 >> 16);
        bArr[i + 2] = (byte) (i2 >> 8);
        bArr[i + 3] = (byte) i2;
    }

    public static void L0(int i, long j, byte[] bArr) {
        bArr[i] = (byte) (j >> 56);
        bArr[i + 1] = (byte) (j >> 48);
        bArr[i + 2] = (byte) (j >> 40);
        bArr[i + 3] = (byte) (j >> 32);
        bArr[i + 4] = (byte) (j >> 24);
        bArr[i + 5] = (byte) (j >> 16);
        bArr[i + 6] = (byte) (j >> 8);
        bArr[i + 7] = (byte) j;
    }

    public static RandomAccessFile i(File file, boolean z) throws IOException {
        if (!file.exists()) {
            File file2 = new File(file.getPath() + ".tmp");
            RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rwd");
            try {
                randomAccessFile.setLength(4096L);
                randomAccessFile.seek(0L);
                randomAccessFile.writeInt(-2147483647);
                randomAccessFile.writeLong(4096L);
                randomAccessFile.close();
                if (!file2.renameTo(file)) {
                    c82.l("Rename failed!");
                    return null;
                }
            } catch (Throwable th) {
                randomAccessFile.close();
                throw th;
            }
        }
        return new RandomAccessFile(file, z ? "rwd" : "rw");
    }

    public static int x0(byte[] bArr, int i) {
        return ((bArr[i] & 255) << 24) + ((bArr[i + 1] & 255) << 16) + ((bArr[i + 2] & 255) << 8) + (bArr[i + 3] & 255);
    }

    public final void E0(int i) {
        if (i < 0) {
            p70.s(bv0.g("Cannot remove negative (", i, ") number of elements."));
            return;
        }
        if (i == 0) {
            return;
        }
        int i2 = this.A;
        if (i == i2) {
            clear();
            return;
        }
        if (i2 == 0) {
            of7.c();
            return;
        }
        if (i > i2) {
            p70.s(dr0.l(d37.l("Cannot remove more elements (", i, ") than present in queue ("), this.A, ")."));
            return;
        }
        h hVar = this.B;
        long j = hVar.a;
        int iX0 = hVar.b;
        long jI0 = j;
        long j2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            j2 += (long) (iX0 + 4);
            jI0 = I0(jI0 + 4 + ((long) iX0));
            byte[] bArr = this.D;
            if (!G0(4, jI0, bArr)) {
                return;
            }
            iX0 = x0(bArr, 0);
        }
        J0(this.z, this.A - i, jI0, this.C.a);
        this.A -= i;
        this.E++;
        this.B = new h(jI0, iX0);
        while (j2 > 0) {
            int iMin = (int) Math.min(j2, 4096L);
            H0(iMin, j, I);
            long j3 = iMin;
            j2 -= j3;
            j += j3;
        }
    }

    public final void F0() {
        this.x.close();
        File file = this.y;
        file.delete();
        this.x = i(file, this.G);
        q0();
    }

    public final h G(long j) {
        if (j != 0) {
            byte[] bArr = this.D;
            if (G0(4, j, bArr)) {
                return new h(j, x0(bArr, 0));
            }
        }
        return h.c;
    }

    public final boolean G0(int i, long j, byte[] bArr) throws IOException {
        try {
            long jI0 = I0(j);
            long j2 = ((long) i) + jI0;
            long j3 = this.z;
            RandomAccessFile randomAccessFile = this.x;
            if (j2 <= j3) {
                randomAccessFile.seek(jI0);
                this.x.readFully(bArr, 0, i);
                return true;
            }
            int i2 = (int) (j3 - jI0);
            randomAccessFile.seek(jI0);
            this.x.readFully(bArr, 0, i2);
            this.x.seek(32L);
            this.x.readFully(bArr, i2, i - i2);
            return true;
        } catch (EOFException unused) {
            F0();
            return false;
        } catch (IOException e) {
            throw e;
        } catch (Throwable unused2) {
            F0();
            return false;
        }
    }

    public final void H0(int i, long j, byte[] bArr) throws IOException {
        long jI0 = I0(j);
        long j2 = ((long) i) + jI0;
        long j3 = this.z;
        RandomAccessFile randomAccessFile = this.x;
        if (j2 <= j3) {
            randomAccessFile.seek(jI0);
            this.x.write(bArr, 0, i);
            return;
        }
        int i2 = (int) (j3 - jI0);
        randomAccessFile.seek(jI0);
        this.x.write(bArr, 0, i2);
        this.x.seek(32L);
        this.x.write(bArr, i2, i - i2);
    }

    public final long I0(long j) {
        long j2 = this.z;
        return j < j2 ? j : (j + 32) - j2;
    }

    public final void J0(long j, int i, long j2, long j3) throws IOException {
        this.x.seek(0L);
        byte[] bArr = this.D;
        K0(bArr, 0, -2147483647);
        L0(4, j, bArr);
        K0(bArr, 12, i);
        L0(16, j2, bArr);
        L0(24, j3, bArr);
        this.x.write(bArr, 0, 32);
    }

    public final void clear() throws IOException {
        if (this.H) {
            a66.m("closed");
            return;
        }
        J0(4096L, 0, 0L, 0L);
        this.x.seek(32L);
        this.x.write(I, 0, 4064);
        this.A = 0;
        h hVar = h.c;
        this.B = hVar;
        this.C = hVar;
        if (this.z > 4096) {
            this.x.setLength(4096L);
            this.x.getChannel().force(true);
        }
        this.z = 4096L;
        this.E++;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.H = true;
        this.x.close();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new i(this);
    }

    public final void q0() throws IOException {
        this.x.seek(0L);
        RandomAccessFile randomAccessFile = this.x;
        byte[] bArr = this.D;
        randomAccessFile.readFully(bArr);
        this.z = D0(bArr, 4);
        this.A = x0(bArr, 12);
        long jD0 = D0(bArr, 16);
        long jD1 = D0(bArr, 24);
        long j = this.z;
        long length = this.x.length();
        long j2 = this.z;
        if (j > length) {
            StringBuilder sbL = bv0.l(j2, "File is truncated. Expected length: ", ", Actual length: ");
            sbL.append(this.x.length());
            throw new IOException(sbL.toString());
        }
        if (j2 <= 32) {
            c82.l(pa3.m(new StringBuilder("File is corrupt; length stored in header ("), this.z, ") is invalid."));
        } else {
            this.B = G(jD0);
            this.C = G(jD1);
        }
    }

    public final String toString() {
        return "QueueFile{file=" + this.y + ", zero=true, length=" + this.z + ", size=" + this.A + ", first=" + this.B + ", last=" + this.C + '}';
    }
}
