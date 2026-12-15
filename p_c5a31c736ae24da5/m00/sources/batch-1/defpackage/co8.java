package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class co8 {
    public static final co8 f = new co8(0, new int[0], new Object[0], false);
    public int a;
    public int[] b;
    public Object[] c;
    public int d = -1;
    public boolean e;

    public co8(int i, int[] iArr, Object[] objArr, boolean z) {
        this.a = i;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }

    public static co8 a() {
        return new co8(0, new int[8], new Object[8], true);
    }

    public final void b(jv6 jv6Var) {
        if (this.a != 0) {
            for (int i = 0; i < this.a; i++) {
                int i2 = this.b[i];
                Object obj = this.c[i];
                int i3 = i2 & 7;
                int i4 = i2 >>> 3;
                if (i3 == 0) {
                    ((hl8) jv6Var.x).g(i4, ((Long) obj).longValue());
                } else if (i3 == 1) {
                    ((hl8) jv6Var.x).h(i4, ((Long) obj).longValue());
                } else if (i3 == 2) {
                    hl8 hl8Var = (hl8) jv6Var.x;
                    hl8Var.l((i4 << 3) | 2);
                    hl8Var.i((el8) obj);
                } else if (i3 == 3) {
                    ((hl8) jv6Var.x).c(i4, 3);
                    ((co8) obj).b(jv6Var);
                    ((hl8) jv6Var.x).c(i4, 4);
                } else {
                    if (i3 != 5) {
                        c82.o(new km8());
                        return;
                    }
                    ((hl8) jv6Var.x).f(i4, ((Integer) obj).intValue());
                }
            }
        }
    }

    public final int c() {
        int iR;
        int iA;
        int iR2;
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int iE = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            int i3 = this.b[i2];
            int i4 = i3 >>> 3;
            int i5 = i3 & 7;
            if (i5 != 0) {
                if (i5 != 1) {
                    if (i5 == 2) {
                        int i6 = i4 << 3;
                        el8 el8Var = (el8) this.c[i2];
                        int iR3 = hl8.r(i6);
                        int iC = el8Var.c();
                        iE = d37.e(iC, iC, iR3, iE);
                    } else if (i5 == 3) {
                        int iR4 = hl8.r(i4 << 3);
                        iR = iR4 + iR4;
                        iA = ((co8) this.c[i2]).c();
                    } else {
                        if (i5 != 5) {
                            throw new IllegalStateException(new km8());
                        }
                        ((Integer) this.c[i2]).getClass();
                        iR2 = hl8.r(i4 << 3) + 4;
                    }
                } else {
                    ((Long) this.c[i2]).getClass();
                    iR2 = hl8.r(i4 << 3) + 8;
                }
                iE = iR2 + iE;
            } else {
                int i7 = i4 << 3;
                long jLongValue = ((Long) this.c[i2]).longValue();
                iR = hl8.r(i7);
                iA = hl8.a(jLongValue);
            }
            iE = iA + iR + iE;
        }
        this.d = iE;
        return iE;
    }

    public final void d(int i, Object obj) {
        if (!this.e) {
            p70.b();
            return;
        }
        e(this.a + 1);
        int[] iArr = this.b;
        int i2 = this.a;
        iArr[i2] = i;
        this.c[i2] = obj;
        this.a = i2 + 1;
    }

    public final void e(int i) {
        int[] iArr = this.b;
        if (i > iArr.length) {
            int i2 = this.a;
            int i3 = (i2 / 2) + i2;
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.b = Arrays.copyOf(iArr, i);
            this.c = Arrays.copyOf(this.c, i);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof co8)) {
            co8 co8Var = (co8) obj;
            int i = this.a;
            if (i == co8Var.a) {
                int[] iArr = this.b;
                int[] iArr2 = co8Var.b;
                for (int i2 = 0; i2 < i; i2++) {
                    if (iArr[i2] == iArr2[i2]) {
                    }
                }
                Object[] objArr = this.c;
                Object[] objArr2 = co8Var.c;
                int i3 = this.a;
                for (int i4 = 0; i4 < i3; i4++) {
                    if (objArr[i4].equals(objArr2[i4])) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.a;
        int i2 = i + 527;
        int[] iArr = this.b;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = ((i2 * 31) + i3) * 31;
        Object[] objArr = this.c;
        int i6 = this.a;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }
}
