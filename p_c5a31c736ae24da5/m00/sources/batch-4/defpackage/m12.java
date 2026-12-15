package defpackage;

import com.facebook.react.fabric.DevToolsReactPerfLogger;
import com.facebook.react.fabric.FabricUIManager;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class m12 implements DevToolsReactPerfLogger.DevToolsReactPerfLoggerListener {
    public final void onFabricCommitEnd(DevToolsReactPerfLogger.FabricCommitPoint fabricCommitPoint) {
        FabricUIManager.a(fabricCommitPoint);
    }
}
