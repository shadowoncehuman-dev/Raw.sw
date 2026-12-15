package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class sl5 {
    public static final String a;

    static {
        String str = sq7.a;
        a = Integer.toString(0, 36);
    }

    public static sl5 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        if (i == 0) {
            String str2 = vr2.d;
            t78.g(bundle.getInt(str, -1) == 0);
            return bundle.getBoolean(vr2.d, false) ? new vr2(bundle.getBoolean(vr2.e, false)) : new vr2();
        }
        if (i == 1) {
            String str3 = h25.c;
            t78.g(bundle.getInt(str, -1) == 1);
            float f = bundle.getFloat(h25.c, -1.0f);
            return f == -1.0f ? new h25() : new h25(f);
        }
        if (i == 2) {
            String str4 = zy6.d;
            t78.g(bundle.getInt(str, -1) == 2);
            int i2 = bundle.getInt(zy6.d, 5);
            float f2 = bundle.getFloat(zy6.e, -1.0f);
            return f2 == -1.0f ? new zy6(i2) : new zy6(f2, i2);
        }
        if (i != 3) {
            p70.s(pa3.g(i, "Unknown RatingType: "));
            return null;
        }
        String str5 = oa7.d;
        t78.g(bundle.getInt(str, -1) == 3);
        return bundle.getBoolean(oa7.d, false) ? new oa7(bundle.getBoolean(oa7.e, false)) : new oa7();
    }

    public abstract boolean b();

    public abstract Bundle c();
}
