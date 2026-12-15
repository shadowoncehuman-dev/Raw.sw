package defpackage;

import android.database.SQLException;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sf7 extends i47 implements Function2 {
    public final /* synthetic */ xf7 A;
    public final /* synthetic */ int x;
    public int y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sf7(xf7 xf7Var, rt0 rt0Var, int i) {
        super(2, rt0Var);
        this.x = i;
        this.A = xf7Var;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        int i = this.x;
        xf7 xf7Var = this.A;
        switch (i) {
            case 0:
                sf7 sf7Var = new sf7(xf7Var, rt0Var, 0);
                sf7Var.z = obj;
                return sf7Var;
            default:
                sf7 sf7Var2 = new sf7(xf7Var, rt0Var, 1);
                sf7Var2.z = obj;
                return sf7Var2;
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        switch (this.x) {
            case 0:
                return ((sf7) create((g15) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((sf7) create((ce7) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final Object invokeSuspend(Object obj) {
        ce7 ce7Var;
        int i = this.x;
        xf7 xf7Var = this.A;
        ov0 ov0Var = ov0.x;
        rt0 rt0Var = null;
        switch (i) {
            case 0:
                int i2 = this.y;
                if (i2 != 0) {
                    if (i2 == 1) {
                        tn2.C(obj);
                        return obj;
                    }
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tn2.C(obj);
                g15 g15Var = (g15) this.z;
                this.y = 1;
                Object objA = xf7.a(xf7Var, g15Var, this);
                return objA == ov0Var ? ov0Var : objA;
            default:
                int i3 = this.y;
                try {
                    if (i3 != 0) {
                        if (i3 == 1) {
                            ce7Var = (ce7) this.z;
                            tn2.C(obj);
                        } else {
                            if (i3 != 2) {
                                a66.m("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            tn2.C(obj);
                        }
                        return (Set) obj;
                    }
                    tn2.C(obj);
                    ce7Var = (ce7) this.z;
                    this.z = ce7Var;
                    this.y = 1;
                    obj = ce7Var.b(this);
                    if (obj == ov0Var) {
                        return ov0Var;
                    }
                    if (!((Boolean) obj).booleanValue()) {
                        be7 be7Var = be7.y;
                        sf7 sf7Var = new sf7(xf7Var, rt0Var, 0);
                        this.z = null;
                        this.y = 2;
                        obj = ce7Var.a(be7Var, sf7Var, this);
                        if (obj == ov0Var) {
                            return ov0Var;
                        }
                        return (Set) obj;
                    }
                } catch (SQLException unused) {
                }
                return ir1.x;
        }
    }
}
