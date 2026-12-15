package defpackage;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tx5 extends f5 {
    public final RecyclerView d;
    public final sx5 e;

    public tx5(RecyclerView recyclerView) {
        this.d = recyclerView;
        sx5 sx5Var = this.e;
        if (sx5Var != null) {
            this.e = sx5Var;
        } else {
            this.e = new sx5(this);
        }
    }

    public final void c(View view, AccessibilityEvent accessibilityEvent) {
        super.c(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || this.d.L()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().U(accessibilityEvent);
        }
    }

    public final void d(v5 v5Var, View view) {
        ((f5) this).a.onInitializeAccessibilityNodeInfo(view, v5Var.a);
        RecyclerView recyclerView = this.d;
        if (recyclerView.L() || recyclerView.getLayoutManager() == null) {
            return;
        }
        cx5 layoutManager = recyclerView.getLayoutManager();
        RecyclerView recyclerView2 = layoutManager.b;
        layoutManager.V(recyclerView2.z, recyclerView2.D0, v5Var);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0079 */
    public final boolean g(View view, int i, Bundle bundle) {
        int iG;
        int iE;
        if (super.g(view, i, bundle)) {
            return true;
        }
        RecyclerView recyclerView = this.d;
        if (!recyclerView.L() && recyclerView.getLayoutManager() != null) {
            cx5 layoutManager = recyclerView.getLayoutManager();
            ox0 ox0Var = layoutManager.b.z;
            int iHeight = layoutManager.o;
            int iWidth = layoutManager.n;
            Rect rect = new Rect();
            if (layoutManager.b.getMatrix().isIdentity() && layoutManager.b.getGlobalVisibleRect(rect)) {
                iHeight = rect.height();
                iWidth = rect.width();
            }
            if (i == 4096) {
                iG = layoutManager.b.canScrollVertically(1) ? (iHeight - layoutManager.G()) - layoutManager.D() : 0;
                if (layoutManager.b.canScrollHorizontally(1)) {
                    iE = (iWidth - layoutManager.E()) - layoutManager.F();
                } else {
                    iE = 0;
                }
            } else if (i != 8192) {
                iG = 0;
                iE = 0;
            } else {
                iG = layoutManager.b.canScrollVertically(-1) ? -((iHeight - layoutManager.G()) - layoutManager.D()) : 0;
                if (layoutManager.b.canScrollHorizontally(-1)) {
                    iE = -((iWidth - layoutManager.E()) - layoutManager.F());
                } else {
                    iE = 0;
                }
            }
            if (iG != 0 || iE != 0) {
                layoutManager.b.e0(iE, iG, true);
                return true;
            }
        }
        return false;
    }
}
