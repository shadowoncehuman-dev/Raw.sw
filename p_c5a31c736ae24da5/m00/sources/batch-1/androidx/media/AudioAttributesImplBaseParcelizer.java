package androidx.media;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(gt7 gt7Var) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.a = 0;
        audioAttributesImplBase.b = 0;
        audioAttributesImplBase.c = 0;
        audioAttributesImplBase.d = -1;
        audioAttributesImplBase.a = gt7Var.f(0, 1);
        audioAttributesImplBase.b = gt7Var.f(audioAttributesImplBase.b, 2);
        audioAttributesImplBase.c = gt7Var.f(audioAttributesImplBase.c, 3);
        audioAttributesImplBase.d = gt7Var.f(audioAttributesImplBase.d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, gt7 gt7Var) {
        gt7Var.getClass();
        gt7Var.j(audioAttributesImplBase.a, 1);
        gt7Var.j(audioAttributesImplBase.b, 2);
        gt7Var.j(audioAttributesImplBase.c, 3);
        gt7Var.j(audioAttributesImplBase.d, 4);
    }
}
