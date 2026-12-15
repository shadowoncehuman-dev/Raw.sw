package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class h47 {
    public static final di4 a;

    static {
        au1 au1Var = au1.a;
        fr1 fr1Var = new fr1(au1.b, vy6.f, 0);
        vi4 vi4VarF = vy6.g.a.f();
        aw3 aw3Var = iw3.e;
        di4 di4Var = new di4(fr1Var, vi4VarF, aw3Var);
        di4Var.E = ze4.B;
        bf1 bf1Var = cf1.e;
        if (bf1Var == null) {
            di4.u0(9);
            throw null;
        }
        di4Var.F = bf1Var;
        List listS = hl0.S(bi7.m1(di4Var, fs7.A, vi4.e("T"), 0, aw3Var));
        if (di4Var.H != null) {
            a66.e(di4Var.getName(), "Type parameters are already set for ");
            return;
        }
        ArrayList arrayList = new ArrayList(listS);
        di4Var.H = arrayList;
        di4Var.G = new di0(di4Var, arrayList, di4Var.I, di4Var.J);
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            di4.u0(13);
            throw null;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((jh0) ((tk2) it.next())).E = di4Var.Z();
        }
        a = di4Var;
    }
}
