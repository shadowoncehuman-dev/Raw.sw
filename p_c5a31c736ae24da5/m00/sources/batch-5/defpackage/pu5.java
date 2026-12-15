package defpackage;

import android.widget.LinearLayout;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pu5 extends LinearLayout {
    public String x;

    public final void setName$ReactAndroid(String str) {
        str.getClass();
        if (str.equals(this.x)) {
            return;
        }
        this.x = str;
        if (str.length() == 0) {
            return;
        }
        ReactSoftExceptionLogger.logSoftException("ReactUnimplementedView", new ReactNoCrashSoftException(dr0.j("UnimplementedView: native component '", str, "' is not registered. Ensure the native library defines a ViewManager for this component.")));
    }
}
