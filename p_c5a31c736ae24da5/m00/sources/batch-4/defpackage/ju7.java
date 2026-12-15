package defpackage;

import android.content.Context;
import expo.modules.video.player.VideoPlayer;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ju7 extends i47 implements Function2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ju7(Object obj, boolean z, rt0 rt0Var, int i) {
        super(2, rt0Var);
        this.x = i;
        this.y = obj;
        this.z = z;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        int i = this.x;
        boolean z = this.z;
        Object obj2 = this.y;
        switch (i) {
            case 0:
                return new ju7((VideoPlayer) obj2, z, rt0Var, 0);
            case 1:
                return new ju7((VideoPlayer) obj2, z, rt0Var, 1);
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                return new ju7((VideoPlayer) obj2, z, rt0Var, 2);
            default:
                return new ju7((Context) obj2, z, rt0Var, 3);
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
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                break;
        }
        return ((ju7) create(nv0Var, rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.x;
        boolean z = this.z;
        Object obj2 = this.y;
        switch (i) {
            case 0:
                tn2.C(obj);
                ((VideoPlayer) obj2).F.n0(z ? 1 : 0);
                break;
            case 1:
                tn2.C(obj);
                VideoPlayer videoPlayer = (VideoPlayer) obj2;
                videoPlayer.F.P(z ? 0.0f : videoPlayer.N);
                break;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                tn2.C(obj);
                VideoPlayer videoPlayer2 = (VideoPlayer) obj2;
                if (z) {
                    wj3[] wj3VarArr = VideoPlayer.j0;
                    videoPlayer2.T0();
                }
                videoPlayer2.H.getClass();
                break;
            default:
                tn2.C(obj);
                eo7.r((Context) obj2, z);
                eo7.k().b();
                break;
        }
        return Unit.INSTANCE;
    }
}
