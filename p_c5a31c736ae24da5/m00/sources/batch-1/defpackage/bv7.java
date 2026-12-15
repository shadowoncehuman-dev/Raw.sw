package defpackage;

import com.facebook.imageutils.JfifUtil;
import expo.modules.video.player.VideoPlayer;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bv7 extends i47 implements Function2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ cj2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bv7(cj2 cj2Var, rt0 rt0Var, int i) {
        super(2, rt0Var);
        this.x = i;
        this.y = cj2Var;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        int i = this.x;
        cj2 cj2Var = this.y;
        switch (i) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                return new bv7(cj2Var, rt0Var, 0);
            default:
                return new bv7(cj2Var, rt0Var, 1);
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        nv0 nv0Var = (nv0) obj;
        rt0 rt0Var = (rt0) obj2;
        switch (this.x) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                break;
        }
        return ((bv7) create(nv0Var, rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.x;
        cj2 cj2Var = this.y;
        switch (i) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                tn2.C(obj);
                VideoPlayer videoPlayer = (VideoPlayer) ((WeakReference) cj2Var.A).get();
                if (videoPlayer != null) {
                    av7 av7Var = (av7) cj2Var.B;
                    if (av7Var != null) {
                        videoPlayer.F.p0(av7Var);
                        cj2Var.B = null;
                        gu7 gu7Var = gu7.a;
                        gu7.g.remove(videoPlayer);
                        gu7.a();
                    }
                }
                break;
            default:
                tn2.C(obj);
                VideoPlayer videoPlayer2 = (VideoPlayer) ((WeakReference) cj2Var.A).get();
                if (videoPlayer2 != null) {
                    av7 av7Var2 = new av7(cj2Var);
                    cj2Var.B = av7Var2;
                    videoPlayer2.F.n.a(av7Var2);
                    gu7 gu7Var2 = gu7.a;
                    gu7.g.add(videoPlayer2);
                    gu7.a();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
