package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class r95 {
    public final ph7 a;
    public final ArrayList b;
    public final String c;
    public final r95 d;

    public r95(ph7 ph7Var, ArrayList arrayList, String str) {
        this.a = ph7Var;
        this.b = arrayList;
        this.c = str;
        r95 r95Var = null;
        if (str != null) {
            ph7 ph7VarA = ph7Var != null ? ph7Var.a() : null;
            ArrayList arrayList2 = new ArrayList(il0.j0(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ph7 ph7Var2 = (ph7) it.next();
                arrayList2.add(ph7Var2 != null ? ph7Var2.a() : null);
            }
            r95Var = new r95(ph7VarA, arrayList2, null);
        }
        this.d = r95Var;
    }
}
