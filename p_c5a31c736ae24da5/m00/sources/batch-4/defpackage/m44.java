package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class m44 extends Exception {
    public final String A;
    public final String x;
    public final boolean y;
    public final l44 z;

    public m44(ue2 ue2Var, q44 q44Var, boolean z, int i) {
        this("Decoder init failed: [" + i + "], " + ue2Var, q44Var, ue2Var.n, z, null, "androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_" + (i < 0 ? "neg_" : "") + Math.abs(i));
    }

    public m44(String str, Throwable th, String str2, boolean z, l44 l44Var, String str3) {
        super(str, th);
        this.x = str2;
        this.y = z;
        this.z = l44Var;
        this.A = str3;
    }
}
