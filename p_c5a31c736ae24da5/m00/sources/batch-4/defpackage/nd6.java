package defpackage;

import android.graphics.SurfaceTexture;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class nd6 implements SurfaceTexture.OnFrameAvailableListener {
    public final /* synthetic */ od6 x;

    public /* synthetic */ nd6(od6 od6Var) {
        this.x = od6Var;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.x.x.set(true);
    }
}
