package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qn5 implements eu0 {
    public jm4 x;

    public final List B(jv2 jv2Var) {
        jv2Var.getClass();
        jm4 jm4Var = this.x;
        if (jm4Var == null) {
            return dr1.x;
        }
        List<cu0> listB = jm4Var.B(jv2Var);
        ArrayList arrayList = new ArrayList();
        for (cu0 cu0Var : listB) {
            try {
                ArrayList arrayList2 = new ArrayList(20);
                String str = cu0Var.a;
                String str2 = cu0Var.b;
                un2.h(str);
                un2.i(str2, str);
                arrayList2.add(str);
                arrayList2.add(m17.O0(str2).toString());
                arrayList.add(cu0Var);
            } catch (IllegalArgumentException unused) {
            }
        }
        return arrayList;
    }

    public final void k(jv2 jv2Var, List list) {
        jv2Var.getClass();
        jm4 jm4Var = this.x;
        if (jm4Var != null) {
            jm4Var.k(jv2Var, list);
        }
    }
}
