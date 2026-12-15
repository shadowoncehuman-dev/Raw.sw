package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import androidx.core.widget.NestedScrollView;
import com.facebook.react.bridge.ReactContext;
import com.swmansion.rnscreens.ScreenFragment;
import com.swmansion.rnscreens.gamma.tabs.screen.TabsScreenFragment;
import com.testranker.android.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k67 extends FrameLayout implements es0, xl0, w67, View.OnLayoutChangeListener {
    public static final /* synthetic */ wj3[] R = {iz5.a.d(new ji4(k67.class, "tabBarHidden", "getTabBarHidden$react_native_screens_release()Z", 0))};
    public final no2 A;
    public boolean B;
    public final l67 C;
    public t67 D;
    public boolean E;
    public kg2 F;
    public final ot0 G;
    public final wy0 H;
    public final g36 I;
    public final wl0 J;
    public final t46 K;
    public boolean L;
    public final FrameLayout M;
    public final r57 N;
    public final p07 O;
    public rb6 P;
    public final p30 Q;
    public q67 x;
    public q67 y;
    public final ArrayList z;

    public k67(z97 z97Var) {
        super(z97Var);
        vw7 vw7Var = vw7.a;
        setId(vw7Var.a());
        q67 q67Var = q67.c;
        this.x = q67Var;
        this.y = q67Var;
        ArrayList arrayList = new ArrayList();
        this.z = arrayList;
        this.A = new no2();
        l67 l67Var = new l67();
        l67Var.a = false;
        l67Var.b = false;
        l67Var.c = false;
        this.C = l67Var;
        ot0 ot0Var = new ot0(z97Var, R.style.Theme_Material3_DayNight_NoActionBar);
        this.G = ot0Var;
        wy0 wy0Var = new wy0(ot0Var, this);
        wy0Var.setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 80));
        this.H = wy0Var;
        this.I = new g36(this);
        this.J = new wl0();
        this.K = new t46(1);
        FrameLayout frameLayout = new FrameLayout(z97Var);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.setId(vw7Var.a());
        this.M = frameLayout;
        this.N = new r57(wy0Var, arrayList);
        this.O = new p07(wy0Var, arrayList);
        this.Q = new p30(this);
        addView(frameLayout);
        addView(wy0Var);
        wy0Var.setOnItemSelectedListener(new k84(15, this));
        l67Var.a = true;
        l67Var.b = true;
        l67Var.c = true;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01d5 */
    /* JADX WARN: Code duplicated, block: B:103:0x01df */
    /* JADX WARN: Code duplicated, block: B:105:0x01e3 */
    /* JADX WARN: Code duplicated, block: B:93:0x01bc */
    /* JADX WARN: Code duplicated, block: B:95:0x01c2 */
    public static boolean d(k67 k67Var, MenuItem menuItem) {
        Object next;
        f67 f67Var;
        ViewGroup viewGroupQ;
        ae6 ae6Var;
        int iNextIndex;
        t46 t46Var = k67Var.K;
        Objects.toString(menuItem);
        jf6 jf6Var = null;
        TabsScreenFragment selectedTab$react_native_screens_release = !k67Var.x.a() ? k67Var.getSelectedTab$react_native_screens_release() : null;
        int itemId = menuItem.getItemId();
        Iterator it = k67Var.z.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((TabsScreenFragment) next).u0 != itemId);
        TabsScreenFragment tabsScreenFragment = (TabsScreenFragment) next;
        boolean z = false;
        if (tabsScreenFragment == null) {
            of7.g(bv0.g("[RNScreens] Can not select item with id: ", menuItem.getItemId(), " - associated fragment does not exist"));
            return false;
        }
        v67 v67Var = tabsScreenFragment.t0;
        boolean z2 = tabsScreenFragment == selectedTab$react_native_screens_release;
        boolean z3 = k67Var.E;
        f67 f67Var2 = f67.x;
        if (z3) {
            t67 t67Var = k67Var.D;
            if (t67Var == null) {
                a66.m("[RNScreens] Attempt to require nullish pendingStateUpdateRequest");
                return false;
            }
            f67Var = t67Var.c;
        } else {
            f67Var = f67Var2;
        }
        if (!z2 && f67Var == f67Var2 && v67Var.getPreventNativeSelection()) {
            q67 q67Var = k67Var.x;
            String requireScreenKey$react_native_screens_release = v67Var.getRequireScreenKey$react_native_screens_release();
            t46Var.getClass();
            q67Var.getClass();
            requireScreenKey$react_native_screens_release.getClass();
            t46Var.a(new sw0(q67Var, 13, requireScreenKey$react_native_screens_release));
            return false;
        }
        if (!k67Var.x.a()) {
            TabsScreenFragment selectedTab$react_native_screens_release2 = k67Var.getSelectedTab$react_native_screens_release();
            f67 f67Var3 = f67.y;
            if (tabsScreenFragment == selectedTab$react_native_screens_release2) {
                q67 q67Var2 = new q67(k67Var.x.a, k67Var.x.b + 1);
                k67Var.x = q67Var2;
                if (f67Var != f67Var3) {
                    k67Var.y = q67Var2;
                }
            } else {
                q67 q67Var3 = new q67(v67Var.getRequireScreenKey$react_native_screens_release(), k67Var.x.b + 1);
                k67Var.x = q67Var3;
                if (f67Var != f67Var3) {
                    k67Var.y = q67Var3;
                }
                kg2 requireFragmentManager = k67Var.getRequireFragmentManager();
                requireFragmentManager.getClass();
                ov ovVar = new ov(requireFragmentManager);
                ovVar.p = true;
                ovVar.g(selectedTab$react_native_screens_release2);
                ovVar.b(new yg2(7, tabsScreenFragment));
                ovVar.f();
            }
        } else {
            if (!k67Var.E || k67Var.D == null) {
                a66.m("Check failed.");
                return false;
            }
            String requireScreenKey$react_native_screens_release2 = v67Var.getRequireScreenKey$react_native_screens_release();
            if (!k67Var.x.a()) {
                a66.m("[RNScreens] Navigation state is already initialized!");
                return false;
            }
            k67Var.x = new q67(requireScreenKey$react_native_screens_release2, 0);
            k67Var.e(tabsScreenFragment);
        }
        if (z2) {
            v67 v67Var2 = ((k67) k67Var.I.x).getSelectedTab$react_native_screens_release().t0;
            if (v67Var2.getShouldUseRepeatedTabSelectionPopToRootSpecialEffect()) {
                View childAt = v67Var2;
                while (childAt != null) {
                    if (!(childAt instanceof jf6)) {
                        if (!(childAt instanceof ViewGroup)) {
                            break;
                        }
                        ViewGroup viewGroup = (ViewGroup) childAt;
                        if (viewGroup.getChildCount() == 0) {
                            break;
                        }
                        childAt = viewGroup.getChildAt(0);
                    } else {
                        jf6Var = (jf6) childAt;
                        break;
                    }
                }
                if (jf6Var != null) {
                    ArrayList arrayList = jf6Var.x;
                    Iterator it2 = arrayList.iterator();
                    int i = 0;
                    while (true) {
                        boolean zHasNext = it2.hasNext();
                        ae6Var = ae6.x;
                        iNextIndex = -1;
                        if (!zHasNext) {
                            i = -1;
                            break;
                        }
                        if (((ScreenFragment) ((af6) it2.next())).e0().getActivityState() != ae6Var) {
                            break;
                        }
                        i++;
                    }
                    ListIterator listIterator = arrayList.listIterator(arrayList.size());
                    while (listIterator.hasPrevious()) {
                        if (((ScreenFragment) ((af6) listIterator.previous())).e0().getActivityState() != ae6Var) {
                            iNextIndex = listIterator.nextIndex();
                            break;
                        }
                    }
                    if (i >= 0 && iNextIndex > i) {
                        int i2 = i + 1;
                        if (i2 <= iNextIndex) {
                            while (true) {
                                fe6 fe6VarE0 = ((ScreenFragment) ((af6) arrayList.get(i2))).e0();
                                if (jf6Var.getContext() instanceof ReactContext) {
                                    int iR = t73.r(jf6Var.getContext());
                                    Context context = jf6Var.getContext();
                                    context.getClass();
                                    fe6VarE0.getId();
                                    t73.n((ReactContext) context).e(new r20(iR, fe6VarE0.getId(), 18));
                                }
                                if (i2 == iNextIndex) {
                                    break;
                                }
                                i2++;
                            }
                        }
                    } else if (v67Var2.getShouldUseRepeatedTabSelectionScrollToTopSpecialEffect() && (viewGroupQ = v67Var2.z.q(v67Var2)) != null && viewGroupQ.getScrollY() > 0) {
                        if (viewGroupQ instanceof ScrollView) {
                            ScrollView scrollView = (ScrollView) viewGroupQ;
                            scrollView.smoothScrollTo(scrollView.getScrollX(), 0);
                        } else if (viewGroupQ instanceof NestedScrollView) {
                            NestedScrollView nestedScrollView = (NestedScrollView) viewGroupQ;
                            nestedScrollView.z(nestedScrollView.getScrollX() - nestedScrollView.getScrollX(), 0 - nestedScrollView.getScrollY(), false);
                        }
                    }
                    z = true;
                } else if (v67Var2.getShouldUseRepeatedTabSelectionScrollToTopSpecialEffect()) {
                    if (viewGroupQ instanceof ScrollView) {
                        ScrollView scrollView2 = (ScrollView) viewGroupQ;
                        scrollView2.smoothScrollTo(scrollView2.getScrollX(), 0);
                    } else if (viewGroupQ instanceof NestedScrollView) {
                        NestedScrollView nestedScrollView2 = (NestedScrollView) viewGroupQ;
                        nestedScrollView2.z(nestedScrollView2.getScrollX() - nestedScrollView2.getScrollX(), 0 - nestedScrollView2.getScrollY(), false);
                    }
                    z = true;
                }
            } else if (v67Var2.getShouldUseRepeatedTabSelectionScrollToTopSpecialEffect()) {
                if (viewGroupQ instanceof ScrollView) {
                    ScrollView scrollView3 = (ScrollView) viewGroupQ;
                    scrollView3.smoothScrollTo(scrollView3.getScrollX(), 0);
                } else if (viewGroupQ instanceof NestedScrollView) {
                    NestedScrollView nestedScrollView3 = (NestedScrollView) viewGroupQ;
                    nestedScrollView3.z(nestedScrollView3.getScrollX() - nestedScrollView3.getScrollX(), 0 - nestedScrollView3.getScrollY(), false);
                }
                z = true;
            }
        }
        if (!z2) {
            k67Var.C.b = true;
        }
        q67 q67Var4 = k67Var.x;
        t46Var.getClass();
        q67Var4.getClass();
        t46Var.a(new r67(q67Var4, z2, z, f67Var));
        return true;
    }

    private final kg2 getRequireFragmentManager() {
        kg2 kg2Var = this.F;
        if (kg2Var != null) {
            return kg2Var;
        }
        a66.m("[RNScreens] Attempt to use nullish FragmentManager");
        return null;
    }

    private final Integer getSelectedTabsScreenFragmentId() {
        Iterator it = this.z.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (t73.d(((TabsScreenFragment) it.next()).t0.getRequireScreenKey$react_native_screens_release(), this.x.a)) {
                break;
            }
            i++;
        }
        Integer numValueOf = Integer.valueOf(i);
        if (i != -1) {
            return numValueOf;
        }
        return null;
    }

    public final ViewGroup a() {
        v67 v67Var = getSelectedTab$react_native_screens_release().t0;
        return v67Var.z.q(v67Var);
    }

    @Override // defpackage.xl0
    public final void b(wl0 wl0Var) {
        wl0Var.getClass();
        this.J.b(wl0Var);
    }

    @Override // defpackage.xl0
    public final void c(wl0 wl0Var) {
        wl0Var.getClass();
        this.J.c(wl0Var);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        v38 o38Var;
        WindowInsets windowInsetsF;
        if (!(windowInsets != null ? windowInsets.isConsumed() : true)) {
            a3 a3Var = new a3(7, this);
            while (a3Var.hasNext()) {
                View view = (View) a3Var.next();
                if (view == this.H) {
                    if (this.L) {
                        windowInsetsF = windowInsets;
                    } else {
                        h48 h48VarG = h48.g(this, windowInsets);
                        int i = Build.VERSION.SDK_INT;
                        if (i >= 36) {
                            o38Var = new u38(h48VarG);
                        } else if (i >= 35) {
                            o38Var = new t38(h48VarG);
                        } else if (i >= 34) {
                            o38Var = new s38(h48VarG);
                        } else if (i >= 31) {
                            o38Var = new r38(h48VarG);
                        } else if (i >= 30) {
                            o38Var = new q38(h48VarG);
                        } else {
                            o38Var = i >= 29 ? new o38(h48VarG) : new n38(h48VarG);
                        }
                        o38Var.d(8, n53.e);
                        windowInsetsF = o38Var.b().f();
                    }
                    ((wy0) view).dispatchApplyWindowInsets(windowInsetsF);
                } else {
                    view.dispatchApplyWindowInsets(windowInsets);
                }
            }
        }
        return windowInsets;
    }

    public final void e(TabsScreenFragment tabsScreenFragment) {
        kg2 requireFragmentManager = getRequireFragmentManager();
        requireFragmentManager.getClass();
        ov ovVar = new ov(requireFragmentManager);
        ovVar.p = true;
        for (TabsScreenFragment tabsScreenFragment2 : this.z) {
            ovVar.h(this.M.getId(), tabsScreenFragment2, null, 1);
            ovVar.g(tabsScreenFragment2);
        }
        ovVar.b(new yg2(7, tabsScreenFragment));
        ovVar.f();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x007a */
    /* JADX WARN: Code duplicated, block: B:34:0x00a9 */
    /* JADX WARN: Code duplicated, block: B:38:0x00c3 */
    /* JADX WARN: Code duplicated, block: B:94:0x008b */
    /* JADX WARN: Code duplicated, block: B:96:0x0074 */
    /* JADX WARN: Multi-variable type inference failed */
    public final void f() {
        Iterator it;
        Iterator it2;
        int i;
        l67 l67Var = this.C;
        if ((l67Var.a || l67Var.b || l67Var.c) && isAttachedToWindow()) {
            boolean z = l67Var.c;
            ArrayList<TabsScreenFragment> arrayList = this.z;
            wy0 wy0Var = this.H;
            if (z) {
                l67Var.c = false;
                Menu menu = wy0Var.getMenu();
                menu.getClass();
                if (menu.size() == arrayList.size()) {
                    bl blVarG1 = gl0.g1(arrayList);
                    if (!(blVarG1 instanceof Collection) || !((Collection) blVarG1).isEmpty()) {
                        Iterator it3 = blVarG1.iterator();
                        while (true) {
                            hn1 hn1Var = (hn1) it3;
                            if (hn1Var.y.hasNext()) {
                                o43 o43Var = (o43) hn1Var.next();
                                if (menu.getItem(o43Var.a).getItemId() != ((TabsScreenFragment) o43Var.b).u0) {
                                    menu.clear();
                                    for (TabsScreenFragment tabsScreenFragment : arrayList) {
                                        tabsScreenFragment.getClass();
                                        i = tabsScreenFragment.u0;
                                        if (menu.findItem(i) == null) {
                                            menu.add(0, i, 0, tabsScreenFragment.t0.getTabTitle()).getClass();
                                        }
                                    }
                                    r57 r57Var = this.N;
                                    it = ((ArrayList) r57Var.z).iterator();
                                    while (it.hasNext()) {
                                        ((TabsScreenFragment) it.next()).t0.setMenuItemIconInvalidated$react_native_screens_release(true);
                                    }
                                    it2 = ((ArrayList) r57Var.z).iterator();
                                    while (it2.hasNext()) {
                                        v67 v67Var = ((TabsScreenFragment) it2.next()).t0;
                                        v67Var.setMenuItemActiveIndicatorInvalidated$react_native_screens_release(true);
                                        v67Var.setAppliedActiveIndicatorWidthPx$react_native_screens_release(null);
                                        v67Var.setAppliedActiveIndicatorHeightPx$react_native_screens_release(null);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    menu.clear();
                    while (r7.hasNext()) {
                        tabsScreenFragment.getClass();
                        i = tabsScreenFragment.u0;
                        if (menu.findItem(i) == null) {
                            menu.add(0, i, 0, tabsScreenFragment.t0.getTabTitle()).getClass();
                        }
                    }
                    r57 r57Var2 = this.N;
                    it = ((ArrayList) r57Var2.z).iterator();
                    while (it.hasNext()) {
                        ((TabsScreenFragment) it.next()).t0.setMenuItemIconInvalidated$react_native_screens_release(true);
                    }
                    it2 = ((ArrayList) r57Var2.z).iterator();
                    while (it2.hasNext()) {
                        v67 v67Var2 = ((TabsScreenFragment) it2.next()).t0;
                        v67Var2.setMenuItemActiveIndicatorInvalidated$react_native_screens_release(true);
                        v67Var2.setAppliedActiveIndicatorWidthPx$react_native_screens_release(null);
                        v67Var2.setAppliedActiveIndicatorHeightPx$react_native_screens_release(null);
                    }
                }
            }
            if (l67Var.a) {
                l67Var.a = false;
                t67 t67Var = this.D;
                if (t67Var != null) {
                    if (t67Var == null) {
                        a66.m("[RNScreens] Attempt to require nullish pendingStateUpdateRequest");
                        return;
                    }
                    String str = t67Var.a;
                    TabsScreenFragment tabsScreenFragmentG = g(str);
                    if (tabsScreenFragmentG == null) {
                        of7.g(dr0.j("[RNScreens] Requested fragment for key: ", str, " does not exist"));
                        return;
                    }
                    Integer numValueOf = Integer.valueOf(tabsScreenFragmentG.u0);
                    if (arrayList != null && arrayList.isEmpty()) {
                        numValueOf = null;
                        break;
                    }
                    Iterator it4 = arrayList.iterator();
                    do {
                        if (!it4.hasNext()) {
                            numValueOf = null;
                            break;
                        }
                    } while (((TabsScreenFragment) it4.next()) != tabsScreenFragmentG);
                    if (numValueOf == null) {
                        of7.g("[RNScreens] Failed to find Menu Item for screenKey: ".concat(str));
                        return;
                    }
                    int iIntValue = numValueOf.intValue();
                    boolean z2 = this.B;
                    t46 t46Var = this.K;
                    if (!z2 || this.x.a() || this.y.a() || t67Var.b >= this.y.b) {
                        if (wy0Var.getSelectedItemId() != iIntValue || this.x.a()) {
                            this.E = true;
                            f67 f67Var = t67Var.c;
                            if (f67Var == f67.x) {
                                p70.s("[RNScreens] User-triggered actions should be processed via regular setSelectedItemId callback");
                                return;
                            }
                            wy0Var.D = f67Var;
                            wy0Var.setSelectedItemId(iIntValue);
                            wy0Var.D = null;
                            this.E = false;
                        } else {
                            q67 q67Var = this.x;
                            t46Var.getClass();
                            q67Var.getClass();
                            t46Var.a(new gd5(q67Var, t67Var, s67.y, 2));
                        }
                        this.D = null;
                    } else {
                        q67 q67Var2 = this.x;
                        t46Var.getClass();
                        q67Var2.getClass();
                        t46Var.a(new gd5(q67Var2, t67Var, s67.x, 2));
                        this.D = null;
                    }
                }
            }
            h();
        }
    }

    public final TabsScreenFragment g(String str) {
        Object next;
        Iterator it = this.z.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (t73.d(((TabsScreenFragment) next).t0.getRequireScreenKey$react_native_screens_release(), str)) {
                return (TabsScreenFragment) next;
            }
        }
        next = null;
        return (TabsScreenFragment) next;
    }

    public final wy0 getBottomNavigationView$react_native_screens_release() {
        return this.H;
    }

    public final vl0 getColorScheme$react_native_screens_release() {
        return this.J.d();
    }

    public ep1 getInterfaceInsets() {
        return new ep1(0.0f, 0.0f, 0.0f, this.H.getHeight());
    }

    public final l67 getInvalidationFlags$react_native_screens_release() {
        return this.C;
    }

    public final q67 getNavigationState() {
        return this.x;
    }

    public final boolean getRejectStaleNavigationStateUpdates$react_native_screens_release() {
        return this.B;
    }

    @Override // defpackage.xl0
    public int getResolvedUiNightMode() {
        return this.J.getResolvedUiNightMode();
    }

    public final TabsScreenFragment getSelectedTab$react_native_screens_release() {
        TabsScreenFragment tabsScreenFragmentG = g(this.x.a);
        if (tabsScreenFragmentG != null) {
            return tabsScreenFragmentG;
        }
        a66.m("[RNScreens] No selected tab present");
        return null;
    }

    public final boolean getTabBarHidden$react_native_screens_release() {
        wj3 wj3Var = R[0];
        p30 p30Var = this.Q;
        p30Var.getClass();
        wj3Var.getClass();
        return ((Boolean) ((bv4) p30Var).a).booleanValue();
    }

    public final boolean getTabBarRespectsIMEInsets$react_native_screens_release() {
        return this.L;
    }

    public final void h() {
        l67 l67Var = this.C;
        if (l67Var.b) {
            int i = 0;
            l67Var.b = false;
            this.N.T(this.G, this);
            post(new h67(this, 2));
            p07 p07Var = this.O;
            for (Object obj : (ArrayList) p07Var.y) {
                int i2 = i + 1;
                if (i < 0) {
                    hl0.c0();
                    throw null;
                }
                Menu menu = ((wy0) p07Var.x).getMenu();
                menu.getClass();
                p07Var.a(menu.getItem(i), ((TabsScreenFragment) obj).t0);
                i = i2;
            }
        }
    }

    public final void i(Integer num) {
        int iIntValue;
        if (getTabBarHidden$react_native_screens_release()) {
            iIntValue = 0;
        } else {
            iIntValue = num != null ? num.intValue() : this.H.getHeight();
        }
        rb6 rb6Var = this.P;
        if (rb6Var != null) {
            ep1 ep1Var = new ep1(0.0f, 0.0f, 0.0f, iIntValue);
            if (ep1Var.equals(rb6Var.y)) {
                return;
            }
            rb6Var.y = ep1Var;
            m53 m53Var = rb6Var.D;
            m53Var.getClass();
            if (m53Var == m53.x || m53Var == m53.z) {
                rb6Var.A = true;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        xl0 xl0Var;
        getId();
        super.onAttachedToWindow();
        this.A.S(this);
        kg2 kg2VarJ = vl8.j(this);
        if (kg2VarJ == null) {
            a66.m("[RNScreens] Nullish fragment manager - can't run container operations");
            return;
        }
        this.F = kg2VarJ;
        if (!this.x.a() && !this.x.a()) {
            List listC = getRequireFragmentManager().c.C();
            listC.getClass();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listC) {
                if (obj instanceof TabsScreenFragment) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (this.z.contains((TabsScreenFragment) obj2)) {
                    arrayList2.add(obj2);
                }
            }
            List listB1 = gl0.b1(arrayList2);
            if (listB1.size() != 1 || gl0.B0(listB1) != getSelectedTab$react_native_screens_release()) {
                if (!listB1.isEmpty()) {
                    a66.m("[RNScreens] Unexpected fragment manager state.");
                    return;
                }
                e(getSelectedTab$react_native_screens_release());
            }
        }
        f();
        ow6 ow6Var = new ow6(3, this);
        wl0 wl0Var = this.J;
        wl0Var.getClass();
        if (wl0Var.C) {
            a66.m("[RNScreens] ColorSchemeCoordinator's setup method must not be called again without calling teardown() first.");
            return;
        }
        wl0Var.z = getResources().getConfiguration().uiMode & 48;
        ViewParent parent = getParent();
        while (true) {
            if (parent == null) {
                xl0Var = null;
                break;
            } else {
                if (parent instanceof xl0) {
                    xl0Var = (xl0) parent;
                    break;
                }
                parent = parent.getParent();
            }
        }
        wl0Var.y = xl0Var;
        if (xl0Var != null) {
            xl0Var.c(wl0Var);
        }
        wl0Var.D = ow6Var;
        wl0Var.C = true;
        wl0Var.A = null;
        wl0Var.a();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        wl0 wl0Var = this.J;
        wl0Var.getClass();
        wl0Var.z = configuration != null ? configuration.uiMode & 48 : 0;
        wl0Var.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.F = null;
        no2 no2Var = this.A;
        fs0 fs0Var = (fs0) no2Var.x;
        if (fs0Var != null) {
            fs0Var.b(this);
        }
        no2Var.x = null;
        wl0 wl0Var = this.J;
        xl0 xl0Var = wl0Var.y;
        if (xl0Var != null) {
            xl0Var.b(wl0Var);
        }
        wl0Var.D = null;
        wl0Var.y = null;
        wl0Var.A = null;
        wl0Var.C = false;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (!(view instanceof z30)) {
            a66.c(view, " instead", "[RNScreens] TabsContainer's onLayoutChange expects BottomNavigationView, received ");
            return;
        }
        int i9 = i4 - i2;
        if (i9 != i8 - i6) {
            i(Integer.valueOf(i9));
        }
    }

    public final void setColorScheme$react_native_screens_release(vl0 vl0Var) {
        vl0Var.getClass();
        wl0 wl0Var = this.J;
        wl0Var.getClass();
        wl0Var.x.c(wl0.E[0], vl0Var);
    }

    public void setOnInterfaceInsetsChangeListener(rb6 rb6Var) {
        rb6Var.getClass();
        if (this.P == null) {
            this.H.addOnLayoutChangeListener(this);
        }
        this.P = rb6Var;
    }

    public final void setPendingNavigationStateUpdate$react_native_screens_release(t67 t67Var) {
        this.D = t67Var;
        this.C.a = t67Var != null;
    }

    public final void setRejectStaleNavigationStateUpdates$react_native_screens_release(boolean z) {
        this.B = z;
    }

    public final void setTabBarHidden$react_native_screens_release(boolean z) {
        this.Q.c(R[0], Boolean.valueOf(z));
    }

    public final void setTabBarRespectsIMEInsets$react_native_screens_release(boolean z) {
        this.L = z;
    }
}
