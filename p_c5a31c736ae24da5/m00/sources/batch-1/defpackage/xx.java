package defpackage;

import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class xx implements b94 {
    public Looper B;
    public kb7 C;
    public g75 D;
    public final ArrayList x = new ArrayList(1);
    public final HashSet y = new HashSet(1);
    public final qi2 z = new qi2(new CopyOnWriteArrayList(), 0, null);
    public final wm1 A = new wm1(new CopyOnWriteArrayList(), 0, null);

    public final qi2 k(z84 z84Var) {
        return new qi2((CopyOnWriteArrayList) this.z.A, 0, z84Var);
    }

    public final void l(a94 a94Var) {
        HashSet hashSet = this.y;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.remove(a94Var);
        if (zIsEmpty || !hashSet.isEmpty()) {
            return;
        }
        n();
    }

    public final void o(a94 a94Var) {
        this.B.getClass();
        HashSet hashSet = this.y;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.add(a94Var);
        if (zIsEmpty) {
            p();
        }
    }

    public final void q(a94 a94Var, h71 h71Var, g75 g75Var) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.B;
        t78.g(looper == null || looper == looperMyLooper);
        this.D = g75Var;
        kb7 kb7Var = this.C;
        this.x.add(a94Var);
        if (this.B == null) {
            this.B = looperMyLooper;
            this.y.add(a94Var);
            r(h71Var);
        } else if (kb7Var != null) {
            o(a94Var);
            a94Var.a(this, kb7Var);
        }
    }

    public abstract void r(h71 h71Var);

    public final void s(kb7 kb7Var) {
        this.C = kb7Var;
        Iterator it = this.x.iterator();
        while (it.hasNext()) {
            ((a94) it.next()).a(this, kb7Var);
        }
    }

    public final void t(a94 a94Var) {
        ArrayList arrayList = this.x;
        arrayList.remove(a94Var);
        if (!arrayList.isEmpty()) {
            l(a94Var);
            return;
        }
        this.B = null;
        this.C = null;
        this.D = null;
        this.y.clear();
        u();
    }

    public abstract void u();

    public final void v(xm1 xm1Var) {
        CopyOnWriteArrayList<vm1> copyOnWriteArrayList = this.A.c;
        for (vm1 vm1Var : copyOnWriteArrayList) {
            if (vm1Var.b == xm1Var) {
                copyOnWriteArrayList.remove(vm1Var);
            }
        }
    }

    public final void x(g94 g94Var) {
        CopyOnWriteArrayList<f94> copyOnWriteArrayList = (CopyOnWriteArrayList) this.z.A;
        for (f94 f94Var : copyOnWriteArrayList) {
            if (f94Var.b == g94Var) {
                copyOnWriteArrayList.remove(f94Var);
            }
        }
    }

    public void n() {
    }

    public void p() {
    }
}
