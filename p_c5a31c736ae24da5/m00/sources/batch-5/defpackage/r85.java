package defpackage;

import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r85 extends InputStream {
    public final wa4 x;
    public int y;
    public int z;

    public r85(wa4 wa4Var) {
        boolean Z;
        synchronized (wa4Var) {
            Z = s71.Z(wa4Var.y);
        }
        q58.s(Boolean.valueOf(Z));
        this.x = wa4Var;
        this.y = 0;
        this.z = 0;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.x.q() - this.y;
    }

    @Override // java.io.InputStream
    public final void mark(int i) {
        this.z = this.y;
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        if (i < 0 || i2 < 0 || i + i2 > bArr.length) {
            StringBuilder sb = new StringBuilder("length=");
            dr0.r(sb, bArr.length, "; regionStart=", i, "; regionLength=");
            sb.append(i2);
            throw new ArrayIndexOutOfBoundsException(sb.toString());
        }
        int iAvailable = available();
        if (iAvailable <= 0) {
            return -1;
        }
        if (i2 <= 0) {
            return 0;
        }
        int iMin = Math.min(iAvailable, i2);
        this.x.p(this.y, i, iMin, bArr);
        this.y += iMin;
        return iMin;
    }

    @Override // java.io.InputStream
    public final void reset() {
        this.y = this.z;
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        q58.s(Boolean.valueOf(j >= 0));
        int iMin = Math.min((int) j, available());
        this.y += iMin;
        return iMin;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public final int read() {
        if (available() <= 0) {
            return -1;
        }
        int i = this.y;
        this.y = i + 1;
        return this.x.i(i) & 255;
    }
}
