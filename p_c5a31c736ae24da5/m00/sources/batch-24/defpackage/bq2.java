package defpackage;

import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class bq2 implements at6 {
    public final r43 A;
    public final CRC32 B;
    public byte x;
    public final mv5 y;
    public final Inflater z;

    public bq2(at6 at6Var) {
        at6Var.getClass();
        mv5 mv5Var = new mv5(at6Var);
        this.y = mv5Var;
        Inflater inflater = new Inflater(true);
        this.z = inflater;
        this.A = new r43(mv5Var, inflater);
        this.B = new CRC32();
    }

    public static void e(int i, int i2, String str) throws IOException {
        if (i2 == i) {
            return;
        }
        StringBuilder sbO = pa3.o(str, ": actual 0x");
        sbO.append(m17.x0(8, vv.I(i2)));
        sbO.append(" != expected 0x");
        sbO.append(m17.x0(8, vv.I(i)));
        throw new IOException(sbO.toString());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.A.close();
    }

    public final void i(v50 v50Var, long j, long j2) {
        hi6 hi6Var = v50Var.x;
        hi6Var.getClass();
        while (true) {
            int i = hi6Var.c;
            int i2 = hi6Var.b;
            if (j < i - i2) {
                break;
            }
            j -= (long) (i - i2);
            hi6Var = hi6Var.f;
            hi6Var.getClass();
        }
        while (j2 > 0) {
            int i3 = (int) (((long) hi6Var.b) + j);
            int iMin = (int) Math.min(hi6Var.c - i3, j2);
            this.B.update(hi6Var.a, i3, iMin);
            j2 -= (long) iMin;
            hi6Var = hi6Var.f;
            hi6Var.getClass();
            j = 0;
        }
    }

    @Override // defpackage.at6
    public final long read(v50 v50Var, long j) throws IOException {
        bq2 bq2Var = this;
        v50Var.getClass();
        long j2 = 0;
        if (j < 0) {
            p70.q(dr0.g(j, "byteCount < 0: "));
            return 0L;
        }
        if (j == 0) {
            return 0L;
        }
        byte b = bq2Var.x;
        CRC32 crc32 = bq2Var.B;
        mv5 mv5Var = bq2Var.y;
        if (b == 0) {
            mv5Var.w0(10L);
            v50 v50Var2 = mv5Var.y;
            byte bW = v50Var2.w(3L);
            boolean z = ((bW >> 1) & 1) == 1;
            if (z) {
                bq2Var.i(v50Var2, 0L, 10L);
            }
            e(8075, mv5Var.readShort(), "ID1ID2");
            mv5Var.skip(8L);
            long j3 = 2;
            if (((bW >> 2) & 1) == 1) {
                mv5Var.w0(2L);
                if (z) {
                    i(v50Var2, 0L, 2L);
                }
                short s = v50Var2.readShort();
                long j4 = ((short) (((s & 255) << 8) | ((s & 65280) >>> 8))) & 65535;
                mv5Var.w0(j4);
                if (z) {
                    i(v50Var2, 0L, j4);
                }
                mv5Var.skip(j4);
            }
            if (((bW >> 3) & 1) == 1) {
                long jE = mv5Var.e((byte) 0, 0L, Long.MAX_VALUE);
                if (jE == -1) {
                    p70.p();
                    return 0L;
                }
                if (z) {
                    i(v50Var2, 0L, jE + 1);
                }
                mv5Var.skip(jE + 1);
            } else {
                j2 = 0;
                j3 = 2;
            }
            if (((bW >> 4) & 1) == 1) {
                long jE2 = mv5Var.e((byte) 0, 0L, Long.MAX_VALUE);
                if (jE2 == -1) {
                    p70.p();
                    return j2;
                }
                if (z) {
                    bq2Var = this;
                    bq2Var.i(v50Var2, 0L, jE2 + 1);
                } else {
                    bq2Var = this;
                }
                mv5Var.skip(jE2 + 1);
            } else {
                bq2Var = this;
            }
            if (z) {
                mv5Var.w0(j3);
                short s2 = v50Var2.readShort();
                e((short) (((s2 & 255) << 8) | ((s2 & 65280) >>> 8)), (short) crc32.getValue(), "FHCRC");
                crc32.reset();
            }
            bq2Var.x = (byte) 1;
        } else {
            j2 = 0;
        }
        if (bq2Var.x == 1) {
            long j5 = v50Var.y;
            long j6 = bq2Var.A.read(v50Var, j);
            if (j6 != -1) {
                bq2Var.i(v50Var, j5, j6);
                return j6;
            }
            bq2Var.x = (byte) 2;
        }
        if (bq2Var.x == 2) {
            e(mv5Var.p(), (int) crc32.getValue(), "CRC");
            e(mv5Var.p(), (int) bq2Var.z.getBytesWritten(), "ISIZE");
            bq2Var.x = (byte) 3;
            if (!mv5Var.F()) {
                c82.l("gzip finished without exhausting source");
                return j2;
            }
        }
        return -1L;
    }

    @Override // defpackage.at6
    public final nb7 timeout() {
        return this.y.x.timeout();
    }
}
