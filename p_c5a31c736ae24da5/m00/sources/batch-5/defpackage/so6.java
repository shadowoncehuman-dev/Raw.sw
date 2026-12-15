package defpackage;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.view.inputmethod.InputMethodManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class so6 implements br3, lw4 {
    public int A;
    public int B;
    public final qo6 C;
    public final qo6 D;
    public View E;
    public final fe6 x;
    public boolean y;
    public to z = el3.k;

    public so6(fe6 fe6Var) {
        this.x = fe6Var;
        this.B = fe6Var.getSheetInitialDetentIndex();
        fe6Var.getSheetDetents().e(fe6Var.getSheetInitialDetentIndex());
        qo6 qo6Var = new qo6(this, 1);
        this.C = qo6Var;
        this.D = new qo6(this, 0);
        fe6Var.getFragment();
        uf2 fragment = fe6Var.getFragment();
        fragment.getClass();
        fragment.m0.a(this);
        BottomSheetBehavior sheetBehavior = fe6Var.getSheetBehavior();
        if (sheetBehavior != null) {
            sheetBehavior.x(qo6Var);
        } else {
            a66.m("[RNScreens] Sheet delegate accepts screen with initialized sheet behaviour only.");
            throw null;
        }
    }

    public static void a(so6 so6Var, BottomSheetBehavior bottomSheetBehavior, to toVar, int i) {
        int iC;
        int iC2;
        if ((i & 2) != 0) {
            toVar = el3.k;
        }
        int i2 = so6Var.B;
        qo6 qo6Var = so6Var.D;
        fe6 fe6Var = so6Var.x;
        Integer numG = so6Var.g();
        if (numG == null) {
            a66.m("[RNScreens] Failed to find window height during bottom sheet behaviour configuration");
            return;
        }
        bottomSheetBehavior.Q(true);
        bottomSheetBehavior.L = true;
        bottomSheetBehavior.x(so6Var.C);
        we6 footer = fe6Var.getFooter();
        if (footer != null) {
            footer.m(bottomSheetBehavior);
        }
        if (toVar instanceof el3) {
            int size = fe6Var.getSheetDetents().a.size();
            if (size == 1) {
                if (q23.z(fe6Var)) {
                    fe6Var.getSheetDetents().getClass();
                    iC2 = uo6.d(fe6Var);
                } else {
                    iC2 = fe6Var.getSheetDetents().c(numG.intValue());
                }
                Boolean boolValueOf = Boolean.valueOf(fe6Var.getSheetShouldOverflowTopInset());
                bottomSheetBehavior.K = true;
                bottomSheetBehavior.O(true);
                bottomSheetBehavior.S(3);
                bottomSheetBehavior.m = iC2;
                bottomSheetBehavior.o = boolValueOf.booleanValue();
                return;
            }
            if (size == 2) {
                xq7.Y(bottomSheetBehavior, Integer.valueOf(fe6Var.getSheetDetents().e(i2)), Integer.valueOf(fe6Var.getSheetDetents().b(0, numG.intValue())), Integer.valueOf(fe6Var.getSheetDetents().c(numG.intValue())), Boolean.valueOf(fe6Var.getSheetShouldOverflowTopInset()));
                return;
            }
            if (size != 3) {
                a66.m(bv0.g("[RNScreens] Invalid detent count ", fe6Var.getSheetDetents().a.size(), ". Expected at most 3."));
                return;
            }
            int iE = fe6Var.getSheetDetents().e(i2);
            int iB = fe6Var.getSheetDetents().b(0, numG.intValue());
            List list = fe6Var.getSheetDetents().a;
            if (list.size() < 3) {
                a66.m("[RNScreens] At least 3 detents required for halfExpandedRatio.");
                return;
            } else {
                xq7.W(bottomSheetBehavior, Integer.valueOf(iE), Integer.valueOf(iB), Integer.valueOf(fe6Var.getSheetDetents().c(numG.intValue())), Float.valueOf((float) (((Number) list.get(1)).doubleValue() / ((Number) list.get(2)).doubleValue())), Integer.valueOf(fe6Var.getSheetDetents().a(numG.intValue(), so6Var.A, fe6Var.getSheetShouldOverflowTopInset())), Boolean.valueOf(fe6Var.getSheetShouldOverflowTopInset()));
                return;
            }
        }
        if (toVar instanceof fl3) {
            boolean z = ((fl3) toVar).k != 0;
            int size2 = fe6Var.getSheetDetents().a.size();
            if (size2 == 1) {
                bottomSheetBehavior.x(qo6Var);
                return;
            }
            if (size2 == 2) {
                if (z) {
                    xq7.Z(bottomSheetBehavior, null, null, null, 14);
                } else {
                    xq7.Z(bottomSheetBehavior, null, null, null, 15);
                }
                bottomSheetBehavior.x(qo6Var);
                return;
            }
            if (size2 != 3) {
                a66.m(bv0.g("[RNScreens] Invalid detent count ", fe6Var.getSheetDetents().a.size(), ". Expected at most 3."));
                return;
            }
            if (z) {
                xq7.X(bottomSheetBehavior, null, null, null, null, null, 62);
            } else {
                xq7.X(bottomSheetBehavior, null, null, null, null, null, 63);
            }
            bottomSheetBehavior.x(qo6Var);
            return;
        }
        if (!(toVar instanceof dl3)) {
            c82.b();
            return;
        }
        bottomSheetBehavior.L(qo6Var);
        int size3 = fe6Var.getSheetDetents().a.size();
        if (size3 == 1) {
            if (q23.z(fe6Var)) {
                fe6Var.getSheetDetents().getClass();
                iC = uo6.d(fe6Var);
            } else {
                iC = fe6Var.getSheetDetents().c(numG.intValue());
            }
            boolean sheetShouldOverflowTopInset = fe6Var.getSheetShouldOverflowTopInset();
            bottomSheetBehavior.K = true;
            bottomSheetBehavior.O(true);
            bottomSheetBehavior.m = iC;
            bottomSheetBehavior.o = sheetShouldOverflowTopInset;
            return;
        }
        if (size3 == 2) {
            xq7.Z(bottomSheetBehavior, Integer.valueOf(fe6Var.getSheetDetents().b(0, numG.intValue())), Integer.valueOf(fe6Var.getSheetDetents().c(numG.intValue())), Boolean.valueOf(fe6Var.getSheetShouldOverflowTopInset()), 1);
            return;
        }
        if (size3 != 3) {
            a66.m(bv0.g("[RNScreens] Invalid detent count ", fe6Var.getSheetDetents().a.size(), ". Expected at most 3."));
            return;
        }
        int iB2 = fe6Var.getSheetDetents().b(0, numG.intValue());
        List list2 = fe6Var.getSheetDetents().a;
        if (list2.size() < 3) {
            a66.m("[RNScreens] At least 3 detents required for halfExpandedRatio.");
        } else {
            xq7.X(bottomSheetBehavior, Integer.valueOf(iB2), Integer.valueOf(fe6Var.getSheetDetents().c(numG.intValue())), Float.valueOf((float) (((Number) list2.get(1)).doubleValue() / ((Number) list2.get(2)).doubleValue())), Integer.valueOf(fe6Var.getSheetDetents().a(numG.intValue(), so6Var.A, fe6Var.getSheetShouldOverflowTopInset())), Boolean.valueOf(fe6Var.getSheetShouldOverflowTopInset()), 1);
        }
    }

    public final InputMethodManager b() {
        Object systemService = this.x.getReactContext().getSystemService("input_method");
        if (systemService instanceof InputMethodManager) {
            return (InputMethodManager) systemService;
        }
        return null;
    }

    public final h48 c(View view, h48 h48Var) {
        el3 el3Var = el3.k;
        view.getClass();
        e48 e48Var = h48Var.a;
        boolean zT = e48Var.t(8);
        n53 n53VarH = e48Var.h(8);
        n53VarH.getClass();
        n53 n53VarH2 = e48Var.h(519);
        n53VarH2.getClass();
        n53 n53VarH3 = e48Var.h(128);
        n53VarH3.getClass();
        this.A = Math.max(n53VarH2.b, n53VarH3.b);
        fe6 fe6Var = this.x;
        if (zT) {
            this.y = true;
            this.z = new fl3(n53VarH.d);
            BottomSheetBehavior sheetBehavior = fe6Var.getSheetBehavior();
            if (sheetBehavior != null) {
                a(this, sheetBehavior, this.z, 4);
            }
            return h48Var;
        }
        BottomSheetBehavior sheetBehavior2 = fe6Var.getSheetBehavior();
        if (sheetBehavior2 != null) {
            if (this.y) {
                a(this, sheetBehavior2, dl3.k, 4);
            } else if (!this.z.equals(el3Var)) {
                a(this, sheetBehavior2, el3Var, 4);
            }
        }
        this.z = el3Var;
        this.y = false;
        return h48Var;
    }

    public final void d(h48 h48Var) {
        h48Var.getClass();
        fe6 fe6Var = this.x;
        po6 sheetAnimationCoordinator$react_native_screens_release = fe6Var.getSheetAnimationCoordinator$react_native_screens_release();
        sheetAnimationCoordinator$react_native_screens_release.getClass();
        e48 e48Var = h48Var.a;
        sheetAnimationCoordinator$react_native_screens_release.e = e48Var.h(8).d;
        sheetAnimationCoordinator$react_native_screens_release.h = e48Var.h(519).d;
        if (!sheetAnimationCoordinator$react_native_screens_release.c) {
            sheetAnimationCoordinator$react_native_screens_release.e(0.0f);
        }
        we6 footer = fe6Var.getFooter();
        if (footer != null) {
            footer.j(h48Var);
        }
    }

    public final void e(gr3 gr3Var, uq3 uq3Var) {
        View currentFocus;
        View decorView;
        int i = ro6.a[uq3Var.ordinal()];
        fe6 fe6Var = this.x;
        if (i == 1) {
            Activity currentActivity = fe6Var.getReactContext().a.getCurrentActivity();
            if (currentActivity == null || (currentFocus = currentActivity.getCurrentFocus()) == null) {
                return;
            }
            Window window = currentActivity.getWindow();
            if (window != null && (decorView = window.getDecorView()) != null) {
                WeakHashMap weakHashMap = nw7.a;
                h48 h48VarA = gw7.a(decorView);
                if (t73.d(h48VarA != null ? Boolean.valueOf(h48VarA.a.t(8)) : null, Boolean.TRUE)) {
                    this.E = currentFocus;
                }
            }
            fe6Var.requestFocus();
            InputMethodManager inputMethodManagerB = b();
            if (inputMethodManagerB != null) {
                inputMethodManagerB.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
                return;
            }
            return;
        }
        if (i == 2) {
            q53 q53Var = q53.x;
            Activity currentActivity2 = fe6Var.getReactContext().a.getCurrentActivity();
            if (currentActivity2 == null) {
                a66.m("[RNScreens] Attempt to access activity on detached context");
                return;
            }
            View decorView2 = currentActivity2.getWindow().getDecorView();
            decorView2.getClass();
            if (!q53.A || q53.z.get() == null) {
                WeakHashMap weakHashMap2 = nw7.a;
                fw7.c(decorView2, q53Var);
                q53.z = new WeakReference(decorView2);
                q53.A = true;
                return;
            }
            return;
        }
        if (i == 3) {
            q53.y.add(this);
            return;
        }
        if (i == 4) {
            q53.y.remove(this);
            return;
        }
        if (i != 5) {
            return;
        }
        View view = this.E;
        if (view != null) {
            view.requestFocus();
            InputMethodManager inputMethodManagerB2 = b();
            if (inputMethodManagerB2 != null) {
                inputMethodManagerB2.showSoftInput(view, 0);
            }
        }
        this.E = null;
    }

    public final Integer f() {
        WindowMetrics windowMetricsN;
        Rect rectG;
        DisplayMetrics displayMetrics;
        fe6 fe6Var = this.x;
        pe6 container = fe6Var.getContainer();
        if (container != null) {
            return Integer.valueOf(container.getHeight());
        }
        z97 reactContext = fe6Var.getReactContext();
        Resources resources = reactContext.getResources();
        if (resources != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            return Integer.valueOf(displayMetrics.heightPixels);
        }
        if (Build.VERSION.SDK_INT >= 30) {
            Object systemService = reactContext.getSystemService("window");
            WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
            if (windowManager != null && (windowMetricsN = ar5.n(windowManager)) != null && (rectG = ar5.g(windowMetricsN)) != null) {
                return Integer.valueOf(rectG.height());
            }
        }
        return null;
    }

    public final Integer g() {
        if (this.x.getSheetShouldOverflowTopInset()) {
            return f();
        }
        Integer numF = f();
        if (numF != null) {
            return Integer.valueOf(numF.intValue() - this.A);
        }
        return null;
    }
}
