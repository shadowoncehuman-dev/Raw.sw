package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class mv5 implements q60 {
    public final at6 x;
    public final v50 y;
    public boolean z;

    public mv5(at6 at6Var) {
        at6Var.getClass();
        this.x = at6Var;
        this.y = new v50();
    }

    @Override // defpackage.q60
    public final long A0() {
        v50 v50Var;
        w0(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            boolean zF0 = f0(i2);
            v50Var = this.y;
            if (!zF0) {
                break;
            }
            byte bW = v50Var.w(i);
            if ((bW < 48 || bW > 57) && ((bW < 97 || bW > 102) && (bW < 65 || bW > 70))) {
                if (i != 0) {
                    break;
                }
                f66.i(16);
                String string = Integer.toString(bW, 16);
                string.getClass();
                throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(string));
            }
            i = i2;
        }
        return v50Var.A0();
    }

    @Override // defpackage.q60
    public final void C0(v50 v50Var, long j) throws EOFException {
        v50 v50Var2 = this.y;
        try {
            w0(j);
            v50Var2.C0(v50Var, j);
        } catch (EOFException e) {
            v50Var.D(v50Var2);
            throw e;
        }
    }

    @Override // defpackage.q60
    public final byte[] E() {
        at6 at6Var = this.x;
        v50 v50Var = this.y;
        v50Var.D(at6Var);
        return v50Var.Z(v50Var.y);
    }

    @Override // defpackage.q60
    public final boolean F() {
        if (this.z) {
            a66.m("closed");
            return false;
        }
        v50 v50Var = this.y;
        return v50Var.F() && this.x.read(v50Var, 8192L) == -1;
    }

    @Override // defpackage.q60
    public final int H(gy4 gy4Var) {
        v50 v50Var;
        gy4Var.getClass();
        if (this.z) {
            a66.m("closed");
            return 0;
        }
        do {
            v50Var = this.y;
            int iD = g.d(v50Var, gy4Var, true);
            if (iD != -2) {
                if (iD == -1) {
                    break;
                }
                v50Var.skip(gy4Var.x[iD].c());
                return iD;
            }
        } while (this.x.read(v50Var, 8192L) != -1);
        return -1;
    }

    @Override // defpackage.q60
    public final String O(long j) throws EOFException {
        if (j < 0) {
            p70.q(dr0.g(j, "limit < 0: "));
            return null;
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long jE = e((byte) 10, 0L, j2);
        v50 v50Var = this.y;
        if (jE != -1) {
            return g.c(v50Var, jE);
        }
        if (j2 < Long.MAX_VALUE && f0(j2) && v50Var.w(j2 - 1) == 13 && f0(j2 + 1) && v50Var.w(j2) == 10) {
            return g.c(v50Var, j2);
        }
        v50 v50Var2 = new v50();
        v50Var.q(v50Var2, 0L, Math.min(32L, v50Var.y));
        throw new EOFException("\\n not found: limit=" + Math.min(v50Var.y, j) + " content=" + v50Var2.t(v50Var2.y).d() + (char) 8230);
    }

    @Override // defpackage.q60
    public final long U(yq6 yq6Var) {
        v50 v50Var;
        long j = 0;
        while (true) {
            at6 at6Var = this.x;
            v50Var = this.y;
            if (at6Var.read(v50Var, 8192L) == -1) {
                break;
            }
            long jP = v50Var.p();
            if (jP > 0) {
                j += jP;
                yq6Var.write(v50Var, jP);
            }
        }
        long j2 = v50Var.y;
        if (j2 <= 0) {
            return j;
        }
        long j3 = j + j2;
        yq6Var.write(v50Var, j2);
        return j3;
    }

    @Override // defpackage.q60
    public final String W(Charset charset) {
        at6 at6Var = this.x;
        v50 v50Var = this.y;
        v50Var.D(at6Var);
        return v50Var.o0(v50Var.y, charset);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() throws IOException {
        if (this.z) {
            return;
        }
        this.z = true;
        this.x.close();
        this.y.e();
    }

    public final long e(byte b, long j, long j2) {
        if (this.z) {
            a66.m("closed");
            return 0L;
        }
        if (0 > j2) {
            p70.q(dr0.g(j2, "fromIndex=0 toIndex="));
            return 0L;
        }
        long jMax = 0;
        while (jMax < j2) {
            v50 v50Var = this.y;
            byte b2 = b;
            long j3 = j2;
            long jB = v50Var.B(b2, jMax, j3);
            if (jB != -1) {
                return jB;
            }
            long j4 = v50Var.y;
            if (j4 >= j3 || this.x.read(v50Var, 8192L) == -1) {
                break;
            }
            jMax = Math.max(jMax, j4);
            b = b2;
            j2 = j3;
        }
        return -1L;
    }

    @Override // defpackage.q60
    public final v50 f() {
        return this.y;
    }

    @Override // defpackage.q60
    public final boolean f0(long j) {
        v50 v50Var;
        if (j < 0) {
            p70.q(dr0.g(j, "byteCount < 0: "));
            return false;
        }
        if (this.z) {
            a66.m("closed");
            return false;
        }
        do {
            v50Var = this.y;
            if (v50Var.y >= j) {
                return true;
            }
        } while (this.x.read(v50Var, 8192L) != -1);
        return false;
    }

    public final long i(x80 x80Var) {
        long j;
        long j2;
        long j3;
        int i;
        int i2;
        int i3;
        int i4;
        x80Var.getClass();
        long j4 = 0;
        if (this.z) {
            a66.m("closed");
            return 0L;
        }
        long jMax = 0;
        while (true) {
            x80Var.getClass();
            v50 v50Var = this.y;
            if (jMax >= j4) {
                hi6 hi6Var = v50Var.x;
                if (hi6Var == null) {
                    j = j4;
                    j3 = -1;
                    j2 = -1;
                } else {
                    long j5 = v50Var.y;
                    int i5 = 0;
                    if (j5 - jMax < jMax) {
                        while (j5 > jMax) {
                            hi6Var = hi6Var.g;
                            hi6Var.getClass();
                            j5 -= (long) (hi6Var.c - hi6Var.b);
                            j4 = j4;
                        }
                        j = j4;
                        if (x80Var.c() == 2) {
                            byte bF = x80Var.f(0);
                            byte bF2 = x80Var.f(1);
                            long j6 = jMax;
                            while (true) {
                                if (j5 < v50Var.y) {
                                    byte[] bArr = hi6Var.a;
                                    j2 = -1;
                                    i3 = (int) ((((long) hi6Var.b) + j6) - j5);
                                    int i6 = hi6Var.c;
                                    while (true) {
                                        if (i3 >= i6) {
                                            j6 = j5 + ((long) (hi6Var.c - hi6Var.b));
                                            hi6Var = hi6Var.f;
                                            hi6Var.getClass();
                                            j5 = j6;
                                        } else {
                                            byte b = bArr[i3];
                                            if (b == bF || b == bF2) {
                                                i4 = hi6Var.b;
                                                j3 = ((long) (i3 - i4)) + j5;
                                            } else {
                                                i3++;
                                            }
                                        }
                                    }
                                } else {
                                    j2 = -1;
                                    j3 = j2;
                                }
                            }
                        } else {
                            j2 = -1;
                            byte[] bArrE = x80Var.e();
                            long j7 = jMax;
                            while (true) {
                                if (j5 < v50Var.y) {
                                    byte[] bArr2 = hi6Var.a;
                                    i3 = (int) ((((long) hi6Var.b) + j7) - j5);
                                    int i7 = hi6Var.c;
                                    while (true) {
                                        if (i3 < i7) {
                                            byte b2 = bArr2[i3];
                                            int length = bArrE.length;
                                            int i8 = i5;
                                            while (true) {
                                                if (i8 >= length) {
                                                    i3++;
                                                    i5 = 0;
                                                } else if (b2 == bArrE[i8]) {
                                                    i4 = hi6Var.b;
                                                    j3 = ((long) (i3 - i4)) + j5;
                                                } else {
                                                    i8++;
                                                }
                                            }
                                        } else {
                                            j7 = ((long) (hi6Var.c - hi6Var.b)) + j5;
                                            hi6Var = hi6Var.f;
                                            hi6Var.getClass();
                                            j5 = j7;
                                            i5 = 0;
                                        }
                                    }
                                } else {
                                    j3 = j2;
                                }
                            }
                        }
                    } else {
                        j = j4;
                        j2 = -1;
                        while (true) {
                            long j8 = ((long) (hi6Var.c - hi6Var.b)) + j4;
                            if (j8 > jMax) {
                                break;
                            }
                            hi6Var = hi6Var.f;
                            hi6Var.getClass();
                            j4 = j8;
                        }
                        if (x80Var.c() == 2) {
                            byte bF3 = x80Var.f(0);
                            byte bF4 = x80Var.f(1);
                            long j9 = jMax;
                            while (true) {
                                if (j4 < v50Var.y) {
                                    byte[] bArr3 = hi6Var.a;
                                    i = (int) ((((long) hi6Var.b) + j9) - j4);
                                    int i9 = hi6Var.c;
                                    while (true) {
                                        if (i >= i9) {
                                            j9 = ((long) (hi6Var.c - hi6Var.b)) + j4;
                                            hi6Var = hi6Var.f;
                                            hi6Var.getClass();
                                            j4 = j9;
                                        } else {
                                            byte b3 = bArr3[i];
                                            if (b3 == bF3 || b3 == bF4) {
                                                i2 = hi6Var.b;
                                                j3 = ((long) (i - i2)) + j4;
                                            } else {
                                                i++;
                                            }
                                        }
                                    }
                                } else {
                                    j3 = j2;
                                }
                            }
                        } else {
                            int i10 = 0;
                            byte[] bArrE2 = x80Var.e();
                            long j10 = jMax;
                            while (true) {
                                if (j4 < v50Var.y) {
                                    byte[] bArr4 = hi6Var.a;
                                    i = (int) ((((long) hi6Var.b) + j10) - j4);
                                    int i11 = hi6Var.c;
                                    while (true) {
                                        if (i < i11) {
                                            byte b4 = bArr4[i];
                                            int length2 = bArrE2.length;
                                            int i12 = i10;
                                            while (true) {
                                                if (i12 >= length2) {
                                                    i++;
                                                    i10 = 0;
                                                } else if (b4 == bArrE2[i12]) {
                                                    i2 = hi6Var.b;
                                                    j3 = ((long) (i - i2)) + j4;
                                                } else {
                                                    i12++;
                                                }
                                            }
                                        } else {
                                            j10 = ((long) (hi6Var.c - hi6Var.b)) + j4;
                                            hi6Var = hi6Var.f;
                                            hi6Var.getClass();
                                            j4 = j10;
                                            i10 = 0;
                                        }
                                    }
                                } else {
                                    j3 = j2;
                                }
                            }
                        }
                    }
                }
            } else {
                j = j4;
                j2 = -1;
                p70.q(dr0.g(jMax, "fromIndex < 0: "));
                j3 = j;
            }
            if (j3 != j2) {
                return j3;
            }
            long j11 = v50Var.y;
            if (this.x.read(v50Var, 8192L) == j2) {
                return j2;
            }
            jMax = Math.max(jMax, j11);
            j4 = j;
        }
    }

    @Override // defpackage.q60
    public final String i0() {
        return O(Long.MAX_VALUE);
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.z;
    }

    @Override // defpackage.q60
    public final InputStream n() {
        return new t50(this, 1);
    }

    public final int p() {
        w0(4L);
        int i = this.y.readInt();
        return ((i & 255) << 24) | (((-16777216) & i) >>> 24) | ((16711680 & i) >>> 8) | ((65280 & i) << 8);
    }

    @Override // defpackage.q60
    public final mv5 peek() {
        return new mv5(new y15(this));
    }

    public final String q() {
        at6 at6Var = this.x;
        v50 v50Var = this.y;
        v50Var.D(at6Var);
        return v50Var.u0();
    }

    @Override // defpackage.q60
    public final boolean r(long j, x80 x80Var) {
        x80Var.getClass();
        int iC = x80Var.c();
        if (!this.z) {
            return iC >= 0 && iC <= x80Var.c() && (iC == 0 || t73.f(this, x80Var, iC, 1L) != -1);
        }
        a66.m("closed");
        return false;
    }

    public final long read(v50 v50Var, long j) {
        v50Var.getClass();
        if (j < 0) {
            p70.q(dr0.g(j, "byteCount < 0: "));
            return 0L;
        }
        if (this.z) {
            a66.m("closed");
            return 0L;
        }
        v50 v50Var2 = this.y;
        if (v50Var2.y == 0) {
            if (j == 0) {
                return 0L;
            }
            if (this.x.read(v50Var2, 8192L) == -1) {
                return -1L;
            }
        }
        return v50Var2.read(v50Var, Math.min(j, v50Var2.y));
    }

    @Override // defpackage.q60
    public final byte readByte() {
        w0(1L);
        return this.y.readByte();
    }

    @Override // defpackage.q60
    public final void readFully(byte[] bArr) throws EOFException {
        v50 v50Var = this.y;
        bArr.getClass();
        try {
            w0(bArr.length);
            v50Var.readFully(bArr);
        } catch (EOFException e) {
            int i = 0;
            while (true) {
                long j = v50Var.y;
                if (j <= 0) {
                    throw e;
                }
                int i2 = v50Var.read(bArr, i, (int) j);
                if (i2 == -1) {
                    throw new AssertionError();
                }
                i += i2;
            }
        }
    }

    @Override // defpackage.q60
    public final int readInt() {
        w0(4L);
        return this.y.readInt();
    }

    @Override // defpackage.q60
    public final long readLong() {
        w0(8L);
        return this.y.readLong();
    }

    @Override // defpackage.q60
    public final short readShort() {
        w0(2L);
        return this.y.readShort();
    }

    @Override // defpackage.q60
    public final v50 s() {
        return this.y;
    }

    @Override // defpackage.q60
    public final void skip(long j) {
        if (this.z) {
            a66.m("closed");
            return;
        }
        while (j > 0) {
            v50 v50Var = this.y;
            if (v50Var.y == 0 && this.x.read(v50Var, 8192L) == -1) {
                p70.p();
                return;
            } else {
                long jMin = Math.min(j, v50Var.y);
                v50Var.skip(jMin);
                j -= jMin;
            }
        }
    }

    @Override // defpackage.q60
    public final x80 t(long j) {
        w0(j);
        return this.y.t(j);
    }

    public final nb7 timeout() {
        return this.x.timeout();
    }

    public final String toString() {
        return "buffer(" + this.x + ')';
    }

    @Override // defpackage.q60
    public final void w0(long j) {
        if (f0(j)) {
            return;
        }
        p70.p();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        v50 v50Var = this.y;
        if (v50Var.y == 0 && this.x.read(v50Var, 8192L) == -1) {
            return -1;
        }
        return v50Var.read(byteBuffer);
    }
}
