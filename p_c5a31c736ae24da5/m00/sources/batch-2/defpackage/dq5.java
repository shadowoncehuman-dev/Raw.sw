package defpackage;

import com.facebook.react.bridge.GuardedRunnable;
import com.facebook.react.uimanager.UIManagerModule;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class dq5 extends GuardedRunnable {
    public final /* synthetic */ eq5 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dq5(eq5 eq5Var, z97 z97Var) {
        super(z97Var);
        this.x = eq5Var;
    }

    public final void runGuarded() {
        eq5 eq5Var = this.x;
        UIManagerModule uIManagerModule = (UIManagerModule) eq5Var.getReactContext().a.getNativeModule(UIManagerModule.class);
        if (uIManagerModule != null) {
            uIManagerModule.updateNodeSize(eq5Var.getId(), eq5Var.z, eq5Var.A);
        }
    }
}
