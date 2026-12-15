package defpackage;

import android.R;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableNativeMap;
import com.google.android.material.appbar.AppBarLayout;
import com.swmansion.rnscreens.ScreenFragment;
import com.swmansion.rnscreens.ScreenStackFragment;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class of6 extends h12 implements js5 {
    public static final bj4 i0;
    public static final /* synthetic */ wj3[] j0;
    public final yh1 C;
    public final ArrayList D;
    public final tz0 E;
    public boolean F;
    public boolean G;
    public final nf6 H;
    public final nf6 I;
    public final nf6 J;
    public final nf6 K;
    public final nf6 L;
    public String M;
    public int N;
    public String O;
    public String P;
    public float Q;
    public int R;
    public Integer S;
    public boolean T;
    public boolean U;
    public boolean V;
    public q58 W;
    public boolean a0;
    public int b0;
    public boolean c0;
    public final int d0;
    public final int e0;
    public final pi0 f0;
    public boolean g0;
    public final qf6 h0;

    static {
        ji4 ji4Var = new ji4(of6.class, "consumeTopInset", "getConsumeTopInset()Z", 0);
        jz5 jz5Var = iz5.a;
        j0 = new wj3[]{jz5Var.d(ji4Var), pa3.e(of6.class, "consumeLeftInset", "getConsumeLeftInset()Z", 0, jz5Var), pa3.e(of6.class, "consumeRightInset", "getConsumeRightInset()Z", 0, jz5Var), pa3.e(of6.class, "consumeBottomInset", "getConsumeBottomInset()Z", 0, jz5Var), pa3.e(of6.class, "legacyTopInsetBehavior", "getLegacyTopInsetBehavior()Z", 0, jz5Var)};
        i0 = new bj4(6);
    }

    public of6(z97 z97Var) {
        z97Var.getClass();
        yh1 yh1Var = new yh1();
        super(z97Var);
        this.C = yh1Var;
        this.D = new ArrayList(3);
        this.H = new nf6(this, 0);
        this.I = new nf6(this, 1);
        this.J = new nf6(this, 2);
        this.K = new nf6(this, 3);
        this.L = new nf6(this, 4);
        this.f0 = new pi0(13, this);
        this.h0 = new qf6();
        setVisibility(8);
        tz0 tz0Var = new tz0(z97Var, this);
        this.E = tz0Var;
        this.d0 = tz0Var.getContentInsetStart();
        this.e0 = tz0Var.getContentInsetStartWithNavigation();
        TypedValue typedValue = new TypedValue();
        if (z97Var.getTheme().resolveAttribute(R.attr.colorPrimary, typedValue, true)) {
            tz0Var.setBackgroundColor(typedValue.data);
        }
        tz0Var.setClipChildren(false);
    }

    public static void a(of6 of6Var) {
        ScreenStackFragment screenFragment = of6Var.getScreenFragment();
        if (screenFragment != null) {
            jf6 screenStack = of6Var.getScreenStack();
            if (screenStack == null || !t73.d(screenStack.getRootScreen(), screenFragment.e0())) {
                if (screenFragment.e0().getNativeBackButtonDismissalEnabled()) {
                    screenFragment.i0();
                    return;
                } else {
                    screenFragment.a0();
                    return;
                }
            }
            uf2 uf2Var = ((uf2) screenFragment).T;
            if (uf2Var instanceof ScreenStackFragment) {
                ScreenStackFragment screenStackFragment = (ScreenStackFragment) uf2Var;
                if (screenStackFragment.e0().getNativeBackButtonDismissalEnabled()) {
                    screenStackFragment.i0();
                } else {
                    screenStackFragment.a0();
                }
            }
        }
    }

    private final fe6 getScreen() {
        ViewParent parent = getParent();
        if (parent instanceof fe6) {
            return (fe6) parent;
        }
        return null;
    }

    private final jf6 getScreenStack() {
        fe6 screen = getScreen();
        pe6 container = screen != null ? screen.getContainer() : null;
        if (container instanceof jf6) {
            return (jf6) container;
        }
        return null;
    }

    public final void b() {
        fe6 screen;
        if (getParent() == null || this.V || (screen = getScreen()) == null || screen.O) {
            return;
        }
        d();
    }

    public final void c(tz0 tz0Var, boolean z) {
        int iMax;
        Object next;
        if (z) {
            if (tz0Var.getNavigationIcon() != null) {
                iMax = tz0Var.getPaddingStart() + tz0Var.getCurrentContentInsetStart();
            } else {
                iMax = Math.max(tz0Var.getCurrentContentInsetStart(), tz0Var.getPaddingStart());
            }
            Iterator it = this.D.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((sf6) next).getType() != rf6.x);
            sf6 sf6Var = (sf6) next;
            if (sf6Var != null) {
                iMax = sf6Var.getLeft();
            }
            int paddingEnd = tz0Var.getPaddingEnd() + tz0Var.getCurrentContentInsetEnd();
            this.h0.a(this, getScreen());
            int width = tz0Var.getWidth();
            int height = tz0Var.getHeight();
            float fU = ve2.u(this, width);
            float fU2 = ve2.u(this, height);
            float fU3 = ve2.u(this, iMax);
            float fU4 = ve2.u(this, paddingEnd);
            if (Math.abs(((h12) this).y - fU) >= 0.9f || Math.abs(((h12) this).z - fU2) >= 0.9f || Math.abs(((h12) this).A - fU3) >= 0.9f || Math.abs(((h12) this).B - fU4) >= 0.9f) {
                ((h12) this).y = fU;
                ((h12) this).z = fU2;
                ((h12) this).A = fU3;
                ((h12) this).B = fU4;
                WritableNativeMap writableNativeMap = new WritableNativeMap();
                writableNativeMap.putDouble("frameWidth", fU);
                writableNativeMap.putDouble("frameHeight", fU2);
                writableNativeMap.putDouble("paddingStart", fU3);
                writableNativeMap.putDouble("paddingEnd", fU4);
                zz6 zz6Var = ((h12) this).x;
                if (zz6Var != null) {
                    zz6Var.updateState(writableNativeMap);
                }
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class oO00o0oOoo0.OOoOo000o000o$o00OO0OoO0O00o
    	at oO00o0oOoo0.OOoOo000o000o.OOO0OooOo0O000(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:17)
    	at ooO0OOo0oo00Oo0.O0OO00O0oooo0o.o00O0Oo0o0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:3)
    	at OoOOoOO00O0.o00O0Oo0o0O.o00oo0o0o000oOo(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:14)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.OOOO00oOO0O0o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:102)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.ooO0Oo0O0OOo0(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:74)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.OOoo0o0ooo0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:21)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.OOoooOoOo0OO(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:1)
    	at oOoOOOOO000O.O0ooOOOO00OOOOO.apply(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:44)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.O0ooOOOO00OOOOO(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:32)
     */
    public final void d() {
        gz0 gz0Var;
        Drawable navigationIcon;
        boolean z;
        boolean z2;
        ScreenStackFragment screenFragment;
        ScreenStackFragment screenFragment2;
        tz0 tz0Var;
        ReactContext reactContextG0;
        jf6 screenStack = getScreenStack();
        if (screenStack == null) {
            return;
        }
        boolean zD = t73.d(screenStack.getTopScreen(), getParent());
        if (this.c0 && zD && !this.V) {
            ScreenStackFragment screenFragment3 = getScreenFragment();
            re reVar = (re) (screenFragment3 != null ? screenFragment3.o() : null);
            if (reVar == null) {
                return;
            }
            String str = this.P;
            tz0 tz0Var2 = this.E;
            if (str != null) {
                if (str.equals("rtl")) {
                    tz0Var2.setLayoutDirection(1);
                } else if (t73.d(this.P, "ltr")) {
                    tz0Var2.setLayoutDirection(0);
                }
            }
            fe6 screen = getScreen();
            if (screen != null) {
                if (getContext() instanceof ReactContext) {
                    Context context = getContext();
                    context.getClass();
                    reactContextG0 = (ReactContext) context;
                } else {
                    af6 fragmentWrapper = screen.getFragmentWrapper();
                    reactContextG0 = fragmentWrapper != null ? ((ScreenFragment) fragmentWrapper).g0() : null;
                }
                ek8.N(screen, reVar, reactContextG0);
            }
            boolean z3 = this.F;
            qf6 qf6Var = this.h0;
            if (z3) {
                if (tz0Var2.getParent() != null && (screenFragment2 = getScreenFragment()) != null) {
                    oe oeVar = screenFragment2.A0;
                    if (oeVar != null && (tz0Var = screenFragment2.B0) != null && tz0Var.getParent() == oeVar) {
                        oeVar.removeView(tz0Var);
                    }
                    screenFragment2.B0 = null;
                }
                qf6Var.a(this, getScreen());
                return;
            }
            if (tz0Var2.getParent() == null && (screenFragment = getScreenFragment()) != null) {
                screenFragment.E0 = tz0Var2.getConfig();
                oe oeVar2 = screenFragment.A0;
                if (oeVar2 != null) {
                    oeVar2.addView(tz0Var2);
                }
                me meVar = new me(-2);
                meVar.a = 0;
                tz0Var2.setLayoutParams(meVar);
                screenFragment.B0 = tz0Var2;
            }
            reVar.s(tz0Var2);
            q58 q58VarR = reVar.r();
            if (q58VarR == null) {
                p70.s("Required value was null.");
                return;
            }
            this.W = q58VarR;
            ScreenStackFragment screenFragment4 = getScreenFragment();
            q58VarR.L0((screenFragment4 == null || !screenFragment4.h0() || this.T) ? false : true);
            q58VarR.P0(this.M);
            if (TextUtils.isEmpty(this.M)) {
                this.g0 = true;
            }
            of6 of6Var = tz0Var2.u0;
            tz0Var2.setContentInsetStartWithNavigation(of6Var.getPreferredContentInsetStartWithNavigation());
            int preferredContentInsetStart = of6Var.getPreferredContentInsetStart();
            int preferredContentInsetEnd = of6Var.getPreferredContentInsetEnd();
            tz0Var2.d();
            ((Toolbar) tz0Var2).Q.a(preferredContentInsetStart, preferredContentInsetEnd);
            tz0Var2.setNavigationOnClickListener(this.f0);
            ScreenStackFragment screenFragment5 = getScreenFragment();
            if (screenFragment5 != null && screenFragment5.C0 != (z2 = this.U)) {
                oe oeVar3 = screenFragment5.A0;
                if (oeVar3 != null) {
                    oeVar3.setElevation(z2 ? 0.0f : ak4.E(4.0f));
                }
                oe oeVar4 = screenFragment5.A0;
                if (oeVar4 != null) {
                    oeVar4.setStateListAnimator(null);
                }
                screenFragment5.C0 = z2;
            }
            ScreenStackFragment screenFragment6 = getScreenFragment();
            if (screenFragment6 != null && screenFragment6.D0 != (z = this.G)) {
                if (!q23.M(screenFragment6.e0())) {
                    ViewGroup.LayoutParams layoutParams = screenFragment6.e0().getLayoutParams();
                    layoutParams.getClass();
                    ((iu0) layoutParams).b(z ? null : new AppBarLayout.ScrollingViewBehavior());
                }
                screenFragment6.D0 = z;
            }
            i0.getClass();
            TextView textViewF = bj4.f(tz0Var2);
            int i = this.N;
            if (i != 0) {
                tz0Var2.setTitleTextColor(i);
            }
            if (textViewF != null) {
                String str2 = this.O;
                if (str2 != null || this.R > 0) {
                    int i2 = this.R;
                    AssetManager assets = getContext().getAssets();
                    assets.getClass();
                    textViewF.setTypeface(yh7.d(null, 0, i2, str2, assets));
                }
                float f = this.Q;
                if (f > 0.0f) {
                    textViewF.setTextSize(f);
                }
            }
            Integer num = this.S;
            if (num != null) {
                tz0Var2.setBackgroundColor(num.intValue());
            }
            if (this.b0 != 0 && (navigationIcon = tz0Var2.getNavigationIcon()) != null) {
                navigationIcon.setColorFilter(new PorterDuffColorFilter(this.b0, PorterDuff.Mode.SRC_ATOP));
            }
            for (int childCount = tz0Var2.getChildCount() - 1; -1 < childCount; childCount--) {
                if (tz0Var2.getChildAt(childCount) instanceof sf6) {
                    tz0Var2.removeViewAt(childCount);
                }
            }
            ScreenStackFragment screenFragment7 = getScreenFragment();
            boolean z4 = (screenFragment7 == null || (gz0Var = screenFragment7.H0) == null || ((oh6) gz0Var).p0) ? false : true;
            ArrayList arrayList = this.D;
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                Object obj = arrayList.get(i3);
                obj.getClass();
                sf6 sf6Var = (sf6) obj;
                rf6 type = sf6Var.getType();
                if (type != rf6.B && sf6Var.G != z4) {
                    sf6Var.setHiddenBySearchBar$react_native_screens_release(z4);
                }
                if (type == rf6.A) {
                    View childAt = sf6Var.getChildAt(0);
                    ImageView imageView = childAt instanceof ImageView ? (ImageView) childAt : null;
                    if (imageView == null) {
                        jf4.p("Back button header config view should have Image as first child");
                        return;
                    }
                    q58VarR.N0(imageView.getDrawable());
                } else {
                    fc7 fc7Var = new fc7(-1);
                    int iOrdinal = type.ordinal();
                    if (iOrdinal == 0) {
                        if (!this.a0) {
                            tz0Var2.setNavigationIcon(null);
                        }
                        tz0Var2.setTitle(null);
                        fc7Var.a = 8388611;
                    } else if (iOrdinal == 1) {
                        ((ViewGroup.MarginLayoutParams) fc7Var).width = -1;
                        fc7Var.a = 1;
                        tz0Var2.setTitle(null);
                    } else if (iOrdinal == 2) {
                        fc7Var.a = 8388613;
                    }
                    sf6Var.setLayoutParams(fc7Var);
                    tz0Var2.addView(sf6Var);
                }
            }
            qf6Var.a(this, getScreen());
        }
    }

    public final int getConfigSubviewsCount() {
        return this.D.size();
    }

    public final boolean getConsumeBottomInset() {
        wj3 wj3Var = j0[3];
        nf6 nf6Var = this.K;
        nf6Var.getClass();
        wj3Var.getClass();
        return ((Boolean) ((bv4) nf6Var).a).booleanValue();
    }

    public final boolean getConsumeLeftInset() {
        wj3 wj3Var = j0[1];
        nf6 nf6Var = this.I;
        nf6Var.getClass();
        wj3Var.getClass();
        return ((Boolean) ((bv4) nf6Var).a).booleanValue();
    }

    public final boolean getConsumeRightInset() {
        wj3 wj3Var = j0[2];
        nf6 nf6Var = this.J;
        nf6Var.getClass();
        wj3Var.getClass();
        return ((Boolean) ((bv4) nf6Var).a).booleanValue();
    }

    public final boolean getConsumeTopInset() {
        wj3 wj3Var = j0[0];
        nf6 nf6Var = this.H;
        nf6Var.getClass();
        wj3Var.getClass();
        return ((Boolean) ((bv4) nf6Var).a).booleanValue();
    }

    public final qf6 getHeaderHeightUpdateProxy() {
        return this.h0;
    }

    public final boolean getLegacyTopInsetBehavior() {
        wj3 wj3Var = j0[4];
        nf6 nf6Var = this.L;
        nf6Var.getClass();
        wj3Var.getClass();
        return ((Boolean) ((bv4) nf6Var).a).booleanValue();
    }

    public z75 getPointerEvents() {
        return (z75) this.C.y;
    }

    public final int getPreferredContentInsetEnd() {
        return this.d0;
    }

    public final int getPreferredContentInsetStart() {
        return this.d0;
    }

    public final int getPreferredContentInsetStartWithNavigation() {
        if (this.g0) {
            return 0;
        }
        return this.e0;
    }

    public final ScreenStackFragment getScreenFragment() {
        ViewParent parent = getParent();
        if (!(parent instanceof fe6)) {
            return null;
        }
        uf2 fragment = ((fe6) parent).getFragment();
        if (fragment instanceof ScreenStackFragment) {
            return (ScreenStackFragment) fragment;
        }
        return null;
    }

    public final tz0 getToolbar() {
        return this.E;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c0 = true;
        int iS = t73.s(this);
        Context context = getContext();
        context.getClass();
        getId();
        t73.n((ReactContext) context).e(new r20(iS, getId(), 10));
        d();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c0 = false;
        int iS = t73.s(this);
        Context context = getContext();
        context.getClass();
        getId();
        t73.n((ReactContext) context).e(new r20(iS, getId(), 12));
    }

    public final void setBackButtonInCustomView(boolean z) {
        this.a0 = z;
    }

    public final void setBackgroundColor(Integer num) {
        this.S = num;
    }

    public final void setConsumeBottomInset(boolean z) {
        this.K.c(j0[3], Boolean.valueOf(z));
    }

    public final void setConsumeLeftInset(boolean z) {
        this.I.c(j0[1], Boolean.valueOf(z));
    }

    public final void setConsumeRightInset(boolean z) {
        this.J.c(j0[2], Boolean.valueOf(z));
    }

    public final void setConsumeTopInset(boolean z) {
        this.H.c(j0[0], Boolean.valueOf(z));
    }

    public final void setDirection(String str) {
        this.P = str;
    }

    public final void setHeaderHidden(boolean z) {
        this.F = z;
    }

    public final void setHeaderTranslucent(boolean z) {
        this.G = z;
    }

    public final void setHidden(boolean z) {
        this.F = z;
    }

    public final void setHideBackButton(boolean z) {
        this.T = z;
    }

    public final void setHideShadow(boolean z) {
        this.U = z;
    }

    public final void setLegacyTopInsetBehavior(boolean z) {
        this.L.c(j0[4], Boolean.valueOf(z));
    }

    public final void setTintColor(int i) {
        this.b0 = i;
    }

    public final void setTitle(String str) {
        this.M = str;
    }

    public final void setTitleColor(int i) {
        this.N = i;
    }

    public final void setTitleEmpty(boolean z) {
        this.g0 = z;
    }

    public final void setTitleFontFamily(String str) {
        this.O = str;
    }

    public final void setTitleFontSize(float f) {
        this.Q = f;
    }

    public final void setTitleFontWeight(String str) {
        this.R = yh7.E(str);
    }

    public final void setTranslucent(boolean z) {
        this.G = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
