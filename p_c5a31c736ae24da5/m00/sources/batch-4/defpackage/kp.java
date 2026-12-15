package defpackage;

import androidx.media3.exoplayer.ExoPlayer;
import expo.modules.audio.AudioPlaylist;
import expo.modules.kotlin.sharedobjects.SharedRef;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kp implements pj2 {
    public final /* synthetic */ int x;
    public final int y;
    public final Object z;

    public /* synthetic */ kp(int i, int i2, Object obj) {
        this.x = i2;
        this.z = obj;
        this.y = i;
    }

    public final Object invoke() {
        int i = this.x;
        int i2 = this.y;
        Object obj = this.z;
        switch (i) {
            case 0:
                AudioPlaylist audioPlaylist = (AudioPlaylist) obj;
                if (i2 < 0) {
                    audioPlaylist.getClass();
                } else if (i2 < audioPlaylist.R0()) {
                    ((wx1) ((ExoPlayer) ((SharedRef) audioPlaylist).z)).T(i2);
                }
                return Unit.INSTANCE;
            case 1:
                Object obj2 = ((fb0) obj).K().get(i2);
                obj2.getClass();
                return (f05) obj2;
            default:
                lh7 lh7Var = (lh7) obj;
                if (lh7Var.c == null) {
                    lh7Var.c = (fk3) lh7Var.b.invoke();
                }
                fk3 fk3Var = lh7Var.c;
                fk3Var.getClass();
                fk3 fk3Var2 = ((lk3) fk3Var.k().get(i2)).b;
                if (fk3Var2 != null) {
                    return fk3Var2;
                }
                a66.m("Type argument is missing");
                return null;
        }
    }
}
