package androidx.media;

import android.media.AudioAttributes;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(gt7 gt7Var) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.a = (AudioAttributes) gt7Var.g(audioAttributesImplApi26.a, 1);
        audioAttributesImplApi26.b = gt7Var.f(audioAttributesImplApi26.b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, gt7 gt7Var) {
        gt7Var.getClass();
        gt7Var.k(audioAttributesImplApi26.a, 1);
        gt7Var.j(audioAttributesImplApi26.b, 2);
    }
}
