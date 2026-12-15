package com.swmansion.rnscreens;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.appbar.AppBarLayout$ScrollingViewBehavior;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import defpackage.ek8;
import defpackage.q58;
import java.util.ArrayList;
import java.util.WeakHashMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swmansion/rnscreens/ScreenStackFragment;", "Lcom/swmansion/rnscreens/ScreenFragment;", "<init>", "()V", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ScreenStackFragment extends ScreenFragment {
    public oe A0;
    public tz0 B0;
    public boolean C0;
    public boolean D0;
    public of6 E0;
    public k40 F0;
    public View G0;
    public gz0 H0;
    public i1 I0;
    public yf6 J0;
    public xh1 K0;
    public so6 L0;
    public ie M0;
    public h48 N0;
    public pe6 O0;
    public lf6 P0;
    public kf6 Q0;

    public ScreenStackFragment() {
        throw new IllegalStateException("ScreenStack fragments should never be restored. Follow instructions from https://github.com/software-mansion/react-native-screens/issues/17#issuecomment-424704067 to properly configure your main activity.");
    }

    public final Animator D(boolean z) {
        if (!q23.M(e0())) {
            return null;
        }
        if (!z) {
            so6 so6VarM0 = m0();
            xh1 xh1VarL0 = l0(false);
            e0();
            yf6 yf6Var = this.J0;
            if (yf6Var == null) {
                t73.J("coordinatorLayout");
                throw null;
            }
            po6 sheetAnimationCoordinator$react_native_screens_release = so6VarM0.x.getSheetAnimationCoordinator$react_native_screens_release();
            sheetAnimationCoordinator$react_native_screens_release.getClass();
            AnimatorSet animatorSet = new AnimatorSet();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(xh1VarL0.a.getAlpha(), 0.0f);
            valueAnimatorOfFloat.addUpdateListener(new vj0(5, xh1VarL0));
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, (yf6Var.getBottom() - sheetAnimationCoordinator$react_native_screens_release.b().getTop()) - sheetAnimationCoordinator$react_native_screens_release.b().getTranslationY());
            valueAnimatorOfFloat2.addUpdateListener(new mo6(sheetAnimationCoordinator$react_native_screens_release, 3));
            animatorSet.play(valueAnimatorOfFloat).with(valueAnimatorOfFloat2);
            sheetAnimationCoordinator$react_native_screens_release.a(animatorSet, false, this);
            return animatorSet;
        }
        so6 so6VarM1 = m0();
        xh1 xh1VarL1 = l0(false);
        e0();
        if (this.J0 == null) {
            t73.J("coordinatorLayout");
            throw null;
        }
        po6 sheetAnimationCoordinator$react_native_screens_release2 = so6VarM1.x.getSheetAnimationCoordinator$react_native_screens_release();
        sheetAnimationCoordinator$react_native_screens_release2.getClass();
        AnimatorSet animatorSet2 = new AnimatorSet();
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, xh1VarL1.b);
        valueAnimatorOfFloat3.addUpdateListener(new vj0(5, xh1VarL1));
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new v02(new i1(29, sheetAnimationCoordinator$react_native_screens_release2), new kj6(6)), Float.valueOf(sheetAnimationCoordinator$react_native_screens_release2.b().getHeight()), Float.valueOf(0.0f));
        valueAnimatorOfObject.addUpdateListener(new mo6(sheetAnimationCoordinator$react_native_screens_release2, 2));
        AnimatorSet.Builder builderPlay = sheetAnimationCoordinator$react_native_screens_release2.b().getSheetInitialDetentIndex() > sheetAnimationCoordinator$react_native_screens_release2.b().getSheetLargestUndimmedDetentIndex() ? animatorSet2.play(valueAnimatorOfObject) : null;
        if (builderPlay != null) {
            builderPlay.with(valueAnimatorOfFloat3);
        }
        sheetAnimationCoordinator$react_native_screens_release2.a(animatorSet2, true, this);
        return animatorSet2;
    }

    public final void E(Menu menu, MenuInflater menuInflater) {
        menu.getClass();
        menuInflater.getClass();
        n0(menu);
    }

    @Override // com.swmansion.rnscreens.ScreenFragment
    public final View F(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        fu0 appBarLayout$ScrollingViewBehavior;
        Integer numValueOf;
        ColorStateList colorStateList;
        oe oeVar;
        oe oeVar2;
        oe oeVar3;
        layoutInflater.getClass();
        this.J0 = new yf6(V(), this);
        fe6 fe6VarE0 = e0();
        iu0 iu0Var = new iu0(-1, -1);
        if (q23.M(e0())) {
            appBarLayout$ScrollingViewBehavior = new BottomSheetBehavior();
        } else {
            appBarLayout$ScrollingViewBehavior = this.D0 ? null : new AppBarLayout$ScrollingViewBehavior();
        }
        iu0Var.b(appBarLayout$ScrollingViewBehavior);
        fe6VarE0.setLayoutParams(iu0Var);
        yf6 yf6Var = this.J0;
        if (yf6Var == null) {
            t73.J("coordinatorLayout");
            throw null;
        }
        fe6 fe6VarE1 = e0();
        ve2.x(fe6VarE1);
        yf6Var.addView(fe6VarE1);
        if (q23.M(e0())) {
            e0().setClipToOutline(true);
            fe6 fe6VarE2 = e0();
            float fMax = Math.max(ak4.E(fe6VarE2.getSheetCornerRadius()), 0.0f);
            a76 a76Var = new a76();
            a76 a76Var2 = new a76();
            b1 b1Var = new b1(0.0f);
            b1 b1Var2 = new b1(0.0f);
            lp1 lp1Var = new lp1(0);
            lp1 lp1Var2 = new lp1(0);
            lp1 lp1Var3 = new lp1(0);
            lp1 lp1Var4 = new lp1(0);
            un2 un2VarL = ek8.l(0);
            b1 b1Var3 = new b1(fMax);
            un2 un2VarL2 = ek8.l(0);
            b1 b1Var4 = new b1(fMax);
            am6 am6Var = new am6();
            am6Var.a = un2VarL;
            am6Var.b = un2VarL2;
            am6Var.c = a76Var;
            am6Var.d = a76Var2;
            am6Var.e = b1Var3;
            am6Var.f = b1Var4;
            am6Var.g = b1Var;
            am6Var.h = b1Var2;
            am6Var.i = lp1Var;
            am6Var.j = lp1Var2;
            am6Var.k = lp1Var3;
            am6Var.l = lp1Var4;
            m34 m34Var = new m34(am6Var);
            Drawable background = fe6VarE2.getBackground();
            ColorDrawable colorDrawable = background instanceof ColorDrawable ? (ColorDrawable) background : null;
            if (colorDrawable != null) {
                numValueOf = Integer.valueOf(colorDrawable.getColor());
            } else {
                Drawable background2 = fe6VarE2.getBackground();
                m34 m34Var2 = background2 instanceof m34 ? (m34) background2 : null;
                numValueOf = (m34Var2 == null || (colorStateList = m34Var2.y.e) == null) ? null : Integer.valueOf(colorStateList.getDefaultColor());
            }
            if (numValueOf == null) {
                se6 contentWrapper = fe6VarE2.getContentWrapper();
                numValueOf = contentWrapper == null ? null : qx4.w(contentWrapper);
            }
            m34Var.setTint(numValueOf != null ? numValueOf.intValue() : 0);
            fe6VarE2.setBackground(m34Var);
            e0().setElevation(e0().getSheetElevation());
            so6 so6VarM0 = m0();
            BottomSheetBehavior sheetBehavior = e0().getSheetBehavior();
            sheetBehavior.getClass();
            so6.a(so6VarM0, sheetBehavior, null, 6);
            xh1 xh1VarL0 = l0(true);
            float f = xh1VarL0.b;
            vh1 vh1Var = xh1VarL0.a;
            fe6 fe6VarE3 = e0();
            yf6 yf6Var2 = this.J0;
            if (yf6Var2 == null) {
                t73.J("coordinatorLayout");
                throw null;
            }
            yf6Var2.addView(vh1Var, 0);
            if (fe6VarE3.getSheetInitialDetentIndex() > fe6VarE3.getSheetLargestUndimmedDetentIndex()) {
                vh1Var.setAlpha(f);
            } else {
                vh1Var.setAlpha(0.0f);
            }
            fe6 fe6VarE4 = e0();
            BottomSheetBehavior sheetBehavior2 = e0().getSheetBehavior();
            sheetBehavior2.getClass();
            wh1 wh1Var = new wh1(fe6VarE4, vh1Var, f);
            xh1VarL0.c = wh1Var;
            sheetBehavior2.x(wh1Var);
            if (!e0().getSheetShouldOverflowTopInset()) {
                k40 k40Var = new k40();
                this.F0 = k40Var;
                pe6 container = e0().getContainer();
                if (container != null) {
                    this.O0 = container;
                    if (Build.VERSION.SDK_INT >= 30) {
                        kf6 kf6Var = new kf6(container, this);
                        this.Q0 = kf6Var;
                        container.setOnApplyWindowInsetsListener(kf6Var);
                    } else {
                        if (this.M0 == null) {
                            this.M0 = new ie();
                        }
                        ie ieVar = this.M0;
                        ieVar.getClass();
                        ((ArrayList) ieVar.y).add(new oy1(5, this));
                    }
                    lf6 lf6Var = new lf6(k40Var, this);
                    this.P0 = lf6Var;
                    container.addOnLayoutChangeListener(lf6Var);
                }
            }
            pe6 container2 = e0().getContainer();
            container2.getClass();
            yf6 yf6Var3 = this.J0;
            if (yf6Var3 == null) {
                t73.J("coordinatorLayout");
                throw null;
            }
            yf6Var3.measure(View.MeasureSpec.makeMeasureSpec(container2.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(container2.getHeight(), 1073741824));
            yf6 yf6Var4 = this.J0;
            if (yf6Var4 == null) {
                t73.J("coordinatorLayout");
                throw null;
            }
            yf6Var4.layout(0, 0, container2.getWidth(), container2.getHeight());
            if (Build.VERSION.SDK_INT < 30) {
                if (this.M0 == null) {
                    this.M0 = new ie();
                }
                ie ieVar2 = this.M0;
                ieVar2.getClass();
                ((ArrayList) ieVar2.y).add(new oy1(4, so6VarM0));
                fe6 fe6VarE5 = e0();
                WeakHashMap weakHashMap = nw7.a;
                fw7.c(fe6VarE5, ieVar2);
            }
            nw7.r(e0(), new mf6(so6VarM0, this));
        } else {
            Context contextQ = q();
            if (contextQ != null) {
                oeVar = new oe(contextQ);
                oeVar.setBackgroundColor(0);
                oeVar.setLayoutParams(new me(-2));
            } else {
                oeVar = null;
            }
            this.A0 = oeVar;
            yf6 yf6Var5 = this.J0;
            if (yf6Var5 == null) {
                t73.J("coordinatorLayout");
                throw null;
            }
            yf6Var5.addView(oeVar);
            if (this.C0 && (oeVar3 = this.A0) != null) {
                oeVar3.setTargetElevation(0.0f);
            }
            tz0 tz0Var = this.B0;
            if (tz0Var != null && (oeVar2 = this.A0) != null) {
                ve2.x(tz0Var);
                oeVar2.addView(tz0Var);
            }
            if (!((uf2) this).a0) {
                ((uf2) this).a0 = true;
                if (w() && !x()) {
                    ((uf2) this).R.L.invalidateOptionsMenu();
                }
            }
        }
        yf6 yf6Var6 = this.J0;
        if (yf6Var6 != null) {
            return yf6Var6;
        }
        t73.J("coordinatorLayout");
        throw null;
    }

    public final void H() {
        of6 of6Var = this.E0;
        if (of6Var != null) {
            xf2 xf2VarO = o();
            re reVar = xf2VarO instanceof re ? (re) xf2VarO : null;
            q58 q58Var = of6Var.W;
            if (q58Var != null && reVar != null && reVar.r() == q58Var) {
                reVar.s(null);
            }
            of6Var.W = null;
        }
        this.E0 = null;
        pe6 pe6Var = this.O0;
        if (pe6Var != null) {
            lf6 lf6Var = this.P0;
            if (lf6Var != null) {
                pe6Var.removeOnLayoutChangeListener(lf6Var);
            }
            if (this.Q0 != null) {
                pe6Var.setOnApplyWindowInsetsListener(null);
            }
        }
        this.O0 = null;
        this.P0 = null;
        this.Q0 = null;
        ((uf2) this).c0 = true;
    }

    public final void M(Menu menu) {
        of6 headerConfig;
        menu.getClass();
        int iOrdinal = e0().I.ordinal();
        if ((iOrdinal == 2 || iOrdinal == 3) && ((headerConfig = e0().getHeaderConfig()) == null || headerConfig.F)) {
            return;
        }
        n0(menu);
    }

    public final void P() {
        View view = this.G0;
        if (view != null) {
            view.requestFocus();
        }
        ((uf2) this).c0 = true;
    }

    public final void Q() {
        PackageManager packageManager;
        Context contextQ = q();
        if (contextQ != null && (packageManager = contextQ.getPackageManager()) != null && packageManager.hasSystemFeature("android.software.leanback")) {
            View viewE0 = e0();
            while (true) {
                if (viewE0 == null) {
                    viewE0 = null;
                    break;
                } else if (viewE0.isFocused()) {
                    break;
                } else {
                    viewE0 = viewE0 instanceof ViewGroup ? ((ViewGroup) viewE0).getFocusedChild() : null;
                }
            }
            this.G0 = viewE0;
        }
        ((uf2) this).c0 = true;
    }

    public final void R(View view) {
        view.getClass();
    }

    @Override // com.swmansion.rnscreens.ScreenFragment
    public final boolean b() {
        int iOrdinal = e0().I.ordinal();
        return iOrdinal == 2 || iOrdinal == 3;
    }

    public final boolean h0() {
        pe6 container = e0().getContainer();
        if (!(container instanceof jf6)) {
            a66.m("ScreenStackFragment added into a non-stack container");
            return false;
        }
        if (!t73.d(((jf6) container).getRootScreen(), e0())) {
            return true;
        }
        uf2 uf2Var = ((uf2) this).T;
        if (uf2Var instanceof ScreenStackFragment) {
            return ((ScreenStackFragment) uf2Var).h0();
        }
        return false;
    }

    @Override // com.swmansion.rnscreens.ScreenFragment
    public final void i() {
        super.i();
        of6 headerConfig = e0().getHeaderConfig();
        if (headerConfig != null) {
            headerConfig.d();
        }
    }

    public final void i0() {
        pe6 container = e0().getContainer();
        if (!(container instanceof jf6)) {
            a66.m("ScreenStackFragment added into a non-stack container");
            return;
        }
        jf6 jf6Var = (jf6) container;
        jf6Var.F.add(this);
        ((pe6) jf6Var).A = true;
        jf6Var.g();
    }

    public final void j0() {
        if (((uf2) this).I && ((uf2) this).Y) {
            return;
        }
        z97 reactContext = e0().getReactContext();
        int iR = t73.r(reactContext);
        e0().getId();
        t73.o(reactContext).e(new r20(iR, e0().getId(), 18));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004b */
    public final void k0(h48 h48Var) {
        Integer numValueOf;
        if (t73.d(this.N0, h48Var)) {
            return;
        }
        this.N0 = h48Var;
        so6 so6VarM0 = m0();
        BottomSheetBehavior sheetBehavior = e0().getSheetBehavior();
        sheetBehavior.getClass();
        fe6 fe6Var = so6VarM0.x;
        Integer numG = so6VarM0.g();
        if (numG == null) {
            a66.m("[RNScreens] Failed to find window height during bottom sheet behaviour configuration");
            return;
        }
        boolean z = q23.z(fe6Var);
        if (z) {
            se6 contentWrapper = fe6Var.getContentWrapper();
            if (contentWrapper != null) {
                numValueOf = Integer.valueOf(contentWrapper.getHeight());
                if (!contentWrapper.isLaidOut() && contentWrapper.getHeight() <= 0 && contentWrapper.getWidth() <= 0) {
                    numValueOf = null;
                }
            } else {
                numValueOf = null;
            }
        } else {
            if (z) {
                c82.b();
                return;
            }
            numValueOf = Integer.valueOf((int) (((Number) gl0.J0(fe6Var.getSheetDetents().a)).doubleValue() * ((double) numG.intValue())));
        }
        Integer numValueOf2 = fe6Var.getSheetDetents().a.size() == 3 ? Integer.valueOf(fe6Var.getSheetDetents().a(numG.intValue(), so6VarM0.A, fe6Var.getSheetShouldOverflowTopInset())) : null;
        if (numValueOf != null) {
            sheetBehavior.m = numValueOf.intValue();
        }
        if (numValueOf2 != null) {
            sheetBehavior.N(numValueOf2.intValue());
        }
        pe6 container = e0().getContainer();
        if (container != null) {
            yf6 yf6Var = this.J0;
            if (yf6Var == null) {
                t73.J("coordinatorLayout");
                throw null;
            }
            yf6Var.forceLayout();
            yf6 yf6Var2 = this.J0;
            if (yf6Var2 == null) {
                t73.J("coordinatorLayout");
                throw null;
            }
            yf6Var2.measure(View.MeasureSpec.makeMeasureSpec(container.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(container.getHeight(), 1073741824));
            yf6 yf6Var3 = this.J0;
            if (yf6Var3 == null) {
                t73.J("coordinatorLayout");
                throw null;
            }
            yf6Var3.layout(0, 0, container.getWidth(), container.getHeight());
        }
        e0().c(true);
        k40 k40Var = this.F0;
        if (k40Var == null) {
            t73.J("sheetTransitionCoordinator");
            throw null;
        }
        fe6 fe6VarE0 = e0();
        k40Var.b = true;
        k40Var.a(fe6VarE0);
    }

    public final xh1 l0(boolean z) {
        xh1 xh1Var = this.K0;
        if (xh1Var == null || z) {
            if (xh1Var != null) {
                BottomSheetBehavior sheetBehavior = e0().getSheetBehavior();
                wh1 wh1Var = xh1Var.c;
                if (wh1Var != null && sheetBehavior != null) {
                    sheetBehavior.L(wh1Var);
                }
            }
            this.K0 = new xh1(e0().getReactContext(), e0());
        }
        xh1 xh1Var2 = this.K0;
        xh1Var2.getClass();
        return xh1Var2;
    }

    public final so6 m0() {
        if (this.L0 == null) {
            this.L0 = new so6(e0());
        }
        so6 so6Var = this.L0;
        so6Var.getClass();
        return so6Var;
    }

    public final void n0(Menu menu) {
        menu.clear();
        of6 headerConfig = e0().getHeaderConfig();
        int configSubviewsCount = headerConfig != null ? headerConfig.getConfigSubviewsCount() : 0;
        if (headerConfig == null || configSubviewsCount <= 0) {
            return;
        }
        for (int i = 0; i < configSubviewsCount; i++) {
            Object obj = headerConfig.D.get(i);
            obj.getClass();
            if (((sf6) obj).getType() == rf6.B) {
                Context contextQ = q();
                if (this.H0 == null && contextQ != null) {
                    gz0 gz0Var = new gz0(contextQ, this);
                    this.H0 = gz0Var;
                    i1 i1Var = this.I0;
                    if (i1Var != null) {
                        i1Var.invoke(gz0Var);
                    }
                }
                MenuItem menuItemAdd = menu.add("");
                menuItemAdd.setShowAsAction(2);
                menuItemAdd.setActionView(this.H0);
                return;
            }
        }
    }
}
