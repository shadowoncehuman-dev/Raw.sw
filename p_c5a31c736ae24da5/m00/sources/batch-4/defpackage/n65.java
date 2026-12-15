package defpackage;

import expo.modules.video.enums.AudioMixingMode;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class n65 extends hm5 {
    public final AudioMixingMode e;
    public final AudioMixingMode f;

    public n65(AudioMixingMode audioMixingMode, AudioMixingMode audioMixingMode2) {
        this.e = audioMixingMode;
        this.f = audioMixingMode2;
    }

    public final boolean S() {
        return false;
    }

    public final String V() {
        return "audioMixingModeChange";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n65)) {
            return false;
        }
        n65 n65Var = (n65) obj;
        return this.e == n65Var.e && this.f == n65Var.f;
    }

    public final int hashCode() {
        int iHashCode = this.e.hashCode() * 31;
        AudioMixingMode audioMixingMode = this.f;
        return iHashCode + (audioMixingMode == null ? 0 : audioMixingMode.hashCode());
    }

    public final String toString() {
        return "AudioMixingModeChanged(audioMixingMode=" + this.e + ", oldAudioMixingMode=" + this.f + ")";
    }
}
