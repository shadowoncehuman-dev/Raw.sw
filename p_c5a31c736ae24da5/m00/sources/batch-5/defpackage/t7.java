package defpackage;

import android.os.Bundle;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class t7 implements br3 {
    public final /* synthetic */ t78 A;
    public final /* synthetic */ sn0 x;
    public final /* synthetic */ String y;
    public final /* synthetic */ i7 z;

    public /* synthetic */ t7(sn0 sn0Var, String str, i7 i7Var, t78 t78Var) {
        this.x = sn0Var;
        this.y = str;
        this.z = i7Var;
        this.A = t78Var;
    }

    public final void e(gr3 gr3Var, uq3 uq3Var) {
        uq3 uq3Var2 = uq3.ON_START;
        sn0 sn0Var = this.x;
        String str = this.y;
        if (uq3Var2 != uq3Var) {
            if (uq3.ON_STOP == uq3Var) {
                sn0Var.e.remove(str);
                return;
            } else {
                if (uq3.ON_DESTROY == uq3Var) {
                    sn0Var.e(str);
                    return;
                }
                return;
            }
        }
        LinkedHashMap linkedHashMap = sn0Var.e;
        Bundle bundle = sn0Var.g;
        LinkedHashMap linkedHashMap2 = sn0Var.f;
        i7 i7Var = this.z;
        t78 t78Var = this.A;
        linkedHashMap.put(str, new v7(i7Var, t78Var));
        if (linkedHashMap2.containsKey(str)) {
            Object obj = linkedHashMap2.get(str);
            linkedHashMap2.remove(str);
            i7Var.h(obj);
        }
        h7 h7Var = (h7) to.r(str, bundle);
        if (h7Var != null) {
            bundle.remove(str);
            i7Var.h(t78Var.M(h7Var.x, h7Var.y));
        }
    }
}
