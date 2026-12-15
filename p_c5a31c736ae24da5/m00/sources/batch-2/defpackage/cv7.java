package defpackage;

import expo.modules.video.VideoView;
import expo.modules.video.enums.AudioMixingMode;
import expo.modules.video.enums.PlayerStatus;
import expo.modules.video.player.VideoPlayer;
import expo.modules.video.records.PlaybackError;
import expo.modules.video.records.TimeUpdate;
import expo.modules.video.records.VideoSource;
import expo.modules.video.records.VideoTrack;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface cv7 {
    void onAudioMixingModeChanged(VideoPlayer videoPlayer, AudioMixingMode audioMixingMode, AudioMixingMode audioMixingMode2);

    void onIsPlayingChanged(VideoPlayer videoPlayer, boolean z, Boolean bool);

    void onMutedChanged(VideoPlayer videoPlayer, boolean z, Boolean bool);

    void onPlaybackRateChanged(VideoPlayer videoPlayer, float f, Float f2);

    void onPlayedToEnd(VideoPlayer videoPlayer);

    void onRenderedFirstFrame(VideoPlayer videoPlayer);

    void onSourceChanged(VideoPlayer videoPlayer, VideoSource videoSource, VideoSource videoSource2);

    void onStatusChanged(VideoPlayer videoPlayer, PlayerStatus playerStatus, PlayerStatus playerStatus2, PlaybackError playbackError);

    void onTargetViewChanged(VideoPlayer videoPlayer, VideoView videoView, VideoView videoView2);

    void onTimeUpdate(VideoPlayer videoPlayer, TimeUpdate timeUpdate);

    void onTrackSelectionParametersChanged(VideoPlayer videoPlayer, vd7 vd7Var);

    void onTracksChanged(VideoPlayer videoPlayer, zd7 zd7Var);

    default void onVideoSourceLoaded(VideoPlayer videoPlayer, VideoSource videoSource, Double d, List list, List list2, List list3) {
        videoPlayer.getClass();
        list.getClass();
        list2.getClass();
        list3.getClass();
    }

    void onVideoTrackChanged(VideoPlayer videoPlayer, VideoTrack videoTrack, VideoTrack videoTrack2);

    void onVolumeChanged(VideoPlayer videoPlayer, float f, Float f2);
}
