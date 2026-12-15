package defpackage;

import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r75 extends kb7 {
    public static final /* synthetic */ int n = 0;
    public final int e;
    public final cp6 f;
    public final int g;
    public final int h;
    public final int[] i;
    public final int[] j;
    public final kb7[] k;
    public final Object[] l;
    public final HashMap m;

    public r75(kb7[] kb7VarArr, Object[] objArr, cp6 cp6Var) {
        this.f = cp6Var;
        this.e = cp6Var.b.length;
        int length = kb7VarArr.length;
        this.k = kb7VarArr;
        this.i = new int[length];
        this.j = new int[length];
        this.l = objArr;
        this.m = new HashMap();
        int length2 = kb7VarArr.length;
        int i = 0;
        int iO = 0;
        int iH = 0;
        int i2 = 0;
        while (i < length2) {
            kb7 kb7Var = kb7VarArr[i];
            this.k[i2] = kb7Var;
            this.j[i2] = iO;
            this.i[i2] = iH;
            iO += kb7Var.o();
            iH += this.k[i2].h();
            this.m.put(objArr[i2], Integer.valueOf(i2));
            i++;
            i2++;
        }
        this.g = iO;
        this.h = iH;
    }

    public final int a(boolean z) {
        if (this.e != 0) {
            int iQ = 0;
            if (z) {
                int[] iArr = this.f.b;
                iQ = iArr.length > 0 ? iArr[0] : -1;
            }
            do {
                kb7[] kb7VarArr = this.k;
                if (!kb7VarArr[iQ].p()) {
                    return kb7VarArr[iQ].a(z) + this.j[iQ];
                }
                iQ = q(iQ, z);
            } while (iQ != -1);
        }
        return -1;
    }

    public final int b(Object obj) {
        int iB;
        if (obj instanceof Pair) {
            Pair pair = (Pair) obj;
            Object obj2 = pair.first;
            Object obj3 = pair.second;
            Integer num = (Integer) this.m.get(obj2);
            int iIntValue = num == null ? -1 : num.intValue();
            if (iIntValue != -1 && (iB = this.k[iIntValue].b(obj3)) != -1) {
                return this.i[iIntValue] + iB;
            }
        }
        return -1;
    }

    public final int c(boolean z) {
        int iR;
        int i = this.e;
        if (i != 0) {
            if (z) {
                int[] iArr = this.f.b;
                iR = iArr.length > 0 ? iArr[iArr.length - 1] : -1;
            } else {
                iR = i - 1;
            }
            do {
                kb7[] kb7VarArr = this.k;
                if (!kb7VarArr[iR].p()) {
                    return kb7VarArr[iR].c(z) + this.j[iR];
                }
                iR = r(iR, z);
            } while (iR != -1);
        }
        return -1;
    }

    public final int e(int i, int i2, boolean z) {
        int[] iArr = this.j;
        int iE = sq7.e(iArr, i + 1, false, false);
        int i3 = iArr[iE];
        kb7[] kb7VarArr = this.k;
        int iE2 = kb7VarArr[iE].e(i - i3, i2 != 2 ? i2 : 0, z);
        if (iE2 != -1) {
            return i3 + iE2;
        }
        int iQ = q(iE, z);
        while (iQ != -1 && kb7VarArr[iQ].p()) {
            iQ = q(iQ, z);
        }
        if (iQ != -1) {
            return kb7VarArr[iQ].a(z) + iArr[iQ];
        }
        if (i2 == 2) {
            return a(z);
        }
        return -1;
    }

    public final hb7 f(int i, hb7 hb7Var, boolean z) {
        int[] iArr = this.i;
        int iE = sq7.e(iArr, i + 1, false, false);
        int i2 = this.j[iE];
        this.k[iE].f(i - iArr[iE], hb7Var, z);
        hb7Var.c += i2;
        if (z) {
            Object obj = this.l[iE];
            Object obj2 = hb7Var.b;
            obj2.getClass();
            hb7Var.b = Pair.create(obj, obj2);
        }
        return hb7Var;
    }

    public final hb7 g(Object obj, hb7 hb7Var) {
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        Integer num = (Integer) this.m.get(obj2);
        int iIntValue = num == null ? -1 : num.intValue();
        int i = this.j[iIntValue];
        this.k[iIntValue].g(obj3, hb7Var);
        hb7Var.c += i;
        hb7Var.b = obj;
        return hb7Var;
    }

    public final int h() {
        return this.h;
    }

    public final int k(int i, int i2, boolean z) {
        int[] iArr = this.j;
        int iE = sq7.e(iArr, i + 1, false, false);
        int i3 = iArr[iE];
        kb7[] kb7VarArr = this.k;
        int iK = kb7VarArr[iE].k(i - i3, i2 != 2 ? i2 : 0, z);
        if (iK != -1) {
            return i3 + iK;
        }
        int iR = r(iE, z);
        while (iR != -1 && kb7VarArr[iR].p()) {
            iR = r(iR, z);
        }
        if (iR != -1) {
            return kb7VarArr[iR].c(z) + iArr[iR];
        }
        if (i2 == 2) {
            return c(z);
        }
        return -1;
    }

    public final Object l(int i) {
        int[] iArr = this.i;
        int iE = sq7.e(iArr, i + 1, false, false);
        return Pair.create(this.l[iE], this.k[iE].l(i - iArr[iE]));
    }

    public final jb7 m(int i, jb7 jb7Var, long j) {
        int[] iArr = this.j;
        int iE = sq7.e(iArr, i + 1, false, false);
        int i2 = iArr[iE];
        int i3 = this.i[iE];
        this.k[iE].m(i - i2, jb7Var, j);
        Object objCreate = this.l[iE];
        Object obj = jb7.p;
        Object obj2 = jb7Var.a;
        if (obj != obj2) {
            objCreate = Pair.create(objCreate, obj2);
        }
        jb7Var.a = objCreate;
        jb7Var.m += i3;
        jb7Var.n += i3;
        return jb7Var;
    }

    public final int o() {
        return this.g;
    }

    public final int q(int i, boolean z) {
        if (!z) {
            if (i < this.e - 1) {
                return i + 1;
            }
            return -1;
        }
        cp6 cp6Var = this.f;
        int i2 = cp6Var.c[i] + 1;
        int[] iArr = cp6Var.b;
        if (i2 < iArr.length) {
            return iArr[i2];
        }
        return -1;
    }

    public final int r(int i, boolean z) {
        if (!z) {
            if (i > 0) {
                return i - 1;
            }
            return -1;
        }
        cp6 cp6Var = this.f;
        int i2 = cp6Var.c[i] - 1;
        if (i2 >= 0) {
            return cp6Var.b[i2];
        }
        return -1;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public r75(ArrayList arrayList, cp6 cp6Var) {
        kb7[] kb7VarArr = new kb7[arrayList.size()];
        Iterator it = arrayList.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            kb7VarArr[i2] = ((h94) it.next()).b();
            i2++;
        }
        Object[] objArr = new Object[arrayList.size()];
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            objArr[i] = ((h94) it2.next()).a();
            i++;
        }
        this(kb7VarArr, objArr, cp6Var);
    }
}
