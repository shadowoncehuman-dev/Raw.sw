package defpackage;

import expo.modules.video.records.AudioTrack;
import expo.modules.video.records.AudioTrackChangedEventPayload;
import expo.modules.video.records.VideoEventPayload;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o65 extends hm5 {
    public final AudioTrack e;
    public final AudioTrack f;
    public final AudioTrackChangedEventPayload g;

    public o65(AudioTrack audioTrack, AudioTrack audioTrack2) {
        this.e = audioTrack;
        this.f = audioTrack2;
        this.g = new AudioTrackChangedEventPayload(audioTrack, audioTrack2);
    }

    public final VideoEventPayload T() {
        return this.g;
    }

    public final String V() {
        return "audioTrackChange";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o65)) {
            return false;
        }
        o65 o65Var = (o65) obj;
        return t73.d(this.e, o65Var.e) && t73.d(this.f, o65Var.f);
    }

    public final int hashCode() {
        AudioTrack audioTrack = this.e;
        int iHashCode = (audioTrack == null ? 0 : audioTrack.hashCode()) * 31;
        AudioTrack audioTrack2 = this.f;
        return iHashCode + (audioTrack2 != null ? audioTrack2.hashCode() : 0);
    }

    public final String toString() {
        return "AudioTrackChanged(audioTrack=" + this.e + ", oldAudioTrack=" + this.f + ")";
    }
}
