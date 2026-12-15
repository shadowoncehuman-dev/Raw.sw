package defpackage;

import expo.modules.video.records.VideoEventPayload;
import expo.modules.video.records.VideoTrack;
import expo.modules.video.records.VideoTrackChangedEventPayload;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e75 extends hm5 {
    public final VideoTrack e;
    public final VideoTrack f;
    public final VideoTrackChangedEventPayload g;

    public e75(VideoTrack videoTrack, VideoTrack videoTrack2) {
        this.e = videoTrack;
        this.f = videoTrack2;
        this.g = new VideoTrackChangedEventPayload(videoTrack, videoTrack2);
    }

    public final VideoEventPayload T() {
        return this.g;
    }

    public final String V() {
        return "videoTrackChange";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e75)) {
            return false;
        }
        e75 e75Var = (e75) obj;
        return t73.d(this.e, e75Var.e) && t73.d(this.f, e75Var.f);
    }

    public final int hashCode() {
        VideoTrack videoTrack = this.e;
        int iHashCode = (videoTrack == null ? 0 : videoTrack.hashCode()) * 31;
        VideoTrack videoTrack2 = this.f;
        return iHashCode + (videoTrack2 != null ? videoTrack2.hashCode() : 0);
    }

    public final String toString() {
        return "VideoTrackChanged(videoTrack=" + this.e + ", oldVideoTrack=" + this.f + ")";
    }
}
