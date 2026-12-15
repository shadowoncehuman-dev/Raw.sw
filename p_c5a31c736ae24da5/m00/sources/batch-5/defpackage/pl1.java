package defpackage;

import android.view.ViewTreeObserver;
import com.swmansion.reanimated.DrawPassDetector;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class pl1 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ DrawPassDetector x;

    public /* synthetic */ pl1(DrawPassDetector drawPassDetector) {
        this.x = drawPassDetector;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        DrawPassDetector.a(this.x);
    }
}
