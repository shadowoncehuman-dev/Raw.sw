package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mi extends i47 implements Function2 {
    public final /* synthetic */ String A;
    public final /* synthetic */ int x;
    public int y;
    public final /* synthetic */ wi z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mi(wi wiVar, String str, rt0 rt0Var, int i) {
        super(2, rt0Var);
        this.x = i;
        this.z = wiVar;
        this.A = str;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        int i = this.x;
        String str = this.A;
        wi wiVar = this.z;
        switch (i) {
            case 0:
                return new mi(wiVar, str, rt0Var, 0);
            default:
                return new mi(wiVar, str, rt0Var, 1);
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        nv0 nv0Var = (nv0) obj;
        rt0 rt0Var = (rt0) obj2;
        switch (this.x) {
            case 0:
                break;
        }
        return ((mi) create(nv0Var, rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.x;
        String str = this.A;
        wi wiVar = this.z;
        Object obj2 = ov0.x;
        switch (i) {
            case 0:
                int i2 = this.y;
                if (i2 == 0) {
                    tn2.C(obj);
                    sk6 sk6VarD = wiVar.d();
                    this.y = 1;
                    Object objY = g07.y(this, sk6VarD.b.z().a, new tw0(str, 8), false, true);
                    if (objY != obj2) {
                        objY = Unit.INSTANCE;
                    }
                    if (objY != obj2) {
                        objY = Unit.INSTANCE;
                    }
                    if (objY == obj2) {
                        return obj2;
                    }
                } else {
                    if (i2 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                }
                return Unit.INSTANCE;
            default:
                int i3 = this.y;
                if (i3 == 0) {
                    tn2.C(obj);
                    sk6 sk6VarD2 = wiVar.d();
                    this.y = 1;
                    Object objY2 = g07.y(this, sk6VarD2.b.z().a, new tw0(str, 9), false, true);
                    if (objY2 != obj2) {
                        objY2 = Unit.INSTANCE;
                    }
                    if (objY2 != obj2) {
                        objY2 = Unit.INSTANCE;
                    }
                    if (objY2 == obj2) {
                        return obj2;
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
}
