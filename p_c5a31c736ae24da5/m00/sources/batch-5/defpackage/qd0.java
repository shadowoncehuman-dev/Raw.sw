package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.behavior.HideViewOnScrollBehavior;
import java.util.WeakHashMap;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qd0 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;

    public /* synthetic */ qd0(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i = this.x;
        Object obj = this.y;
        switch (i) {
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                fs1 fs1Var = (fs1) obj;
                AccessibilityManager accessibilityManager = fs1Var.Q;
                if (fs1Var.R != null && accessibilityManager != null && fs1Var.isAttachedToWindow()) {
                    accessibilityManager.addTouchExplorationStateChangeListener(fs1Var.R);
                    break;
                }
                break;
            case 2:
                View view2 = (View) obj;
                view2.removeOnAttachStateChangeListener(this);
                WeakHashMap weakHashMap = nw7.a;
                view2.requestApplyInsets();
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        AccessibilityManager accessibilityManager;
        AccessibilityManager accessibilityManager2;
        AccessibilityManager accessibilityManager3;
        int i = this.x;
        Object obj = this.y;
        switch (i) {
            case 0:
                td0 td0Var = (td0) obj;
                ViewTreeObserver viewTreeObserver = td0Var.V;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        td0Var.V = view.getViewTreeObserver();
                    }
                    td0Var.V.removeGlobalOnLayoutListener(td0Var.G);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                fs1 fs1Var = (fs1) obj;
                AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = fs1Var.R;
                if (touchExplorationStateChangeListener != null && (accessibilityManager = fs1Var.Q) != null) {
                    accessibilityManager.removeTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
                    break;
                }
                break;
            case 2:
                break;
            case 3:
                HideBottomViewOnScrollBehavior hideBottomViewOnScrollBehavior = (HideBottomViewOnScrollBehavior) obj;
                is2 is2Var = hideBottomViewOnScrollBehavior.h;
                if (is2Var != null && (accessibilityManager2 = hideBottomViewOnScrollBehavior.g) != null) {
                    accessibilityManager2.removeTouchExplorationStateChangeListener(is2Var);
                    hideBottomViewOnScrollBehavior.h = null;
                    break;
                }
                break;
            case 4:
                HideViewOnScrollBehavior hideViewOnScrollBehavior = (HideViewOnScrollBehavior) obj;
                is2 is2Var2 = hideViewOnScrollBehavior.c;
                if (is2Var2 != null && (accessibilityManager3 = hideViewOnScrollBehavior.b) != null) {
                    accessibilityManager3.removeTouchExplorationStateChangeListener(is2Var2);
                    hideViewOnScrollBehavior.c = null;
                    break;
                }
                break;
            default:
                ty6 ty6Var = (ty6) obj;
                ViewTreeObserver viewTreeObserver2 = ty6Var.M;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        ty6Var.M = view.getViewTreeObserver();
                    }
                    ty6Var.M.removeGlobalOnLayoutListener(ty6Var.G);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    private final void c(View view) {
    }

    private final void d(View view) {
    }

    private final void e(View view) {
    }
}
