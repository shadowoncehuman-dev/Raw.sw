package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class hk extends el0 {
    public final gk b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hk(ek3 ek3Var) {
        super(ek3Var);
        ek3Var.getClass();
        pj6 pj6VarD = ek3Var.d();
        pj6VarD.getClass();
        this.b = new gk(pj6VarD);
    }

    @Override // defpackage.ek3
    public final pj6 d() {
        return this.b;
    }

    @Override // defpackage.j1
    public final Object e() {
        return new ArrayList();
    }

    @Override // defpackage.j1
    public final int f(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        arrayList.getClass();
        return arrayList.size();
    }

    @Override // defpackage.j1
    public final Iterator g(Object obj) {
        Collection collection = (Collection) obj;
        collection.getClass();
        return collection.iterator();
    }

    @Override // defpackage.j1
    public final int h(Object obj) {
        Collection collection = (Collection) obj;
        collection.getClass();
        return collection.size();
    }

    @Override // defpackage.j1
    public final Object k(Object obj) {
        throw null;
    }

    @Override // defpackage.j1
    public final Object l(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        arrayList.getClass();
        return arrayList;
    }

    @Override // defpackage.el0
    public final void m(Object obj, int i, Object obj2) {
        ArrayList arrayList = (ArrayList) obj;
        arrayList.getClass();
        arrayList.add(i, obj2);
    }
}
