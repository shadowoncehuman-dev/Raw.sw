package defpackage;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class n18 extends u82 {
    public static final ThreadLocal x = new ThreadLocal();

    public static byte[] ensureBytes() {
        ThreadLocal threadLocal = x;
        byte[] bArr = (byte[]) threadLocal.get();
        if (bArr != null) {
            return bArr;
        }
        byte[] bArr2 = new byte[4];
        threadLocal.set(bArr2);
        return bArr2;
    }

    public final int a() {
        byte[] bArrEnsureBytes = ensureBytes();
        read(bArrEnsureBytes, 0, 4);
        return (bArrEnsureBytes[0] & 255) | ((bArrEnsureBytes[1] & 255) << 8) | ((bArrEnsureBytes[2] & 255) << 16) | ((bArrEnsureBytes[3] & 255) << 24);
    }

    public final int b() {
        byte[] bArrEnsureBytes = ensureBytes();
        read(bArrEnsureBytes, 0, 3);
        return (bArrEnsureBytes[0] & 255) | ((bArrEnsureBytes[1] & 255) << 8) | ((bArrEnsureBytes[2] & 255) << 16);
    }

    public final int c() {
        byte[] bArrEnsureBytes = ensureBytes();
        read(bArrEnsureBytes, 0, 4);
        return (bArrEnsureBytes[0] & 255) | ((bArrEnsureBytes[1] & 255) << 8) | ((bArrEnsureBytes[2] & 255) << 16) | ((bArrEnsureBytes[3] & 255) << 24);
    }

    public final boolean d(String str) {
        if (!TextUtils.isEmpty(str) && str.length() == 4) {
            int iA = a();
            for (int i = 0; i < 4; i++) {
                if (((iA >> (i * 8)) & 255) == str.charAt(i)) {
                }
            }
            return true;
        }
        return false;
    }
}
