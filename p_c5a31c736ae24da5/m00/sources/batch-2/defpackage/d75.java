package defpackage;

import expo.modules.video.records.VideoEventPayload;
import expo.modules.video.records.VideoSource;
import expo.modules.video.records.VideoSourceLoadedEventPayload;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d75 extends hm5 {
    public final VideoSource e;
    public final double f;
    public final List g;
    public final List h;
    public final List i;
    public final VideoSourceLoadedEventPayload j;

    public d75(VideoSource videoSource, double d, List list, ArrayList arrayList, ArrayList arrayList2) {
        list.getClass();
        arrayList.getClass();
        arrayList2.getClass();
        this.e = videoSource;
        this.f = d;
        this.g = list;
        this.h = arrayList;
        this.i = arrayList2;
        this.j = new VideoSourceLoadedEventPayload(videoSource, d, list, arrayList, arrayList2);
    }

    public final VideoEventPayload T() {
        return this.j;
    }

    public final String V() {
        return "sourceLoad";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d75)) {
            return false;
        }
        d75 d75Var = (d75) obj;
        return t73.d(this.e, d75Var.e) && Double.compare(this.f, d75Var.f) == 0 && t73.d(this.g, d75Var.g) && t73.d(this.h, d75Var.h) && t73.d(this.i, d75Var.i);
    }

    public final int hashCode() {
        VideoSource videoSource = this.e;
        return this.i.hashCode() + d37.g(d37.g((Double.hashCode(this.f) + ((videoSource == null ? 0 : videoSource.hashCode()) * 31)) * 31, 31, this.g), 31, this.h);
    }

    public final String toString() {
        return "VideoSourceLoaded(videoSource=" + this.e + ", duration=" + this.f + ", availableVideoTracks=" + this.g + ", availableSubtitleTracks=" + this.h + ", availableAudioTracks=" + this.i + ")";
    }
}
