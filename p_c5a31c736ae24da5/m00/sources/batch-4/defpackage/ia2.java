package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ia2 {
    public final b00 a;
    public final f00 b;
    public c00 c;
    public final int d;

    public ia2(d00 d00Var, f00 f00Var, long j, long j2, long j3, long j4, long j5, int i) {
        this.b = f00Var;
        this.d = i;
        this.a = new b00(d00Var, j, j2, j3, j4, j5);
    }

    public static int a(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    public static int c(b12 b12Var, long j, ka2 ka2Var) {
        if (j == b12Var.getPosition()) {
            return 0;
        }
        ka2Var.b = j;
        return 1;
    }

    public final int b(b12 b12Var, ka2 ka2Var) {
        while (true) {
            c00 c00Var = this.c;
            c00Var.getClass();
            long j = c00Var.f;
            long j2 = c00Var.g;
            long j3 = c00Var.h;
            long j4 = j2 - j;
            long j5 = this.d;
            f00 f00Var = this.b;
            if (j4 <= j5) {
                this.c = null;
                f00Var.e();
                return c(b12Var, j, ka2Var);
            }
            long position = j3 - b12Var.getPosition();
            if (position < 0 || position > 262144) {
                return c(b12Var, j3, ka2Var);
            }
            b12Var.t((int) position);
            b12Var.r();
            e00 e00VarB = f00Var.b(b12Var, c00Var.b);
            int i = e00VarB.c;
            long j6 = e00VarB.a;
            long j7 = e00VarB.b;
            if (i == -3) {
                this.c = null;
                f00Var.e();
                return c(b12Var, j3, ka2Var);
            }
            if (i == -2) {
                c00Var.d = j6;
                c00Var.f = j7;
                c00Var.h = c00.a(c00Var.b, j6, c00Var.e, j7, c00Var.g, c00Var.c);
            } else {
                if (i != -1) {
                    if (i != 0) {
                        a66.m("Invalid case");
                        return 0;
                    }
                    long position2 = j7 - b12Var.getPosition();
                    if (position2 >= 0 && position2 <= 262144) {
                        b12Var.t((int) position2);
                    }
                    this.c = null;
                    f00Var.e();
                    return c(b12Var, j7, ka2Var);
                }
                c00Var.e = j6;
                c00Var.g = j7;
                c00Var.h = c00.a(c00Var.b, c00Var.d, j6, c00Var.f, j7, c00Var.c);
            }
        }
    }

    public final void d(long j) {
        c00 c00Var = this.c;
        if (c00Var == null || c00Var.a != j) {
            b00 b00Var = this.a;
            this.c = new c00(j, b00Var.a.b(j), b00Var.c, b00Var.d, b00Var.e, b00Var.f);
        }
    }
}
