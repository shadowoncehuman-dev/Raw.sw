package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class z01 extends l0 {
    public final byte[] x;

    public z01(byte[] bArr) {
        this.x = bArr;
    }

    public final boolean g(l0 l0Var) {
        if (l0Var instanceof z01) {
            return Arrays.equals(this.x, ((z01) l0Var).x);
        }
        return false;
    }

    public final void h(no2 no2Var, boolean z) {
        no2Var.j0(12, z, this.x);
    }

    public final int hashCode() {
        return bj2.j(this.x);
    }

    public final boolean i() {
        return false;
    }

    public final int j(boolean z) {
        return no2.X(this.x.length, z);
    }

    public final String toString() {
        int i = k17.a;
        byte[] bArr = this.x;
        int length = bArr.length;
        char[] cArr = new char[length];
        short[] sArr = lk7.a;
        int length2 = bArr.length;
        int i2 = 0;
        int i3 = 0;
        loop0: while (i2 < length2) {
            int i4 = i2 + 1;
            byte b = bArr[i2];
            if (b < 0) {
                short s = lk7.a[b & 127];
                int i5 = s >>> 8;
                byte b2 = (byte) s;
                while (true) {
                    if (b2 >= 0) {
                        if (i4 < length2) {
                            int i6 = i4 + 1;
                            byte b3 = bArr[i4];
                            i5 = (i5 << 6) | (b3 & 63);
                            b2 = lk7.b[b2 + ((b3 & 255) >>> 4)];
                            i4 = i6;
                            continue;
                        }
                    } else if (b2 != -2) {
                        if (i5 <= 65535) {
                            if (i3 < length) {
                                cArr[i3] = (char) i5;
                                i3++;
                                i2 = i4;
                            }
                        } else if (i3 < length - 1) {
                            int i7 = i3 + 1;
                            cArr[i3] = (char) ((i5 >>> 10) + 55232);
                            i3 += 2;
                            cArr[i7] = (char) ((i5 & 1023) | 56320);
                            i2 = i4;
                        }
                    }
                    i3 = -1;
                    break;
                }
            }
            if (i3 >= length) {
                i3 = -1;
                break;
            }
            cArr[i3] = (char) b;
            i2 = i4;
            i3++;
        }
        if (i3 >= 0) {
            return new String(cArr, 0, i3);
        }
        p70.s("Invalid UTF-8 input");
        return null;
    }
}
