package defpackage;

import com.facebook.react.animated.NativeAnimatedModule;
import com.facebook.react.bridge.ReactApplicationContext;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hj4 extends yp2 {
    public final /* synthetic */ NativeAnimatedModule x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hj4(ReactApplicationContext reactApplicationContext, NativeAnimatedModule nativeAnimatedModule) {
        super(reactApplicationContext);
        this.x = nativeAnimatedModule;
    }

    public final void doFrameGuarded(long j) {
        NativeAnimatedModule nativeAnimatedModule = this.x;
        try {
            NativeAnimatedModule.access$setEnqueuedAnimationOnFrame$p(nativeAnimatedModule, false);
            pj4 nodesManager = nativeAnimatedModule.getNodesManager();
            if (nodesManager == null) {
                return;
            }
            if (nodesManager.c.size() > 0 || nodesManager.d.size() > 0) {
                nodesManager.m(j);
            }
            NativeAnimatedModule.access$enqueueFrameCallback(nativeAnimatedModule);
        } catch (Exception e) {
            c82.o(e);
        }
    }
}
