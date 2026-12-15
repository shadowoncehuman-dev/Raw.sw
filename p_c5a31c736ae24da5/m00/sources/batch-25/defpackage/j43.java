package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class j43 extends or3 {
    public int A;
    public boolean B;
    public boolean C;
    public int z;

    public j43(InputStream inputStream, int i) throws IOException {
        super(inputStream, i);
        this.B = false;
        this.C = true;
        this.z = inputStream.read();
        int i2 = inputStream.read();
        this.A = i2;
        if (i2 >= 0) {
            i();
        } else {
            p70.p();
            throw null;
        }
    }

    public final boolean i() {
        if (!this.B && this.C && this.z == 0 && this.A == 0) {
            this.B = true;
            e();
        }
        return this.B;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        if (this.C || i2 < 3) {
            return super.read(bArr, i, i2);
        }
        if (this.B) {
            return -1;
        }
        InputStream inputStream = this.x;
        int i3 = inputStream.read(bArr, i + 2, i2 - 2);
        if (i3 < 0) {
            p70.p();
            return 0;
        }
        bArr[i] = (byte) this.z;
        bArr[i + 1] = (byte) this.A;
        this.z = inputStream.read();
        int i4 = inputStream.read();
        this.A = i4;
        if (i4 >= 0) {
            return i3 + 2;
        }
        p70.p();
        return 0;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (i()) {
            return -1;
        }
        int i = this.x.read();
        if (i < 0) {
            p70.p();
            return 0;
        }
        int i2 = this.z;
        this.z = this.A;
        this.A = i;
        return i2;
    }
}
