package defpackage;

import android.media.MediaCodec;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class oc6 {
    public final r9 a;
    public final int b;
    public final y05 c;
    public x40 d;
    public x40 e;
    public x40 f;
    public long g;

    public oc6(r9 r9Var) {
        this.a = r9Var;
        int iP = r9Var.p();
        this.b = iP;
        this.c = new y05(32);
        x40 x40Var = new x40(0L, iP);
        this.d = x40Var;
        this.e = x40Var;
        this.f = x40Var;
    }

    public static x40 c(x40 x40Var, long j, ByteBuffer byteBuffer, int i) {
        while (j >= x40Var.y) {
            x40Var = (x40) x40Var.A;
        }
        while (i > 0) {
            int iMin = Math.min(i, (int) (x40Var.y - j));
            q9 q9Var = (q9) x40Var.z;
            byteBuffer.put(q9Var.a, ((int) (j - x40Var.x)) + q9Var.b, iMin);
            i -= iMin;
            j += (long) iMin;
            if (j == x40Var.y) {
                x40Var = (x40) x40Var.A;
            }
        }
        return x40Var;
    }

    public static x40 d(x40 x40Var, long j, byte[] bArr, int i) {
        while (j >= x40Var.y) {
            x40Var = (x40) x40Var.A;
        }
        int i2 = i;
        while (i2 > 0) {
            int iMin = Math.min(i2, (int) (x40Var.y - j));
            q9 q9Var = (q9) x40Var.z;
            System.arraycopy(q9Var.a, ((int) (j - x40Var.x)) + q9Var.b, bArr, i - i2, iMin);
            i2 -= iMin;
            j += (long) iMin;
            if (j == x40Var.y) {
                x40Var = (x40) x40Var.A;
            }
        }
        return x40Var;
    }

    public static x40 e(x40 x40Var, i61 i61Var, ud0 ud0Var, y05 y05Var) {
        if (i61Var.i(1073741824)) {
            long j = ud0Var.y;
            int iH = 1;
            y05Var.K(1);
            x40 x40VarD = d(x40Var, j, y05Var.a, 1);
            long j2 = j + 1;
            byte b = y05Var.a[0];
            boolean z = (b & 128) != 0;
            int i = b & 127;
            hp0 hp0Var = i61Var.A;
            byte[] bArr = (byte[]) hp0Var.e;
            if (bArr == null) {
                hp0Var.e = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            x40Var = d(x40VarD, j2, (byte[]) hp0Var.e, i);
            long j3 = j2 + ((long) i);
            if (z) {
                y05Var.K(2);
                x40Var = d(x40Var, j3, y05Var.a, 2);
                j3 += 2;
                iH = y05Var.H();
            }
            int[] iArr = (int[]) hp0Var.g;
            if (iArr == null || iArr.length < iH) {
                iArr = new int[iH];
            }
            int[] iArr2 = (int[]) hp0Var.h;
            if (iArr2 == null || iArr2.length < iH) {
                iArr2 = new int[iH];
            }
            if (z) {
                int i2 = iH * 6;
                y05Var.K(i2);
                x40Var = d(x40Var, j3, y05Var.a, i2);
                j3 += (long) i2;
                y05Var.N(0);
                for (int i3 = 0; i3 < iH; i3++) {
                    iArr[i3] = y05Var.H();
                    iArr2[i3] = y05Var.E();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = ud0Var.x - ((int) (j3 - ud0Var.y));
            }
            od7 od7Var = (od7) ud0Var.z;
            String str = sq7.a;
            byte[] bArr2 = od7Var.b;
            byte[] bArr3 = (byte[]) hp0Var.e;
            int i4 = od7Var.a;
            int i5 = od7Var.c;
            int i6 = od7Var.d;
            hp0Var.b = iH;
            hp0Var.g = iArr;
            hp0Var.h = iArr2;
            hp0Var.f = bArr2;
            hp0Var.e = bArr3;
            hp0Var.a = i4;
            hp0Var.c = i5;
            hp0Var.d = i6;
            MediaCodec.CryptoInfo cryptoInfo = (MediaCodec.CryptoInfo) hp0Var.i;
            cryptoInfo.numSubSamples = iH;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = i4;
            s58 s58Var = (s58) hp0Var.j;
            s58Var.getClass();
            MediaCodec.CryptoInfo.Pattern pattern = (MediaCodec.CryptoInfo.Pattern) s58Var.z;
            pattern.set(i5, i6);
            ((MediaCodec.CryptoInfo) s58Var.y).setPattern(pattern);
            long j4 = ud0Var.y;
            int i7 = (int) (j3 - j4);
            ud0Var.y = j4 + ((long) i7);
            ud0Var.x -= i7;
        }
        if (!i61Var.i(268435456)) {
            i61Var.z(ud0Var.x);
            return c(x40Var, ud0Var.y, i61Var.B, ud0Var.x);
        }
        y05Var.K(4);
        x40 x40VarD2 = d(x40Var, ud0Var.y, y05Var.a, 4);
        int iE = y05Var.E();
        ud0Var.y += 4;
        ud0Var.x -= 4;
        i61Var.z(iE);
        x40 x40VarC = c(x40VarD2, ud0Var.y, i61Var.B, iE);
        ud0Var.y += (long) iE;
        int i8 = ud0Var.x - iE;
        ud0Var.x = i8;
        ByteBuffer byteBuffer = i61Var.E;
        if (byteBuffer == null || byteBuffer.capacity() < i8) {
            i61Var.E = ByteBuffer.allocate(i8);
        } else {
            i61Var.E.clear();
        }
        return c(x40VarC, ud0Var.y, i61Var.E, ud0Var.x);
    }

    public final void a(long j) {
        x40 x40Var;
        if (j == -1) {
            return;
        }
        while (true) {
            x40Var = this.d;
            if (j < x40Var.y) {
                break;
            }
            this.a.g((q9) x40Var.z);
            x40 x40Var2 = this.d;
            x40Var2.z = null;
            x40 x40Var3 = (x40) x40Var2.A;
            x40Var2.A = null;
            this.d = x40Var3;
        }
        if (this.e.x < x40Var.x) {
            this.e = x40Var;
        }
    }

    public final int b(int i) {
        x40 x40Var = this.f;
        if (((q9) x40Var.z) == null) {
            q9 q9VarH = this.a.h();
            x40 x40Var2 = new x40(this.f.y, this.b);
            x40Var.z = q9VarH;
            x40Var.A = x40Var2;
        }
        return Math.min(i, (int) (this.f.y - this.g));
    }
}
