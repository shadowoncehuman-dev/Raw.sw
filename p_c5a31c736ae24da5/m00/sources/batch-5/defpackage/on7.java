package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.TreeMap;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class on7 {
    public final e66 a;
    public final n93 b;
    public final bu0 c = new bu0();
    public final ll d;
    public final ml e;
    public final ml f;
    public final ml g;
    public final ml h;
    public final ml i;
    public final ml j;
    public final ml k;

    public on7(e66 e66Var) {
        this.a = e66Var;
        this.b = new n93(e66Var, this, 1);
        this.d = new ll(e66Var, this, 1);
        this.e = new ml(e66Var, 9);
        this.f = new ml(e66Var, 10);
        this.g = new ml(e66Var, 11);
        this.h = new ml(e66Var, 12);
        this.i = new ml(e66Var, 13);
        this.j = new ml(e66Var, 14);
        this.k = new ml(e66Var, 15);
    }

    public final void a(ArrayList arrayList) {
        e66 e66Var = this.a;
        e66Var.b();
        e66Var.c();
        try {
            ll llVar = this.d;
            llVar.getClass();
            aj2 aj2VarA = llVar.a();
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    llVar.e(aj2VarA, it.next());
                    aj2VarA.i();
                }
                llVar.d(aj2VarA);
                e66Var.u();
                e66Var.h();
            } catch (Throwable th) {
                llVar.d(aj2VarA);
                throw th;
            }
        } catch (Throwable th2) {
            e66Var.h();
            throw th2;
        }
    }

    public final void b(rn7 rn7Var) {
        rn7Var.getClass();
        e66 e66Var = this.a;
        e66Var.b();
        e66Var.c();
        try {
            this.b.f(rn7Var);
            e66Var.u();
        } finally {
            e66Var.h();
        }
    }

    public final ArrayList c() throws Throwable {
        Throwable th;
        i66 i66Var;
        bu0 bu0Var = this.c;
        TreeMap treeMap = i66.F;
        i66 i66VarC = j93.c(0, "SELECT * FROM updates;");
        e66 e66Var = this.a;
        e66Var.b();
        Cursor cursorZ = g07.z(e66Var, i66VarC);
        try {
            int iN = f66.n(cursorZ, "id");
            int iN2 = f66.n(cursorZ, "commit_time");
            int iN3 = f66.n(cursorZ, "runtime_version");
            int iN4 = f66.n(cursorZ, "scope_key");
            int iN5 = f66.n(cursorZ, "manifest");
            int iN6 = f66.n(cursorZ, "url");
            int iN7 = f66.n(cursorZ, "headers");
            int iN8 = f66.n(cursorZ, "launch_asset_id");
            int iN9 = f66.n(cursorZ, "status");
            int iN10 = f66.n(cursorZ, "keep");
            int iN11 = f66.n(cursorZ, "last_accessed");
            int iN12 = f66.n(cursorZ, "successful_launch_count");
            i66Var = i66VarC;
            try {
                int iN13 = f66.n(cursorZ, "failed_launch_count");
                ArrayList arrayList = new ArrayList(cursorZ.getCount());
                while (cursorZ.moveToNext()) {
                    byte[] blob = cursorZ.getBlob(iN);
                    blob.getClass();
                    bu0Var.getClass();
                    UUID uuidA = bu0.a(blob);
                    int i = iN;
                    Date dateE = bu0.e(cursorZ.isNull(iN2) ? null : Long.valueOf(cursorZ.getLong(iN2)));
                    if (dateE == null) {
                        throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
                    }
                    String string = cursorZ.getString(iN3);
                    string.getClass();
                    String string2 = cursorZ.getString(iN4);
                    string2.getClass();
                    JSONObject jSONObjectG = bu0Var.g(cursorZ.isNull(iN5) ? null : cursorZ.getString(iN5));
                    if (jSONObjectG == null) {
                        throw new IllegalStateException("Expected NON-NULL 'org.json.JSONObject', but it was NULL.");
                    }
                    rn7 rn7Var = new rn7(uuidA, dateE, string, string2, jSONObjectG, bu0.i(cursorZ.isNull(iN6) ? null : cursorZ.getString(iN6)), bu0.h(cursorZ.isNull(iN7) ? null : cursorZ.getString(iN7)));
                    if (cursorZ.isNull(iN8)) {
                        rn7Var.h = null;
                    } else {
                        rn7Var.h = Long.valueOf(cursorZ.getLong(iN8));
                    }
                    rn7Var.i = bu0.c(cursorZ.getInt(iN9));
                    rn7Var.j = cursorZ.getInt(iN10) != 0;
                    Date dateE2 = bu0.e(cursorZ.isNull(iN11) ? null : Long.valueOf(cursorZ.getLong(iN11)));
                    if (dateE2 == null) {
                        throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
                    }
                    rn7Var.k = dateE2;
                    rn7Var.l = cursorZ.getInt(iN12);
                    int i2 = iN13;
                    rn7Var.m = cursorZ.getInt(i2);
                    arrayList.add(rn7Var);
                    iN13 = i2;
                    bu0Var = bu0Var;
                    iN = i;
                }
                cursorZ.close();
                i66Var.p();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursorZ.close();
                i66Var.p();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            i66Var = i66VarC;
        }
    }

    public final ql d(UUID uuid) throws Throwable {
        Throwable th;
        i66 i66Var;
        ql qlVar;
        TreeMap treeMap = i66.F;
        i66 i66VarC = j93.c(1, "SELECT assets.* FROM assets INNER JOIN updates ON updates.launch_asset_id = assets.id WHERE updates.id = ?;");
        bu0 bu0Var = this.c;
        bu0Var.getClass();
        i66VarC.X(bu0.j(uuid), 1);
        e66 e66Var = this.a;
        e66Var.b();
        Cursor cursorZ = g07.z(e66Var, i66VarC);
        try {
            int iN = f66.n(cursorZ, "key");
            int iN2 = f66.n(cursorZ, "type");
            int iN3 = f66.n(cursorZ, "id");
            int iN4 = f66.n(cursorZ, "url");
            int iN5 = f66.n(cursorZ, "headers");
            int iN6 = f66.n(cursorZ, "extra_request_headers");
            int iN7 = f66.n(cursorZ, "metadata");
            int iN8 = f66.n(cursorZ, "download_time");
            int iN9 = f66.n(cursorZ, "relative_path");
            int iN10 = f66.n(cursorZ, "hash");
            int iN11 = f66.n(cursorZ, "hash_type");
            int iN12 = f66.n(cursorZ, "expected_hash");
            int iN13 = f66.n(cursorZ, "marked_for_deletion");
            i66Var = i66VarC;
            if (cursorZ.moveToFirst()) {
                try {
                    qlVar = new ql(cursorZ.isNull(iN) ? null : cursorZ.getString(iN), cursorZ.isNull(iN2) ? null : cursorZ.getString(iN2));
                    qlVar.c = cursorZ.getLong(iN3);
                    qlVar.d = bu0.i(cursorZ.isNull(iN4) ? null : cursorZ.getString(iN4));
                    qlVar.e = bu0Var.g(cursorZ.isNull(iN5) ? null : cursorZ.getString(iN5));
                    qlVar.f = bu0Var.g(cursorZ.isNull(iN6) ? null : cursorZ.getString(iN6));
                    qlVar.g = bu0Var.g(cursorZ.isNull(iN7) ? null : cursorZ.getString(iN7));
                    qlVar.h = bu0.e(cursorZ.isNull(iN8) ? null : Long.valueOf(cursorZ.getLong(iN8)));
                    if (cursorZ.isNull(iN9)) {
                        qlVar.i = null;
                    } else {
                        qlVar.i = cursorZ.getString(iN9);
                    }
                    if (cursorZ.isNull(iN10)) {
                        qlVar.j = null;
                    } else {
                        qlVar.j = cursorZ.getBlob(iN10);
                    }
                    cursorZ.getInt(iN11);
                    if (cursorZ.isNull(iN12)) {
                        qlVar.k = null;
                    } else {
                        qlVar.k = cursorZ.getString(iN12);
                    }
                    qlVar.l = cursorZ.getInt(iN13) != 0;
                } catch (Throwable th2) {
                    th = th2;
                    cursorZ.close();
                    i66Var.p();
                    throw th;
                }
            } else {
                qlVar = null;
            }
            cursorZ.close();
            i66Var.p();
            if (qlVar == null) {
                return null;
            }
            qlVar.m = true;
            return qlVar;
        } catch (Throwable th3) {
            th = th3;
            i66Var = i66VarC;
        }
    }

    public final rn7 e(UUID uuid) throws Throwable {
        Throwable th;
        i66 i66Var;
        TreeMap treeMap = i66.F;
        i66 i66VarC = j93.c(1, "SELECT * FROM updates WHERE id = ?;");
        bu0 bu0Var = this.c;
        bu0Var.getClass();
        i66VarC.X(bu0.j(uuid), 1);
        e66 e66Var = this.a;
        e66Var.b();
        Cursor cursorZ = g07.z(e66Var, i66VarC);
        try {
            int iN = f66.n(cursorZ, "id");
            int iN2 = f66.n(cursorZ, "commit_time");
            int iN3 = f66.n(cursorZ, "runtime_version");
            int iN4 = f66.n(cursorZ, "scope_key");
            int iN5 = f66.n(cursorZ, "manifest");
            int iN6 = f66.n(cursorZ, "url");
            int iN7 = f66.n(cursorZ, "headers");
            int iN8 = f66.n(cursorZ, "launch_asset_id");
            int iN9 = f66.n(cursorZ, "status");
            int iN10 = f66.n(cursorZ, "keep");
            int iN11 = f66.n(cursorZ, "last_accessed");
            int iN12 = f66.n(cursorZ, "successful_launch_count");
            i66Var = i66VarC;
            try {
                int iN13 = f66.n(cursorZ, "failed_launch_count");
                ArrayList arrayList = new ArrayList(cursorZ.getCount());
                while (cursorZ.moveToNext()) {
                    byte[] blob = cursorZ.getBlob(iN);
                    blob.getClass();
                    UUID uuidA = bu0.a(blob);
                    Date dateE = bu0.e(cursorZ.isNull(iN2) ? null : Long.valueOf(cursorZ.getLong(iN2)));
                    if (dateE == null) {
                        throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
                    }
                    String string = cursorZ.getString(iN3);
                    string.getClass();
                    String string2 = cursorZ.getString(iN4);
                    string2.getClass();
                    JSONObject jSONObjectG = bu0Var.g(cursorZ.isNull(iN5) ? null : cursorZ.getString(iN5));
                    if (jSONObjectG == null) {
                        throw new IllegalStateException("Expected NON-NULL 'org.json.JSONObject', but it was NULL.");
                    }
                    rn7 rn7Var = new rn7(uuidA, dateE, string, string2, jSONObjectG, bu0.i(cursorZ.isNull(iN6) ? null : cursorZ.getString(iN6)), bu0.h(cursorZ.isNull(iN7) ? null : cursorZ.getString(iN7)));
                    if (cursorZ.isNull(iN8)) {
                        rn7Var.h = null;
                    } else {
                        rn7Var.h = Long.valueOf(cursorZ.getLong(iN8));
                    }
                    rn7Var.i = bu0.c(cursorZ.getInt(iN9));
                    rn7Var.j = cursorZ.getInt(iN10) != 0;
                    Date dateE2 = bu0.e(cursorZ.isNull(iN11) ? null : Long.valueOf(cursorZ.getLong(iN11)));
                    if (dateE2 == null) {
                        throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
                    }
                    rn7Var.k = dateE2;
                    rn7Var.l = cursorZ.getInt(iN12);
                    int i = iN13;
                    rn7Var.m = cursorZ.getInt(i);
                    arrayList.add(rn7Var);
                    iN13 = i;
                    bu0Var = bu0Var;
                    iN = iN;
                }
                cursorZ.close();
                i66Var.p();
                if (arrayList.isEmpty()) {
                    return null;
                }
                return (rn7) arrayList.get(0);
            } catch (Throwable th2) {
                th = th2;
                cursorZ.close();
                i66Var.p();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            i66Var = i66VarC;
        }
    }

    public final void f(rn7 rn7Var) {
        rn7Var.getClass();
        UUID uuid = rn7Var.a;
        vn7 vn7Var = rn7Var.i;
        vn7 vn7Var2 = vn7.A;
        if (vn7Var != vn7Var2) {
            vn7Var2 = vn7.x;
        }
        e66 e66Var = this.a;
        e66Var.b();
        ml mlVar = this.f;
        aj2 aj2VarA = mlVar.a();
        this.c.getClass();
        aj2VarA.h(1, bu0.f(vn7Var2));
        aj2VarA.X(bu0.j(uuid), 2);
        try {
            e66Var.c();
            try {
                aj2VarA.i();
                e66Var.u();
                e66Var.h();
                mlVar.d(aj2VarA);
                e66Var.b();
                ml mlVar2 = this.e;
                aj2 aj2VarA2 = mlVar2.a();
                aj2VarA2.X(bu0.j(uuid), 1);
                try {
                    e66Var.c();
                    try {
                        aj2VarA2.i();
                        e66Var.u();
                        e66Var.h();
                        mlVar2.d(aj2VarA2);
                    } catch (Throwable th) {
                        e66Var.h();
                        throw th;
                    }
                } catch (Throwable th2) {
                    mlVar2.d(aj2VarA2);
                    throw th2;
                }
            } catch (Throwable th3) {
                e66Var.h();
                throw th3;
            }
        } catch (Throwable th4) {
            mlVar.d(aj2VarA);
            throw th4;
        }
    }

    public final void g(rn7 rn7Var, Date date) {
        rn7Var.getClass();
        rn7Var.b = date;
        UUID uuid = rn7Var.a;
        e66 e66Var = this.a;
        e66Var.b();
        ml mlVar = this.h;
        aj2 aj2VarA = mlVar.a();
        this.c.getClass();
        Long lB = bu0.b(date);
        if (lB == null) {
            aj2VarA.k(1);
        } else {
            aj2VarA.h(1, lB.longValue());
        }
        aj2VarA.X(bu0.j(uuid), 2);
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
}
