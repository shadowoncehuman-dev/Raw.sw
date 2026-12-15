package defpackage;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s40 {
    public static final /* synthetic */ s40 a = new s40();
    public static final String b = t40.class.getSimpleName();

    public static t40 a() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            return u40.x;
        }
        if (i >= 29) {
            return wo4.z;
        }
        return i >= 28 ? vo4.z : uo4.z;
    }
}
