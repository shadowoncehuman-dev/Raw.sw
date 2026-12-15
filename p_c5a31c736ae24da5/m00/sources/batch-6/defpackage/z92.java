package defpackage;

import expo.modules.video.VideoView;
import expo.modules.video.enums.AudioMixingMode;
import expo.modules.video.enums.ContentFit;
import expo.modules.video.enums.PlayerStatus;
import expo.modules.video.player.VideoPlayer;
import expo.modules.video.records.PlaybackError;
import expo.modules.video.records.TimeUpdate;
import expo.modules.video.records.VideoSource;
import expo.modules.video.records.VideoTrack;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class z92 implements o55, cv7 {
    public boolean A;
    public boolean B;
    public boolean C;
    public final s58 x;
    public gf4 y;
    public final WeakReference z;

    public z92(mh mhVar, VideoPlayer videoPlayer, s58 s58Var, gf4 gf4Var) {
        s58Var.getClass();
        this.x = s58Var;
        this.y = gf4Var;
        this.z = new WeakReference(videoPlayer);
        videoPlayer.F0(this);
        qj8.q(mhVar.h, null, null, new li(videoPlayer, this, null, 13), 3);
    }

    public final void G() {
        gf4 gf4Var;
        if (!h()) {
            this.A = true;
            return;
        }
        if ((!this.B || !this.C) && (gf4Var = this.y) != null) {
            gf4Var.invoke();
        }
        this.A = false;
        this.B = true;
        this.C = true;
    }

    public final void O(int i, int i2) {
        gf4 gf4Var;
        if (h() && this.A) {
            if ((!this.B || !this.C) && (gf4Var = this.y) != null) {
                gf4Var.invoke();
            }
            this.A = false;
            this.B = true;
            this.C = true;
        }
    }

    public final boolean h() {
        wx1 wx1Var;
        VideoView videoView;
        VideoPlayer videoPlayer = (VideoPlayer) this.z.get();
        if (videoPlayer != null && (wx1Var = videoPlayer.F) != null && (videoView = (VideoView) ((WeakReference) this.x.z).get()) != null) {
            wx1Var.z1();
            int i = wx1Var.d0.a;
            wx1Var.z1();
            int i2 = wx1Var.d0.b;
            wx1Var.z1();
            int i3 = wx1Var.o0.a;
            wx1Var.z1();
            int i4 = wx1Var.o0.b;
            wx1Var.z1();
            float f = wx1Var.o0.c;
            if (i != 0 && i2 != 0) {
                float f2 = i / i2;
                float f3 = (i3 / i4) * f;
                boolean z = i3 == 0 || i4 == 0;
                boolean z2 = videoView.getPlayerView().getResizeMode() == ContentFit.FILL.toResizeMode();
                if (Math.abs(f3 - f2) < 0.05d || z2 || z) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void onStatusChanged(VideoPlayer videoPlayer, PlayerStatus playerStatus, PlayerStatus playerStatus2, PlaybackError playbackError) {
        playerStatus.getClass();
    }

    public final void onTargetViewChanged(VideoPlayer videoPlayer, VideoView videoView, VideoView videoView2) {
        this.C = false;
    }

    public final void onTrackSelectionParametersChanged(VideoPlayer videoPlayer, vd7 vd7Var) {
        vd7Var.getClass();
    }

    public final void onTracksChanged(VideoPlayer videoPlayer, zd7 zd7Var) {
        zd7Var.getClass();
    }

    public final void q(int i, y54 y54Var) {
        this.B = false;
    }

    public final void onPlayedToEnd(VideoPlayer videoPlayer) {
    }

    public final void onRenderedFirstFrame(VideoPlayer videoPlayer) {
    }

    public final void onTimeUpdate(VideoPlayer videoPlayer, TimeUpdate timeUpdate) {
    }

    public final void onAudioMixingModeChanged(VideoPlayer videoPlayer, AudioMixingMode audioMixingMode, AudioMixingMode audioMixingMode2) {
    }

    public final void onIsPlayingChanged(VideoPlayer videoPlayer, boolean z, Boolean bool) {
    }

    public final void onMutedChanged(VideoPlayer videoPlayer, boolean z, Boolean bool) {
    }

    public final void onPlaybackRateChanged(VideoPlayer videoPlayer, float f, Float f2) {
    }

    public final void onSourceChanged(VideoPlayer videoPlayer, VideoSource videoSource, VideoSource videoSource2) {
    }

    public final void onVideoTrackChanged(VideoPlayer videoPlayer, VideoTrack videoTrack, VideoTrack videoTrack2) {
    }

    public final void onVolumeChanged(VideoPlayer videoPlayer, float f, Float f2) {
    }
}
