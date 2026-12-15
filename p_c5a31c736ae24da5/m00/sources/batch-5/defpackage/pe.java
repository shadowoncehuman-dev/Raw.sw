package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pe implements ed6 {
    public final /* synthetic */ int a;
    public final Object b;

    public pe(d74 d74Var) {
        this.a = 1;
        this.b = new LinkedHashSet();
        d74Var.Z("androidx.savedstate.Restarter", this);
    }

    public final Bundle a() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                Bundle bundle = new Bundle();
                ((re) obj).q().getClass();
                return bundle;
            default:
                Bundle bundleD = vv.d((Pair[]) Arrays.copyOf(new Pair[0], 0));
                List listB1 = gl0.b1((LinkedHashSet) obj);
                bundleD.putStringArrayList("classes_to_restore", listB1 instanceof ArrayList ? (ArrayList) listB1 : new ArrayList<>(listB1));
                return bundleD;
        }
    }

    public pe(re reVar) {
        this.a = 0;
        this.b = reVar;
    }
}
