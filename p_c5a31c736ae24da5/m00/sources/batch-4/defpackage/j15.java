package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j15 extends i47 implements Function1 {
    public final /* synthetic */ k15 x;
    public final /* synthetic */ String y;
    public final /* synthetic */ Function1 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j15(k15 k15Var, String str, Function1 function1, rt0 rt0Var) {
        super(1, rt0Var);
        this.x = k15Var;
        this.y = str;
        this.z = function1;
    }

    public final rt0 create(rt0 rt0Var) {
        return new j15(this.x, this.y, this.z, rt0Var);
    }

    public final Object invoke(Object obj) {
        return ((j15) create((rt0) obj)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) throws Exception {
        tn2.C(obj);
        j86 j86VarB0 = this.x.b.B0(this.y);
        try {
            Object objInvoke = this.z.invoke(j86VarB0);
            j93.e(j86VarB0, null);
            return objInvoke;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                j93.e(j86VarB0, th);
                throw th2;
            }
        }
    }
}
