package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class v extends l0 implements w {
    public static final u y = new u(0, v.class);
    public static final char[] z = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public final byte[] x;

    public v(byte[] bArr, int i) {
        if (bArr == null) {
            of7.p("'data' cannot be null");
            throw null;
        }
        if (bArr.length == 0 && i != 0) {
            p70.s("zero length data with non-zero pad bits");
            throw null;
        }
        if (i > 7 || i < 0) {
            p70.s("pad bits cannot be greater than 7 or less than 0");
            throw null;
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[length + 1];
        System.arraycopy(bArr, 0, bArr2, 1, length);
        bArr2[0] = (byte) i;
        this.x = bArr2;
    }

    public static v o(byte[] bArr) {
        String str;
        int length = bArr.length;
        if (length >= 1) {
            int i = bArr[0] & 255;
            if (i > 0) {
                if (i > 7 || length < 2) {
                    str = "invalid pad bits detected";
                } else {
                    byte b = bArr[length - 1];
                    if (b != ((byte) ((BinaryTag.TAGGED << i) & b))) {
                        return new l01(bArr, 1);
                    }
                }
            }
            return new l01(bArr, 0);
        }
        str = "truncated BIT STRING detected";
        p70.s(str);
        return null;
    }

    @Override // defpackage.w
    public final InputStream c() {
        byte[] bArr = this.x;
        return new ByteArrayInputStream(bArr, 1, bArr.length - 1);
    }

    @Override // defpackage.w
    public final int d() {
        return this.x[0] & 255;
    }

    @Override // defpackage.l0
    public final boolean g(l0 l0Var) {
        if (!(l0Var instanceof v)) {
            return false;
        }
        byte[] bArr = ((v) l0Var).x;
        byte[] bArr2 = this.x;
        int length = bArr2.length;
        if (bArr.length != length) {
            return false;
        }
        if (length == 1) {
            return true;
        }
        int i = length - 1;
        for (int i2 = 0; i2 < i; i2++) {
            if (bArr2[i2] != bArr[i2]) {
                return false;
            }
        }
        int i3 = bArr2[0] & 255;
        byte b = bArr2[i];
        int i4 = BinaryTag.TAGGED << i3;
        return ((byte) (b & i4)) == ((byte) (bArr[i] & i4));
    }

    @Override // defpackage.l0
    public final int hashCode() {
        byte[] bArr = this.x;
        if (bArr.length < 2) {
            return 1;
        }
        int i = 0;
        int i2 = bArr[0] & 255;
        int length = bArr.length;
        int i3 = length - 1;
        byte b = (byte) ((BinaryTag.TAGGED << i2) & bArr[i3]);
        if (bArr != null) {
            i = length;
            while (true) {
                i3--;
                if (i3 < 0) {
                    break;
                }
                i = (i * 257) ^ bArr[i3];
            }
        }
        return (i * 257) ^ b;
    }

    @Override // defpackage.l0
    public l0 m() {
        return new l01(this.x, 0);
    }

    @Override // defpackage.l0
    public l0 n() {
        return new l01(this.x, 1);
    }

    public final String toString() {
        try {
            byte[] bArrL = l();
            StringBuffer stringBuffer = new StringBuffer((bArrL.length * 2) + 1);
            stringBuffer.append('#');
            for (int i = 0; i != bArrL.length; i++) {
                byte b = bArrL[i];
                char[] cArr = z;
                stringBuffer.append(cArr[(b >>> 4) & 15]);
                stringBuffer.append(cArr[b & 15]);
            }
            return stringBuffer.toString();
        } catch (IOException e) {
            p70.n("Internal error encoding BitString: ", e.getMessage(), e);
            return null;
        }
    }

    public final l0 f() {
        return this;
    }

    public v(byte[] bArr) {
        this.x = bArr;
    }
}
