package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import com.testranker.android.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class v6 implements zb4 {
    public final LayoutInflater A;
    public yb4 B;
    public bc4 E;
    public int F;
    public t6 G;
    public Drawable H;
    public boolean I;
    public boolean J;
    public boolean K;
    public int L;
    public int M;
    public int N;
    public boolean O;
    public r6 Q;
    public r6 R;
    public jl2 S;
    public s6 T;
    public int V;
    public final Context x;
    public Context y;
    public jb4 z;
    public final int C = R.layout.abc_action_menu_layout;
    public final int D = R.layout.abc_action_menu_item_layout;
    public final SparseBooleanArray P = new SparseBooleanArray();
    public final j18 U = new j18(2, this);

    public v6(Context context) {
        this.x = context;
        this.A = LayoutInflater.from(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View a(mb4 mb4Var, View view, ViewGroup viewGroup) {
        View actionView = mb4Var.getActionView();
        if (actionView == null || mb4Var.e()) {
            ac4 ac4Var = view instanceof ac4 ? (ac4) view : (ac4) this.A.inflate(this.D, viewGroup, false);
            ac4Var.c(mb4Var);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) ac4Var;
            actionMenuItemView.setItemInvoker((ActionMenuView) this.E);
            if (this.T == null) {
                this.T = new s6(this);
            }
            actionMenuItemView.setPopupCallback(this.T);
            actionView = (View) ac4Var;
        }
        actionView.setVisibility(mb4Var.C ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof x6)) {
            actionView.setLayoutParams(ActionMenuView.k(layoutParams));
        }
        return actionView;
    }

    public final void b(jb4 jb4Var, boolean z) {
        d();
        r6 r6Var = this.R;
        if (r6Var != null && r6Var.b()) {
            ((tb4) r6Var).j.dismiss();
        }
        yb4 yb4Var = this.B;
        if (yb4Var != null) {
            yb4Var.b(jb4Var, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(boolean z) {
        int i;
        ViewGroup viewGroup = (ViewGroup) this.E;
        ArrayList arrayList = null;
        boolean z2 = false;
        if (viewGroup != null) {
            jb4 jb4Var = this.z;
            if (jb4Var != null) {
                jb4Var.i();
                ArrayList arrayListL = this.z.l();
                int size = arrayListL.size();
                i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    mb4 mb4Var = (mb4) arrayListL.get(i2);
                    if ((mb4Var.x & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i);
                        mb4 itemData = childAt instanceof ac4 ? ((ac4) childAt).getItemData() : null;
                        View viewA = a(mb4Var, childAt, viewGroup);
                        if (mb4Var != itemData) {
                            viewA.setPressed(false);
                            viewA.jumpDrawablesToCurrentState();
                        }
                        if (viewA != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) viewA.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(viewA);
                            }
                            ((ViewGroup) this.E).addView(viewA, i);
                        }
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            while (i < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i) == this.G) {
                    i++;
                } else {
                    viewGroup.removeViewAt(i);
                }
            }
        }
        ((View) this.E).requestLayout();
        jb4 jb4Var2 = this.z;
        if (jb4Var2 != null) {
            jb4Var2.i();
            ArrayList arrayList2 = jb4Var2.i;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                nb4 nb4Var = ((mb4) arrayList2.get(i3)).A;
            }
        }
        jb4 jb4Var3 = this.z;
        if (jb4Var3 != null) {
            jb4Var3.i();
            arrayList = jb4Var3.j;
        }
        if (this.J && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z2 = !((mb4) arrayList.get(0)).C;
            } else if (size3 > 0) {
                z2 = true;
            }
        }
        t6 t6Var = this.G;
        if (z2) {
            if (t6Var == null) {
                this.G = new t6(this, this.x);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.G.getParent();
            if (viewGroup3 != this.E) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.G);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.E;
                t6 t6Var2 = this.G;
                actionMenuView.getClass();
                x6 x6VarJ = ActionMenuView.j();
                x6VarJ.a = true;
                actionMenuView.addView(t6Var2, x6VarJ);
            }
        } else if (t6Var != null) {
            Object parent = t6Var.getParent();
            Object obj = this.E;
            if (parent == obj) {
                ((ViewGroup) obj).removeView(this.G);
            }
        }
        ((ActionMenuView) this.E).setOverflowReserved(this.J);
    }

    public final boolean d() {
        Object obj;
        jl2 jl2Var = this.S;
        if (jl2Var != null && (obj = this.E) != null) {
            ((View) obj).removeCallbacks(jl2Var);
            this.S = null;
            return true;
        }
        r6 r6Var = this.Q;
        if (r6Var == null) {
            return false;
        }
        if (r6Var.b()) {
            ((tb4) r6Var).j.dismiss();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean e(f27 f27Var) {
        boolean z;
        if (f27Var.hasVisibleItems()) {
            f27 f27Var2 = f27Var;
            while (true) {
                jb4 jb4Var = f27Var2.z;
                if (jb4Var == this.z) {
                    break;
                }
                f27Var2 = (f27) jb4Var;
            }
            mb4 mb4Var = f27Var2.A;
            ViewGroup viewGroup = (ViewGroup) this.E;
            View view = null;
            view = null;
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if ((childAt instanceof ac4) && ((ac4) childAt).getItemData() == mb4Var) {
                        view = childAt;
                        break;
                    }
                }
            }
            if (view != null) {
                this.V = f27Var.A.a;
                int size = ((jb4) f27Var).f.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        z = false;
                        break;
                    }
                    MenuItem item = f27Var.getItem(i2);
                    if (item.isVisible() && item.getIcon() != null) {
                        z = true;
                        break;
                    }
                    i2++;
                }
                r6 r6Var = new r6(this, this.y, f27Var, view);
                this.R = r6Var;
                ((tb4) r6Var).h = z;
                rb4 rb4Var = ((tb4) r6Var).j;
                if (rb4Var != null) {
                    rb4Var.q(z);
                }
                r6 r6Var2 = this.R;
                if (!r6Var2.b()) {
                    if (((tb4) r6Var2).f == null) {
                        a66.m("MenuPopupHelper cannot be used without an anchor");
                        return false;
                    }
                    r6Var2.d(0, 0, false, false);
                }
                yb4 yb4Var = this.B;
                if (yb4Var != null) {
                    yb4Var.Q(f27Var);
                }
                return true;
            }
        }
        return false;
    }

    public final boolean f() {
        int size;
        ArrayList arrayListL;
        int i;
        boolean z;
        v6 v6Var = this;
        jb4 jb4Var = v6Var.z;
        if (jb4Var != null) {
            arrayListL = jb4Var.l();
            size = arrayListL.size();
        } else {
            size = 0;
            arrayListL = null;
        }
        int i2 = v6Var.N;
        int i3 = v6Var.M;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) v6Var.E;
        int i4 = 0;
        boolean z2 = false;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            i = 2;
            z = true;
            if (i4 >= size) {
                break;
            }
            mb4 mb4Var = (mb4) arrayListL.get(i4);
            int i7 = mb4Var.y;
            if ((i7 & 2) == 2) {
                i5++;
            } else if ((i7 & 1) == 1) {
                i6++;
            } else {
                z2 = true;
            }
            if (v6Var.O && mb4Var.C) {
                i2 = 0;
            }
            i4++;
        }
        if (v6Var.J && (z2 || i6 + i5 > i2)) {
            i2--;
        }
        int i8 = i2 - i5;
        SparseBooleanArray sparseBooleanArray = v6Var.P;
        sparseBooleanArray.clear();
        int i9 = 0;
        int i10 = 0;
        while (i9 < size) {
            mb4 mb4Var2 = (mb4) arrayListL.get(i9);
            int i11 = mb4Var2.y;
            boolean z3 = (i11 & 2) == i ? z : false;
            int i12 = mb4Var2.b;
            if (z3) {
                View viewA = v6Var.a(mb4Var2, null, viewGroup);
                viewA.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredWidth = viewA.getMeasuredWidth();
                i3 -= measuredWidth;
                if (i10 == 0) {
                    i10 = measuredWidth;
                }
                if (i12 != 0) {
                    sparseBooleanArray.put(i12, z);
                }
                mb4Var2.f(z);
            } else {
                if ((i11 & 1) == (z ? 1 : 0)) {
                    boolean z4 = sparseBooleanArray.get(i12);
                    boolean z5 = ((i8 > 0 || z4) && i3 > 0) ? z : false;
                    if (z5) {
                        View viewA2 = v6Var.a(mb4Var2, null, viewGroup);
                        viewA2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        int measuredWidth2 = viewA2.getMeasuredWidth();
                        i3 -= measuredWidth2;
                        if (i10 == 0) {
                            i10 = measuredWidth2;
                        }
                        z5 &= i3 + i10 > 0;
                    }
                    if (z5 && i12 != 0) {
                        sparseBooleanArray.put(i12, true);
                    } else if (z4) {
                        sparseBooleanArray.put(i12, false);
                        for (int i13 = 0; i13 < i9; i13++) {
                            mb4 mb4Var3 = (mb4) arrayListL.get(i13);
                            if (mb4Var3.b == i12) {
                                if ((mb4Var3.x & 32) == 32) {
                                    i8++;
                                }
                                mb4Var3.f(false);
                            }
                        }
                    }
                    if (z5) {
                        i8--;
                    }
                    mb4Var2.f(z5);
                } else {
                    mb4Var2.f(false);
                }
                i9++;
                i = 2;
                v6Var = this;
                z = true;
            }
            i9++;
            i = 2;
            v6Var = this;
            z = true;
        }
        return z;
    }

    public final boolean g(mb4 mb4Var) {
        return false;
    }

    public final int getId() {
        return this.F;
    }

    public final void h(Parcelable parcelable) {
        int i;
        MenuItem menuItemFindItem;
        if ((parcelable instanceof u6) && (i = ((u6) parcelable).x) > 0 && (menuItemFindItem = this.z.findItem(i)) != null) {
            e((f27) menuItemFindItem.getSubMenu());
        }
    }

    public final void i(yb4 yb4Var) {
        throw null;
    }

    public final boolean j(mb4 mb4Var) {
        return false;
    }

    public final boolean k() {
        r6 r6Var = this.Q;
        return r6Var != null && r6Var.b();
    }

    public final void l(Context context, jb4 jb4Var) {
        this.y = context;
        LayoutInflater.from(context);
        this.z = jb4Var;
        Resources resources = context.getResources();
        if (!this.K) {
            this.J = true;
        }
        int i = 2;
        this.L = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i2 = configuration.screenWidthDp;
        int i3 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i2 > 600 || ((i2 > 960 && i3 > 720) || (i2 > 720 && i3 > 960))) {
            i = 5;
        } else if (i2 >= 500 || ((i2 > 640 && i3 > 480) || (i2 > 480 && i3 > 640))) {
            i = 4;
        } else if (i2 >= 360) {
            i = 3;
        }
        this.N = i;
        int measuredWidth = this.L;
        if (this.J) {
            if (this.G == null) {
                t6 t6Var = new t6(this, this.x);
                this.G = t6Var;
                if (this.I) {
                    t6Var.setImageDrawable(this.H);
                    this.H = null;
                    this.I = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.G.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.G.getMeasuredWidth();
        } else {
            this.G = null;
        }
        this.M = measuredWidth;
        float f = resources.getDisplayMetrics().density;
    }

    public final Parcelable m() {
        u6 u6Var = new u6();
        u6Var.x = this.V;
        return u6Var;
    }

    public final boolean n() {
        jb4 jb4Var;
        if (this.J && !k() && (jb4Var = this.z) != null && this.E != null && this.S == null) {
            jb4Var.i();
            if (!jb4Var.j.isEmpty()) {
                jl2 jl2Var = new jl2(this, new r6(this, this.y, this.z, this.G), 2, false);
                this.S = jl2Var;
                ((View) this.E).post(jl2Var);
                return true;
            }
        }
        return false;
    }
}
