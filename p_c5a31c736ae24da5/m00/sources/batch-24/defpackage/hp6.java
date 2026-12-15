package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class hp6 {
    public final String a;
    public final ArrayList b = new ArrayList();
    public Pair c = new Pair("V", null);

    public hp6(d68 d68Var, String str, String str2) {
        this.a = str2;
    }

    public final void a(String str, lb3... lb3VarArr) {
        ph7 ph7Var;
        str.getClass();
        if (lb3VarArr.length == 0) {
            ph7Var = null;
        } else {
            bl blVar = new bl(4, new jd(3, lb3VarArr));
            int iQ = y14.Q(il0.j0(blVar, 10));
            if (iQ < 16) {
                iQ = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
            Iterator it = blVar.iterator();
            while (true) {
                hn1 hn1Var = (hn1) it;
                if (!hn1Var.y.hasNext()) {
                    break;
                }
                o43 o43Var = (o43) hn1Var.next();
                linkedHashMap.put(Integer.valueOf(o43Var.a), (lb3) o43Var.b);
            }
            ph7Var = new ph7(linkedHashMap);
        }
        this.b.add(new Pair(str, ph7Var));
    }

    public final void b(jg3 jg3Var) {
        jg3Var.getClass();
        this.c = new Pair(jg3Var.z, null);
    }

    public final void c(String str, lb3... lb3VarArr) {
        str.getClass();
        bl blVar = new bl(4, new jd(3, lb3VarArr));
        int iQ = y14.Q(il0.j0(blVar, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
        Iterator it = blVar.iterator();
        while (true) {
            hn1 hn1Var = (hn1) it;
            if (!hn1Var.y.hasNext()) {
                this.c = new Pair(str, new ph7(linkedHashMap));
                return;
            } else {
                o43 o43Var = (o43) hn1Var.next();
                linkedHashMap.put(Integer.valueOf(o43Var.a), (lb3) o43Var.b);
            }
        }
    }
}
