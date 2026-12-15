package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class uj4 extends i47 implements Function2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ xj4 y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uj4(rt0 rt0Var, xj4 xj4Var, String str, int i) {
        super(2, rt0Var);
        this.x = i;
        this.y = xj4Var;
        this.z = str;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        int i = this.x;
        String str = this.z;
        xj4 xj4Var = this.y;
        switch (i) {
            case 0:
                return new uj4(rt0Var, xj4Var, str, 0);
            default:
                return new uj4(rt0Var, xj4Var, str, 1);
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        nv0 nv0Var = (nv0) obj;
        rt0 rt0Var = (rt0) obj2;
        switch (this.x) {
            case 0:
                break;
        }
        return ((uj4) create(nv0Var, rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.x;
        String str = this.z;
        xj4 xj4Var = this.y;
        switch (i) {
            case 0:
                tn2.C(obj);
                xj4.access$exec(xj4Var, str);
                return Unit.INSTANCE;
            default:
                tn2.C(obj);
                return xj4.access$serialize(xj4Var, str);
        }
    }
}
