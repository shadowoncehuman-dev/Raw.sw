package com.swmansion.reanimated;

import android.content.Context;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.runtime.ReactHostImpl;
import com.testranker.android.MainApplication;
import defpackage.so5;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/swmansion/reanimated/DevMenuUtils;", "", "<init>", "()V", "Lcom/facebook/react/bridge/ReactApplicationContext;", "context", "Log1;", "handler", "", "addDevMenuOption", "(Lcom/facebook/react/bridge/ReactApplicationContext;Log1;)V", "react-native-reanimated_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DevMenuUtils {
    public static final DevMenuUtils INSTANCE = new DevMenuUtils();

    private DevMenuUtils() {
    }

    public static final void addDevMenuOption(ReactApplicationContext context, og1 handler) {
        context.getClass();
        handler.getClass();
        if (context.getApplicationContext() instanceof MainApplication) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            so5 so5Var = (so5) ((MainApplication) applicationContext).x.getValue();
            so5Var.getClass();
            if (((ReactHostImpl) so5Var).f != null) {
                return;
            }
            of7.n("[Reanimated] DevSupportManager is not available");
        }
    }
}
