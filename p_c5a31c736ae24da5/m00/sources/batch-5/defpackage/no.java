package defpackage;

import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import expo.modules.video.VideoView;
import expo.modules.video.enums.AudioMixingMode;
import expo.modules.video.enums.PlayerStatus;
import expo.modules.video.player.VideoPlayer;
import expo.modules.video.records.PlaybackError;
import expo.modules.video.records.TimeUpdate;
import expo.modules.video.records.VideoSource;
import expo.modules.video.records.VideoTrack;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class no implements AudioManager.OnAudioFocusChangeListener, cv7 {
    public AudioFocusRequest A;
    public final mh x;
    public final z47 y = new z47(new jd(4, this));
    public final ArrayList z = new ArrayList();
    public AudioMixingMode B = AudioMixingMode.MIX_WITH_OTHERS;

    public no(mh mhVar) {
        this.x = mhVar;
    }

    public static final void b(no noVar, WeakReference weakReference) {
        VideoPlayer videoPlayer = (VideoPlayer) weakReference.get();
        if (videoPlayer == null || videoPlayer.K0()) {
            return;
        }
        qj8.q(noVar.x.h, null, null, new lo(videoPlayer, null, 1), 3);
    }

    public final void a() {
        AudioFocusRequest audioFocusRequest = this.A;
        if (audioFocusRequest != null) {
            int i = Build.VERSION.SDK_INT;
            z47 z47Var = this.y;
            if (i >= 26) {
                jm.C((AudioManager) z47Var.getValue(), audioFocusRequest);
            } else {
                ((AudioManager) z47Var.getValue()).abandonAudioFocus(this);
            }
        }
        this.A = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7 */
    public final AudioMixingMode c() {
        List listB1 = gl0.b1(this.z);
        ArrayList arrayList = new ArrayList();
        Iterator it = listB1.iterator();
        while (true) {
            AudioMixingMode audioMixingMode = null;
            if (!it.hasNext()) {
                break;
            }
            VideoPlayer videoPlayer = (VideoPlayer) ((WeakReference) it.next()).get();
            if (videoPlayer != null) {
                if (!videoPlayer.L0()) {
                    videoPlayer = null;
                }
                if (videoPlayer != null) {
                    audioMixingMode = videoPlayer.Z;
                }
            }
            if (audioMixingMode != null) {
                arrayList.add(audioMixingMode);
            }
        }
        if (arrayList.isEmpty()) {
            return AudioMixingMode.MIX_WITH_OTHERS;
        }
        Iterator it2 = arrayList.iterator();
        if (!it2.hasNext()) {
            c82.r("Empty collection can't be reduced.");
            return null;
        }
        Object next = it2.next();
        while (it2.hasNext()) {
            AudioMixingMode audioMixingMode2 = (AudioMixingMode) it2.next();
            next = (AudioMixingMode) next;
            if (audioMixingMode2.getPriority() <= next.getPriority()) {
                audioMixingMode2 = null;
            }
            if (audioMixingMode2 != null) {
                next = audioMixingMode2;
            }
        }
        return (AudioMixingMode) next;
    }

    public final boolean d() {
        VideoPlayer videoPlayer;
        List<WeakReference> listB1 = gl0.b1(this.z);
        if (listB1.isEmpty()) {
            return false;
        }
        for (WeakReference weakReference : listB1) {
            if (weakReference != null && (videoPlayer = (VideoPlayer) weakReference.get()) != null && ((!videoPlayer.K0() && videoPlayer.L0() && videoPlayer.M0() > 0.0f) || videoPlayer.Z == AudioMixingMode.DO_NOT_MIX)) {
                return true;
            }
        }
        return false;
    }

    public final void e() {
        AudioMixingMode audioMixingModeC = c();
        if (audioMixingModeC == AudioMixingMode.MIX_WITH_OTHERS || !d()) {
            a();
            this.B = audioMixingModeC;
            return;
        }
        int i = ko.a[audioMixingModeC.ordinal()] != 1 ? 1 : 3;
        int i2 = Build.VERSION.SDK_INT;
        z47 z47Var = this.y;
        if (i2 >= 26) {
            AudioFocusRequest audioFocusRequest = this.A;
            if (audioFocusRequest != null && jm.a(audioFocusRequest) == i) {
                return;
            }
            AudioFocusRequest.Builder builderG = jm.g(i);
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setUsage(1);
            builder.setContentType(3);
            jm.w(builderG, this);
            AudioFocusRequest audioFocusRequestK = jm.k(jm.h(builderG, builder.build()));
            this.A = audioFocusRequestK;
            jm.y((AudioManager) z47Var.getValue(), audioFocusRequestK);
        } else {
            ((AudioManager) z47Var.getValue()).requestAudioFocus(this, 3, i);
        }
        this.B = audioMixingModeC;
    }

    public final void f() {
        if (d() || c() != this.B) {
            e();
        } else {
            a();
        }
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        nt0 nt0Var = this.x.h;
        if (i == -3) {
            qj8.q(nt0Var, null, null, new li(this, c(), null, 1), 3);
            return;
        }
        if (i == -2) {
            if (c() == AudioMixingMode.MIX_WITH_OTHERS) {
                return;
            }
            qj8.q(nt0Var, null, null, new mo(this, null, 1), 3);
        } else if (i == -1) {
            qj8.q(nt0Var, null, null, new mo(this, null, 0), 3);
        } else {
            if (i != 1) {
                return;
            }
            qj8.q(nt0Var, null, null, new mo(this, null, 2), 3);
        }
    }

    public final void onAudioMixingModeChanged(VideoPlayer videoPlayer, AudioMixingMode audioMixingMode, AudioMixingMode audioMixingMode2) {
        e();
    }

    public final void onIsPlayingChanged(VideoPlayer videoPlayer, boolean z, Boolean bool) {
        if (!z && !d()) {
            a();
        } else if (z && d()) {
            e();
        }
    }

    public final void onMutedChanged(VideoPlayer videoPlayer, boolean z, Boolean bool) {
        f();
    }

    public final void onStatusChanged(VideoPlayer videoPlayer, PlayerStatus playerStatus, PlayerStatus playerStatus2, PlaybackError playbackError) {
        playerStatus.getClass();
    }

    public final void onTrackSelectionParametersChanged(VideoPlayer videoPlayer, vd7 vd7Var) {
        vd7Var.getClass();
    }

    public final void onTracksChanged(VideoPlayer videoPlayer, zd7 zd7Var) {
        zd7Var.getClass();
    }

    public final void onVolumeChanged(VideoPlayer videoPlayer, float f, Float f2) {
        f();
    }

    public final void onPlayedToEnd(VideoPlayer videoPlayer) {
    }

    public final void onRenderedFirstFrame(VideoPlayer videoPlayer) {
    }

    public final void onTimeUpdate(VideoPlayer videoPlayer, TimeUpdate timeUpdate) {
    }

    public final void onPlaybackRateChanged(VideoPlayer videoPlayer, float f, Float f2) {
    }

    public final void onSourceChanged(VideoPlayer videoPlayer, VideoSource videoSource, VideoSource videoSource2) {
    }

    public final void onTargetViewChanged(VideoPlayer videoPlayer, VideoView videoView, VideoView videoView2) {
    }

    public final void onVideoTrackChanged(VideoPlayer videoPlayer, VideoTrack videoTrack, VideoTrack videoTrack2) {
    }
}
