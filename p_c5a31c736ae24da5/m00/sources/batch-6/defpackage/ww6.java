package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.google.android.material.appbar.MaterialToolbar;
import com.swmansion.rnscreens.gamma.stack.header.StackHeaderScrollingViewBehavior;
import com.testranker.android.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ww6 extends CoordinatorLayout {
    public final yx6 U;
    public final boolean V;
    public qw6 W;
    public qw6 a0;
    public final o66 b0;
    public final vw6 c0;
    public final md0 d0;
    public final d66 e0;
    public lw6 f0;
    public Map g0;
    public nx6 h0;
    public final gf4 i0;
    public FrameLayout j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [vw6] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, uw6] */
    public ww6(Context context, yx6 yx6Var, boolean z) {
        super(context);
        yx6Var.getClass();
        this.U = yx6Var;
        this.V = z;
        ?? r6 = new Object() { // from class: uw6
            public final void a(qw6 qw6Var, qw6 qw6Var2) {
                ww6 ww6Var = this.a;
                qw6 qw6Var3 = ww6Var.W;
                if (qw6Var3 != null) {
                    qw6Var3.setConfigurationObserver(null);
                }
                ww6Var.W = qw6Var;
                ww6Var.a0 = qw6Var2;
                if (qw6Var != null) {
                    qw6Var.setConfigurationObserver(ww6Var.b0);
                    ww6Var.C(qw6Var);
                } else {
                    ww6Var.E();
                    ww6Var.D();
                    ww6Var.requestLayout();
                }
            }
        };
        this.b0 = new o66(1, this);
        this.c0 = new ne() { // from class: vw6
            public final void a(int i) {
                this.a.B();
            }
        };
        this.d0 = new md0(5, this);
        this.e0 = new d66(new ot0(context, R.style.Theme_Material3_DayNight_NoActionBar));
        this.g0 = er1.x;
        this.h0 = nx6.d;
        this.i0 = new gf4(16, this);
        setTransitionGroup(true);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(yx6Var);
        this.j0 = frameLayout;
        addView(frameLayout, new iu0(-1, -1));
        WeakReference weakReference = yx6Var.G;
        if ((weakReference != null ? (uw6) weakReference.get() : null) != null) {
            a66.m("[RNScreens] Attempted to register header config attach listener before previous listener was cleared.");
            throw null;
        }
        yx6Var.G = new WeakReference(r6);
        qw6 qw6Var = yx6Var.F;
        if (qw6Var != null) {
            r6.a(qw6Var, qw6Var);
        }
    }

    public final void A(MaterialToolbar materialToolbar, String str) {
        qw6 qw6Var = this.a0;
        if (qw6Var != null) {
            Iterable iterable = (List) this.h0.c.get(str);
            if (iterable == null) {
                iterable = dr1.x;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : iterable) {
                Integer num = (Integer) this.g0.get((String) obj);
                if (num != null) {
                    MenuItem menuItemFindItem = materialToolbar.getMenu().findItem(num.intValue());
                    if (menuItemFindItem != null && menuItemFindItem.isChecked()) {
                        arrayList.add(obj);
                    }
                }
            }
            str.getClass();
            rw6 eventEmitter$react_native_screens_release = qw6Var.getEventEmitter$react_native_screens_release();
            eventEmitter$react_native_screens_release.getClass();
            ((EventDispatcher) ((kx) eventEmitter$react_native_screens_release).c).e(new p53(t73.r((ReactContext) ((kx) eventEmitter$react_native_screens_release).b), ((kx) eventEmitter$react_native_screens_release).a, str, arrayList));
        }
    }

    public final void B() {
        qw6 qw6Var;
        lw6 lw6Var;
        qw6 qw6Var2 = this.a0;
        if (qw6Var2 == null || (qw6Var = this.W) == null || (lw6Var = this.f0) == null) {
            return;
        }
        wl6.e(qw6Var2.d0, qw6Var2.getResources().getDisplayMetrics().density, Integer.valueOf(lw6Var.getWidth()), Integer.valueOf(lw6Var.getHeight()), null, Integer.valueOf(qw6Var.getTransparent() ? lw6Var.getTop() : lw6Var.getTop() - lw6Var.getBottom()), 8);
        zw6 leadingSubview = qw6Var.getLeadingSubview();
        if (leadingSubview != null) {
            F(leadingSubview, lw6Var);
        }
        zw6 centerSubview = qw6Var.getCenterSubview();
        if (centerSubview != null) {
            F(centerSubview, lw6Var);
        }
        zw6 trailingSubview = qw6Var.getTrailingSubview();
        if (trailingSubview != null) {
            F(trailingSubview, lw6Var);
        }
        zw6 backgroundSubview = qw6Var.getBackgroundSubview();
        if (backgroundSubview != null) {
            F(backgroundSubview, lw6Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public final void C(qw6 qw6Var) {
        Drawable drawableO;
        int i;
        View collapsingToolbarLayout$react_native_screens_release;
        lw6 kw6Var;
        int i2;
        boolean zJ = yh7.j(qw6Var.getInvalidationFlags-2a6ZA60(), 3);
        ColorStateList colorStateList = null;
        d66 d66Var = this.e0;
        if (zJ) {
            E();
            if (qw6Var.getHidden()) {
                D();
                requestLayout();
                int i3 = yh7.c;
                qw6Var.j(63);
                return;
            }
            d66Var.getClass();
            int i4 = lw6.b0;
            ot0 ot0Var = (ot0) d66Var.x;
            tx6 type = qw6Var.getType();
            type.getClass();
            int iOrdinal = type.ordinal();
            if (iOrdinal == 0) {
                kw6Var = new kw6(ot0Var);
            } else {
                if (iOrdinal != 1 && iOrdinal != 2) {
                    c82.b();
                    return;
                }
                kw6Var = new jw6(ot0Var, type);
            }
            if (qw6Var.getTransparent()) {
                D();
                addView(kw6Var);
            } else {
                addView(kw6Var, 0);
                ViewGroup.LayoutParams layoutParams = this.j0.getLayoutParams();
                layoutParams.getClass();
                iu0 iu0Var = (iu0) layoutParams;
                if (iu0Var.a == null) {
                    iu0Var.b(new StackHeaderScrollingViewBehavior(new l82(5, this)));
                    this.j0.setLayoutParams(iu0Var);
                    this.j0.requestLayout();
                }
            }
            kw6Var.requestApplyInsets();
            MaterialToolbar toolbar = kw6Var.getToolbar();
            zw6 leadingSubview = qw6Var.getLeadingSubview();
            if (leadingSubview != null) {
                xw6 xw6Var = (xw6) leadingSubview;
                ve2.j(xw6Var.getView());
                toolbar.addView(xw6Var.getView(), new fc7(8388611, 0));
            }
            zw6 trailingSubview = qw6Var.getTrailingSubview();
            if (trailingSubview != null) {
                xw6 xw6Var2 = (xw6) trailingSubview;
                ve2.j(xw6Var2.getView());
                toolbar.addView(xw6Var2.getView(), new fc7(8388613, 0));
            }
            zw6 centerSubview = qw6Var.getCenterSubview();
            if (centerSubview != null) {
                if (kw6Var instanceof kw6) {
                    xw6 xw6Var3 = (xw6) centerSubview;
                    ve2.j(xw6Var3.getView());
                    toolbar.addView(xw6Var3.getView(), new fc7(1, 0));
                } else {
                    Log.e("StackHeaderApplicator", "[RNScreens] Center subview is supported only for small header type.");
                }
            } else if (kw6Var instanceof kw6) {
                bh bhVar = new bh(toolbar.getContext(), null);
                bhVar.setSingleLine();
                bhVar.setEllipsize(TextUtils.TruncateAt.END);
                bhVar.setTextAppearance(R.style.TextAppearance_Material3_TitleLarge);
                fc7 fc7Var = new fc7(8388611, 0);
                fc7Var.setMarginStart(toolbar.getContentInsetStart() + toolbar.getTitleMarginStart());
                fc7Var.setMarginEnd(toolbar.getTitleMarginEnd());
                ((ViewGroup.MarginLayoutParams) fc7Var).topMargin = toolbar.getTitleMarginTop();
                ((ViewGroup.MarginLayoutParams) fc7Var).bottomMargin = toolbar.getTitleMarginBottom();
                bhVar.setLayoutParams(fc7Var);
                ((kw6) kw6Var).setManagedTitleView$react_native_screens_release(bhVar);
                toolbar.addView(bhVar, qw6Var.getLayoutDirection() == 1 ? 0 : -1, new fc7(8388611, 0));
            }
            zw6 backgroundSubview = qw6Var.getBackgroundSubview();
            if (backgroundSubview != null) {
                if (kw6Var instanceof jw6) {
                    xw6 xw6Var4 = (xw6) backgroundSubview;
                    ve2.j(xw6Var4.getView());
                    jw6 jw6Var = (jw6) kw6Var;
                    FrameLayout frameLayout = new FrameLayout(jw6Var.getContext());
                    frameLayout.setFitsSystemWindows(true);
                    frameLayout.addView(xw6Var4.getView(), new FrameLayout.LayoutParams(-1, -1));
                    cl0 collapsingToolbarLayout$react_native_screens_release2 = jw6Var.getCollapsingToolbarLayout$react_native_screens_release();
                    zk0 zk0Var = new zk0(-1);
                    int iOrdinal2 = xw6Var4.getCollapseMode().ordinal();
                    if (iOrdinal2 == 0) {
                        i2 = 0;
                    } else {
                        if (iOrdinal2 != 1) {
                            c82.b();
                            return;
                        }
                        i2 = 2;
                    }
                    zk0Var.a = i2;
                    collapsingToolbarLayout$react_native_screens_release2.addView(frameLayout, 0, zk0Var);
                } else {
                    Log.e("StackHeaderApplicator", "[RNScreens] Background subview is supported only for collapsing header types (medium, large).");
                }
            }
            if ((kw6Var instanceof jw6) && qw6Var.getLayoutDirection() == 1) {
                kw6Var.measure(View.MeasureSpec.makeMeasureSpec(getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
                MaterialToolbar toolbar2 = ((jw6) kw6Var).getToolbar();
                int childCount = toolbar2.getChildCount();
                for (int i5 = 0; i5 < childCount; i5++) {
                    View childAt = toolbar2.getChildAt(i5);
                    if (!(childAt instanceof xw6)) {
                        ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
                        toolbar2.removeViewAt(i5);
                        toolbar2.addView(childAt, 0, layoutParams2);
                        break;
                    }
                }
            }
            kw6Var.getToolbar().requestLayout();
            this.f0 = kw6Var;
            kw6Var.a(this.c0);
            kw6Var.addOnLayoutChangeListener(this.d0);
            qw6Var.j(3);
        }
        lw6 lw6Var = this.f0;
        if (lw6Var != null) {
            if (zJ || yh7.j(qw6Var.getInvalidationFlags-2a6ZA60(), 4)) {
                d66Var.getClass();
                if (lw6Var instanceof kw6) {
                    kw6 kw6Var2 = (kw6) lw6Var;
                    bh managedTitleView$react_native_screens_release = kw6Var2.getManagedTitleView$react_native_screens_release();
                    if (managedTitleView$react_native_screens_release != null) {
                        managedTitleView$react_native_screens_release.setText(qw6Var.getTitle());
                    }
                    bh managedTitleView$react_native_screens_release2 = kw6Var2.getManagedTitleView$react_native_screens_release();
                    if (managedTitleView$react_native_screens_release2 != null) {
                        managedTitleView$react_native_screens_release2.requestLayout();
                    }
                } else {
                    if (!(lw6Var instanceof jw6)) {
                        c82.b();
                        return;
                    }
                    ((jw6) lw6Var).getCollapsingToolbarLayout$react_native_screens_release().setTitle(qw6Var.getTitle());
                }
                qw6Var.j(4);
            }
            if (zJ || yh7.j(qw6Var.getInvalidationFlags-2a6ZA60(), 8)) {
                MaterialToolbar toolbar3 = lw6Var.getToolbar();
                d66Var.getClass();
                toolbar3.getClass();
                gf4 gf4Var = this.i0;
                gf4Var.getClass();
                if (!this.V || qw6Var.getBackButtonHidden()) {
                    toolbar3.setNavigationIcon(null);
                    toolbar3.setNavigationOnClickListener(null);
                } else {
                    toolbar3.u0 = null;
                    Drawable navigationIcon = toolbar3.getNavigationIcon();
                    if (navigationIcon != null) {
                        navigationIcon.mutate().setTintList(null);
                        toolbar3.setNavigationIcon(navigationIcon);
                    }
                    Drawable backButtonIcon = qw6Var.getBackButtonIcon();
                    if (backButtonIcon != null) {
                        drawableO = g07.p(toolbar3, backButtonIcon);
                    } else {
                        ot0 ot0Var2 = (ot0) d66Var.x;
                        TypedValue typedValue = new TypedValue();
                        if (!ot0Var2.getTheme().resolveAttribute(R.attr.homeAsUpIndicator, typedValue, true) || (i = typedValue.resourceId) == 0) {
                            Log.w("DrawableUtils", "[RNScreens] Failed to resolve drawable attribute.");
                            drawableO = null;
                        } else {
                            drawableO = l70.o(ot0Var2, i);
                        }
                    }
                    Integer backButtonTintColorNormal = qw6Var.getBackButtonTintColorNormal();
                    Integer backButtonTintColorPressed = qw6Var.getBackButtonTintColorPressed();
                    Integer backButtonTintColorFocused = qw6Var.getBackButtonTintColorFocused();
                    if (backButtonTintColorNormal != null || backButtonTintColorPressed != null || backButtonTintColorFocused != null) {
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        if (backButtonTintColorPressed != null) {
                            int iIntValue = backButtonTintColorPressed.intValue();
                            arrayList.add(new int[]{android.R.attr.state_pressed});
                            arrayList2.add(Integer.valueOf(iIntValue));
                        }
                        if (backButtonTintColorFocused != null) {
                            int iIntValue2 = backButtonTintColorFocused.intValue();
                            arrayList.add(new int[]{android.R.attr.state_focused});
                            arrayList2.add(Integer.valueOf(iIntValue2));
                        }
                        if (backButtonTintColorNormal != null) {
                            int iIntValue3 = backButtonTintColorNormal.intValue();
                            arrayList.add(new int[0]);
                            arrayList2.add(Integer.valueOf(iIntValue3));
                        }
                        colorStateList = new ColorStateList((int[][]) arrayList.toArray(new int[0][]), gl0.a1(arrayList2));
                    }
                    if (colorStateList != null && drawableO != null) {
                        drawableO = drawableO.mutate();
                        drawableO.setTintList(colorStateList);
                    }
                    toolbar3.setNavigationIcon(drawableO);
                    toolbar3.setNavigationOnClickListener(new pi0(15, gf4Var));
                }
                qw6Var.j(8);
            }
            if (zJ || yh7.j(qw6Var.getInvalidationFlags-2a6ZA60(), 16)) {
                d66Var.getClass();
                if ((qw6Var.getScrollFlagEnterAlways() || qw6Var.getScrollFlagEnterAlwaysCollapsed() || qw6Var.getScrollFlagExitUntilCollapsed() || qw6Var.getScrollFlagSnap()) && !qw6Var.getScrollFlagScroll()) {
                    Log.e("StackHeaderApplicator", "[RNScreens] scrollFlag* requires scrollFlagScroll to take effect.");
                }
                if (qw6Var.getScrollFlagEnterAlwaysCollapsed() && !qw6Var.getScrollFlagEnterAlways()) {
                    Log.e("StackHeaderApplicator", "[RNScreens] scrollFlagEnterAlwaysCollapsed requires scrollFlagEnterAlways to take effect.");
                }
                boolean scrollFlagScroll = qw6Var.getScrollFlagScroll();
                ?? r2 = scrollFlagScroll;
                if (qw6Var.getScrollFlagEnterAlways()) {
                    r2 = (scrollFlagScroll ? 1 : 0) | 4;
                }
                ?? r3 = r2;
                if (qw6Var.getScrollFlagEnterAlwaysCollapsed()) {
                    r3 = (r2 == true ? 1 : 0) | 8;
                }
                ?? r4 = r3;
                if (qw6Var.getScrollFlagExitUntilCollapsed()) {
                    r4 = (r3 == true ? 1 : 0) | 2;
                }
                int i6 = r4;
                if (qw6Var.getScrollFlagSnap()) {
                    i6 = (r4 == true ? 1 : 0) | 16;
                }
                if (lw6Var instanceof kw6) {
                    collapsingToolbarLayout$react_native_screens_release = ((kw6) lw6Var).getToolbar();
                } else {
                    if (!(lw6Var instanceof jw6)) {
                        c82.b();
                        return;
                    }
                    collapsingToolbarLayout$react_native_screens_release = ((jw6) lw6Var).getCollapsingToolbarLayout$react_native_screens_release();
                }
                ViewGroup.LayoutParams layoutParams3 = collapsingToolbarLayout$react_native_screens_release.getLayoutParams();
                layoutParams3.getClass();
                me meVar = (me) layoutParams3;
                meVar.a = i6;
                collapsingToolbarLayout$react_native_screens_release.setLayoutParams(meVar);
                lw6Var.f(true, false, true);
                qw6Var.j(16);
            }
            if (yh7.j(qw6Var.getInvalidationFlags-2a6ZA60(), 32)) {
                fx6 toolbarMenu = qw6Var.getToolbarMenu();
                d66Var.getClass();
                toolbarMenu.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                wx5 wx5Var = new wx5();
                wx5Var.x = 1;
                d66.i(toolbarMenu.b, linkedHashMap, linkedHashMap2, new mw6(wx5Var, 0));
                Map mapB0 = x14.b0(linkedHashMap);
                Map mapB1 = x14.b0(linkedHashMap2);
                fx6 toolbarMenu2 = qw6Var.getToolbarMenu();
                toolbarMenu2.getClass();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                wx5 wx5Var2 = new wx5();
                wx5Var2.x = 1;
                d66.j(toolbarMenu2, linkedHashMap3, new mw6(wx5Var2, 1));
                Map mapB2 = x14.b0(linkedHashMap3);
                fx6 toolbarMenu3 = qw6Var.getToolbarMenu();
                toolbarMenu3.getClass();
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                d66.k(toolbarMenu3, linkedHashMap4, linkedHashMap5, linkedHashMap6);
                LinkedHashMap linkedHashMap7 = new LinkedHashMap(y14.Q(linkedHashMap6.size()));
                for (Map.Entry entry : linkedHashMap6.entrySet()) {
                    linkedHashMap7.put(entry.getKey(), gl0.b1((Iterable) entry.getValue()));
                }
                nx6 nx6Var = new nx6(linkedHashMap4, linkedHashMap5, linkedHashMap7);
                d66.o(qw6Var.getToolbarMenu());
                this.g0 = mapB0;
                this.h0 = nx6Var;
                MaterialToolbar toolbar4 = lw6Var.getToolbar();
                fx6 toolbarMenu4 = qw6Var.getToolbarMenu();
                boolean toolbarMenuGroupDividerEnabled = qw6Var.getToolbarMenuGroupDividerEnabled();
                a02 a02Var = new a02(this, 2, lw6Var);
                toolbar4.getClass();
                toolbarMenu4.getClass();
                toolbar4.getMenu().clear();
                Menu menu = toolbar4.getMenu();
                menu.getClass();
                d66.f(toolbar4, menu, toolbarMenu4, mapB0, mapB2);
                if (Build.VERSION.SDK_INT >= 28) {
                    toolbar4.getMenu().setGroupDividerEnabled(toolbarMenuGroupDividerEnabled);
                }
                toolbar4.setOnMenuItemClickListener(new m60(mapB1, 20, a02Var));
                qw6Var.j(32);
            }
        }
        B();
    }

    public final void D() {
        ViewGroup.LayoutParams layoutParams = this.j0.getLayoutParams();
        layoutParams.getClass();
        iu0 iu0Var = (iu0) layoutParams;
        if (iu0Var.a != null) {
            iu0Var.b(null);
            this.j0.setLayoutParams(iu0Var);
            yx6 yx6Var = this.U;
            wl6.e(yx6Var.E, yx6Var.getResources().getDisplayMetrics().density, null, null, null, 0, 14);
            this.j0.requestLayout();
        }
    }

    public final void E() {
        vw6 vw6Var;
        lw6 lw6Var = this.f0;
        if (lw6Var != null) {
            ArrayList arrayList = ((oe) lw6Var).E;
            if (arrayList != null && (vw6Var = this.c0) != null) {
                arrayList.remove(vw6Var);
            }
            lw6Var.removeOnLayoutChangeListener(this.d0);
            removeView(lw6Var);
        }
        this.f0 = null;
        this.g0 = er1.x;
        this.h0 = nx6.d;
    }

    public final void F(zw6 zw6Var, lw6 lw6Var) {
        xw6 backgroundSubview;
        xw6 xw6Var = (xw6) zw6Var;
        View view = xw6Var.getView();
        if (view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        lw6Var.getLocationInWindow(iArr);
        view.getLocationInWindow(iArr2);
        qw6 qw6Var = this.a0;
        if (qw6Var != null) {
            ax6 type = xw6Var.getType();
            int i = iArr2[0] - iArr[0];
            int i2 = iArr2[1] - iArr[1];
            type.getClass();
            int iOrdinal = type.ordinal();
            if (iOrdinal == 0) {
                backgroundSubview = qw6Var.getBackgroundSubview();
            } else if (iOrdinal == 1) {
                backgroundSubview = qw6Var.getLeadingSubview();
            } else if (iOrdinal == 2) {
                backgroundSubview = qw6Var.getCenterSubview();
            } else {
                if (iOrdinal != 3) {
                    c82.b();
                    return;
                }
                backgroundSubview = qw6Var.getTrailingSubview();
            }
            if (backgroundSubview != null) {
                wl6.e(backgroundSubview.C, backgroundSubview.getResources().getDisplayMetrics().density, null, null, Integer.valueOf(i), Integer.valueOf(i2), 6);
            }
        }
    }

    public final yx6 getStackScreen$react_native_screens_release() {
        return this.U;
    }

    public final FrameLayout getStackScreenWrapper$react_native_screens_release() {
        return this.j0;
    }

    public final void setStackScreenWrapper$react_native_screens_release(FrameLayout frameLayout) {
        frameLayout.getClass();
        this.j0 = frameLayout;
    }

    public final String z(MaterialToolbar materialToolbar, String str, Boolean bool) {
        Boolean bool2;
        String str2 = (String) this.h0.a.get(str);
        if (str2 != null && (bool2 = (Boolean) this.h0.b.get(str2)) != null) {
            boolean zBooleanValue = bool2.booleanValue();
            Integer num = (Integer) this.g0.get(str);
            if (num != null) {
                MenuItem menuItemFindItem = materialToolbar.getMenu().findItem(num.intValue());
                if (menuItemFindItem != null) {
                    if (zBooleanValue && t73.d(bool, Boolean.FALSE)) {
                        Log.w("StackHeaderCoordinatorLayout", dr0.k("[RNScreens] Cannot uncheck item '", str, "' in single-selection group '", str2, "'. Check a different item instead."));
                        return null;
                    }
                    boolean zBooleanValue2 = true;
                    if (!zBooleanValue) {
                        if (bool != null) {
                            zBooleanValue2 = bool.booleanValue();
                        } else if (menuItemFindItem.isChecked()) {
                            zBooleanValue2 = false;
                        }
                    }
                    if (menuItemFindItem.isChecked() != zBooleanValue2) {
                        menuItemFindItem.setChecked(zBooleanValue2);
                        return str2;
                    }
                }
            }
        }
        return null;
    }
}
