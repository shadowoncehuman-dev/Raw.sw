package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class lq6 extends i47 implements Function2 {
    public final rt0 create(Object obj, rt0 rt0Var) {
        return new lq6(2, rt0Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((lq6) create((ub2) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) throws Throwable {
        tn2.C(obj);
        return Unit.INSTANCE;
    }
}
