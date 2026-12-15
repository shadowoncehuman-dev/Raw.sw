package defpackage;

import android.net.Uri;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class my2 implements w21 {
    public final byte[] A;
    public int B;
    public final w21 x;
    public final int y;
    public final pc5 z;

    public my2(w21 w21Var, int i, pc5 pc5Var) {
        t78.g(i > 0);
        this.x = w21Var;
        this.y = i;
        this.z = pc5Var;
        this.A = new byte[1];
        this.B = i;
    }

    public final Uri b() {
        return this.x.b();
    }

    public final void close() {
        throw new UnsupportedOperationException();
    }

    public final long e(f31 f31Var) {
        throw new UnsupportedOperationException();
    }

    public final Map q() {
        return this.x.q();
    }

    public final int read(byte[] bArr, int i, int i2) {
        int i3 = this.B;
        w21 w21Var = this.x;
        if (i3 == 0) {
            byte[] bArr2 = this.A;
            int i4 = 0;
            if (w21Var.read(bArr2, 0, 1) != -1) {
                int i5 = (bArr2[0] & 255) << 4;
                if (i5 != 0) {
                    byte[] bArr3 = new byte[i5];
                    int i6 = i5;
                    while (i6 > 0) {
                        int i7 = w21Var.read(bArr3, i4, i6);
                        if (i7 != -1) {
                            i4 += i7;
                            i6 -= i7;
                        }
                    }
                    while (i5 > 0 && bArr3[i5 - 1] == 0) {
                        i5--;
                    }
                    if (i5 > 0) {
                        y05 y05Var = new y05(bArr3, i5);
                        pc5 pc5Var = this.z;
                        long jMax = !pc5Var.I ? pc5Var.F : Math.max(pc5Var.J.y(true), pc5Var.F);
                        int iA = y05Var.a();
                        pd7 pd7Var = pc5Var.H;
                        pd7Var.getClass();
                        pd7Var.e(iA, y05Var);
                        pd7Var.a(jMax, 1, iA, 0, null);
                        pc5Var.I = true;
                    }
                }
                this.B = this.y;
            }
            return -1;
        }
        int i8 = w21Var.read(bArr, i, Math.min(this.B, i2));
        if (i8 != -1) {
            this.B -= i8;
        }
        return i8;
    }

    public final void w(h71 h71Var) {
        h71Var.getClass();
        this.x.w(h71Var);
    }
}
