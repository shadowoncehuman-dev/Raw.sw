package defpackage;

import expo.modules.video.FullscreenPlayerActivity;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class mj2 implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ FullscreenPlayerActivity y;

    public /* synthetic */ mj2(FullscreenPlayerActivity fullscreenPlayerActivity, int i) {
        this.x = i;
        this.y = fullscreenPlayerActivity;
    }

    public final Object invoke() {
        int i = this.x;
        FullscreenPlayerActivity fullscreenPlayerActivity = this.y;
        switch (i) {
            case 0:
                int i2 = FullscreenPlayerActivity.I;
                fullscreenPlayerActivity.finish();
                break;
            default:
                int i3 = FullscreenPlayerActivity.I;
                fullscreenPlayerActivity.setRequestedOrientation(-1);
                break;
        }
        return Unit.INSTANCE;
    }
}
