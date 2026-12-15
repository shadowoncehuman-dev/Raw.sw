package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r51 {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public wn2 c;
    public Object d;
    public int e;
    public int f;
    public Class g;
    public ep2 h;
    public hy4 i;
    public Map j;
    public Class k;
    public boolean l;
    public boolean m;
    public rk3 n;
    public ib5 o;
    public qi1 p;
    public boolean q;
    public boolean r;

    public final ArrayList a() {
        boolean z = this.m;
        ArrayList arrayList = this.b;
        if (!z) {
            this.m = true;
            arrayList.clear();
            ArrayList arrayListB = b();
            int size = arrayListB.size();
            for (int i = 0; i < size; i++) {
                cf4 cf4Var = (cf4) arrayListB.get(i);
                rk3 rk3Var = cf4Var.a;
                List list = cf4Var.b;
                if (!arrayList.contains(rk3Var)) {
                    arrayList.add(cf4Var.a);
                }
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (!arrayList.contains(list.get(i2))) {
                        arrayList.add((rk3) list.get(i2));
                    }
                }
            }
        }
        return arrayList;
    }

    public final ArrayList b() {
        boolean z = this.l;
        ArrayList arrayList = this.a;
        if (!z) {
            this.l = true;
            arrayList.clear();
            List listF = this.c.a().f(this.d);
            int size = listF.size();
            for (int i = 0; i < size; i++) {
                cf4 cf4VarB = ((df4) listF.get(i)).b(this.d, this.e, this.f, this.i);
                if (cf4VarB != null) {
                    arrayList.add(cf4VarB);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final bu3 c(Class cls) {
        bu3 bu3Var;
        Class cls2;
        Class cls3;
        Class cls4;
        bu3 bu3Var2;
        ArrayList arrayList;
        f46 f46Var;
        Class cls5 = cls;
        e06 e06VarA = this.c.a();
        Class cls6 = this.g;
        Class cls7 = this.k;
        cu3 cu3Var = e06VarA.i;
        gh4 gh4Var = (gh4) cu3Var.b.getAndSet(null);
        if (gh4Var == null) {
            gh4Var = new gh4();
        }
        gh4Var.a = cls5;
        gh4Var.b = cls6;
        gh4Var.c = cls7;
        synchronized (cu3Var.a) {
            bu3Var = (bu3) cu3Var.a.get(gh4Var);
        }
        cu3Var.b.set(gh4Var);
        e06VarA.i.getClass();
        if (cu3.c.equals(bu3Var)) {
            return null;
        }
        if (bu3Var != null) {
            return bu3Var;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Class<?> cls8 : e06VarA.c.h(cls5, cls6)) {
            for (Class cls9 : e06VarA.f.l(cls8, cls7)) {
                s58 s58Var = e06VarA.c;
                synchronized (s58Var) {
                    arrayList = new ArrayList();
                    Iterator it = ((ArrayList) s58Var.y).iterator();
                    while (it.hasNext()) {
                        List<u36> list = (List) ((HashMap) s58Var.z).get((String) it.next());
                        if (list != null) {
                            for (u36 u36Var : list) {
                                if (u36Var.a.isAssignableFrom(cls5) && cls8.isAssignableFrom(u36Var.b)) {
                                    arrayList.add(u36Var.c);
                                }
                            }
                        }
                    }
                }
                d66 d66Var = e06VarA.f;
                synchronized (d66Var) {
                    if (cls9.isAssignableFrom(cls8)) {
                        f46Var = to4.J;
                    } else {
                        Iterator it2 = ((ArrayList) d66Var.x).iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                throw new IllegalArgumentException("No transcoder registered to transcode from " + cls8 + " to " + cls9);
                            }
                            de7 de7Var = (de7) it2.next();
                            if (de7Var.a.isAssignableFrom(cls8) && cls9.isAssignableFrom(de7Var.b)) {
                                f46Var = de7Var.c;
                                break;
                            }
                            cls5 = cls;
                        }
                    }
                }
                arrayList2.add(new t51(cls5, cls8, cls9, arrayList, f46Var, e06VarA.j));
                cls5 = cls;
            }
            cls5 = cls;
        }
        if (arrayList2.isEmpty()) {
            cls2 = cls;
            cls3 = cls6;
            cls4 = cls7;
            bu3Var2 = null;
        } else {
            cls2 = cls;
            cls3 = cls6;
            cls4 = cls7;
            bu3Var2 = new bu3(cls2, cls3, cls4, arrayList2, e06VarA.j);
        }
        cu3 cu3Var2 = e06VarA.i;
        synchronized (cu3Var2.a) {
            cu3Var2.a.put(new gh4(cls2, cls3, cls4), bu3Var2 != null ? bu3Var2 : cu3.c);
        }
        return bu3Var2;
    }

    public final tr1 d(Object obj) {
        tr1 tr1Var;
        xr1 xr1Var = this.c.a().b;
        Class<?> cls = obj.getClass();
        synchronized (xr1Var) {
            for (wr1 wr1Var : xr1Var.a) {
                if (wr1Var.a.isAssignableFrom(cls)) {
                    tr1Var = wr1Var.b;
                }
            }
            tr1Var = null;
        }
        if (tr1Var != null) {
            return tr1Var;
        }
        throw new d06(pa3.i("Failed to find source encoder for data class: ", obj.getClass()));
    }

    public final oe7 e(Class cls) {
        oe7 oe7Var = (oe7) this.j.get(cls);
        if (oe7Var == null) {
            for (Map.Entry entry : this.j.entrySet()) {
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    oe7Var = (oe7) entry.getValue();
                    break;
                }
            }
        }
        if (oe7Var != null) {
            return oe7Var;
        }
        if (!this.j.isEmpty() || !this.q) {
            return vl7.b;
        }
        p70.s(pa3.k("Missing transformation for ", ". If you wish to ignore unknown resource types, use the optional transformation methods.", cls));
        return null;
    }
}
