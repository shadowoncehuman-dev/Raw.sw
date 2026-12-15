package defpackage;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class pn2 extends ka4 {
    public static final /* synthetic */ wj3[] d = {iz5.a.f(new vd5(pn2.class, "allDescriptors", "getAllDescriptors()Ljava/util/List;", 0))};
    public final g1 b;
    public final gw3 c;

    public pn2(iw3 iw3Var, g1 g1Var) {
        iw3Var.getClass();
        this.b = g1Var;
        this.c = new gw3(iw3Var, new o4(14, this));
    }

    public final Collection a(vi4 vi4Var, qo4 qo4Var) {
        vi4Var.getClass();
        List list = (List) qj8.n(this.c, d[0]);
        if (list.isEmpty()) {
            return dr1.x;
        }
        yr6 yr6Var = new yr6();
        for (Object obj : list) {
            if ((obj instanceof wp6) && t73.d(((wp6) obj).getName(), vi4Var)) {
                yr6Var.add(obj);
            }
        }
        return yr6Var;
    }

    public final Collection c(pe1 pe1Var, Function1 function1) {
        pe1Var.getClass();
        if (!pe1Var.a(pe1.n.b)) {
            return dr1.x;
        }
        return (List) qj8.n(this.c, d[0]);
    }

    public final Collection f(vi4 vi4Var, qo4 qo4Var) {
        vi4Var.getClass();
        List list = (List) qj8.n(this.c, d[0]);
        if (list.isEmpty()) {
            return dr1.x;
        }
        yr6 yr6Var = new yr6();
        for (Object obj : list) {
            if ((obj instanceof rd5) && t73.d(((rd5) obj).getName(), vi4Var)) {
                yr6Var.add(obj);
            }
        }
        return yr6Var;
    }

    public abstract List h();
}
