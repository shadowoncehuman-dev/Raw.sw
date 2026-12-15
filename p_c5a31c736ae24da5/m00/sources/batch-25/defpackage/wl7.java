package defpackage;

import android.os.Bundle;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.EnumMap;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class wl7 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ yl7 b;
    public final /* synthetic */ Bundle c;

    public /* synthetic */ wl7(yl7 yl7Var, Bundle bundle, int i) {
        this.a = i;
        this.b = yl7Var;
        this.c = bundle;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.a;
        Bundle bundle = this.c;
        yl7 yl7Var = this.b;
        switch (i) {
            case 0:
                yl7Var.getClass();
                Set<String> setKeySet = bundle.keySet();
                FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(yl7Var.a);
                for (String str : setKeySet) {
                    String str2 = (String) bundle.get(str);
                    hf8 hf8Var = firebaseAnalytics.a;
                    hf8Var.getClass();
                    hf8Var.a(new ne8(hf8Var, null, str, str2, false));
                }
                break;
            case 1:
                yl7Var.getClass();
                boolean z = bundle.getBoolean("analytics_storage");
                boolean z2 = bundle.getBoolean("ad_storage");
                boolean z3 = bundle.getBoolean("ad_user_data");
                boolean z4 = bundle.getBoolean("ad_personalization");
                EnumMap enumMap = new EnumMap(h92.class);
                g92 g92Var = g92.y;
                g92 g92Var2 = g92.x;
                g92 g92Var3 = z ? g92Var2 : g92Var;
                h92 h92Var = h92.y;
                enumMap.put(h92Var, g92Var3);
                g92 g92Var4 = z2 ? g92Var2 : g92Var;
                h92 h92Var2 = h92.x;
                enumMap.put(h92Var2, g92Var4);
                g92 g92Var5 = z3 ? g92Var2 : g92Var;
                h92 h92Var3 = h92.z;
                enumMap.put(h92Var3, g92Var5);
                if (z4) {
                    g92Var = g92Var2;
                }
                h92 h92Var4 = h92.A;
                enumMap.put(h92Var4, g92Var);
                FirebaseAnalytics firebaseAnalytics2 = FirebaseAnalytics.getInstance(yl7Var.a);
                firebaseAnalytics2.getClass();
                Bundle bundle2 = new Bundle();
                g92 g92Var6 = (g92) enumMap.get(h92Var2);
                if (g92Var6 != null) {
                    int iOrdinal = g92Var6.ordinal();
                    if (iOrdinal == 0) {
                        bundle2.putString("ad_storage", "granted");
                    } else if (iOrdinal == 1) {
                        bundle2.putString("ad_storage", "denied");
                    }
                }
                g92 g92Var7 = (g92) enumMap.get(h92Var);
                if (g92Var7 != null) {
                    int iOrdinal2 = g92Var7.ordinal();
                    if (iOrdinal2 == 0) {
                        bundle2.putString("analytics_storage", "granted");
                    } else if (iOrdinal2 == 1) {
                        bundle2.putString("analytics_storage", "denied");
                    }
                }
                g92 g92Var8 = (g92) enumMap.get(h92Var3);
                if (g92Var8 != null) {
                    int iOrdinal3 = g92Var8.ordinal();
                    if (iOrdinal3 == 0) {
                        bundle2.putString("ad_user_data", "granted");
                    } else if (iOrdinal3 == 1) {
                        bundle2.putString("ad_user_data", "denied");
                    }
                }
                g92 g92Var9 = (g92) enumMap.get(h92Var4);
                if (g92Var9 != null) {
                    int iOrdinal4 = g92Var9.ordinal();
                    if (iOrdinal4 == 0) {
                        bundle2.putString("ad_personalization", "granted");
                    } else if (iOrdinal4 == 1) {
                        bundle2.putString("ad_personalization", "denied");
                    }
                }
                hf8 hf8Var2 = firebaseAnalytics2.a;
                hf8Var2.getClass();
                hf8Var2.a(new oe8(hf8Var2, bundle2, 1));
                break;
            default:
                FirebaseAnalytics firebaseAnalytics3 = FirebaseAnalytics.getInstance(yl7Var.a);
                if (bundle != null) {
                    firebaseAnalytics3.getClass();
                    bundle = new Bundle(bundle);
                }
                hf8 hf8Var3 = firebaseAnalytics3.a;
                hf8Var3.getClass();
                hf8Var3.a(new oe8(hf8Var3, bundle, 2));
                break;
        }
        return null;
    }
}
