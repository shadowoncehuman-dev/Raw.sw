package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import com.swmansion.rnscreens.ScreenFragment;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class pe6 extends ViewGroup {
    public boolean A;
    public boolean B;
    public final sz0 C;
    public af6 D;
    public final ArrayList x;
    public kg2 y;
    public boolean z;

    public pe6(Context context) {
        super(context);
        this.x = new ArrayList();
        this.C = new sz0(2, this);
    }

    private final void setFragmentManager(kg2 kg2Var) {
        this.y = kg2Var;
        this.A = true;
        g();
    }

    public af6 a(fe6 fe6Var) {
        fe6Var.getClass();
        return new ScreenFragment(fe6Var);
    }

    public final ov b() {
        kg2 kg2Var = this.y;
        if (kg2Var == null) {
            p70.s("fragment manager is null when creating transaction");
            return null;
        }
        ov ovVar = new ov(kg2Var);
        ovVar.p = true;
        return ovVar;
    }

    public boolean c(af6 af6Var) {
        return gl0.w0(this.x, af6Var);
    }

    public void d() {
        af6 fragmentWrapper;
        fe6 topScreen = getTopScreen();
        if (topScreen == null || (fragmentWrapper = topScreen.getFragmentWrapper()) == null) {
            return;
        }
        fragmentWrapper.i();
    }

    public final void e() {
        this.A = true;
        Context context = getContext();
        context.getClass();
        ((z97) context).a.runOnUiQueueThread(new h35(13, this));
    }

    public void f() {
        ae6 ae6Var;
        ov ovVarB = b();
        kg2 kg2Var = this.y;
        if (kg2Var == null) {
            p70.s("fragment manager is null when performing update in ScreenContainer");
            return;
        }
        HashSet hashSet = new HashSet(kg2Var.c.C());
        ArrayList arrayList = this.x;
        Iterator it = arrayList.iterator();
        it.getClass();
        while (true) {
            boolean zHasNext = it.hasNext();
            ae6Var = ae6.x;
            if (!zHasNext) {
                break;
            }
            Object next = it.next();
            next.getClass();
            ScreenFragment screenFragment = (ScreenFragment) ((af6) next);
            if (screenFragment.e0().getActivityState() == ae6Var && screenFragment.w()) {
                ovVarB.j(screenFragment);
            }
            hashSet.remove(screenFragment);
        }
        boolean z = false;
        if (!hashSet.isEmpty()) {
            for (uf2 uf2Var : (uf2[]) hashSet.toArray(new uf2[0])) {
                if ((uf2Var instanceof ScreenFragment) && ((ScreenFragment) uf2Var).e0().getContainer() == null) {
                    ovVarB.j(uf2Var);
                }
            }
        }
        boolean z2 = getTopScreen() == null;
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        it2.getClass();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            next2.getClass();
            af6 af6Var = (af6) next2;
            ScreenFragment screenFragment2 = (ScreenFragment) af6Var;
            screenFragment2.e0().setTransitioning(z2);
            if (screenFragment2.e0().getActivityState() != ae6Var) {
                if (screenFragment2.w()) {
                    if (z) {
                        ovVarB.j(screenFragment2);
                        arrayList2.add(af6Var);
                    }
                } else if (z) {
                    arrayList2.add(af6Var);
                } else {
                    ovVarB.h(getId(), screenFragment2, null, 1);
                    z = true;
                }
            }
        }
        Iterator it3 = arrayList2.iterator();
        it3.getClass();
        while (it3.hasNext()) {
            Object next3 = it3.next();
            next3.getClass();
            ovVarB.h(getId(), (ScreenFragment) ((af6) next3), null, 1);
        }
        ovVarB.f();
    }

    public final void g() {
        kg2 kg2Var;
        if (!this.A || !this.z || (kg2Var = this.y) == null || kg2Var.J) {
            return;
        }
        this.A = false;
        f();
        d();
    }

    public final int getScreenCount() {
        return this.x.size();
    }

    public fe6 getTopScreen() {
        Object next;
        Iterator it = this.x.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((ScreenFragment) ((af6) next)).e0().getActivityState() != ae6.z);
        af6 af6Var = (af6) next;
        if (af6Var != null) {
            return ((ScreenFragment) af6Var).e0();
        }
        return null;
    }

    public void h() {
        ArrayList arrayList = this.x;
        Iterator it = arrayList.iterator();
        it.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            ((ScreenFragment) ((af6) next)).e0().setContainer(null);
        }
        arrayList.clear();
        e();
    }

    public void i(int i) {
        ArrayList arrayList = this.x;
        ((ScreenFragment) ((af6) arrayList.get(i))).e0().setContainer(null);
        arrayList.remove(i);
        e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        boolean z;
        boolean z2;
        kg2 kg2VarO;
        Unit unit;
        super.onAttachedToWindow();
        this.z = true;
        ViewParent parent = this;
        while (true) {
            z = parent instanceof ps5;
            if (z || (parent instanceof rg2) || parent.getParent() == null) {
                break;
            }
            parent = parent.getParent();
            parent.getClass();
        }
        if (parent instanceof fe6) {
            af6 fragmentWrapper = ((fe6) parent).getFragmentWrapper();
            if (fragmentWrapper != null) {
                this.D = fragmentWrapper;
                ScreenFragment screenFragment = (ScreenFragment) fragmentWrapper;
                screenFragment.u0.add(this);
                kg2 kg2VarP = screenFragment.p();
                kg2VarP.getClass();
                setFragmentManager(kg2VarP);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit != null) {
                return;
            }
            a66.m("Parent Screen does not have its Fragment attached");
            return;
        }
        if (parent instanceof rg2) {
            uf2 associatedFragment = ((rg2) parent).getAssociatedFragment();
            if (associatedFragment == null) {
                a66.l(parent, " returned nullish fragment", "[RNScreens] Parent ");
                return;
            }
            kg2 kg2VarP2 = associatedFragment.p();
            kg2VarP2.getClass();
            setFragmentManager(kg2VarP2);
            return;
        }
        if (!z) {
            a66.m("ScreenContainer is not attached under ReactRootView");
            return;
        }
        ps5 ps5Var = (ps5) parent;
        Context context = ps5Var.getContext();
        while (true) {
            z2 = context instanceof xf2;
            if (z2 || !(context instanceof ContextWrapper)) {
                break;
            } else {
                context = ((ContextWrapper) context).getBaseContext();
            }
        }
        if (!z2) {
            a66.m("In order to use RNScreens components your app's activity need to extend ReactActivity");
            return;
        }
        xf2 xf2Var = (xf2) context;
        if (xf2Var.o().c.C().isEmpty()) {
            kg2VarO = xf2Var.o();
            kg2VarO.getClass();
        } else {
            try {
                kg2VarO = kg2.B(ps5Var).p();
                kg2VarO.getClass();
            } catch (IllegalStateException unused) {
                kg2VarO = xf2Var.o();
                kg2VarO.getClass();
            }
        }
        setFragmentManager(kg2VarO);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        kg2 kg2Var = this.y;
        if (kg2Var != null && !kg2Var.J) {
            ov ovVar = new ov(kg2Var);
            boolean z = false;
            for (uf2 uf2Var : kg2Var.c.C()) {
                if (uf2Var instanceof ScreenFragment) {
                    ScreenFragment screenFragment = (ScreenFragment) uf2Var;
                    if (screenFragment.e0().getContainer() == this || (screenFragment.e0().getContainer() == null && ((uf2) screenFragment).U == getId())) {
                        ovVar.j(uf2Var);
                        z = true;
                    }
                }
            }
            if (z) {
                ovVar.f();
            }
            kg2Var.z(true);
            kg2Var.F();
        }
        af6 af6Var = this.D;
        if (af6Var != null) {
            ((ScreenFragment) af6Var).u0.remove(this);
        }
        this.D = null;
        super.onDetachedFromWindow();
        this.z = false;
        for (int childCount = getChildCount() - 1; -1 < childCount; childCount--) {
            removeViewAt(childCount);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            getChildAt(i5).layout(0, 0, getWidth(), getHeight());
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            getChildAt(i3).measure(i, i2);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        view.getClass();
        if (view == getFocusedChild()) {
            Object systemService = getContext().getSystemService("input_method");
            systemService.getClass();
            ((InputMethodManager) systemService).hideSoftInputFromWindow(getWindowToken(), 2);
        }
        super.removeView(view);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        sz0 sz0Var;
        super.requestLayout();
        if (this.B || (sz0Var = this.C) == null) {
            return;
        }
        this.B = true;
        jn5 jn5Var = jn5.f;
        if (jn5Var != null) {
            jn5Var.b(in5.NATIVE_ANIMATED_MODULE, sz0Var);
        } else {
            a66.m("ReactChoreographer needs to be initialized.");
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
