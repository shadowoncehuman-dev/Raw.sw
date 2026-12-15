package androidx.media;

import android.media.AudioAttributes;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(gt7 gt7Var) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.a = (AudioAttributes) gt7Var.g(audioAttributesImplApi21.a, 1);
        audioAttributesImplApi21.b = gt7Var.f(audioAttributesImplApi21.b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, gt7 gt7Var) {
        gt7Var.getClass();
        gt7Var.k(audioAttributesImplApi21.a, 1);
        gt7Var.j(audioAttributesImplApi21.b, 2);
    }
}
