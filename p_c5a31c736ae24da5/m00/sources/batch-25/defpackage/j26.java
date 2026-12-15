package defpackage;

import java.nio.charset.Charset;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class j26 {
    public static i26 a(t94 t94Var, byte[] bArr, int i, int i2) {
        bArr.getClass();
        long length = bArr.length;
        long j = i;
        long j2 = i2;
        byte[] bArr2 = rq7.a;
        if ((j | j2) < 0 || j > length || length - j < j2) {
            throw new ArrayIndexOutOfBoundsException();
        }
        return new i26(t94Var, bArr, i2, i);
    }

    public static i26 b(String str, t94 t94Var) {
        Charset charsetForName;
        str.getClass();
        Charset charset = qf0.a;
        if (t94Var != null) {
            Pattern pattern = t94.d;
            String strA = t94Var.a("charset");
            if (strA == null) {
                charsetForName = null;
            } else {
                try {
                    charsetForName = Charset.forName(strA);
                } catch (IllegalArgumentException unused) {
                    charsetForName = null;
                }
            }
            if (charsetForName == null) {
                Pattern pattern2 = t94.d;
                try {
                    t94Var = ej2.m(t94Var + "; charset=utf-8");
                } catch (IllegalArgumentException unused2) {
                    t94Var = null;
                }
            } else {
                charset = charsetForName;
            }
        }
        byte[] bytes = str.getBytes(charset);
        bytes.getClass();
        return a(t94Var, bytes, 0, bytes.length);
    }

    public static i26 c(j26 j26Var, t94 t94Var, byte[] bArr, int i, int i2) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        int length = bArr.length;
        j26Var.getClass();
        return a(t94Var, bArr, i, length);
    }

    public static /* synthetic */ i26 d(j26 j26Var, byte[] bArr, t94 t94Var, int i, int i2) {
        if ((i2 & 1) != 0) {
            t94Var = null;
        }
        if ((i2 & 2) != 0) {
            i = 0;
        }
        int length = bArr.length;
        j26Var.getClass();
        return a(t94Var, bArr, i, length);
    }
}
