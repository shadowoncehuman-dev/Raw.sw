package defpackage;

import android.content.Context;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.MenuItem;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sl4 implements zb4 {
    public w30 x;
    public boolean y;
    public int z;

    public final void c(boolean z) {
        ol4 ol4Var;
        qt qtVar;
        if (this.y) {
            return;
        }
        w30 w30Var = this.x;
        if (z) {
            w30Var.a();
            return;
        }
        ol4 ol4Var2 = w30Var.m0;
        if (ol4Var2 == null || w30Var.D == null) {
            return;
        }
        w30Var.l0.y = true;
        ol4Var2.b();
        w30Var.l0.y = false;
        if (w30Var.D != null && (ol4Var = w30Var.m0) != null && ol4Var.b.size() == w30Var.D.length) {
            for (int i = 0; i < w30Var.D.length; i++) {
                if (!(w30Var.m0.a(i) instanceof hk1) || (w30Var.D[i] instanceof il4)) {
                    boolean z2 = w30Var.m0.a(i).hasSubMenu() && !(w30Var.D[i] instanceof tl4);
                    boolean z3 = (w30Var.m0.a(i).hasSubMenu() || (w30Var.D[i] instanceof ml4)) ? false : true;
                    if ((w30Var.m0.a(i) instanceof hk1) || (!z2 && !z3)) {
                    }
                }
            }
            int i2 = w30Var.E;
            int size = w30Var.m0.b.size();
            for (int i3 = 0; i3 < size; i3++) {
                MenuItem menuItemA = w30Var.m0.a(i3);
                if (menuItemA.isChecked()) {
                    w30Var.setCheckedItem(menuItemA);
                    w30Var.E = menuItemA.getItemId();
                    w30Var.F = i3;
                }
            }
            if (i2 != w30Var.E && (qtVar = w30Var.x) != null) {
                df7.a(w30Var, qtVar);
            }
            int i4 = w30Var.B;
            boolean z4 = i4 != -1 ? i4 == 0 : w30Var.getCurrentVisibleContentItemCount() > 3;
            for (int i5 = 0; i5 < size; i5++) {
                w30Var.l0.y = true;
                w30Var.D[i5].setExpanded(w30Var.r0);
                pl4 pl4Var = w30Var.D[i5];
                if (pl4Var instanceof ml4) {
                    ml4 ml4Var = (ml4) pl4Var;
                    ml4Var.setLabelVisibilityMode(w30Var.B);
                    ml4Var.setItemIconGravity(w30Var.C);
                    ml4Var.setItemGravity(w30Var.h0);
                    ml4Var.setShifting(z4);
                }
                if (w30Var.m0.a(i5) instanceof mb4) {
                    w30Var.D[i5].c((mb4) w30Var.m0.a(i5));
                }
                w30Var.l0.y = false;
            }
            return;
        }
        w30Var.a();
    }

    public final boolean e(f27 f27Var) {
        return false;
    }

    public final boolean f() {
        return false;
    }

    public final boolean g(mb4 mb4Var) {
        return false;
    }

    public final int getId() {
        return this.z;
    }

    public final void h(Parcelable parcelable) {
        if (parcelable instanceof rl4) {
            w30 w30Var = this.x;
            rl4 rl4Var = (rl4) parcelable;
            int i = rl4Var.x;
            int size = w30Var.m0.b.size();
            for (int i2 = 0; i2 < size; i2++) {
                MenuItem menuItemA = w30Var.m0.a(i2);
                if (i == menuItemA.getItemId()) {
                    w30Var.E = i;
                    w30Var.F = i2;
                    w30Var.setCheckedItem(menuItemA);
                    break;
                }
            }
            Context context = this.x.getContext();
            w05 w05Var = rl4Var.y;
            SparseArray sparseArray = new SparseArray(w05Var.size());
            for (int i3 = 0; i3 < w05Var.size(); i3++) {
                int iKeyAt = w05Var.keyAt(i3);
                jw jwVar = (jw) w05Var.valueAt(i3);
                sparseArray.put(iKeyAt, jwVar != null ? new iw(context, jwVar) : null);
            }
            w30 w30Var2 = this.x;
            SparseArray sparseArray2 = w30Var2.S;
            for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                int iKeyAt2 = sparseArray.keyAt(i4);
                if (sparseArray2.indexOfKey(iKeyAt2) < 0) {
                    sparseArray2.append(iKeyAt2, (iw) sparseArray.get(iKeyAt2));
                }
            }
            pl4[] pl4VarArr = w30Var2.D;
            if (pl4VarArr != null) {
                for (pl4 pl4Var : pl4VarArr) {
                    if (pl4Var instanceof ml4) {
                        ml4 ml4Var = (ml4) pl4Var;
                        iw iwVar = (iw) sparseArray2.get(ml4Var.getId());
                        if (iwVar != null) {
                            ml4Var.setBadge(iwVar);
                        }
                    }
                }
            }
        }
    }

    public final boolean j(mb4 mb4Var) {
        return false;
    }

    public final void l(Context context, jb4 jb4Var) {
        this.x.b(jb4Var);
    }

    public final Parcelable m() {
        rl4 rl4Var = new rl4();
        rl4Var.x = this.x.getSelectedItemId();
        SparseArray<iw> badgeDrawables = this.x.getBadgeDrawables();
        w05 w05Var = new w05();
        for (int i = 0; i < badgeDrawables.size(); i++) {
            int iKeyAt = badgeDrawables.keyAt(i);
            iw iwVarValueAt = badgeDrawables.valueAt(i);
            w05Var.put(iKeyAt, iwVarValueAt != null ? iwVarValueAt.B.a : null);
        }
        rl4Var.y = w05Var;
        return rl4Var;
    }

    public final void b(jb4 jb4Var, boolean z) {
    }
}
