package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jg2 implements hg2 {
    public final /* synthetic */ kg2 a;

    public jg2(kg2 kg2Var) {
        this.a = kg2Var;
    }

    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        ArrayList arrayList3;
        ArrayList arrayList4;
        boolean zV;
        kg2 kg2Var = this.a;
        ArrayList<hw6> arrayList5 = kg2Var.n;
        if (kg2.L(2)) {
            Log.v("FragmentManager", "FragmentManager has the following pending actions inside of prepareBackStackState: " + kg2Var.a);
        }
        if (kg2Var.d.isEmpty()) {
            Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
            zV = false;
            arrayList3 = arrayList;
            arrayList4 = arrayList2;
        } else {
            ov ovVar = (ov) bv0.d(1, kg2Var.d);
            kg2Var.h = ovVar;
            Iterator it = ovVar.a.iterator();
            while (it.hasNext()) {
                uf2 uf2Var = ((yg2) it.next()).b;
                if (uf2Var != null) {
                    uf2Var.J = true;
                }
            }
            arrayList3 = arrayList;
            arrayList4 = arrayList2;
            zV = kg2Var.V(arrayList3, arrayList4, null, -1, 0);
        }
        if (!arrayList5.isEmpty() && arrayList3.size() > 0) {
            ((Boolean) arrayList4.get(arrayList3.size() - 1)).getClass();
            LinkedHashSet<uf2> linkedHashSet = new LinkedHashSet();
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                linkedHashSet.addAll(kg2.G((ov) it2.next()));
            }
            for (hw6 hw6Var : arrayList5) {
                for (uf2 uf2Var2 : linkedHashSet) {
                    hw6Var.getClass();
                }
            }
        }
        return zV;
    }
}
