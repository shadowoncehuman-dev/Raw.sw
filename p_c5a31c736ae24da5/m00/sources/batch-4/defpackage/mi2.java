package defpackage;

import com.facebook.react.devsupport.inspector.FrameTimingSequence;
import com.facebook.react.devsupport.inspector.FrameTimingsObserver;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mi2 extends i47 implements Function2 {
    public final /* synthetic */ long A;
    public final /* synthetic */ long B;
    public final /* synthetic */ byte[] C;
    public final /* synthetic */ long D;
    public final /* synthetic */ FrameTimingsObserver x;
    public final /* synthetic */ int y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mi2(FrameTimingsObserver frameTimingsObserver, int i, int i2, long j, long j2, byte[] bArr, long j3, rt0 rt0Var) {
        super(2, rt0Var);
        this.x = frameTimingsObserver;
        this.y = i;
        this.z = i2;
        this.A = j;
        this.B = j2;
        this.C = bArr;
        this.D = j3;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        return new mi2(this.x, this.y, this.z, this.A, this.B, this.C, this.D, rt0Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((mi2) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) throws Throwable {
        tn2.C(obj);
        FrameTimingsObserver.access$getOnFrameTimingSequence$p(this.x).invoke(new FrameTimingSequence(this.y, this.z, this.A, this.B, this.C, this.D));
        return Unit.INSTANCE;
    }
}
