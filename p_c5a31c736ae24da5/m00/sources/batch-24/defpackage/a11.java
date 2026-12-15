package defpackage;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a11 extends l0 {
    public static final char[] y = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public final byte[] x;

    public a11(byte[] bArr) {
        this.x = bArr;
    }

    public static void o(StringBuffer stringBuffer, int i) {
        char[] cArr = y;
        stringBuffer.append(cArr[(i >>> 4) & 15]);
        stringBuffer.append(cArr[i & 15]);
    }

    @Override // defpackage.l0
    public final boolean g(l0 l0Var) {
        if (l0Var instanceof a11) {
            return Arrays.equals(this.x, ((a11) l0Var).x);
        }
        return false;
    }

    @Override // defpackage.l0
    public final void h(no2 no2Var, boolean z) throws IOException {
        no2Var.j0(28, z, this.x);
    }

    @Override // defpackage.l0
    public final int hashCode() {
        return bj2.j(this.x);
    }

    @Override // defpackage.l0
    public final boolean i() {
        return false;
    }

    @Override // defpackage.l0
    public final int j(boolean z) {
        return no2.X(this.x.length, z);
    }

    public final String toString() {
        int i;
        byte[] bArr = this.x;
        int length = bArr.length;
        StringBuffer stringBuffer = new StringBuffer(((no2.W(length) + length) * 2) + 3);
        stringBuffer.append("#1C");
        if (length < 128) {
            o(stringBuffer, length);
        } else {
            byte[] bArr2 = new byte[5];
            int i2 = length;
            int i3 = 5;
            while (true) {
                i = i3 - 1;
                bArr2[i] = (byte) i2;
                i2 >>>= 8;
                if (i2 == 0) {
                    break;
                }
                i3 = i;
            }
            int i4 = i3 - 2;
            bArr2[i4] = (byte) (128 | (5 - i));
            while (true) {
                int i5 = i4 + 1;
                o(stringBuffer, bArr2[i4]);
                if (i5 >= 5) {
                    break;
                }
                i4 = i5;
            }
        }
        for (byte b : bArr) {
            o(stringBuffer, b);
        }
        return stringBuffer.toString();
    }
}
