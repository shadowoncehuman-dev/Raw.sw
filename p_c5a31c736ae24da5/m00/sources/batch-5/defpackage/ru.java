package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ru {
    public final ArrayList a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final float k;
    public final String l;

    public ru(ArrayList arrayList, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, float f, String str) {
        this.a = arrayList;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.g = i6;
        this.h = i7;
        this.i = i8;
        this.j = i9;
        this.k = f;
        this.l = str;
    }

    public static ru a(y05 y05Var) throws b15 {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        float f;
        int i7;
        int i8;
        try {
            y05Var.O(4);
            int iA = (y05Var.A() & 3) + 1;
            if (iA == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iA2 = y05Var.A() & 31;
            for (int i9 = 0; i9 < iA2; i9++) {
                int iH = y05Var.H();
                int i10 = y05Var.b;
                y05Var.O(iH);
                byte[] bArr = y05Var.a;
                byte[] bArr2 = new byte[iH + 4];
                System.arraycopy(mk0.a, 0, bArr2, 0, 4);
                System.arraycopy(bArr, i10, bArr2, 4, iH);
                arrayList.add(bArr2);
            }
            int iA3 = y05Var.A();
            for (int i11 = 0; i11 < iA3; i11++) {
                int iH2 = y05Var.H();
                int i12 = y05Var.b;
                y05Var.O(iH2);
                byte[] bArr3 = y05Var.a;
                byte[] bArr4 = new byte[iH2 + 4];
                System.arraycopy(mk0.a, 0, bArr4, 0, 4);
                System.arraycopy(bArr3, i12, bArr4, 4, iH2);
                arrayList.add(bArr4);
            }
            if (iA2 > 0) {
                ui4 ui4VarI = ej2.I((byte[]) arrayList.get(0), 4, ((byte[]) arrayList.get(0)).length);
                int i13 = ui4VarI.e;
                int i14 = ui4VarI.f;
                int i15 = ui4VarI.h + 8;
                int i16 = ui4VarI.i + 8;
                int i17 = ui4VarI.p;
                int i18 = ui4VarI.q;
                int i19 = ui4VarI.r;
                int i20 = ui4VarI.s;
                float f2 = ui4VarI.g;
                int i21 = ui4VarI.a;
                int i22 = ui4VarI.b;
                int i23 = ui4VarI.c;
                byte[] bArr5 = mk0.a;
                str = String.format("avc1.%02X%02X%02X", Integer.valueOf(i21), Integer.valueOf(i22), Integer.valueOf(i23));
                i4 = i18;
                i5 = i19;
                i6 = i20;
                f = f2;
                i2 = i14;
                i3 = i15;
                i7 = i16;
                i8 = i17;
                i = i13;
            } else {
                str = null;
                i = -1;
                i2 = -1;
                i3 = -1;
                i4 = -1;
                i5 = -1;
                i6 = 16;
                f = 1.0f;
                i7 = -1;
                i8 = -1;
            }
            return new ru(arrayList, iA, i, i2, i3, i7, i8, i4, i5, i6, f, str);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw b15.a(e, "Error parsing AVC config");
        }
    }
}
