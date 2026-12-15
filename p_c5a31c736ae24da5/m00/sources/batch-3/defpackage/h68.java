package defpackage;

import android.content.Context;
import android.database.Cursor;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.TreeMap;
import java.util.UUID;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h68 implements Runnable {
    public static final String O = fa2.r("WorkerWrapper");
    public jt3 A;
    public final fk6 B;
    public final hp0 D;
    public final ck4 E;
    public final sb5 F;
    public final WorkDatabase G;
    public final b68 H;
    public final be1 I;
    public final ArrayList J;
    public String K;
    public final Context x;
    public final String y;
    public final y58 z;
    public it3 C = new ft3();
    public final ol6 L = new ol6();
    public final ol6 M = new ol6();
    public volatile int N = -256;

    public h68(bo0 bo0Var) {
        this.x = (Context) bo0Var.x;
        this.B = (fk6) bo0Var.z;
        this.F = (sb5) bo0Var.y;
        y58 y58Var = (y58) bo0Var.C;
        this.z = y58Var;
        this.y = y58Var.a;
        this.A = null;
        hp0 hp0Var = (hp0) bo0Var.A;
        this.D = hp0Var;
        this.E = (ck4) hp0Var.g;
        WorkDatabase workDatabase = (WorkDatabase) bo0Var.B;
        this.G = workDatabase;
        this.H = workDatabase.B();
        this.I = workDatabase.w();
        this.J = (ArrayList) bo0Var.D;
    }

    public final void a(it3 it3Var) {
        boolean z = it3Var instanceof ht3;
        y58 y58Var = this.z;
        String str = O;
        if (!z) {
            if (it3Var instanceof gt3) {
                fa2.m().p(str, "Worker result RETRY for " + this.K);
                c();
                return;
            }
            fa2.m().p(str, "Worker result FAILURE for " + this.K);
            if (y58Var.c()) {
                d();
                return;
            } else {
                g();
                return;
            }
        }
        fa2.m().p(str, "Worker result SUCCESS for " + this.K);
        if (y58Var.c()) {
            d();
            return;
        }
        be1 be1Var = this.I;
        String str2 = this.y;
        b68 b68Var = this.H;
        WorkDatabase workDatabase = this.G;
        workDatabase.c();
        try {
            b68Var.m(3, str2);
            b68Var.l(str2, ((ht3) this.C).a);
            this.E.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (String str3 : be1Var.o(str2)) {
                if (b68Var.f(str3) == 5 && be1Var.q(str3)) {
                    fa2.m().p(str, "Setting status to enqueued for " + str3);
                    b68Var.m(1, str3);
                    b68Var.k(jCurrentTimeMillis, str3);
                }
            }
            workDatabase.u();
        } finally {
            workDatabase.h();
            e(false);
        }
    }

    public final void b() {
        if (h()) {
            return;
        }
        this.G.c();
        try {
            int iF = this.H.f(this.y);
            t58 t58VarA = this.G.A();
            String str = this.y;
            WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) t58VarA.y;
            workDatabase_Impl.b();
            ml mlVar = (ml) t58VarA.z;
            aj2 aj2VarA = mlVar.a();
            if (str == null) {
                aj2VarA.k(1);
            } else {
                aj2VarA.u(1, str);
            }
            workDatabase_Impl.c();
            try {
                aj2VarA.i();
                workDatabase_Impl.u();
                workDatabase_Impl.h();
                mlVar.d(aj2VarA);
                if (iF == 0) {
                    e(false);
                } else if (iF == 2) {
                    a(this.C);
                } else if (!d37.a(iF)) {
                    this.N = -512;
                    c();
                }
                this.G.u();
                this.G.h();
            } catch (Throwable th) {
                workDatabase_Impl.h();
                mlVar.d(aj2VarA);
                throw th;
            }
        } catch (Throwable th2) {
            this.G.h();
            throw th2;
        }
    }

    public final void c() {
        String str = this.y;
        b68 b68Var = this.H;
        WorkDatabase workDatabase = this.G;
        workDatabase.c();
        try {
            b68Var.m(1, str);
            this.E.getClass();
            b68Var.k(System.currentTimeMillis(), str);
            b68Var.j(this.z.v, str);
            b68Var.i(-1L, str);
            workDatabase.u();
        } finally {
            workDatabase.h();
            e(true);
        }
    }

    public final void d() {
        String str = this.y;
        b68 b68Var = this.H;
        WorkDatabase workDatabase = this.G;
        workDatabase.c();
        try {
            this.E.getClass();
            b68Var.k(System.currentTimeMillis(), str);
            WorkDatabase_Impl workDatabase_Impl = b68Var.a;
            b68Var.m(1, str);
            workDatabase_Impl.b();
            ml mlVar = b68Var.j;
            aj2 aj2VarA = mlVar.a();
            if (str == null) {
                aj2VarA.k(1);
            } else {
                aj2VarA.u(1, str);
            }
            workDatabase_Impl.c();
            try {
                aj2VarA.i();
                workDatabase_Impl.u();
                workDatabase_Impl.h();
                mlVar.d(aj2VarA);
                b68Var.j(this.z.v, str);
                workDatabase_Impl.b();
                ml mlVar2 = b68Var.f;
                aj2 aj2VarA2 = mlVar2.a();
                if (str == null) {
                    aj2VarA2.k(1);
                } else {
                    aj2VarA2.u(1, str);
                }
                workDatabase_Impl.c();
                try {
                    aj2VarA2.i();
                    workDatabase_Impl.u();
                    workDatabase_Impl.h();
                    mlVar2.d(aj2VarA2);
                    b68Var.i(-1L, str);
                    workDatabase.u();
                    workDatabase.h();
                    e(false);
                } catch (Throwable th) {
                    workDatabase_Impl.h();
                    mlVar2.d(aj2VarA2);
                    throw th;
                }
            } catch (Throwable th2) {
                workDatabase_Impl.h();
                mlVar.d(aj2VarA);
                throw th2;
            }
        } catch (Throwable th3) {
            workDatabase.h();
            e(false);
            throw th3;
        }
    }

    public final void e(boolean z) {
        this.G.c();
        try {
            b68 b68VarB = this.G.B();
            b68VarB.getClass();
            TreeMap treeMap = i66.F;
            i66 i66VarC = j93.c(0, "SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1");
            WorkDatabase_Impl workDatabase_Impl = b68VarB.a;
            workDatabase_Impl.b();
            Cursor cursorZ = g07.z(workDatabase_Impl, i66VarC);
            try {
                boolean z2 = cursorZ.moveToFirst() && cursorZ.getInt(0) != 0;
                cursorZ.close();
                i66VarC.p();
                if (!z2) {
                    sz4.a(this.x, RescheduleReceiver.class, false);
                }
                if (z) {
                    this.H.m(1, this.y);
                    this.H.n(this.N, this.y);
                    this.H.i(-1L, this.y);
                }
                this.G.u();
                this.G.h();
                this.L.i(Boolean.valueOf(z));
            } catch (Throwable th) {
                cursorZ.close();
                i66VarC.p();
                throw th;
            }
        } catch (Throwable th2) {
            this.G.h();
            throw th2;
        }
    }

    public final void f() {
        b68 b68Var = this.H;
        String str = this.y;
        int iF = b68Var.f(str);
        String str2 = O;
        if (iF == 2) {
            fa2.m().a(str2, "Status for " + str + " is RUNNING; not doing any work and rescheduling for later execution");
            e(true);
            return;
        }
        fa2 fa2VarM = fa2.m();
        StringBuilder sbN = bv0.n("Status for ", str, " is ");
        sbN.append(d37.q(iF));
        sbN.append(" ; not doing any work");
        fa2VarM.a(str2, sbN.toString());
        e(false);
    }

    public final void g() {
        String str = this.y;
        WorkDatabase workDatabase = this.G;
        workDatabase.c();
        try {
            LinkedList linkedList = new LinkedList();
            linkedList.add(str);
            while (true) {
                boolean zIsEmpty = linkedList.isEmpty();
                b68 b68Var = this.H;
                if (zIsEmpty) {
                    a21 a21Var = ((ft3) this.C).a;
                    b68Var.j(this.z.v, str);
                    b68Var.l(str, a21Var);
                    workDatabase.u();
                    return;
                }
                String str2 = (String) linkedList.remove();
                if (b68Var.f(str2) != 6) {
                    b68Var.m(4, str2);
                }
                linkedList.addAll(this.I.o(str2));
            }
        } finally {
            workDatabase.h();
            e(false);
        }
    }

    public final boolean h() {
        if (this.N == -256) {
            return false;
        }
        fa2.m().a(O, "Work interrupted for " + this.K);
        int iF = this.H.f(this.y);
        if (iF == 0) {
            e(false);
            return true;
        }
        e(!d37.a(iF));
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0093 */
    /* JADX WARN: Code duplicated, block: B:33:0x00a4 */
    /* JADX WARN: Instruction removed from duplicated block: B:33:0x00a4, please report this as an issue */
    @Override // java.lang.Runnable
    public final void run() {
        h53 h53Var;
        a21 a21VarA;
        StringBuilder sb = new StringBuilder("Work [ id=");
        String str = this.y;
        sb.append(str);
        sb.append(", tags={ ");
        ArrayList<String> arrayList = this.J;
        boolean z = true;
        boolean z2 = true;
        for (String str2 : arrayList) {
            if (z2) {
                z2 = false;
            } else {
                sb.append(", ");
            }
            sb.append(str2);
        }
        sb.append(" } ]");
        this.K = sb.toString();
        y58 y58Var = this.z;
        if (h()) {
            return;
        }
        WorkDatabase workDatabase = this.G;
        workDatabase.c();
        try {
            int i = y58Var.b;
            String str3 = y58Var.d;
            String str4 = y58Var.c;
            String str5 = O;
            if (i != 1) {
                f();
                workDatabase.u();
                fa2.m().a(str5, str4 + " is not in ENQUEUED state. Nothing more to do");
                workDatabase.h();
                return;
            }
            if (y58Var.c()) {
                this.E.getClass();
                if (System.currentTimeMillis() < y58Var.a()) {
                    fa2.m().a(str5, "Delaying execution for " + str4 + " because it is being executed before schedule.");
                    e(true);
                    workDatabase.u();
                    workDatabase.h();
                    return;
                }
            } else if (y58Var.b == 1 && y58Var.k > 0) {
                this.E.getClass();
                if (System.currentTimeMillis() < y58Var.a()) {
                    fa2.m().a(str5, "Delaying execution for " + str4 + " because it is being executed before schedule.");
                    e(true);
                    workDatabase.u();
                    workDatabase.h();
                    return;
                }
            }
            workDatabase.u();
            workDatabase.h();
            boolean zC = y58Var.c();
            b68 b68Var = this.H;
            hp0 hp0Var = this.D;
            if (zC) {
                a21VarA = y58Var.e;
            } else {
                ((wo4) hp0Var.i).getClass();
                str3.getClass();
                String str6 = i53.a;
                try {
                    Object objNewInstance = Class.forName(str3).getDeclaredConstructor(null).newInstance(null);
                    objNewInstance.getClass();
                    h53Var = (h53) objNewInstance;
                } catch (Exception e) {
                    fa2.m().l(i53.a, "Trouble instantiating ".concat(str3), e);
                    h53Var = null;
                }
                if (h53Var == null) {
                    fa2.m().k(str5, "Could not create Input Merger ".concat(str3));
                    g();
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(y58Var.e);
                WorkDatabase_Impl workDatabase_Impl = b68Var.a;
                TreeMap treeMap = i66.F;
                i66 i66VarC = j93.c(1, "SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)");
                if (str == null) {
                    i66VarC.k(1);
                } else {
                    i66VarC.u(1, str);
                }
                workDatabase_Impl.b();
                Cursor cursorZ = g07.z(workDatabase_Impl, i66VarC);
                try {
                    ArrayList arrayList3 = new ArrayList(cursorZ.getCount());
                    while (cursorZ.moveToNext()) {
                        arrayList3.add(a21.a(cursorZ.isNull(0) ? null : cursorZ.getBlob(0)));
                    }
                    cursorZ.close();
                    i66VarC.p();
                    arrayList2.addAll(arrayList3);
                    a21VarA = h53Var.a(arrayList2);
                } catch (Throwable th) {
                    cursorZ.close();
                    i66VarC.p();
                    throw th;
                }
            }
            UUID uuidFromString = UUID.fromString(str);
            ExecutorService executorService = (ExecutorService) hp0Var.e;
            g68 g68Var = (g68) hp0Var.h;
            sb5 sb5Var = this.F;
            fk6 fk6Var = this.B;
            l58 l58Var = new l58(workDatabase, sb5Var, fk6Var);
            WorkerParameters workerParameters = new WorkerParameters();
            workerParameters.a = uuidFromString;
            workerParameters.b = a21VarA;
            new HashSet(arrayList);
            workerParameters.c = executorService;
            workerParameters.d = fk6Var;
            workerParameters.e = g68Var;
            if (this.A == null) {
                g68Var.getClass();
                this.A = g68.a(this.x, str4, workerParameters);
            }
            jt3 jt3Var = this.A;
            if (jt3Var == null) {
                fa2.m().k(str5, "Could not create Worker " + str4);
                g();
                return;
            }
            if (jt3Var.A) {
                fa2.m().k(str5, "Received an already-used Worker " + str4 + "; Worker Factory should return new instances");
                g();
                return;
            }
            jt3Var.A = true;
            workDatabase.c();
            try {
                if (b68Var.f(str) == 1) {
                    b68Var.m(2, str);
                    WorkDatabase_Impl workDatabase_Impl2 = b68Var.a;
                    workDatabase_Impl2.b();
                    a68 a68Var = b68Var.i;
                    aj2 aj2VarA = a68Var.a();
                    if (str == null) {
                        aj2VarA.k(1);
                    } else {
                        aj2VarA.u(1, str);
                    }
                    workDatabase_Impl2.c();
                    try {
                        aj2VarA.i();
                        workDatabase_Impl2.u();
                        workDatabase_Impl2.h();
                        a68Var.d(aj2VarA);
                        b68Var.n(-256, str);
                    } catch (Throwable th2) {
                        workDatabase_Impl2.h();
                        a68Var.d(aj2VarA);
                        throw th2;
                    }
                } else {
                    z = false;
                }
                workDatabase.u();
                workDatabase.h();
                if (!z) {
                    f();
                    return;
                }
                if (h()) {
                    return;
                }
                k58 k58Var = new k58(this.x, this.z, this.A, l58Var, this.B);
                ((h30) fk6Var.A).execute(k58Var);
                ol6 ol6Var = k58Var.x;
                wp5 wp5Var = new wp5(this, 21, ol6Var);
                af8 af8Var = new af8(9);
                ol6 ol6Var2 = this.M;
                ol6Var2.h(wp5Var, af8Var);
                ol6Var.h(new jl2(this, ol6Var, 26, false), (h30) fk6Var.A);
                ol6Var2.h(new jl2(this, this.K, 27, false), (tj6) fk6Var.x);
            } catch (Throwable th3) {
                workDatabase.h();
                throw th3;
            }
        } catch (Throwable th4) {
            workDatabase.h();
            throw th4;
        }
    }
}
