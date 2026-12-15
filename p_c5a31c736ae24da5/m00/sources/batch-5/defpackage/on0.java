package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class on0 implements ed6 {
    public final /* synthetic */ int a;
    public final /* synthetic */ xf2 b;

    public /* synthetic */ on0(xf2 xf2Var, int i) {
        this.a = i;
        this.b = xf2Var;
    }

    public final Bundle a() {
        int i = this.a;
        xf2 xf2Var = this.b;
        switch (i) {
            case 0:
                Bundle bundle = new Bundle();
                sn0 sn0Var = ((un0) xf2Var).F;
                sn0Var.getClass();
                LinkedHashMap linkedHashMap = sn0Var.b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(linkedHashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(linkedHashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(sn0Var.d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(sn0Var.g));
                return bundle;
        }
        while (xf2.p(xf2Var.o())) {
        }
        xf2Var.R.d(uq3.ON_STOP);
        return new Bundle();
    }
}
