package defpackage;

import android.app.Activity;
import android.graphics.Paint;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.ImageView;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.swmansion.rnscreens.ScreenFragment;
import com.swmansion.rnscreens.ScreenStackFragment;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fe6 extends j12 implements re6, rg2 {
    public final z97 C;
    public final z47 D;
    public af6 E;
    public pe6 F;
    public ae6 G;
    public boolean H;
    public de6 I;
    public be6 J;
    public ce6 K;
    public Integer L;
    public String M;
    public Boolean N;
    public volatile boolean O;
    public boolean P;
    public boolean Q;
    public float R;
    public boolean S;
    public uo6 T;
    public int U;
    public int V;
    public boolean W;
    public float a0;
    public boolean b0;
    public boolean c0;
    public boolean d0;
    public we6 e0;
    public String f0;
    public Boolean g0;
    public Boolean h0;
    public boolean i0;

    public fe6(z97 z97Var) {
        super(z97Var);
        this.C = z97Var;
        this.D = new z47(new gf4(9, this));
        this.I = de6.x;
        this.J = be6.y;
        this.K = ce6.x;
        this.S = true;
        this.T = new uo6(hl0.S(Double.valueOf(1.0d)));
        this.U = -1;
        this.W = true;
        this.a0 = 24.0f;
        this.c0 = true;
        setLayoutParams(new WindowManager.LayoutParams(2));
        this.i0 = true;
    }

    public static void a(ViewGroup viewGroup) {
        int i = 0;
        while (true) {
            if (!(i < viewGroup.getChildCount())) {
                return;
            }
            int i2 = i + 1;
            View childAt = viewGroup.getChildAt(i);
            if (childAt == null) {
                a66.a();
                return;
            }
            viewGroup.endViewTransition(childAt);
            if (childAt instanceof of6) {
                a(((of6) childAt).getToolbar());
            }
            if (childAt instanceof ViewGroup) {
                a((ViewGroup) childAt);
            }
            i = i2;
        }
    }

    public static boolean b(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof WebView) {
                return true;
            }
            if ((childAt instanceof ViewGroup) && b((ViewGroup) childAt)) {
                return true;
            }
        }
        return false;
    }

    public final void c(boolean z) {
        if (q23.M(this) && (this.F instanceof jf6)) {
            if (q23.z(this)) {
                requestLayout();
            }
            if (z) {
                f(getWidth(), getHeight(), getTop() + ((int) getTranslationY()));
            }
            we6 we6Var = this.e0;
            if (we6Var != null) {
                getLeft();
                getTop();
                getRight();
                getBottom();
                pe6 pe6Var = this.F;
                pe6Var.getClass();
                we6Var.l(pe6Var.getHeight());
            }
        }
    }

    public final void d() {
        f(getWidth(), getHeight(), getTop() + ((int) getTranslationY()));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        sparseArray.getClass();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(SparseArray sparseArray) {
        sparseArray.getClass();
    }

    public final void e(ViewGroup viewGroup) {
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if ((viewGroup instanceof r47) && (childAt instanceof ImageView)) {
                    viewGroup.addView(new View(getContext()));
                } else if (childAt != null) {
                    viewGroup.startViewTransition(childAt);
                }
                if (childAt instanceof of6) {
                    e(((of6) childAt).getToolbar());
                }
                if (childAt instanceof ViewGroup) {
                    e((ViewGroup) childAt);
                }
            }
        }
    }

    public final void f(int i, int i2, int i3) {
        zz6 zz6Var;
        float fU = ve2.u(this, i);
        float fU2 = ve2.u(this, i2);
        float fU3 = ve2.u(this, i3);
        if ((this.B || Math.abs(this.y - fU) >= 0.9f || Math.abs(this.z - fU2) >= 0.9f || Math.abs(this.A - fU3) >= 0.9f) && (zz6Var = this.x) != null) {
            this.B = false;
            this.y = fU;
            this.z = fU2;
            this.A = fU3;
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.putDouble("frameWidth", fU);
            writableNativeMap.putDouble("frameHeight", fU2);
            writableNativeMap.putDouble("contentOffsetX", 0.0d);
            writableNativeMap.putDouble("contentOffsetY", fU3);
            zz6Var.updateState(writableNativeMap);
        }
    }

    public final ae6 getActivityState() {
        return this.G;
    }

    @Override // defpackage.rg2
    public uf2 getAssociatedFragment() {
        return getFragment();
    }

    public final pe6 getContainer() {
        return this.F;
    }

    public final se6 getContentWrapper() {
        Object next;
        a3 a3Var = new a3(7, this);
        do {
            if (!a3Var.hasNext()) {
                next = null;
                break;
            }
            next = a3Var.next();
        } while (!(((View) next) instanceof se6));
        if (next instanceof se6) {
            return (se6) next;
        }
        return null;
    }

    public final we6 getFooter() {
        return this.e0;
    }

    public final uf2 getFragment() {
        af6 af6Var = this.E;
        if (af6Var != null) {
            return (ScreenFragment) af6Var;
        }
        return null;
    }

    public final af6 getFragmentWrapper() {
        return this.E;
    }

    public final of6 getHeaderConfig() {
        Object next;
        a3 a3Var = new a3(7, this);
        do {
            if (!a3Var.hasNext()) {
                next = null;
                break;
            }
            next = a3Var.next();
        } while (!(((View) next) instanceof of6));
        if (next instanceof of6) {
            return (of6) next;
        }
        return null;
    }

    public final boolean getNativeBackButtonDismissalEnabled() {
        return this.i0;
    }

    public final z97 getReactContext() {
        return this.C;
    }

    public final EventDispatcher getReactEventDispatcher() {
        getId();
        return t73.o(this.C);
    }

    public final be6 getReplaceAnimation() {
        return this.J;
    }

    public final String getScreenId() {
        return this.M;
    }

    public final Integer getScreenOrientation() {
        return this.L;
    }

    public final po6 getSheetAnimationCoordinator$react_native_screens_release() {
        return (po6) this.D.getValue();
    }

    public final BottomSheetBehavior<fe6> getSheetBehavior() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        iu0 iu0Var = layoutParams instanceof iu0 ? (iu0) layoutParams : null;
        fu0 fu0Var = iu0Var != null ? iu0Var.a : null;
        if (fu0Var instanceof BottomSheetBehavior) {
            return (BottomSheetBehavior) fu0Var;
        }
        return null;
    }

    public final boolean getSheetClosesOnTouchOutside() {
        return this.W;
    }

    public final float getSheetCornerRadius() {
        return this.R;
    }

    public final boolean getSheetDefaultResizeAnimationEnabled() {
        return this.c0;
    }

    public final uo6 getSheetDetents() {
        return this.T;
    }

    public final float getSheetElevation() {
        return this.a0;
    }

    public final boolean getSheetExpandsWhenScrolledToEdge() {
        return this.S;
    }

    public final int getSheetInitialDetentIndex() {
        return this.V;
    }

    public final int getSheetLargestUndimmedDetentIndex() {
        return this.U;
    }

    public final boolean getSheetShouldOverflowTopInset() {
        return this.b0;
    }

    public final boolean getShouldTriggerPostponedTransitionAfterLayout() {
        return this.d0;
    }

    public final ce6 getStackAnimation() {
        return this.K;
    }

    public final de6 getStackPresentation() {
        return this.I;
    }

    public final String getStatusBarStyle() {
        return this.f0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        uf2 fragment;
        so6 so6Var;
        super.onAttachedToWindow();
        if (!q23.M(this) || (fragment = getFragment()) == null || (so6Var = ((ScreenStackFragment) fragment).L0) == null) {
            return;
        }
        q53 q53Var = q53.x;
        q53.y.add(so6Var);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.B = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if ((z || this.B) && (this.F instanceof jf6) && !q23.M(this)) {
            f(i3 - i, i4 - i2, i2);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (q23.M(this)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void setActivityState(ae6 ae6Var) {
        ae6Var.getClass();
        ae6 ae6Var2 = this.G;
        if (ae6Var == ae6Var2) {
            return;
        }
        if ((this.F instanceof jf6) && ae6Var2 != null && ae6Var.compareTo(ae6Var2) < 0) {
            a66.m("[RNScreens] activityState can only progress in NativeStack");
            return;
        }
        this.G = ae6Var;
        pe6 pe6Var = this.F;
        if (pe6Var != null) {
            pe6Var.A = true;
            pe6Var.g();
        }
    }

    public final void setContainer(pe6 pe6Var) {
        this.F = pe6Var;
    }

    public final void setFooter(we6 we6Var) {
        BottomSheetBehavior<fe6> sheetBehavior;
        if (we6Var == null && this.e0 != null) {
            BottomSheetBehavior<fe6> sheetBehavior2 = getSheetBehavior();
            if (sheetBehavior2 != null) {
                we6 we6Var2 = this.e0;
                we6Var2.getClass();
                if (we6Var2.C) {
                    sheetBehavior2.L(we6Var2.D);
                    we6Var2.C = false;
                }
            }
        } else if (we6Var != null && (sheetBehavior = getSheetBehavior()) != null) {
            we6Var.m(sheetBehavior);
        }
        this.e0 = we6Var;
    }

    public final void setFragmentWrapper(af6 af6Var) {
        this.E = af6Var;
    }

    public final void setNativeBackButtonDismissalEnabled(boolean z) {
        this.i0 = z;
    }

    public final void setNavigationBarHidden(Boolean bool) {
        if (bool != null) {
            ek8.G = true;
        }
        this.h0 = bool;
        af6 af6Var = this.E;
        if (af6Var != null) {
            ek8.I(this, ((ScreenFragment) af6Var).f0());
        }
    }

    public final void setReplaceAnimation(be6 be6Var) {
        be6Var.getClass();
        this.J = be6Var;
    }

    public final void setScreenId(String str) {
        this.M = str;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void setScreenOrientation(String str) {
        Activity activityF0;
        Integer screenOrientation;
        if (str == null) {
            this.L = null;
            return;
        }
        int i = 1;
        ek8.E = true;
        int iIntValue = -1;
        switch (str.hashCode()) {
            case -1894896954:
                i = !str.equals("portrait_down") ? -1 : 9;
                break;
            case 96673:
                i = !str.equals("all") ? -1 : 10;
                break;
            case 729267099:
                i = !str.equals("portrait") ? -1 : 7;
                break;
            case 1430647483:
                i = !str.equals("landscape") ? -1 : 6;
                break;
            case 1651658175:
                if (!str.equals("portrait_up")) {
                    i = -1;
                }
                break;
            case 1730732811:
                i = !str.equals("landscape_left") ? -1 : 8;
                break;
            case 2118770584:
                i = !str.equals("landscape_right") ? -1 : 0;
                break;
            default:
                i = -1;
                break;
        }
        this.L = Integer.valueOf(i);
        af6 af6Var = this.E;
        if (af6Var == null || (activityF0 = ((ScreenFragment) af6Var).f0()) == null) {
            return;
        }
        fe6 fe6VarO = ek8.o(this, ee6.x);
        if (fe6VarO != null && (screenOrientation = fe6VarO.getScreenOrientation()) != null) {
            iIntValue = screenOrientation.intValue();
        }
        activityF0.setRequestedOrientation(iIntValue);
    }

    public final void setSheetClosesOnTouchOutside(boolean z) {
        this.W = z;
    }

    public final void setSheetCornerRadius(float f) {
        if (this.R == f) {
            return;
        }
        this.R = f;
        this.Q = true;
    }

    public final void setSheetDefaultResizeAnimationEnabled(boolean z) {
        this.c0 = z;
    }

    public final void setSheetDetents(uo6 uo6Var) {
        uo6Var.getClass();
        this.T = uo6Var;
    }

    public final void setSheetElevation(float f) {
        this.a0 = f;
    }

    public final void setSheetExpandsWhenScrolledToEdge(boolean z) {
        this.S = z;
    }

    public final void setSheetInitialDetentIndex(int i) {
        this.V = i;
    }

    public final void setSheetLargestUndimmedDetentIndex(int i) {
        this.U = i;
    }

    public final void setSheetShouldOverflowTopInset(boolean z) {
        this.b0 = z;
    }

    public final void setShouldTriggerPostponedTransitionAfterLayout(boolean z) {
        this.d0 = z;
    }

    public final void setStackAnimation(ce6 ce6Var) {
        ce6Var.getClass();
        this.K = ce6Var;
    }

    public final void setStackPresentation(de6 de6Var) {
        de6Var.getClass();
        this.I = de6Var;
    }

    public final void setStatusBarAnimated(Boolean bool) {
        this.N = bool;
    }

    public final void setStatusBarHidden(Boolean bool) {
        if (bool != null) {
            ek8.F = true;
        }
        this.g0 = bool;
        af6 af6Var = this.E;
        if (af6Var != null) {
            ek8.H(this, ((ScreenFragment) af6Var).f0());
        }
    }

    public final void setStatusBarStyle(String str) {
        if (str != null) {
            ek8.F = true;
        }
        this.f0 = str;
        af6 af6Var = this.E;
        if (af6Var != null) {
            ScreenFragment screenFragment = (ScreenFragment) af6Var;
            ek8.K(this, screenFragment.f0(), screenFragment.g0());
        }
    }

    public final void setTransitioning(boolean z) {
        if (this.H == z) {
            return;
        }
        this.H = z;
        boolean zB = b(this);
        if (!zB || getLayerType() == 2) {
            super.setLayerType((!z || zB) ? 0 : 2, null);
        }
    }

    public final void setGestureEnabled(boolean z) {
    }

    public final void setSheetGrabberVisible(boolean z) {
    }

    @Override // android.view.View
    public final void setLayerType(int i, Paint paint) {
    }
}
