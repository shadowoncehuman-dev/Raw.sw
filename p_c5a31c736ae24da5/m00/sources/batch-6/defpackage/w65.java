package defpackage;

import expo.modules.video.records.SourceChangedEventPayload;
import expo.modules.video.records.VideoEventPayload;
import expo.modules.video.records.VideoSource;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class w65 extends hm5 {
    public final VideoSource e;
    public final VideoSource f;
    public final SourceChangedEventPayload g;

    public w65(VideoSource videoSource, VideoSource videoSource2) {
        this.e = videoSource;
        this.f = videoSource2;
        this.g = new SourceChangedEventPayload(videoSource, videoSource2);
    }

    public final VideoEventPayload T() {
        return this.g;
    }

    public final String V() {
        return "sourceChange";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w65)) {
            return false;
        }
        w65 w65Var = (w65) obj;
        return t73.d(this.e, w65Var.e) && t73.d(this.f, w65Var.f);
    }

    public final int hashCode() {
        VideoSource videoSource = this.e;
        int iHashCode = (videoSource == null ? 0 : videoSource.hashCode()) * 31;
        VideoSource videoSource2 = this.f;
        return iHashCode + (videoSource2 != null ? videoSource2.hashCode() : 0);
    }

    public final String toString() {
        return "SourceChanged(source=" + this.e + ", oldSource=" + this.f + ")";
    }
}
