package defpackage;

import android.app.Activity;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactContext;
import java.util.WeakHashMap;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class df6 implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ ef6 y;

    public /* synthetic */ df6(ef6 ef6Var, int i) {
        this.x = i;
        this.y = ef6Var;
    }

    public final Object invoke() {
        int i = this.x;
        ef6 ef6Var = this.y;
        switch (i) {
            case 0:
                uj7 uj7Var = (uj7) ef6Var.getAppContext().a.a.get(uj7.class);
                if (uj7Var != null) {
                    uj7Var.b(ef6Var);
                    return Unit.INSTANCE;
                }
                a66.m("Could not find implementation for UIManager.");
                return null;
            default:
                uj7 uj7Var2 = (uj7) ef6Var.getAppContext().a.a.get(uj7.class);
                if (uj7Var2 == null) {
                    a66.m("Could not find implementation for UIManager.");
                    return null;
                }
                ReactContext reactContext = uj7Var2.a;
                WeakHashMap weakHashMap = uj7Var2.b;
                reactContext.removeLifecycleEventListener((LifecycleEventListener) weakHashMap.get(ef6Var));
                weakHashMap.remove(ef6Var);
                Integer num = ef6Var.a;
                if (num != null) {
                    int iIntValue = num.intValue();
                    Activity activityD = ef6Var.getAppContext().d();
                    if (activityD != null) {
                        activityD.setRequestedOrientation(iIntValue);
                    }
                }
                return Unit.INSTANCE;
        }
    }
}
