package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class la2 extends u07 {
    public ma2 n;
    public x40 o;

    public final long b(y05 y05Var) {
        byte[] bArr = y05Var.a;
        if (bArr[0] != -1) {
            return -1L;
        }
        int i = (bArr[2] & 255) >> 4;
        if (i == 6 || i == 7) {
            y05Var.O(4);
            y05Var.I();
        }
        int iZ = v05.Z(i, y05Var);
        y05Var.N(0);
        return iZ;
    }

    public final boolean c(y05 y05Var, long j, ba5 ba5Var) {
        byte[] bArr = y05Var.a;
        ma2 ma2Var = this.n;
        if (ma2Var == null) {
            ma2 ma2Var2 = new ma2(bArr, 17);
            this.n = ma2Var2;
            te2 te2VarA = ma2Var2.c(Arrays.copyOfRange(bArr, 9, y05Var.c), null).a();
            te2VarA.l = je4.p("audio/ogg");
            ba5Var.x = new ue2(te2VarA);
            return true;
        }
        byte b = bArr[0];
        if ((b & 127) != 3) {
            if (b != -1) {
                return true;
            }
            x40 x40Var = this.o;
            if (x40Var != null) {
                x40Var.x = j;
                ba5Var.y = x40Var;
            }
            ((ue2) ba5Var.x).getClass();
            return false;
        }
        ba5 ba5VarB0 = hm5.b0(y05Var);
        ma2 ma2Var3 = new ma2(ma2Var.a, ma2Var.b, ma2Var.c, ma2Var.d, ma2Var.e, ma2Var.g, ma2Var.h, ma2Var.j, ba5VarB0, ma2Var.l);
        this.n = ma2Var3;
        x40 x40Var2 = new x40();
        x40Var2.z = ma2Var3;
        x40Var2.A = ba5VarB0;
        x40Var2.x = -1L;
        x40Var2.y = -1L;
        this.o = x40Var2;
        return true;
    }

    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = null;
            this.o = null;
        }
    }
}
