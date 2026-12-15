package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class yt2 {
    public final v50 a;
    public boolean c;
    public int g;
    public int h;
    public int b = Integer.MAX_VALUE;
    public int d = 4096;
    public cr2[] e = new cr2[8];
    public int f = 7;

    public yt2(v50 v50Var) {
        this.a = v50Var;
    }

    public final void a(int i) {
        int i2;
        if (i > 0) {
            int length = this.e.length - 1;
            int i3 = 0;
            while (true) {
                i2 = this.f;
                if (length < i2 || i <= 0) {
                    break;
                }
                cr2 cr2Var = this.e[length];
                cr2Var.getClass();
                i -= cr2Var.c;
                int i4 = this.h;
                cr2 cr2Var2 = this.e[length];
                cr2Var2.getClass();
                this.h = i4 - cr2Var2.c;
                this.g--;
                i3++;
                length--;
            }
            cr2[] cr2VarArr = this.e;
            int i5 = i2 + 1;
            System.arraycopy(cr2VarArr, i5, cr2VarArr, i5 + i3, this.g);
            cr2[] cr2VarArr2 = this.e;
            int i6 = this.f + 1;
            Arrays.fill(cr2VarArr2, i6, i6 + i3, (Object) null);
            this.f += i3;
        }
    }

    public final void b(cr2 cr2Var) {
        int i = cr2Var.c;
        int i2 = this.d;
        if (i > i2) {
            cr2[] cr2VarArr = this.e;
            zk.Z(cr2VarArr, null, 0, cr2VarArr.length);
            this.f = this.e.length - 1;
            this.g = 0;
            this.h = 0;
            return;
        }
        a((this.h + i) - i2);
        int i3 = this.g + 1;
        cr2[] cr2VarArr2 = this.e;
        if (i3 > cr2VarArr2.length) {
            cr2[] cr2VarArr3 = new cr2[cr2VarArr2.length * 2];
            System.arraycopy(cr2VarArr2, 0, cr2VarArr3, cr2VarArr2.length, cr2VarArr2.length);
            this.f = this.e.length - 1;
            this.e = cr2VarArr3;
        }
        int i4 = this.f;
        this.f = i4 - 1;
        this.e[i4] = cr2Var;
        this.g++;
        this.h += i;
    }

    public final void c(x80 x80Var) {
        x80Var.getClass();
        int[] iArr = qv2.a;
        int iC = x80Var.c();
        long j = 0;
        long j2 = 0;
        for (int i = 0; i < iC; i++) {
            byte bF = x80Var.f(i);
            byte[] bArr = rq7.a;
            j2 += (long) qv2.b[bF & 255];
        }
        int i2 = (int) ((j2 + 7) >> 3);
        int iC2 = x80Var.c();
        v50 v50Var = this.a;
        if (i2 >= iC2) {
            e(x80Var.c(), 127, 0);
            v50Var.E0(x80Var);
            return;
        }
        v50 v50Var2 = new v50();
        int[] iArr2 = qv2.a;
        int iC3 = x80Var.c();
        int i3 = 0;
        for (int i4 = 0; i4 < iC3; i4++) {
            byte bF2 = x80Var.f(i4);
            byte[] bArr2 = rq7.a;
            int i5 = bF2 & 255;
            int i6 = qv2.a[i5];
            byte b = qv2.b[i5];
            j = (j << b) | ((long) i6);
            i3 += b;
            while (i3 >= 8) {
                i3 -= 8;
                v50Var2.F0((int) (j >> i3));
            }
        }
        if (i3 > 0) {
            v50Var2.F0((int) ((j << (8 - i3)) | (255 >>> i3)));
        }
        x80 x80VarT = v50Var2.t(v50Var2.y);
        e(x80VarT.c(), 127, 128);
        v50Var.E0(x80VarT);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0069 */
    public final void d(ArrayList arrayList) {
        int length;
        int length2;
        if (this.c) {
            int i = this.b;
            if (i < this.d) {
                e(i, 31, 32);
            }
            this.c = false;
            this.b = Integer.MAX_VALUE;
            e(this.d, 31, 32);
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            cr2 cr2Var = (cr2) arrayList.get(i2);
            x80 x80VarI = cr2Var.a.i();
            x80 x80Var = cr2Var.b;
            Integer num = (Integer) zt2.b.get(x80VarI);
            if (num != null) {
                int iIntValue = num.intValue();
                length2 = iIntValue + 1;
                if (2 > length2 || length2 >= 8) {
                    length = length2;
                    length2 = -1;
                } else {
                    cr2[] cr2VarArr = zt2.a;
                    if (t73.d(cr2VarArr[iIntValue].b, x80Var)) {
                        length = length2;
                    } else if (t73.d(cr2VarArr[length2].b, x80Var)) {
                        length2 = iIntValue + 2;
                        length = length2;
                    } else {
                        length = length2;
                        length2 = -1;
                    }
                }
            } else {
                length = -1;
                length2 = -1;
            }
            if (length2 == -1) {
                int length3 = this.e.length;
                for (int i3 = this.f + 1; i3 < length3; i3++) {
                    cr2 cr2Var2 = this.e[i3];
                    cr2Var2.getClass();
                    if (t73.d(cr2Var2.a, x80VarI)) {
                        cr2 cr2Var3 = this.e[i3];
                        cr2Var3.getClass();
                        if (t73.d(cr2Var3.b, x80Var)) {
                            length2 = zt2.a.length + (i3 - this.f);
                            break;
                        } else if (length == -1) {
                            length = (i3 - this.f) + zt2.a.length;
                        }
                    }
                }
            }
            if (length2 != -1) {
                e(length2, 127, 128);
            } else if (length == -1) {
                this.a.F0(64);
                c(x80VarI);
                c(x80Var);
                b(cr2Var);
            } else {
                x80 x80Var2 = cr2.d;
                x80VarI.getClass();
                x80Var2.getClass();
                if (!x80VarI.h(x80Var2, x80Var2.c()) || t73.d(cr2.i, x80VarI)) {
                    e(length, 63, 64);
                    c(x80Var);
                    b(cr2Var);
                } else {
                    e(length, 15, 0);
                    c(x80Var);
                }
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        v50 v50Var = this.a;
        if (i < i2) {
            v50Var.F0(i | i3);
            return;
        }
        v50Var.F0(i3 | i2);
        int i4 = i - i2;
        while (i4 >= 128) {
            v50Var.F0(128 | (i4 & 127));
            i4 >>>= 7;
        }
        v50Var.F0(i4);
    }
}
