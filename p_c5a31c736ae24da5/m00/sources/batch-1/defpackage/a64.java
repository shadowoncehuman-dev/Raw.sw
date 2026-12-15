package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a64 {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = sq7.a;
        a = Integer.toString(0, 36);
        b = Integer.toString(1, 36);
        c = Integer.toString(2, 36);
        d = Integer.toString(3, 36);
    }

    public static a64 a(Bundle bundle) {
        Bundle bundleN = sq7.n(bundle.getBundle(a));
        bundle.getBoolean(b, false);
        bundle.getBoolean(c, false);
        bundle.getBoolean(d, false);
        if (bundleN == null) {
            bundleN = Bundle.EMPTY;
        }
        a64 a64Var = new a64();
        new Bundle(bundleN);
        return a64Var;
    }
}
