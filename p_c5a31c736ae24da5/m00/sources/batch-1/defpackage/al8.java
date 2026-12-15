package defpackage;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class al8 extends pb8 {
    public final zu4 y;

    public al8(zu4 zu4Var) {
        this.y = zu4Var;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.pb8, defpackage.vb8
    public final vb8 h(String str, fk6 fk6Var, ArrayList arrayList) {
        int iHashCode = str.hashCode();
        zu4 zu4Var = this.y;
        switch (iHashCode) {
            case 21624207:
                if (str.equals("getEventName")) {
                    oc8.G("getEventName", 0, arrayList);
                    return new ac8(((na8) zu4Var.z).a);
                }
                break;
            case 45521504:
                if (str.equals("getTimestamp")) {
                    oc8.G("getTimestamp", 0, arrayList);
                    return new gb8(Double.valueOf(((na8) zu4Var.z).b));
                }
                break;
            case 146575578:
                if (str.equals("getParamValue")) {
                    oc8.G("getParamValue", 1, arrayList);
                    String strJ = ((ca7) fk6Var.y).e(fk6Var, (vb8) arrayList.get(0)).j();
                    HashMap map = ((na8) zu4Var.z).c;
                    return vj8.C(map.containsKey(strJ) ? map.get(strJ) : null);
                }
                break;
            case 700587132:
                if (str.equals("getParams")) {
                    oc8.G("getParams", 0, arrayList);
                    HashMap map2 = ((na8) zu4Var.z).c;
                    pb8 pb8Var = new pb8();
                    for (String str2 : map2.keySet()) {
                        pb8Var.f(str2, vj8.C(map2.get(str2)));
                    }
                    return pb8Var;
                }
                break;
            case 920706790:
                if (str.equals("setParamValue")) {
                    oc8.G("setParamValue", 2, arrayList);
                    String strJ2 = ((ca7) fk6Var.y).e(fk6Var, (vb8) arrayList.get(0)).j();
                    vb8 vb8VarE = ((ca7) fk6Var.y).e(fk6Var, (vb8) arrayList.get(1));
                    na8 na8Var = (na8) zu4Var.z;
                    Object objO = oc8.O(vb8VarE);
                    HashMap map3 = na8Var.c;
                    if (objO == null) {
                        map3.remove(strJ2);
                        return vb8VarE;
                    }
                    map3.put(strJ2, na8.b(map3.get(strJ2), objO, strJ2));
                    return vb8VarE;
                }
                break;
            case 1570616835:
                if (str.equals("setEventName")) {
                    oc8.G("setEventName", 1, arrayList);
                    vb8 vb8VarE2 = ((ca7) fk6Var.y).e(fk6Var, (vb8) arrayList.get(0));
                    if (vb8.p.equals(vb8VarE2) || vb8.q.equals(vb8VarE2)) {
                        p70.s("Illegal event name");
                        return null;
                    }
                    ((na8) zu4Var.z).a = vb8VarE2.j();
                    return new ac8(vb8VarE2.j());
                }
                break;
        }
        return super.h(str, fk6Var, arrayList);
    }
}
