package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.util.Random;
import java.util.zip.Deflater;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class w18 implements Closeable {
    public final boolean A;
    public final long B;
    public final v50 C;
    public final v50 D;
    public boolean E;
    public oc4 F;
    public final byte[] G;
    public final s50 H;
    public final p60 x;
    public final Random y;
    public final boolean z;

    public w18(p60 p60Var, Random random, boolean z, boolean z2, long j) {
        p60Var.getClass();
        this.x = p60Var;
        this.y = random;
        this.z = z;
        this.A = z2;
        this.B = j;
        this.C = new v50();
        this.D = p60Var.f();
        this.G = new byte[4];
        this.H = new s50();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        oc4 oc4Var = this.F;
        if (oc4Var != null) {
            oc4Var.close();
        }
    }

    public final void e(x80 x80Var, int i) {
        if (this.E) {
            c82.l("closed");
            return;
        }
        int iC = x80Var.c();
        if (iC > 125) {
            p70.s("Payload size must be less than or equal to 125");
            return;
        }
        v50 v50Var = this.D;
        v50Var.F0(i | 128);
        v50Var.F0(iC | 128);
        byte[] bArr = this.G;
        bArr.getClass();
        this.y.nextBytes(bArr);
        int i2 = 0;
        v50Var.m29write(bArr, 0, bArr.length);
        if (iC > 0) {
            long j = v50Var.y;
            v50Var.E0(x80Var);
            s50 s50Var = this.H;
            s50Var.getClass();
            v50Var.K(s50Var);
            s50Var.q(j);
            int length = bArr.length;
            do {
                byte[] bArr2 = s50Var.B;
                int i3 = s50Var.C;
                int i4 = s50Var.D;
                if (bArr2 != null) {
                    while (i3 < i4) {
                        int i5 = i2 % length;
                        bArr2[i3] = (byte) (bArr2[i3] ^ bArr[i5]);
                        i3++;
                        i2 = i5 + 1;
                    }
                }
            } while (s50Var.i() != -1);
            s50Var.close();
        }
        this.x.flush();
    }

    public final void i(x80 x80Var, int i) throws IOException {
        x80Var.getClass();
        if (this.E) {
            c82.l("closed");
            return;
        }
        v50 v50Var = this.C;
        v50Var.E0(x80Var);
        int i2 = i | 128;
        if (this.z && x80Var.c() >= this.B) {
            oc4 oc4Var = this.F;
            if (oc4Var == null) {
                oc4Var = new oc4(0, this.A);
                this.F = oc4Var;
            }
            uc1 uc1Var = (uc1) oc4Var.B;
            v50 v50Var2 = oc4Var.z;
            if (v50Var2.y != 0) {
                p70.s("Failed requirement.");
                return;
            }
            if (oc4Var.y) {
                ((Deflater) oc4Var.A).reset();
            }
            uc1Var.write(v50Var, v50Var.y);
            uc1Var.flush();
            x80 x80Var2 = pc4.a;
            if (v50Var2.J(v50Var2.y - ((long) x80Var2.x.length), x80Var2, x80Var2.c())) {
                long j = v50Var2.y - 4;
                s50 s50VarK = v50Var2.K(vv.b);
                try {
                    s50VarK.p(j);
                    s50VarK.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        qj8.f(s50VarK, th);
                        throw th2;
                    }
                }
            } else {
                v50Var2.F0(0);
            }
            v50Var.write(v50Var2, v50Var2.y);
            i2 = i | 192;
        }
        long j2 = v50Var.y;
        v50 v50Var3 = this.D;
        v50Var3.F0(i2);
        if (j2 <= 125) {
            v50Var3.F0(((int) j2) | 128);
        } else if (j2 <= 65535) {
            v50Var3.F0(254);
            v50Var3.J0((int) j2);
        } else {
            v50Var3.F0(255);
            hi6 hi6VarD0 = v50Var3.D0(8);
            byte[] bArr = hi6VarD0.a;
            int i3 = hi6VarD0.c;
            bArr[i3] = (byte) ((j2 >>> 56) & 255);
            bArr[i3 + 1] = (byte) ((j2 >>> 48) & 255);
            bArr[i3 + 2] = (byte) ((j2 >>> 40) & 255);
            bArr[i3 + 3] = (byte) ((j2 >>> 32) & 255);
            bArr[i3 + 4] = (byte) ((j2 >>> 24) & 255);
            bArr[i3 + 5] = (byte) ((j2 >>> 16) & 255);
            bArr[i3 + 6] = (byte) ((j2 >>> 8) & 255);
            bArr[i3 + 7] = (byte) (j2 & 255);
            hi6VarD0.c = i3 + 8;
            v50Var3.y += 8;
        }
        byte[] bArr2 = this.G;
        bArr2.getClass();
        this.y.nextBytes(bArr2);
        v50Var3.m29write(bArr2, 0, bArr2.length);
        if (j2 > 0) {
            s50 s50Var = this.H;
            s50Var.getClass();
            v50Var.K(s50Var);
            s50Var.q(0L);
            int length = bArr2.length;
            int i4 = 0;
            do {
                byte[] bArr3 = s50Var.B;
                int i5 = s50Var.C;
                int i6 = s50Var.D;
                if (bArr3 != null) {
                    while (i5 < i6) {
                        int i7 = i4 % length;
                        bArr3[i5] = (byte) (bArr3[i5] ^ bArr2[i7]);
                        i5++;
                        i4 = i7 + 1;
                    }
                }
            } while (s50Var.i() != -1);
            s50Var.close();
        }
        v50Var3.write(v50Var, j2);
        this.x.v();
    }
}
