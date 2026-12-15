package defpackage;

import android.view.MenuItem;
import android.view.ViewGroup;
import com.swmansion.rnscreens.gamma.tabs.screen.TabsScreenFragment;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class v67 extends ViewGroup implements rg2, lg6, fs0 {
    public static final /* synthetic */ wj3[] Q;
    public x67 A;
    public String B;
    public final u67 C;
    public final u67 D;
    public final u67 E;
    public final u67 F;
    public final u67 G;
    public final z67 H;
    public final z67 I;
    public boolean J;
    public boolean K;
    public Integer L;
    public Integer M;
    public boolean N;
    public boolean O;
    public boolean P;
    public final z97 x;
    public WeakReference y;
    public final d68 z;

    static {
        ji4 ji4Var = new ji4(v67.class, "tabTitle", "getTabTitle()Ljava/lang/String;", 0);
        jz5 jz5Var = iz5.a;
        Q = new wj3[]{jz5Var.d(ji4Var), pa3.e(v67.class, "appearance", "getAppearance$react_native_screens_release()Lcom/swmansion/rnscreens/gamma/tabs/appearance/TabsAppearance;", 0, jz5Var), pa3.e(v67.class, "badgeValue", "getBadgeValue()Ljava/lang/String;", 0, jz5Var), pa3.e(v67.class, "tabBarItemTestID", "getTabBarItemTestID()Ljava/lang/String;", 0, jz5Var), pa3.e(v67.class, "tabBarItemAccessibilityLabel", "getTabBarItemAccessibilityLabel()Ljava/lang/String;", 0, jz5Var)};
    }

    public v67(z97 z97Var) {
        super(z97Var);
        this.x = z97Var;
        this.y = new WeakReference(null);
        this.z = new d68(8);
        this.C = new u67(this, 0);
        this.D = new u67(this, 1);
        this.E = new u67(this, 2);
        this.F = new u67(this, 3);
        this.G = new u67(this, 4);
        this.H = new z67(z97Var, new sw4(0, this, v67.class, "onIconChange", "onIconChange()V", 0, 4));
        this.I = new z67(z97Var, new sw4(0, this, v67.class, "onIconChange", "onIconChange()V", 0, 5));
        this.J = true;
        this.K = true;
        this.N = true;
        this.O = true;
    }

    public static final void d(v67 v67Var, Object obj, Object obj2) {
        if (t73.d(obj2, obj)) {
            return;
        }
        v67Var.e();
    }

    public final void a(jg6 jg6Var, ViewGroup viewGroup) {
        d68 d68Var = this.z;
        d68Var.getClass();
        d68Var.z = new WeakReference(viewGroup);
    }

    public final void b(es0 es0Var) {
        this.z.I(es0Var);
    }

    public final void c(es0 es0Var) {
        d68 d68Var = this.z;
        d68Var.getClass();
        d68Var.y = new WeakReference(es0Var);
    }

    public final void e() {
        Object next;
        w67 w67Var = (w67) this.y.get();
        if (w67Var != null) {
            k67 k67Var = (k67) w67Var;
            Iterator it = k67Var.z.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((TabsScreenFragment) next).t0 != this);
            TabsScreenFragment tabsScreenFragment = (TabsScreenFragment) next;
            MenuItem menuItemFindItem = tabsScreenFragment != null ? k67Var.H.getMenu().findItem(tabsScreenFragment.u0) : null;
            if (menuItemFindItem != null) {
                g67 appearance$react_native_screens_release = k67Var.getSelectedTab$react_native_screens_release().t0.getAppearance$react_native_screens_release();
                r57 r57Var = k67Var.N;
                r57Var.S(k67Var.G, menuItemFindItem, this, appearance$react_native_screens_release, r57Var.R());
                k67Var.O.a(menuItemFindItem, this);
            }
        }
    }

    public final g67 getAppearance$react_native_screens_release() {
        wj3 wj3Var = Q[1];
        u67 u67Var = this.D;
        u67Var.getClass();
        wj3Var.getClass();
        return (g67) ((bv4) u67Var).a;
    }

    public final Integer getAppliedActiveIndicatorHeightPx$react_native_screens_release() {
        return this.M;
    }

    public final Integer getAppliedActiveIndicatorWidthPx$react_native_screens_release() {
        return this.L;
    }

    public uf2 getAssociatedFragment() {
        w67 w67Var = (w67) this.y.get();
        Object obj = null;
        if (w67Var == null) {
            return null;
        }
        for (Object obj2 : ((k67) w67Var).z) {
            if (((TabsScreenFragment) obj2).t0 == this) {
                obj = obj2;
                break;
            }
        }
        return (TabsScreenFragment) obj;
    }

    public final String getBadgeValue() {
        wj3 wj3Var = Q[2];
        u67 u67Var = this.E;
        u67Var.getClass();
        wj3Var.getClass();
        return (String) ((bv4) u67Var).a;
    }

    public final x67 getEventEmitter$react_native_screens_release() {
        x67 x67Var = this.A;
        if (x67Var != null) {
            return x67Var;
        }
        t73.J("eventEmitter");
        throw null;
    }

    public final z67 getIcon$react_native_screens_release() {
        return this.H;
    }

    public final boolean getPreventNativeSelection() {
        return this.P;
    }

    public final z97 getReactContext() {
        return this.x;
    }

    public final String getRequireScreenKey$react_native_screens_release() {
        String str = this.B;
        if (str != null) {
            return str;
        }
        a66.m("[RNScreens] screenKey MUST NOT be null");
        return null;
    }

    public final String getScreenKey() {
        return this.B;
    }

    public final z67 getSelectedIcon$react_native_screens_release() {
        return this.I;
    }

    public final boolean getShouldUseRepeatedTabSelectionPopToRootSpecialEffect() {
        return this.O;
    }

    public final boolean getShouldUseRepeatedTabSelectionScrollToTopSpecialEffect() {
        return this.N;
    }

    public final String getTabBarItemAccessibilityLabel() {
        wj3 wj3Var = Q[4];
        u67 u67Var = this.G;
        u67Var.getClass();
        wj3Var.getClass();
        return (String) ((bv4) u67Var).a;
    }

    public final String getTabBarItemTestID() {
        wj3 wj3Var = Q[3];
        u67 u67Var = this.F;
        u67Var.getClass();
        wj3Var.getClass();
        return (String) ((bv4) u67Var).a;
    }

    public final String getTabTitle() {
        wj3 wj3Var = Q[0];
        u67 u67Var = this.C;
        u67Var.getClass();
        wj3Var.getClass();
        return (String) ((bv4) u67Var).a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        getId();
        super.onAttachedToWindow();
    }

    public final void setAppearance$react_native_screens_release(g67 g67Var) {
        this.D.c(Q[1], g67Var);
    }

    public final void setAppliedActiveIndicatorHeightPx$react_native_screens_release(Integer num) {
        this.M = num;
    }

    public final void setAppliedActiveIndicatorWidthPx$react_native_screens_release(Integer num) {
        this.L = num;
    }

    public final void setBadgeValue(String str) {
        this.E.c(Q[2], str);
    }

    public final void setEventEmitter$react_native_screens_release(x67 x67Var) {
        x67Var.getClass();
        this.A = x67Var;
    }

    public final void setMenuItemActiveIndicatorInvalidated$react_native_screens_release(boolean z) {
        this.K = z;
    }

    public final void setMenuItemIconInvalidated$react_native_screens_release(boolean z) {
        this.J = z;
    }

    public final void setPreventNativeSelection(boolean z) {
        this.P = z;
    }

    public final void setScreenKey(String str) {
        if (str != null && m17.s0(str)) {
            str = null;
        }
        this.B = str;
    }

    public final void setShouldUseRepeatedTabSelectionPopToRootSpecialEffect(boolean z) {
        this.O = z;
    }

    public final void setShouldUseRepeatedTabSelectionScrollToTopSpecialEffect(boolean z) {
        this.N = z;
    }

    public final void setTabBarItemAccessibilityLabel(String str) {
        this.G.c(Q[4], str);
    }

    public final void setTabBarItemTestID(String str) {
        this.F.c(Q[3], str);
    }

    public final void setTabTitle(String str) {
        this.C.c(Q[0], str);
    }

    public final void setTabsScreenDelegate$react_native_screens_release(w67 w67Var) {
        this.y = new WeakReference(w67Var);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
