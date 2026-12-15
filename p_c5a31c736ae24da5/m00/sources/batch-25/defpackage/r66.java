package defpackage;

import io.sentry.a2;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class r66 extends w80 {
    public static final int[] E;
    public final w80 A;
    public final int B;
    public final int C;
    public int D = 0;
    public final int y;
    public final w80 z;

    static {
        ArrayList arrayList = new ArrayList();
        int i = 1;
        int i2 = 1;
        while (i > 0) {
            arrayList.add(Integer.valueOf(i));
            int i3 = i2 + i;
            i2 = i;
            i = i3;
        }
        arrayList.add(Integer.MAX_VALUE);
        E = new int[arrayList.size()];
        int i4 = 0;
        while (true) {
            int[] iArr = E;
            if (i4 >= iArr.length) {
                return;
            }
            iArr[i4] = ((Integer) arrayList.get(i4)).intValue();
            i4++;
        }
    }

    public r66(w80 w80Var, w80 w80Var2) {
        this.z = w80Var;
        this.A = w80Var2;
        int size = w80Var.size();
        this.B = size;
        this.y = w80Var2.size() + size;
        this.C = Math.max(w80Var.f(), w80Var2.f()) + 1;
    }

    @Override // defpackage.w80
    public final void d(int i, int i2, int i3, byte[] bArr) {
        int i4 = i + i3;
        w80 w80Var = this.z;
        int i5 = this.B;
        if (i4 <= i5) {
            w80Var.d(i, i2, i3, bArr);
            return;
        }
        w80 w80Var2 = this.A;
        if (i >= i5) {
            w80Var2.d(i - i5, i2, i3, bArr);
            return;
        }
        int i6 = i5 - i;
        w80Var.d(i, i2, i6, bArr);
        w80Var2.d(0, i2 + i6, i3 - i6, bArr);
    }

    public final boolean equals(Object obj) {
        int iL;
        if (obj == this) {
            return true;
        }
        if (obj instanceof w80) {
            w80 w80Var = (w80) obj;
            int size = w80Var.size();
            int i = this.y;
            if (i == size) {
                if (i == 0) {
                    return true;
                }
                if (this.D == 0 || (iL = w80Var.l()) == 0 || this.D == iL) {
                    p66 p66Var = new p66(this);
                    tt3 next = p66Var.next();
                    p66 p66Var2 = new p66(w80Var);
                    tt3 next2 = p66Var2.next();
                    int i2 = 0;
                    int i3 = 0;
                    int i4 = 0;
                    while (true) {
                        int length = next.y.length - i2;
                        int length2 = next2.y.length - i3;
                        int iMin = Math.min(length, length2);
                        if (!(i2 == 0 ? next.r(next2, i3, iMin) : next2.r(next, i2, iMin))) {
                            break;
                        }
                        i4 += iMin;
                        if (i4 >= i) {
                            if (i4 == i) {
                                return true;
                            }
                            a2.f();
                            return false;
                        }
                        if (iMin == length) {
                            next = p66Var.next();
                            i2 = 0;
                        } else {
                            i2 += iMin;
                        }
                        if (iMin == length2) {
                            next2 = p66Var2.next();
                            i3 = 0;
                        } else {
                            i3 += iMin;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.w80
    public final int f() {
        return this.C;
    }

    @Override // defpackage.w80
    public final boolean g() {
        return this.y >= E[this.C];
    }

    @Override // defpackage.w80
    public final boolean h() {
        int iK = this.z.k(0, 0, this.B);
        w80 w80Var = this.A;
        return w80Var.k(iK, 0, w80Var.size()) == 0;
    }

    public final int hashCode() {
        int iJ = this.D;
        if (iJ == 0) {
            int i = this.y;
            iJ = j(i, 0, i);
            if (iJ == 0) {
                iJ = 1;
            }
            this.D = iJ;
        }
        return iJ;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new q66(this);
    }

    @Override // defpackage.w80
    public final int j(int i, int i2, int i3) {
        int i4 = i2 + i3;
        w80 w80Var = this.z;
        int i5 = this.B;
        if (i4 <= i5) {
            return w80Var.j(i, i2, i3);
        }
        w80 w80Var2 = this.A;
        if (i2 >= i5) {
            return w80Var2.j(i, i2 - i5, i3);
        }
        int i6 = i5 - i2;
        return w80Var2.j(w80Var.j(i, i2, i6), 0, i3 - i6);
    }

    @Override // defpackage.w80
    public final int k(int i, int i2, int i3) {
        int i4 = i2 + i3;
        w80 w80Var = this.z;
        int i5 = this.B;
        if (i4 <= i5) {
            return w80Var.k(i, i2, i3);
        }
        w80 w80Var2 = this.A;
        if (i2 >= i5) {
            return w80Var2.k(i, i2 - i5, i3);
        }
        int i6 = i5 - i2;
        return w80Var2.k(w80Var.k(i, i2, i6), 0, i3 - i6);
    }

    @Override // defpackage.w80
    public final int l() {
        return this.D;
    }

    @Override // defpackage.w80
    public final String m() {
        byte[] bArr;
        int i = this.y;
        if (i == 0) {
            bArr = z63.a;
        } else {
            byte[] bArr2 = new byte[i];
            d(0, 0, i, bArr2);
            bArr = bArr2;
        }
        return new String(bArr, "UTF-8");
    }

    @Override // defpackage.w80
    public final void o(OutputStream outputStream, int i, int i2) {
        int i3 = i + i2;
        w80 w80Var = this.z;
        int i4 = this.B;
        if (i3 <= i4) {
            w80Var.o(outputStream, i, i2);
            return;
        }
        w80 w80Var2 = this.A;
        if (i >= i4) {
            w80Var2.o(outputStream, i - i4, i2);
            return;
        }
        int i5 = i4 - i;
        w80Var.o(outputStream, i, i5);
        w80Var2.o(outputStream, 0, i2 - i5);
    }

    @Override // defpackage.w80
    public final int size() {
        return this.y;
    }
}
