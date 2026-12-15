package defpackage;

import expo.modules.video.enums.PlayerStatus;
import expo.modules.video.records.PlaybackError;
import expo.modules.video.records.StatusChangedEventPayload;
import expo.modules.video.records.VideoEventPayload;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x65 extends hm5 {
    public final PlayerStatus e;
    public final PlayerStatus f;
    public final PlaybackError g;
    public final StatusChangedEventPayload h;

    public x65(PlayerStatus playerStatus, PlayerStatus playerStatus2, PlaybackError playbackError) {
        playerStatus.getClass();
        this.e = playerStatus;
        this.f = playerStatus2;
        this.g = playbackError;
        this.h = new StatusChangedEventPayload(playerStatus, playerStatus2, playbackError);
    }

    public final VideoEventPayload T() {
        return this.h;
    }

    public final String V() {
        return "statusChange";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x65)) {
            return false;
        }
        x65 x65Var = (x65) obj;
        return this.e == x65Var.e && this.f == x65Var.f && t73.d(this.g, x65Var.g);
    }

    public final int hashCode() {
        int iHashCode = this.e.hashCode() * 31;
        PlayerStatus playerStatus = this.f;
        int iHashCode2 = (iHashCode + (playerStatus == null ? 0 : playerStatus.hashCode())) * 31;
        PlaybackError playbackError = this.g;
        return iHashCode2 + (playbackError != null ? playbackError.hashCode() : 0);
    }

    public final String toString() {
        return "StatusChanged(status=" + this.e + ", oldStatus=" + this.f + ", error=" + this.g + ")";
    }
}
