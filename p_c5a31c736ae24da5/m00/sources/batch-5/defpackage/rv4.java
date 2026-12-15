package defpackage;

import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rv4 {
    public final sv4 a = new sv4();
    public final y05 b = new y05(new byte[65025], 0);
    public int c = -1;
    public int d;
    public boolean e;

    public final int a(int i) {
        int i2;
        int i3 = 0;
        this.d = 0;
        do {
            int i4 = this.d;
            int i5 = i + i4;
            sv4 sv4Var = this.a;
            if (i5 >= sv4Var.c) {
                break;
            }
            int[] iArr = sv4Var.f;
            this.d = i4 + 1;
            i2 = iArr[i5];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    public final boolean b(b12 b12Var) {
        int i;
        t78.s(b12Var != null);
        boolean z = this.e;
        y05 y05Var = this.b;
        if (z) {
            this.e = false;
            y05Var.K(0);
        }
        while (!this.e) {
            int i2 = this.c;
            sv4 sv4Var = this.a;
            if (i2 < 0) {
                if (sv4Var.b(b12Var, -1L) && sv4Var.a(b12Var, true)) {
                    int iA = sv4Var.d;
                    if ((sv4Var.a & 1) == 1 && y05Var.c == 0) {
                        iA += a(0);
                        i = this.d;
                    } else {
                        i = 0;
                    }
                    try {
                        b12Var.t(iA);
                        this.c = i;
                    } catch (EOFException unused) {
                    }
                }
                return false;
            }
            int iA2 = a(this.c);
            int i3 = this.c + this.d;
            if (iA2 > 0) {
                y05Var.c(y05Var.c + iA2);
                try {
                    b12Var.readFully(y05Var.a, y05Var.c, iA2);
                    y05Var.M(y05Var.c + iA2);
                    this.e = sv4Var.f[i3 + (-1)] != 255;
                } catch (EOFException unused2) {
                    return false;
                }
            }
            if (i3 == sv4Var.c) {
                i3 = -1;
            }
            this.c = i3;
        }
        return true;
    }
}
