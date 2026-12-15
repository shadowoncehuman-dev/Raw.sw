package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o93 {
    public final e66 a;
    public final n93 b;
    public final bu0 c = new bu0();
    public final ml d;

    public o93(e66 e66Var) {
        this.a = e66Var;
        this.b = new n93(e66Var, this, 0);
        this.d = new ml(e66Var, 6);
    }

    public final void a(String str, String str2) {
        str2.getClass();
        e66 e66Var = this.a;
        e66Var.b();
        ml mlVar = this.d;
        aj2 aj2VarA = mlVar.a();
        aj2VarA.u(1, str);
        aj2VarA.u(2, str2);
        try {
            e66Var.c();
            try {
                aj2VarA.i();
                e66Var.u();
                e66Var.h();
                mlVar.d(aj2VarA);
            } catch (Throwable th) {
                e66Var.h();
                throw th;
            }
        } catch (Throwable th2) {
            mlVar.d(aj2VarA);
            throw th2;
        }
    }

    public final void b(List list) {
        ArrayList arrayList = new ArrayList(il0.j0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((m93) it.next()).x);
        }
        e66 e66Var = this.a;
        e66Var.b();
        StringBuilder sb = new StringBuilder();
        sb.append("DELETE FROM json_data WHERE `key` IN (");
        hl0.e(arrayList.size(), sb);
        sb.append(")");
        String string = sb.toString();
        e66Var.a();
        e66Var.b();
        aj2 aj2VarP = e66Var.k().V().p(string);
        Iterator it2 = arrayList.iterator();
        int i = 1;
        while (it2.hasNext()) {
            aj2VarP.u(i, (String) it2.next());
            i++;
        }
        e66Var.c();
        try {
            aj2VarP.i();
            e66Var.u();
        } finally {
            e66Var.h();
        }
    }

    public final void c(p93 p93Var) {
        e66 e66Var = this.a;
        e66Var.b();
        e66Var.c();
        try {
            this.b.f(p93Var);
            e66Var.u();
        } finally {
            e66Var.h();
        }
    }

    public final String d(m93 m93Var, String str) {
        str.getClass();
        String str2 = m93Var.x;
        TreeMap treeMap = i66.F;
        i66 i66VarC = j93.c(2, "SELECT * FROM json_data WHERE `key` = ? AND scope_key = ? ORDER BY last_updated DESC LIMIT 1;");
        i66VarC.u(1, str2);
        i66VarC.u(2, str);
        e66 e66Var = this.a;
        e66Var.b();
        Cursor cursorZ = g07.z(e66Var, i66VarC);
        try {
            int iN = f66.n(cursorZ, "key");
            int iN2 = f66.n(cursorZ, "value");
            int iN3 = f66.n(cursorZ, "last_updated");
            int iN4 = f66.n(cursorZ, "scope_key");
            int iN5 = f66.n(cursorZ, "id");
            ArrayList arrayList = new ArrayList(cursorZ.getCount());
            while (true) {
                Long lValueOf = null;
                if (!cursorZ.moveToNext()) {
                    cursorZ.close();
                    i66VarC.p();
                    if (arrayList.isEmpty()) {
                        return null;
                    }
                    return ((p93) arrayList.get(0)).b;
                }
                String string = cursorZ.getString(iN);
                string.getClass();
                String string2 = cursorZ.getString(iN2);
                string2.getClass();
                if (!cursorZ.isNull(iN3)) {
                    lValueOf = Long.valueOf(cursorZ.getLong(iN3));
                }
                this.c.getClass();
                Date dateE = bu0.e(lValueOf);
                if (dateE == null) {
                    throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
                }
                String string3 = cursorZ.getString(iN4);
                string3.getClass();
                p93 p93Var = new p93(string, string2, dateE, string3);
                p93Var.e = cursorZ.getLong(iN5);
                arrayList.add(p93Var);
            }
        } catch (Throwable th) {
            cursorZ.close();
            i66VarC.p();
            throw th;
        }
    }

    public final void e(LinkedHashMap linkedHashMap, String str) {
        str.getClass();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            a(((m93) entry.getKey()).x, str);
            c(new p93(((m93) entry.getKey()).x, (String) entry.getValue(), new Date(), str));
        }
    }
}
