package defpackage;

import android.content.Context;
import com.facebook.react.bridge.ReactContext;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qf6 {
    public Integer a;

    public final void a(of6 of6Var, fe6 fe6Var) {
        int height = of6Var.F ? 0 : of6Var.getToolbar().getHeight();
        Integer num = this.a;
        if (num != null && height == num.intValue()) {
            return;
        }
        this.a = Integer.valueOf(height);
        if (fe6Var != null) {
            Context context = fe6Var.getContext();
            context.getClass();
            ReactContext reactContext = (ReactContext) context;
            int iR = t73.r(reactContext);
            fe6Var.getId();
            t73.n(reactContext).e(new dr2(ve2.u(fe6Var, height), iR, fe6Var.getId()));
        }
    }
}
