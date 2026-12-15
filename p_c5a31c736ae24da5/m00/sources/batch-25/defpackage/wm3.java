package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class wm3 {
    public final int a;
    public vv b;
    public final ArrayList c = new ArrayList(0);
    public wm3 d;
    public wm3 e;
    public sm3 f;
    public final ArrayList g;

    public wm3(int i) {
        this.a = i;
        nd4.a.getClass();
        List listA = md4.a();
        ArrayList arrayList = new ArrayList(il0.j0(listA, 10));
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            ((fg3) ((nd4) it.next())).getClass();
            arrayList.add(new gh3());
        }
        this.g = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!wm3.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        wm3 wm3Var = (wm3) obj;
        if (this.a != wm3Var.a) {
            return false;
        }
        vv vvVar = this.b;
        if (vvVar == null) {
            t73.J("classifier");
            throw null;
        }
        vv vvVar2 = wm3Var.b;
        if (vvVar2 != null) {
            return vvVar.equals(vvVar2) && t73.d(this.c, wm3Var.c) && t73.d(this.e, wm3Var.e) && t73.d(this.d, wm3Var.d) && t73.d(this.f, wm3Var.f) && t73.d(this.g, wm3Var.g);
        }
        t73.J("classifier");
        throw null;
    }

    public final int hashCode() {
        int i = this.a * 31;
        vv vvVar = this.b;
        if (vvVar != null) {
            return this.c.hashCode() + ((vvVar.hashCode() + i) * 31);
        }
        t73.J("classifier");
        throw null;
    }
}
