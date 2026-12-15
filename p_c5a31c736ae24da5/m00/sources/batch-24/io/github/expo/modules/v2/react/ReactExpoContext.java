package io.github.expo.modules.v2.react;

import com.facebook.react.bridge.ReactApplicationContext;
import io.github.expo.kolibri.binary.BinaryTag;
import io.github.expo.modules.v2.ExpoContext;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lio/github/expo/modules/v2/react/ReactExpoContext;", "Lio/github/expo/modules/v2/ExpoContext;", "reactContext", "Lcom/facebook/react/bridge/ReactApplicationContext;", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "getReactContext", "()Lcom/facebook/react/bridge/ReactApplicationContext;", "react_release"}, k = 1, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
public final class ReactExpoContext extends ExpoContext {
    private final ReactApplicationContext reactContext;

    public ReactExpoContext(ReactApplicationContext reactApplicationContext) {
        reactApplicationContext.getClass();
        this.reactContext = reactApplicationContext;
    }

    public final ReactApplicationContext getReactContext() {
        return this.reactContext;
    }
}
