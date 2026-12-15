package defpackage;

import androidx.media3.exoplayer.ExoPlayer;
import com.facebook.imageutils.JfifUtil;
import expo.modules.audio.AudioPlayer;
import expo.modules.audio.AudioPlaylist;
import expo.modules.audio.AudioRecorder;
import expo.modules.audio.BaseAudioPlayer;
import expo.modules.kotlin.sharedobjects.SharedRef;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ap extends i47 implements Function2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ bq y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ap(int i, bq bqVar, rt0 rt0Var) {
        super(2, rt0Var);
        this.x = i;
        this.y = bqVar;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        int i = this.x;
        bq bqVar = this.y;
        switch (i) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                return new ap(0, bqVar, rt0Var);
            default:
                return new ap(1, bqVar, rt0Var);
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        nv0 nv0Var = (nv0) obj;
        rt0 rt0Var = (rt0) obj2;
        switch (this.x) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                break;
        }
        return ((ap) create(nv0Var, rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.x;
        bq bqVar = this.y;
        switch (i) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                tn2.C(obj);
                bqVar.q.clear();
                bqVar.l();
                Collection collectionValues = bqVar.c.values();
                collectionValues.getClass();
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    ((wx1) ((ExoPlayer) ((SharedRef) ((AudioPlayer) it.next())).z)).stop();
                }
                Collection collectionValues2 = bqVar.e.values();
                collectionValues2.getClass();
                Iterator it2 = collectionValues2.iterator();
                while (it2.hasNext()) {
                    ((wx1) ((ExoPlayer) ((SharedRef) ((AudioPlaylist) it2.next())).z)).stop();
                }
                Collection collectionValues3 = bqVar.d.values();
                collectionValues3.getClass();
                Iterator it3 = collectionValues3.iterator();
                while (it3.hasNext()) {
                    ((AudioRecorder) it3.next()).L0();
                }
                rq.a.clear();
                break;
            default:
                tn2.C(obj);
                on1 on1Var = new on1(bqVar.g());
                while (on1Var.hasNext()) {
                    BaseAudioPlayer baseAudioPlayer = (BaseAudioPlayer) ((r45) on1Var.next());
                    if (baseAudioPlayer.G0()) {
                        baseAudioPlayer.L0();
                    }
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
