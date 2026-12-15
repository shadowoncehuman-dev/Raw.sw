package defpackage;

import expo.modules.audio.AudioRecorder;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zq extends i47 implements Function2 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ int x = 0;
    public int y;
    public final /* synthetic */ long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zq(long j, AudioRecorder audioRecorder, rt0 rt0Var) {
        super(2, rt0Var);
        this.z = j;
        this.A = audioRecorder;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        int i = this.x;
        long j = this.z;
        Object obj2 = this.A;
        switch (i) {
            case 0:
                return new zq(j, (AudioRecorder) obj2, rt0Var);
            default:
                return new zq((wu0) obj2, j, rt0Var);
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        nv0 nv0Var = (nv0) obj;
        rt0 rt0Var = (rt0) obj2;
        switch (this.x) {
            case 0:
                break;
        }
        return ((zq) create(nv0Var, rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.x;
        Object obj2 = this.A;
        ov0 ov0Var = ov0.x;
        switch (i) {
            case 0:
                AudioRecorder audioRecorder = (AudioRecorder) obj2;
                int i2 = this.y;
                if (i2 == 0) {
                    tn2.C(obj);
                    long jE0 = this.z - audioRecorder.E0();
                    if (jE0 < 0) {
                        jE0 = 0;
                    }
                    this.y = 1;
                    if (ek8.m(jE0, this) == ov0Var) {
                        return ov0Var;
                    }
                } else {
                    if (i2 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                }
                if (audioRecorder.I) {
                    audioRecorder.L0();
                }
                return Unit.INSTANCE;
            default:
                int i3 = this.y;
                if (i3 == 0) {
                    tn2.C(obj);
                    ra1 ra1Var = xj1.a;
                    pq2 pq2Var = n04.a;
                    tu0 tu0Var = new tu0((wu0) obj2, this.z, null, 0);
                    this.y = 1;
                    if (qj8.F(pq2Var, tu0Var, this) == ov0Var) {
                        return ov0Var;
                    }
                } else {
                    if (i3 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                }
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zq(wu0 wu0Var, long j, rt0 rt0Var) {
        super(2, rt0Var);
        this.A = wu0Var;
        this.z = j;
    }
}
