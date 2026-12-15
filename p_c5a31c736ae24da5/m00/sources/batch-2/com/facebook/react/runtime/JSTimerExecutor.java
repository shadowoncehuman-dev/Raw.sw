package com.facebook.react.runtime;

import com.facebook.jni.HybridClassBase;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableNativeArray;
import com.facebook.soloader.SoLoader;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002J\u0010\u0010\u0004\u001a\u00020\u0003H\u0082 ¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0082 ¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/facebook/react/runtime/JSTimerExecutor;", "Lcom/facebook/jni/HybridClassBase;", "Lya3;", "", "initHybrid", "()V", "Lcom/facebook/react/bridge/WritableNativeArray;", "timerIDs", "callTimers", "(Lcom/facebook/react/bridge/WritableNativeArray;)V", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class JSTimerExecutor extends HybridClassBase implements ya3 {
    static {
        SoLoader.m("rninstance");
    }

    public JSTimerExecutor() {
        initHybrid();
    }

    private final native void callTimers(WritableNativeArray timerIDs);

    private final native void initHybrid();

    public final void callTimers(WritableArray writableArray) {
        writableArray.getClass();
        callTimers((WritableNativeArray) writableArray);
    }

    public final void callIdleCallbacks(double d) {
    }

    public final void emitTimeDriftWarning(String str) {
    }
}
