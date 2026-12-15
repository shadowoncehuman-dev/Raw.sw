package defpackage;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class vp3 extends z2 {
    public final fk6 I;
    public final az5 J;

    /* JADX WARN: Illegal instructions before constructor call */
    public vp3(fk6 fk6Var, az5 az5Var, int i, h51 h51Var) {
        az5Var.getClass();
        ua3 ua3Var = (ua3) fk6Var.x;
        super(ua3Var.a, h51Var, new zo3(fk6Var, az5Var, false), vi4.e(az5Var.a.getName()), fs7.z, false, i, ua3Var.m);
        this.I = fk6Var;
        this.J = az5Var;
    }

    public final List j1(List list) {
        vp3 vp3Var;
        ra4 ra4Var;
        vn3 vn3Var;
        vn3 vn3VarS;
        fk6 fk6Var = this.I;
        ra4 ra4Var2 = ((ua3) fk6Var.x).r;
        ra4Var2.getClass();
        ArrayList arrayList = new ArrayList(il0.j0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            vn3 vn3Var2 = (vn3) it.next();
            di3 di3Var = di3.Z;
            vn3Var2.getClass();
            if (oi7.c(vn3Var2, di3Var, null)) {
                vp3Var = this;
                ra4Var = ra4Var2;
                vn3Var = vn3Var2;
            } else {
                vp3Var = this;
                ra4Var = ra4Var2;
                vn3Var = vn3Var2;
                vn3VarS = ra4Var.s(new ip6((jc) vp3Var, false, fk6Var, vc.TYPE_PARAMETER_BOUNDS, false), vn3Var, dr1.x, null, false);
                if (vn3VarS == null) {
                }
                arrayList.add(vn3VarS);
                this = vp3Var;
                ra4Var2 = ra4Var;
            }
            vn3VarS = vn3Var;
            arrayList.add(vn3VarS);
            this = vp3Var;
            ra4Var2 = ra4Var;
        }
        return arrayList;
    }

    public final List k1() {
        Type[] bounds = this.J.a.getBounds();
        bounds.getClass();
        ArrayList arrayList = new ArrayList(bounds.length);
        for (Type type : bounds) {
            arrayList.add(new oy5(type));
        }
        oy5 oy5Var = (oy5) gl0.T0(arrayList);
        Collection collection = arrayList;
        if (t73.d(oy5Var != null ? oy5Var.a : null, Object.class)) {
            collection = dr1.x;
        }
        boolean zIsEmpty = collection.isEmpty();
        fk6 fk6Var = this.I;
        if (zIsEmpty) {
            return hl0.S(l70.k(((ua3) fk6Var.x).o.g().e(), ((ua3) fk6Var.x).o.g().p()));
        }
        ArrayList arrayList2 = new ArrayList(il0.j0(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList2.add(((t58) fk6Var.A).U((oy5) it.next(), ak4.x(mi7.y, false, this, 3)));
        }
        return arrayList2;
    }
}
