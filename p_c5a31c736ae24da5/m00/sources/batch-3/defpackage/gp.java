package defpackage;

import androidx.media3.exoplayer.ExoPlayer;
import expo.modules.audio.AudioPlayer;
import expo.modules.audio.AudioPlaylist;
import expo.modules.kotlin.sharedobjects.SharedObject;
import expo.modules.kotlin.sharedobjects.SharedRef;
import expo.modules.notifications.service.NotificationsService;
import expo.modules.video.player.VideoPlayer;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gp extends i47 implements Function2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ float y;
    public final /* synthetic */ SharedObject z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gp(SharedObject sharedObject, float f, rt0 rt0Var, int i) {
        super(2, rt0Var);
        this.x = i;
        this.z = sharedObject;
        this.y = f;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        int i = this.x;
        float f = this.y;
        SharedObject sharedObject = this.z;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                return new gp((AudioPlayer) sharedObject, f, rt0Var, 0);
            case NotificationsService.ERROR_CODE /* 1 */:
                return new gp((AudioPlaylist) sharedObject, f, rt0Var, 1);
            default:
                return new gp((VideoPlayer) sharedObject, f, rt0Var, 2);
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        nv0 nv0Var = (nv0) obj;
        rt0 rt0Var = (rt0) obj2;
        switch (this.x) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                break;
            case NotificationsService.ERROR_CODE /* 1 */:
                break;
        }
        return ((gp) create(nv0Var, rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.x;
        float f = this.y;
        SharedObject sharedObject = this.z;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                tn2.C(obj);
                AudioPlayer audioPlayer = (AudioPlayer) sharedObject;
                audioPlayer.getClass();
                float fG = j93.g(f, 0.1f, 2.0f);
                ((wx1) ((ExoPlayer) ((SharedRef) audioPlayer).z)).a(new b55(fG, audioPlayer.Q ? 1.0f : fG));
                break;
            case NotificationsService.ERROR_CODE /* 1 */:
                tn2.C(obj);
                AudioPlaylist audioPlaylist = (AudioPlaylist) sharedObject;
                audioPlaylist.getClass();
                float fG2 = j93.g(f, 0.1f, 2.0f);
                audioPlaylist.R = fG2;
                ((wx1) ((ExoPlayer) ((SharedRef) audioPlaylist).z)).c(fG2);
                break;
            default:
                tn2.C(obj);
                VideoPlayer videoPlayer = (VideoPlayer) sharedObject;
                wx1 wx1Var = videoPlayer.F;
                if (videoPlayer.K0()) {
                    f = 0.0f;
                }
                wx1Var.P(f);
                break;
        }
        return Unit.INSTANCE;
    }
}
