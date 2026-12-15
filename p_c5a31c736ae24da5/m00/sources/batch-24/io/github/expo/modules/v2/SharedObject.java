package io.github.expo.modules.v2;

import io.github.expo.kolibri.binary.BinaryTag;
import io.github.expo.modules.v2.jsi.CurrentRuntime;
import io.github.expo.modules.v2.jsi.JavaScriptRuntime;
import java.lang.ref.WeakReference;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b'\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"Lio/github/expo/modules/v2/SharedObject;", "Lio/github/expo/modules/v2/ExpoObject;", "<init>", "()V", "context", "Lio/github/expo/modules/v2/ExpoContext;", "(Lio/github/expo/modules/v2/ExpoContext;)V", "sharedObjectDidRelease", "", "getAdditionalMemoryPressure", "", "react_release"}, k = 1, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
public abstract class SharedObject extends ExpoObject {
    public SharedObject() {
        ExpoContext context;
        JavaScriptRuntime javaScriptRuntime = CurrentRuntime.INSTANCE.get();
        if (javaScriptRuntime == null || (context = javaScriptRuntime.getContext()) == null) {
            return;
        }
        this.contextRef = new WeakReference<>(context);
    }

    public int getAdditionalMemoryPressure() {
        return 0;
    }

    public SharedObject(ExpoContext expoContext) {
        expoContext.getClass();
        this.contextRef = new WeakReference<>(expoContext);
    }

    public void sharedObjectDidRelease() {
    }
}
