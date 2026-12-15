package defpackage;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class i0 extends l0 implements j0 {
    public static final u y = new u(4, i0.class);
    public static final byte[] z = new byte[0];
    public final byte[] x;

    public i0(byte[] bArr) {
        if (bArr != null) {
            this.x = bArr;
        } else {
            of7.p("'string' cannot be null");
            throw null;
        }
    }

    @Override // defpackage.j0
    public final InputStream a() {
        return new ByteArrayInputStream(this.x);
    }

    @Override // defpackage.l0
    public final boolean g(l0 l0Var) {
        if (l0Var instanceof i0) {
            return Arrays.equals(this.x, ((i0) l0Var).x);
        }
        return false;
    }

    @Override // defpackage.l0
    public final int hashCode() {
        return bj2.j(this.x);
    }

    @Override // defpackage.l0
    public l0 m() {
        return new t01(this.x);
    }

    @Override // defpackage.l0
    public l0 n() {
        return new t01(this.x);
    }

    public final String toString() {
        j18 j18Var = ds2.a;
        byte[] bArr = this.x;
        int length = bArr.length;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            j18 j18Var2 = ds2.a;
            j18Var2.getClass();
            if (length >= 0) {
                byte[] bArr2 = new byte[72];
                int i = 0;
                while (length > 0) {
                    int iMin = Math.min(36, length);
                    int i2 = i + iMin;
                    int i3 = 0;
                    while (i < i2) {
                        int i4 = i + 1;
                        byte b = bArr[i];
                        int i5 = i3 + 1;
                        byte[] bArr3 = (byte[]) j18Var2.y;
                        bArr2[i3] = bArr3[(b & 255) >>> 4];
                        i3 += 2;
                        bArr2[i5] = bArr3[b & 15];
                        i = i4;
                    }
                    byteArrayOutputStream.write(bArr2, 0, i3);
                    length -= iMin;
                    i = i2;
                }
            }
            return "#".concat(k17.a(byteArrayOutputStream.toByteArray()));
        } catch (Exception e) {
            vr1 vr1Var = new vr1("exception encoding Hex string: " + e.getMessage());
            vr1Var.x = e;
            throw vr1Var;
        }
    }

    public final l0 f() {
        return this;
    }
}
