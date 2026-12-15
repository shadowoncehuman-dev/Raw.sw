package defpackage;

import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h43 extends n1 {
    public ArrayList h;
    public int i;
    public int j;
    public AtomicInteger k;
    public Throwable l;
    public Map m;
    public final /* synthetic */ i43 n;

    public h43(i43 i43Var) {
        this.n = i43Var;
        if (this.k != null) {
            return;
        }
        synchronized (this) {
            try {
                if (this.k == null) {
                    this.k = new AtomicInteger(0);
                    int size = this.n.a.size();
                    this.j = size;
                    this.i = size;
                    this.h = new ArrayList(size);
                    for (int i = 0; i < size; i++) {
                        v21 v21Var = (v21) ((i37) this.n.a.get(i)).get();
                        this.h.add(v21Var);
                        n1 n1Var = (n1) v21Var;
                        n1Var.l(new g43(this, i), jc0.x);
                        if (n1Var.b()) {
                            break;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void n(h43 h43Var, int i, v21 v21Var) {
        v21 v21VarO;
        Throwable th;
        synchronized (h43Var) {
            if (v21Var == h43Var.q()) {
                v21VarO = null;
            } else {
                v21VarO = v21Var == h43Var.p(i) ? h43Var.o(i) : v21Var;
            }
        }
        if (v21VarO != null) {
            v21VarO.close();
        }
        if (i == 0) {
            n1 n1Var = (n1) v21Var;
            h43Var.l = n1Var.d();
            h43Var.m = n1Var.a;
        }
        if (h43Var.k.incrementAndGet() != h43Var.j || (th = h43Var.l) == null) {
            return;
        }
        h43Var.i(th, h43Var.m);
    }

    public final synchronized Object a() {
        v21 v21VarQ;
        v21VarQ = q();
        return v21VarQ != null ? v21VarQ.a() : null;
    }

    public final synchronized boolean b() {
        v21 v21VarQ;
        v21VarQ = q();
        return v21VarQ != null && v21VarQ.b();
    }

    public final boolean close() {
        synchronized (this) {
            try {
                if (!super.close()) {
                    return false;
                }
                ArrayList arrayList = this.h;
                this.h = null;
                if (arrayList == null) {
                    return true;
                }
                for (int i = 0; i < arrayList.size(); i++) {
                    v21 v21Var = (v21) arrayList.get(i);
                    if (v21Var != null) {
                        v21Var.close();
                    }
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized v21 o(int i) {
        v21 v21Var;
        ArrayList arrayList = this.h;
        v21Var = null;
        if (arrayList != null && i < arrayList.size()) {
            v21Var = (v21) this.h.set(i, null);
        }
        return v21Var;
    }

    public final synchronized v21 p(int i) {
        ArrayList arrayList;
        arrayList = this.h;
        return (arrayList == null || i >= arrayList.size()) ? null : (v21) this.h.get(i);
    }

    public final synchronized v21 q() {
        return p(this.i);
    }
}
