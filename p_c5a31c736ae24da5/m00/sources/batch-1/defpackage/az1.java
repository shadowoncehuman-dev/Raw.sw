package defpackage;

import com.facebook.imageutils.JfifUtil;
import com.facebook.react.bridge.ReactApplicationContext;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class az1 implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ kz1 y;

    public /* synthetic */ az1(kz1 kz1Var, int i) {
        this.x = i;
        this.y = kz1Var;
    }

    public final Object invoke() {
        switch (this.x) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                this.y.a = true;
                break;
            case 1:
                this.y.a = false;
                break;
            case 2:
                ReactApplicationContext reactApplicationContextF = this.y.getAppContext().b.f();
                if (reactApplicationContextF != null) {
                    reactApplicationContextF.registerComponentCallbacks(xy1.x);
                }
                break;
            default:
                ReactApplicationContext reactApplicationContextF2 = this.y.getAppContext().b.f();
                if (reactApplicationContextF2 != null) {
                    reactApplicationContextF2.unregisterComponentCallbacks(xy1.x);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
