package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class ru4 {
    public final ih7 a;
    public mv1 c;
    public pj2 b = new uk3(25);
    public final LinkedHashMap d = new LinkedHashMap();
    public final LinkedHashMap e = new LinkedHashMap();
    public final LinkedHashMap f = new LinkedHashMap();
    public final LinkedHashMap g = new LinkedHashMap();
    public final LinkedHashMap h = new LinkedHashMap();
    public final LinkedHashMap i = new LinkedHashMap();
    public final ArrayList j = new ArrayList();

    public ru4(ih7 ih7Var) {
        this.a = ih7Var;
    }

    public final em a(String str) {
        em emVar = new em(str, this.a);
        this.g.put(str, emVar);
        return emVar;
    }

    public final void b(String... strArr) {
        List listAsList = Arrays.asList(strArr);
        listAsList.getClass();
        this.c = new mv1(0, (String[]) listAsList.toArray(new String[0]));
    }

    public final void c(String str, pj2 pj2Var) {
        this.j.add(new jv1(iv1.StartObserving, new hv1(str), pj2Var));
    }

    public final void d(String str, pj2 pj2Var) {
        this.j.add(new jv1(iv1.StopObserving, new hv1(str), pj2Var));
    }

    public final su4 e() {
        LinkedHashMap linkedHashMap;
        Object z46Var;
        im imVar;
        j30 j30Var;
        ts1 ts1Var = iv1.B;
        ts1Var.getClass();
        a3 a3Var = new a3(0, ts1Var);
        while (true) {
            boolean zHasNext = a3Var.hasNext();
            linkedHashMap = this.f;
            if (!zHasNext) {
                break;
            }
            iv1 iv1Var = (iv1) a3Var.next();
            if (!linkedHashMap.containsKey(iv1Var.x)) {
                String str = iv1Var.x;
                if (String.class.equals(cd5.class)) {
                    imVar = new im(str, new kd[0], new r90(this, 2, iv1Var), 0);
                } else {
                    Map map = od.a;
                    kd kdVar = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.FALSE));
                    if (kdVar == null) {
                        try {
                            z46Var = new lh7(q40.H(kz4.i), ld4.E);
                        } catch (Throwable th) {
                            z46Var = new z46(th);
                        }
                        lh7 lh7VarG = (lh7) (z46Var instanceof z46 ? null : z46Var);
                        if (lh7VarG == null) {
                            lh7VarG = x78.G(iz5.d(String.class));
                        }
                        kdVar = new kd(lh7VarG, this.a);
                    }
                    kd[] kdVarArr = {kdVar};
                    l4 l4Var = new l4(this, 10, iv1Var);
                    if (Unit.class.equals(Integer.TYPE)) {
                        j30Var = new j30(str, kdVarArr, l4Var, false, 3);
                        imVar = j30Var;
                    } else if (Unit.class.equals(Boolean.TYPE)) {
                        j30Var = new j30(str, kdVarArr, l4Var, false, 0);
                        imVar = j30Var;
                    } else if (Unit.class.equals(Double.TYPE)) {
                        j30Var = new j30(str, kdVarArr, l4Var, false, 1);
                        imVar = j30Var;
                    } else if (Unit.class.equals(Float.TYPE)) {
                        j30Var = new j30(str, kdVarArr, l4Var, false, 2);
                        imVar = j30Var;
                    } else if (Unit.class.equals(String.class)) {
                        j30Var = new j30(str, kdVarArr, l4Var, false, 4);
                        imVar = j30Var;
                    } else {
                        imVar = new im(str, kdVarArr, l4Var, 1);
                    }
                }
                linkedHashMap.put(str, imVar);
            }
        }
        LinkedHashMap linkedHashMap2 = this.g;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(y14.Q(linkedHashMap2.size()));
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            Object key = entry.getKey();
            f47 f47Var = ((em) entry.getValue()).c;
            if (f47Var == null) {
                p70.s("Required value was null.");
                return null;
            }
            linkedHashMap3.put(key, f47Var);
        }
        LinkedHashMap linkedHashMap4 = new LinkedHashMap(x14.W(linkedHashMap, linkedHashMap3));
        pj2 pj2Var = this.b;
        LinkedHashMap linkedHashMap5 = this.e;
        LinkedHashMap linkedHashMap6 = new LinkedHashMap(y14.Q(linkedHashMap5.size()));
        Iterator it = linkedHashMap5.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it.next();
            entry2.getKey();
            entry2.getValue().getClass();
            q80.b();
            return null;
        }
        LinkedHashMap linkedHashMapW = x14.W(this.d, linkedHashMap6);
        mv1 mv1Var = this.c;
        LinkedHashMap linkedHashMap7 = this.h;
        LinkedHashMap linkedHashMap8 = new LinkedHashMap(y14.Q(linkedHashMap7.size()));
        for (Map.Entry entry3 : linkedHashMap7.entrySet()) {
            Object key2 = entry3.getKey();
            pd5 pd5Var = (pd5) entry3.getValue();
            linkedHashMap8.put(key2, new od5(pd5Var.a, pd5Var.b, pd5Var.c));
        }
        LinkedHashMap linkedHashMap9 = this.i;
        LinkedHashMap linkedHashMap10 = new LinkedHashMap(y14.Q(linkedHashMap9.size()));
        for (Map.Entry entry4 : linkedHashMap9.entrySet()) {
            Object key3 = entry4.getKey();
            oq0 oq0Var = (oq0) entry4.getValue();
            String str2 = oq0Var.a;
            pj2 pj2Var2 = oq0Var.b;
            if (pj2Var2 == null) {
                p70.q(dr0.j("The constant '", str2, "' doesn't have getter."));
                return null;
            }
            linkedHashMap10.put(key3, new nq0(str2, pj2Var2));
        }
        return new su4(pj2Var, linkedHashMapW, linkedHashMap4, mv1Var, linkedHashMap8, linkedHashMap10);
    }

    public final LinkedHashMap f() {
        return this.f;
    }

    public final LinkedHashMap g() {
        return this.i;
    }

    public final ih7 h() {
        return this.a;
    }

    public final LinkedHashMap i() {
        return this.h;
    }

    public final LinkedHashMap j() {
        return this.d;
    }
}
