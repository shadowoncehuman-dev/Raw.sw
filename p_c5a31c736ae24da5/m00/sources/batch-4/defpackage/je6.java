package defpackage;

import android.app.Activity;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class je6 implements Activity.ScreenCaptureCallback {
    public final /* synthetic */ ne6 a;

    public je6(ne6 ne6Var) {
        this.a = ne6Var;
    }

    @Override // android.app.Activity.ScreenCaptureCallback
    public final void onScreenCaptured() {
        ne6.a(this.a);
    }
}
