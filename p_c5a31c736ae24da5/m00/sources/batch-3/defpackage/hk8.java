package defpackage;

import expo.modules.notifications.service.NotificationsService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hk8 extends jb8 {
    public final Object A;
    public final /* synthetic */ int z = 2;

    public hk8(ax5 ax5Var) {
        super("internal.logger");
        this.A = ax5Var;
        this.y.put("log", new jr8(this, false, true));
        this.y.put("silent", new sm8("silent", 1));
        ((jb8) this.y.get("silent")).f("log", new jr8(this, true, true));
        this.y.put("unmonitored", new sm8("unmonitored", 2));
        ((jb8) this.y.get("unmonitored")).f("log", new jr8(this, false, false));
    }

    @Override // defpackage.jb8
    public final vb8 e(fk6 fk6Var, List list) {
        TreeMap treeMap;
        int i = this.z;
        String str = this.x;
        bc8 bc8Var = vb8.p;
        Object obj = this.A;
        String str2 = null;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                oc8.G(str, 3, list);
                String strJ = ((ca7) fk6Var.y).e(fk6Var, (vb8) list.get(0)).j();
                vb8 vb8Var = (vb8) list.get(1);
                ca7 ca7Var = (ca7) fk6Var.y;
                long jN = (long) oc8.N(ca7Var.e(fk6Var, vb8Var).g().doubleValue());
                vb8 vb8VarE = ca7Var.e(fk6Var, (vb8) list.get(2));
                HashMap mapP = vb8VarE instanceof pb8 ? oc8.P((pb8) vb8VarE) : new HashMap();
                zu4 zu4Var = (zu4) obj;
                zu4Var.getClass();
                HashMap map = new HashMap();
                for (String str3 : mapP.keySet()) {
                    HashMap map2 = ((na8) zu4Var.y).c;
                    map.put(str3, na8.b(map2.containsKey(str3) ? map2.get(str3) : null, mapP.get(str3), str3));
                }
                ((ArrayList) zu4Var.A).add(new na8(strJ, jN, map));
                return bc8Var;
            case NotificationsService.ERROR_CODE /* 1 */:
                oc8.G("getValue", 2, list);
                vb8 vb8VarE2 = ((ca7) fk6Var.y).e(fk6Var, (vb8) list.get(0));
                vb8 vb8VarE3 = ((ca7) fk6Var.y).e(fk6Var, (vb8) list.get(1));
                String strJ2 = vb8VarE2.j();
                p07 p07Var = (p07) obj;
                Map map3 = (Map) ((ai8) p07Var.y).B.get((String) p07Var.x);
                if (map3 != null && map3.containsKey(strJ2)) {
                    str2 = (String) map3.get(strJ2);
                }
                return str2 != null ? new ac8(str2) : vb8VarE3;
            case 2:
                return bc8Var;
            case 3:
                try {
                    return vj8.C(((vh8) obj).call());
                } catch (Exception unused) {
                    return bc8Var;
                }
            default:
                oc8.G(str, 3, list);
                ((ca7) fk6Var.y).e(fk6Var, (vb8) list.get(0)).j();
                vb8 vb8Var2 = (vb8) list.get(1);
                ca7 ca7Var2 = (ca7) fk6Var.y;
                vb8 vb8VarE4 = ca7Var2.e(fk6Var, vb8Var2);
                if (vb8VarE4 instanceof tb8) {
                    vb8 vb8VarE5 = ca7Var2.e(fk6Var, (vb8) list.get(2));
                    if (vb8VarE5 instanceof pb8) {
                        pb8 pb8Var = (pb8) vb8VarE5;
                        HashMap map4 = pb8Var.x;
                        if (map4.containsKey(NotificationsService.EVENT_TYPE_KEY)) {
                            String strJ3 = pb8Var.a(NotificationsService.EVENT_TYPE_KEY).j();
                            int iM = map4.containsKey("priority") ? oc8.M(pb8Var.a("priority").g().doubleValue()) : 1000;
                            hv7 hv7Var = (hv7) obj;
                            tb8 tb8Var = (tb8) vb8VarE4;
                            hv7Var.getClass();
                            if ("create".equals(strJ3)) {
                                treeMap = (TreeMap) hv7Var.y;
                            } else if ("edit".equals(strJ3)) {
                                treeMap = (TreeMap) hv7Var.x;
                            } else {
                                a66.m("Unknown callback type: ".concat(String.valueOf(strJ3)));
                            }
                            if (treeMap.containsKey(Integer.valueOf(iM))) {
                                iM = ((Integer) treeMap.lastKey()).intValue() + 1;
                            }
                            treeMap.put(Integer.valueOf(iM), tb8Var);
                            return bc8Var;
                        }
                        p70.s("Undefined rule type");
                    } else {
                        p70.s("Invalid callback params");
                    }
                } else {
                    p70.s("Invalid callback type");
                }
                return null;
        }
    }

    public hk8(zu4 zu4Var) {
        super("internal.eventLogger");
        this.A = zu4Var;
    }

    public hk8(hv7 hv7Var) {
        super("internal.registerCallback");
        this.A = hv7Var;
    }

    public hk8(vh8 vh8Var) {
        super("internal.appMetadata");
        this.A = vh8Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hk8(sm8 sm8Var, p07 p07Var) {
        super("getValue");
        this.A = p07Var;
    }
}
