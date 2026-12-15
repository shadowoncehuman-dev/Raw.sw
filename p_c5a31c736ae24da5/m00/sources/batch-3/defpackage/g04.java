package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g04 implements uv0, ma4 {
    public final i37 A;
    public na4 B;
    public long C;
    public final qi2 x;
    public final qi2 y;
    public final sr7 z;

    public g04(sr7 sr7Var, i37 i37Var) {
        new WeakHashMap();
        this.z = sr7Var;
        this.x = new qi2(new no2(this, sr7Var));
        this.y = new qi2(new no2(this, sr7Var));
        this.A = i37Var;
        na4 na4Var = (na4) i37Var.get();
        q58.v(na4Var, "mMemoryCacheParamsSupplier returned null");
        this.B = na4Var;
        this.C = SystemClock.uptimeMillis();
    }

    public static void f(tv0 tv0Var) {
        z98 z98Var;
        if (tv0Var == null || (z98Var = tv0Var.e) == null) {
            return;
        }
        ja0 ja0Var = (ja0) tv0Var.a;
        r57 r57Var = (r57) z98Var.y;
        synchronized (r57Var) {
            ((LinkedHashSet) r57Var.B).remove(ja0Var);
        }
    }

    public final synchronized boolean a(js jsVar) {
        return !this.y.x(jsVar).isEmpty();
    }

    public final s71 b(Object obj, s71 s71Var) {
        return c(obj, s71Var, null);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0079 */
    public final s71 c(Object obj, s71 s71Var, z98 z98Var) {
        tv0 tv0Var;
        s71 s71VarH;
        s71 s71VarI;
        boolean z;
        obj.getClass();
        s71Var.getClass();
        g();
        synchronized (this) {
            tv0Var = (tv0) this.x.V(obj);
            tv0 tv0Var2 = (tv0) this.y.V(obj);
            s71VarH = null;
            if (tv0Var2 != null) {
                synchronized (this) {
                    q58.w(!tv0Var2.d);
                    tv0Var2.d = true;
                    s71VarI = i(tv0Var2);
                }
                s71.w(s71VarI);
                f(tv0Var);
                e();
                return s71VarH;
            }
            s71VarI = null;
            int iG = this.z.g(s71Var.J());
            synchronized (this) {
                if (iG <= this.B.d) {
                    synchronized (this) {
                        int iV = this.y.v() - this.x.v();
                        if (iV <= this.B.b - 1) {
                            synchronized (this) {
                                z = this.y.B() - this.x.B() <= this.B.a - iG;
                            }
                        }
                    }
                }
            }
        }
        if (z) {
            tv0 tv0Var3 = new tv0(obj, s71Var, z98Var, -1);
            this.y.R(obj, tv0Var3);
            s71VarH = h(tv0Var3);
        }
        s71.w(s71VarI);
        f(tv0Var);
        e();
        return s71VarH;
    }

    public final synchronized void d(ArrayList arrayList) {
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                tv0 tv0Var = (tv0) it.next();
                synchronized (this) {
                    tv0Var.getClass();
                    q58.w(!tv0Var.d);
                    tv0Var.d = true;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0045 */
    /* JADX WARN: Code duplicated, block: B:19:0x004f */
    /* JADX WARN: Code duplicated, block: B:21:0x005f */
    /* JADX WARN: Code duplicated, block: B:24:0x0069 */
    /* JADX WARN: Code duplicated, block: B:25:0x0073 */
    public final void e() {
        int i;
        int iV;
        int iMin;
        int i2;
        int i3;
        ArrayList arrayListJ;
        Iterator it;
        Iterator it2;
        synchronized (this) {
            this.B.getClass();
            i = this.B.b;
            synchronized (this) {
                iV = this.y.v() - this.x.v();
            }
            arrayListJ = j(iMin, Math.min(i2, i3 - (this.y.B() - this.x.B())));
            d(arrayListJ);
            if (arrayListJ != null) {
                it2 = arrayListJ.iterator();
                while (it2.hasNext()) {
                    s71.w(i((tv0) it2.next()));
                }
            }
            if (arrayListJ != null) {
                it = arrayListJ.iterator();
                while (it.hasNext()) {
                    f((tv0) it.next());
                }
            }
        }
        iMin = Math.min(Integer.MAX_VALUE, i - iV);
        na4 na4Var = this.B;
        i2 = na4Var.c;
        i3 = na4Var.a;
        synchronized (this) {
            arrayListJ = j(iMin, Math.min(i2, i3 - (this.y.B() - this.x.B())));
            d(arrayListJ);
        }
        if (arrayListJ != null) {
            it2 = arrayListJ.iterator();
            while (it2.hasNext()) {
                s71.w(i((tv0) it2.next()));
            }
        }
        if (arrayListJ != null) {
            it = arrayListJ.iterator();
            while (it.hasNext()) {
                f((tv0) it.next());
            }
        }
    }

    public final synchronized void g() {
        long j = this.C;
        this.B.getClass();
        if (j + 300000 > SystemClock.uptimeMillis()) {
            return;
        }
        this.C = SystemClock.uptimeMillis();
        na4 na4Var = (na4) this.A.get();
        q58.v(na4Var, "mMemoryCacheParamsSupplier returned null");
        this.B = na4Var;
    }

    public final s71 get(Object obj) {
        tv0 tv0Var;
        Object obj2;
        s71 s71VarH;
        obj.getClass();
        synchronized (this) {
            try {
                tv0Var = (tv0) this.x.V(obj);
                qi2 qi2Var = this.y;
                synchronized (qi2Var) {
                    obj2 = ((LinkedHashMap) qi2Var.A).get(obj);
                }
                tv0 tv0Var2 = (tv0) obj2;
                s71VarH = tv0Var2 != null ? h(tv0Var2) : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        f(tv0Var);
        g();
        e();
        return s71VarH;
    }

    public final synchronized s71 h(tv0 tv0Var) {
        synchronized (this) {
            q58.w(!tv0Var.d);
            tv0Var.c++;
        }
        return s71.o0(tv0Var.b.J(), new d68(this, tv0Var, 20, false), s71.C);
        return s71.o0(tv0Var.b.J(), new d68(this, tv0Var, 20, false), s71.C);
    }

    public final int h0(t95 t95Var) {
        ArrayList arrayListW;
        ArrayList arrayListW2;
        synchronized (this) {
            arrayListW = this.x.W(t95Var);
            arrayListW2 = this.y.W(t95Var);
            d(arrayListW2);
        }
        Iterator it = arrayListW2.iterator();
        while (it.hasNext()) {
            s71.w(i((tv0) it.next()));
        }
        Iterator it2 = arrayListW.iterator();
        while (it2.hasNext()) {
            f((tv0) it2.next());
        }
        g();
        e();
        return arrayListW2.size();
    }

    public final synchronized s71 i(tv0 tv0Var) {
        tv0Var.getClass();
        return (tv0Var.d && tv0Var.c == 0) ? tv0Var.b : null;
    }

    public final synchronized ArrayList j(int i, int i2) {
        Object next;
        int iMax = Math.max(i, 0);
        int iMax2 = Math.max(i2, 0);
        if (this.x.v() <= iMax && this.x.B() <= iMax2) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (true) {
            if (this.x.v() <= iMax && this.x.B() <= iMax2) {
                return arrayList;
            }
            qi2 qi2Var = this.x;
            synchronized (qi2Var) {
                next = ((LinkedHashMap) qi2Var.A).isEmpty() ? null : ((LinkedHashMap) qi2Var.A).keySet().iterator().next();
            }
            if (next == null) {
                throw new IllegalStateException(String.format("key is null, but exclusiveEntries count: %d, size: %d", Integer.valueOf(this.x.v()), Integer.valueOf(this.x.B())));
            }
            this.x.V(next);
            arrayList.add((tv0) this.y.V(next));
        }
    }
}
