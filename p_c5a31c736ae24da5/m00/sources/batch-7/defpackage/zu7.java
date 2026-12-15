package defpackage;

import expo.modules.video.VideoView;
import expo.modules.video.enums.AudioMixingMode;
import expo.modules.video.enums.PlayerStatus;
import expo.modules.video.player.VideoPlayer;
import expo.modules.video.records.AudioTrack;
import expo.modules.video.records.PlaybackError;
import expo.modules.video.records.SubtitleTrack;
import expo.modules.video.records.TimeUpdate;
import expo.modules.video.records.VideoSource;
import expo.modules.video.records.VideoTrack;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zu7 implements cv7 {
    public ue2 A;
    public rd7 B;
    public final ArrayList C;
    public final /* synthetic */ int x;
    public final WeakReference y;
    public final LinkedHashMap z;

    public zu7(VideoPlayer videoPlayer, int i) {
        this.x = i;
        switch (i) {
            case 1:
                this.y = new WeakReference(videoPlayer);
                this.z = new LinkedHashMap();
                this.C = new ArrayList();
                videoPlayer.F0(this);
                break;
            default:
                this.y = new WeakReference(videoPlayer);
                this.z = new LinkedHashMap();
                this.C = new ArrayList();
                videoPlayer.F0(this);
                break;
        }
    }

    public ue2 a() {
        ue2 ue2Var;
        i33 i33Var;
        wx1 wx1Var;
        VideoPlayer videoPlayer = (VideoPlayer) this.y.get();
        ue2 ue2Var2 = null;
        Object obj = null;
        ue2Var2 = null;
        vd7 vd7VarG0 = (videoPlayer == null || (wx1Var = videoPlayer.F) == null) ? null : wx1Var.G0();
        e33 e33Var = vd7VarG0 != null ? vd7VarG0.q : null;
        if (vd7VarG0 != null && (i33Var = vd7VarG0.H) != null) {
            Iterator it = i33Var.entrySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    md7 md7Var = (md7) entry.getKey();
                    rd7 rd7Var = (rd7) entry.getValue();
                    if (md7Var.c == 1) {
                        e33 e33Var2 = rd7Var.b;
                        e33Var2.getClass();
                        Integer num = (Integer) gl0.D0(e33Var2);
                        if (num != null) {
                            ue2Var = md7Var.d[num.intValue()];
                            break;
                        }
                    }
                }
                ue2Var = null;
                break;
            }
        }
        ue2Var = null;
        break;
        if (e33Var != null) {
            c33 c33VarM = e33Var.m(0);
            c33VarM.getClass();
            if (c33VarM.hasNext()) {
                String str = (String) c33VarM.next();
                for (Object obj2 : this.z.keySet()) {
                    if (t73.d(((ue2) obj2).d, str)) {
                        obj = obj2;
                        break;
                    }
                }
                ue2Var2 = (ue2) obj;
            }
        }
        return ue2Var == null ? ue2Var2 : ue2Var;
    }

    public ue2 b() {
        ue2 ue2Var;
        i33 i33Var;
        wx1 wx1Var;
        VideoPlayer videoPlayer = (VideoPlayer) this.y.get();
        ue2 ue2Var2 = null;
        Object obj = null;
        ue2Var2 = null;
        vd7 vd7VarG0 = (videoPlayer == null || (wx1Var = videoPlayer.F) == null) ? null : wx1Var.G0();
        e33 e33Var = vd7VarG0 != null ? vd7VarG0.y : null;
        if (vd7VarG0 != null && (i33Var = vd7VarG0.H) != null) {
            Iterator it = i33Var.entrySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    md7 md7Var = (md7) entry.getKey();
                    rd7 rd7Var = (rd7) entry.getValue();
                    if (md7Var.c == 3) {
                        e33 e33Var2 = rd7Var.b;
                        e33Var2.getClass();
                        Integer num = (Integer) gl0.D0(e33Var2);
                        if (num != null) {
                            ue2Var = md7Var.d[num.intValue()];
                            break;
                        }
                    }
                }
                ue2Var = null;
                break;
            }
        }
        ue2Var = null;
        break;
        if (e33Var != null) {
            c33 c33VarM = e33Var.m(0);
            c33VarM.getClass();
            if (c33VarM.hasNext()) {
                String str = (String) c33VarM.next();
                for (Object obj2 : this.z.keySet()) {
                    if (t73.d(((ue2) obj2).d, str)) {
                        obj = obj2;
                        break;
                    }
                }
                ue2Var2 = (ue2) obj;
            }
        }
        return ue2Var == null ? ue2Var2 : ue2Var;
    }

    public final void onAudioMixingModeChanged(VideoPlayer videoPlayer, AudioMixingMode audioMixingMode, AudioMixingMode audioMixingMode2) {
        int i = this.x;
    }

    public final void onIsPlayingChanged(VideoPlayer videoPlayer, boolean z, Boolean bool) {
        int i = this.x;
    }

    public final void onMutedChanged(VideoPlayer videoPlayer, boolean z, Boolean bool) {
        int i = this.x;
    }

    public final void onPlaybackRateChanged(VideoPlayer videoPlayer, float f, Float f2) {
        int i = this.x;
    }

    public final void onPlayedToEnd(VideoPlayer videoPlayer) {
        int i = this.x;
    }

    public final void onRenderedFirstFrame(VideoPlayer videoPlayer) {
        int i = this.x;
    }

    public final void onSourceChanged(VideoPlayer videoPlayer, VideoSource videoSource, VideoSource videoSource2) {
        int i = this.x;
    }

    public final void onStatusChanged(VideoPlayer videoPlayer, PlayerStatus playerStatus, PlayerStatus playerStatus2, PlaybackError playbackError) {
        switch (this.x) {
            case 0:
                playerStatus.getClass();
                break;
            default:
                playerStatus.getClass();
                break;
        }
    }

    public final void onTargetViewChanged(VideoPlayer videoPlayer, VideoView videoView, VideoView videoView2) {
        int i = this.x;
    }

    public final void onTimeUpdate(VideoPlayer videoPlayer, TimeUpdate timeUpdate) {
        int i = this.x;
    }

    public final void onTrackSelectionParametersChanged(VideoPlayer videoPlayer, vd7 vd7Var) {
        int i = this.x;
        vd7Var.getClass();
        switch (i) {
            case 0:
                this.A = a();
                break;
            default:
                this.A = b();
                break;
        }
    }

    public final void onTracksChanged(VideoPlayer videoPlayer, zd7 zd7Var) {
        int i = this.x;
        ArrayList arrayList = this.C;
        LinkedHashMap linkedHashMap = this.z;
        zd7Var.getClass();
        switch (i) {
            case 0:
                linkedHashMap.clear();
                arrayList.clear();
                c33 c33VarM = zd7Var.a.m(0);
                c33VarM.getClass();
                while (c33VarM.hasNext()) {
                    yd7 yd7Var = (yd7) c33VarM.next();
                    int i2 = yd7Var.a;
                    md7 md7Var = yd7Var.b;
                    for (int i3 = 0; i3 < i2; i3++) {
                        ue2 ue2Var = md7Var.d[i3];
                        ue2Var.getClass();
                        if (je4.k(ue2Var.n)) {
                            linkedHashMap.put(ue2Var, new Pair(md7Var, Integer.valueOf(i3)));
                            AudioTrack.Companion.getClass();
                            AudioTrack audioTrackA = as.a(ue2Var);
                            if (audioTrackA != null) {
                                arrayList.add(audioTrackA);
                            }
                        }
                    }
                }
                this.A = a();
                break;
            default:
                linkedHashMap.clear();
                arrayList.clear();
                c33 c33VarM2 = zd7Var.a.m(0);
                c33VarM2.getClass();
                while (c33VarM2.hasNext()) {
                    yd7 yd7Var2 = (yd7) c33VarM2.next();
                    int i4 = yd7Var2.a;
                    md7 md7Var2 = yd7Var2.b;
                    for (int i5 = 0; i5 < i4; i5++) {
                        ue2 ue2Var2 = md7Var2.d[i5];
                        ue2Var2.getClass();
                        if (je4.n(ue2Var2.n)) {
                            linkedHashMap.put(ue2Var2, new Pair(md7Var2, Integer.valueOf(i5)));
                            SubtitleTrack.Companion.getClass();
                            SubtitleTrack subtitleTrackA = w27.a(ue2Var2);
                            if (subtitleTrackA != null) {
                                arrayList.add(subtitleTrackA);
                            }
                        }
                    }
                }
                this.A = b();
                break;
        }
    }

    public final void onVideoTrackChanged(VideoPlayer videoPlayer, VideoTrack videoTrack, VideoTrack videoTrack2) {
        int i = this.x;
    }

    public final void onVolumeChanged(VideoPlayer videoPlayer, float f, Float f2) {
        int i = this.x;
    }

    public void y(boolean z) {
        wx1 wx1Var;
        vd7 vd7VarG0;
        wx1 wx1Var2;
        WeakReference weakReference = this.y;
        VideoPlayer videoPlayer = (VideoPlayer) weakReference.get();
        if (videoPlayer == null || (wx1Var = videoPlayer.F) == null || (vd7VarG0 = wx1Var.G0()) == null) {
            return;
        }
        vb1 vb1Var = new vb1((wb1) vd7VarG0);
        vb1Var.m(1, !z);
        vd7 vd7VarB = vb1Var.b();
        if (!z) {
            vd7VarB = vd7VarB.a().d(1).b();
        }
        VideoPlayer videoPlayer2 = (VideoPlayer) weakReference.get();
        if (videoPlayer2 == null || (wx1Var2 = videoPlayer2.F) == null) {
            return;
        }
        wx1Var2.J(vd7VarB);
    }

    public void z(boolean z) {
        wx1 wx1Var;
        vd7 vd7VarG0;
        wx1 wx1Var2;
        WeakReference weakReference = this.y;
        VideoPlayer videoPlayer = (VideoPlayer) weakReference.get();
        if (videoPlayer == null || (wx1Var = videoPlayer.F) == null || (vd7VarG0 = wx1Var.G0()) == null) {
            return;
        }
        vb1 vb1Var = new vb1((wb1) vd7VarG0);
        vb1Var.m(3, !z);
        vd7 vd7VarB = vb1Var.b();
        if (!z) {
            vd7VarB = vd7VarB.a().d(3).b();
        }
        VideoPlayer videoPlayer2 = (VideoPlayer) weakReference.get();
        if (videoPlayer2 == null || (wx1Var2 = videoPlayer2.F) == null) {
            return;
        }
        wx1Var2.J(vd7VarB);
    }

    private final void k(VideoPlayer videoPlayer) {
    }

    private final void l(VideoPlayer videoPlayer) {
    }

    private final void m(VideoPlayer videoPlayer) {
    }

    private final void n(VideoPlayer videoPlayer) {
    }

    private final void s(VideoPlayer videoPlayer, TimeUpdate timeUpdate) {
    }

    private final void t(VideoPlayer videoPlayer, TimeUpdate timeUpdate) {
    }

    private final void c(VideoPlayer videoPlayer, AudioMixingMode audioMixingMode, AudioMixingMode audioMixingMode2) {
    }

    private final void d(VideoPlayer videoPlayer, AudioMixingMode audioMixingMode, AudioMixingMode audioMixingMode2) {
    }

    private final void e(VideoPlayer videoPlayer, boolean z, Boolean bool) {
    }

    private final void f(VideoPlayer videoPlayer, boolean z, Boolean bool) {
    }

    private final void g(VideoPlayer videoPlayer, boolean z, Boolean bool) {
    }

    private final void h(VideoPlayer videoPlayer, boolean z, Boolean bool) {
    }

    private final void i(VideoPlayer videoPlayer, float f, Float f2) {
    }

    private final void j(VideoPlayer videoPlayer, float f, Float f2) {
    }

    private final void o(VideoPlayer videoPlayer, VideoSource videoSource, VideoSource videoSource2) {
    }

    private final void p(VideoPlayer videoPlayer, VideoSource videoSource, VideoSource videoSource2) {
    }

    private final void q(VideoPlayer videoPlayer, VideoView videoView, VideoView videoView2) {
    }

    private final void r(VideoPlayer videoPlayer, VideoView videoView, VideoView videoView2) {
    }

    private final void u(VideoPlayer videoPlayer, VideoTrack videoTrack, VideoTrack videoTrack2) {
    }

    private final void v(VideoPlayer videoPlayer, VideoTrack videoTrack, VideoTrack videoTrack2) {
    }

    private final void w(VideoPlayer videoPlayer, float f, Float f2) {
    }

    private final void x(VideoPlayer videoPlayer, float f, Float f2) {
    }
}
