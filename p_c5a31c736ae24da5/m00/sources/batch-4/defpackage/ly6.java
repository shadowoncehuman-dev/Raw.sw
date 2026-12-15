package defpackage;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ly6 {
    public HashMap a;

    public void a() {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.a.values());
            this.a.clear();
        }
        for (int i = 0; i < arrayList.size(); i++) {
            or1 or1Var = (or1) arrayList.get(i);
            if (or1Var != null) {
                or1Var.close();
            }
        }
    }

    public synchronized or1 b(qp6 qp6Var) {
        or1 or1VarE = (or1) this.a.get(qp6Var);
        if (or1VarE != null) {
            synchronized (or1VarE) {
                if (!or1.K(or1VarE)) {
                    this.a.remove(qp6Var);
                    g12.q(ly6.class, "Found closed reference %d for key %s (%d)", new Object[]{Integer.valueOf(System.identityHashCode(or1VarE)), qp6Var.a, Integer.valueOf(System.identityHashCode(qp6Var))});
                    return null;
                }
                or1VarE = or1.e(or1VarE);
            }
        }
        return or1VarE;
    }

    public synchronized void c() {
        g12.n("Count = %d", Integer.valueOf(this.a.size()), ly6.class);
    }

    public void d(ja0 ja0Var) {
        or1 or1Var;
        ja0Var.getClass();
        synchronized (this) {
            or1Var = (or1) this.a.remove(ja0Var);
        }
        if (or1Var == null) {
            return;
        }
        try {
            or1Var.J();
        } finally {
            or1Var.close();
        }
    }

    public synchronized void e(ja0 ja0Var, or1 or1Var) {
        ja0Var.getClass();
        or1Var.getClass();
        q58.s(Boolean.valueOf(or1.K(or1Var)));
        or1 or1Var2 = (or1) this.a.get(ja0Var);
        if (or1Var2 == null) {
            return;
        }
        s71 s71VarQ = s71.q(or1Var2.x);
        s71 s71VarQ2 = s71.q(or1Var.x);
        if (s71VarQ != null && s71VarQ2 != null) {
            try {
                if (s71VarQ.J() == s71VarQ2.J()) {
                    this.a.remove(ja0Var);
                    s71VarQ2.close();
                    s71VarQ.close();
                    or1Var2.close();
                    c();
                    return;
                }
            } catch (Throwable th) {
                s71VarQ2.close();
                s71VarQ.close();
                or1Var2.close();
                throw th;
            }
        }
        s71.w(s71VarQ2);
        s71.w(s71VarQ);
        or1Var2.close();
    }
}
