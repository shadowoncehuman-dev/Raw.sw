package defpackage;

import android.media.AudioManager;
import com.facebook.react.bridge.ReactApplicationContext;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y45 implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ a55 y;

    public /* synthetic */ y45(a55 a55Var, int i) {
        this.x = i;
        this.y = a55Var;
    }

    public final Object invoke() {
        int i = this.x;
        a55 a55Var = this.y;
        switch (i) {
            case 0:
                a55Var.a.post(new x45(a55Var, 0));
                break;
            case 1:
                a55Var.a.post(new x45(a55Var, 1));
                break;
            case 2:
                a55Var.a.post(new x45(a55Var, 3));
                break;
            case 3:
                a55Var.a.post(new x45(a55Var, 4));
                break;
            case 4:
                ReactApplicationContext reactApplicationContextF = a55Var.getAppContext().b.f();
                Object systemService = reactApplicationContextF != null ? reactApplicationContextF.getSystemService("audio") : null;
                a55Var.b = systemService instanceof AudioManager ? (AudioManager) systemService : null;
                break;
            default:
                a55Var.a.post(new x45(a55Var, 2));
                break;
        }
        return Unit.INSTANCE;
    }
}
