package defpackage;

import android.view.View;
import com.facebook.react.fabric.mounting.SurfaceMountingManager;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class d47 implements Runnable {
    public final /* synthetic */ View A;
    public final /* synthetic */ int x;
    public final /* synthetic */ int y;
    public final /* synthetic */ int z;

    public /* synthetic */ d47(int i, int i2, int i3, View view) {
        this.x = i;
        this.y = i2;
        this.z = i3;
        this.A = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SurfaceMountingManager.c(this.x, this.y, this.z, this.A);
    }
}
