package defpackage;

import expo.modules.video.player.VideoPlayer;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class av7 implements o55 {
    public final /* synthetic */ cj2 x;

    public av7(cj2 cj2Var) {
        this.x = cj2Var;
    }

    @Override // defpackage.o55
    public final void Q(boolean z) {
        VideoPlayer videoPlayer = (VideoPlayer) ((WeakReference) this.x.A).get();
        if (videoPlayer == null) {
            return;
        }
        if (z) {
            gu7 gu7Var = gu7.a;
            gu7.g.add(videoPlayer);
            gu7.a();
        } else {
            gu7 gu7Var2 = gu7.a;
            gu7.g.remove(videoPlayer);
            gu7.a();
        }
    }

    @Override // defpackage.o55
    public final void u(int i) {
        VideoPlayer videoPlayer = (VideoPlayer) ((WeakReference) this.x.A).get();
        if (videoPlayer == null) {
            return;
        }
        if (i != 1) {
            if (i == 2 || i == 3) {
                if (videoPlayer.F.m()) {
                    gu7 gu7Var = gu7.a;
                    gu7.g.add(videoPlayer);
                    gu7.a();
                    return;
                }
                return;
            }
            if (i != 4) {
                return;
            }
        }
        gu7 gu7Var2 = gu7.a;
        gu7.g.add(videoPlayer);
        gu7.a();
    }
}
