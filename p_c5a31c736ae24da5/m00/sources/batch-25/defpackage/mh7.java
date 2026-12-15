package defpackage;

import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class mh7 implements Function1 {
    public final /* synthetic */ int x;
    public final oc7 y;

    public /* synthetic */ mh7(oc7 oc7Var, int i) {
        this.x = i;
        this.y = oc7Var;
    }

    public final Object invoke(Object obj) {
        int i = this.x;
        oc7 oc7Var = this.y;
        switch (i) {
            case 0:
                int iIntValue = ((Number) obj).intValue();
                yh yhVar = (yh) oc7Var.b;
                uh0 uh0VarN = yh7.n((wi4) yhVar.b, iIntValue);
                boolean z = uh0VarN.c;
                df1 df1Var = (df1) yhVar.a;
                if (!z) {
                    return qx4.t((nf4) df1Var.b, uh0VarN);
                }
                sh0 sh0Var = (sh0) df1Var.t;
                Set set = sh0.c;
                return sh0Var.a(uh0VarN, null);
            case 1:
                int iIntValue2 = ((Number) obj).intValue();
                yh yhVar2 = (yh) oc7Var.b;
                uh0 uh0VarN2 = yh7.n((wi4) yhVar2.b, iIntValue2);
                if (uh0VarN2.c) {
                    return null;
                }
                nf4 nf4Var = (nf4) ((df1) yhVar2.a).b;
                nf4Var.getClass();
                li0 li0VarT = qx4.t(nf4Var, uh0VarN2);
                if (li0VarT instanceof bg1) {
                    return (bg1) li0VarT;
                }
                return null;
            default:
                sf5 sf5Var = (sf5) obj;
                sf5Var.getClass();
                return l70.t(sf5Var, (ki7) ((yh) oc7Var.b).d);
        }
    }
}
