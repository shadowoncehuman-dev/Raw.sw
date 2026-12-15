package defpackage;

import expo.modules.appmetrics.storage.JsMetric;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ri extends i47 implements dk2 {
    public final /* synthetic */ wi A;
    public final /* synthetic */ int x;
    public int y;
    public /* synthetic */ Object[] z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ri(int i, wi wiVar, rt0 rt0Var) {
        super(3, rt0Var);
        this.x = i;
        this.A = wiVar;
    }

    public final Object g(Object obj, Object obj2, Object obj3) {
        int i = this.x;
        wi wiVar = this.A;
        Object[] objArr = (Object[]) obj2;
        rt0 rt0Var = (rt0) obj3;
        switch (i) {
            case 0:
                ri riVar = new ri(0, wiVar, rt0Var);
                riVar.z = objArr;
                return riVar.invokeSuspend(Unit.INSTANCE);
            default:
                ri riVar2 = new ri(1, wiVar, rt0Var);
                riVar2.z = objArr;
                return riVar2.invokeSuspend(Unit.INSTANCE);
        }
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.x;
        wi wiVar = this.A;
        ov0 ov0Var = ov0.x;
        switch (i) {
            case 0:
                Object[] objArr = this.z;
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
                String str = (String) objArr[0];
                d68 d68Var = wiVar.a;
                if (d68Var == null) {
                    t73.J("memoryMetricsManager");
                    throw null;
                }
                this.z = null;
                this.y = 1;
                Object objG = d68Var.G(str, this);
                return objG == ov0Var ? ov0Var : objG;
            default:
                Object[] objArr2 = this.z;
                int i3 = this.y;
                if (i3 == 0) {
                    tn2.C(obj);
                    JsMetric jsMetric = (JsMetric) objArr2[0];
                    sk6 sk6VarD = wiVar.d();
                    List listS = hl0.S(jsMetric.toMetric());
                    String sessionId = jsMetric.getSessionId();
                    this.z = null;
                    this.y = 1;
                    if (sk6VarD.a(listS, sessionId, this) == ov0Var) {
                        return ov0Var;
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
