package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class k01 extends l0 {
    public final char[] x;

    public k01(char[] cArr) {
        this.x = cArr;
    }

    public final boolean g(l0 l0Var) {
        if (l0Var instanceof k01) {
            return Arrays.equals(this.x, ((k01) l0Var).x);
        }
        return false;
    }

    public final void h(no2 no2Var, boolean z) {
        char[] cArr = this.x;
        int length = cArr.length;
        no2Var.m0(30, z);
        no2Var.h0(length * 2);
        byte[] bArr = new byte[8];
        int i = length & (-4);
        int i2 = 0;
        while (i2 < i) {
            char c = cArr[i2];
            char c2 = cArr[i2 + 1];
            char c3 = cArr[i2 + 2];
            char c4 = cArr[i2 + 3];
            i2 += 4;
            bArr[0] = (byte) (c >> '\b');
            bArr[1] = (byte) c;
            bArr[2] = (byte) (c2 >> '\b');
            bArr[3] = (byte) c2;
            bArr[4] = (byte) (c3 >> '\b');
            bArr[5] = (byte) c3;
            bArr[6] = (byte) (c4 >> '\b');
            bArr[7] = (byte) c4;
            no2Var.g0(bArr, 0, 8);
        }
        if (i2 < length) {
            int i3 = 0;
            do {
                char c5 = cArr[i2];
                i2++;
                int i4 = i3 + 1;
                bArr[i3] = (byte) (c5 >> '\b');
                i3 += 2;
                bArr[i4] = (byte) c5;
            } while (i2 < length);
            no2Var.g0(bArr, 0, i3);
        }
    }

    public final int hashCode() {
        char[] cArr = this.x;
        int length = cArr.length;
        int i = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i;
            }
            i = (i * 257) ^ cArr[length];
        }
    }

    public final boolean i() {
        return false;
    }

    public final int j(boolean z) {
        return no2.X(this.x.length * 2, z);
    }

    public final String toString() {
        return new String(this.x);
    }
}
