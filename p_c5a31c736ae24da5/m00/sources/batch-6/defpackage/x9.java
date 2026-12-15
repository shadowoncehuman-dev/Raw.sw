package defpackage;

import android.os.Bundle;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x9 implements w9 {
    public static volatile x9 b;
    public final j18 a;

    public x9(j18 j18Var) {
        lq7.l(j18Var);
        this.a = j18Var;
        new ConcurrentHashMap();
    }

    public final void a(String str, Bundle bundle) {
        if (gd8.b.contains("fcm") || gd8.a.contains(str)) {
            return;
        }
        g06 g06Var = gd8.c;
        int i = g06Var.A;
        int i2 = 0;
        int i3 = 0;
        while (i3 < i) {
            boolean zContainsKey = bundle.containsKey((String) g06Var.get(i3));
            i3++;
            if (zContainsKey) {
                return;
            }
        }
        if ("_cmp".equals(str)) {
            if (gd8.b.contains("fcm")) {
                return;
            }
            g06 g06Var2 = gd8.c;
            int i4 = g06Var2.A;
            while (i2 < i4) {
                boolean zContainsKey2 = bundle.containsKey((String) g06Var2.get(i2));
                i2++;
                if (zContainsKey2) {
                    return;
                }
            }
            bundle.putString("_cis", "fcm_integration");
        }
        hf8 hf8Var = (hf8) this.a.y;
        hf8Var.a(new ne8(hf8Var, "fcm", str, bundle, true));
    }
}
