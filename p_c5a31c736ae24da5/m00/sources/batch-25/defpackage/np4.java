package defpackage;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class np4 implements Function1 {
    public final /* synthetic */ int x;
    public final r57 y;

    public /* synthetic */ np4(r57 r57Var, int i) {
        this.x = i;
        this.y = r57Var;
    }

    public final Object invoke(Object obj) {
        int i = this.x;
        r57 r57Var = this.y;
        switch (i) {
            case 0:
                nf2 nf2Var = (nf2) obj;
                nf2Var.getClass();
                return new fr1((nf4) r57Var.z, nf2Var, 0);
            default:
                op4 op4Var = (op4) obj;
                op4Var.getClass();
                uh0 uh0Var = op4Var.a;
                List list = op4Var.b;
                if (uh0Var.c) {
                    of7.m(uh0Var, "Unresolved local class: ");
                    return null;
                }
                uh0 uh0VarE = uh0Var.e();
                zh0 zh0VarS = uh0VarE != null ? r57Var.s(uh0VarE, gl0.x0(1, list)) : (zh0) ((dw3) r57Var.A).invoke(uh0Var.a);
                boolean zG = uh0Var.g();
                iw3 iw3Var = (iw3) r57Var.y;
                vi4 vi4VarF = uh0Var.f();
                Integer num = (Integer) gl0.D0(list);
                return new pp4(iw3Var, zh0VarS, vi4VarF, zG, num != null ? num.intValue() : 0);
        }
    }
}
