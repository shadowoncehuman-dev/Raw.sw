package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.Window;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.view.WindowUtilKt;
import expo.modules.notifications.R;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hq5 extends ViewGroup implements LifecycleEventListener {
    public fq5 A;
    public boolean B;
    public boolean C;
    public String D;
    public boolean E;
    public final eq5 F;
    public boolean G;
    public wn0 x;
    public boolean y;
    public DialogInterface.OnShowListener z;

    public hq5(z97 z97Var) {
        super(z97Var);
        this.F = new eq5(z97Var);
    }

    private final View getContentView() {
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.addView(this.F);
        if (!getStatusBarTranslucent()) {
            frameLayout.setFitsSystemWindows(true);
        }
        return frameLayout;
    }

    private final Activity getCurrentActivity() {
        Context context = getContext();
        context.getClass();
        return ((z97) context).a.getCurrentActivity();
    }

    public final void a() {
        Context baseContext;
        UiThreadUtil.assertOnUiThread();
        wn0 wn0Var = this.x;
        if (wn0Var != null) {
            if (wn0Var.isShowing()) {
                Window window = wn0Var.getWindow();
                if (window != null) {
                    Context context = getContext();
                    context.getClass();
                    ((z97) context).a.onExtraWindowDestroy(window);
                }
                Context context2 = wn0Var.getContext();
                while (!Activity.class.isInstance(context2)) {
                    if (!(context2 instanceof ContextWrapper) || context2 == (baseContext = ((ContextWrapper) context2).getBaseContext())) {
                        context2 = null;
                        break;
                    }
                    context2 = baseContext;
                }
                Activity activity = (Activity) context2;
                if (activity == null || !activity.isFinishing()) {
                    wn0Var.dismiss();
                }
            }
            this.x = null;
            this.G = true;
            ViewParent parent = this.F.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeViewAt(0);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addChildrenForAccessibility(ArrayList arrayList) {
        arrayList.getClass();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        UiThreadUtil.assertOnUiThread();
        this.F.addView(view, i);
    }

    public final void b() {
        Context context = getContext();
        context.getClass();
        ((z97) context).a.removeLifecycleEventListener(this);
        a();
    }

    public final void c() {
        int i;
        qx4 j48Var;
        qx4 j48Var2;
        UiThreadUtil.assertOnUiThread();
        if (this.G) {
            a();
        } else if (this.x != null) {
            d();
            return;
        }
        this.G = false;
        String str = this.D;
        if (t73.d(str, "fade")) {
            i = R.style.Theme_FullScreenDialogAnimatedFade;
        } else {
            i = t73.d(str, "slide") ? R.style.Theme_FullScreenDialogAnimatedSlide : R.style.Theme_FullScreenDialog;
        }
        Activity currentActivity = getCurrentActivity();
        Context context = currentActivity != null ? currentActivity : getContext();
        context.getClass();
        wn0 wn0Var = new wn0(context, i);
        this.x = wn0Var;
        Window window = wn0Var.getWindow();
        if (window == null) {
            p70.s("Required value was null.");
            return;
        }
        window.setFlags(8, 8);
        wn0Var.setContentView(getContentView());
        d();
        wn0Var.setOnShowListener(this.z);
        kh khVar = new kh(this, 12, wn0Var);
        wn0Var.z.a(wn0Var, new fz0(4, khVar));
        wn0Var.setOnKeyListener(new gq5(khVar, this));
        window.setSoftInputMode(16);
        if (this.E) {
            window.addFlags(16777216);
        }
        if (currentActivity != null && (currentActivity.getWindow().getAttributes().flags & 8192) != 0) {
            window.setFlags(8192, 8192);
        }
        if (currentActivity == null || currentActivity.isFinishing()) {
            return;
        }
        wn0Var.show();
        Activity currentActivity2 = getCurrentActivity();
        if (currentActivity2 != null) {
            wn0 wn0Var2 = this.x;
            if (wn0Var2 == null) {
                a66.m("dialog must exist when we call updateProperties");
                return;
            }
            Window window2 = wn0Var2.getWindow();
            if (window2 == null) {
                a66.m("dialog must have window when we call updateProperties");
                return;
            }
            Window window3 = currentActivity2.getWindow();
            if (Build.VERSION.SDK_INT > 30) {
                d66 d66Var = new d66(window3.getDecorView());
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 35) {
                    j48Var = new l48(window3, d66Var);
                } else if (i2 >= 30) {
                    j48Var = new k48(window3, d66Var);
                } else {
                    j48Var = i2 >= 26 ? new j48(window3, d66Var) : new i48(window3, d66Var);
                }
                d66 d66Var2 = new d66(window2.getDecorView());
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 35) {
                    j48Var2 = new l48(window2, d66Var2);
                } else if (i3 >= 30) {
                    j48Var2 = new k48(window2, d66Var2);
                } else {
                    j48Var2 = i3 >= 26 ? new j48(window2, d66Var2) : new i48(window2, d66Var2);
                }
                if (WindowUtilKt.isEdgeToEdgeFeatureFlagOn()) {
                    j48Var.S();
                    j48Var2.S();
                }
                j48Var2.K(j48Var.H());
                WindowInsets rootWindowInsets = window3.getDecorView().getRootWindowInsets();
                if (rootWindowInsets != null) {
                    h48 h48VarG = h48.g(null, rootWindowInsets);
                    Iterator it = hl0.T(1, 2).iterator();
                    while (it.hasNext()) {
                        int iIntValue = ((Number) it.next()).intValue();
                        if (h48VarG.a.t(iIntValue)) {
                            j48Var2.T(iIntValue);
                        } else {
                            j48Var2.F(iIntValue);
                        }
                    }
                }
            } else {
                window2.getDecorView().setSystemUiVisibility(window3.getDecorView().getSystemUiVisibility());
            }
        }
        window.clearFlags(8);
        Context context2 = getContext();
        context2.getClass();
        ((z97) context2).a.onExtraWindowCreate(window);
    }

    public final void d() {
        wn0 wn0Var = this.x;
        if (wn0Var == null) {
            a66.m("dialog must exist when we call updateProperties");
            return;
        }
        Window window = wn0Var.getWindow();
        if (window == null) {
            a66.m("dialog must have window when we call updateProperties");
            return;
        }
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null || currentActivity.isFinishing() || currentActivity.isDestroyed()) {
            return;
        }
        try {
            Window window2 = currentActivity.getWindow();
            if (window2 != null) {
                if ((window2.getAttributes().flags & 1024) != 0) {
                    window.addFlags(1024);
                } else {
                    window.clearFlags(1024);
                }
            }
            if (getNavigationBarTranslucent()) {
                WindowUtilKt.enableEdgeToEdge(window);
            } else {
                WindowUtilKt.disableEdgeToEdge(window);
                WindowUtilKt.setStatusBarTranslucency(window, getStatusBarTranslucent());
            }
            if (this.y) {
                window.clearFlags(2);
            } else {
                window.setDimAmount(0.5f);
                window.setFlags(2, 2);
            }
        } catch (IllegalArgumentException e) {
            g12.i("ReactModalHost", "ReactModalHostView: error while setting window flags: ", e.getMessage());
        }
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        accessibilityEvent.getClass();
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideStructure(ViewStructure viewStructure) {
        viewStructure.getClass();
        this.F.dispatchProvideStructure(viewStructure);
    }

    public final String getAnimationType() {
        return this.D;
    }

    @Override // android.view.ViewGroup
    public final View getChildAt(int i) {
        return this.F.getChildAt(i);
    }

    @Override // android.view.ViewGroup
    public int getChildCount() {
        return this.F.getChildCount();
    }

    public final wn0 getDialog() {
        return this.x;
    }

    public final EventDispatcher getEventDispatcher() {
        return this.F.getEventDispatcher$ReactAndroid();
    }

    public final boolean getHardwareAccelerated() {
        return this.E;
    }

    public final boolean getNavigationBarTranslucent() {
        return this.C || WindowUtilKt.isEdgeToEdgeFeatureFlagOn();
    }

    public final fq5 getOnRequestCloseListener() {
        return this.A;
    }

    public final DialogInterface.OnShowListener getOnShowListener() {
        return this.z;
    }

    public final zz6 getStateWrapper() {
        return this.F.getStateWrapper$ReactAndroid();
    }

    public final boolean getStatusBarTranslucent() {
        return this.B || WindowUtilKt.isEdgeToEdgeFeatureFlagOn();
    }

    public final boolean getTransparent() {
        return this.y;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Context context = getContext();
        context.getClass();
        ((z97) context).a.addLifecycleEventListener(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
    }

    public final void onHostDestroy() {
        b();
    }

    public final void onHostResume() {
        c();
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        UiThreadUtil.assertOnUiThread();
        if (view != null) {
            this.F.removeView(view);
        }
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int i) {
        UiThreadUtil.assertOnUiThread();
        eq5 eq5Var = this.F;
        eq5Var.removeView(eq5Var.getChildAt(i));
    }

    public final void setAnimationType(String str) {
        this.D = str;
        this.G = true;
    }

    public final void setDialogRootViewGroupTestId(String str) {
        this.F.setTag(R.id.react_test_id, str);
    }

    public final void setEventDispatcher(EventDispatcher eventDispatcher) {
        this.F.setEventDispatcher$ReactAndroid(eventDispatcher);
    }

    public final void setHardwareAccelerated(boolean z) {
        this.E = z;
        this.G = true;
    }

    @Override // android.view.View
    public void setId(int i) {
        super.setId(i);
        this.F.setId(i);
    }

    public final void setNavigationBarTranslucent(boolean z) {
        this.C = z;
        this.G = this.G || !WindowUtilKt.isEdgeToEdgeFeatureFlagOn();
    }

    public final void setOnRequestCloseListener(fq5 fq5Var) {
        this.A = fq5Var;
    }

    public final void setOnShowListener(DialogInterface.OnShowListener onShowListener) {
        this.z = onShowListener;
    }

    public final void setStateWrapper(zz6 zz6Var) {
        this.F.setStateWrapper$ReactAndroid(zz6Var);
    }

    public final void setStatusBarTranslucent(boolean z) {
        this.B = z;
        this.G = this.G || !WindowUtilKt.isEdgeToEdgeFeatureFlagOn();
    }

    public final void setTransparent(boolean z) {
        this.y = z;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final void onHostPause() {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
