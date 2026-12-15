package defpackage;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class wg2 {
    public static final vg2 a = vg2.a;

    public static vg2 a(uf2 uf2Var) {
        while (uf2Var != null) {
            if (uf2Var.w()) {
                uf2Var.s();
            }
            uf2Var = uf2Var.T;
        }
        return a;
    }

    public static void b(zy7 zy7Var) {
        if (kg2.L(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(zy7Var.x.getClass().getName()), zy7Var);
        }
    }

    public static final void c(uf2 uf2Var, String str) {
        uf2Var.getClass();
        str.getClass();
        b(new sg2(uf2Var, "Attempting to reuse fragment " + uf2Var + " with previous ID " + str));
        a(uf2Var).getClass();
    }
}
