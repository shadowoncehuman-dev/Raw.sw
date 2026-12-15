package defpackage;

import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class td6 {
    public static final String a = fa2.r("Schedulers");

    public static void a(b68 b68Var, ck4 ck4Var, ArrayList arrayList) {
        if (arrayList.size() > 0) {
            ck4Var.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                b68Var.i(jCurrentTimeMillis, ((y58) it.next()).a);
            }
        }
    }

    public static void b(hp0 hp0Var, WorkDatabase workDatabase, List list) {
        if (list == null || list.size() == 0) {
            return;
        }
        b68 b68VarB = workDatabase.B();
        workDatabase.c();
        try {
            ArrayList arrayListC = b68VarB.c();
            a(b68VarB, (ck4) hp0Var.g, arrayListC);
            ArrayList arrayListB = b68VarB.b(hp0Var.d);
            a(b68VarB, (ck4) hp0Var.g, arrayListB);
            arrayListB.addAll(arrayListC);
            ArrayList arrayListA = b68VarB.a();
            workDatabase.u();
            workDatabase.h();
            if (arrayListB.size() > 0) {
                y58[] y58VarArr = (y58[]) arrayListB.toArray(new y58[arrayListB.size()]);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    qd6 qd6Var = (qd6) it.next();
                    if (qd6Var.c()) {
                        qd6Var.e(y58VarArr);
                    }
                }
            }
            if (arrayListA.size() > 0) {
                y58[] y58VarArr2 = (y58[]) arrayListA.toArray(new y58[arrayListA.size()]);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    qd6 qd6Var2 = (qd6) it2.next();
                    if (!qd6Var2.c()) {
                        qd6Var2.e(y58VarArr2);
                    }
                }
            }
        } catch (Throwable th) {
            workDatabase.h();
            throw th;
        }
    }
}
