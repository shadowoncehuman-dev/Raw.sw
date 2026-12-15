package defpackage;

import expo.modules.kotlin.sharedobjects.SharedObject;
import expo.modules.kotlin.sharedobjects.SharedRef;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ih0 extends ru4 {
    public final String k;
    public final nh3 l;
    public final kd m;
    public u47 n;
    public final ArrayList o;
    public final LinkedHashMap p;
    public final LinkedHashMap q;
    public final LinkedHashMap r;
    public final LinkedHashMap s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ih0(mh mhVar, String str, nh3 nh3Var, kd kdVar, ih7 ih7Var) {
        super(ih7Var);
        mhVar.getClass();
        nh3Var.getClass();
        this.k = str;
        this.l = nh3Var;
        this.m = kdVar;
        this.o = new ArrayList();
        this.p = new LinkedHashMap();
        this.q = new LinkedHashMap();
        this.r = new LinkedHashMap();
        this.s = new LinkedHashMap();
    }

    public final qd5 k(String str) {
        qd5 qd5Var = new qd5(this.m.a, str);
        this.h.put(str, qd5Var);
        return qd5Var;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0037 */
    /* JADX WARN: Code duplicated, block: B:7:0x0023 */
    public final nh0 l() {
        boolean z;
        boolean z2;
        Object next;
        Object z46Var;
        nh3 nh3VarB = iz5.a.b(Unit.class);
        nh3 nh3Var = this.l;
        boolean zD = t73.d(nh3Var, nh3VarB);
        if (zD) {
            z = false;
        } else {
            nh3Var.getClass();
            if (SharedObject.class.isAssignableFrom(yh7.q(nh3Var))) {
                z = true;
            } else {
                z = false;
            }
        }
        if (zD) {
            z2 = false;
        } else {
            nh3Var.getClass();
            if (SharedRef.class.isAssignableFrom(yh7.q(nh3Var))) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        mv1 mv1Var = this.c;
        kd kdVar = this.m;
        if (mv1Var != null && z) {
            for (Pair pair : hl0.T(new Pair[]{new Pair("__expo_onStartListeningToEvent", gh0.x), new Pair("__expo_onStopListeningToEvent", hh0.x)})) {
                String str = (String) pair.x;
                ki3 ki3Var = (ki3) pair.y;
                Map map = od.a;
                kd kdVar2 = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.FALSE));
                if (kdVar2 == null) {
                    try {
                        z46Var = new lh7(q40.H(kz4.i), xp.Q);
                    } catch (Throwable th) {
                        z46Var = new z46(th);
                    }
                    if (z46Var instanceof z46) {
                        z46Var = null;
                    }
                    lh7 lh7VarG = (lh7) z46Var;
                    if (lh7VarG == null) {
                        lh7VarG = x78.G(iz5.d(String.class));
                    }
                    kdVar2 = new kd(lh7VarG, null);
                }
                kd[] kdVarArr = {kdVar, kdVar2};
                LinkedHashMap linkedHashMap = j56.a;
                h56 h56Var = (h56) linkedHashMap.get(Unit.class);
                if (h56Var == null) {
                    x93 x93VarS = un2.s(Unit.class);
                    if (x93VarS == null) {
                        x93VarS = un2.w(Unit.class, null);
                    }
                    h56 h56Var2 = new h56(x93VarS);
                    linkedHashMap.put(Unit.class, h56Var2);
                    h56Var = h56Var2;
                }
                u47 u47Var = new u47(str, kdVarArr, h56Var, new i1(3, ki3Var));
                ((hd) u47Var).e = false;
                this.d.put(str, u47Var);
            }
        }
        su4 su4VarE = e();
        ArrayList arrayList = this.o;
        ArrayList arrayList2 = new ArrayList(il0.j0(arrayList, 10));
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw pa3.f(it);
        }
        Iterator it2 = arrayList2.iterator();
        if (it2.hasNext()) {
            next = it2.next();
            while (it2.hasNext()) {
                next = ((su4) next).b((su4) it2.next());
            }
        } else {
            next = null;
        }
        su4 su4VarB = su4VarE.b((su4) next);
        yo0 yo0VarA = su4VarB.a();
        while (yo0VarA.hasNext()) {
            hd hdVar = (hd) yo0VarA.next();
            hdVar.d = kdVar.a;
            hdVar.c = true;
        }
        if (!zD && this.n == null && !z2) {
            p70.s("constructor cannot be null");
            return null;
        }
        u47 u47Var2 = this.n;
        if (u47Var2 == null) {
            kd[] kdVarArr2 = new kd[0];
            LinkedHashMap linkedHashMap2 = j56.a;
            h56 h56Var3 = (h56) linkedHashMap2.get(Unit.class);
            if (h56Var3 == null) {
                x93 x93VarS2 = un2.s(Unit.class);
                if (x93VarS2 == null) {
                    x93VarS2 = un2.w(Unit.class, null);
                }
                h56 h56Var4 = new h56(x93VarS2);
                linkedHashMap2.put(Unit.class, h56Var4);
                h56Var3 = h56Var4;
            }
            u47Var2 = new u47("constructor", kdVarArr2, h56Var3, new ul(6));
        }
        u47 u47Var3 = u47Var2;
        ((hd) u47Var3).c = true;
        ((hd) u47Var3).d = kdVar.a;
        LinkedHashMap linkedHashMap3 = this.q;
        LinkedHashMap linkedHashMap4 = new LinkedHashMap(y14.Q(linkedHashMap3.size()));
        Iterator it3 = linkedHashMap3.entrySet().iterator();
        if (it3.hasNext()) {
            Map.Entry entry = (Map.Entry) it3.next();
            entry.getKey();
            entry.getValue().getClass();
            q80.b();
            return null;
        }
        LinkedHashMap linkedHashMapW = x14.W(this.p, linkedHashMap4);
        LinkedHashMap linkedHashMap5 = this.s;
        LinkedHashMap linkedHashMap6 = new LinkedHashMap(y14.Q(linkedHashMap5.size()));
        for (Map.Entry entry2 : linkedHashMap5.entrySet()) {
            Object key = entry2.getKey();
            f47 f47Var = ((em) entry2.getValue()).c;
            if (f47Var == null) {
                p70.s("Required value was null.");
                return null;
            }
            linkedHashMap6.put(key, f47Var);
        }
        return new nh0(this.k, u47Var3, linkedHashMapW, x14.W(this.r, linkedHashMap6), su4VarB, z2);
    }

    public final kd m() {
        return this.m;
    }

    public final void n(u47 u47Var) {
        this.n = u47Var;
    }
}
