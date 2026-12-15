package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r36 implements k21, h21 {
    public int A = -1;
    public rk3 B;
    public List C;
    public int D;
    public volatile cf4 E;
    public File F;
    public s36 G;
    public final s51 x;
    public final r51 y;
    public int z;

    public r36(r51 r51Var, s51 s51Var) {
        this.y = r51Var;
        this.x = s51Var;
    }

    public final boolean b() {
        List list;
        ArrayList arrayListV;
        ArrayList arrayListA = this.y.a();
        boolean z = false;
        if (!arrayListA.isEmpty()) {
            r51 r51Var = this.y;
            e06 e06VarA = r51Var.c.a();
            Class<?> cls = r51Var.d.getClass();
            Class cls2 = r51Var.g;
            Class cls3 = r51Var.k;
            d68 d68Var = e06VarA.h;
            gh4 gh4Var = (gh4) ((AtomicReference) d68Var.y).getAndSet(null);
            if (gh4Var == null) {
                gh4Var = new gh4(cls, cls2, cls3);
            } else {
                gh4Var.a = cls;
                gh4Var.b = cls2;
                gh4Var.c = cls3;
            }
            synchronized (((ok) d68Var.z)) {
                list = (List) ((ok) d68Var.z).get(gh4Var);
            }
            ((AtomicReference) d68Var.y).set(gh4Var);
            List list2 = list;
            if (list == null) {
                ArrayList arrayList = new ArrayList();
                s58 s58Var = e06VarA.a;
                synchronized (s58Var) {
                    arrayListV = ((r57) s58Var.y).v(cls);
                }
                Iterator it = arrayListV.iterator();
                while (it.hasNext()) {
                    for (Class cls4 : e06VarA.c.h((Class) it.next(), cls2)) {
                        if (!e06VarA.f.l(cls4, cls3).isEmpty() && !arrayList.contains(cls4)) {
                            arrayList.add(cls4);
                        }
                    }
                }
                d68 d68Var2 = e06VarA.h;
                List listUnmodifiableList = Collections.unmodifiableList(arrayList);
                synchronized (((ok) d68Var2.z)) {
                    ((ok) d68Var2.z).put(new gh4(cls, cls2, cls3), listUnmodifiableList);
                }
                list2 = arrayList;
            }
            if (!list2.isEmpty()) {
                while (true) {
                    List list3 = this.C;
                    if (list3 != null && this.D < list3.size()) {
                        this.E = null;
                        while (!z && this.D < this.C.size()) {
                            List list4 = this.C;
                            int i = this.D;
                            this.D = i + 1;
                            df4 df4Var = (df4) list4.get(i);
                            File file = this.F;
                            r51 r51Var2 = this.y;
                            this.E = df4Var.b(file, r51Var2.e, r51Var2.f, r51Var2.i);
                            if (this.E != null && this.y.c(this.E.c.b()) != null) {
                                this.E.c.d(this.y.o, this);
                                z = true;
                            }
                        }
                        return z;
                    }
                    int i2 = this.A + 1;
                    this.A = i2;
                    if (i2 >= list2.size()) {
                        int i3 = this.z + 1;
                        this.z = i3;
                        if (i3 >= arrayListA.size()) {
                            break;
                        }
                        this.A = 0;
                    }
                    rk3 rk3Var = (rk3) arrayListA.get(this.z);
                    Class cls5 = (Class) list2.get(this.A);
                    oe7 oe7VarE = this.y.e(cls5);
                    r51 r51Var3 = this.y;
                    this.G = new s36(r51Var3.c.a, rk3Var, r51Var3.n, r51Var3.e, r51Var3.f, oe7VarE, cls5, r51Var3.i);
                    File fileP = r51Var3.h.a().P(this.G);
                    this.F = fileP;
                    if (fileP != null) {
                        this.B = rk3Var;
                        this.C = this.y.c.a().f(fileP);
                        this.D = 0;
                    }
                }
            } else if (!File.class.equals(this.y.k)) {
                StringBuilder sb = new StringBuilder("Failed to find any load path from ");
                sb.append(this.y.d.getClass());
                Class cls6 = this.y.k;
                sb.append(" to ");
                sb.append(cls6);
                throw new IllegalStateException(sb.toString());
            }
        }
        return false;
    }

    public final void cancel() {
        cf4 cf4Var = this.E;
        if (cf4Var != null) {
            cf4Var.c.cancel();
        }
    }

    public final void e(Exception exc) {
        this.x.a(this.G, exc, this.E.c, u21.A);
    }

    public final void s(Object obj) {
        this.x.c(this.B, obj, this.E.c, u21.A, this.G);
    }
}
