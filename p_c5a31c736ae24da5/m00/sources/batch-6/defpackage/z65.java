package defpackage;

import expo.modules.video.VideoView;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class z65 extends hm5 {
    public final VideoView e;
    public final VideoView f;

    public z65(VideoView videoView, VideoView videoView2) {
        this.e = videoView;
        this.f = videoView2;
    }

    public final boolean S() {
        return false;
    }

    public final String V() {
        return "targetViewChange";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z65)) {
            return false;
        }
        z65 z65Var = (z65) obj;
        return t73.d(this.e, z65Var.e) && t73.d(this.f, z65Var.f);
    }

    public final int hashCode() {
        VideoView videoView = this.e;
        int iHashCode = (videoView == null ? 0 : videoView.hashCode()) * 31;
        VideoView videoView2 = this.f;
        return iHashCode + (videoView2 != null ? videoView2.hashCode() : 0);
    }

    public final String toString() {
        return "TargetViewChanged(newTargetView=" + this.e + ", oldTargetView=" + this.f + ")";
    }
}
