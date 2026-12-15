package defpackage;

import java.util.LinkedHashSet;
import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class op3 implements pj2 {
    public final /* synthetic */ int x;
    public final rp3 y;

    public /* synthetic */ op3(rp3 rp3Var, int i) {
        this.x = i;
        this.y = rp3Var;
    }

    public final Object invoke() {
        int i = this.x;
        rp3 rp3Var = this.y;
        switch (i) {
            case 0:
                pe1 pe1Var = pe1.m;
                ja4.a.getClass();
                di3 di3Var = di3.G;
                pe1Var.getClass();
                List list = pe1Var.a;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                boolean zA = pe1Var.a(pe1.l);
                qo4 qo4Var = qo4.A;
                if (zA) {
                    for (vi4 vi4Var : rp3Var.h(pe1Var, di3Var)) {
                        di3Var.invoke(vi4Var);
                        li0 li0VarE = rp3Var.e(vi4Var, qo4Var);
                        if (li0VarE != null) {
                            linkedHashSet.add(li0VarE);
                        }
                    }
                }
                if (pe1Var.a(pe1.i) && !list.contains(le1.a)) {
                    for (vi4 vi4Var2 : rp3Var.i(pe1Var, di3Var)) {
                        di3Var.invoke(vi4Var2);
                        linkedHashSet.addAll(rp3Var.a(vi4Var2, qo4Var));
                    }
                }
                if (pe1Var.a(pe1.j) && !list.contains(le1.a)) {
                    for (vi4 vi4Var3 : rp3Var.o(pe1Var)) {
                        di3Var.invoke(vi4Var3);
                        linkedHashSet.addAll(rp3Var.f(vi4Var3, qo4Var));
                    }
                }
                return gl0.b1(linkedHashSet);
            case 1:
                return rp3Var.k();
            case 2:
                return rp3Var.i(pe1.p, null);
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                return rp3Var.o(pe1.q);
            default:
                return rp3Var.h(pe1.o, null);
        }
    }
}
