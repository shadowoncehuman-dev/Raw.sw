package defpackage;

import java.io.UnsupportedEncodingException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class k28 {
    public static final byte[] a = a("RIFF");
    public static final byte[] b = a("WEBP");
    public static final byte[] c = a("VP8 ");
    public static final byte[] d = a("VP8L");
    public static final byte[] e = a("VP8X");

    public static byte[] a(String str) {
        try {
            return str.getBytes("ASCII");
        } catch (UnsupportedEncodingException e2) {
            a66.h("ASCII not found!", e2);
            return null;
        }
    }

    public static boolean b(int i, byte[] bArr, byte[] bArr2) {
        if (bArr2 != null && bArr2.length + i <= bArr.length) {
            for (int i2 = 0; i2 < bArr2.length; i2++) {
                if (bArr[i2 + i] == bArr2[i2]) {
                }
            }
            return true;
        }
        return false;
    }
}
