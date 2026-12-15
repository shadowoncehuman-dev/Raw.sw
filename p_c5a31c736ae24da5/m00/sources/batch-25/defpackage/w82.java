package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class w82 implements cd {
    public final cd x;
    public final c72 y;

    public w82(cd cdVar, c72 c72Var) {
        this.x = cdVar;
        this.y = c72Var;
    }

    public final boolean isEmpty() {
        cd cdVar = this.x;
        if ((cdVar instanceof Collection) && ((Collection) cdVar).isEmpty()) {
            return false;
        }
        Iterator it = cdVar.iterator();
        while (it.hasNext()) {
            nf2 nf2VarF = ((rc) it.next()).f();
            if (nf2VarF != null && ((Boolean) this.y.invoke(nf2VarF)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.x) {
            nf2 nf2VarF = ((rc) obj).f();
            if (nf2VarF != null && ((Boolean) this.y.invoke(nf2VarF)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList.iterator();
    }

    public final boolean p(nf2 nf2Var) {
        nf2Var.getClass();
        if (((Boolean) this.y.invoke(nf2Var)).booleanValue()) {
            return this.x.p(nf2Var);
        }
        return false;
    }

    public final rc w(nf2 nf2Var) {
        nf2Var.getClass();
        if (((Boolean) this.y.invoke(nf2Var)).booleanValue()) {
            return this.x.w(nf2Var);
        }
        return null;
    }
}
