package expo.modules.audio;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ Metadata y;
    public final /* synthetic */ BaseAudioPlayer z;

    public /* synthetic */ b(BaseAudioPlayer baseAudioPlayer, Metadata metadata, int i) {
        this.x = i;
        this.z = baseAudioPlayer;
        this.y = metadata;
    }

    public final Object invoke() {
        switch (this.x) {
            case 0:
                ((AudioPlayer) this.z).e(this.y);
                break;
            default:
                ((AudioPlaylist) this.z).e(this.y);
                break;
        }
        return Unit.INSTANCE;
    }
}
