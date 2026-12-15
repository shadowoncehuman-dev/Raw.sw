package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class mh0 implements m51 {
    public final my5 a;
    public final Function1 b;
    public final c1 c;
    public final LinkedHashMap d;
    public final LinkedHashMap e;
    public final LinkedHashMap f;

    public mh0(my5 my5Var, Function1 function1) {
        my5Var.getClass();
        this.a = my5Var;
        this.b = function1;
        c1 c1Var = new c1(9, this);
        this.c = c1Var;
        a92 a92Var = new a92(new cl(1, my5Var.d()), true, c1Var);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        on1 on1Var = new on1(a92Var);
        while (on1Var.hasNext()) {
            Object next = on1Var.next();
            vi4 vi4VarC = ((vy5) next).c();
            Object arrayList = linkedHashMap.get(vi4VarC);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(vi4VarC, arrayList);
            }
            ((List) arrayList).add(next);
        }
        this.d = linkedHashMap;
        a92 a92Var2 = new a92(new cl(1, this.a.b()), true, this.b);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        on1 on1Var2 = new on1(a92Var2);
        while (on1Var2.hasNext()) {
            Object next2 = on1Var2.next();
            linkedHashMap2.put(((sy5) next2).c(), next2);
        }
        this.e = linkedHashMap2;
        ArrayList arrayListF = this.a.f();
        Function1 function2 = this.b;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayListF) {
            if (((Boolean) function2.invoke(obj)).booleanValue()) {
                arrayList2.add(obj);
            }
        }
        int iQ = y14.Q(il0.j0(arrayList2, 10));
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(iQ < 16 ? 16 : iQ);
        for (Object obj2 : arrayList2) {
            linkedHashMap3.put(((yy5) obj2).c(), obj2);
        }
        this.f = linkedHashMap3;
    }

    @Override // defpackage.m51
    public final Set a() {
        a92 a92Var = new a92(new cl(1, this.a.d()), true, this.c);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        on1 on1Var = new on1(a92Var);
        while (on1Var.hasNext()) {
            linkedHashSet.add(((vy5) on1Var.next()).c());
        }
        return linkedHashSet;
    }

    @Override // defpackage.m51
    public final yy5 b(vi4 vi4Var) {
        vi4Var.getClass();
        return (yy5) this.f.get(vi4Var);
    }

    @Override // defpackage.m51
    public final Collection c(vi4 vi4Var) {
        vi4Var.getClass();
        List list = (List) this.d.get(vi4Var);
        return list != null ? list : dr1.x;
    }

    @Override // defpackage.m51
    public final sy5 d(vi4 vi4Var) {
        vi4Var.getClass();
        return (sy5) this.e.get(vi4Var);
    }

    @Override // defpackage.m51
    public final Set e() {
        return this.f.keySet();
    }

    @Override // defpackage.m51
    public final Set f() {
        a92 a92Var = new a92(new cl(1, this.a.b()), true, this.b);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        on1 on1Var = new on1(a92Var);
        while (on1Var.hasNext()) {
            linkedHashSet.add(((sy5) on1Var.next()).c());
        }
        return linkedHashSet;
    }
}
