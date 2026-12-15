package androidx.media;

import defpackage.it7;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(gt7 gt7Var) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        it7 it7VarH = audioAttributesCompat.a;
        if (gt7Var.e(1)) {
            it7VarH = gt7Var.h();
        }
        audioAttributesCompat.a = (AudioAttributesImpl) it7VarH;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, gt7 gt7Var) {
        gt7Var.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.a;
        gt7Var.i(1);
        gt7Var.l(audioAttributesImpl);
    }
}
