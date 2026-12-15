package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bs2 {
    public final List a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final float l;
    public final int m;
    public final String n;
    public final fk6 o;

    public bs2(List list, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, float f, int i11, String str, fk6 fk6Var) {
        this.a = list;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.g = i6;
        this.h = i7;
        this.i = i8;
        this.j = i9;
        this.k = i10;
        this.l = f;
        this.m = i11;
        this.n = str;
        this.o = fk6Var;
    }

    public static bs2 a(y05 y05Var, boolean z, fk6 fk6Var) throws b15 {
        boolean z2;
        fa2 fa2VarF;
        int i = 4;
        try {
            if (z) {
                y05Var.O(4);
            } else {
                y05Var.O(21);
            }
            int iA = y05Var.A() & 3;
            int iA2 = y05Var.A();
            int i2 = y05Var.b;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                z2 = true;
                if (i4 >= iA2) {
                    break;
                }
                y05Var.O(1);
                int iH = y05Var.H();
                for (int i6 = 0; i6 < iH; i6++) {
                    int iH2 = y05Var.H();
                    i5 += iH2 + 4;
                    y05Var.O(iH2);
                }
                i4++;
            }
            y05Var.N(i2);
            byte[] bArr = new byte[i5];
            fk6 fk6Var2 = fk6Var;
            int i7 = -1;
            int i8 = -1;
            int i9 = -1;
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = -1;
            int i15 = -1;
            int i16 = -1;
            float f = 1.0f;
            String strA = null;
            int i17 = 0;
            int i18 = 0;
            while (i17 < iA2) {
                int iA3 = y05Var.A() & 63;
                int iH3 = y05Var.H();
                int i19 = i3;
                fk6 fk6VarH = fk6Var2;
                while (i19 < iH3) {
                    boolean z3 = z2;
                    int iH4 = y05Var.H();
                    int i20 = iA;
                    System.arraycopy(ej2.c, i3, bArr, i18, i);
                    int i21 = i18 + 4;
                    System.arraycopy(y05Var.a, y05Var.b, bArr, i21, iH4);
                    if (iA3 == 32 && i19 == 0) {
                        fk6VarH = ej2.H(bArr, i21, i21 + iH4);
                    } else if (iA3 == 33 && i19 == 0) {
                        ri4 ri4VarG = ej2.G(bArr, i21, i21 + iH4, fk6VarH);
                        i7 = ri4VarG.a + 1;
                        i8 = ri4VarG.g;
                        int i22 = ri4VarG.h;
                        i10 = ri4VarG.c + 8;
                        i11 = ri4VarG.d + 8;
                        int i23 = ri4VarG.k;
                        i9 = i22;
                        int i24 = ri4VarG.l;
                        int i25 = ri4VarG.m;
                        float f2 = ri4VarG.i;
                        int i26 = ri4VarG.j;
                        pi4 pi4Var = ri4VarG.b;
                        if (pi4Var != null) {
                            strA = mk0.a(pi4Var.a, pi4Var.b, pi4Var.c, pi4Var.d, pi4Var.e, pi4Var.f);
                        }
                        i16 = i26;
                        f = f2;
                        i14 = i25;
                        i13 = i24;
                        i12 = i23;
                        i3 = 0;
                    } else if (iA3 != 39 || i19 != 0 || (fa2VarF = ej2.F(bArr, i21, i21 + iH4)) == null || fk6VarH == null) {
                        i3 = 0;
                    } else {
                        i3 = 0;
                        i15 = fa2VarF.x == ((oi4) ((e33) fk6VarH.x).get(0)).b ? 4 : 5;
                    }
                    i18 = i21 + iH4;
                    y05Var.O(iH4);
                    i19++;
                    z2 = z3;
                    iA = i20;
                    i = 4;
                }
                i17++;
                fk6Var2 = fk6VarH;
                i = 4;
            }
            return new bs2(i5 == 0 ? Collections.EMPTY_LIST : Collections.singletonList(bArr), iA + 1, i7, i8, i9, i10, i11, i12, i13, i14, i15, f, i16, strA, fk6Var2);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw b15.a(e, "Error parsing".concat(z ? "L-HEVC config" : "HEVC config"));
        }
    }
}
