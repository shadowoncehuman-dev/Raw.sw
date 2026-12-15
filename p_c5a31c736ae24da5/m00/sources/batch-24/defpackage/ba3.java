package defpackage;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class ba3 {
    public static final Map a = x14.U(new Pair[]{new Pair("PACKAGE", EnumSet.noneOf(un3.class)), new Pair("TYPE", EnumSet.of(un3.L, un3.X)), new Pair("ANNOTATION_TYPE", EnumSet.of(un3.M)), new Pair("TYPE_PARAMETER", EnumSet.of(un3.N)), new Pair("FIELD", EnumSet.of(un3.P)), new Pair("LOCAL_VARIABLE", EnumSet.of(un3.Q)), new Pair("PARAMETER", EnumSet.of(un3.R)), new Pair("CONSTRUCTOR", EnumSet.of(un3.S)), new Pair("METHOD", EnumSet.of(un3.T, un3.U, un3.V)), new Pair("TYPE_USE", EnumSet.of(un3.W))});
    public static final Map b = x14.U(new Pair[]{new Pair("RUNTIME", tn3.x), new Pair("CLASS", tn3.y), new Pair("SOURCE", tn3.z)});

    public static xk a(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof ry5) {
                arrayList.add(obj);
            }
        }
        ArrayList<un3> arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Iterable iterable = (EnumSet) a.get(vi4.e(((ry5) it.next()).b.name()).b());
            if (iterable == null) {
                iterable = ir1.x;
            }
            ml0.n0(arrayList2, iterable);
        }
        ArrayList arrayList3 = new ArrayList(il0.j0(arrayList2, 10));
        for (un3 un3Var : arrayList2) {
            nf2 nf2Var = uy6.u;
            nf2Var.getClass();
            arrayList3.add(new zs1(new uh0(nf2Var.b(), nf2Var.a.f()), vi4.e(un3Var.name())));
        }
        return new xk(arrayList3, qc.Y);
    }
}
