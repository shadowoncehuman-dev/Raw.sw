package defpackage;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class gw7 {
    public static h48 a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        h48 h48VarG = h48.g(null, rootWindowInsets);
        e48 e48Var = h48VarG.a;
        e48Var.w(h48VarG);
        View rootView = view.getRootView();
        e48Var.d(rootView);
        e48Var.o(rootView);
        e48Var.p();
        return h48VarG;
    }
}
