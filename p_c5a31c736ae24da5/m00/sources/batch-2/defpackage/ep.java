package defpackage;

import androidx.media3.exoplayer.ExoPlayer;
import expo.modules.audio.AudioPlayer;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ep implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ AudioPlayer y;

    public /* synthetic */ ep(AudioPlayer audioPlayer, int i) {
        this.x = i;
        this.y = audioPlayer;
    }

    public final Object invoke() {
        int i = this.x;
        AudioPlayer audioPlayer = this.y;
        switch (i) {
            case 0:
                return Boolean.valueOf(!((wx1) ((ExoPlayer) audioPlayer.z)).f0());
            case 1:
                return Double.valueOf(audioPlayer.E0());
            case 2:
                return Double.valueOf(audioPlayer.F0());
            case 3:
                return Float.valueOf(((wx1) ((ExoPlayer) audioPlayer.z)).e().a);
            case 4:
                wx1 wx1Var = (wx1) ((ExoPlayer) audioPlayer.z);
                wx1Var.z1();
                return Float.valueOf(wx1Var.f0);
            case 5:
                if (audioPlayer.i()) {
                    audioPlayer.K(false);
                    audioPlayer.J().getClass();
                }
                return Unit.INSTANCE;
            case 6:
                return Boolean.valueOf(((wx1) ((ExoPlayer) audioPlayer.z)).b0() == 2);
            case 7:
                return audioPlayer.q();
            case 8:
                wx1 wx1Var2 = (wx1) ((ExoPlayer) audioPlayer.z);
                wx1Var2.z1();
                return Boolean.valueOf(wx1Var2.I == 1);
            case 9:
                return Boolean.valueOf(((wx1) ((ExoPlayer) audioPlayer.z)).b0() == 3);
            default:
                return Boolean.valueOf(((wx1) ((ExoPlayer) audioPlayer.z)).f0());
        }
    }
}
