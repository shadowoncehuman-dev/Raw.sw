package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class jf3 implements pj2 {
    public final /* synthetic */ int x;
    public final of4 y;

    public /* synthetic */ jf3(of4 of4Var, int i) {
        this.x = i;
        this.y = of4Var;
    }

    public final Object invoke() {
        int i = this.x;
        of4 of4Var = this.y;
        switch (i) {
            case 0:
                return new kf3(of4Var);
            case 1:
                z98 z98Var = of4Var.E;
                if (z98Var == null) {
                    String str = of4Var.getName().x;
                    str.getClass();
                    c82.p(str, " were not set before querying module content", "Dependencies of module ");
                    return null;
                }
                List list = (List) z98Var.y;
                of4Var.i1();
                list.contains(of4Var);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((of4) it.next()).getClass();
                }
                ArrayList arrayList = new ArrayList(il0.j0(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    rz4 rz4Var = ((of4) it2.next()).F;
                    rz4Var.getClass();
                    arrayList.add(rz4Var);
                }
                return new no0("CompositeProvider@ModuleDescriptor for " + of4Var.getName(), arrayList);
            default:
                return of4Var.e0(vy6.i).E;
        }
    }
}
