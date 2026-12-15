package defpackage;

import expo.modules.imagepicker.ImagePickerOptions;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class n31 extends i47 implements dk2 {
    public final /* synthetic */ int x = 2;
    public int y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n31(rt0 rt0Var, n13 n13Var) {
        super(3, rt0Var);
        this.z = n13Var;
    }

    public final Object g(Object obj, Object obj2, Object obj3) {
        switch (this.x) {
            case 0:
                return new n31((c41) this.z, (rt0) obj3).invokeSuspend(Unit.INSTANCE);
            case 1:
                return new n31((rt0) obj3, (n13) this.z).invokeSuspend(Unit.INSTANCE);
            default:
                ((Boolean) obj2).getClass();
                n31 n31Var = new n31(3, (rt0) obj3);
                n31Var.z = (d52) obj;
                return n31Var.invokeSuspend(Unit.INSTANCE);
        }
    }

    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.x;
        ov0 ov0Var = ov0.x;
        switch (i) {
            case 0:
                int i2 = this.y;
                if (i2 == 0) {
                    tn2.C(obj);
                    c41 c41Var = (c41) this.z;
                    this.y = 1;
                    if (c41.a(c41Var, this) == ov0Var) {
                        return ov0Var;
                    }
                } else {
                    if (i2 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                }
                return Unit.INSTANCE;
            case 1:
                int i3 = this.y;
                if (i3 == 0) {
                    tn2.C(obj);
                    n13 n13Var = (n13) this.z;
                    g25 g25Var = n13Var.e;
                    if (g25Var != null) {
                        List list = g25Var.a;
                        ImagePickerOptions imagePickerOptions = g25Var.b;
                        n13Var.e = null;
                        g13 g13Var = n13Var.a;
                        this.y = 1;
                        Object objE = g13Var.e(list, imagePickerOptions, this);
                        return objE == ov0Var ? ov0Var : objE;
                    }
                } else {
                    if (i3 == 1) {
                        tn2.C(obj);
                        return obj;
                    }
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
            default:
                int i4 = this.y;
                if (i4 != 0) {
                    if (i4 == 1) {
                        tn2.C(obj);
                        return obj;
                    }
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tn2.C(obj);
                d52 d52Var = (d52) this.z;
                this.y = 1;
                d52Var.getClass();
                Object objA = d52.a(d52Var, this);
                return objA == ov0Var ? ov0Var : objA;
        }
    }

    public /* synthetic */ n31(int i, rt0 rt0Var) {
        super(i, rt0Var);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n31(c41 c41Var, rt0 rt0Var) {
        super(3, rt0Var);
        this.z = c41Var;
    }
}
