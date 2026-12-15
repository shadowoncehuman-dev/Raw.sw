package defpackage;

import expo.modules.video.records.AvailableSubtitleTracksChangedEventPayload;
import expo.modules.video.records.VideoEventPayload;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class q65 extends hm5 {
    public final List e;
    public final ArrayList f;
    public final AvailableSubtitleTracksChangedEventPayload g;

    public q65(ArrayList arrayList, ArrayList arrayList2) {
        arrayList.getClass();
        this.e = arrayList;
        this.f = arrayList2;
        this.g = new AvailableSubtitleTracksChangedEventPayload(arrayList, arrayList2);
    }

    public final VideoEventPayload T() {
        return this.g;
    }

    public final String V() {
        return "availableSubtitleTracksChange";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q65)) {
            return false;
        }
        q65 q65Var = (q65) obj;
        return t73.d(this.e, q65Var.e) && this.f.equals(q65Var.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + (this.e.hashCode() * 31);
    }

    public final String toString() {
        return "AvailableSubtitleTracksChanged(availableSubtitleTracks=" + this.e + ", oldAvailableSubtitleTracks=" + this.f + ")";
    }
}
