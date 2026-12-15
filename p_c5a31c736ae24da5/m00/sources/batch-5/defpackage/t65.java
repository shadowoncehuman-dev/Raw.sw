package defpackage;

import expo.modules.video.records.PlaybackRateChangedEventPayload;
import expo.modules.video.records.VideoEventPayload;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class t65 extends hm5 {
    public final float e;
    public final Float f;
    public final PlaybackRateChangedEventPayload g;

    public t65(float f, Float f2) {
        this.e = f;
        this.f = f2;
        this.g = new PlaybackRateChangedEventPayload(f, f2);
    }

    public final VideoEventPayload T() {
        return this.g;
    }

    public final String V() {
        return "playbackRateChange";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t65)) {
            return false;
        }
        t65 t65Var = (t65) obj;
        return Float.compare(this.e, t65Var.e) == 0 && this.f.equals(t65Var.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + (Float.hashCode(this.e) * 31);
    }

    public final String toString() {
        return "PlaybackRateChanged(rate=" + this.e + ", oldRate=" + this.f + ")";
    }
}
