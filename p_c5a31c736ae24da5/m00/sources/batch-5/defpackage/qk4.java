package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qk4 extends i47 implements Function2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ uk4 y;
    public final /* synthetic */ xj4 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qk4(int i, rt0 rt0Var, xj4 xj4Var, uk4 uk4Var) {
        super(2, rt0Var);
        this.x = i;
        this.y = uk4Var;
        this.z = xj4Var;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        int i = this.x;
        xj4 xj4Var = this.z;
        uk4 uk4Var = this.y;
        switch (i) {
            case 0:
                return new qk4(0, rt0Var, xj4Var, uk4Var);
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                return new qk4(1, rt0Var, xj4Var, uk4Var);
            case 2:
                return new qk4(2, rt0Var, xj4Var, uk4Var);
            default:
                return new qk4(3, rt0Var, xj4Var, uk4Var);
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        nv0 nv0Var = (nv0) obj;
        rt0 rt0Var = (rt0) obj2;
        switch (this.x) {
            case 0:
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                break;
            case 2:
                break;
        }
        return ((qk4) create(nv0Var, rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.x;
        xj4 xj4Var = this.z;
        uk4 uk4Var = this.y;
        switch (i) {
            case 0:
                tn2.C(obj);
                uk4Var.finalizeOn(xj4Var.getConnection());
                return Unit.INSTANCE;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                tn2.C(obj);
                return uk4.access$getAll(uk4Var, xj4Var.getConnection());
            case 2:
                tn2.C(obj);
                uk4.access$reset(uk4Var, xj4Var.getConnection());
                return Unit.INSTANCE;
            default:
                tn2.C(obj);
                return uk4.access$step(uk4Var, xj4Var.getConnection());
        }
    }
}
