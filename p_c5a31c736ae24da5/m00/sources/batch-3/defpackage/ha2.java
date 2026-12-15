package defpackage;

import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ha2 implements f00 {
    public final ma2 x;
    public final int y;
    public final ka2 z = new ka2(0);

    public ha2(ma2 ma2Var, int i) {
        this.x = ma2Var;
        this.y = i;
    }

    public final long a(b12 b12Var) {
        ka2 ka2Var;
        ma2 ma2Var;
        int iP;
        while (true) {
            long jI = b12Var.i();
            long length = b12Var.getLength() - 6;
            ka2Var = this.z;
            ma2Var = this.x;
            if (jI >= length) {
                break;
            }
            long jI2 = b12Var.i();
            y05 y05Var = new y05(17);
            int i = 0;
            boolean zD = false;
            b12Var.x(y05Var.a, 0, 2);
            char cG = y05Var.g(0, ByteOrder.BIG_ENDIAN);
            int i2 = this.y;
            if (cG != i2) {
                b12Var.r();
                b12Var.k((int) (jI2 - b12Var.getPosition()));
            } else {
                byte[] bArr = y05Var.a;
                while (i < 15 && (iP = b12Var.p(bArr, 2 + i, 15 - i)) != -1) {
                    i += iP;
                }
                y05Var.M(i + 2);
                b12Var.r();
                b12Var.k((int) (jI2 - b12Var.getPosition()));
                zD = v05.D(y05Var, ma2Var, i2, ka2Var);
            }
            if (zD) {
                break;
            }
            b12Var.k(1);
        }
        if (b12Var.i() < b12Var.getLength() - 6) {
            return ka2Var.b;
        }
        b12Var.k((int) (b12Var.getLength() - b12Var.i()));
        return ma2Var.j;
    }

    @Override // defpackage.f00
    public final e00 b(b12 b12Var, long j) {
        long position = b12Var.getPosition();
        long jA = a(b12Var);
        long jI = b12Var.i();
        b12Var.k(Math.max(6, this.x.c));
        long jA2 = a(b12Var);
        long jI2 = b12Var.i();
        if (jA > j || jA2 <= j) {
            return jA2 <= j ? new e00(jA2, jI2, -2) : new e00(jA, position, -1);
        }
        return new e00(-9223372036854775807L, jI, 0);
    }
}
