package defpackage;

import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class e66 {
    public nt0 a;
    public fv0 b;
    public Executor c;
    public tj6 d;
    public de1 e;
    public t83 f;
    public boolean h;
    public final d74 g = new d74(new sw4(0, this, e66.class, "onClosed", "onClosed()V", 0, 2));
    public final ThreadLocal i = new ThreadLocal();
    public final LinkedHashMap j = new LinkedHashMap();
    public boolean k = true;

    public final void a() {
        if (this.h) {
            return;
        }
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            a66.m("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public final void b() {
        if (!p() || q()) {
            return;
        }
        fv0 fv0Var = (fv0) this.i.get();
        if ((fv0Var != null ? (ae7) fv0Var.get(ae7.y) : null) == null) {
            return;
        }
        a66.m("Cannot access database on a different coroutine context inherited from a suspending transaction.");
    }

    public final void c() {
        a();
        a();
        ti2 ti2VarV = k().V();
        if (!ti2VarV.j0()) {
            zj4.C(new z7(9, null, j()));
        }
        if (ti2VarV.x.isWriteAheadLoggingEnabled()) {
            ti2VarV.i();
        } else {
            ti2VarV.e();
        }
    }

    public List d(LinkedHashMap linkedHashMap) {
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(y14.Q(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put(yh7.q((nh3) entry.getKey()), entry.getValue());
        }
        return i(linkedHashMap2);
    }

    public abstract t83 e();

    public kx f() {
        throw new qp4(0);
    }

    public v37 g(h41 h41Var) {
        h41Var.getClass();
        throw new qp4(0);
    }

    public final void h() {
        k().V().q();
        if (q()) {
            return;
        }
        t83 t83VarJ = j();
        t83VarJ.b.f(t83VarJ.e, t83VarJ.f);
    }

    public List i(LinkedHashMap linkedHashMap) {
        return dr1.x;
    }

    public final t83 j() {
        t83 t83Var = this.f;
        if (t83Var != null) {
            return t83Var;
        }
        t73.J("internalTracker");
        throw null;
    }

    public final v37 k() {
        de1 de1Var = this.e;
        if (de1Var == null) {
            t73.J("connectionManager");
            throw null;
        }
        v37 v37Var = (v37) de1Var.g;
        if (v37Var != null) {
            return v37Var;
        }
        a66.m("Cannot return a SupportSQLiteOpenHelper since no SupportSQLiteOpenHelper.Factory was configured with Room.");
        return null;
    }

    public Set l() {
        Set setM = m();
        ArrayList arrayList = new ArrayList(il0.j0(setM, 10));
        Iterator it = setM.iterator();
        while (it.hasNext()) {
            arrayList.add(yh7.t((Class) it.next()));
        }
        return gl0.f1(arrayList);
    }

    public Set m() {
        return ir1.x;
    }

    public LinkedHashMap n() {
        Set<Map.Entry> setEntrySet = o().entrySet();
        int iQ = y14.Q(il0.j0(setEntrySet, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
        for (Map.Entry entry : setEntrySet) {
            Class cls = (Class) entry.getKey();
            List list = (List) entry.getValue();
            nh3 nh3VarT = yh7.t(cls);
            ArrayList arrayList = new ArrayList(il0.j0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(yh7.t((Class) it.next()));
            }
            linkedHashMap.put(nh3VarT, arrayList);
        }
        return linkedHashMap;
    }

    public Map o() {
        return er1.x;
    }

    public final boolean p() {
        de1 de1Var = this.e;
        if (de1Var != null) {
            return ((v37) de1Var.g) != null;
        }
        t73.J("connectionManager");
        throw null;
    }

    public final boolean q() {
        return s() && k().V().j0();
    }

    public final void r(w76 w76Var) {
        w76Var.getClass();
        t83 t83VarJ = j();
        xf7 xf7Var = t83VarJ.b;
        xf7Var.getClass();
        j86 j86VarB0 = w76Var.B0("PRAGMA query_only");
        try {
            j86VarB0.v0();
            boolean zP = j86VarB0.P();
            j93.e(j86VarB0, null);
            if (!zP) {
                v05.K(w76Var, "PRAGMA temp_store = MEMORY");
                v05.K(w76Var, "PRAGMA recursive_triggers = 1");
                v05.K(w76Var, "DROP TABLE IF EXISTS room_table_modification_log");
                if (xf7Var.a) {
                    v05.K(w76Var, "CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
                } else {
                    v05.K(w76Var, u17.f0("CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)", "TEMP", ""));
                }
                hv4 hv4Var = (hv4) xf7Var.g;
                ReentrantLock reentrantLock = hv4Var.a;
                reentrantLock.lock();
                try {
                    hv4Var.d = true;
                    reentrantLock.unlock();
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            }
            synchronized (t83VarJ.g) {
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                j93.e(j86VarB0, th2);
                throw th3;
            }
        }
    }

    public final boolean s() {
        de1 de1Var = this.e;
        if (de1Var == null) {
            t73.J("connectionManager");
            throw null;
        }
        ti2 ti2Var = (ti2) de1Var.h;
        if (ti2Var != null) {
            return ti2Var.isOpen();
        }
        return false;
    }

    public final Object t(Callable callable) {
        gf4 gf4Var = new gf4(6, callable);
        if (p()) {
            c();
            try {
                Object objCall = callable.call();
                u();
                return objCall;
            } finally {
                h();
            }
        }
        i1 i1Var = new i1(25, gf4Var);
        a();
        b();
        Object obj = (fv0) this.i.get();
        if (obj == null) {
            obj = ar1.x;
        }
        return zj4.C(new xl(obj, this, i1Var, null, 4));
    }

    public final void u() {
        k().V().J();
    }

    public final Object v(boolean z, Function2 function2, tt0 tt0Var) {
        de1 de1Var = this.e;
        if (de1Var != null) {
            return ((rp0) de1Var.f).o(z, function2, tt0Var);
        }
        t73.J("connectionManager");
        throw null;
    }
}
