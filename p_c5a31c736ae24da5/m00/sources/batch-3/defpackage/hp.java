package defpackage;

import androidx.media3.exoplayer.ExoPlayer;
import expo.modules.audio.AudioPlaylist;
import expo.modules.audio.BaseAudioPlayer;
import expo.modules.kotlin.sharedobjects.SharedRef;
import expo.modules.notifications.service.NotificationsService;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hp implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ bq y;
    public final /* synthetic */ AudioPlaylist z;

    public /* synthetic */ hp(bq bqVar, AudioPlaylist audioPlaylist, int i) {
        this.x = i;
        this.y = bqVar;
        this.z = audioPlaylist;
    }

    public final Object invoke() {
        int i = this.x;
        bq bqVar = this.y;
        AudioPlaylist audioPlaylist = this.z;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                bq.c(bqVar, audioPlaylist);
                break;
            case NotificationsService.ERROR_CODE /* 1 */:
                bq.c(bqVar, audioPlaylist);
                break;
            case 2:
                ((BaseAudioPlayer) audioPlaylist).E = false;
                ((wx1) ((ExoPlayer) ((SharedRef) audioPlaylist).z)).S(false);
                bqVar.m();
                break;
            case 3:
                wx1 wx1Var = (wx1) ((ExoPlayer) ((SharedRef) audioPlaylist).z);
                wx1Var.S(false);
                wx1Var.n();
                audioPlaylist.Q.clear();
                audioPlaylist.N0(x14.U(new Pair[]{new Pair("trackCount", 0), new Pair("currentIndex", 0), new Pair("playing", Boolean.FALSE)}));
                ((BaseAudioPlayer) audioPlaylist).E = false;
                bqVar.m();
                break;
            default:
                audioPlaylist.P0();
                bqVar.e.remove(((BaseAudioPlayer) audioPlaylist).D);
                bqVar.m();
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ hp(AudioPlaylist audioPlaylist, bq bqVar, int i) {
        this.x = i;
        this.z = audioPlaylist;
        this.y = bqVar;
    }
}
