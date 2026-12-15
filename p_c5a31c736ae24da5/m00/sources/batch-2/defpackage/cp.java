package defpackage;

import androidx.media3.exoplayer.ExoPlayer;
import expo.modules.audio.AudioPlayer;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class cp implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ bq y;
    public final /* synthetic */ AudioPlayer z;

    public cp(AudioPlayer audioPlayer, bq bqVar) {
        this.x = 2;
        this.z = audioPlayer;
        this.y = bqVar;
    }

    public final Object invoke() {
        int i = this.x;
        AudioPlayer audioPlayer = this.z;
        bq bqVar = this.y;
        switch (i) {
            case 0:
                bq.c(bqVar, audioPlayer);
                break;
            case 1:
                bq.c(bqVar, audioPlayer);
                break;
            case 2:
                audioPlayer.E = false;
                ((wx1) ((ExoPlayer) audioPlayer.z)).S(false);
                bqVar.m();
                break;
            default:
                String str = audioPlayer.D;
                bqVar.c.remove(str);
                bqVar.q.remove(str);
                bqVar.m();
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ cp(bq bqVar, AudioPlayer audioPlayer, int i) {
        this.x = i;
        this.y = bqVar;
        this.z = audioPlayer;
    }
}
