package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a05 extends ex5 {
    public RecyclerView a;
    public final es6 b = new es6(this);
    public my4 c;
    public my4 d;

    public static int b(View view, kx kxVar) {
        return ((kxVar.i(view) / 2) + kxVar.k(view)) - ((kxVar.r() / 2) + kxVar.q());
    }

    public static View c(cx5 cx5Var, kx kxVar) {
        int iV = cx5Var.v();
        View view = null;
        if (iV == 0) {
            return null;
        }
        int iR = (kxVar.r() / 2) + kxVar.q();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < iV; i2++) {
            View viewU = cx5Var.u(i2);
            int iAbs = Math.abs(((kxVar.i(viewU) / 2) + kxVar.k(viewU)) - iR);
            if (iAbs < i) {
                view = viewU;
                i = iAbs;
            }
        }
        return view;
    }

    public final int[] a(cx5 cx5Var, View view) {
        int[] iArr = new int[2];
        if (cx5Var.d()) {
            iArr[0] = b(view, d(cx5Var));
        } else {
            iArr[0] = 0;
        }
        if (cx5Var.e()) {
            iArr[1] = b(view, e(cx5Var));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    public final kx d(cx5 cx5Var) {
        my4 my4Var = this.d;
        if (my4Var == null || ((cx5) my4Var.b) != cx5Var) {
            this.d = new my4(cx5Var, 0);
        }
        return this.d;
    }

    public final kx e(cx5 cx5Var) {
        my4 my4Var = this.c;
        if (my4Var == null || ((cx5) my4Var.b) != cx5Var) {
            this.c = new my4(cx5Var, 1);
        }
        return this.c;
    }

    public final void f() {
        cx5 layoutManager;
        View viewC;
        RecyclerView recyclerView = this.a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null) {
            return;
        }
        if (layoutManager.e()) {
            viewC = c(layoutManager, e(layoutManager));
        } else {
            viewC = layoutManager.d() ? c(layoutManager, d(layoutManager)) : null;
        }
        if (viewC == null) {
            return;
        }
        int[] iArrA = a(layoutManager, viewC);
        int i = iArrA[0];
        if (i == 0 && iArrA[1] == 0) {
            return;
        }
        this.a.e0(i, iArrA[1], false);
    }
}
