package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nl {
    public final e66 a;
    public final kl b;
    public final bu0 c = new bu0();
    public final kl d;
    public final ll e;
    public final ml f;
    public final ml g;
    public final ml h;
    public final ml i;
    public final ml j;
    public final ml k;

    public nl(e66 e66Var) {
        this.a = e66Var;
        this.b = new kl(e66Var, this, 0);
        this.d = new kl(e66Var, this, 1);
        this.e = new ll(e66Var, this, 0);
        this.f = new ml(e66Var, 0);
        this.g = new ml(e66Var, 1);
        this.h = new ml(e66Var, 2);
        this.i = new ml(e66Var, 3);
        this.j = new ml(e66Var, 4);
        this.k = new ml(e66Var, 5);
    }

    public final boolean a(rn7 rn7Var, ql qlVar, boolean z) {
        boolean z2;
        rn7Var.getClass();
        e66 e66Var = this.a;
        e66Var.c();
        try {
            UUID uuid = rn7Var.a;
            ql qlVarE = e(qlVar.a);
            if (qlVarE == null) {
                z2 = false;
            } else {
                long j = qlVarE.c;
                nn7 nn7Var = new nn7();
                nn7Var.a = uuid;
                nn7Var.b = j;
                d(nn7Var);
                if (z) {
                    f(j, uuid);
                }
                z2 = true;
            }
            e66Var.u();
            return z2;
        } finally {
            e66Var.h();
        }
    }

    public final ArrayList b() throws Throwable {
        Throwable th;
        i66 i66Var;
        e66 e66Var = this.a;
        e66Var.b();
        ml mlVar = this.g;
        aj2 aj2VarA = mlVar.a();
        try {
            e66Var.c();
            try {
                aj2VarA.i();
                e66Var.u();
                e66Var.h();
                mlVar.d(aj2VarA);
                e66Var.b();
                ml mlVar2 = this.h;
                aj2 aj2VarA2 = mlVar2.a();
                try {
                    e66Var.c();
                    try {
                        aj2VarA2.i();
                        e66Var.u();
                        e66Var.h();
                        mlVar2.d(aj2VarA2);
                        e66Var.b();
                        ml mlVar3 = this.i;
                        aj2 aj2VarA3 = mlVar3.a();
                        try {
                            e66Var.c();
                            try {
                                aj2VarA3.i();
                                e66Var.u();
                                e66Var.h();
                                mlVar3.d(aj2VarA3);
                                e66Var.b();
                                ml mlVar4 = this.j;
                                aj2 aj2VarA4 = mlVar4.a();
                                try {
                                    e66Var.c();
                                    try {
                                        aj2VarA4.i();
                                        e66Var.u();
                                        e66Var.h();
                                        mlVar4.d(aj2VarA4);
                                        bu0 bu0Var = this.c;
                                        TreeMap treeMap = i66.F;
                                        i66 i66VarC = j93.c(0, "SELECT * FROM assets WHERE marked_for_deletion = 1;");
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
                                            i66Var = i66VarC;
                                            try {
                                                int iN13 = f66.n(cursorZ, "marked_for_deletion");
                                                ArrayList arrayList = new ArrayList(cursorZ.getCount());
                                                while (cursorZ.moveToNext()) {
                                                    int i = iN2;
                                                    ql qlVar = new ql(cursorZ.isNull(iN) ? null : cursorZ.getString(iN), cursorZ.isNull(iN2) ? null : cursorZ.getString(iN2));
                                                    ArrayList arrayList2 = arrayList;
                                                    int i2 = iN12;
                                                    qlVar.c = cursorZ.getLong(iN3);
                                                    String string = cursorZ.isNull(iN4) ? null : cursorZ.getString(iN4);
                                                    bu0Var.getClass();
                                                    qlVar.d = bu0.i(string);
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
                                                    if (cursorZ.isNull(i2)) {
                                                        qlVar.k = null;
                                                    } else {
                                                        qlVar.k = cursorZ.getString(i2);
                                                    }
                                                    int i3 = iN13;
                                                    qlVar.l = cursorZ.getInt(i3) != 0;
                                                    arrayList2.add(qlVar);
                                                    iN13 = i3;
                                                    iN12 = i2;
                                                    arrayList = arrayList2;
                                                    iN2 = i;
                                                    iN = iN;
                                                }
                                                ArrayList arrayList3 = arrayList;
                                                cursorZ.close();
                                                i66Var.p();
                                                e66Var.b();
                                                ml mlVar5 = this.k;
                                                aj2 aj2VarA5 = mlVar5.a();
                                                try {
                                                    e66Var.c();
                                                    try {
                                                        aj2VarA5.i();
                                                        e66Var.u();
                                                        e66Var.h();
                                                        mlVar5.d(aj2VarA5);
                                                        return arrayList3;
                                                    } catch (Throwable th2) {
                                                        e66Var.h();
                                                        throw th2;
                                                    }
                                                } catch (Throwable th3) {
                                                    mlVar5.d(aj2VarA5);
                                                    throw th3;
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                                cursorZ.close();
                                                i66Var.p();
                                                throw th;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            i66Var = i66VarC;
                                        }
                                    } catch (Throwable th6) {
                                        e66Var.h();
                                        throw th6;
                                    }
                                } catch (Throwable th7) {
                                    mlVar4.d(aj2VarA4);
                                    throw th7;
                                }
                            } catch (Throwable th8) {
                                e66Var.h();
                                throw th8;
                            }
                        } catch (Throwable th9) {
                            mlVar3.d(aj2VarA3);
                            throw th9;
                        }
                    } catch (Throwable th10) {
                        e66Var.h();
                        throw th10;
                    }
                } catch (Throwable th11) {
                    mlVar2.d(aj2VarA2);
                    throw th11;
                }
            } catch (Throwable th12) {
                e66Var.h();
                throw th12;
            }
        } catch (Throwable th13) {
            mlVar.d(aj2VarA);
            throw th13;
        }
    }

    public final void c(List list, rn7 rn7Var) {
        list.getClass();
        rn7Var.getClass();
        UUID uuid = rn7Var.a;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ql qlVar = (ql) it.next();
            if (!a(rn7Var, qlVar, qlVar.m)) {
                e66 e66Var = this.a;
                e66Var.b();
                e66Var.c();
                try {
                    kl klVar = this.b;
                    aj2 aj2VarA = klVar.a();
                    try {
                        klVar.e(aj2VarA, qlVar);
                        long jE = aj2VarA.e();
                        klVar.d(aj2VarA);
                        e66Var.u();
                        e66Var.h();
                        nn7 nn7Var = new nn7();
                        nn7Var.a = uuid;
                        nn7Var.b = jE;
                        d(nn7Var);
                        if (qlVar.m) {
                            f(jE, uuid);
                        }
                    } catch (Throwable th) {
                        klVar.d(aj2VarA);
                        throw th;
                    }
                } catch (Throwable th2) {
                    e66Var.h();
                    throw th2;
                }
            }
        }
    }

    public final void d(nn7 nn7Var) {
        e66 e66Var = this.a;
        e66Var.b();
        e66Var.c();
        try {
            this.d.f(nn7Var);
            e66Var.u();
        } finally {
            e66Var.h();
        }
    }

    public final ql e(String str) throws Throwable {
        Throwable th;
        i66 i66Var;
        bu0 bu0Var = this.c;
        TreeMap treeMap = i66.F;
        i66 i66VarC = j93.c(1, "SELECT * FROM assets WHERE `key` = ? LIMIT 1;");
        if (str == null) {
            i66VarC.k(1);
        } else {
            i66VarC.u(1, str);
        }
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
            i66Var = i66VarC;
            try {
                int iN13 = f66.n(cursorZ, "marked_for_deletion");
                ArrayList arrayList = new ArrayList(cursorZ.getCount());
                while (cursorZ.moveToNext()) {
                    int i = iN2;
                    ql qlVar = new ql(cursorZ.isNull(iN) ? null : cursorZ.getString(iN), cursorZ.isNull(iN2) ? null : cursorZ.getString(iN2));
                    ArrayList arrayList2 = arrayList;
                    qlVar.c = cursorZ.getLong(iN3);
                    String string = cursorZ.isNull(iN4) ? null : cursorZ.getString(iN4);
                    bu0Var.getClass();
                    qlVar.d = bu0.i(string);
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
                    int i2 = iN13;
                    qlVar.l = cursorZ.getInt(i2) != 0;
                    arrayList2.add(qlVar);
                    arrayList = arrayList2;
                    iN13 = i2;
                    iN2 = i;
                    iN = iN;
                }
                cursorZ.close();
                i66Var.p();
                ql qlVar2 = (ql) gl0.D0(arrayList);
                if (qlVar2 == null) {
                    return null;
                }
                String str2 = qlVar2.i;
                if (str2 != null) {
                    ra raVarV = vj8.v(str2);
                    String str3 = raVarV.a;
                    String str4 = raVarV.b;
                    String str5 = raVarV.c;
                    qlVar2.n = str3;
                    qlVar2.p = str4;
                    qlVar2.o = str5;
                }
                return qlVar2;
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

    public final void f(long j, UUID uuid) {
        e66 e66Var = this.a;
        e66Var.b();
        ml mlVar = this.f;
        aj2 aj2VarA = mlVar.a();
        aj2VarA.h(1, j);
        this.c.getClass();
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

    public final void g(ql qlVar) {
        qlVar.getClass();
        e66 e66Var = this.a;
        e66Var.b();
        e66Var.c();
        try {
            ll llVar = this.e;
            aj2 aj2VarA = llVar.a();
            try {
                llVar.e(aj2VarA, qlVar);
                aj2VarA.i();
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
}
