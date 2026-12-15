package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ew7 implements View.OnApplyWindowInsetsListener {
    public h48 a = null;
    public final /* synthetic */ View b;
    public final /* synthetic */ lw4 c;

    public ew7(View view, lw4 lw4Var) {
        this.b = view;
        this.c = lw4Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        h48 h48VarG = h48.g(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        lw4 lw4Var = this.c;
        if (i < 30) {
            fw7.a(windowInsets, this.b);
            if (h48VarG.equals(this.a)) {
                return lw4Var.c(view, h48VarG).f();
            }
        }
        this.a = h48VarG;
        h48 h48VarC = lw4Var.c(view, h48VarG);
        if (i >= 30) {
            return h48VarC.f();
        }
        WeakHashMap weakHashMap = nw7.a;
        view.requestApplyInsets();
        return h48VarC.f();
    }
}
