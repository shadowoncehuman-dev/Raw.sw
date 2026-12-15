package defpackage;

import expo.modules.video.records.IsPlayingEventPayload;
import expo.modules.video.records.VideoEventPayload;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r65 extends hm5 {
    public final boolean e;
    public final Boolean f;
    public final IsPlayingEventPayload g;

    public r65(boolean z, Boolean bool) {
        this.e = z;
        this.f = bool;
        this.g = new IsPlayingEventPayload(z, bool);
    }

    public final VideoEventPayload T() {
        return this.g;
    }

    public final String V() {
        return "playingChange";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r65)) {
            return false;
        }
        r65 r65Var = (r65) obj;
        return this.e == r65Var.e && t73.d(this.f, r65Var.f);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.e) * 31;
        Boolean bool = this.f;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    public final String toString() {
        return "IsPlayingChanged(isPlaying=" + this.e + ", oldIsPlaying=" + this.f + ")";
    }
}
