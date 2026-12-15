package defpackage;

import android.content.Intent;
import expo.modules.webbrowser.BrowserProxyActivity;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h18 implements dn5 {
    public final boolean onNewIntent(Intent intent) {
        intent.getClass();
        if (!t73.d(intent.getAction(), "android.intent.action.VIEW")) {
            return false;
        }
        WeakReference weakReference = BrowserProxyActivity.z;
        BrowserProxyActivity browserProxyActivity = (BrowserProxyActivity) BrowserProxyActivity.z.get();
        if (browserProxyActivity == null || browserProxyActivity.isFinishing()) {
            return false;
        }
        browserProxyActivity.finishAndRemoveTask();
        return false;
    }
}
