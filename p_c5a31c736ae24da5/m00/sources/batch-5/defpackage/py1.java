package defpackage;

import android.view.View;
import android.view.ViewGroup;
import expo.modules.imagepicker.ExpoCropImageActivity;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class py1 implements lw4 {
    public final h48 c(View view, h48 h48Var) {
        int i = ExpoCropImageActivity.b0;
        view.getClass();
        n53 n53VarH = h48Var.a.h(647);
        n53VarH.getClass();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            of7.p("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return null;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins(n53VarH.a, n53VarH.b, n53VarH.c, n53VarH.d);
        view.setLayoutParams(marginLayoutParams);
        return h48Var;
    }
}
