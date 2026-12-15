package expo.modules.audio;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a implements pj2 {
    public final /* synthetic */ AudioLockScreenOptions A;
    public final /* synthetic */ BaseAudioPlayer B;
    public final /* synthetic */ int x;
    public final /* synthetic */ boolean y;
    public final /* synthetic */ Metadata z;

    public /* synthetic */ a(BaseAudioPlayer baseAudioPlayer, boolean z, Metadata metadata, AudioLockScreenOptions audioLockScreenOptions, int i) {
        this.x = i;
        this.B = baseAudioPlayer;
        this.y = z;
        this.z = metadata;
        this.A = audioLockScreenOptions;
    }

    public final Object invoke() {
        switch (this.x) {
            case 0:
                ((AudioPlayer) this.B).w(this.y, this.z, this.A);
                break;
            default:
                ((AudioPlaylist) this.B).w(this.y, this.z, this.A);
                break;
        }
        return Unit.INSTANCE;
    }
}
