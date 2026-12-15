package defpackage;

import android.content.Context;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ec7 implements zb4 {
    public jb4 x;
    public mb4 y;
    public final /* synthetic */ Toolbar z;

    public ec7(Toolbar toolbar) {
        this.z = toolbar;
    }

    @Override // defpackage.zb4
    public final void c(boolean z) {
        if (this.y != null) {
            jb4 jb4Var = this.x;
            if (jb4Var != null) {
                int size = jb4Var.f.size();
                for (int i = 0; i < size; i++) {
                    if (this.x.getItem(i) == this.y) {
                        return;
                    }
                }
            }
            g(this.y);
        }
    }

    @Override // defpackage.zb4
    public final boolean e(f27 f27Var) {
        return false;
    }

    @Override // defpackage.zb4
    public final boolean f() {
        return false;
    }

    @Override // defpackage.zb4
    public final boolean g(mb4 mb4Var) {
        Toolbar toolbar = this.z;
        KeyEvent.Callback callback = toolbar.F;
        if (callback instanceof xk0) {
            ((xk0) callback).onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.F);
        toolbar.removeView(toolbar.E);
        toolbar.F = null;
        ArrayList arrayList = toolbar.e0;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.y = null;
        toolbar.requestLayout();
        mb4Var.C = false;
        mb4Var.n.p(false);
        toolbar.v();
        return true;
    }

    @Override // defpackage.zb4
    public final int getId() {
        return 0;
    }

    @Override // defpackage.zb4
    public final boolean j(mb4 mb4Var) {
        Toolbar toolbar = this.z;
        toolbar.c();
        ViewParent parent = toolbar.E.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.E);
            }
            toolbar.addView(toolbar.E);
        }
        View actionView = mb4Var.getActionView();
        toolbar.F = actionView;
        this.y = mb4Var;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.F);
            }
            fc7 fc7VarH = Toolbar.h();
            fc7VarH.a = (toolbar.K & 112) | 8388611;
            fc7VarH.b = 2;
            toolbar.F.setLayoutParams(fc7VarH);
            toolbar.addView(toolbar.F);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((fc7) childAt.getLayoutParams()).b != 2 && childAt != toolbar.x) {
                toolbar.removeViewAt(childCount);
                toolbar.e0.add(childAt);
            }
        }
        toolbar.requestLayout();
        mb4Var.C = true;
        mb4Var.n.p(false);
        KeyEvent.Callback callback = toolbar.F;
        if (callback instanceof xk0) {
            ((xk0) callback).onActionViewExpanded();
        }
        toolbar.v();
        return true;
    }

    @Override // defpackage.zb4
    public final void l(Context context, jb4 jb4Var) {
        mb4 mb4Var;
        jb4 jb4Var2 = this.x;
        if (jb4Var2 != null && (mb4Var = this.y) != null) {
            jb4Var2.d(mb4Var);
        }
        this.x = jb4Var;
    }

    @Override // defpackage.zb4
    public final Parcelable m() {
        return null;
    }

    @Override // defpackage.zb4
    public final void h(Parcelable parcelable) {
    }

    @Override // defpackage.zb4
    public final void b(jb4 jb4Var, boolean z) {
    }
}
