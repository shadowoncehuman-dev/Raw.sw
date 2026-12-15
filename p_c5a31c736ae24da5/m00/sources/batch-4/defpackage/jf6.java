package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.view.View;
import com.facebook.react.bridge.ReactContext;
import com.swmansion.rnscreens.ScreenFragment;
import com.swmansion.rnscreens.ScreenStackFragment;
import com.testranker.android.R;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jf6 extends pe6 {
    public final ArrayList E;
    public final HashSet F;
    public List G;
    public final ArrayList H;
    public ArrayList I;
    public ScreenStackFragment J;
    public boolean K;
    public af6 L;
    public xf0 M;
    public final ArrayList N;
    public boolean O;

    public jf6(z97 z97Var) {
        super(z97Var);
        this.E = new ArrayList();
        this.F = new HashSet();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new ArrayList();
        this.N = new ArrayList();
    }

    public static void j(fe6 fe6Var, boolean z) {
        tz0 toolbar;
        tz0 toolbar2;
        tz0 toolbar3;
        tz0 toolbar4;
        int i = z ? 262144 : 393216;
        if (Build.VERSION.SDK_INT < 26) {
            fe6Var.setFocusable(z);
            of6 headerConfig = fe6Var.getHeaderConfig();
            if (headerConfig != null && (toolbar2 = headerConfig.getToolbar()) != null) {
                toolbar2.setFocusable(z);
            }
            fe6Var.setDescendantFocusability(i);
            of6 headerConfig2 = fe6Var.getHeaderConfig();
            if (headerConfig2 == null || (toolbar = headerConfig2.getToolbar()) == null) {
                return;
            }
            toolbar.setDescendantFocusability(i);
            return;
        }
        int i2 = z ? 16 : 0;
        gu5.k(fe6Var, i2);
        of6 headerConfig3 = fe6Var.getHeaderConfig();
        if (headerConfig3 != null && (toolbar4 = headerConfig3.getToolbar()) != null) {
            gu5.i(toolbar4, i2);
        }
        fe6Var.setDescendantFocusability(i);
        of6 headerConfig4 = fe6Var.getHeaderConfig();
        if (headerConfig4 == null || (toolbar3 = headerConfig4.getToolbar()) == null) {
            return;
        }
        toolbar3.setDescendantFocusability(i);
    }

    @Override // defpackage.pe6
    public final af6 a(fe6 fe6Var) {
        fe6Var.getClass();
        return if6.a[fe6Var.getStackPresentation().ordinal()] == 1 ? new ScreenStackFragment(fe6Var) : new ScreenStackFragment(fe6Var);
    }

    @Override // defpackage.pe6
    public final boolean c(af6 af6Var) {
        return gl0.w0(this.x, af6Var) && !gl0.w0(this.F, af6Var);
    }

    @Override // defpackage.pe6
    public final void d() {
        Iterator it = this.E.iterator();
        while (it.hasNext()) {
            ((ScreenStackFragment) it.next()).i();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        super.dispatchDraw(canvas);
        xf0 xf0Var = this.M;
        if (xf0Var != null) {
            xf0Var.a(this.I);
        }
        ArrayList<hf6> arrayList = this.I;
        this.I = new ArrayList();
        for (hf6 hf6Var : arrayList) {
            jf6 jf6Var = hf6Var.d;
            Canvas canvas2 = hf6Var.a;
            canvas2.getClass();
            super.drawChild(canvas2, hf6Var.b, hf6Var.c);
            hf6Var.a = null;
            hf6Var.b = null;
            hf6Var.c = 0L;
            this.H.add(hf6Var);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        canvas.getClass();
        view.getClass();
        ArrayList arrayList = this.I;
        ArrayList arrayList2 = this.H;
        hf6 hf6Var = arrayList2.isEmpty() ? new hf6(this) : (hf6) arrayList2.remove(hl0.K(arrayList2));
        hf6Var.a = canvas;
        hf6Var.b = view;
        hf6Var.c = j;
        arrayList.add(hf6Var);
        return true;
    }

    @Override // android.view.ViewGroup
    public final void endViewTransition(View view) {
        xf0 xf0Var;
        view.getClass();
        if (!(view instanceof yf6)) {
            p70.q("[RNScreens] Expected children of type: ".concat(yf6.class.getSimpleName()));
            return;
        }
        if (((yf6) view).getBlockFrameworkTransitionFinalization$react_native_screens_release()) {
            return;
        }
        super.endViewTransition(view);
        ArrayList arrayList = this.N;
        arrayList.remove(view);
        if (arrayList.isEmpty() && (xf0Var = this.M) != null) {
            xf0Var.a = false;
        }
        if (this.K) {
            this.K = false;
            k();
        }
    }

    /* JADX WARN: Code duplicated, block: B:141:0x0305 */
    /* JADX WARN: Code duplicated, block: B:142:0x0309 */
    /* JADX WARN: Code duplicated, block: B:146:0x0319 */
    /* JADX WARN: Code duplicated, block: B:69:0x0102 */
    @Override // defpackage.pe6
    public final void f() {
        ce6 stackAnimation;
        boolean z;
        ScreenStackFragment screenStackFragment;
        int iO;
        int i;
        ScreenStackFragment screenStackFragment2;
        Object obj;
        ScreenStackFragment screenStackFragment3;
        Object obj2;
        ScreenFragment screenFragment;
        yx5 yx5Var = new yx5();
        yx5 yx5Var2 = new yx5();
        this.M = null;
        ArrayList<af6> arrayList = this.x;
        a92 a92Var = new a92(new cl(1, gl0.t0(arrayList)), true, new ff6(this, 0));
        yx5Var.x = ij6.Q(a92Var);
        af6 af6Var = (af6) ij6.Q(new pn1(a92Var, new w53(29), 0));
        if (af6Var == null || af6Var == yx5Var.x) {
            af6Var = null;
        }
        yx5Var2.x = af6Var;
        this.L = af6Var;
        Object obj3 = yx5Var.x;
        ArrayList arrayList2 = this.E;
        boolean z2 = gl0.w0(arrayList2, obj3) && !gl0.w0(this.G, yx5Var.x);
        Object obj4 = yx5Var.x;
        ScreenStackFragment screenStackFragment4 = this.J;
        boolean z3 = obj4 != screenStackFragment4;
        ce6 ce6Var = ce6.y;
        if (obj4 == null || z2) {
            if (obj4 == null || screenStackFragment4 == null || !z3) {
                stackAnimation = null;
                z = true;
            } else {
                stackAnimation = screenStackFragment4.e0().getStackAnimation();
                z = false;
            }
        } else if (screenStackFragment4 != null) {
            z = (arrayList.contains(screenStackFragment4)) || (((ScreenFragment) ((af6) yx5Var.x)).e0().getReplaceAnimation() == be6.x);
            if (z) {
                screenFragment = (ScreenFragment) ((af6) yx5Var.x);
            } else {
                screenFragment = this.J;
                if (screenFragment == null) {
                    stackAnimation = null;
                }
            }
            stackAnimation = screenFragment.e0().getStackAnimation();
        } else {
            this.O = true;
            z = true;
            stackAnimation = ce6Var;
        }
        this.O = z;
        if (z && (obj2 = yx5Var.x) != null) {
            ce6 stackAnimation2 = stackAnimation == null ? ((ScreenFragment) ((af6) obj2)).e0().getStackAnimation() : stackAnimation;
            if ((Build.VERSION.SDK_INT >= 33 || stackAnimation2 == ce6.A || stackAnimation2 == ce6.D || stackAnimation2 == ce6.E || stackAnimation2 == ce6.F) && stackAnimation2 != ce6Var && yx5Var2.x == null) {
                this.M = new q56();
            } else if (yx5Var.x != null) {
                this.M = new p56(Math.max(((arrayList2.size() - 1) - iO) + 1, 0));
            }
        } else if (yx5Var.x != null && z2 && (screenStackFragment = this.J) != null && screenStackFragment.b() && !((af6) yx5Var.x).b() && (iO = ij6.O(new pn1(new cl(1, new t56(arrayList2)), new gf6(0, yx5Var)))) > 1) {
            this.M = new p56(Math.max(((arrayList2.size() - 1) - iO) + 1, 0));
        }
        ov ovVarB = b();
        if (stackAnimation != null) {
            if (z) {
                switch (stackAnimation.ordinal()) {
                    case 0:
                        ovVarB.l(R.anim.rns_default_enter_in, R.anim.rns_default_enter_out);
                        break;
                    case 1:
                        ovVarB.l(R.anim.rns_no_animation_20, R.anim.rns_no_animation_20);
                        break;
                    case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                        ovVarB.l(R.anim.rns_fade_in, R.anim.rns_fade_out);
                        break;
                    case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                        ovVarB.l(R.anim.rns_slide_in_from_bottom, R.anim.rns_no_animation_medium);
                        break;
                    case ma5.LONG_FIELD_NUMBER /* 4 */:
                        ovVarB.l(R.anim.rns_slide_in_from_right, R.anim.rns_slide_out_to_left);
                        break;
                    case ma5.STRING_FIELD_NUMBER /* 5 */:
                        ovVarB.l(R.anim.rns_slide_in_from_left, R.anim.rns_slide_out_to_right);
                        break;
                    case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                        ovVarB.l(R.anim.rns_fade_from_bottom, R.anim.rns_no_animation_350);
                        break;
                    case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                        ovVarB.l(R.anim.rns_ios_from_right_foreground_open, R.anim.rns_ios_from_right_background_open);
                        break;
                    case ma5.BYTES_FIELD_NUMBER /* 8 */:
                        ovVarB.l(R.anim.rns_ios_from_left_foreground_open, R.anim.rns_ios_from_left_background_open);
                        break;
                    default:
                        c82.b();
                        return;
                }
            } else {
                switch (stackAnimation.ordinal()) {
                    case 0:
                        ovVarB.l(R.anim.rns_default_exit_in, R.anim.rns_default_exit_out);
                        break;
                    case 1:
                        ovVarB.l(R.anim.rns_no_animation_20, R.anim.rns_no_animation_20);
                        break;
                    case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                        ovVarB.l(R.anim.rns_fade_in, R.anim.rns_fade_out);
                        break;
                    case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                        ovVarB.l(R.anim.rns_no_animation_medium, R.anim.rns_slide_out_to_bottom);
                        break;
                    case ma5.LONG_FIELD_NUMBER /* 4 */:
                        ovVarB.l(R.anim.rns_slide_in_from_left, R.anim.rns_slide_out_to_right);
                        break;
                    case ma5.STRING_FIELD_NUMBER /* 5 */:
                        ovVarB.l(R.anim.rns_slide_in_from_right, R.anim.rns_slide_out_to_left);
                        break;
                    case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                        ovVarB.l(R.anim.rns_no_animation_250, R.anim.rns_fade_to_bottom);
                        break;
                    case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                        ovVarB.l(R.anim.rns_ios_from_right_background_close, R.anim.rns_ios_from_right_foreground_close);
                        break;
                    case ma5.BYTES_FIELD_NUMBER /* 8 */:
                        ovVarB.l(R.anim.rns_ios_from_left_background_close, R.anim.rns_ios_from_left_foreground_close);
                        break;
                    default:
                        c82.b();
                        return;
                }
            }
        }
        on1 on1Var = new on1(new a92(new cl(1, arrayList2), true, new ff6(this, 1)));
        while (on1Var.hasNext()) {
            ScreenStackFragment screenStackFragment5 = (ScreenStackFragment) on1Var.next();
            screenStackFragment5.getClass();
            ovVarB.j(screenStackFragment5);
        }
        on1 on1Var2 = new on1(new a92(new pn1(new cl(1, arrayList), new gf6(1, yx5Var2)), true, new sw0(yx5Var, 8, this)));
        while (on1Var2.hasNext()) {
            ScreenFragment screenFragment2 = (ScreenFragment) ((af6) on1Var2.next());
            screenFragment2.getClass();
            ovVarB.j(screenFragment2);
        }
        Object obj5 = yx5Var2.x;
        if (obj5 == null || ((ScreenFragment) ((af6) obj5)).w()) {
            Object obj6 = yx5Var.x;
            if (obj6 != null && !((ScreenFragment) ((af6) obj6)).w()) {
                fe6 fe6VarE0 = ((ScreenFragment) ((af6) yx5Var.x)).e0();
                if (fe6VarE0.getSheetShouldOverflowTopInset() || !q23.M(fe6VarE0)) {
                    i = 1;
                } else {
                    ScreenFragment screenFragment3 = (ScreenFragment) ((af6) yx5Var.x);
                    screenFragment3.getClass();
                    i = 1;
                    screenFragment3.n().p = true;
                }
                int id = getId();
                ScreenFragment screenFragment4 = (ScreenFragment) ((af6) yx5Var.x);
                screenFragment4.getClass();
                screenStackFragment2 = null;
                ovVarB.h(id, screenFragment4, null, i);
            }
            obj = yx5Var.x;
            if (obj instanceof ScreenStackFragment) {
                screenStackFragment3 = (ScreenStackFragment) obj;
            } else {
                screenStackFragment3 = screenStackFragment2;
            }
            this.J = screenStackFragment3;
            arrayList2.clear();
            for (af6 af6Var2 : arrayList) {
                af6Var2.getClass();
                arrayList2.add((ScreenStackFragment) af6Var2);
            }
            this.G = ij6.W(new a92(new cl(1, arrayList), true, new w53(28)));
            l();
            ovVarB.f();
        }
        af6 af6Var3 = (af6) yx5Var.x;
        int i2 = 1;
        on1 on1Var3 = new on1(new a92(new pn1(new cl(1, arrayList), new gf6(2, yx5Var2), 0), true, new ff6(this, 2)));
        while (on1Var3.hasNext()) {
            af6 af6Var4 = (af6) on1Var3.next();
            int id2 = getId();
            ScreenFragment screenFragment5 = (ScreenFragment) af6Var4;
            screenFragment5.getClass();
            ovVarB.h(id2, screenFragment5, null, i2);
            ovVarB.k(false, new h35(14, af6Var3));
            i2 = 1;
        }
        screenStackFragment2 = null;
        obj = yx5Var.x;
        if (obj instanceof ScreenStackFragment) {
            screenStackFragment3 = (ScreenStackFragment) obj;
        } else {
            screenStackFragment3 = screenStackFragment2;
        }
        this.J = screenStackFragment3;
        arrayList2.clear();
        while (r1.hasNext()) {
            af6Var2.getClass();
            arrayList2.add((ScreenStackFragment) af6Var2);
        }
        this.G = ij6.W(new a92(new cl(1, arrayList), true, new w53(28)));
        l();
        ovVarB.f();
    }

    public final ArrayList<ScreenStackFragment> getFragments() {
        return this.E;
    }

    public final boolean getGoingForward() {
        return this.O;
    }

    public final fe6 getRootScreen() {
        Object next;
        Iterator it = this.x.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (gl0.w0(this.F, (af6) next));
        af6 af6Var = (af6) next;
        if (af6Var != null) {
            return ((ScreenFragment) af6Var).e0();
        }
        a66.m("[RNScreens] Stack has no root screen set");
        return null;
    }

    public final List<String> getScreenIds() {
        ArrayList arrayList = this.x;
        ArrayList arrayList2 = new ArrayList(il0.j0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((ScreenFragment) ((af6) it.next())).e0().getScreenId());
        }
        return arrayList2;
    }

    @Override // defpackage.pe6
    public fe6 getTopScreen() {
        ScreenStackFragment screenStackFragment = this.J;
        if (screenStackFragment != null) {
            return screenStackFragment.e0();
        }
        return null;
    }

    @Override // defpackage.pe6
    public final void h() {
        this.F.clear();
        super.h();
    }

    @Override // defpackage.pe6
    public final void i(int i) {
        Object obj = this.x.get(i);
        obj.getClass();
        HashSet hashSet = this.F;
        yh7.e(hashSet);
        hashSet.remove((af6) obj);
        super.i(i);
    }

    public final void k() {
        int iS = t73.s(this);
        Context context = getContext();
        context.getClass();
        getId();
        t73.n((ReactContext) context).e(new r20(iS, getId(), 26));
    }

    public final void l() {
        tz0 toolbar;
        ScreenStackFragment screenStackFragment;
        boolean zB;
        ScreenFragment screenFragment;
        tz0 toolbar2;
        so6 so6Var;
        ArrayList arrayList = this.x;
        if (arrayList.size() > 1 && this.L != null && (screenStackFragment = this.J) != null) {
            if (q23.M(screenStackFragment.e0())) {
                fe6 fe6VarE0 = screenStackFragment.e0();
                uf2 fragment = fe6VarE0.getFragment();
                zB = ((fragment == null || (so6Var = ((ScreenStackFragment) fragment).L0) == null) ? fe6VarE0.getSheetInitialDetentIndex() : so6Var.B) > fe6VarE0.getSheetLargestUndimmedDetentIndex();
            } else {
                zB = screenStackFragment.b();
            }
            Iterator it = new g24(gl0.U0(arrayList, j93.Y(0, arrayList.size() - 1))).iterator();
            do {
                ListIterator listIterator = ((s56) it).y;
                if (!listIterator.hasPrevious()) {
                    break;
                }
                af6 af6Var = (af6) listIterator.previous();
                int i = zB ? 4 : 0;
                screenFragment = (ScreenFragment) af6Var;
                fe6 fe6VarE1 = screenFragment.e0();
                fe6VarE1.setImportantForAccessibility(i);
                of6 headerConfig = fe6VarE1.getHeaderConfig();
                if (headerConfig != null && (toolbar2 = headerConfig.getToolbar()) != null) {
                    toolbar2.setImportantForAccessibility(i);
                }
                j(screenFragment.e0(), !zB);
            } while (!screenFragment.equals(this.L));
        }
        fe6 topScreen = getTopScreen();
        if (topScreen != null) {
            topScreen.setImportantForAccessibility(0);
            of6 headerConfig2 = topScreen.getHeaderConfig();
            if (headerConfig2 != null && (toolbar = headerConfig2.getToolbar()) != null) {
                toolbar.setImportantForAccessibility(0);
            }
        }
        fe6 topScreen2 = getTopScreen();
        if (topScreen2 != null) {
            j(topScreen2, true);
        }
    }

    public final void setGoingForward(boolean z) {
        this.O = z;
    }

    @Override // android.view.ViewGroup
    public final void startViewTransition(View view) {
        xf0 xf0Var;
        view.getClass();
        if (!(view instanceof yf6)) {
            of7.g(pa3.i("[RNScreens] Unexpected type of ScreenStack direct subview ", view.getClass()));
            return;
        }
        super.startViewTransition(view);
        boolean z = ((uf2) ((yf6) view).getFragment$react_native_screens_release()).I;
        ArrayList arrayList = this.N;
        if (z) {
            arrayList.add(view);
        }
        if (!arrayList.isEmpty() && (xf0Var = this.M) != null) {
            xf0Var.a = true;
        }
        this.K = true;
    }
}
