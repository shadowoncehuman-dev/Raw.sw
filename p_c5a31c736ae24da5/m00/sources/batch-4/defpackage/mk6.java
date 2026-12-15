package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mk6 {
    public final e66 a;
    public final uw0 b = new uw0(3);

    public mk6(e66 e66Var) {
        this.a = e66Var;
    }

    public final void a(w76 w76Var, ok okVar) {
        List list;
        kk kkVar = (kk) okVar.keySet();
        ok okVar2 = kkVar.x;
        if (okVar2.isEmpty()) {
            return;
        }
        if (((np6) okVar).z > 999) {
            to.z(okVar, new lk6(this, w76Var, 1));
            return;
        }
        StringBuilder sbM = bv0.m("SELECT `id`,`sessionId`,`payload`,`createdAt` FROM `crash_reports` WHERE `sessionId` IN (");
        hl0.e(((np6) okVar2).z, sbM);
        sbM.append(")");
        j86 j86VarB0 = w76Var.B0(sbM.toString());
        Iterator it = kkVar.iterator();
        int i = 1;
        while (true) {
            jk jkVar = (jk) it;
            if (!jkVar.hasNext()) {
                try {
                    break;
                } finally {
                    j86VarB0.close();
                }
            } else {
                j86VarB0.N(i, (String) jkVar.next());
                i++;
            }
        }
        j86VarB0.getClass();
        int i2 = qs5.i(j86VarB0, "sessionId");
        if (i2 == -1) {
            return;
        }
        while (j86VarB0.v0()) {
            String strD0 = null;
            String strD1 = j86VarB0.isNull(i2) ? null : j86VarB0.d0(i2);
            if (strD1 != null && (list = (List) okVar.get(strD1)) != null) {
                String strD2 = j86VarB0.d0(0);
                if (!j86VarB0.isNull(1)) {
                    strD0 = j86VarB0.d0(1);
                }
                list.add(new ww0(strD2, strD0, j86VarB0.d0(2), j86VarB0.d0(3)));
            }
        }
    }

    public final void b(w76 w76Var, ok okVar) {
        kk kkVar = (kk) okVar.keySet();
        ok okVar2 = kkVar.x;
        if (okVar2.isEmpty()) {
            return;
        }
        int i = 2;
        if (((np6) okVar).z > 999) {
            to.z(okVar, new lk6(this, w76Var, 2));
            return;
        }
        StringBuilder sbM = bv0.m("SELECT `id`,`sessionId`,`timestamp`,`name`,`body`,`severity`,`attributes`,`droppedAttributesCount` FROM `logs` WHERE `sessionId` IN (");
        hl0.e(((np6) okVar2).z, sbM);
        sbM.append(")");
        j86 j86VarB0 = w76Var.B0(sbM.toString());
        Iterator it = kkVar.iterator();
        int i2 = 1;
        while (true) {
            jk jkVar = (jk) it;
            if (!jkVar.hasNext()) {
                try {
                    break;
                } finally {
                    j86VarB0.close();
                }
            } else {
                j86VarB0.N(i2, (String) jkVar.next());
                i2++;
            }
        }
        j86VarB0.getClass();
        int i3 = qs5.i(j86VarB0, "sessionId");
        if (i3 == -1) {
            return;
        }
        while (j86VarB0.v0()) {
            List list = (List) okVar.get(j86VarB0.d0(i3));
            if (list != null) {
                list.add(new ex3(j86VarB0.getLong(0), j86VarB0.d0(1), j86VarB0.d0(i), j86VarB0.d0(3), j86VarB0.isNull(4) ? null : j86VarB0.d0(4), j86VarB0.d0(5), j86VarB0.isNull(6) ? null : j86VarB0.d0(6), (int) j86VarB0.getLong(7)));
                i = 2;
            }
        }
    }

    public final void c(w76 w76Var, ok okVar) {
        kk kkVar = (kk) okVar.keySet();
        ok okVar2 = kkVar.x;
        if (okVar2.isEmpty()) {
            return;
        }
        if (((np6) okVar).z > 999) {
            to.z(okVar, new lk6(this, w76Var, 0));
            return;
        }
        StringBuilder sbM = bv0.m("SELECT `id`,`sessionId`,`timestamp`,`category`,`name`,`value`,`routeName`,`updateId`,`params` FROM `metrics` WHERE `sessionId` IN (");
        hl0.e(((np6) okVar2).z, sbM);
        sbM.append(")");
        j86 j86VarB0 = w76Var.B0(sbM.toString());
        Iterator it = kkVar.iterator();
        int i = 1;
        while (true) {
            jk jkVar = (jk) it;
            if (!jkVar.hasNext()) {
                try {
                    break;
                } finally {
                    j86VarB0.close();
                }
            } else {
                j86VarB0.N(i, (String) jkVar.next());
                i++;
            }
        }
        j86VarB0.getClass();
        int i2 = qs5.i(j86VarB0, "sessionId");
        if (i2 == -1) {
            return;
        }
        while (j86VarB0.v0()) {
            List list = (List) okVar.get(j86VarB0.d0(i2));
            if (list != null) {
                list.add(new zd4(j86VarB0.getLong(0), j86VarB0.d0(1), j86VarB0.d0(2), j86VarB0.d0(3), j86VarB0.d0(4), j86VarB0.getDouble(5), j86VarB0.isNull(6) ? null : j86VarB0.d0(6), j86VarB0.isNull(7) ? null : j86VarB0.d0(7), j86VarB0.isNull(8) ? null : j86VarB0.d0(8)));
            }
        }
    }
}
