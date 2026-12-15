package defpackage;

import expo.modules.audio.AudioStream;
import expo.modules.kotlin.jni.NativeArrayBuffer;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class or extends i47 implements Function2 {
    public final /* synthetic */ int A;
    public final /* synthetic */ double B;
    public final /* synthetic */ AudioStream x;
    public final /* synthetic */ NativeArrayBuffer y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public or(AudioStream audioStream, NativeArrayBuffer nativeArrayBuffer, int i, int i2, double d, rt0 rt0Var) {
        super(2, rt0Var);
        this.x = audioStream;
        this.y = nativeArrayBuffer;
        this.z = i;
        this.A = i2;
        this.B = d;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        return new or(this.x, this.y, this.z, this.A, this.B, rt0Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((or) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        tn2.C(obj);
        this.x.m0("audioStreamBuffer", x14.U(new Pair[]{new Pair("data", this.y), new Pair("sampleRate", new Integer(this.z)), new Pair("channels", new Integer(this.A)), new Pair("timestamp", new Double(this.B))}));
        return Unit.INSTANCE;
    }
}
