package defpackage;

import android.os.Handler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class mo0 extends xx {
    public final HashMap E = new HashMap();
    public Handler F;
    public h71 G;

    public abstract void B(Object obj, xx xxVar, kb7 kb7Var);

    public final void C(Integer num, b94 b94Var) {
        HashMap map = this.E;
        t78.g(!map.containsKey(num));
        jo0 jo0Var = new jo0(this, num);
        ko0 ko0Var = new ko0(this, num);
        map.put(num, new lo0(b94Var, jo0Var, ko0Var));
        Handler handler = this.F;
        handler.getClass();
        xx xxVar = (xx) b94Var;
        xxVar.getClass();
        qi2 qi2Var = xxVar.z;
        qi2Var.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) qi2Var.A;
        f94 f94Var = new f94();
        f94Var.a = handler;
        f94Var.b = ko0Var;
        copyOnWriteArrayList.add(f94Var);
        Handler handler2 = this.F;
        handler2.getClass();
        wm1 wm1Var = xxVar.A;
        wm1Var.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = wm1Var.c;
        vm1 vm1Var = new vm1();
        vm1Var.a = handler2;
        vm1Var.b = ko0Var;
        copyOnWriteArrayList2.add(vm1Var);
        h71 h71Var = this.G;
        g75 g75Var = ((xx) this).D;
        g75Var.getClass();
        xxVar.q(jo0Var, h71Var, g75Var);
        if (((xx) this).y.isEmpty()) {
            xxVar.l(jo0Var);
        }
    }

    public void d() {
        Iterator it = this.E.values().iterator();
        while (it.hasNext()) {
            ((lo0) it.next()).a.d();
        }
    }

    public final void n() {
        for (lo0 lo0Var : this.E.values()) {
            ((xx) lo0Var.a).l(lo0Var.b);
        }
    }

    public final void p() {
        for (lo0 lo0Var : this.E.values()) {
            ((xx) lo0Var.a).o(lo0Var.b);
        }
    }

    public void u() {
        HashMap map = this.E;
        for (lo0 lo0Var : map.values()) {
            b94 b94Var = lo0Var.a;
            ko0 ko0Var = lo0Var.c;
            ((xx) b94Var).t(lo0Var.b);
            xx xxVar = (xx) b94Var;
            xxVar.x(ko0Var);
            xxVar.v(ko0Var);
        }
        map.clear();
    }

    public abstract z84 y(Object obj, z84 z84Var);

    public int A(int i, Object obj) {
        return i;
    }

    public long z(long j, Object obj) {
        return j;
    }
}
