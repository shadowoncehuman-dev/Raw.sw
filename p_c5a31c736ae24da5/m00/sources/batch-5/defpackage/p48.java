package defpackage;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class p48 implements o48 {
    public final ud1 b;

    public p48() {
        this.b = Build.VERSION.SDK_INT >= 34 ? vd1.x : v60.B;
        hl0.f(new Integer[]{1, 2, 4, 8, 16, 32, 64, 128});
    }
}
