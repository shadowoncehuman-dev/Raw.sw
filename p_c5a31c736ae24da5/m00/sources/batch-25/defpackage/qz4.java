package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class qz4 implements rz4 {
    public final ArrayList a;

    public qz4(ArrayList arrayList) {
        this.a = arrayList;
    }

    @Override // defpackage.rz4
    public final boolean a(nf2 nf2Var) {
        nf2Var.getClass();
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return true;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (t73.d(((pz4) ((oz4) it.next())).C, nf2Var)) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.rz4
    public final void b(nf2 nf2Var, ArrayList arrayList) {
        nf2Var.getClass();
        for (Object obj : this.a) {
            if (t73.d(((pz4) ((oz4) obj)).C, nf2Var)) {
                arrayList.add(obj);
            }
        }
    }

    @Override // defpackage.rz4
    public final Collection f(nf2 nf2Var, Function1 function1) {
        nf2Var.getClass();
        return ij6.W(new a92(new se7(new cl(1, this.a), di3.K), true, new fo0(nf2Var, 1)));
    }
}
