package defpackage;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sk4 extends i47 implements Function2 {
    public final /* synthetic */ Map A;
    public final /* synthetic */ boolean B;
    public final /* synthetic */ uk4 x;
    public final /* synthetic */ xj4 y;
    public final /* synthetic */ Map z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sk4(rt0 rt0Var, uk4 uk4Var, xj4 xj4Var, Map map, Map map2, boolean z) {
        super(2, rt0Var);
        this.x = uk4Var;
        this.y = xj4Var;
        this.z = map;
        this.A = map2;
        this.B = z;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        return new sk4(rt0Var, this.x, this.y, this.z, this.A, this.B);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((sk4) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        tn2.C(obj);
        return uk4.access$run(this.x, this.y.getConnection(), this.z, this.A, this.B);
    }
}
