package defpackage;

import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class q81 implements b12 {
    public long A;
    public int C;
    public int D;
    public final o21 y;
    public final long z;
    public byte[] B = new byte[65536];
    public final byte[] x = new byte[4096];

    static {
        z54.a("media3.extractor");
    }

    public q81(o21 o21Var, long j, long j2) {
        this.y = o21Var;
        this.A = j;
        this.z = j2;
    }

    public final boolean a(int i, boolean z) throws EOFException, InterruptedIOException {
        c(i);
        int iG = this.D - this.C;
        while (iG < i) {
            q81 q81Var = this;
            int i2 = i;
            boolean z2 = z;
            iG = q81Var.g(this.B, this.C, i2, iG, z2);
            if (iG == -1) {
                return false;
            }
            q81Var.D = q81Var.C + iG;
            this = q81Var;
            i = i2;
            z = z2;
        }
        this.C += i;
        return true;
    }

    public final void c(int i) {
        int i2 = this.C + i;
        byte[] bArr = this.B;
        if (i2 > bArr.length) {
            this.B = Arrays.copyOf(this.B, sq7.j(bArr.length * 2, 65536 + i2, i2 + 524288));
        }
    }

    public final boolean d(byte[] bArr, int i, int i2, boolean z) throws EOFException, InterruptedIOException {
        int iMin;
        int i3 = this.D;
        if (i3 == 0) {
            iMin = 0;
        } else {
            iMin = Math.min(i3, i2);
            System.arraycopy(this.B, 0, bArr, i, iMin);
            j(iMin);
        }
        int iG = iMin;
        while (iG < i2 && iG != -1) {
            iG = g(bArr, i, i2, iG, z);
        }
        if (iG != -1) {
            this.A += (long) iG;
        }
        return iG != -1;
    }

    public final boolean f(int i, boolean z) throws EOFException, InterruptedIOException {
        int iMin = Math.min(this.D, i);
        j(iMin);
        int iG = iMin;
        while (iG < i && iG != -1) {
            byte[] bArr = this.x;
            iG = g(bArr, -iG, Math.min(i, bArr.length + iG), iG, z);
        }
        if (iG != -1) {
            this.A += (long) iG;
        }
        return iG != -1;
    }

    public final int g(byte[] bArr, int i, int i2, int i3, boolean z) throws EOFException, InterruptedIOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int i4 = this.y.read(bArr, i + i3, i2 - i3);
        if (i4 != -1) {
            return i3 + i4;
        }
        if (i3 == 0 && z) {
            return -1;
        }
        p70.p();
        return 0;
    }

    public final long getLength() {
        return this.z;
    }

    public final long getPosition() {
        return this.A;
    }

    public final boolean h(byte[] bArr, int i, int i2, boolean z) {
        if (!a(i2, z)) {
            return false;
        }
        System.arraycopy(this.B, this.C - i2, bArr, i, i2);
        return true;
    }

    public final long i() {
        return this.A + ((long) this.C);
    }

    public final void j(int i) {
        int i2 = this.D - i;
        this.D = i2;
        this.C = 0;
        byte[] bArr = this.B;
        byte[] bArr2 = i2 < bArr.length - 524288 ? new byte[65536 + i2] : bArr;
        System.arraycopy(bArr, i, bArr2, 0, i2);
        this.B = bArr2;
    }

    public final void k(int i) throws EOFException, InterruptedIOException {
        a(i, false);
    }

    public final int n(int i) throws EOFException, InterruptedIOException {
        q81 q81Var;
        int iMin = Math.min(this.D, i);
        j(iMin);
        if (iMin == 0) {
            byte[] bArr = this.x;
            q81Var = this;
            iMin = q81Var.g(bArr, 0, Math.min(i, bArr.length), 0, true);
        } else {
            q81Var = this;
        }
        if (iMin != -1) {
            q81Var.A += (long) iMin;
        }
        return iMin;
    }

    public final int p(byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        q81 q81Var;
        int iMin;
        c(i2);
        int i3 = this.D;
        int i4 = this.C;
        int i5 = i3 - i4;
        if (i5 == 0) {
            q81Var = this;
            iMin = q81Var.g(this.B, i4, i2, 0, true);
            if (iMin == -1) {
                return -1;
            }
            q81Var.D += iMin;
        } else {
            q81Var = this;
            iMin = Math.min(i2, i5);
        }
        System.arraycopy(q81Var.B, q81Var.C, bArr, i, iMin);
        q81Var.C += iMin;
        return iMin;
    }

    public final void r() {
        this.C = 0;
    }

    public final int read(byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        q81 q81Var;
        int i3 = this.D;
        int iG = 0;
        if (i3 != 0) {
            int iMin = Math.min(i3, i2);
            System.arraycopy(this.B, 0, bArr, i, iMin);
            j(iMin);
            iG = iMin;
        }
        if (iG == 0) {
            q81Var = this;
            iG = q81Var.g(bArr, i, i2, 0, true);
        } else {
            q81Var = this;
        }
        if (iG != -1) {
            q81Var.A += (long) iG;
        }
        return iG;
    }

    public final void readFully(byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        d(bArr, i, i2, false);
    }

    public final void t(int i) throws EOFException, InterruptedIOException {
        f(i, false);
    }

    public final void x(byte[] bArr, int i, int i2) {
        h(bArr, i, i2, false);
    }
}
