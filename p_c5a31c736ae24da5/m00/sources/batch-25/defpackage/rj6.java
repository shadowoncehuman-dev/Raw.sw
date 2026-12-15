package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class rj6 implements pj6, ta0 {
    public final String a;
    public final a51 b;
    public final int c;
    public final HashSet d;
    public final String[] e;
    public final pj6[] f;
    public final List[] g;
    public final boolean[] h;
    public final Map i;
    public final pj6[] j;
    public final z47 k;

    public rj6(String str, a51 a51Var, int i, List list, ci0 ci0Var) {
        this.a = str;
        this.b = a51Var;
        this.c = i;
        ArrayList arrayList = ci0Var.b;
        arrayList.getClass();
        HashSet hashSet = new HashSet(y14.Q(il0.j0(arrayList, 12)));
        gl0.Z0(arrayList, hashSet);
        this.d = hashSet;
        int i2 = 0;
        this.e = (String[]) arrayList.toArray(new String[0]);
        this.f = q23.i(ci0Var.d);
        this.g = (List[]) ci0Var.e.toArray(new List[0]);
        ArrayList arrayList2 = ci0Var.f;
        arrayList2.getClass();
        boolean[] zArr = new boolean[arrayList2.size()];
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            zArr[i2] = ((Boolean) it.next()).booleanValue();
            i2++;
        }
        this.h = zArr;
        String[] strArr = this.e;
        strArr.getClass();
        bl blVar = new bl(4, new jd(3, strArr));
        ArrayList arrayList3 = new ArrayList(il0.j0(blVar, 10));
        Iterator it2 = blVar.iterator();
        while (true) {
            hn1 hn1Var = (hn1) it2;
            if (!hn1Var.y.hasNext()) {
                this.i = x14.a0(arrayList3);
                this.j = q23.i(list);
                this.k = new z47(new gf4(11, this));
                return;
            }
            o43 o43Var = (o43) hn1Var.next();
            arrayList3.add(new Pair(o43Var.b, Integer.valueOf(o43Var.a)));
        }
    }

    public final String a() {
        return this.a;
    }

    public final Set b() {
        return this.d;
    }

    public final int c(String str) {
        str.getClass();
        Integer num = (Integer) this.i.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    public final int d() {
        return this.c;
    }

    public final String e(int i) {
        return this.e[i];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof rj6) {
            pj6 pj6Var = (pj6) obj;
            if (this.a.equals(pj6Var.a()) && Arrays.equals(this.j, ((rj6) obj).j)) {
                int iD = pj6Var.d();
                int i = this.c;
                if (i == iD) {
                    for (int i2 = 0; i2 < i; i2++) {
                        pj6[] pj6VarArr = this.f;
                        if (t73.d(pj6VarArr[i2].a(), pj6Var.g(i2).a()) && t73.d(pj6VarArr[i2].k(), pj6Var.g(i2).k())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final List f(int i) {
        return this.g[i];
    }

    public final pj6 g(int i) {
        return this.f[i];
    }

    public final List getAnnotations() {
        return dr1.x;
    }

    public final boolean h(int i) {
        return this.h[i];
    }

    public final int hashCode() {
        return ((Number) this.k.getValue()).intValue();
    }

    public final boolean isInline() {
        return false;
    }

    public final boolean isNullable() {
        return false;
    }

    public final a51 k() {
        return this.b;
    }

    public final String toString() {
        return pb6.T(this);
    }
}
