package defpackage;

import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xu4 extends rg7 {
    public static final uk b = new uk(2);
    public final vp2 a;

    public xu4(vp2 vp2Var) {
        this.a = vp2Var;
    }

    public final Object a(re3 re3Var) {
        Object arrayList;
        Serializable arrayList2;
        int iO0 = re3Var.o0();
        int iY = bv0.y(iO0);
        if (iY == 0) {
            re3Var.t0();
            arrayList = new ArrayList();
        } else if (iY != 2) {
            arrayList = null;
        } else {
            re3Var.l();
            arrayList = new is3(true);
        }
        if (arrayList == null) {
            return c(re3Var, iO0);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (re3Var.hasNext()) {
                String strS = arrayList instanceof Map ? re3Var.S() : null;
                int iO1 = re3Var.o0();
                int iY2 = bv0.y(iO1);
                if (iY2 == 0) {
                    re3Var.t0();
                    arrayList2 = new ArrayList();
                } else if (iY2 != 2) {
                    arrayList2 = null;
                } else {
                    re3Var.l();
                    arrayList2 = new is3(true);
                }
                boolean z = arrayList2 != null;
                if (arrayList2 == null) {
                    arrayList2 = c(re3Var, iO1);
                }
                if (arrayList instanceof List) {
                    ((List) arrayList).add(arrayList2);
                } else {
                    ((Map) arrayList).put(strS, arrayList2);
                }
                if (z) {
                    arrayDeque.addLast(arrayList);
                    arrayList = arrayList2;
                }
            } else {
                if (arrayList instanceof List) {
                    re3Var.n0();
                } else {
                    re3Var.j();
                }
                if (arrayDeque.isEmpty()) {
                    return arrayList;
                }
                arrayList = arrayDeque.removeLast();
            }
        }
    }

    public final void b(df3 df3Var, Object obj) {
        if (obj == null) {
            df3Var.w();
            return;
        }
        rg7 rg7VarC = this.a.c(new li7(obj.getClass()));
        if (!(rg7VarC instanceof xu4)) {
            rg7VarC.b(df3Var, obj);
        } else {
            df3Var.l();
            df3Var.j();
        }
    }

    public final Serializable c(re3 re3Var, int i) {
        int iY = bv0.y(i);
        if (iY == 5) {
            return re3Var.nextString();
        }
        if (iY == 6) {
            return Double.valueOf(re3Var.nextDouble());
        }
        if (iY == 7) {
            return Boolean.valueOf(re3Var.G());
        }
        if (iY == 8) {
            re3Var.K();
            return null;
        }
        a66.m("Unexpected token: ".concat(pa3.q(i)));
        return null;
    }
}
