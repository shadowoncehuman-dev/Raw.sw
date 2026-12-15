package defpackage;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface n10 {
    et3 b(Uri uri);

    default et3 k(d64 d64Var) {
        byte[] bArr = d64Var.k;
        if (bArr != null) {
            return o(bArr);
        }
        Uri uri = d64Var.m;
        if (uri != null) {
            return b(uri);
        }
        return null;
    }

    et3 o(byte[] bArr);
}
