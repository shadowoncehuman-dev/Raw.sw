package expo.modules.adapters.react;

import android.content.Context;
import com.facebook.react.bridge.ReactContext;
import expo.modules.core.BasePackage;
import java.util.Arrays;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ReactAdapterPackage extends BasePackage {
    @Override // expo.modules.core.BasePackage, defpackage.nz4
    public final List createInternalModules(Context context) {
        ReactContext reactContext = (ReactContext) context;
        uj7 uj7Var = new uj7();
        uj7Var.b = new WeakHashMap();
        new WeakHashMap();
        uj7Var.a = reactContext;
        pu1 pu1Var = new pu1();
        pu1Var.a = reactContext;
        return Arrays.asList(uj7Var, pu1Var, new y25(reactContext));
    }
}
