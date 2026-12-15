package defpackage;

import android.util.Pair;
import io.sentry.a2;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x08 implements a12 {
    public c12 a;
    public pd7 b;
    public v08 e;
    public int c = 0;
    public long d = -1L;
    public int f = -1;
    public long g = -1L;

    /* JADX WARN: Code duplicated, block: B:82:0x021d */
    public final int b(b12 b12Var, ka2 ka2Var) throws b15 {
        byte[] bArr;
        int i;
        this.b.getClass();
        String str = sq7.a;
        int i2 = this.c;
        int iB = 4;
        if (i2 == 0) {
            t78.s(b12Var.getPosition() == 0);
            int i3 = this.f;
            if (i3 != -1) {
                b12Var.t(i3);
                this.c = 4;
                return 0;
            }
            if (!x78.e(b12Var)) {
                throw b15.a(null, "Unsupported or unrecognized wav file type.");
            }
            b12Var.t((int) (b12Var.i() - b12Var.getPosition()));
            this.c = 1;
            return 0;
        }
        long jP = -1;
        if (i2 == 1) {
            y05 y05Var = new y05(8);
            x53 x53VarC = x53.c(b12Var, y05Var);
            if (x53VarC.x != 1685272116) {
                b12Var.r();
            } else {
                b12Var.k(8);
                y05Var.N(0);
                b12Var.x(y05Var.a, 0, 8);
                jP = y05Var.p();
                b12Var.t(((int) x53VarC.y) + 8);
            }
            this.d = jP;
            this.c = 2;
            return 0;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                if (i2 != 4) {
                    a2.f();
                    return 0;
                }
                t78.s(this.g != -1);
                long position = this.g - b12Var.getPosition();
                v08 v08Var = this.e;
                v08Var.getClass();
                return v08Var.b(b12Var, position) ? -1 : 0;
            }
            b12Var.r();
            x53 x53VarD = x78.D(1684108385, b12Var, new y05(8));
            b12Var.t(8);
            Pair pairCreate = Pair.create(Long.valueOf(b12Var.getPosition()), Long.valueOf(x53VarD.y));
            this.f = ((Long) pairCreate.first).intValue();
            long jLongValue = ((Long) pairCreate.second).longValue();
            long j = this.d;
            if (j != -1 && jLongValue == 4294967295L) {
                jLongValue = j;
            }
            this.g = ((long) this.f) + jLongValue;
            long length = b12Var.getLength();
            if (length != -1 && this.g > length) {
                q40.I("WavExtractor", "Data exceeds input length: " + this.g + ", " + length);
                this.g = length;
            }
            v08 v08Var2 = this.e;
            v08Var2.getClass();
            v08Var2.c(this.f, this.g);
            this.c = 4;
            return 0;
        }
        y05 y05Var2 = new y05(16);
        long j2 = x78.D(1718449184, b12Var, y05Var2).y;
        t78.s(j2 >= 16);
        b12Var.x(y05Var2.a, 0, 16);
        y05Var2.N(0);
        int iT = y05Var2.t();
        int iT2 = y05Var2.t();
        int iS = y05Var2.s();
        y05Var2.s();
        int iT3 = y05Var2.t();
        int iT4 = y05Var2.t();
        int i4 = ((int) j2) - 16;
        if (i4 > 0) {
            bArr = new byte[i4];
            b12Var.x(bArr, 0, i4);
            if (iT == 65534 && i4 == 24) {
                y05 y05Var3 = new y05(bArr);
                y05Var3.t();
                int iT5 = y05Var3.t();
                if (iT5 != 0 && iT5 != iT4) {
                    throw b15.c("validBits ( " + iT5 + ")  != bitsPerSample( " + iT4 + ") are not supported");
                }
                int iS2 = y05Var3.s();
                if ((iS2 >> 18) != 0) {
                    throw b15.c("invalid channel mask " + iS2);
                }
                if (iS2 != 0 && Integer.bitCount(iS2) != iT2) {
                    throw b15.c("invalid number of channels (" + Integer.bitCount(iS2) + ") in channel mask " + iS2);
                }
                iT = y05Var3.t();
                byte[] bArr2 = new byte[14];
                y05Var3.k(bArr2, 0, 14);
                if (!Arrays.equals(bArr2, x78.c) && !Arrays.equals(bArr2, x78.d)) {
                    throw b15.c("invalid wav format extension guid");
                }
            }
        } else {
            bArr = sq7.b;
        }
        b12Var.t((int) (b12Var.i() - b12Var.getPosition()));
        a50 a50Var = new a50();
        a50Var.x = iT2;
        a50Var.y = iS;
        a50Var.z = iT3;
        a50Var.A = iT4;
        a50Var.B = bArr;
        if (iT == 17) {
            this.e = new u08(this.a, this.b, a50Var);
        } else if (iT == 6) {
            this.e = new w08(this.a, this.b, a50Var, "audio/g711-alaw", -1);
        } else if (iT == 7) {
            this.e = new w08(this.a, this.b, a50Var, "audio/g711-mlaw", -1);
        } else {
            if (iT == 1) {
                iB = sq7.B(iT4, ByteOrder.LITTLE_ENDIAN);
                i = iB;
            } else {
                if (iT != 3) {
                    if (iT == 65534) {
                        iB = sq7.B(iT4, ByteOrder.LITTLE_ENDIAN);
                        i = iB;
                    }
                } else if (iT4 == 32) {
                    i = iB;
                }
                i = 0;
            }
            if (i == 0) {
                throw b15.c("Unsupported WAV format type: " + iT);
            }
            this.e = new w08(this.a, this.b, a50Var, "audio/raw", i);
        }
        this.c = 3;
        return 0;
    }

    public final boolean c(b12 b12Var) {
        return x78.e(b12Var);
    }

    public final void d(long j, long j2) {
        this.c = j == 0 ? 0 : 4;
        v08 v08Var = this.e;
        if (v08Var != null) {
            v08Var.a(j2);
        }
    }

    public final void f(c12 c12Var) {
        this.a = c12Var;
        this.b = c12Var.u(0, 1);
        c12Var.o();
    }

    public final void a() {
    }
}
