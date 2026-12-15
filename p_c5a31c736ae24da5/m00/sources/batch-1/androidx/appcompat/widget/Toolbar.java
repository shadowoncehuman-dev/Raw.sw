package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import com.testranker.android.R;
import defpackage.ax5;
import defpackage.b40;
import defpackage.bh;
import defpackage.cc7;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class Toolbar extends ViewGroup {
    public xf A;
    public yf B;
    public final Drawable C;
    public final CharSequence D;
    public xf E;
    public View F;
    public Context G;
    public int H;
    public int I;
    public int J;
    public final int K;
    public final int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public l76 Q;
    public int R;
    public int S;
    public final int T;
    public CharSequence U;
    public CharSequence V;
    public ColorStateList W;
    public ColorStateList a0;
    public boolean b0;
    public boolean c0;
    public final ArrayList d0;
    public final ArrayList e0;
    public final int[] f0;
    public final t58 g0;
    public ArrayList h0;
    public gc7 i0;
    public final fv6 j0;
    public kc7 k0;
    public v6 l0;
    public ec7 m0;
    public b40 n0;
    public ax5 o0;
    public boolean p0;
    public OnBackInvokedCallback q0;
    public OnBackInvokedDispatcher r0;
    public boolean s0;
    public final d97 t0;
    public ActionMenuView x;
    public bh y;
    public bh z;

    public Toolbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.T = 8388627;
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        this.f0 = new int[2];
        this.g0 = new t58(new cc7(this, 1));
        this.h0 = new ArrayList();
        this.j0 = new fv6(this);
        this.t0 = new d97(1, this);
        Context context2 = getContext();
        int[] iArr = fi5.y;
        zu4 zu4VarK = zu4.k(i, 0, context2, attributeSet, iArr);
        nw7.o(this, context, iArr, attributeSet, (TypedArray) zu4VarK.z, i, 0);
        TypedArray typedArray = (TypedArray) zu4VarK.z;
        this.I = typedArray.getResourceId(28, 0);
        this.J = typedArray.getResourceId(19, 0);
        this.T = typedArray.getInteger(0, 8388627);
        this.K = typedArray.getInteger(2, 48);
        int dimensionPixelOffset = typedArray.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray.hasValue(27) ? typedArray.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.P = dimensionPixelOffset;
        this.O = dimensionPixelOffset;
        this.N = dimensionPixelOffset;
        this.M = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.M = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.N = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.O = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.P = dimensionPixelOffset5;
        }
        this.L = typedArray.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray.getDimensionPixelOffset(9, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray.getDimensionPixelOffset(5, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, 0);
        d();
        l76 l76Var = this.Q;
        l76Var.h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            l76Var.e = dimensionPixelSize;
            l76Var.a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            l76Var.f = dimensionPixelSize2;
            l76Var.b = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            l76Var.a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.R = typedArray.getDimensionPixelOffset(10, Integer.MIN_VALUE);
        this.S = typedArray.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        this.C = zu4VarK.e(4);
        this.D = typedArray.getText(3);
        CharSequence text = typedArray.getText(21);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.G = getContext();
        setPopupTheme(typedArray.getResourceId(17, 0));
        Drawable drawableE = zu4VarK.e(16);
        if (drawableE != null) {
            setNavigationIcon(drawableE);
        }
        CharSequence text3 = typedArray.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable drawableE2 = zu4VarK.e(11);
        if (drawableE2 != null) {
            setLogo(drawableE2);
        }
        CharSequence text4 = typedArray.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray.hasValue(29)) {
            setTitleTextColor(zu4VarK.d(29));
        }
        if (typedArray.hasValue(20)) {
            setSubtitleTextColor(zu4VarK.d(20));
        }
        if (typedArray.hasValue(14)) {
            getMenuInflater().inflate(typedArray.getResourceId(14, 0), getMenu());
        }
        zu4VarK.l();
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i = 0; i < menu.size(); i++) {
            arrayList.add(menu.getItem(i));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new r37(getContext());
    }

    public static fc7 h() {
        return new fc7(-2);
    }

    public static fc7 i(ViewGroup.LayoutParams layoutParams) {
        boolean z = layoutParams instanceof fc7;
        if (z) {
            fc7 fc7Var = (fc7) layoutParams;
            fc7 fc7Var2 = new fc7(fc7Var);
            fc7Var2.b = 0;
            fc7Var2.b = fc7Var.b;
            return fc7Var2;
        }
        if (z) {
            fc7 fc7Var3 = new fc7((fc7) layoutParams);
            fc7Var3.b = 0;
            return fc7Var3;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            fc7 fc7Var4 = new fc7(layoutParams);
            fc7Var4.b = 0;
            return fc7Var4;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        fc7 fc7Var5 = new fc7(marginLayoutParams);
        fc7Var5.b = 0;
        ((ViewGroup.MarginLayoutParams) fc7Var5).leftMargin = marginLayoutParams.leftMargin;
        ((ViewGroup.MarginLayoutParams) fc7Var5).topMargin = marginLayoutParams.topMargin;
        ((ViewGroup.MarginLayoutParams) fc7Var5).rightMargin = marginLayoutParams.rightMargin;
        ((ViewGroup.MarginLayoutParams) fc7Var5).bottomMargin = marginLayoutParams.bottomMargin;
        return fc7Var5;
    }

    public static int k(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    public static int l(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final void a(int i, ArrayList arrayList) {
        boolean z = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i, getLayoutDirection());
        arrayList.clear();
        if (!z) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                fc7 fc7Var = (fc7) childAt.getLayoutParams();
                if (fc7Var.b == 0 && t(childAt)) {
                    int i3 = fc7Var.a;
                    int layoutDirection = getLayoutDirection();
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i3, layoutDirection) & 7;
                    if (absoluteGravity2 != 1 && absoluteGravity2 != 3 && absoluteGravity2 != 5) {
                        absoluteGravity2 = layoutDirection == 1 ? 5 : 3;
                    }
                    if (absoluteGravity2 == absoluteGravity) {
                        arrayList.add(childAt);
                    }
                }
            }
            return;
        }
        for (int i4 = childCount - 1; i4 >= 0; i4--) {
            View childAt2 = getChildAt(i4);
            fc7 fc7Var2 = (fc7) childAt2.getLayoutParams();
            if (fc7Var2.b == 0 && t(childAt2)) {
                int i5 = fc7Var2.a;
                int layoutDirection2 = getLayoutDirection();
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i5, layoutDirection2) & 7;
                if (absoluteGravity3 != 1 && absoluteGravity3 != 3 && absoluteGravity3 != 5) {
                    absoluteGravity3 = layoutDirection2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    public final void b(View view, boolean z) {
        fc7 fc7VarI;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            fc7VarI = h();
        } else {
            fc7VarI = !checkLayoutParams(layoutParams) ? i(layoutParams) : (fc7) layoutParams;
        }
        fc7VarI.b = 1;
        if (!z || this.F == null) {
            addView(view, fc7VarI);
        } else {
            view.setLayoutParams(fc7VarI);
            this.e0.add(view);
        }
    }

    public final void c() {
        if (this.E == null) {
            xf xfVar = new xf(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            this.E = xfVar;
            xfVar.setImageDrawable(this.C);
            this.E.setContentDescription(this.D);
            fc7 fc7VarH = h();
            fc7VarH.a = (this.K & 112) | 8388611;
            fc7VarH.b = 2;
            this.E.setLayoutParams(fc7VarH);
            this.E.setOnClickListener(new i6(6, this));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof fc7);
    }

    public final void d() {
        if (this.Q == null) {
            l76 l76Var = new l76();
            l76Var.a = 0;
            l76Var.b = 0;
            l76Var.c = Integer.MIN_VALUE;
            l76Var.d = Integer.MIN_VALUE;
            l76Var.e = 0;
            l76Var.f = 0;
            l76Var.g = false;
            l76Var.h = false;
            this.Q = l76Var;
        }
    }

    public final void e() {
        f();
        ActionMenuView actionMenuView = this.x;
        if (actionMenuView.M == null) {
            jb4 jb4Var = (jb4) actionMenuView.getMenu();
            if (this.m0 == null) {
                this.m0 = new ec7(this);
            }
            this.x.setExpandedActionViewsExclusive(true);
            jb4Var.b(this.m0, this.G);
            v();
        }
    }

    public final void f() {
        if (this.x == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.x = actionMenuView;
            actionMenuView.setPopupTheme(this.H);
            this.x.setOnMenuItemClickListener(this.j0);
            ActionMenuView actionMenuView2 = this.x;
            b40 b40Var = this.n0;
            jv6 jv6Var = new jv6(this);
            actionMenuView2.R = b40Var;
            actionMenuView2.S = jv6Var;
            fc7 fc7VarH = h();
            fc7VarH.a = (this.K & 112) | 8388613;
            this.x.setLayoutParams(fc7VarH);
            b(this.x, false);
        }
    }

    public final void g() {
        if (this.A == null) {
            this.A = new xf(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            fc7 fc7VarH = h();
            fc7VarH.a = (this.K & 112) | 8388611;
            this.A.setLayoutParams(fc7VarH);
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return h();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        fc7 fc7Var = new fc7(context, attributeSet);
        fc7Var.a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, fi5.b);
        fc7Var.a = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        fc7Var.b = 0;
        return fc7Var;
    }

    public CharSequence getCollapseContentDescription() {
        xf xfVar = this.E;
        if (xfVar != null) {
            return xfVar.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        xf xfVar = this.E;
        if (xfVar != null) {
            return xfVar.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        l76 l76Var = this.Q;
        if (l76Var != null) {
            return l76Var.g ? l76Var.a : l76Var.b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i = this.S;
        return i != Integer.MIN_VALUE ? i : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        l76 l76Var = this.Q;
        if (l76Var != null) {
            return l76Var.a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        l76 l76Var = this.Q;
        if (l76Var != null) {
            return l76Var.b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        l76 l76Var = this.Q;
        if (l76Var != null) {
            return l76Var.g ? l76Var.b : l76Var.a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i = this.R;
        return i != Integer.MIN_VALUE ? i : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        jb4 jb4Var;
        ActionMenuView actionMenuView = this.x;
        return (actionMenuView == null || (jb4Var = actionMenuView.M) == null || !jb4Var.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.S, 0));
    }

    public int getCurrentContentInsetLeft() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.R, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        yf yfVar = this.B;
        if (yfVar != null) {
            return yfVar.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        yf yfVar = this.B;
        if (yfVar != null) {
            return yfVar.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        e();
        return this.x.getMenu();
    }

    public View getNavButtonView() {
        return this.A;
    }

    public CharSequence getNavigationContentDescription() {
        xf xfVar = this.A;
        if (xfVar != null) {
            return xfVar.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        xf xfVar = this.A;
        if (xfVar != null) {
            return xfVar.getDrawable();
        }
        return null;
    }

    public v6 getOuterActionMenuPresenter() {
        return this.l0;
    }

    public Drawable getOverflowIcon() {
        e();
        return this.x.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.G;
    }

    public int getPopupTheme() {
        return this.H;
    }

    public CharSequence getSubtitle() {
        return this.V;
    }

    public final TextView getSubtitleTextView() {
        return this.z;
    }

    public CharSequence getTitle() {
        return this.U;
    }

    public int getTitleMarginBottom() {
        return this.P;
    }

    public int getTitleMarginEnd() {
        return this.N;
    }

    public int getTitleMarginStart() {
        return this.M;
    }

    public int getTitleMarginTop() {
        return this.O;
    }

    public final TextView getTitleTextView() {
        return this.y;
    }

    public l61 getWrapper() {
        if (this.k0 == null) {
            this.k0 = new kc7(this, true);
        }
        return this.k0;
    }

    public final int j(View view, int i) {
        fc7 fc7Var = (fc7) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i2 = i > 0 ? (measuredHeight - i) / 2 : 0;
        int i3 = fc7Var.a & 112;
        if (i3 != 16 && i3 != 48 && i3 != 80) {
            i3 = this.T & 112;
        }
        if (i3 == 48) {
            return getPaddingTop() - i2;
        }
        if (i3 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) fc7Var).bottomMargin) - i2;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i4 = ((ViewGroup.MarginLayoutParams) fc7Var).topMargin;
        if (iMax < i4) {
            iMax = i4;
        } else {
            int i5 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i6 = ((ViewGroup.MarginLayoutParams) fc7Var).bottomMargin;
            if (i5 < i6) {
                iMax = Math.max(0, iMax - (i6 - i5));
            }
        }
        return paddingTop + iMax;
    }

    public final void m() {
        Iterator it = this.h0.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(((MenuItem) it.next()).getItemId());
        }
        Menu menu = getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        MenuInflater menuInflater = getMenuInflater();
        Iterator it2 = ((CopyOnWriteArrayList) this.g0.z).iterator();
        while (it2.hasNext()) {
            ((dg2) it2.next()).a.k(menu, menuInflater);
        }
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.h0 = currentMenuItems2;
    }

    public final boolean n(View view) {
        return view.getParent() == this || this.e0.contains(view);
    }

    public final boolean o() {
        v6 v6Var;
        ActionMenuView actionMenuView = this.x;
        return (actionMenuView == null || (v6Var = actionMenuView.Q) == null || !v6Var.k()) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        v();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.t0);
        v();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.c0 = false;
        }
        if (!this.c0) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.c0 = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.c0 = false;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x024b */
    /* JADX WARN: Code duplicated, block: B:102:0x024e */
    /* JADX WARN: Code duplicated, block: B:103:0x0270 */
    /* JADX WARN: Code duplicated, block: B:105:0x0273 */
    /* JADX WARN: Code duplicated, block: B:108:0x0285 */
    /* JADX WARN: Code duplicated, block: B:111:0x029d */
    /* JADX WARN: Code duplicated, block: B:114:0x02bd */
    /* JADX WARN: Code duplicated, block: B:118:0x0303 */
    /* JADX WARN: Code duplicated, block: B:119:0x0305 */
    /* JADX WARN: Code duplicated, block: B:120:0x0309 */
    /* JADX WARN: Code duplicated, block: B:123:0x0310 */
    /* JADX WARN: Code duplicated, block: B:20:0x0060 */
    /* JADX WARN: Code duplicated, block: B:22:0x0064 */
    /* JADX WARN: Code duplicated, block: B:23:0x0069 */
    /* JADX WARN: Code duplicated, block: B:26:0x0075 */
    /* JADX WARN: Code duplicated, block: B:28:0x0079 */
    /* JADX WARN: Code duplicated, block: B:29:0x007e */
    /* JADX WARN: Code duplicated, block: B:32:0x00b0 */
    /* JADX WARN: Code duplicated, block: B:34:0x00b4 */
    /* JADX WARN: Code duplicated, block: B:35:0x00b9 */
    /* JADX WARN: Code duplicated, block: B:38:0x00c5 */
    /* JADX WARN: Code duplicated, block: B:40:0x00c9 */
    /* JADX WARN: Code duplicated, block: B:41:0x00ce */
    /* JADX WARN: Code duplicated, block: B:44:0x00e0 */
    /* JADX WARN: Code duplicated, block: B:45:0x00f7 */
    /* JADX WARN: Code duplicated, block: B:47:0x00fc */
    /* JADX WARN: Code duplicated, block: B:48:0x0115 */
    /* JADX WARN: Code duplicated, block: B:51:0x011b */
    /* JADX WARN: Code duplicated, block: B:52:0x011d */
    /* JADX WARN: Code duplicated, block: B:53:0x0120 */
    /* JADX WARN: Code duplicated, block: B:55:0x0124 */
    /* JADX WARN: Code duplicated, block: B:56:0x0127 */
    /* JADX WARN: Code duplicated, block: B:59:0x0139 */
    /* JADX WARN: Code duplicated, block: B:61:0x0141 */
    /* JADX WARN: Code duplicated, block: B:68:0x015a */
    /* JADX WARN: Code duplicated, block: B:70:0x015e */
    /* JADX WARN: Code duplicated, block: B:72:0x016f */
    /* JADX WARN: Code duplicated, block: B:73:0x0171 */
    /* JADX WARN: Code duplicated, block: B:75:0x017d */
    /* JADX WARN: Code duplicated, block: B:77:0x0189 */
    /* JADX WARN: Code duplicated, block: B:78:0x0193 */
    /* JADX WARN: Code duplicated, block: B:80:0x01a0 */
    /* JADX WARN: Code duplicated, block: B:81:0x01a2 */
    /* JADX WARN: Code duplicated, block: B:82:0x01a5 */
    /* JADX WARN: Code duplicated, block: B:85:0x01b8 */
    /* JADX WARN: Code duplicated, block: B:86:0x01dc */
    /* JADX WARN: Code duplicated, block: B:88:0x01df */
    /* JADX WARN: Code duplicated, block: B:89:0x0203 */
    /* JADX WARN: Code duplicated, block: B:91:0x0206 */
    /* JADX WARN: Code duplicated, block: B:93:0x020e */
    /* JADX WARN: Code duplicated, block: B:94:0x0210 */
    /* JADX WARN: Code duplicated, block: B:96:0x0214 */
    /* JADX WARN: Code duplicated, block: B:99:0x0228 */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iP;
        int iQ;
        int iMax;
        int iMin;
        boolean zT;
        boolean zT2;
        int measuredHeight;
        bh bhVar;
        bh bhVar2;
        fc7 fc7Var;
        fc7 fc7Var2;
        int i5;
        boolean z2;
        int i6;
        int i7;
        int paddingTop;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int iMax2;
        int i14;
        int i15;
        int i16;
        int i17;
        ArrayList arrayList;
        int size;
        int iP2;
        int i18;
        int size2;
        int i19;
        int i20;
        int size3;
        int i21;
        int i22;
        int measuredWidth;
        int i23;
        int i24;
        int i25;
        int size4;
        yf yfVar;
        View view;
        ActionMenuView actionMenuView;
        xf xfVar;
        boolean z3 = getLayoutDirection() == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i26 = width - paddingRight;
        int[] iArr = this.f0;
        iArr[1] = 0;
        iArr[0] = 0;
        WeakHashMap weakHashMap = nw7.a;
        int minimumHeight = getMinimumHeight();
        int iMin2 = minimumHeight >= 0 ? Math.min(minimumHeight, i4 - i2) : 0;
        if (t(this.A)) {
            xf xfVar2 = this.A;
            if (z3) {
                iQ = q(xfVar2, i26, iMin2, iArr);
                iP = paddingLeft;
            } else {
                iP = p(xfVar2, paddingLeft, iMin2, iArr);
            }
            if (t(this.E)) {
                xfVar = this.E;
                if (z3) {
                    iQ = q(xfVar, iQ, iMin2, iArr);
                } else {
                    iP = p(xfVar, iP, iMin2, iArr);
                }
            }
            if (t(this.x)) {
                actionMenuView = this.x;
                if (z3) {
                    iP = p(actionMenuView, iP, iMin2, iArr);
                } else {
                    iQ = q(actionMenuView, iQ, iMin2, iArr);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iP);
            iArr[1] = Math.max(0, currentContentInsetRight - (i26 - iQ));
            iMax = Math.max(iP, currentContentInsetLeft);
            iMin = Math.min(iQ, i26 - currentContentInsetRight);
            if (t(this.F)) {
                view = this.F;
                if (z3) {
                    iMin = q(view, iMin, iMin2, iArr);
                } else {
                    iMax = p(view, iMax, iMin2, iArr);
                }
            }
            if (t(this.B)) {
                yfVar = this.B;
                if (z3) {
                    iMin = q(yfVar, iMin, iMin2, iArr);
                } else {
                    iMax = p(yfVar, iMax, iMin2, iArr);
                }
            }
            zT = t(this.y);
            zT2 = t(this.z);
            if (zT) {
                fc7 fc7Var3 = (fc7) this.y.getLayoutParams();
                measuredHeight = this.y.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) fc7Var3).topMargin + ((ViewGroup.MarginLayoutParams) fc7Var3).bottomMargin;
            } else {
                measuredHeight = 0;
            }
            if (zT2) {
                fc7 fc7Var4 = (fc7) this.z.getLayoutParams();
                measuredHeight = this.z.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) fc7Var4).topMargin + ((ViewGroup.MarginLayoutParams) fc7Var4).bottomMargin + measuredHeight;
            }
            if (zT || zT2) {
                if (zT) {
                    bhVar = this.y;
                } else {
                    bhVar = this.z;
                }
                if (zT2) {
                    bhVar2 = this.z;
                } else {
                    bhVar2 = this.y;
                }
                fc7Var = (fc7) bhVar.getLayoutParams();
                fc7Var2 = (fc7) bhVar2.getLayoutParams();
                i5 = measuredHeight;
                z2 = (!zT && this.y.getMeasuredWidth() > 0) || (zT2 && this.z.getMeasuredWidth() > 0);
                i6 = this.T & 112;
                i7 = iMax;
                if (i6 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) fc7Var).topMargin + this.O;
                } else if (i6 != 80) {
                    iMax2 = (((height - paddingTop2) - paddingBottom) - i5) / 2;
                    i14 = ((ViewGroup.MarginLayoutParams) fc7Var).topMargin + this.O;
                    if (iMax2 < i14) {
                        iMax2 = i14;
                    } else {
                        i15 = (((height - paddingBottom) - i5) - iMax2) - paddingTop2;
                        i16 = ((ViewGroup.MarginLayoutParams) fc7Var).bottomMargin;
                        i17 = this.P;
                        if (i15 < i16 + i17) {
                            iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) fc7Var2).bottomMargin + i17) - i15));
                        }
                    }
                    paddingTop = paddingTop2 + iMax2;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) fc7Var2).bottomMargin) - this.P) - i5;
                }
                if (z3) {
                    if (z2) {
                        i11 = this.M;
                    } else {
                        i11 = 0;
                    }
                    int i27 = i11 - iArr[1];
                    iMin -= Math.max(0, i27);
                    iArr[1] = Math.max(0, -i27);
                    if (zT) {
                        fc7 fc7Var5 = (fc7) this.y.getLayoutParams();
                        int measuredWidth2 = iMin - this.y.getMeasuredWidth();
                        int measuredHeight2 = this.y.getMeasuredHeight() + paddingTop;
                        this.y.layout(measuredWidth2, paddingTop, iMin, measuredHeight2);
                        i12 = measuredWidth2 - this.N;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) fc7Var5).bottomMargin;
                    } else {
                        i12 = iMin;
                    }
                    if (zT2) {
                        int i28 = paddingTop + ((ViewGroup.MarginLayoutParams) ((fc7) this.z.getLayoutParams())).topMargin;
                        this.z.layout(iMin - this.z.getMeasuredWidth(), i28, iMin, this.z.getMeasuredHeight() + i28);
                        i13 = iMin - this.N;
                    } else {
                        i13 = iMin;
                    }
                    if (z2) {
                        iMin = Math.min(i12, i13);
                    }
                    iMax = i7;
                } else {
                    if (z2) {
                        i8 = this.M;
                    } else {
                        i8 = 0;
                    }
                    int i29 = i8 - iArr[0];
                    iMax = Math.max(0, i29) + i7;
                    iArr[0] = Math.max(0, -i29);
                    if (zT) {
                        fc7 fc7Var6 = (fc7) this.y.getLayoutParams();
                        int measuredWidth3 = this.y.getMeasuredWidth() + iMax;
                        int measuredHeight3 = this.y.getMeasuredHeight() + paddingTop;
                        this.y.layout(iMax, paddingTop, measuredWidth3, measuredHeight3);
                        i9 = measuredWidth3 + this.N;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) fc7Var6).bottomMargin;
                    } else {
                        i9 = iMax;
                    }
                    if (zT2) {
                        int i30 = paddingTop + ((ViewGroup.MarginLayoutParams) ((fc7) this.z.getLayoutParams())).topMargin;
                        int measuredWidth4 = this.z.getMeasuredWidth() + iMax;
                        this.z.layout(iMax, i30, measuredWidth4, this.z.getMeasuredHeight() + i30);
                        i10 = measuredWidth4 + this.N;
                    } else {
                        i10 = iMax;
                    }
                    if (z2) {
                        iMax = Math.max(i9, i10);
                    }
                }
            }
            arrayList = this.d0;
            a(3, arrayList);
            size = arrayList.size();
            iP2 = iMax;
            for (i18 = 0; i18 < size; i18++) {
                iP2 = p((View) arrayList.get(i18), iP2, iMin2, iArr);
            }
            a(5, arrayList);
            size2 = arrayList.size();
            for (i19 = 0; i19 < size2; i19++) {
                iMin = q((View) arrayList.get(i19), iMin, iMin2, iArr);
            }
            a(1, arrayList);
            int i31 = iArr[0];
            i20 = iArr[1];
            size3 = arrayList.size();
            i21 = i31;
            i22 = 0;
            measuredWidth = 0;
            while (i22 < size3) {
                View view2 = (View) arrayList.get(i22);
                fc7 fc7Var7 = (fc7) view2.getLayoutParams();
                int i32 = i20;
                int i33 = ((ViewGroup.MarginLayoutParams) fc7Var7).leftMargin - i21;
                int i34 = ((ViewGroup.MarginLayoutParams) fc7Var7).rightMargin - i32;
                int iMax3 = Math.max(0, i33);
                int iMax4 = Math.max(0, i34);
                int iMax5 = Math.max(0, -i33);
                int iMax6 = Math.max(0, -i34);
                measuredWidth += view2.getMeasuredWidth() + iMax3 + iMax4;
                i22++;
                i21 = iMax5;
                i20 = iMax6;
            }
            i24 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
            i25 = measuredWidth + i24;
            if (i24 >= iP2) {
                if (i25 > iMin) {
                    iP2 = i24 - (i25 - iMin);
                } else {
                    iP2 = i24;
                }
            }
            size4 = arrayList.size();
            for (i23 = 0; i23 < size4; i23++) {
                iP2 = p((View) arrayList.get(i23), iP2, iMin2, iArr);
            }
            arrayList.clear();
        }
        iP = paddingLeft;
        iQ = i26;
        if (t(this.E)) {
            xfVar = this.E;
            if (z3) {
                iQ = q(xfVar, iQ, iMin2, iArr);
            } else {
                iP = p(xfVar, iP, iMin2, iArr);
            }
        }
        if (t(this.x)) {
            actionMenuView = this.x;
            if (z3) {
                iP = p(actionMenuView, iP, iMin2, iArr);
            } else {
                iQ = q(actionMenuView, iQ, iMin2, iArr);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iP);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i26 - iQ));
        iMax = Math.max(iP, currentContentInsetLeft2);
        iMin = Math.min(iQ, i26 - currentContentInsetRight2);
        if (t(this.F)) {
            view = this.F;
            if (z3) {
                iMin = q(view, iMin, iMin2, iArr);
            } else {
                iMax = p(view, iMax, iMin2, iArr);
            }
        }
        if (t(this.B)) {
            yfVar = this.B;
            if (z3) {
                iMin = q(yfVar, iMin, iMin2, iArr);
            } else {
                iMax = p(yfVar, iMax, iMin2, iArr);
            }
        }
        zT = t(this.y);
        zT2 = t(this.z);
        if (zT) {
            fc7 fc7Var8 = (fc7) this.y.getLayoutParams();
            measuredHeight = this.y.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) fc7Var8).topMargin + ((ViewGroup.MarginLayoutParams) fc7Var8).bottomMargin;
        } else {
            measuredHeight = 0;
        }
        if (zT2) {
            fc7 fc7Var9 = (fc7) this.z.getLayoutParams();
            measuredHeight = this.z.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) fc7Var9).topMargin + ((ViewGroup.MarginLayoutParams) fc7Var9).bottomMargin + measuredHeight;
        }
        if (zT) {
            if (zT) {
                bhVar = this.y;
            } else {
                bhVar = this.z;
            }
            if (zT2) {
                bhVar2 = this.z;
            } else {
                bhVar2 = this.y;
            }
            fc7Var = (fc7) bhVar.getLayoutParams();
            fc7Var2 = (fc7) bhVar2.getLayoutParams();
            i5 = measuredHeight;
            if (zT) {
            }
            i6 = this.T & 112;
            i7 = iMax;
            if (i6 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) fc7Var).topMargin + this.O;
            } else if (i6 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i5) / 2;
                i14 = ((ViewGroup.MarginLayoutParams) fc7Var).topMargin + this.O;
                if (iMax2 < i14) {
                    iMax2 = i14;
                } else {
                    i15 = (((height - paddingBottom) - i5) - iMax2) - paddingTop2;
                    i16 = ((ViewGroup.MarginLayoutParams) fc7Var).bottomMargin;
                    i17 = this.P;
                    if (i15 < i16 + i17) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) fc7Var2).bottomMargin + i17) - i15));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) fc7Var2).bottomMargin) - this.P) - i5;
            }
            if (z3) {
                if (z2) {
                    i11 = this.M;
                } else {
                    i11 = 0;
                }
                int i210 = i11 - iArr[1];
                iMin -= Math.max(0, i210);
                iArr[1] = Math.max(0, -i210);
                if (zT) {
                    fc7 fc7Var10 = (fc7) this.y.getLayoutParams();
                    int measuredWidth5 = iMin - this.y.getMeasuredWidth();
                    int measuredHeight4 = this.y.getMeasuredHeight() + paddingTop;
                    this.y.layout(measuredWidth5, paddingTop, iMin, measuredHeight4);
                    i12 = measuredWidth5 - this.N;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) fc7Var10).bottomMargin;
                } else {
                    i12 = iMin;
                }
                if (zT2) {
                    int i211 = paddingTop + ((ViewGroup.MarginLayoutParams) ((fc7) this.z.getLayoutParams())).topMargin;
                    this.z.layout(iMin - this.z.getMeasuredWidth(), i211, iMin, this.z.getMeasuredHeight() + i211);
                    i13 = iMin - this.N;
                } else {
                    i13 = iMin;
                }
                if (z2) {
                    iMin = Math.min(i12, i13);
                }
                iMax = i7;
            } else {
                if (z2) {
                    i8 = this.M;
                } else {
                    i8 = 0;
                }
                int i212 = i8 - iArr[0];
                iMax = Math.max(0, i212) + i7;
                iArr[0] = Math.max(0, -i212);
                if (zT) {
                    fc7 fc7Var11 = (fc7) this.y.getLayoutParams();
                    int measuredWidth6 = this.y.getMeasuredWidth() + iMax;
                    int measuredHeight5 = this.y.getMeasuredHeight() + paddingTop;
                    this.y.layout(iMax, paddingTop, measuredWidth6, measuredHeight5);
                    i9 = measuredWidth6 + this.N;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) fc7Var11).bottomMargin;
                } else {
                    i9 = iMax;
                }
                if (zT2) {
                    int i35 = paddingTop + ((ViewGroup.MarginLayoutParams) ((fc7) this.z.getLayoutParams())).topMargin;
                    int measuredWidth7 = this.z.getMeasuredWidth() + iMax;
                    this.z.layout(iMax, i35, measuredWidth7, this.z.getMeasuredHeight() + i35);
                    i10 = measuredWidth7 + this.N;
                } else {
                    i10 = iMax;
                }
                if (z2) {
                    iMax = Math.max(i9, i10);
                }
            }
        } else {
            if (zT) {
                bhVar = this.y;
            } else {
                bhVar = this.z;
            }
            if (zT2) {
                bhVar2 = this.z;
            } else {
                bhVar2 = this.y;
            }
            fc7Var = (fc7) bhVar.getLayoutParams();
            fc7Var2 = (fc7) bhVar2.getLayoutParams();
            i5 = measuredHeight;
            if (zT) {
            }
            i6 = this.T & 112;
            i7 = iMax;
            if (i6 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) fc7Var).topMargin + this.O;
            } else if (i6 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i5) / 2;
                i14 = ((ViewGroup.MarginLayoutParams) fc7Var).topMargin + this.O;
                if (iMax2 < i14) {
                    iMax2 = i14;
                } else {
                    i15 = (((height - paddingBottom) - i5) - iMax2) - paddingTop2;
                    i16 = ((ViewGroup.MarginLayoutParams) fc7Var).bottomMargin;
                    i17 = this.P;
                    if (i15 < i16 + i17) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) fc7Var2).bottomMargin + i17) - i15));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) fc7Var2).bottomMargin) - this.P) - i5;
            }
            if (z3) {
                if (z2) {
                    i11 = this.M;
                } else {
                    i11 = 0;
                }
                int i213 = i11 - iArr[1];
                iMin -= Math.max(0, i213);
                iArr[1] = Math.max(0, -i213);
                if (zT) {
                    fc7 fc7Var12 = (fc7) this.y.getLayoutParams();
                    int measuredWidth8 = iMin - this.y.getMeasuredWidth();
                    int measuredHeight6 = this.y.getMeasuredHeight() + paddingTop;
                    this.y.layout(measuredWidth8, paddingTop, iMin, measuredHeight6);
                    i12 = measuredWidth8 - this.N;
                    paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) fc7Var12).bottomMargin;
                } else {
                    i12 = iMin;
                }
                if (zT2) {
                    int i214 = paddingTop + ((ViewGroup.MarginLayoutParams) ((fc7) this.z.getLayoutParams())).topMargin;
                    this.z.layout(iMin - this.z.getMeasuredWidth(), i214, iMin, this.z.getMeasuredHeight() + i214);
                    i13 = iMin - this.N;
                } else {
                    i13 = iMin;
                }
                if (z2) {
                    iMin = Math.min(i12, i13);
                }
                iMax = i7;
            } else {
                if (z2) {
                    i8 = this.M;
                } else {
                    i8 = 0;
                }
                int i215 = i8 - iArr[0];
                iMax = Math.max(0, i215) + i7;
                iArr[0] = Math.max(0, -i215);
                if (zT) {
                    fc7 fc7Var13 = (fc7) this.y.getLayoutParams();
                    int measuredWidth9 = this.y.getMeasuredWidth() + iMax;
                    int measuredHeight7 = this.y.getMeasuredHeight() + paddingTop;
                    this.y.layout(iMax, paddingTop, measuredWidth9, measuredHeight7);
                    i9 = measuredWidth9 + this.N;
                    paddingTop = measuredHeight7 + ((ViewGroup.MarginLayoutParams) fc7Var13).bottomMargin;
                } else {
                    i9 = iMax;
                }
                if (zT2) {
                    int i36 = paddingTop + ((ViewGroup.MarginLayoutParams) ((fc7) this.z.getLayoutParams())).topMargin;
                    int measuredWidth10 = this.z.getMeasuredWidth() + iMax;
                    this.z.layout(iMax, i36, measuredWidth10, this.z.getMeasuredHeight() + i36);
                    i10 = measuredWidth10 + this.N;
                } else {
                    i10 = iMax;
                }
                if (z2) {
                    iMax = Math.max(i9, i10);
                }
            }
        }
        arrayList = this.d0;
        a(3, arrayList);
        size = arrayList.size();
        iP2 = iMax;
        while (i18 < size) {
            iP2 = p((View) arrayList.get(i18), iP2, iMin2, iArr);
        }
        a(5, arrayList);
        size2 = arrayList.size();
        while (i19 < size2) {
            iMin = q((View) arrayList.get(i19), iMin, iMin2, iArr);
        }
        a(1, arrayList);
        int i37 = iArr[0];
        i20 = iArr[1];
        size3 = arrayList.size();
        i21 = i37;
        i22 = 0;
        measuredWidth = 0;
        while (i22 < size3) {
            View view3 = (View) arrayList.get(i22);
            fc7 fc7Var14 = (fc7) view3.getLayoutParams();
            int i38 = i20;
            int i39 = ((ViewGroup.MarginLayoutParams) fc7Var14).leftMargin - i21;
            int i310 = ((ViewGroup.MarginLayoutParams) fc7Var14).rightMargin - i38;
            int iMax7 = Math.max(0, i39);
            int iMax8 = Math.max(0, i310);
            int iMax9 = Math.max(0, -i39);
            int iMax10 = Math.max(0, -i310);
            measuredWidth += view3.getMeasuredWidth() + iMax7 + iMax8;
            i22++;
            i21 = iMax9;
            i20 = iMax10;
        }
        i24 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
        i25 = measuredWidth + i24;
        if (i24 >= iP2) {
            if (i25 > iMin) {
                iP2 = i24 - (i25 - iMin);
            } else {
                iP2 = i24;
            }
        }
        size4 = arrayList.size();
        while (i23 < size4) {
            iP2 = p((View) arrayList.get(i23), iP2, iMin2, iArr);
        }
        arrayList.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        char c;
        Object[] objArr;
        int iK;
        int iMax;
        int iCombineMeasuredStates;
        int iK2;
        int iL;
        int iCombineMeasuredStates2;
        int iMax2;
        boolean z = uy7.a;
        int i3 = 0;
        if (getLayoutDirection() == 1) {
            objArr = true;
            c = 0;
        } else {
            c = 1;
            objArr = false;
        }
        if (t(this.A)) {
            s(this.A, i, 0, i2, this.L);
            iK = k(this.A) + this.A.getMeasuredWidth();
            iMax = Math.max(0, l(this.A) + this.A.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.A.getMeasuredState());
        } else {
            iK = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (t(this.E)) {
            s(this.E, i, 0, i2, this.L);
            iK = k(this.E) + this.E.getMeasuredWidth();
            iMax = Math.max(iMax, l(this.E) + this.E.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.E.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, iK);
        int iMax4 = Math.max(0, currentContentInsetStart - iK);
        Object[] objArr2 = objArr;
        int[] iArr = this.f0;
        iArr[objArr2 == true ? 1 : 0] = iMax4;
        if (t(this.x)) {
            s(this.x, i, iMax3, i2, this.L);
            iK2 = k(this.x) + this.x.getMeasuredWidth();
            iMax = Math.max(iMax, l(this.x) + this.x.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.x.getMeasuredState());
        } else {
            iK2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax5 = iMax3 + Math.max(currentContentInsetEnd, iK2);
        iArr[c] = Math.max(0, currentContentInsetEnd - iK2);
        if (t(this.F)) {
            iMax5 += r(this.F, i, iMax5, i2, 0, iArr);
            iMax = Math.max(iMax, l(this.F) + this.F.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.F.getMeasuredState());
        }
        if (t(this.B)) {
            iMax5 += r(this.B, i, iMax5, i2, 0, iArr);
            iMax = Math.max(iMax, l(this.B) + this.B.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.B.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (((fc7) childAt.getLayoutParams()).b == 0 && t(childAt)) {
                iMax5 += r(childAt, i, iMax5, i2, 0, iArr);
                int iMax6 = Math.max(iMax, l(childAt) + childAt.getMeasuredHeight());
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                iMax = iMax6;
            } else {
                iMax5 = iMax5;
            }
        }
        int i5 = iMax5;
        int i6 = this.O + this.P;
        int i7 = this.M + this.N;
        if (t(this.y)) {
            r(this.y, i, i5 + i7, i2, i6, iArr);
            int iK3 = k(this.y) + this.y.getMeasuredWidth();
            iL = l(this.y) + this.y.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.y.getMeasuredState());
            iMax2 = iK3;
        } else {
            iL = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
        }
        if (t(this.z)) {
            iMax2 = Math.max(iMax2, r(this.z, i, i5 + i7, i2, i6 + iL, iArr));
            iL += l(this.z) + this.z.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.z.getMeasuredState());
        }
        int iMax7 = Math.max(iMax, iL);
        int paddingRight = getPaddingRight() + getPaddingLeft() + i5 + iMax2;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + iMax7;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i, (-16777216) & iCombineMeasuredStates2);
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16);
        if (!this.p0) {
            i3 = iResolveSizeAndState2;
            break;
        }
        int childCount2 = getChildCount();
        for (int i8 = 0; i8 < childCount2; i8++) {
            View childAt2 = getChildAt(i8);
            if (t(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                i3 = iResolveSizeAndState2;
                break;
            }
        }
        setMeasuredDimension(iResolveSizeAndState, i3);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof hc7)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        hc7 hc7Var = (hc7) parcelable;
        super.onRestoreInstanceState(((z0) hc7Var).x);
        ActionMenuView actionMenuView = this.x;
        jb4 jb4Var = actionMenuView != null ? actionMenuView.M : null;
        int i = hc7Var.z;
        if (i != 0 && this.m0 != null && jb4Var != null && (menuItemFindItem = jb4Var.findItem(i)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (hc7Var.A) {
            d97 d97Var = this.t0;
            removeCallbacks(d97Var);
            post(d97Var);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        d();
        l76 l76Var = this.Q;
        boolean z = i == 1;
        if (z == l76Var.g) {
            return;
        }
        l76Var.g = z;
        if (!l76Var.h) {
            l76Var.a = l76Var.e;
            l76Var.b = l76Var.f;
            return;
        }
        if (z) {
            int i2 = l76Var.d;
            if (i2 == Integer.MIN_VALUE) {
                i2 = l76Var.e;
            }
            l76Var.a = i2;
            int i3 = l76Var.c;
            if (i3 == Integer.MIN_VALUE) {
                i3 = l76Var.f;
            }
            l76Var.b = i3;
            return;
        }
        int i4 = l76Var.c;
        if (i4 == Integer.MIN_VALUE) {
            i4 = l76Var.e;
        }
        l76Var.a = i4;
        int i5 = l76Var.d;
        if (i5 == Integer.MIN_VALUE) {
            i5 = l76Var.f;
        }
        l76Var.b = i5;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        mb4 mb4Var;
        hc7 hc7Var = new hc7(super.onSaveInstanceState());
        ec7 ec7Var = this.m0;
        if (ec7Var != null && (mb4Var = ec7Var.y) != null) {
            hc7Var.z = mb4Var.a;
        }
        hc7Var.A = o();
        return hc7Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.b0 = false;
        }
        if (!this.b0) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.b0 = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.b0 = false;
        return true;
    }

    public final int p(View view, int i, int i2, int[] iArr) {
        fc7 fc7Var = (fc7) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) fc7Var).leftMargin - iArr[0];
        int iMax = Math.max(0, i3) + i;
        iArr[0] = Math.max(0, -i3);
        int iJ = j(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iJ, iMax + measuredWidth, view.getMeasuredHeight() + iJ);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) fc7Var).rightMargin + iMax;
    }

    public final int q(View view, int i, int i2, int[] iArr) {
        fc7 fc7Var = (fc7) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) fc7Var).rightMargin - iArr[1];
        int iMax = i - Math.max(0, i3);
        iArr[1] = Math.max(0, -i3);
        int iJ = j(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iJ, iMax, view.getMeasuredHeight() + iJ);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) fc7Var).leftMargin);
    }

    public final int r(View view, int i, int i2, int i3, int i4, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i5 = marginLayoutParams.leftMargin - iArr[0];
        int i6 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i6) + Math.max(0, i5);
        iArr[0] = Math.max(0, -i5);
        iArr[1] = Math.max(0, -i6);
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + iMax + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    public final void s(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i4 >= 0) {
            if (mode != 0) {
                i4 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i4);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public void setBackInvokedCallbackEnabled(boolean z) {
        if (this.s0 != z) {
            this.s0 = z;
            v();
        }
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        xf xfVar = this.E;
        if (xfVar != null) {
            xfVar.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.E.setImageDrawable(drawable);
        } else {
            xf xfVar = this.E;
            if (xfVar != null) {
                xfVar.setImageDrawable(this.C);
            }
        }
    }

    public void setCollapsible(boolean z) {
        this.p0 = z;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.S) {
            this.S = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.R) {
            this.R = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(Drawable drawable) {
        yf yfVar = this.B;
        if (drawable != null) {
            if (yfVar == null) {
                this.B = new yf(getContext());
            }
            if (!n(this.B)) {
                b(this.B, true);
            }
        } else if (yfVar != null && n(yfVar)) {
            removeView(this.B);
            this.e0.remove(this.B);
        }
        yf yfVar2 = this.B;
        if (yfVar2 != null) {
            yfVar2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.B == null) {
            this.B = new yf(getContext());
        }
        yf yfVar = this.B;
        if (yfVar != null) {
            yfVar.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        xf xfVar = this.A;
        if (xfVar != null) {
            xfVar.setContentDescription(charSequence);
            yh7.I(this.A, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            if (!n(this.A)) {
                b(this.A, true);
            }
        } else {
            xf xfVar = this.A;
            if (xfVar != null && n(xfVar)) {
                removeView(this.A);
                this.e0.remove(this.A);
            }
        }
        xf xfVar2 = this.A;
        if (xfVar2 != null) {
            xfVar2.setImageDrawable(drawable);
        }
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        g();
        this.A.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(gc7 gc7Var) {
        this.i0 = gc7Var;
    }

    public void setOverflowIcon(Drawable drawable) {
        e();
        this.x.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i) {
        if (this.H != i) {
            this.H = i;
            if (i == 0) {
                this.G = getContext();
            } else {
                this.G = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        bh bhVar = this.z;
        if (!zIsEmpty) {
            if (bhVar == null) {
                Context context = getContext();
                bh bhVar2 = new bh(context, null);
                this.z = bhVar2;
                bhVar2.setSingleLine();
                this.z.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.J;
                if (i != 0) {
                    this.z.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.a0;
                if (colorStateList != null) {
                    this.z.setTextColor(colorStateList);
                }
            }
            if (!n(this.z)) {
                b(this.z, true);
            }
        } else if (bhVar != null && n(bhVar)) {
            removeView(this.z);
            this.e0.remove(this.z);
        }
        bh bhVar3 = this.z;
        if (bhVar3 != null) {
            bhVar3.setText(charSequence);
        }
        this.V = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.a0 = colorStateList;
        bh bhVar = this.z;
        if (bhVar != null) {
            bhVar.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        bh bhVar = this.y;
        if (!zIsEmpty) {
            if (bhVar == null) {
                Context context = getContext();
                bh bhVar2 = new bh(context, null);
                this.y = bhVar2;
                bhVar2.setSingleLine();
                this.y.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.I;
                if (i != 0) {
                    this.y.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.W;
                if (colorStateList != null) {
                    this.y.setTextColor(colorStateList);
                }
            }
            if (!n(this.y)) {
                b(this.y, true);
            }
        } else if (bhVar != null && n(bhVar)) {
            removeView(this.y);
            this.e0.remove(this.y);
        }
        bh bhVar3 = this.y;
        if (bhVar3 != null) {
            bhVar3.setText(charSequence);
        }
        this.U = charSequence;
    }

    public void setTitleMarginBottom(int i) {
        this.P = i;
        requestLayout();
    }

    public void setTitleMarginEnd(int i) {
        this.N = i;
        requestLayout();
    }

    public void setTitleMarginStart(int i) {
        this.M = i;
        requestLayout();
    }

    public void setTitleMarginTop(int i) {
        this.O = i;
        requestLayout();
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.W = colorStateList;
        bh bhVar = this.y;
        if (bhVar != null) {
            bhVar.setTextColor(colorStateList);
        }
    }

    public final boolean t(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public final boolean u() {
        v6 v6Var;
        ActionMenuView actionMenuView = this.x;
        return (actionMenuView == null || (v6Var = actionMenuView.Q) == null || !v6Var.n()) ? false : true;
    }

    public final void v() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherA = dc7.a(this);
            ec7 ec7Var = this.m0;
            boolean z = (ec7Var == null || ec7Var.y == null || onBackInvokedDispatcherA == null || !isAttachedToWindow() || !this.s0) ? false : true;
            if (z && this.r0 == null) {
                if (this.q0 == null) {
                    this.q0 = dc7.b(new cc7(this, 0));
                }
                dc7.c(onBackInvokedDispatcherA, this.q0);
                this.r0 = onBackInvokedDispatcherA;
                return;
            }
            if (z || (onBackInvokedDispatcher = this.r0) == null) {
                return;
            }
            dc7.d(onBackInvokedDispatcher, this.q0);
            this.r0 = null;
        }
    }

    public void setSubtitleTextColor(int i) {
        setSubtitleTextColor(ColorStateList.valueOf(i));
    }

    public void setTitleTextColor(int i) {
        setTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setCollapseContentDescription(int i) {
        setCollapseContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setCollapseIcon(int i) {
        setCollapseIcon(l70.o(getContext(), i));
    }

    public void setNavigationContentDescription(int i) {
        setNavigationContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setLogoDescription(int i) {
        setLogoDescription(getContext().getText(i));
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return i(layoutParams);
    }

    public void setNavigationIcon(int i) {
        setNavigationIcon(l70.o(getContext(), i));
    }

    public void setLogo(int i) {
        setLogo(l70.o(getContext(), i));
    }

    public void setSubtitle(int i) {
        setSubtitle(getContext().getText(i));
    }

    public void setTitle(int i) {
        setTitle(getContext().getText(i));
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.toolbarStyle);
    }

    public Toolbar(Context context) {
        this(context, null);
    }
}
