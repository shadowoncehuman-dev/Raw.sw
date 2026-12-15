package defpackage;

import expo.modules.audio.AudioPlayer;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class dp implements pj2 {
    public final /* synthetic */ long A;
    public final /* synthetic */ boolean B;
    public final /* synthetic */ bq x;
    public final /* synthetic */ b94 y;
    public final /* synthetic */ double z;

    public dp(bq bqVar, b94 b94Var, double d, long j, boolean z) {
        this.x = bqVar;
        this.y = b94Var;
        this.z = d;
        this.A = j;
        this.B = z;
    }

    public final Object invoke() {
        bq bqVar = this.x;
        AudioPlayer audioPlayer = new AudioPlayer(bqVar.h(), bqVar.getAppContext(), this.y, this.z, this.A);
        audioPlayer.R = this.B;
        String str = audioPlayer.D;
        audioPlayer.I = new t4(bqVar, str, 2, false);
        audioPlayer.H = new bp(bqVar, 0);
        audioPlayer.J = new cp(bqVar, audioPlayer, 0);
        bqVar.c.put(str, audioPlayer);
        return audioPlayer;
    }
}
