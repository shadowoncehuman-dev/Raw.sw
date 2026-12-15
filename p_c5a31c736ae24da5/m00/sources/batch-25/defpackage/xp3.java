package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class xp3 implements pj2 {
    public final /* synthetic */ int x;
    public final yp3 y;

    public /* synthetic */ xp3(yp3 yp3Var, int i) {
        this.x = i;
        this.y = yp3Var;
    }

    public final Object invoke() {
        int i = this.x;
        yp3 yp3Var = this.y;
        switch (i) {
            case 0:
                of4 of4Var = yp3Var.A;
                of4Var.i1();
                no0 no0Var = (no0) of4Var.I.getValue();
                nf2 nf2Var = yp3Var.B;
                no0Var.getClass();
                nf2Var.getClass();
                ArrayList arrayList = new ArrayList();
                no0Var.b(nf2Var, arrayList);
                return arrayList;
            case 1:
                of4 of4Var2 = yp3Var.A;
                of4Var2.i1();
                return Boolean.valueOf(sn2.u((no0) of4Var2.I.getValue(), yp3Var.B));
            default:
                gw3 gw3Var = yp3Var.D;
                wj3[] wj3VarArr = yp3.F;
                boolean zBooleanValue = ((Boolean) qj8.n(gw3Var, wj3VarArr[1])).booleanValue();
                nf2 nf2Var2 = yp3Var.B;
                of4 of4Var3 = yp3Var.A;
                if (zBooleanValue) {
                    return ia4.b;
                }
                List list = (List) qj8.n(yp3Var.C, wj3VarArr[0]);
                ArrayList arrayList2 = new ArrayList(il0.j0(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((oz4) it.next()).I());
                }
                return v05.F("package view scope for " + nf2Var2 + " in " + of4Var3.getName(), gl0.O0(arrayList2, new g27(of4Var3, nf2Var2)));
        }
    }
}
