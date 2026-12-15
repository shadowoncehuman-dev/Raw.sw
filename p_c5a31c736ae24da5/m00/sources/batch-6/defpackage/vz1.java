package defpackage;

import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.adapters.react.ReactAdapterPackage;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vz1 implements cs5 {
    public static final z47 b = new z47(new u7(15));
    public final wf4 a;

    public vz1() {
        List listL = a51.l();
        wf4 wf4Var = new wf4();
        wf4Var.b = new ReactAdapterPackage();
        wf4Var.d = null;
        be1 be1Var = new be1(27, false);
        be1Var.y = listL;
        wf4Var.a = be1Var;
        this.a = wf4Var;
    }

    public final List createNativeModules(ReactApplicationContext reactApplicationContext) {
        reactApplicationContext.getClass();
        return this.a.createNativeModules(reactApplicationContext);
    }

    public final List createViewManagers(ReactApplicationContext reactApplicationContext) {
        return this.a.createViewManagers(reactApplicationContext);
    }
}
