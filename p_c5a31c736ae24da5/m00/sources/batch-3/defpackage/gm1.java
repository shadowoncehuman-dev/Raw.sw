package defpackage;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gm1 implements View.OnApplyWindowInsetsListener {
    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        mm1 mm1Var = (mm1) view;
        boolean z = false;
        boolean z2 = windowInsets.getSystemWindowInsetTop() > 0;
        mm1Var.T = windowInsets;
        mm1Var.U = z2;
        if (!z2 && mm1Var.getBackground() == null) {
            z = true;
        }
        mm1Var.setWillNotDraw(z);
        mm1Var.requestLayout();
        return windowInsets.consumeSystemWindowInsets();
    }
}
