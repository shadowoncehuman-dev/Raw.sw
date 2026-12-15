package defpackage;

import expo.modules.video.records.MutedChangedEventPayload;
import expo.modules.video.records.VideoEventPayload;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s65 extends hm5 {
    public final boolean e;
    public final Boolean f;
    public final MutedChangedEventPayload g;

    public s65(boolean z, Boolean bool) {
        this.e = z;
        this.f = bool;
        this.g = new MutedChangedEventPayload(z, bool);
    }

    public final VideoEventPayload T() {
        return this.g;
    }

    public final String V() {
        return "mutedChange";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s65)) {
            return false;
        }
        s65 s65Var = (s65) obj;
        return this.e == s65Var.e && t73.d(this.f, s65Var.f);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.e) * 31;
        Boolean bool = this.f;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    public final String toString() {
        return "MutedChanged(muted=" + this.e + ", oldMuted=" + this.f + ")";
    }
}
