package defpackage;

import expo.modules.video.records.SubtitleTrack;
import expo.modules.video.records.SubtitleTrackChangedEventPayload;
import expo.modules.video.records.VideoEventPayload;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y65 extends hm5 {
    public final SubtitleTrack e;
    public final SubtitleTrack f;
    public final SubtitleTrackChangedEventPayload g;

    public y65(SubtitleTrack subtitleTrack, SubtitleTrack subtitleTrack2) {
        this.e = subtitleTrack;
        this.f = subtitleTrack2;
        this.g = new SubtitleTrackChangedEventPayload(subtitleTrack, subtitleTrack2);
    }

    public final VideoEventPayload T() {
        return this.g;
    }

    public final String V() {
        return "subtitleTrackChange";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y65)) {
            return false;
        }
        y65 y65Var = (y65) obj;
        return t73.d(this.e, y65Var.e) && t73.d(this.f, y65Var.f);
    }

    public final int hashCode() {
        SubtitleTrack subtitleTrack = this.e;
        int iHashCode = (subtitleTrack == null ? 0 : subtitleTrack.hashCode()) * 31;
        SubtitleTrack subtitleTrack2 = this.f;
        return iHashCode + (subtitleTrack2 != null ? subtitleTrack2.hashCode() : 0);
    }

    public final String toString() {
        return "SubtitleTrackChanged(subtitleTrack=" + this.e + ", oldSubtitleTrack=" + this.f + ")";
    }
}
