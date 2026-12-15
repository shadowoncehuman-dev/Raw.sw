package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class um0 {
    public static final LinkedHashSet a;

    static {
        Set<db5> set = db5.B;
        ArrayList arrayList = new ArrayList(il0.j0(set, 10));
        for (db5 db5Var : set) {
            db5Var.getClass();
            arrayList.add(vy6.l.a(db5Var.x));
        }
        ArrayList<nf2> arrayListO0 = gl0.O0(gl0.O0(gl0.O0(arrayList, uy6.f.g()), uy6.h.g()), uy6.j.g());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (nf2 nf2Var : arrayListO0) {
            nf2Var.getClass();
            linkedHashSet.add(new uh0(nf2Var.b(), nf2Var.a.f()));
        }
        a = linkedHashSet;
    }
}
