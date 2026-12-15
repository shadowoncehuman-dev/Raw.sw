package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.testranker.android.R;
import defpackage.a66;
import defpackage.dm4;
import defpackage.e48;
import defpackage.em4;
import defpackage.yb4;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements dm4, em4 {
    public static final int[] c0 = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};
    public static final h48 d0;
    public static final Rect e0;
    public ActionBarContainer A;
    public l61 B;
    public Drawable C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public int H;
    public int I;
    public final Rect J;
    public final Rect K;
    public final Rect L;
    public final Rect M;
    public h48 N;
    public h48 O;
    public h48 P;
    public h48 Q;
    public l6 R;
    public OverScroller S;
    public ViewPropertyAnimator T;
    public final j6 U;
    public final k6 V;
    public final k6 W;
    public final jl a0;
    public final n6 b0;
    public int x;
    public int y;
    public ContentFrameLayout z;

    static {
        v38 o38Var;
        int i = Build.VERSION.SDK_INT;
        if (i >= 36) {
            o38Var = new u38();
        } else if (i >= 35) {
            o38Var = new t38();
        } else if (i >= 34) {
            o38Var = new s38();
        } else if (i >= 31) {
            o38Var = new r38();
        } else if (i >= 30) {
            o38Var = new q38();
        } else {
            o38Var = i >= 29 ? new o38() : new n38();
        }
        o38Var.h(n53.c(0, 1, 0, 1));
        d0 = o38Var.b();
        e0 = new Rect();
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.y = 0;
        this.J = new Rect();
        this.K = new Rect();
        this.L = new Rect();
        this.M = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        h48 h48Var = h48.b;
        this.N = h48Var;
        this.O = h48Var;
        this.P = h48Var;
        this.Q = h48Var;
        this.U = new j6(0, this);
        this.V = new k6(this, 0);
        this.W = new k6(this, 1);
        c(context);
        this.a0 = new jl();
        n6 n6Var = new n6(context);
        n6Var.setWillNotDraw(true);
        this.b0 = n6Var;
        addView(n6Var);
    }

    public static boolean a(View view, Rect rect, boolean z) {
        boolean z2;
        m6 m6Var = (m6) view.getLayoutParams();
        int i = ((ViewGroup.MarginLayoutParams) m6Var).leftMargin;
        int i2 = rect.left;
        if (i != i2) {
            ((ViewGroup.MarginLayoutParams) m6Var).leftMargin = i2;
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = ((ViewGroup.MarginLayoutParams) m6Var).topMargin;
        int i4 = rect.top;
        if (i3 != i4) {
            ((ViewGroup.MarginLayoutParams) m6Var).topMargin = i4;
            z2 = true;
        }
        int i5 = ((ViewGroup.MarginLayoutParams) m6Var).rightMargin;
        int i6 = rect.right;
        if (i5 != i6) {
            ((ViewGroup.MarginLayoutParams) m6Var).rightMargin = i6;
            z2 = true;
        }
        if (z) {
            int i7 = ((ViewGroup.MarginLayoutParams) m6Var).bottomMargin;
            int i8 = rect.bottom;
            if (i7 != i8) {
                ((ViewGroup.MarginLayoutParams) m6Var).bottomMargin = i8;
                return true;
            }
        }
        return z2;
    }

    public final void b() {
        removeCallbacks(this.V);
        removeCallbacks(this.W);
        ViewPropertyAnimator viewPropertyAnimator = this.T;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final void c(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(c0);
        this.x = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.C = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.S = new OverScroller(context);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof m6;
    }

    @Override // defpackage.em4
    public final void d(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        e(view, i, i2, i3, i4, i5);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int translationY;
        super.draw(canvas);
        if (this.C != null) {
            if (this.A.getVisibility() == 0) {
                translationY = (int) (this.A.getTranslationY() + this.A.getBottom() + 0.5f);
            } else {
                translationY = 0;
            }
            this.C.setBounds(0, translationY, getWidth(), this.C.getIntrinsicHeight() + translationY);
            this.C.draw(canvas);
        }
    }

    @Override // defpackage.dm4
    public final void e(View view, int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            onNestedScroll(view, i, i2, i3, i4);
        }
    }

    @Override // defpackage.dm4
    public final boolean f(View view, View view2, int i, int i2) {
        return i2 == 0 && onStartNestedScroll(view, view2, i);
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // defpackage.dm4
    public final void g(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new m6(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new m6(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.A;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        jl jlVar = this.a0;
        return jlVar.b | jlVar.a;
    }

    public CharSequence getTitle() {
        k();
        return ((kc7) this.B).a.getTitle();
    }

    @Override // defpackage.dm4
    public final void h(View view, int i) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    public final void j(int i) {
        k();
        if (i == 2) {
            ((kc7) this.B).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else if (i == 5) {
            ((kc7) this.B).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else {
            if (i != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    public final void k() {
        l61 wrapper;
        if (this.z == null) {
            this.z = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.A = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback callbackFindViewById = findViewById(R.id.action_bar);
            if (callbackFindViewById instanceof l61) {
                wrapper = (l61) callbackFindViewById;
            } else {
                if (!(callbackFindViewById instanceof Toolbar)) {
                    a66.m("Can't make a decor toolbar out of ".concat(callbackFindViewById.getClass().getSimpleName()));
                    return;
                }
                wrapper = ((Toolbar) callbackFindViewById).getWrapper();
            }
            this.B = wrapper;
        }
    }

    public final void l(Menu menu, yb4 yb4Var) {
        k();
        kc7 kc7Var = (kc7) this.B;
        Toolbar toolbar = kc7Var.a;
        if (kc7Var.m == null) {
            v6 v6Var = new v6(toolbar.getContext());
            kc7Var.m = v6Var;
            v6Var.F = R.id.action_menu_presenter;
        }
        v6 v6Var2 = kc7Var.m;
        v6Var2.B = yb4Var;
        jb4 jb4Var = (jb4) menu;
        if (jb4Var == null && toolbar.x == null) {
            return;
        }
        toolbar.f();
        jb4 jb4Var2 = toolbar.x.M;
        if (jb4Var2 == jb4Var) {
            return;
        }
        if (jb4Var2 != null) {
            jb4Var2.r(toolbar.l0);
            jb4Var2.r(toolbar.m0);
        }
        if (toolbar.m0 == null) {
            toolbar.m0 = new ec7(toolbar);
        }
        v6Var2.O = true;
        Context context = toolbar.G;
        if (jb4Var != null) {
            jb4Var.b(v6Var2, context);
            jb4Var.b(toolbar.m0, toolbar.G);
        } else {
            v6Var2.l(context, null);
            toolbar.m0.l(toolbar.G, null);
            v6Var2.c(true);
            toolbar.m0.c(true);
        }
        toolbar.x.setPopupTheme(toolbar.H);
        toolbar.x.setPresenter(v6Var2);
        toolbar.l0 = v6Var2;
        toolbar.v();
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        k();
        h48 h48VarG = h48.g(this, windowInsets);
        boolean zA = a(this.A, new Rect(h48VarG.b(), h48VarG.d(), h48VarG.c(), h48VarG.a()), false);
        WeakHashMap weakHashMap = nw7.a;
        Rect rect = this.J;
        fw7.b(this, h48VarG, rect);
        int i = rect.left;
        int i2 = rect.top;
        int i3 = rect.right;
        int i4 = rect.bottom;
        e48 e48Var = h48VarG.a;
        h48 h48VarQ = e48Var.q(i, i2, i3, i4);
        this.N = h48VarQ;
        boolean z = true;
        if (!this.O.equals(h48VarQ)) {
            this.O = this.N;
            zA = true;
        }
        Rect rect2 = this.K;
        if (rect2.equals(rect)) {
            z = zA;
        } else {
            rect2.set(rect);
        }
        if (z) {
            requestLayout();
        }
        return e48Var.a().a.c().a.b().f();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        c(getContext());
        WeakHashMap weakHashMap = nw7.a;
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                m6 m6Var = (m6) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i6 = ((ViewGroup.MarginLayoutParams) m6Var).leftMargin + paddingLeft;
                int i7 = ((ViewGroup.MarginLayoutParams) m6Var).topMargin + paddingTop;
                childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00ab */
    /* JADX WARN: Code duplicated, block: B:24:0x00d0 */
    /* JADX WARN: Code duplicated, block: B:25:0x00d6 */
    /* JADX WARN: Code duplicated, block: B:27:0x00da */
    /* JADX WARN: Code duplicated, block: B:28:0x00e0 */
    /* JADX WARN: Code duplicated, block: B:30:0x00e4 */
    /* JADX WARN: Code duplicated, block: B:31:0x00ea */
    /* JADX WARN: Code duplicated, block: B:33:0x00ee */
    /* JADX WARN: Code duplicated, block: B:34:0x00f4 */
    /* JADX WARN: Code duplicated, block: B:36:0x00f8 */
    /* JADX WARN: Code duplicated, block: B:37:0x00fe */
    /* JADX WARN: Code duplicated, block: B:39:0x0102 */
    /* JADX WARN: Code duplicated, block: B:40:0x0108 */
    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int measuredHeight;
        h48 h48Var;
        int i3;
        v38 n38Var;
        k();
        measureChildWithMargins(this.A, i, 0, i2, 0);
        m6 m6Var = (m6) this.A.getLayoutParams();
        int iMax = Math.max(0, this.A.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) m6Var).leftMargin + ((ViewGroup.MarginLayoutParams) m6Var).rightMargin);
        int iMax2 = Math.max(0, this.A.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) m6Var).topMargin + ((ViewGroup.MarginLayoutParams) m6Var).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.A.getMeasuredState());
        WeakHashMap weakHashMap = nw7.a;
        boolean z = (getWindowSystemUiVisibility() & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0;
        if (z) {
            measuredHeight = this.x;
            if (this.E && this.A.getTabContainer() != null) {
                measuredHeight += this.x;
            }
        } else {
            measuredHeight = this.A.getVisibility() != 8 ? this.A.getMeasuredHeight() : 0;
        }
        Rect rect = this.J;
        Rect rect2 = this.L;
        rect2.set(rect);
        this.P = this.N;
        if (this.D || z) {
            n53 n53VarC = n53.c(this.P.b(), this.P.d() + measuredHeight, this.P.c(), this.P.a());
            h48Var = this.P;
            i3 = Build.VERSION.SDK_INT;
            if (i3 >= 36) {
                n38Var = new u38(h48Var);
            } else if (i3 >= 35) {
                n38Var = new t38(h48Var);
            } else if (i3 >= 34) {
                n38Var = new s38(h48Var);
            } else if (i3 >= 31) {
                n38Var = new r38(h48Var);
            } else if (i3 >= 30) {
                n38Var = new q38(h48Var);
            } else if (i3 >= 29) {
                n38Var = new o38(h48Var);
            } else {
                n38Var = new n38(h48Var);
            }
            n38Var.h(n53VarC);
            this.P = n38Var.b();
        } else {
            n6 n6Var = this.b0;
            h48 h48Var2 = d0;
            Rect rect3 = this.M;
            fw7.b(n6Var, h48Var2, rect3);
            if (rect3.equals(e0)) {
                n53 n53VarC2 = n53.c(this.P.b(), this.P.d() + measuredHeight, this.P.c(), this.P.a());
                h48Var = this.P;
                i3 = Build.VERSION.SDK_INT;
                if (i3 >= 36) {
                    n38Var = new u38(h48Var);
                } else if (i3 >= 35) {
                    n38Var = new t38(h48Var);
                } else if (i3 >= 34) {
                    n38Var = new s38(h48Var);
                } else if (i3 >= 31) {
                    n38Var = new r38(h48Var);
                } else if (i3 >= 30) {
                    n38Var = new q38(h48Var);
                } else if (i3 >= 29) {
                    n38Var = new o38(h48Var);
                } else {
                    n38Var = new n38(h48Var);
                }
                n38Var.h(n53VarC2);
                this.P = n38Var.b();
            } else {
                rect2.top += measuredHeight;
                rect2.bottom = rect2.bottom;
                this.P = this.P.a.q(0, measuredHeight, 0, 0);
            }
        }
        a(this.z, rect2, true);
        if (!this.Q.equals(this.P)) {
            h48 h48Var3 = this.P;
            this.Q = h48Var3;
            nw7.c(this.z, h48Var3);
        }
        measureChildWithMargins(this.z, i, 0, i2, 0);
        m6 m6Var2 = (m6) this.z.getLayoutParams();
        int iMax3 = Math.max(iMax, this.z.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) m6Var2).leftMargin + ((ViewGroup.MarginLayoutParams) m6Var2).rightMargin);
        int iMax4 = Math.max(iMax2, this.z.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) m6Var2).topMargin + ((ViewGroup.MarginLayoutParams) m6Var2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.z.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax3, getSuggestedMinimumWidth()), i, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax4, getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.F || !z) {
            return false;
        }
        this.S.fling(0, 0, 0, (int) f2, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.S.getFinalY() > this.A.getHeight()) {
            b();
            this.W.run();
        } else {
            b();
            this.V.run();
        }
        this.G = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5 = this.H + i2;
        this.H = i5;
        setActionBarHideOffset(i5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        d38 d38Var;
        x52 x52Var;
        this.a0.a = i;
        this.H = getActionBarHideOffset();
        b();
        l6 l6Var = this.R;
        if (l6Var == null || (x52Var = (d38Var = (d38) l6Var).w) == null) {
            return;
        }
        x52Var.a();
        d38Var.w = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) == 0 || this.A.getVisibility() != 0) {
            return false;
        }
        return this.F;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.F || this.G) {
            return;
        }
        if (this.H <= this.A.getHeight()) {
            b();
            postDelayed(this.V, 600L);
        } else {
            b();
            postDelayed(this.W, 600L);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i) {
        super.onWindowSystemUiVisibilityChanged(i);
        k();
        int i2 = this.I ^ i;
        this.I = i;
        boolean z = (i & 4) == 0;
        boolean z2 = (i & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0;
        l6 l6Var = this.R;
        if (l6Var != null) {
            d38 d38Var = (d38) l6Var;
            d38Var.s = !z2;
            if (z || !z2) {
                if (d38Var.t) {
                    d38Var.t = false;
                    d38Var.m1(true);
                }
            } else if (!d38Var.t) {
                d38Var.t = true;
                d38Var.m1(true);
            }
        }
        if ((i2 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) == 0 || this.R == null) {
            return;
        }
        WeakHashMap weakHashMap = nw7.a;
        requestApplyInsets();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.y = i;
        l6 l6Var = this.R;
        if (l6Var != null) {
            ((d38) l6Var).r = i;
        }
    }

    public void setActionBarHideOffset(int i) {
        b();
        this.A.setTranslationY(-Math.max(0, Math.min(i, this.A.getHeight())));
    }

    public void setActionBarVisibilityCallback(l6 l6Var) {
        this.R = l6Var;
        if (getWindowToken() != null) {
            ((d38) this.R).r = this.y;
            int i = this.I;
            if (i != 0) {
                onWindowSystemUiVisibilityChanged(i);
                WeakHashMap weakHashMap = nw7.a;
                requestApplyInsets();
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z) {
        this.E = z;
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if (z != this.F) {
            this.F = z;
            if (z) {
                return;
            }
            b();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i) {
        k();
        kc7 kc7Var = (kc7) this.B;
        kc7Var.d = i != 0 ? l70.o(kc7Var.a.getContext(), i) : null;
        kc7Var.c();
    }

    public void setLogo(int i) {
        k();
        kc7 kc7Var = (kc7) this.B;
        kc7Var.e = i != 0 ? l70.o(kc7Var.a.getContext(), i) : null;
        kc7Var.c();
    }

    public void setOverlayMode(boolean z) {
        this.D = z;
    }

    public void setWindowCallback(Window.Callback callback) {
        k();
        ((kc7) this.B).k = callback;
    }

    public void setWindowTitle(CharSequence charSequence) {
        k();
        kc7 kc7Var = (kc7) this.B;
        if (kc7Var.g) {
            return;
        }
        Toolbar toolbar = kc7Var.a;
        kc7Var.h = charSequence;
        if ((kc7Var.b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (kc7Var.g) {
                nw7.q(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new m6(layoutParams);
    }

    public void setShowingForActionMode(boolean z) {
    }

    public void setUiOptions(int i) {
    }

    public void setIcon(Drawable drawable) {
        k();
        kc7 kc7Var = (kc7) this.B;
        kc7Var.d = drawable;
        kc7Var.c();
    }

    public ActionBarOverlayLayout(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }

    @Override // defpackage.dm4
    public final void i(View view, int i, int i2, int[] iArr, int i3) {
    }
}
