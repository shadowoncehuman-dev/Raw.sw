package defpackage;

import expo.modules.video.player.VideoPlayer;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mo extends i47 implements Function2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ no y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mo(no noVar, rt0 rt0Var, int i) {
        super(2, rt0Var);
        this.x = i;
        this.y = noVar;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        int i = this.x;
        no noVar = this.y;
        switch (i) {
            case 0:
                return new mo(noVar, rt0Var, 0);
            case 1:
                return new mo(noVar, rt0Var, 1);
            default:
                return new mo(noVar, rt0Var, 2);
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        nv0 nv0Var = (nv0) obj;
        rt0 rt0Var = (rt0) obj2;
        switch (this.x) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((mo) create(nv0Var, rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.x;
        no noVar = this.y;
        switch (i) {
            case 0:
                tn2.C(obj);
                Iterator it = noVar.z.iterator();
                while (it.hasNext()) {
                    no.b(noVar, (WeakReference) it.next());
                }
                noVar.A = null;
                break;
            case 1:
                tn2.C(obj);
                Iterator it2 = noVar.z.iterator();
                while (it2.hasNext()) {
                    no.b(noVar, (WeakReference) it2.next());
                }
                noVar.A = null;
                break;
            default:
                tn2.C(obj);
                Iterator it3 = noVar.z.iterator();
                while (it3.hasNext()) {
                    VideoPlayer videoPlayer = (VideoPlayer) ((WeakReference) it3.next()).get();
                    if (videoPlayer != null && !videoPlayer.K0()) {
                        qj8.q(noVar.x.h, null, null, new lo(videoPlayer, null, 2), 3);
                    }
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
