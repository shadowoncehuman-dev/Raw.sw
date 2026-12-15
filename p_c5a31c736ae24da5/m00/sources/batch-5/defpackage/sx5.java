package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sx5 extends f5 {
    public final tx5 d;
    public final WeakHashMap e = new WeakHashMap();

    public sx5(tx5 tx5Var) {
        this.d = tx5Var;
    }

    public final boolean a(View view, AccessibilityEvent accessibilityEvent) {
        f5 f5Var = (f5) this.e.get(view);
        return f5Var != null ? f5Var.a(view, accessibilityEvent) : ((f5) this).a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public final rr5 b(View view) {
        f5 f5Var = (f5) this.e.get(view);
        return f5Var != null ? f5Var.b(view) : super.b(view);
    }

    public final void c(View view, AccessibilityEvent accessibilityEvent) {
        f5 f5Var = (f5) this.e.get(view);
        if (f5Var != null) {
            f5Var.c(view, accessibilityEvent);
        } else {
            super.c(view, accessibilityEvent);
        }
    }

    public final void d(v5 v5Var, View view) {
        AccessibilityNodeInfo accessibilityNodeInfo = v5Var.a;
        tx5 tx5Var = this.d;
        RecyclerView recyclerView = tx5Var.d;
        RecyclerView recyclerView2 = tx5Var.d;
        boolean zL = recyclerView.L();
        View.AccessibilityDelegate accessibilityDelegate = ((f5) this).a;
        if (zL || recyclerView2.getLayoutManager() == null) {
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            return;
        }
        recyclerView2.getLayoutManager().W(v5Var, view);
        f5 f5Var = (f5) this.e.get(view);
        if (f5Var != null) {
            f5Var.d(v5Var, view);
        } else {
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        }
    }

    public final void e(View view, AccessibilityEvent accessibilityEvent) {
        f5 f5Var = (f5) this.e.get(view);
        if (f5Var != null) {
            f5Var.e(view, accessibilityEvent);
        } else {
            super.e(view, accessibilityEvent);
        }
    }

    public final boolean f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        f5 f5Var = (f5) this.e.get(viewGroup);
        return f5Var != null ? f5Var.f(viewGroup, view, accessibilityEvent) : ((f5) this).a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    public final boolean g(View view, int i, Bundle bundle) {
        tx5 tx5Var = this.d;
        RecyclerView recyclerView = tx5Var.d;
        RecyclerView recyclerView2 = tx5Var.d;
        if (recyclerView.L() || recyclerView2.getLayoutManager() == null) {
            return super.g(view, i, bundle);
        }
        f5 f5Var = (f5) this.e.get(view);
        if (f5Var != null) {
            if (f5Var.g(view, i, bundle)) {
                return true;
            }
        } else if (super.g(view, i, bundle)) {
            return true;
        }
        ox0 ox0Var = recyclerView2.getLayoutManager().b.z;
        return false;
    }

    public final void h(View view, int i) {
        f5 f5Var = (f5) this.e.get(view);
        if (f5Var != null) {
            f5Var.h(view, i);
        } else {
            super.h(view, i);
        }
    }

    public final void i(View view, AccessibilityEvent accessibilityEvent) {
        f5 f5Var = (f5) this.e.get(view);
        if (f5Var != null) {
            f5Var.i(view, accessibilityEvent);
        } else {
            super.i(view, accessibilityEvent);
        }
    }
}
