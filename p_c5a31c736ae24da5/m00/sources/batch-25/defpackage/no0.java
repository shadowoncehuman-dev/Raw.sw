package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class no0 implements rz4 {
    public final List a;
    public final String b;

    public no0(String str, List list) {
        this.a = list;
        this.b = str;
        list.size();
        gl0.f1(list).size();
    }

    @Override // defpackage.rz4
    public final boolean a(nf2 nf2Var) {
        nf2Var.getClass();
        List list = this.a;
        if (list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!sn2.u((rz4) it.next(), nf2Var)) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.rz4
    public final void b(nf2 nf2Var, ArrayList arrayList) {
        nf2Var.getClass();
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            sn2.f((rz4) it.next(), nf2Var, arrayList);
        }
    }

    @Override // defpackage.rz4
    public final Collection f(nf2 nf2Var, Function1 function1) {
        nf2Var.getClass();
        HashSet hashSet = new HashSet();
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            hashSet.addAll(((rz4) it.next()).f(nf2Var, function1));
        }
        return hashSet;
    }

    public final String toString() {
        return this.b;
    }
}
