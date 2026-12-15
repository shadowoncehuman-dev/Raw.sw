package defpackage;

import android.webkit.ValueCallback;
import com.facebook.react.bridge.Callback;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class ye2 implements ValueCallback {
    public final /* synthetic */ Callback a;

    public /* synthetic */ ye2(Callback callback) {
        this.a = callback;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        this.a.invoke(new Object[]{(Boolean) obj});
    }
}
