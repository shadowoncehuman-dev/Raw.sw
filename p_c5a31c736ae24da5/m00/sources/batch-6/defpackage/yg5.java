package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yg5 {
    public final /* synthetic */ int a;
    public final qb7 b;
    public final y05 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public long g;
    public long h;
    public long i;

    public yg5(int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = new qb7(0L);
                this.g = -9223372036854775807L;
                this.h = -9223372036854775807L;
                this.i = -9223372036854775807L;
                this.c = new y05();
                break;
            default:
                this.b = new qb7(0L);
                this.g = -9223372036854775807L;
                this.h = -9223372036854775807L;
                this.i = -9223372036854775807L;
                this.c = new y05();
                break;
        }
    }

    public static int b(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    public static long c(y05 y05Var) {
        int i = y05Var.b;
        if (y05Var.a() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        y05Var.k(bArr, 0, 9);
        y05Var.N(i);
        byte b = bArr[0];
        if ((b & 196) == 68) {
            byte b2 = bArr[2];
            if ((b2 & 4) == 4) {
                byte b3 = bArr[4];
                if ((b3 & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3) {
                    long j = b;
                    long j2 = b2;
                    return ((j2 & 3) << 13) | ((j & 3) << 28) | (((56 & j) >> 3) << 30) | ((((long) bArr[1]) & 255) << 20) | (((j2 & 248) >> 3) << 15) | ((((long) bArr[3]) & 255) << 5) | ((((long) b3) & 248) >> 3);
                }
            }
        }
        return -9223372036854775807L;
    }

    public final void a(b12 b12Var) {
        int i = this.a;
        y05 y05Var = this.c;
        switch (i) {
            case 0:
                byte[] bArr = sq7.b;
                y05Var.getClass();
                y05Var.L(bArr, bArr.length);
                this.d = true;
                b12Var.r();
                break;
            default:
                byte[] bArr2 = sq7.b;
                y05Var.getClass();
                y05Var.L(bArr2, bArr2.length);
                this.d = true;
                b12Var.r();
                break;
        }
    }
}
