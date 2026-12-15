package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yr2 extends w28 {
    public final void a(yd1 yd1Var) {
        pw pwVar = (pw) ((w28) this).b;
        int i = pwVar.s0;
        ee1 ee1Var = ((w28) this).h;
        Iterator it = ee1Var.l.iterator();
        int i2 = 0;
        int i3 = -1;
        while (it.hasNext()) {
            int i4 = ((ee1) it.next()).g;
            if (i3 == -1 || i4 < i3) {
                i3 = i4;
            }
            if (i2 < i4) {
                i2 = i4;
            }
        }
        if (i == 0 || i == 2) {
            ee1Var.d(i3 + pwVar.u0);
        } else {
            ee1Var.d(i2 + pwVar.u0);
        }
    }

    public final void d() {
        or0 or0Var = ((w28) this).b;
        if (or0Var instanceof pw) {
            ee1 ee1Var = ((w28) this).h;
            ee1Var.b = true;
            ArrayList arrayList = ee1Var.l;
            pw pwVar = (pw) or0Var;
            int i = pwVar.s0;
            boolean z = pwVar.t0;
            int i2 = 0;
            if (i == 0) {
                ee1Var.e = 4;
                while (i2 < ((zr2) pwVar).r0) {
                    or0 or0Var2 = ((zr2) pwVar).q0[i2];
                    if (z || or0Var2.g0 != 8) {
                        ee1 ee1Var2 = ((w28) or0Var2.d).h;
                        ee1Var2.k.add(ee1Var);
                        arrayList.add(ee1Var2);
                    }
                    i2++;
                }
                m(((w28) ((w28) this).b.d).h);
                m(((w28) ((w28) this).b.d).i);
                return;
            }
            if (i == 1) {
                ee1Var.e = 5;
                while (i2 < ((zr2) pwVar).r0) {
                    or0 or0Var3 = ((zr2) pwVar).q0[i2];
                    if (z || or0Var3.g0 != 8) {
                        ee1 ee1Var3 = ((w28) or0Var3.d).i;
                        ee1Var3.k.add(ee1Var);
                        arrayList.add(ee1Var3);
                    }
                    i2++;
                }
                m(((w28) ((w28) this).b.d).h);
                m(((w28) ((w28) this).b.d).i);
                return;
            }
            if (i == 2) {
                ee1Var.e = 6;
                while (i2 < ((zr2) pwVar).r0) {
                    or0 or0Var4 = ((zr2) pwVar).q0[i2];
                    if (z || or0Var4.g0 != 8) {
                        ee1 ee1Var4 = ((w28) or0Var4.e).h;
                        ee1Var4.k.add(ee1Var);
                        arrayList.add(ee1Var4);
                    }
                    i2++;
                }
                m(((w28) ((w28) this).b.e).h);
                m(((w28) ((w28) this).b.e).i);
                return;
            }
            if (i != 3) {
                return;
            }
            ee1Var.e = 7;
            while (i2 < ((zr2) pwVar).r0) {
                or0 or0Var5 = ((zr2) pwVar).q0[i2];
                if (z || or0Var5.g0 != 8) {
                    ee1 ee1Var5 = ((w28) or0Var5.e).i;
                    ee1Var5.k.add(ee1Var);
                    arrayList.add(ee1Var5);
                }
                i2++;
            }
            m(((w28) ((w28) this).b.e).h);
            m(((w28) ((w28) this).b.e).i);
        }
    }

    public final void e() {
        or0 or0Var = ((w28) this).b;
        if (or0Var instanceof pw) {
            int i = ((pw) or0Var).s0;
            ee1 ee1Var = ((w28) this).h;
            if (i == 0 || i == 1) {
                or0Var.Y = ee1Var.g;
            } else {
                or0Var.Z = ee1Var.g;
            }
        }
    }

    public final void f() {
        ((w28) this).c = null;
        ((w28) this).h.c();
    }

    public final boolean k() {
        return false;
    }

    public final void m(ee1 ee1Var) {
        ee1 ee1Var2 = ((w28) this).h;
        ee1Var2.k.add(ee1Var);
        ee1Var.l.add(ee1Var2);
    }
}
