package defpackage;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s extends u82 {
    public static final ThreadLocal x = new ThreadLocal();

    public final boolean a(String str) {
        if (!TextUtils.isEmpty(str) && str.length() == 4) {
            int iB = b();
            for (int i = 0; i < 4; i++) {
                if (((iB >> (i * 8)) & 255) == str.charAt(i)) {
                }
            }
            return true;
        }
        return false;
    }

    public final int b() {
        ThreadLocal threadLocal = x;
        byte[] bArr = (byte[]) threadLocal.get();
        if (bArr == null) {
            bArr = new byte[4];
            threadLocal.set(bArr);
        }
        read(bArr, 0, 4);
        return (bArr[0] & 255) | ((bArr[1] & 255) << 8) | ((bArr[2] & 255) << 16) | ((bArr[3] & 255) << 24);
    }

    public final int c() {
        ThreadLocal threadLocal = x;
        byte[] bArr = (byte[]) threadLocal.get();
        if (bArr == null) {
            bArr = new byte[4];
            threadLocal.set(bArr);
        }
        read(bArr, 0, 4);
        return (bArr[3] & 255) | ((bArr[2] & 255) << 8) | ((bArr[1] & 255) << 16) | ((bArr[0] & 255) << 24);
    }
}
