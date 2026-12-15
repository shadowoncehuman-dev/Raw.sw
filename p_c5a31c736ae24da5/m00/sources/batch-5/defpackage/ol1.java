package defpackage;

import com.swmansion.reanimated.DrawPassDetector;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class ol1 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ DrawPassDetector y;

    public /* synthetic */ ol1(DrawPassDetector drawPassDetector, int i) {
        this.x = i;
        this.y = drawPassDetector;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        DrawPassDetector drawPassDetector = this.y;
        switch (i) {
            case 0:
                DrawPassDetector.c(drawPassDetector);
                break;
            default:
                DrawPassDetector.b(drawPassDetector);
                break;
        }
    }
}
