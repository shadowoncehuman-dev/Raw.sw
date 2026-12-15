package defpackage;

import expo.modules.audio.BaseAudioPlayer;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vw extends i47 implements Function2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ BaseAudioPlayer y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vw(BaseAudioPlayer baseAudioPlayer, rt0 rt0Var, int i) {
        super(2, rt0Var);
        this.x = i;
        this.y = baseAudioPlayer;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        int i = this.x;
        BaseAudioPlayer baseAudioPlayer = this.y;
        switch (i) {
            case 0:
                return new vw(baseAudioPlayer, rt0Var, 0);
            case 1:
                return new vw(baseAudioPlayer, rt0Var, 1);
            default:
                return new vw(baseAudioPlayer, rt0Var, 2);
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        switch (this.x) {
            case 0:
                return ((vw) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 1:
                return ((vw) create((ub2) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((vw) create((Unit) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.x;
        BaseAudioPlayer baseAudioPlayer = this.y;
        switch (i) {
            case 0:
                tn2.C(obj);
                baseAudioPlayer.M0();
                break;
            case 1:
                tn2.C(obj);
                baseAudioPlayer.N0(null);
                break;
            default:
                tn2.C(obj);
                if (baseAudioPlayer.O) {
                    baseAudioPlayer.N0(null);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
