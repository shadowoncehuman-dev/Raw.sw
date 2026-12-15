package defpackage;

import expo.modules.video.player.VideoPlayer;
import expo.modules.video.records.VideoTrack;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wu7 implements z9 {
    public final /* synthetic */ VideoPlayer a;

    public wu7(VideoPlayer videoPlayer) {
        this.a = videoPlayer;
    }

    public final void g(y9 y9Var, ue2 ue2Var) {
        Object obj;
        Object next;
        ue2 format;
        ue2Var.getClass();
        VideoPlayer videoPlayer = this.a;
        Iterator it = videoPlayer.e0.iterator();
        do {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                format = ((VideoTrack) next).getFormat();
            }
            VideoTrack videoTrack = (VideoTrack) obj;
            VideoTrack videoTrack2 = videoPlayer.b0;
            videoPlayer.b0 = videoTrack;
            videoPlayer.Q0(new e75(videoTrack, videoTrack2));
        } while (!t73.d(format != null ? format.a : null, ue2Var.a));
        obj = next;
        VideoTrack videoTrack3 = (VideoTrack) obj;
        VideoTrack videoTrack4 = videoPlayer.b0;
        videoPlayer.b0 = videoTrack3;
        videoPlayer.Q0(new e75(videoTrack3, videoTrack4));
    }
}
