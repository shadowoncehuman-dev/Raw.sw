package defpackage;

import android.util.Log;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ut6 {
    public int a;
    public int b;
    public final uf2 c;
    public final ArrayList d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public final ArrayList j;
    public final ArrayList k;
    public final ug2 l;

    public ut6(int i, int i2, ug2 ug2Var) {
        if (i == 0 || i2 == 0) {
            throw null;
        }
        uf2 uf2Var = ug2Var.c;
        uf2Var.getClass();
        if (i == 0 || i2 == 0) {
            throw null;
        }
        uf2Var.getClass();
        this.a = i;
        this.b = i2;
        this.c = uf2Var;
        this.d = new ArrayList();
        this.i = true;
        ArrayList arrayList = new ArrayList();
        this.j = arrayList;
        this.k = arrayList;
        this.l = ug2Var;
    }

    public final void a(ViewGroup viewGroup) {
        viewGroup.getClass();
        this.h = false;
        if (this.e) {
            return;
        }
        this.e = true;
        if (this.j.isEmpty()) {
            b();
            return;
        }
        for (tt6 tt6Var : gl0.b1(this.k)) {
            tt6Var.getClass();
            if (!tt6Var.b) {
                tt6Var.b(viewGroup);
            }
            tt6Var.b = true;
        }
    }

    public final void b() {
        this.h = false;
        if (!this.f) {
            if (kg2.L(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.f = true;
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }
        this.c.J = false;
        this.l.k();
    }

    public final void c(tt6 tt6Var) {
        tt6Var.getClass();
        ArrayList arrayList = this.j;
        if (arrayList.remove(tt6Var) && arrayList.isEmpty()) {
            b();
        }
    }

    public final void d(int i, int i2) {
        if (i == 0 || i2 == 0) {
            throw null;
        }
        int iY = bv0.y(i2);
        uf2 uf2Var = this.c;
        if (iY == 0) {
            if (this.a != 1) {
                if (kg2.L(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + uf2Var + " mFinalState = " + pa3.s(this.a) + " -> " + pa3.s(i) + '.');
                }
                this.a = i;
                return;
            }
            return;
        }
        if (iY == 1) {
            if (this.a == 1) {
                if (kg2.L(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + uf2Var + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + pa3.r(this.b) + " to ADDING.");
                }
                this.a = 2;
                this.b = 2;
                this.i = true;
                return;
            }
            return;
        }
        if (iY != 2) {
            return;
        }
        if (kg2.L(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: For fragment " + uf2Var + " mFinalState = " + pa3.s(this.a) + " -> REMOVED. mLifecycleImpact  = " + pa3.r(this.b) + " to REMOVING.");
        }
        this.a = 1;
        this.b = 3;
        this.i = true;
    }

    public final String toString() {
        StringBuilder sbN = bv0.n("Operation {", Integer.toHexString(System.identityHashCode(this)), "} {finalState = ");
        sbN.append(pa3.s(this.a));
        sbN.append(" lifecycleImpact = ");
        sbN.append(pa3.r(this.b));
        sbN.append(" fragment = ");
        sbN.append(this.c);
        sbN.append('}');
        return sbN.toString();
    }
}
