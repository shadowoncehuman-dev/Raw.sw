package defpackage;

import android.app.Activity;
import android.os.Build;
import com.facebook.react.bridge.ReactApplicationContext;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ke6 implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ ne6 y;

    public /* synthetic */ ke6(ne6 ne6Var, int i) {
        this.x = i;
        this.y = ne6Var;
    }

    public final Object invoke() throws vv1, qv1 {
        Activity.ScreenCaptureCallback screenCaptureCallback;
        Activity activityD;
        int i = this.x;
        int i2 = 0;
        ne6 ne6Var = this.y;
        switch (i) {
            case 0:
                ne6.a(ne6Var);
                return Unit.INSTANCE;
            case 1:
                bg6 bg6Var = ne6Var.b;
                if (bg6Var != null) {
                    bg6Var.b = false;
                }
                return Unit.INSTANCE;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                ne6.b(ne6Var);
                bg6 bg6Var2 = ne6Var.b;
                if (bg6Var2 != null) {
                    bg6Var2.b = true;
                }
                return Unit.INSTANCE;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                if (Build.VERSION.SDK_INT >= 34) {
                    ne6Var.a = new je6(ne6Var);
                    ne6.b(ne6Var);
                } else {
                    ReactApplicationContext reactApplicationContextF = ne6Var.getAppContext().b.f();
                    if (reactApplicationContextF == null) {
                        throw new qv1();
                    }
                    ne6Var.b = new bg6(reactApplicationContextF, new ke6(ne6Var, i2));
                }
                return Unit.INSTANCE;
            default:
                bg6 bg6Var3 = ne6Var.b;
                if (bg6Var3 != null) {
                    bg6Var3.onHostDestroy();
                }
                if (Build.VERSION.SDK_INT >= 34 && (screenCaptureCallback = ne6Var.a) != null && (activityD = ne6Var.getAppContext().d()) != null) {
                    a44.i(activityD, screenCaptureCallback);
                }
                return Unit.INSTANCE;
        }
    }
}
