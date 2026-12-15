package defpackage;

import java.io.EOFException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class v9 implements a12 {
    public static final int[] q = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] r = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] s;
    public static final byte[] t;
    public final ii1 b;
    public boolean c;
    public long d;
    public int e;
    public int f;
    public int h;
    public long i;
    public c12 j;
    public pd7 k;
    public pd7 l;
    public zh6 m;
    public boolean n;
    public long o;
    public boolean p;
    public final byte[] a = new byte[1];
    public int g = -1;

    static {
        String str = sq7.a;
        Charset charset = StandardCharsets.UTF_8;
        s = "#!AMR\n".getBytes(charset);
        t = "#!AMR-WB\n".getBytes(charset);
    }

    public v9() {
        ii1 ii1Var = new ii1();
        this.b = ii1Var;
        this.l = ii1Var;
    }

    public final int b(b12 b12Var, ka2 ka2Var) throws b15 {
        b12 b12Var2;
        this.k.getClass();
        String str = sq7.a;
        if (b12Var.getPosition() == 0 && !h(b12Var)) {
            throw b15.a(null, "Could not find AMR header.");
        }
        if (!this.p) {
            this.p = true;
            boolean z = this.c;
            String str2 = z ? "audio/amr-wb" : "audio/amr";
            String str3 = z ? "audio/amr-wb" : "audio/3gpp";
            int i = z ? 16000 : 8000;
            int i2 = z ? r[8] : q[7];
            pd7 pd7Var = this.k;
            te2 te2Var = new te2();
            te2Var.l = je4.p(str2);
            te2Var.m = je4.p(str3);
            te2Var.n = i2;
            te2Var.E = 1;
            te2Var.F = i;
            d37.m(te2Var, pd7Var);
        }
        int i3 = 0;
        if (this.f == 0) {
            try {
                int iG = g(b12Var);
                this.e = iG;
                this.f = iG;
                if (this.g == -1) {
                    b12Var.getPosition();
                    this.g = this.e;
                }
                if (this.g == this.e) {
                    this.h++;
                }
                zh6 zh6Var = this.m;
                if (zh6Var instanceof k43) {
                    k43 k43Var = (k43) zh6Var;
                    long j = this.i + this.d + 20000;
                    long position = b12Var.getPosition() + ((long) this.e);
                    sw swVar = k43Var.b;
                    int i4 = swVar.y;
                    if (i4 == 0 || j - swVar.s(i4 - 1) >= 100000) {
                        sw swVar2 = k43Var.a;
                        sw swVar3 = k43Var.b;
                        if (swVar3.y == 0 && j > 0) {
                            swVar2.d(0L);
                            swVar3.d(0L);
                        }
                        swVar2.d(position);
                        swVar3.d(j);
                    }
                    if (this.n && Math.abs(this.o - j) < 20000) {
                        this.n = false;
                        this.l = this.k;
                    }
                }
            } catch (EOFException unused) {
                b12Var2 = b12Var;
            }
        }
        b12Var2 = b12Var;
        int iF = this.l.f(b12Var2, this.f, true);
        if (iF == -1) {
            i3 = -1;
        } else {
            int i5 = this.f - iF;
            this.f = i5;
            if (i5 <= 0) {
                this.l.a(this.d + this.i, 1, this.e, 0, null);
                this.d += 20000;
            }
        }
        b12Var2.getLength();
        if (this.m == null) {
            tu tuVar = new tu(-9223372036854775807L);
            this.m = tuVar;
            this.j.v(tuVar);
        }
        if (i3 == -1) {
            zh6 zh6Var2 = this.m;
            if (zh6Var2 instanceof k43) {
                long j2 = this.i + this.d;
                ((k43) zh6Var2).c = j2;
                this.j.v(zh6Var2);
                this.k.d(j2);
            }
        }
        return i3;
    }

    public final boolean c(b12 b12Var) {
        return h(b12Var);
    }

    public final void d(long j, long j2) {
        this.d = 0L;
        this.e = 0;
        this.f = 0;
        this.o = j2;
        zh6 zh6Var = this.m;
        if (!(zh6Var instanceof k43)) {
            if (j == 0 || !(zh6Var instanceof mq0)) {
                this.i = 0L;
                return;
            } else {
                mq0 mq0Var = (mq0) zh6Var;
                this.i = (Math.max(0L, j - mq0Var.b) * 8000000) / ((long) mq0Var.e);
                return;
            }
        }
        k43 k43Var = (k43) zh6Var;
        sw swVar = k43Var.b;
        long jS = swVar.y == 0 ? -9223372036854775807L : swVar.s(sq7.c(k43Var.a, j));
        this.i = jS;
        if (Math.abs(this.o - jS) < 20000) {
            return;
        }
        this.n = true;
        this.l = this.b;
    }

    public final void f(c12 c12Var) {
        this.j = c12Var;
        pd7 pd7VarU = c12Var.u(0, 1);
        this.k = pd7VarU;
        this.l = pd7VarU;
        c12Var.o();
    }

    public final int g(b12 b12Var) throws b15 {
        boolean z;
        b12Var.r();
        byte[] bArr = this.a;
        b12Var.x(bArr, 0, 1);
        byte b = bArr[0];
        if ((b & 131) > 0) {
            throw b15.a(null, "Invalid padding bits for frame header " + ((int) b));
        }
        int i = (b >> 3) & 15;
        if (i >= 0 && i <= 15 && (((z = this.c) && (i < 10 || i > 13)) || (!z && (i < 12 || i > 14)))) {
            return z ? r[i] : q[i];
        }
        StringBuilder sb = new StringBuilder("Illegal AMR ");
        sb.append(this.c ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i);
        throw b15.a(null, sb.toString());
    }

    public final boolean h(b12 b12Var) {
        b12Var.r();
        byte[] bArr = s;
        byte[] bArr2 = new byte[bArr.length];
        b12Var.x(bArr2, 0, bArr.length);
        if (Arrays.equals(bArr2, bArr)) {
            this.c = false;
            b12Var.t(bArr.length);
            return true;
        }
        b12Var.r();
        byte[] bArr3 = t;
        byte[] bArr4 = new byte[bArr3.length];
        b12Var.x(bArr4, 0, bArr3.length);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.c = true;
        b12Var.t(bArr3.length);
        return true;
    }

    public final void a() {
    }
}
