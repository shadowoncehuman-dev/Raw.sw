package defpackage;

import com.swmansion.gesturehandler.react.RNGestureHandlerModule;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rj5 {
    public static RNGestureHandlerModule a(int i) {
        WeakReference weakReference = (WeakReference) RNGestureHandlerModule.access$getModules$cp().get(Integer.valueOf(i));
        RNGestureHandlerModule rNGestureHandlerModule = weakReference != null ? (RNGestureHandlerModule) weakReference.get() : null;
        if (rNGestureHandlerModule == null) {
            RNGestureHandlerModule.access$getModules$cp().remove(Integer.valueOf(i));
            RNGestureHandlerModule.access$getRegistries$cp().remove(Integer.valueOf(i));
        }
        return rNGestureHandlerModule;
    }
}
