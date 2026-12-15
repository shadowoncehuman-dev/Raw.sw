package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class iy4 extends u07 {
    public static final byte[] o = {79, 112, 117, 115, 72, 101, 97, 100};
    public static final byte[] p = {79, 112, 117, 115, 84, 97, 103, 115};
    public boolean n;

    public static boolean e(y05 y05Var, byte[] bArr) {
        if (y05Var.a() < bArr.length) {
            return false;
        }
        int i = y05Var.b;
        byte[] bArr2 = new byte[bArr.length];
        y05Var.k(bArr2, 0, bArr.length);
        y05Var.N(i);
        return Arrays.equals(bArr2, bArr);
    }

    public final long b(y05 y05Var) {
        byte[] bArr = y05Var.a;
        return (((long) ((u07) this).i) * ej2.r(bArr[0], bArr.length > 1 ? bArr[1] : (byte) 0)) / 1000000;
    }

    public final boolean c(y05 y05Var, long j, ba5 ba5Var) {
        if (e(y05Var, o)) {
            byte[] bArrCopyOf = Arrays.copyOf(y05Var.a, y05Var.c);
            int i = bArrCopyOf[9] & 255;
            ArrayList arrayListD = ej2.d(bArrCopyOf);
            if (((ue2) ba5Var.x) == null) {
                te2 te2Var = new te2();
                te2Var.l = je4.p("audio/ogg");
                te2Var.m = je4.p("audio/opus");
                te2Var.E = i;
                te2Var.F = 48000;
                te2Var.p = arrayListD;
                ba5Var.x = new ue2(te2Var);
                return true;
            }
        } else {
            if (!e(y05Var, p)) {
                ((ue2) ba5Var.x).getClass();
                return false;
            }
            ((ue2) ba5Var.x).getClass();
            if (!this.n) {
                this.n = true;
                y05Var.O(8);
                jd4 jd4VarC = u53.C(e33.l(u53.E(y05Var, false, false).a));
                if (jd4VarC != null) {
                    te2 te2VarA = ((ue2) ba5Var.x).a();
                    te2VarA.k = jd4VarC.b(((ue2) ba5Var.x).l);
                    ba5Var.x = new ue2(te2VarA);
                    return true;
                }
            }
        }
        return true;
    }

    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = false;
        }
    }
}
