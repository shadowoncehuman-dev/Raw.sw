package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class ql4 extends ViewGroup implements bc4 {
    public static final int[] w0 = {R.attr.state_checked};
    public static final int[] x0 = {-16842910};
    public final SparseArray A;
    public int B;
    public int C;
    public pl4[] D;
    public int E;
    public int F;
    public ColorStateList G;
    public int H;
    public ColorStateList I;
    public final ColorStateList J;
    public int K;
    public int L;
    public int M;
    public int N;
    public boolean O;
    public Drawable P;
    public ColorStateList Q;
    public int R;
    public final SparseArray S;
    public int T;
    public int U;
    public int V;
    public int W;
    public boolean a0;
    public int b0;
    public int c0;
    public int d0;
    public int e0;
    public int f0;
    public int g0;
    public int h0;
    public am6 i0;
    public boolean j0;
    public ColorStateList k0;
    public sl4 l0;
    public ol4 m0;
    public boolean n0;
    public boolean o0;
    public int p0;
    public int q0;
    public boolean r0;
    public MenuItem s0;
    public int t0;
    public boolean u0;
    public final Rect v0;
    public final qt x;
    public final i6 y;
    public d95 z;

    public ql4(Context context) {
        super(context);
        this.A = new SparseArray();
        this.E = -1;
        this.F = -1;
        this.S = new SparseArray();
        this.T = -1;
        this.U = -1;
        this.V = -1;
        this.W = -1;
        this.h0 = 49;
        this.j0 = false;
        this.p0 = 1;
        this.q0 = 0;
        this.s0 = null;
        this.t0 = 7;
        this.u0 = false;
        this.v0 = new Rect();
        this.J = c();
        if (isInEditMode()) {
            this.x = null;
        } else {
            qt qtVar = new qt();
            this.x = qtVar;
            qtVar.U(0);
            qtVar.o();
            qtVar.S(hm5.c0(getContext(), com.testranker.android.R.attr.motionDurationMedium4, getResources().getInteger(com.testranker.android.R.integer.material_motion_duration_long_1)));
            qtVar.T(hm5.d0(getContext(), com.testranker.android.R.attr.motionEasingStandard, ic.b));
            qtVar.Q(new t97());
        }
        this.y = new i6(4, (w30) this);
        setImportantForAccessibility(1);
    }

    private int getCollapsedVisibleItemCount() {
        return Math.min(this.t0, this.m0.e);
    }

    private ml4 getNewItem() {
        d95 d95Var = this.z;
        ml4 ml4Var = d95Var != null ? (ml4) d95Var.f() : null;
        return ml4Var == null ? new v30(getContext()) : ml4Var;
    }

    private void setBadgeIfNeeded(ml4 ml4Var) {
        iw iwVar;
        int id = ml4Var.getId();
        if (id == -1 || (iwVar = (iw) this.S.get(id)) == null) {
            return;
        }
        ml4Var.setBadge(iwVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        View viewE;
        removeAllViews();
        pl4[] pl4VarArr = this.D;
        if (pl4VarArr != null && this.z != null) {
            for (pl4 pl4Var : pl4VarArr) {
                if (pl4Var instanceof ml4) {
                    ml4 ml4Var = (ml4) pl4Var;
                    this.z.c(ml4Var);
                    ml4Var.j(ml4Var.Q);
                    ml4Var.i0 = null;
                    ml4Var.o0 = 0.0f;
                    ml4Var.x = false;
                }
            }
        }
        this.l0.y = true;
        this.m0.b();
        this.l0.y = false;
        int i = this.m0.c;
        if (i == 0) {
            this.E = 0;
            this.F = 0;
            this.D = null;
            this.z = null;
            return;
        }
        if (this.z == null || this.q0 != i) {
            this.q0 = i;
            this.z = new d95(i);
        }
        HashSet hashSet = new HashSet();
        for (int i2 = 0; i2 < this.m0.b.size(); i2++) {
            hashSet.add(Integer.valueOf(this.m0.a(i2).getItemId()));
        }
        int i3 = 0;
        while (true) {
            SparseArray sparseArray = this.S;
            if (i3 >= sparseArray.size()) {
                break;
            }
            int iKeyAt = sparseArray.keyAt(i3);
            if (!hashSet.contains(Integer.valueOf(iKeyAt))) {
                sparseArray.delete(iKeyAt);
            }
            i3++;
        }
        int size = this.m0.b.size();
        this.D = new pl4[size];
        int i4 = this.B;
        boolean z = i4 != -1 ? i4 == 0 : getCurrentVisibleContentItemCount() > 3;
        int size2 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            MenuItem menuItemA = this.m0.a(i6);
            boolean z2 = menuItemA instanceof hk1;
            if (z2) {
                Context context = getContext();
                il4 il4Var = new il4(context);
                LayoutInflater.from(context).inflate(com.testranker.android.R.layout.m3_navigation_menu_divider, (ViewGroup) il4Var, true);
                il4Var.a();
                il4Var.setOnlyShowWhenExpanded(true);
                il4Var.setDividersEnabled(this.u0);
                viewE = il4Var;
            } else if (menuItemA.hasSubMenu()) {
                if (size2 > 0) {
                    p70.s("Only one layer of submenu is supported; a submenu inside a submenu is not supported by the Navigation Bar.");
                    return;
                }
                tl4 tl4Var = new tl4(getContext());
                int i7 = this.N;
                if (i7 == 0) {
                    i7 = this.L;
                }
                tl4Var.setTextAppearance(i7);
                tl4Var.setTextColor(this.I);
                tl4Var.setOnlyShowWhenExpanded(true);
                tl4Var.c((mb4) menuItemA);
                size2 = menuItemA.getSubMenu().size();
                viewE = tl4Var;
            } else if (size2 > 0) {
                size2--;
                viewE = e(i6, (mb4) menuItemA, z, true);
            } else {
                mb4 mb4Var = (mb4) menuItemA;
                boolean z3 = i5 >= this.t0;
                i5++;
                viewE = e(i6, mb4Var, z, z3);
            }
            if (!z2 && menuItemA.isCheckable() && this.F == -1) {
                this.F = i6;
            }
            this.D[i6] = viewE;
            addView(viewE);
        }
        int iMin = Math.min(size - 1, this.F);
        this.F = iMin;
        setCheckedItem(this.D[iMin].getItemData());
    }

    public final void b(jb4 jb4Var) {
        this.m0 = new ol4(jb4Var);
    }

    public final ColorStateList c() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(R.attr.textColorSecondary, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateListY = lq7.y(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(com.testranker.android.R.attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i = typedValue.data;
        int defaultColor = colorStateListY.getDefaultColor();
        int[] iArr = w0;
        int[] iArr2 = ViewGroup.EMPTY_STATE_SET;
        int[] iArr3 = x0;
        return new ColorStateList(new int[][]{iArr3, iArr, iArr2}, new int[]{colorStateListY.getColorForState(iArr3, defaultColor), i, defaultColor});
    }

    public final m34 d() {
        if (this.i0 == null || this.k0 == null) {
            return null;
        }
        m34 m34Var = new m34(this.i0);
        m34Var.q(this.k0);
        return m34Var;
    }

    public final ml4 e(int i, mb4 mb4Var, boolean z, boolean z2) {
        this.l0.y = true;
        mb4Var.setCheckable(true);
        this.l0.y = false;
        ml4 newItem = getNewItem();
        newItem.setShifting(z);
        newItem.setLabelMaxLines(this.p0);
        newItem.setIconTintList(this.G);
        newItem.setIconSize(this.H);
        newItem.setTextColor(this.J);
        newItem.setTextAppearanceInactive(this.K);
        newItem.setTextAppearanceActive(this.L);
        newItem.setHorizontalTextAppearanceInactive(this.M);
        newItem.setHorizontalTextAppearanceActive(this.N);
        newItem.setTextAppearanceActiveBoldEnabled(this.O);
        newItem.setTextColor(this.I);
        int i2 = this.T;
        if (i2 != -1) {
            newItem.setItemPaddingTop(i2);
        }
        int i3 = this.U;
        if (i3 != -1) {
            newItem.setItemPaddingBottom(i3);
        }
        newItem.setMeasureBottomPaddingFromLabelBaseline(this.n0);
        newItem.setLabelFontScalingEnabled(this.o0);
        int i4 = this.V;
        if (i4 != -1) {
            newItem.setActiveIndicatorLabelPadding(i4);
        }
        int i5 = this.W;
        if (i5 != -1) {
            newItem.setIconLabelHorizontalSpacing(i5);
        }
        newItem.setActiveIndicatorWidth(this.b0);
        newItem.setActiveIndicatorHeight(this.c0);
        newItem.setActiveIndicatorExpandedWidth(this.d0);
        newItem.setActiveIndicatorExpandedHeight(this.e0);
        newItem.setActiveIndicatorMarginHorizontal(this.f0);
        newItem.setItemGravity(this.h0);
        newItem.setActiveIndicatorExpandedPadding(this.v0);
        newItem.setActiveIndicatorExpandedMarginHorizontal(this.g0);
        newItem.setActiveIndicatorDrawable(d());
        newItem.setActiveIndicatorResizeable(this.j0);
        newItem.setActiveIndicatorEnabled(this.a0);
        Drawable drawable = this.P;
        if (drawable != null) {
            newItem.setItemBackground(drawable);
        } else {
            newItem.setItemBackground(this.R);
        }
        newItem.setItemRippleColor(this.Q);
        newItem.setLabelVisibilityMode(this.B);
        newItem.setItemIconGravity(this.C);
        newItem.setOnlyShowWhenExpanded(z2);
        newItem.setExpanded(this.r0);
        newItem.c(mb4Var);
        newItem.setItemPosition(i);
        int i6 = mb4Var.a;
        newItem.setOnTouchListener((View.OnTouchListener) this.A.get(i6));
        newItem.setOnClickListener(this.y);
        int i7 = this.E;
        if (i7 != 0 && i6 == i7) {
            this.F = i;
        }
        setBadgeIfNeeded(newItem);
        return newItem;
    }

    public int getActiveIndicatorLabelPadding() {
        return this.V;
    }

    public SparseArray<iw> getBadgeDrawables() {
        return this.S;
    }

    public int getCurrentVisibleContentItemCount() {
        return this.r0 ? this.m0.d : getCollapsedVisibleItemCount();
    }

    public int getHorizontalItemTextAppearanceActive() {
        return this.N;
    }

    public int getHorizontalItemTextAppearanceInactive() {
        return this.M;
    }

    public int getIconLabelHorizontalSpacing() {
        return this.W;
    }

    public ColorStateList getIconTintList() {
        return this.G;
    }

    public ColorStateList getItemActiveIndicatorColor() {
        return this.k0;
    }

    public boolean getItemActiveIndicatorEnabled() {
        return this.a0;
    }

    public int getItemActiveIndicatorExpandedHeight() {
        return this.e0;
    }

    public int getItemActiveIndicatorExpandedMarginHorizontal() {
        return this.g0;
    }

    public int getItemActiveIndicatorExpandedWidth() {
        return this.d0;
    }

    public int getItemActiveIndicatorHeight() {
        return this.c0;
    }

    public int getItemActiveIndicatorMarginHorizontal() {
        return this.f0;
    }

    public am6 getItemActiveIndicatorShapeAppearance() {
        return this.i0;
    }

    public int getItemActiveIndicatorWidth() {
        return this.b0;
    }

    public Drawable getItemBackground() {
        pl4[] pl4VarArr = this.D;
        if (pl4VarArr != null && pl4VarArr.length > 0) {
            for (pl4 pl4Var : pl4VarArr) {
                if (pl4Var instanceof ml4) {
                    return ((ml4) pl4Var).getBackground();
                }
            }
        }
        return this.P;
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.R;
    }

    public int getItemGravity() {
        return this.h0;
    }

    public int getItemIconGravity() {
        return this.C;
    }

    public int getItemIconSize() {
        return this.H;
    }

    public int getItemPaddingBottom() {
        return this.U;
    }

    public int getItemPaddingTop() {
        return this.T;
    }

    public ColorStateList getItemRippleColor() {
        return this.Q;
    }

    public int getItemTextAppearanceActive() {
        return this.L;
    }

    public int getItemTextAppearanceInactive() {
        return this.K;
    }

    public ColorStateList getItemTextColor() {
        return this.I;
    }

    public int getLabelMaxLines() {
        return this.p0;
    }

    public int getLabelVisibilityMode() {
        return this.B;
    }

    public ol4 getMenu() {
        return this.m0;
    }

    public boolean getScaleLabelTextWithFont() {
        return this.o0;
    }

    public int getSelectedItemId() {
        return this.E;
    }

    public int getSelectedItemPosition() {
        return this.F;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(1, getCurrentVisibleContentItemCount(), false, 1));
    }

    public void setActiveIndicatorLabelPadding(int i) {
        this.V = i;
        pl4[] pl4VarArr = this.D;
        if (pl4VarArr != null) {
            for (pl4 pl4Var : pl4VarArr) {
                if (pl4Var instanceof ml4) {
                    ((ml4) pl4Var).setActiveIndicatorLabelPadding(i);
                }
            }
        }
    }

    public void setCheckedItem(MenuItem menuItem) {
        if (this.s0 == menuItem || !menuItem.isCheckable()) {
            return;
        }
        MenuItem menuItem2 = this.s0;
        if (menuItem2 != null && menuItem2.isChecked()) {
            this.s0.setChecked(false);
        }
        menuItem.setChecked(true);
        this.s0 = menuItem;
    }

    public void setCollapsedMaxItemCount(int i) {
        this.t0 = i;
    }

    public void setExpanded(boolean z) {
        this.r0 = z;
        pl4[] pl4VarArr = this.D;
        if (pl4VarArr != null) {
            for (pl4 pl4Var : pl4VarArr) {
                pl4Var.setExpanded(z);
            }
        }
    }

    public void setHorizontalItemTextAppearanceActive(int i) {
        this.N = i;
        pl4[] pl4VarArr = this.D;
        if (pl4VarArr != null) {
            for (pl4 pl4Var : pl4VarArr) {
                if (pl4Var instanceof ml4) {
                    ((ml4) pl4Var).setHorizontalTextAppearanceActive(i);
                }
            }
        }
    }

    public void setHorizontalItemTextAppearanceInactive(int i) {
        this.M = i;
        pl4[] pl4VarArr = this.D;
        if (pl4VarArr != null) {
            for (pl4 pl4Var : pl4VarArr) {
                if (pl4Var instanceof ml4) {
                    ((ml4) pl4Var).setHorizontalTextAppearanceInactive(i);
                }
            }
        }
    }

    public void setIconLabelHorizontalSpacing(int i) {
        this.W = i;
        pl4[] pl4VarArr = this.D;
        if (pl4VarArr != null) {
            for (pl4 pl4Var : pl4VarArr) {
                if (pl4Var instanceof ml4) {
                    ((ml4) pl4Var).setIconLabelHorizontalSpacing(i);
                }
            }
        }
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.G = colorStateList;
        pl4[] pl4VarArr = this.D;
        if (pl4VarArr != null) {
            for (pl4 pl4Var : pl4VarArr) {
                if (pl4Var instanceof ml4) {
                    ((ml4) pl4Var).setIconTintList(colorStateList);
                }
            }
        }
    }

    public void setItemActiveIndicatorColor(ColorStateList colorStateList) {
        this.k0 = colorStateList;
        pl4[] pl4VarArr = this.D;
        if (pl4VarArr != null) {
            for (pl4 pl4Var : pl4VarArr) {
                if (pl4Var instanceof ml4) {
                    ((ml4) pl4Var).setActiveIndicatorDrawable(d());
                }
            }
        }
    }

    public void setItemActiveIndicatorEnabled(boolean z) {
        this.a0 = z;
        pl4[] pl4VarArr = this.D;
        if (pl4VarArr != null) {
            for (pl4 pl4Var : pl4VarArr) {
                if (pl4Var instanceof ml4) {
                    ((ml4) pl4Var).setActiveIndicatorEnabled(z);
                }
            }
        }
    }

    public void setItemActiveIndicatorExpandedHeight(int i) {
        this.e0 = i;
        pl4[] pl4VarArr = this.D;
        if (pl4VarArr != null) {
            for (pl4 pl4Var : pl4VarArr) {
                if (pl4Var instanceof ml4) {
                    ((ml4) pl4Var).setActiveIndicatorExpandedHeight(i);
                }
            }
        }
    }

    public void setItemActiveIndicatorExpandedMarginHorizontal(int i) {
        this.g0 = i;
        pl4[] pl4VarArr = this.D;
        if (pl4VarArr != null) {
            for (pl4 pl4Var : pl4VarArr) {
                if (pl4Var instanceof ml4) {
                    ((ml4) pl4Var).setActiveIndicatorExpandedMarginHorizontal(i);
                }
            }
        }
    }

    public void setItemActiveIndicatorExpandedWidth(int i) {
        this.d0 = i;
        pl4[] pl4VarArr = this.D;
        if (pl4VarArr != null) {
            for (pl4 pl4Var : pl4VarArr) {
                if (pl4Var instanceof ml4) {
                    ((ml4) pl4Var).setActiveIndicatorExpandedWidth(i);
                }
            }
        }
    }

    public void setItemActiveIndicatorHeight(int i) {
        this.c0 = i;
        pl4[] pl4VarArr = this.D;
        if (pl4VarArr != null) {
            for (pl4 pl4Var : pl4VarArr) {
                if (pl4Var instanceof ml4) {
                    ((ml4) pl4Var).setActiveIndicatorHeight(i);
                }
            }
        }
    }

    public void setItemActiveIndicatorMarginHorizontal(int i) {
        this.f0 = i;
        pl4[] pl4VarArr = this.D;
        if (pl4VarArr != null) {
            for (pl4 pl4Var : pl4VarArr) {
                if (pl4Var instanceof ml4) {
                    ((ml4) pl4Var).setActiveIndicatorMarginHorizontal(i);
                }
            }
        }
    }

    public void setItemActiveIndicatorResizeable(boolean z) {
        this.j0 = z;
        pl4[] pl4VarArr = this.D;
        if (pl4VarArr != null) {
            for (pl4 pl4Var : pl4VarArr) {
                if (pl4Var instanceof ml4) {
                    ((ml4) pl4Var).setActiveIndicatorResizeable(z);
                }
            }
        }
    }

    public void setItemActiveIndicatorShapeAppearance(am6 am6Var) {
        this.i0 = am6Var;
        pl4[] pl4VarArr = this.D;
        if (pl4VarArr != null) {
            for (pl4 pl4Var : pl4VarArr) {
                if (pl4Var instanceof ml4) {
                    ((ml4) pl4Var).setActiveIndicatorDrawable(d());
                }
            }
        }
    }

    public void setItemActiveIndicatorWidth(int i) {
        this.b0 = i;
        pl4[] pl4VarArr = this.D;
        if (pl4VarArr != null) {
            for (pl4 pl4Var : pl4VarArr) {
                if (pl4Var instanceof ml4) {
                    ((ml4) pl4Var).setActiveIndicatorWidth(i);
                }
            }
        }
    }

    public void setItemBackground(Drawable drawable) {
        this.P = drawable;
        pl4[] pl4VarArr = this.D;
        if (pl4VarArr != null) {
            for (pl4 pl4Var : pl4VarArr) {
                if (pl4Var instanceof ml4) {
                    ((ml4) pl4Var).setItemBackground(drawable);
                }
            }
        }
    }

    public void setItemBackgroundRes(int i) {
        this.R = i;
        pl4[] pl4VarArr = this.D;
        if (pl4VarArr != null) {
            for (pl4 pl4Var : pl4VarArr) {
                if (pl4Var instanceof ml4) {
                    ((ml4) pl4Var).setItemBackground(i);
                }
            }
        }
    }

    public void setItemGravity(int i) {
        this.h0 = i;
        pl4[] pl4VarArr = this.D;
        if (pl4VarArr != null) {
            for (pl4 pl4Var : pl4VarArr) {
                if (pl4Var instanceof ml4) {
                    ((ml4) pl4Var).setItemGravity(i);
                }
            }
        }
    }

    public void setItemIconGravity(int i) {
        this.C = i;
        pl4[] pl4VarArr = this.D;
        if (pl4VarArr != null) {
            for (pl4 pl4Var : pl4VarArr) {
                if (pl4Var instanceof ml4) {
                    ((ml4) pl4Var).setItemIconGravity(i);
                }
            }
        }
    }

    public void setItemIconSize(int i) {
        this.H = i;
        pl4[] pl4VarArr = this.D;
        if (pl4VarArr != null) {
            for (pl4 pl4Var : pl4VarArr) {
                if (pl4Var instanceof ml4) {
                    ((ml4) pl4Var).setIconSize(i);
                }
            }
        }
    }

    public void setItemPaddingBottom(int i) {
        this.U = i;
        pl4[] pl4VarArr = this.D;
        if (pl4VarArr != null) {
            for (pl4 pl4Var : pl4VarArr) {
                if (pl4Var instanceof ml4) {
                    ((ml4) pl4Var).setItemPaddingBottom(this.U);
                }
            }
        }
    }

    public void setItemPaddingTop(int i) {
        this.T = i;
        pl4[] pl4VarArr = this.D;
        if (pl4VarArr != null) {
            for (pl4 pl4Var : pl4VarArr) {
                if (pl4Var instanceof ml4) {
                    ((ml4) pl4Var).setItemPaddingTop(i);
                }
            }
        }
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.Q = colorStateList;
        pl4[] pl4VarArr = this.D;
        if (pl4VarArr != null) {
            for (pl4 pl4Var : pl4VarArr) {
                if (pl4Var instanceof ml4) {
                    ((ml4) pl4Var).setItemRippleColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextAppearanceActive(int i) {
        this.L = i;
        pl4[] pl4VarArr = this.D;
        if (pl4VarArr != null) {
            for (pl4 pl4Var : pl4VarArr) {
                if (pl4Var instanceof ml4) {
                    ((ml4) pl4Var).setTextAppearanceActive(i);
                }
            }
        }
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z) {
        this.O = z;
        pl4[] pl4VarArr = this.D;
        if (pl4VarArr != null) {
            for (pl4 pl4Var : pl4VarArr) {
                if (pl4Var instanceof ml4) {
                    ((ml4) pl4Var).setTextAppearanceActiveBoldEnabled(z);
                }
            }
        }
    }

    public void setItemTextAppearanceInactive(int i) {
        this.K = i;
        pl4[] pl4VarArr = this.D;
        if (pl4VarArr != null) {
            for (pl4 pl4Var : pl4VarArr) {
                if (pl4Var instanceof ml4) {
                    ((ml4) pl4Var).setTextAppearanceInactive(i);
                }
            }
        }
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.I = colorStateList;
        pl4[] pl4VarArr = this.D;
        if (pl4VarArr != null) {
            for (pl4 pl4Var : pl4VarArr) {
                if (pl4Var instanceof ml4) {
                    ((ml4) pl4Var).setTextColor(colorStateList);
                }
            }
        }
    }

    public void setLabelFontScalingEnabled(boolean z) {
        this.o0 = z;
        pl4[] pl4VarArr = this.D;
        if (pl4VarArr != null) {
            for (pl4 pl4Var : pl4VarArr) {
                if (pl4Var instanceof ml4) {
                    ((ml4) pl4Var).setLabelFontScalingEnabled(z);
                }
            }
        }
    }

    public void setLabelMaxLines(int i) {
        this.p0 = i;
        pl4[] pl4VarArr = this.D;
        if (pl4VarArr != null) {
            for (pl4 pl4Var : pl4VarArr) {
                if (pl4Var instanceof ml4) {
                    ((ml4) pl4Var).setLabelMaxLines(i);
                }
            }
        }
    }

    public void setLabelVisibilityMode(int i) {
        this.B = i;
    }

    public void setMeasurePaddingFromLabelBaseline(boolean z) {
        this.n0 = z;
        pl4[] pl4VarArr = this.D;
        if (pl4VarArr != null) {
            for (pl4 pl4Var : pl4VarArr) {
                if (pl4Var instanceof ml4) {
                    ((ml4) pl4Var).setMeasureBottomPaddingFromLabelBaseline(z);
                }
            }
        }
    }

    public void setPresenter(sl4 sl4Var) {
        this.l0 = sl4Var;
    }

    public void setSubmenuDividersEnabled(boolean z) {
        if (this.u0 == z) {
            return;
        }
        this.u0 = z;
        pl4[] pl4VarArr = this.D;
        if (pl4VarArr != null) {
            for (pl4 pl4Var : pl4VarArr) {
                if (pl4Var instanceof il4) {
                    ((il4) pl4Var).setDividersEnabled(z);
                }
            }
        }
    }
}
