package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nh4 implements i21, h21 {
    public ib5 A;
    public h21 B;
    public List C;
    public boolean D;
    public final ArrayList x;
    public final c95 y;
    public int z;

    public nh4(ArrayList arrayList, c95 c95Var) {
        this.y = c95Var;
        if (arrayList.isEmpty()) {
            p70.s("Must not be empty.");
            throw null;
        }
        this.x = arrayList;
        this.z = 0;
    }

    public final void a() {
        if (this.D) {
            return;
        }
        if (this.z < this.x.size() - 1) {
            this.z++;
            d(this.A, this.B);
        } else {
            xq7.i(this.C);
            this.B.e(new yn2("Fetch failed", new ArrayList(this.C)));
        }
    }

    public final Class b() {
        return ((i21) this.x.get(0)).b();
    }

    public final void c() {
        List list = this.C;
        if (list != null) {
            this.y.c(list);
        }
        this.C = null;
        Iterator it = this.x.iterator();
        while (it.hasNext()) {
            ((i21) it.next()).c();
        }
    }

    public final void cancel() {
        this.D = true;
        Iterator it = this.x.iterator();
        while (it.hasNext()) {
            ((i21) it.next()).cancel();
        }
    }

    public final void d(ib5 ib5Var, h21 h21Var) {
        this.A = ib5Var;
        this.B = h21Var;
        this.C = (List) this.y.f();
        ((i21) this.x.get(this.z)).d(ib5Var, this);
        if (this.D) {
            cancel();
        }
    }

    public final void e(Exception exc) {
        List list = this.C;
        xq7.j(list, "Argument must not be null");
        list.add(exc);
        a();
    }

    public final u21 f() {
        return ((i21) this.x.get(0)).f();
    }

    public final void s(Object obj) {
        if (obj != null) {
            this.B.s(obj);
        } else {
            a();
        }
    }
}
