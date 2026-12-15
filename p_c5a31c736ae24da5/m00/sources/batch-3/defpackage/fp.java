package defpackage;

import android.media.audiofx.Visualizer;
import android.os.Looper;
import android.util.Log;
import androidx.media3.exoplayer.ExoPlayer;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.audio.AudioPlayer;
import expo.modules.kotlin.sharedobjects.SharedRef;
import expo.modules.notifications.service.NotificationsService;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fp implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ AudioPlayer y;
    public final /* synthetic */ boolean z;

    public /* synthetic */ fp(AudioPlayer audioPlayer, boolean z, int i) {
        this.x = i;
        this.y = audioPlayer;
        this.z = z;
    }

    public final Object invoke() {
        Object obj;
        ReactApplicationContext reactApplicationContextF;
        int i = this.x;
        boolean z = this.z;
        AudioPlayer audioPlayer = this.y;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                mh mhVarU0 = audioPlayer.u0();
                if (mhVarU0 == null || (reactApplicationContextF = mhVarU0.b.f()) == null || lq7.n(reactApplicationContextF, "android.permission.RECORD_AUDIO") == 0) {
                    audioPlayer.V = z;
                    Visualizer visualizer = audioPlayer.W;
                    if (!z) {
                        if (visualizer != null) {
                            visualizer.release();
                        }
                        audioPlayer.W = null;
                    } else if (visualizer == null) {
                        wx1 wx1Var = (wx1) ((ExoPlayer) ((SharedRef) audioPlayer).z);
                        wx1Var.z1();
                        k8 k8Var = wx1Var.D;
                        k8Var.getClass();
                        Looper looperMyLooper = Looper.myLooper();
                        if (looperMyLooper == ((p57) k8Var.c).a.getLooper()) {
                            obj = k8Var.e;
                        } else {
                            t78.s(looperMyLooper == ((p57) k8Var.b).a.getLooper());
                            obj = k8Var.f;
                        }
                        Visualizer visualizer2 = new Visualizer(((Integer) obj).intValue());
                        visualizer2.setCaptureSize(Visualizer.getCaptureSizeRange()[1]);
                        visualizer2.setDataCaptureListener(new pq(audioPlayer), Visualizer.getMaxCaptureRate() / 2, true, false);
                        visualizer2.setEnabled(true);
                        audioPlayer.W = visualizer2;
                    }
                } else {
                    Log.d(AudioPlayer.X, "'android.permission.RECORD_AUDIO' is required to use audio sampling. Please request this permission and try again.");
                }
                break;
            default:
                ((wx1) ((ExoPlayer) ((SharedRef) audioPlayer).z)).n0(z ? 1 : 0);
                break;
        }
        return Unit.INSTANCE;
    }
}
