package defpackage;

import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rc0 implements Runnable {
    public final /* synthetic */ Object A;
    public final d68 x = new d68(1);
    public final /* synthetic */ int y;
    public final /* synthetic */ o58 z;

    public rc0(o58 o58Var, Object obj, int i) {
        this.y = i;
        this.z = o58Var;
        this.A = obj;
    }

    public static void a(o58 o58Var, String str) {
        h68 h68VarB;
        WorkDatabase workDatabase = o58Var.c;
        b68 b68VarB = workDatabase.B();
        be1 be1VarW = workDatabase.w();
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            int iF = b68VarB.f(str2);
            if (iF != 3 && iF != 4) {
                WorkDatabase_Impl workDatabase_Impl = b68VarB.a;
                workDatabase_Impl.b();
                ml mlVar = b68VarB.e;
                aj2 aj2VarA = mlVar.a();
                if (str2 == null) {
                    aj2VarA.k(1);
                } else {
                    aj2VarA.u(1, str2);
                }
                workDatabase_Impl.c();
                try {
                    aj2VarA.i();
                    workDatabase_Impl.u();
                    workDatabase_Impl.h();
                    mlVar.d(aj2VarA);
                } catch (Throwable th) {
                    workDatabase_Impl.h();
                    mlVar.d(aj2VarA);
                    throw th;
                }
            }
            linkedList.addAll(be1VarW.o(str2));
        }
        sb5 sb5Var = o58Var.f;
        synchronized (sb5Var.k) {
            fa2.m().a(sb5.l, "Processor cancelling " + str);
            sb5Var.i.add(str);
            h68VarB = sb5Var.b(str);
        }
        sb5.d(str, h68VarB, 1);
        Iterator it = o58Var.e.iterator();
        while (it.hasNext()) {
            ((qd6) it.next()).d(str);
        }
    }

    public final void b() {
        int i = this.y;
        Object obj = this.A;
        o58 o58Var = this.z;
        switch (i) {
            case 0:
                WorkDatabase workDatabase = o58Var.c;
                workDatabase.c();
                try {
                    a(o58Var, ((UUID) obj).toString());
                    workDatabase.u();
                    workDatabase.h();
                    td6.b(o58Var.b, o58Var.c, o58Var.e);
                    return;
                } catch (Throwable th) {
                    workDatabase.h();
                    throw th;
                }
            default:
                WorkDatabase workDatabase2 = o58Var.c;
                workDatabase2.c();
                try {
                    Iterator it = workDatabase2.B().g((String) obj).iterator();
                    while (it.hasNext()) {
                        a(o58Var, (String) it.next());
                    }
                    workDatabase2.u();
                    return;
                } finally {
                    workDatabase2.h();
                }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        d68 d68Var = this.x;
        try {
            b();
            d68Var.z(d68.A);
        } catch (Throwable th) {
            d68Var.z(new tx4(th));
        }
    }
}
