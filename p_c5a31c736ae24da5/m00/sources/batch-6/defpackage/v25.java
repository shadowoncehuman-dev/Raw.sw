package defpackage;

import android.os.Bundle;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class v25 implements u25 {
    public final /* synthetic */ y25 a;
    public final /* synthetic */ pm4 b;
    public final /* synthetic */ String[] c;

    public /* synthetic */ v25(y25 y25Var, pm4 pm4Var, String[] strArr) {
        this.a = y25Var;
        this.b = pm4Var;
        this.c = strArr;
    }

    public final void a(HashMap map) {
        String[] strArr = this.c;
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        y25 y25Var = this.a;
        y25Var.getClass();
        final pm4 pm4Var = this.b;
        y25Var.j(new u25() { // from class: x25
            public final void a(HashMap map2) {
                boolean z;
                boolean z2;
                String str;
                boolean z3 = false;
                if (!map2.isEmpty()) {
                    Iterator it = map2.entrySet().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = true;
                            break;
                        } else if (((t25) ((Map.Entry) it.next()).getValue()).a != 1) {
                            z = false;
                            break;
                        }
                    }
                } else {
                    z = true;
                    break;
                }
                if (map2.isEmpty()) {
                    z2 = false;
                } else {
                    if (!map2.isEmpty()) {
                        Iterator it2 = map2.entrySet().iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (((t25) ((Map.Entry) it2.next()).getValue()).a != 3) {
                                    z2 = false;
                                }
                            }
                        }
                    }
                    z2 = true;
                }
                if (!map2.isEmpty()) {
                    Iterator it3 = map2.entrySet().iterator();
                    do {
                        if (!it3.hasNext()) {
                            z3 = true;
                            break;
                        }
                    } while (((t25) ((Map.Entry) it3.next()).getValue()).b);
                } else {
                    z3 = true;
                    break;
                }
                Bundle bundle = new Bundle();
                bundle.putString("expires", "never");
                if (z) {
                    str = "granted";
                } else {
                    str = z2 ? "denied" : "undetermined";
                }
                bundle.putString("status", str);
                bundle.putBoolean("canAskAgain", z3);
                bundle.putBoolean("granted", z);
                pm4Var.f(bundle);
            }
        }, (String[]) Arrays.copyOf(strArr2, strArr2.length));
    }
}
