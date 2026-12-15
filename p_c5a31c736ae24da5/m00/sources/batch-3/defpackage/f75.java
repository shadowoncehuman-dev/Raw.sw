package defpackage;

import expo.modules.video.records.VideoEventPayload;
import expo.modules.video.records.VolumeChangedEventPayload;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f75 extends hm5 {
    public final float e;
    public final Float f;
    public final VolumeChangedEventPayload g;

    public f75(float f, Float f2) {
        this.e = f;
        this.f = f2;
        this.g = new VolumeChangedEventPayload(f, f2);
    }

    public final VideoEventPayload T() {
        return this.g;
    }

    public final String V() {
        return "volumeChange";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f75)) {
            return false;
        }
        f75 f75Var = (f75) obj;
        return Float.compare(this.e, f75Var.e) == 0 && t73.d(this.f, f75Var.f);
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.e) * 31;
        Float f = this.f;
        return iHashCode + (f == null ? 0 : f.hashCode());
    }

    public final String toString() {
        return "VolumeChanged(volume=" + this.e + ", oldVolume=" + this.f + ")";
    }
}
