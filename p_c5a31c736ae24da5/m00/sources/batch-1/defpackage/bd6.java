package defpackage;

import android.os.Bundle;
import java.util.Arrays;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bd6 implements ed6 {
    public final d74 a;
    public boolean b;
    public Bundle c;
    public final z47 d;

    public bd6(d74 d74Var, zx7 zx7Var) {
        d74Var.getClass();
        this.a = d74Var;
        this.d = new z47(new gf4(7, zx7Var));
    }

    @Override // defpackage.ed6
    public final Bundle a() {
        Bundle bundleD = vv.d((Pair[]) Arrays.copyOf(new Pair[0], 0));
        Bundle bundle = this.c;
        if (bundle != null) {
            bundleD.putAll(bundle);
        }
        for (Map.Entry entry : ((cd6) this.d.getValue()).b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle bundleA = ((cg2) ((yc6) entry.getValue()).a.C).a();
            if (!bundleA.isEmpty()) {
                str.getClass();
                bundleD.putBundle(str, bundleA);
            }
        }
        this.b = false;
        return bundleD;
    }

    public final void b() {
        if (this.b) {
            return;
        }
        Bundle bundleX = this.a.x("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle bundleD = vv.d((Pair[]) Arrays.copyOf(new Pair[0], 0));
        Bundle bundle = this.c;
        if (bundle != null) {
            bundleD.putAll(bundle);
        }
        if (bundleX != null) {
            bundleD.putAll(bundleX);
        }
        this.c = bundleD;
        this.b = true;
    }
}
