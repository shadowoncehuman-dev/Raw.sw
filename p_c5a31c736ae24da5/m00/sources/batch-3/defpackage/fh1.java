package defpackage;

import android.database.Cursor;
import androidx.work.impl.WorkDatabase_Impl;
import expo.modules.notifications.service.NotificationsService;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class fh1 {
    public static final String a = fa2.r("DiagnosticsWrkr");

    public static final String a(s58 s58Var, d68 d68Var, r57 r57Var, ArrayList arrayList) throws IOException {
        String str;
        StringBuilder sb = new StringBuilder("\n Id \t Class Name\t Job Id\t State\t Unique Name\t Tags\t");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            y58 y58Var = (y58) it.next();
            m58 m58VarR = hm5.R(y58Var);
            String str2 = y58Var.a;
            q57 q57VarF = r57Var.F(m58VarR);
            Integer numValueOf = q57VarF != null ? Integer.valueOf(q57VarF.c) : null;
            WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) s58Var.y;
            TreeMap treeMap = i66.F;
            i66 i66VarC = j93.c(1, "SELECT name FROM workname WHERE work_spec_id=?");
            if (str2 == null) {
                i66VarC.k(1);
            } else {
                i66VarC.u(1, str2);
            }
            workDatabase_Impl.b();
            Cursor cursorZ = g07.z(workDatabase_Impl, i66VarC);
            try {
                ArrayList arrayList2 = new ArrayList(cursorZ.getCount());
                while (cursorZ.moveToNext()) {
                    arrayList2.add(cursorZ.isNull(0) ? null : cursorZ.getString(0));
                }
                cursorZ.close();
                i66VarC.p();
                String strH0 = gl0.H0(arrayList2, ",", null, null, null, 62);
                String strH1 = gl0.H0(d68Var.v(str2), ",", null, null, null, 62);
                StringBuilder sbN = bv0.n("\n", str2, "\t ");
                sbN.append(y58Var.c);
                sbN.append("\t ");
                sbN.append(numValueOf);
                sbN.append("\t ");
                switch (y58Var.b) {
                    case NotificationsService.ERROR_CODE /* 1 */:
                        str = "ENQUEUED";
                        break;
                    case 2:
                        str = "RUNNING";
                        break;
                    case 3:
                        str = "SUCCEEDED";
                        break;
                    case 4:
                        str = "FAILED";
                        break;
                    case 5:
                        str = "BLOCKED";
                        break;
                    case 6:
                        str = "CANCELLED";
                        break;
                    default:
                        throw null;
                }
                sbN.append(str);
                sbN.append("\t ");
                sbN.append(strH0);
                sbN.append("\t ");
                sbN.append(strH1);
                sbN.append('\t');
                sb.append(sbN.toString());
            } catch (Throwable th) {
                cursorZ.close();
                i66VarC.p();
                throw th;
            }
        }
        return sb.toString();
    }
}
