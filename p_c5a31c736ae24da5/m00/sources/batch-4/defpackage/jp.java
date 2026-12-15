package defpackage;

import androidx.media3.exoplayer.ExoPlayer;
import expo.modules.audio.AudioPlaylist;
import expo.modules.audio.LoopMode;
import expo.modules.kotlin.sharedobjects.SharedRef;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jp implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ AudioPlaylist y;

    public /* synthetic */ jp(AudioPlaylist audioPlaylist, int i) {
        this.x = i;
        this.y = audioPlaylist;
    }

    public final Object invoke() {
        int i = this.x;
        AudioPlaylist audioPlaylist = this.y;
        switch (i) {
            case 0:
                return Boolean.valueOf(((wx1) ((ExoPlayer) ((SharedRef) audioPlaylist).z)).b0() == 2);
            case 1:
                return Double.valueOf(audioPlaylist.E0());
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                return Double.valueOf(audioPlaylist.F0());
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                wx1 wx1Var = (wx1) ((ExoPlayer) ((SharedRef) audioPlaylist).z);
                wx1Var.z1();
                return Float.valueOf(wx1Var.f0);
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                return Float.valueOf(((wx1) ((ExoPlayer) ((SharedRef) audioPlaylist).z)).e().a);
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                return audioPlaylist.q();
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                wx1 wx1Var2 = (wx1) ((ExoPlayer) ((SharedRef) audioPlaylist).z);
                if (wx1Var2.e1()) {
                    wx1Var2.a0();
                } else if (audioPlaylist.Q0() == LoopMode.ALL && audioPlaylist.R0() > 0) {
                    wx1Var2.T(0);
                }
                return Unit.INSTANCE;
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                wx1 wx1Var3 = (wx1) ((ExoPlayer) ((SharedRef) audioPlaylist).z);
                if (wx1Var3.f1()) {
                    wx1Var3.p1();
                } else if (audioPlaylist.Q0() == LoopMode.ALL && audioPlaylist.R0() > 0) {
                    wx1Var3.T(audioPlaylist.R0() - 1);
                }
                return Unit.INSTANCE;
            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                return Integer.valueOf(((wx1) ((ExoPlayer) ((SharedRef) audioPlaylist).z)).l0());
            case 9:
                audioPlaylist.P0();
                return Unit.INSTANCE;
            case 10:
                return Integer.valueOf(audioPlaylist.R0());
            case 11:
                return Boolean.valueOf(((wx1) ((ExoPlayer) ((SharedRef) audioPlaylist).z)).f0());
            default:
                return Boolean.valueOf(((wx1) ((ExoPlayer) ((SharedRef) audioPlaylist).z)).b0() == 3);
        }
    }
}
