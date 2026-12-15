package defpackage;

import expo.modules.video.records.TimeUpdate;
import expo.modules.video.records.VideoEventPayload;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a75 extends hm5 {
    public final TimeUpdate e;
    public final TimeUpdate f;

    public a75(TimeUpdate timeUpdate) {
        this.e = timeUpdate;
        this.f = timeUpdate;
    }

    @Override // defpackage.hm5
    public final VideoEventPayload T() {
        return this.f;
    }

    @Override // defpackage.hm5
    public final String V() {
        return "timeUpdate";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a75) && this.e == ((a75) obj).e;
    }

    public final int hashCode() {
        return this.e.hashCode();
    }

    public final String toString() {
        return "TimeUpdated(timeUpdate=" + this.e + ")";
    }
}
