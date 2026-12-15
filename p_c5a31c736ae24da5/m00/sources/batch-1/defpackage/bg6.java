package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import com.facebook.react.bridge.ReactApplicationContext;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bg6 implements ar3 {
    public final ReactApplicationContext a;
    public boolean b = true;
    public String c = "";
    public final ag6 d;

    public bg6(ReactApplicationContext reactApplicationContext, ke6 ke6Var) {
        this.a = reactApplicationContext;
        ag6 ag6Var = new ag6(this, ke6Var, new Handler(Looper.getMainLooper()));
        this.d = ag6Var;
        reactApplicationContext.getContentResolver().registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, ag6Var);
    }

    @Override // defpackage.ar3
    public final void onHostDestroy() {
        this.a.getContentResolver().unregisterContentObserver(this.d);
    }

    @Override // defpackage.ar3
    public final void onHostPause() {
        this.b = false;
    }

    @Override // defpackage.ar3
    public final void onHostResume() {
        this.b = true;
    }
}
