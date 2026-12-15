package defpackage;

import com.github.penfeizhou.animation.io.Reader;
import java.io.ByteArrayInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r3 extends FilterInputStream implements Reader {
    public final /* synthetic */ int x = 0;
    public int y;

    public r3(ov1 ov1Var) {
        super(ov1Var);
        this.y = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        switch (this.x) {
            case 0:
                return Math.min(super.available(), this.y);
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                int i = this.y;
                return i == Integer.MIN_VALUE ? super.available() : Math.min(i, super.available());
            default:
                return super.available();
        }
    }

    public long e(long j) {
        int i = this.y;
        if (i == 0) {
            return -1L;
        }
        return (i == Integer.MIN_VALUE || j <= ((long) i)) ? j : i;
    }

    public void i(long j) {
        int i = this.y;
        if (i == Integer.MIN_VALUE || j == -1) {
            return;
        }
        this.y = (int) (((long) i) - j);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i) {
        switch (this.x) {
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                synchronized (this) {
                    super.mark(i);
                    this.y = i;
                }
                return;
            default:
                super.mark(i);
                return;
        }
    }

    public byte peek() {
        byte b = (byte) read();
        this.y++;
        return b;
    }

    public int position() {
        return this.y;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        switch (this.x) {
            case 0:
                int i3 = this.y;
                if (i3 <= 0) {
                    return -1;
                }
                int i4 = super.read(bArr, i, Math.min(i2, i3));
                if (i4 >= 0) {
                    this.y -= i4;
                }
                return i4;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                int iE = (int) e(i2);
                if (iE == -1) {
                    return -1;
                }
                int i5 = super.read(bArr, i, iE);
                i(i5);
                return i5;
            default:
                int i6 = super.read(bArr, i, i2);
                this.y = Math.max(0, i6) + this.y;
                return i6;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        switch (this.x) {
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                synchronized (this) {
                    super.reset();
                    this.y = Integer.MIN_VALUE;
                }
                return;
            case 2:
                synchronized (this) {
                    super.reset();
                    this.y = 0;
                }
                return;
            default:
                super.reset();
                return;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) throws IOException {
        switch (this.x) {
            case 0:
                long jSkip = super.skip(Math.min(j, this.y));
                if (jSkip >= 0) {
                    this.y = (int) (((long) this.y) - jSkip);
                }
                return jSkip;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                long jE = e(j);
                if (jE == -1) {
                    return 0L;
                }
                long jSkip2 = super.skip(jE);
                i(jSkip2);
                return jSkip2;
            default:
                long j2 = j;
                while (j2 > 0) {
                    long jSkip3 = super.skip(j2);
                    if (jSkip3 > 0) {
                        j2 -= jSkip3;
                    } else {
                        if (read() == -1) {
                            long j3 = j - j2;
                            this.y = (int) (((long) this.y) + j3);
                            return j3;
                        }
                        j2--;
                    }
                }
                long j4 = j - j2;
                this.y = (int) (((long) this.y) + j4);
                return j4;
        }
    }

    public r3(InputStream inputStream) {
        super(inputStream);
        try {
            inputStream.reset();
        } catch (IOException unused) {
        }
    }

    public r3(ByteArrayInputStream byteArrayInputStream, int i) {
        super(byteArrayInputStream);
        this.y = i;
    }

    public InputStream toInputStream() {
        return this;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        switch (this.x) {
            case 0:
                if (this.y <= 0) {
                    return -1;
                }
                int i = super.read();
                if (i >= 0) {
                    this.y--;
                }
                return i;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                if (e(1L) == -1) {
                    return -1;
                }
                int i2 = super.read();
                i(1L);
                return i2;
            default:
                return super.read();
        }
    }
}
