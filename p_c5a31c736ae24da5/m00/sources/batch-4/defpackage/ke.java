package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ke extends f5 {
    public final /* synthetic */ oe d;
    public final /* synthetic */ CoordinatorLayout e;
    public final /* synthetic */ AppBarLayout.BaseBehavior f;

    public ke(oe oeVar, CoordinatorLayout coordinatorLayout, AppBarLayout.BaseBehavior baseBehavior) {
        this.f = baseBehavior;
        this.d = oeVar;
        this.e = coordinatorLayout;
    }

    public final void d(v5 v5Var, View view) {
        ((f5) this).a.onInitializeAccessibilityNodeInfo(view, v5Var.a);
        v5Var.j(ScrollView.class.getName());
        oe oeVar = this.d;
        if (oeVar.getTotalScrollRange() == 0) {
            return;
        }
        CoordinatorLayout coordinatorLayout = this.e;
        AppBarLayout.BaseBehavior baseBehavior = this.f;
        View viewY = AppBarLayout.BaseBehavior.y(baseBehavior, coordinatorLayout);
        if (viewY == null) {
            return;
        }
        int childCount = oeVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (((me) oeVar.getChildAt(i).getLayoutParams()).a != 0) {
                if (baseBehavior.B() != (-oeVar.getTotalScrollRange())) {
                    v5Var.b(p5.i);
                    v5Var.p(true);
                }
                if (baseBehavior.B() != 0) {
                    if (!viewY.canScrollVertically(-1)) {
                        v5Var.b(p5.j);
                        v5Var.p(true);
                        return;
                    } else {
                        if ((-oeVar.getDownNestedPreScrollRange()) != 0) {
                            v5Var.b(p5.j);
                            v5Var.p(true);
                            return;
                        }
                        return;
                    }
                }
                return;
            }
        }
    }

    public final boolean g(View view, int i, Bundle bundle) {
        oe oeVar = this.d;
        if (i == 4096) {
            oeVar.setExpanded(false);
            return true;
        }
        if (i != 8192) {
            return super.g(view, i, bundle);
        }
        AppBarLayout.BaseBehavior baseBehavior = this.f;
        if (baseBehavior.B() != 0) {
            CoordinatorLayout coordinatorLayout = this.e;
            View viewY = AppBarLayout.BaseBehavior.y(baseBehavior, coordinatorLayout);
            if (!viewY.canScrollVertically(-1)) {
                oeVar.setExpanded(true);
                return true;
            }
            int i2 = -oeVar.getDownNestedPreScrollRange();
            if (i2 != 0) {
                baseBehavior.C(coordinatorLayout, this.d, viewY, 0, i2, new int[]{0, 0}, 1);
                return true;
            }
        }
        return false;
    }
}
