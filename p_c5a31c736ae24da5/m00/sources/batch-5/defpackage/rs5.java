package defpackage;

import com.facebook.react.bridge.GuardedRunnable;
import com.facebook.react.uimanager.UIManagerModule;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rs5 extends GuardedRunnable {
    public final /* synthetic */ ss5 x;
    public final /* synthetic */ n53 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rs5(ss5 ss5Var, n53 n53Var, z97 z97Var) {
        super(z97Var);
        this.x = ss5Var;
        this.y = n53Var;
    }

    public final void runGuarded() {
        ss5 ss5Var = this.x;
        UIManagerModule uIManagerModule = (UIManagerModule) ss5Var.getReactContext().a.getNativeModule(UIManagerModule.class);
        if (uIManagerModule != null) {
            int id = ss5Var.getId();
            n53 n53Var = this.y;
            uIManagerModule.updateInsetsPadding(id, n53Var.b, n53Var.a, n53Var.d, n53Var.c);
        }
    }
}
