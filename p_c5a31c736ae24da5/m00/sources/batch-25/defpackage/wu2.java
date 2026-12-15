package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class wu2 implements Closeable {
    public static final Logger C = Logger.getLogger(gu2.class.getName());
    public boolean A;
    public final yt2 B;
    public final p60 x;
    public final v50 y;
    public int z;

    public wu2(lv5 lv5Var) {
        lv5Var.getClass();
        this.x = lv5Var;
        v50 v50Var = new v50();
        this.y = v50Var;
        this.z = 16384;
        this.B = new yt2(v50Var);
    }

    public final synchronized void B(int i, int i2, boolean z) {
        if (this.A) {
            throw new IOException("closed");
        }
        p(0, 8, 6, z ? 1 : 0);
        this.x.writeInt(i);
        this.x.writeInt(i2);
        this.x.flush();
    }

    public final synchronized void G(int i, int i2) {
        try {
            if (i2 == 0) {
                throw null;
            }
            if (this.A) {
                throw new IOException("closed");
            }
            if (bv0.y(i2) == -1) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            p(i, 4, 3, 0);
            this.x.writeInt(bv0.y(i2));
            this.x.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void J(int i, long j) {
        if (this.A) {
            throw new IOException("closed");
        }
        if (j == 0 || j > 2147483647L) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j).toString());
        }
        p(i, 4, 8, 0);
        this.x.writeInt((int) j);
        this.x.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.A = true;
        this.x.close();
    }

    public final synchronized void e(ql6 ql6Var) {
        try {
            ql6Var.getClass();
            if (this.A) {
                throw new IOException("closed");
            }
            int i = this.z;
            int i2 = ql6Var.a;
            if ((i2 & 32) != 0) {
                i = ql6Var.b[5];
            }
            this.z = i;
            if (((i2 & 2) != 0 ? ql6Var.b[1] : -1) != -1) {
                yt2 yt2Var = this.B;
                int i3 = (i2 & 2) != 0 ? ql6Var.b[1] : -1;
                yt2Var.getClass();
                int iMin = Math.min(i3, 16384);
                int i4 = yt2Var.d;
                if (i4 != iMin) {
                    if (iMin < i4) {
                        yt2Var.b = Math.min(yt2Var.b, iMin);
                    }
                    yt2Var.c = true;
                    yt2Var.d = iMin;
                    int i5 = yt2Var.h;
                    if (iMin < i5) {
                        if (iMin == 0) {
                            cr2[] cr2VarArr = yt2Var.e;
                            zk.Z(cr2VarArr, null, 0, cr2VarArr.length);
                            yt2Var.f = yt2Var.e.length - 1;
                            yt2Var.g = 0;
                            yt2Var.h = 0;
                        } else {
                            yt2Var.a(i5 - iMin);
                        }
                    }
                }
            }
            p(0, 0, 4, 1);
            this.x.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void flush() {
        if (this.A) {
            throw new IOException("closed");
        }
        this.x.flush();
    }

    public final synchronized void i(boolean z, int i, v50 v50Var, int i2) {
        if (this.A) {
            throw new IOException("closed");
        }
        p(i, i2, 0, z ? 1 : 0);
        if (i2 > 0) {
            p60 p60Var = this.x;
            v50Var.getClass();
            p60Var.write(v50Var, i2);
        }
    }

    public final void p(int i, int i2, int i3, int i4) {
        Level level = Level.FINE;
        Logger logger = C;
        if (logger.isLoggable(level)) {
            logger.fine(gu2.a(false, i, i2, i3, i4));
        }
        if (i2 > this.z) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.z + ": " + i2).toString());
        }
        if ((Integer.MIN_VALUE & i) != 0) {
            p70.q(pa3.g(i, "reserved bit set: "));
            return;
        }
        byte[] bArr = rq7.a;
        p60 p60Var = this.x;
        p60Var.getClass();
        p60Var.writeByte((i2 >>> 16) & 255);
        p60Var.writeByte((i2 >>> 8) & 255);
        p60Var.writeByte(i2 & 255);
        p60Var.writeByte(i3 & 255);
        p60Var.writeByte(i4 & 255);
        p60Var.writeInt(i & Integer.MAX_VALUE);
    }

    public final synchronized void q(byte[] bArr, int i, int i2) {
        try {
            if (i2 == 0) {
                throw null;
            }
            if (this.A) {
                throw new IOException("closed");
            }
            if (bv0.y(i2) == -1) {
                throw new IllegalArgumentException("errorCode.httpCode == -1");
            }
            p(0, bArr.length + 8, 7, 0);
            this.x.writeInt(i);
            this.x.writeInt(bv0.y(i2));
            if (bArr.length != 0) {
                this.x.write(bArr);
            }
            this.x.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void w(boolean z, int i, ArrayList arrayList) {
        if (this.A) {
            throw new IOException("closed");
        }
        this.B.d(arrayList);
        long j = this.y.y;
        long jMin = Math.min(this.z, j);
        int i2 = j == jMin ? 4 : 0;
        if (z) {
            i2 |= 1;
        }
        p(i, (int) jMin, 1, i2);
        this.x.write(this.y, jMin);
        if (j > jMin) {
            long j2 = j - jMin;
            while (j2 > 0) {
                long jMin2 = Math.min(this.z, j2);
                j2 -= jMin2;
                p(i, (int) jMin2, 9, j2 == 0 ? 4 : 0);
                this.x.write(this.y, jMin2);
            }
        }
    }
}
