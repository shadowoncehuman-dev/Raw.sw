package defpackage;

import java.io.DataOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tw1 extends FilterOutputStream {
    public final DataOutputStream x;
    public ByteOrder y;

    public tw1(OutputStream outputStream, ByteOrder byteOrder) {
        super(outputStream);
        this.x = new DataOutputStream(outputStream);
        this.y = byteOrder;
    }

    public final void e(int i) throws IOException {
        this.x.write(i);
    }

    public final void i(int i) throws IOException {
        ByteOrder byteOrder = this.y;
        ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
        DataOutputStream dataOutputStream = this.x;
        if (byteOrder == byteOrder2) {
            dataOutputStream.write(i & 255);
            dataOutputStream.write((i >>> 8) & 255);
            dataOutputStream.write((i >>> 16) & 255);
            dataOutputStream.write((i >>> 24) & 255);
            return;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            dataOutputStream.write((i >>> 24) & 255);
            dataOutputStream.write((i >>> 16) & 255);
            dataOutputStream.write((i >>> 8) & 255);
            dataOutputStream.write(i & 255);
        }
    }

    public final void p(short s) throws IOException {
        ByteOrder byteOrder = this.y;
        ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
        DataOutputStream dataOutputStream = this.x;
        if (byteOrder == byteOrder2) {
            dataOutputStream.write(s & 255);
            dataOutputStream.write((s >>> 8) & 255);
        } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
            dataOutputStream.write((s >>> 8) & 255);
            dataOutputStream.write(s & 255);
        }
    }

    public final void q(long j) throws IOException {
        if (j <= 4294967295L) {
            i((int) j);
        } else {
            p70.s("val is larger than the maximum value of a 32-bit unsigned integer");
        }
    }

    public final void w(int i) throws IOException {
        if (i <= 65535) {
            p((short) i);
        } else {
            p70.s("val is larger than the maximum value of a 16-bit unsigned integer");
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        this.x.write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        this.x.write(bArr, i, i2);
    }
}
