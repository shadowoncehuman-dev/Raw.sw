package defpackage;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.appcompat.widget.Toolbar;
import com.testranker.android.R;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class cl0 extends FrameLayout {
    public View A;
    public View B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public final Rect H;
    public final yk0 I;
    public final yk0 J;
    public final sp1 K;
    public boolean L;
    public boolean M;
    public final int N;
    public Drawable O;
    public Drawable P;
    public int Q;
    public boolean R;
    public ValueAnimator S;
    public long T;
    public final TimeInterpolator U;
    public final TimeInterpolator V;
    public int W;
    public al0 a0;
    public int b0;
    public int c0;
    public int d0;
    public h48 e0;
    public int f0;
    public boolean g0;
    public int h0;
    public int i0;
    public boolean j0;
    public int k0;
    public boolean x;
    public final int y;
    public ViewGroup z;

    public cl0(Context context, int i) {
        ColorStateList colorStateListJ;
        ColorStateList colorStateListJ2;
        super(a51.x(context, null, i, R.style.Widget_Design_CollapsingToolbar), null, i);
        this.x = true;
        this.H = new Rect();
        this.W = -1;
        this.f0 = 0;
        this.h0 = 0;
        this.i0 = 0;
        this.k0 = 0;
        Context context2 = getContext();
        this.c0 = getResources().getConfiguration().orientation;
        yk0 yk0Var = new yk0(this);
        this.I = yk0Var;
        DecelerateInterpolator decelerateInterpolator = ic.e;
        yk0Var.X = decelerateInterpolator;
        yk0Var.l(false);
        yk0Var.K = false;
        this.K = new sp1(context2);
        oc8.e(context2, null, i, R.style.Widget_Design_CollapsingToolbar);
        int[] iArr = vh5.j;
        oc8.g(context2, null, iArr, i, R.style.Widget_Design_CollapsingToolbar, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(null, iArr, i, R.style.Widget_Design_CollapsingToolbar);
        int i2 = typedArrayObtainStyledAttributes.getInt(9, 8388691);
        int i3 = typedArrayObtainStyledAttributes.getInt(2, 8388627);
        this.N = typedArrayObtainStyledAttributes.getInt(3, 1);
        yk0Var.x(i2);
        yk0Var.s(i3);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, 0);
        this.F = dimensionPixelSize;
        this.E = dimensionPixelSize;
        this.D = dimensionPixelSize;
        this.C = dimensionPixelSize;
        if (typedArrayObtainStyledAttributes.hasValue(13)) {
            this.C = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(12)) {
            this.E = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(14)) {
            this.D = typedArrayObtainStyledAttributes.getDimensionPixelSize(14, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(11)) {
            this.F = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(15)) {
            this.G = typedArrayObtainStyledAttributes.getDimensionPixelSize(15, 0);
        }
        this.L = typedArrayObtainStyledAttributes.getBoolean(28, true);
        setTitle(typedArrayObtainStyledAttributes.getText(26));
        yk0Var.w(R.style.TextAppearance_Design_CollapsingToolbar_Expanded);
        yk0Var.q(R.style.TextAppearance_AppCompat_Widget_ActionBar_Title);
        if (typedArrayObtainStyledAttributes.hasValue(16)) {
            yk0Var.w(typedArrayObtainStyledAttributes.getResourceId(16, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(4)) {
            yk0Var.q(typedArrayObtainStyledAttributes.getResourceId(4, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(31)) {
            int i4 = typedArrayObtainStyledAttributes.getInt(31, -1);
            setTitleEllipsize(i4 != 0 ? i4 != 1 ? i4 != 3 ? TextUtils.TruncateAt.END : TextUtils.TruncateAt.MARQUEE : TextUtils.TruncateAt.MIDDLE : TextUtils.TruncateAt.START);
        }
        if (typedArrayObtainStyledAttributes.hasValue(17) && yk0Var.o != (colorStateListJ2 = vj8.j(context2, typedArrayObtainStyledAttributes, 17))) {
            yk0Var.o = colorStateListJ2;
            yk0Var.l(false);
        }
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            yk0Var.r(vj8.j(context2, typedArrayObtainStyledAttributes, 5));
        }
        this.W = typedArrayObtainStyledAttributes.getDimensionPixelSize(22, -1);
        if (typedArrayObtainStyledAttributes.hasValue(29)) {
            yk0Var.v(typedArrayObtainStyledAttributes.getInt(29, 1));
        } else if (typedArrayObtainStyledAttributes.hasValue(20)) {
            yk0Var.v(typedArrayObtainStyledAttributes.getInt(20, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(30)) {
            yk0Var.W = AnimationUtils.loadInterpolator(context2, typedArrayObtainStyledAttributes.getResourceId(30, 0));
            yk0Var.l(false);
        }
        yk0 yk0Var2 = new yk0(this);
        this.J = yk0Var2;
        yk0Var2.X = decelerateInterpolator;
        yk0Var2.l(false);
        yk0Var2.K = false;
        if (typedArrayObtainStyledAttributes.hasValue(24)) {
            setSubtitle(typedArrayObtainStyledAttributes.getText(24));
        }
        yk0Var2.x(i2);
        yk0Var2.s(i3);
        yk0Var2.w(R.style.TextAppearance_AppCompat_Headline);
        yk0Var2.q(R.style.TextAppearance_AppCompat_Widget_ActionBar_Subtitle);
        if (typedArrayObtainStyledAttributes.hasValue(7)) {
            yk0Var2.w(typedArrayObtainStyledAttributes.getResourceId(7, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            yk0Var2.q(typedArrayObtainStyledAttributes.getResourceId(0, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(8) && yk0Var2.o != (colorStateListJ = vj8.j(context2, typedArrayObtainStyledAttributes, 8))) {
            yk0Var2.o = colorStateListJ;
            yk0Var2.l(false);
        }
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            yk0Var2.r(vj8.j(context2, typedArrayObtainStyledAttributes, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(25)) {
            yk0Var2.v(typedArrayObtainStyledAttributes.getInt(25, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(30)) {
            yk0Var2.W = AnimationUtils.loadInterpolator(context2, typedArrayObtainStyledAttributes.getResourceId(30, 0));
            yk0Var2.l(false);
        }
        this.T = typedArrayObtainStyledAttributes.getInt(21, 600);
        this.U = hm5.d0(context2, R.attr.motionEasingStandardInterpolator, ic.c);
        this.V = hm5.d0(context2, R.attr.motionEasingStandardInterpolator, ic.d);
        setContentScrim(typedArrayObtainStyledAttributes.getDrawable(6));
        setStatusBarScrim(typedArrayObtainStyledAttributes.getDrawable(23));
        setTitleCollapseMode(typedArrayObtainStyledAttributes.getInt(27, 0));
        this.y = typedArrayObtainStyledAttributes.getResourceId(32, -1);
        this.g0 = typedArrayObtainStyledAttributes.getBoolean(19, false);
        this.j0 = typedArrayObtainStyledAttributes.getBoolean(18, false);
        typedArrayObtainStyledAttributes.recycle();
        setWillNotDraw(false);
        ie ieVar = new ie(4, this);
        WeakHashMap weakHashMap = nw7.a;
        fw7.c(this, ieVar);
    }

    public static by7 b(View view) {
        by7 by7Var = (by7) view.getTag(R.id.view_offset_helper);
        if (by7Var != null) {
            return by7Var;
        }
        by7 by7Var2 = new by7(view);
        view.setTag(R.id.view_offset_helper, by7Var2);
        return by7Var2;
    }

    private int getDefaultContentScrimColorForTitleCollapseFadeMode() {
        Context context = getContext();
        TypedValue typedValueZ = oc8.z(context, R.attr.colorSurfaceContainer);
        ColorStateList colorStateListValueOf = null;
        if (typedValueZ != null) {
            int i = typedValueZ.resourceId;
            if (i != 0) {
                colorStateListValueOf = lq7.y(context, i);
            } else {
                int i2 = typedValueZ.data;
                if (i2 != 0) {
                    colorStateListValueOf = ColorStateList.valueOf(i2);
                }
            }
        }
        if (colorStateListValueOf != null) {
            return colorStateListValueOf.getDefaultColor();
        }
        float dimension = getResources().getDimension(R.dimen.design_appbar_elevation);
        sp1 sp1Var = this.K;
        return sp1Var.a(dimension, sp1Var.d);
    }

    public final void a() {
        if (this.x) {
            ViewGroup viewGroup = null;
            this.z = null;
            this.A = null;
            int i = this.y;
            if (i != -1) {
                ViewGroup viewGroup2 = (ViewGroup) findViewById(i);
                this.z = viewGroup2;
                if (viewGroup2 != null) {
                    ViewParent parent = viewGroup2.getParent();
                    View view = viewGroup2;
                    while (parent != this && parent != null) {
                        if (parent instanceof View) {
                            view = (View) parent;
                        }
                        parent = parent.getParent();
                        view = view;
                    }
                    this.A = view;
                }
            }
            if (this.z == null) {
                int childCount = getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = getChildAt(i2);
                    if ((childAt instanceof Toolbar) || (childAt instanceof android.widget.Toolbar)) {
                        viewGroup = (ViewGroup) childAt;
                        break;
                    }
                }
                this.z = viewGroup;
            }
            c();
            this.x = false;
        }
    }

    public final void c() {
        View view;
        if (!this.L && (view = this.B) != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.B);
            }
        }
        if (!this.L || this.z == null) {
            return;
        }
        if (this.B == null) {
            this.B = new View(getContext());
        }
        if (this.B.getParent() == null) {
            this.z.addView(this.B, -1, -1);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof zk0;
    }

    public final void d() {
        if (this.O == null && this.P == null) {
            return;
        }
        setScrimsShown(getHeight() + this.b0 < getScrimVisibleHeightTrigger());
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Drawable drawable;
        super.draw(canvas);
        a();
        if (this.z == null && (drawable = this.O) != null && this.Q > 0) {
            drawable.mutate().setAlpha(this.Q);
            this.O.draw(canvas);
        }
        if (this.L && this.M) {
            ViewGroup viewGroup = this.z;
            yk0 yk0Var = this.J;
            yk0 yk0Var2 = this.I;
            if (viewGroup == null || this.O == null || this.Q <= 0 || this.d0 != 1 || yk0Var2.b >= yk0Var2.e) {
                yk0Var2.f(canvas);
                yk0Var.f(canvas);
            } else {
                int iSave = canvas.save();
                canvas.clipRect(this.O.getBounds(), Region.Op.DIFFERENCE);
                yk0Var2.f(canvas);
                yk0Var.f(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        if (this.P == null || this.Q <= 0) {
            return;
        }
        h48 h48Var = this.e0;
        int iD = h48Var != null ? h48Var.d() : 0;
        if (iD > 0) {
            this.P.setBounds(0, -this.b0, getWidth(), iD - this.b0);
            this.P.mutate().setAlpha(this.Q);
            this.P.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        View view2;
        Drawable drawable = this.O;
        if (drawable == null || this.Q <= 0 || ((view2 = this.A) == null || view2 == this ? view != this.z : view != view2)) {
            z = false;
        } else {
            int width = getWidth();
            int height = getHeight();
            if (this.d0 == 1 && view != null && this.L) {
                height = view.getBottom();
            }
            drawable.setBounds(0, 0, width, height);
            this.O.mutate().setAlpha(this.Q);
            this.O.draw(canvas);
            z = true;
        }
        return super.drawChild(canvas, view, j) || z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        ColorStateList colorStateList;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.P;
        boolean z = false;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.O;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        yk0 yk0Var = this.I;
        if (yk0Var != null) {
            yk0Var.S = drawableState;
            ColorStateList colorStateList2 = yk0Var.p;
            if ((colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = yk0Var.o) != null && colorStateList.isStateful())) {
                yk0Var.l(false);
                z = true;
            }
            state |= z;
        }
        if (state) {
            invalidate();
        }
    }

    public final void e(boolean z, int i, int i2, int i3, int i4) {
        View view;
        int titleMarginBottom;
        int titleMarginEnd;
        int titleMarginTop;
        if (!this.L || (view = this.B) == null) {
            return;
        }
        int titleMarginStart = 0;
        boolean z2 = view.isAttachedToWindow() && this.B.getVisibility() == 0;
        this.M = z2;
        if (z2 || z) {
            boolean z3 = getLayoutDirection() == 1;
            View view2 = this.A;
            if (view2 == null) {
                view2 = this.z;
            }
            int height = ((getHeight() - b(view2).b) - view2.getHeight()) - ((FrameLayout.LayoutParams) ((zk0) view2.getLayoutParams())).bottomMargin;
            View view3 = this.B;
            Rect rect = this.H;
            ie1.a(this, view3, rect);
            ViewGroup viewGroup = this.z;
            if (viewGroup instanceof Toolbar) {
                Toolbar toolbar = (Toolbar) viewGroup;
                titleMarginStart = toolbar.getTitleMarginStart();
                titleMarginEnd = toolbar.getTitleMarginEnd();
                titleMarginTop = toolbar.getTitleMarginTop();
                titleMarginBottom = toolbar.getTitleMarginBottom();
            } else if (viewGroup instanceof android.widget.Toolbar) {
                android.widget.Toolbar toolbar2 = (android.widget.Toolbar) viewGroup;
                titleMarginStart = toolbar2.getTitleMarginStart();
                titleMarginEnd = toolbar2.getTitleMarginEnd();
                titleMarginTop = toolbar2.getTitleMarginTop();
                titleMarginBottom = toolbar2.getTitleMarginBottom();
            } else {
                titleMarginBottom = 0;
                titleMarginEnd = 0;
                titleMarginTop = 0;
            }
            int i5 = rect.left + (z3 ? titleMarginEnd : titleMarginStart);
            int i6 = rect.right - (z3 ? titleMarginStart : titleMarginEnd);
            int i7 = rect.top + height + titleMarginTop;
            int i8 = (rect.bottom + height) - titleMarginBottom;
            yk0 yk0Var = this.J;
            TextPaint textPaint = yk0Var.V;
            textPaint.setTextSize(yk0Var.n);
            textPaint.setTypeface(yk0Var.x);
            textPaint.setLetterSpacing(yk0Var.g0);
            int iDescent = (int) (i8 - (textPaint.descent() + (-textPaint.ascent())));
            yk0 yk0Var2 = this.I;
            TextPaint textPaint2 = yk0Var2.V;
            textPaint2.setTextSize(yk0Var2.n);
            textPaint2.setTypeface(yk0Var2.x);
            textPaint2.setLetterSpacing(yk0Var2.g0);
            int iDescent2 = (int) (textPaint2.descent() + (-textPaint2.ascent()) + i7);
            if (TextUtils.isEmpty(yk0Var.H)) {
                yk0Var2.o(i5, i7, i6, i8);
            } else {
                yk0Var2.o(i5, i7, i6, iDescent);
                yk0Var.o(i5, iDescent2, i6, i8);
            }
            if (this.N == 0) {
                ie1.a(this, this, rect);
                int i9 = rect.left + (z3 ? titleMarginEnd : titleMarginStart);
                int i10 = rect.right;
                if (!z3) {
                    titleMarginStart = titleMarginEnd;
                }
                int i11 = i10 - titleMarginStart;
                if (TextUtils.isEmpty(yk0Var.H)) {
                    yk0Var2.p(i9, i7, i11, i8);
                } else {
                    yk0Var2.p(i9, i7, i11, iDescent);
                    yk0Var.p(i9, iDescent2, i11, i8);
                }
            }
            int i12 = z3 ? this.E : this.C;
            int i13 = rect.top + this.D;
            int i14 = (i3 - i) - (z3 ? this.C : this.E);
            int i15 = (i4 - i2) - this.F;
            boolean zIsEmpty = TextUtils.isEmpty(yk0Var.H);
            yk0 yk0Var3 = this.I;
            if (zIsEmpty) {
                yk0Var3.u(true, i12, i13, i14, i15);
                yk0Var2.l(z);
            } else {
                yk0Var3.u(false, i12, i13, i14, (int) ((i15 - (yk0Var.i() + this.i0)) - this.G));
                this.J.u(false, i12, (int) (yk0Var2.i() + this.h0 + i13 + this.G), i14, i15);
                yk0Var2.l(z);
                yk0Var.l(z);
            }
        }
    }

    public final void f() {
        CharSequence title;
        ViewGroup viewGroup = this.z;
        if (viewGroup == null || !this.L) {
            return;
        }
        CharSequence subtitle = null;
        if (viewGroup instanceof Toolbar) {
            title = ((Toolbar) viewGroup).getTitle();
        } else {
            title = viewGroup instanceof android.widget.Toolbar ? ((android.widget.Toolbar) viewGroup).getTitle() : null;
        }
        if (TextUtils.isEmpty(this.I.H) && !TextUtils.isEmpty(title)) {
            setTitle(title);
        }
        ViewGroup viewGroup2 = this.z;
        if (viewGroup2 instanceof Toolbar) {
            subtitle = ((Toolbar) viewGroup2).getSubtitle();
        } else if (viewGroup2 instanceof android.widget.Toolbar) {
            subtitle = ((android.widget.Toolbar) viewGroup2).getSubtitle();
        }
        if (!TextUtils.isEmpty(this.J.H) || TextUtils.isEmpty(subtitle)) {
            return;
        }
        setSubtitle(subtitle);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new zk0(-1);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        zk0 zk0Var = new zk0(context, attributeSet);
        zk0Var.a = 0;
        zk0Var.b = 0.5f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, vh5.k);
        zk0Var.a = typedArrayObtainStyledAttributes.getInt(0, 0);
        zk0Var.b = typedArrayObtainStyledAttributes.getFloat(1, 0.5f);
        typedArrayObtainStyledAttributes.recycle();
        return zk0Var;
    }

    public float getCollapsedSubtitleTextSize() {
        return this.J.n;
    }

    public Typeface getCollapsedSubtitleTypeface() {
        Typeface typeface = this.J.x;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public int getCollapsedTitleGravity() {
        return this.I.l;
    }

    public float getCollapsedTitleTextSize() {
        return this.I.n;
    }

    public Typeface getCollapsedTitleTypeface() {
        Typeface typeface = this.I.x;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public Drawable getContentScrim() {
        return this.O;
    }

    public float getExpandedSubtitleTextSize() {
        return this.J.m;
    }

    public Typeface getExpandedSubtitleTypeface() {
        Typeface typeface = this.J.A;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public int getExpandedTitleGravity() {
        return this.I.k;
    }

    public int getExpandedTitleMarginBottom() {
        return this.F;
    }

    public int getExpandedTitleMarginEnd() {
        return this.E;
    }

    public int getExpandedTitleMarginStart() {
        return this.C;
    }

    public int getExpandedTitleMarginTop() {
        return this.D;
    }

    public int getExpandedTitleSpacing() {
        return this.G;
    }

    public float getExpandedTitleTextSize() {
        return this.I.m;
    }

    public Typeface getExpandedTitleTypeface() {
        Typeface typeface = this.I.A;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public int getHyphenationFrequency() {
        return this.I.s0;
    }

    public int getLineCount() {
        StaticLayout staticLayout = this.I.j0;
        if (staticLayout != null) {
            return staticLayout.getLineCount();
        }
        return 0;
    }

    public float getLineSpacingAdd() {
        return this.I.j0.getSpacingAdd();
    }

    public float getLineSpacingMultiplier() {
        return this.I.j0.getSpacingMultiplier();
    }

    public int getMaxLines() {
        return this.I.o0;
    }

    public int getScrimAlpha() {
        return this.Q;
    }

    public long getScrimAnimationDuration() {
        return this.T;
    }

    public int getScrimVisibleHeightTrigger() {
        int i = this.W;
        if (i >= 0) {
            return i + this.f0 + this.h0 + this.i0 + this.k0;
        }
        h48 h48Var = this.e0;
        int iD = h48Var != null ? h48Var.d() : 0;
        int minimumHeight = getMinimumHeight();
        return minimumHeight > 0 ? Math.min((minimumHeight * 2) + iD, getHeight()) : getHeight() / 3;
    }

    public Drawable getStatusBarScrim() {
        return this.P;
    }

    public CharSequence getSubtitle() {
        if (this.L) {
            return this.J.H;
        }
        return null;
    }

    public CharSequence getTitle() {
        if (this.L) {
            return this.I.H;
        }
        return null;
    }

    public int getTitleCollapseMode() {
        return this.d0;
    }

    public TimeInterpolator getTitlePositionInterpolator() {
        return this.I.W;
    }

    public TextUtils.TruncateAt getTitleTextEllipsize() {
        return this.I.G;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof oe) {
            oe oeVar = (oe) parent;
            if (this.d0 == 1) {
                oeVar.setLiftOnScroll(false);
            }
            setFitsSystemWindows(oeVar.getFitsSystemWindows());
            if (this.a0 == null) {
                this.a0 = new al0(this);
            }
            oeVar.a(this.a0);
            requestApplyInsets();
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        yk0 yk0Var = this.I;
        yk0Var.k(configuration);
        if (this.c0 != configuration.orientation && this.j0 && yk0Var.b == 1.0f) {
            ViewParent parent = getParent();
            if (parent instanceof oe) {
                oe oeVar = (oe) parent;
                if (oeVar.getPendingAction() == 0) {
                    oeVar.setPendingAction(2);
                }
            }
        }
        this.c0 = configuration.orientation;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ArrayList arrayList;
        ViewParent parent = getParent();
        al0 al0Var = this.a0;
        if (al0Var != null && (parent instanceof oe) && (arrayList = ((oe) parent).E) != null) {
            arrayList.remove(al0Var);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        h48 h48Var = this.e0;
        if (h48Var != null) {
            int iD = h48Var.d();
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (!childAt.getFitsSystemWindows() && childAt.getTop() < iD) {
                    WeakHashMap weakHashMap = nw7.a;
                    childAt.offsetTopAndBottom(iD);
                }
            }
        }
        int childCount2 = getChildCount();
        for (int i6 = 0; i6 < childCount2; i6++) {
            by7 by7VarB = b(getChildAt(i6));
            View view = by7VarB.a;
            by7VarB.b = view.getTop();
            by7VarB.c = view.getLeft();
        }
        e(false, i, i2, i3, i4);
        f();
        d();
        int childCount3 = getChildCount();
        for (int i7 = 0; i7 < childCount3; i7++) {
            b(getChildAt(i7)).a();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        cl0 cl0Var;
        int measuredHeight;
        int measuredHeight2;
        a();
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        h48 h48Var = this.e0;
        int iD = h48Var != null ? h48Var.d() : 0;
        if ((mode == 0 || this.g0) && iD > 0) {
            this.f0 = iD;
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + iD, 1073741824));
        }
        f();
        boolean z = this.L;
        yk0 yk0Var = this.I;
        if (!z || TextUtils.isEmpty(yk0Var.H)) {
            cl0Var = this;
        } else {
            int measuredHeight3 = getMeasuredHeight();
            cl0Var = this;
            cl0Var.e(true, 0, 0, getMeasuredWidth(), measuredHeight3);
            float fI = yk0Var.i() + cl0Var.f0 + cl0Var.D;
            yk0 yk0Var2 = cl0Var.J;
            int i3 = (int) (fI + (TextUtils.isEmpty(yk0Var2.H) ? 0.0f : cl0Var.G + yk0Var2.i()) + cl0Var.F);
            if (i3 > measuredHeight3) {
                cl0Var.k0 = i3 - measuredHeight3;
            } else {
                cl0Var.k0 = 0;
            }
            if (cl0Var.j0) {
                if (yk0Var.o0 > 1) {
                    int i4 = yk0Var.q;
                    if (i4 > 1) {
                        cl0Var.h0 = (i4 - 1) * Math.round(yk0Var.i());
                    } else {
                        cl0Var.h0 = 0;
                    }
                }
                if (yk0Var2.o0 > 1) {
                    int i5 = yk0Var2.q;
                    if (i5 > 1) {
                        cl0Var.i0 = (i5 - 1) * Math.round(yk0Var2.i());
                    } else {
                        cl0Var.i0 = 0;
                    }
                }
            }
            int i6 = cl0Var.k0;
            int i7 = cl0Var.h0;
            int i8 = cl0Var.i0;
            if (i6 + i7 + i8 > 0) {
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(measuredHeight3 + i6 + i7 + i8, 1073741824));
            }
        }
        ViewGroup viewGroup = cl0Var.z;
        if (viewGroup != null) {
            View view = cl0Var.A;
            if (view == null || view == cl0Var) {
                ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    measuredHeight = viewGroup.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                } else {
                    measuredHeight = viewGroup.getMeasuredHeight();
                }
                cl0Var.setMinimumHeight(measuredHeight);
            } else {
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                    measuredHeight2 = view.getMeasuredHeight() + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
                } else {
                    measuredHeight2 = view.getMeasuredHeight();
                }
                cl0Var.setMinimumHeight(measuredHeight2);
            }
        }
        if (cl0Var.j0 && yk0Var.o0 > 1 && yk0Var.b == 1.0f) {
            ViewParent parent = cl0Var.getParent();
            if (parent instanceof oe) {
                oe oeVar = (oe) parent;
                if (oeVar.getPendingAction() == 0) {
                    oeVar.setPendingAction(2);
                }
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Drawable drawable = this.O;
        if (drawable != null) {
            ViewGroup viewGroup = this.z;
            if (this.d0 == 1 && viewGroup != null && this.L) {
                i2 = viewGroup.getBottom();
            }
            drawable.setBounds(0, 0, i, i2);
        }
    }

    public void setCollapsedSubtitleTextAppearance(int i) {
        this.J.q(i);
    }

    public void setCollapsedSubtitleTextColor(int i) {
        setCollapsedSubtitleTextColor(ColorStateList.valueOf(i));
    }

    public void setCollapsedSubtitleTextSize(float f) {
        yk0 yk0Var = this.J;
        if (yk0Var.n != f) {
            yk0Var.n = f;
            yk0Var.l(false);
        }
    }

    public void setCollapsedSubtitleTypeface(Typeface typeface) {
        yk0 yk0Var = this.J;
        if (yk0Var.t(typeface)) {
            yk0Var.l(false);
        }
    }

    public void setCollapsedTitleGravity(int i) {
        this.I.s(i);
        this.J.s(i);
    }

    public void setCollapsedTitleTextAppearance(int i) {
        this.I.q(i);
    }

    public void setCollapsedTitleTextColor(int i) {
        setCollapsedTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setCollapsedTitleTextSize(float f) {
        yk0 yk0Var = this.I;
        if (yk0Var.n != f) {
            yk0Var.n = f;
            yk0Var.l(false);
        }
    }

    public void setCollapsedTitleTypeface(Typeface typeface) {
        yk0 yk0Var = this.I;
        if (yk0Var.t(typeface)) {
            yk0Var.l(false);
        }
    }

    public void setContentScrim(Drawable drawable) {
        Drawable drawable2 = this.O;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.O = drawableMutate;
            if (drawableMutate != null) {
                int width = getWidth();
                int height = getHeight();
                ViewGroup viewGroup = this.z;
                if (this.d0 == 1 && viewGroup != null && this.L) {
                    height = viewGroup.getBottom();
                }
                drawableMutate.setBounds(0, 0, width, height);
                this.O.setCallback(this);
                this.O.setAlpha(this.Q);
            }
            postInvalidateOnAnimation();
        }
    }

    public void setContentScrimColor(int i) {
        setContentScrim(new ColorDrawable(i));
    }

    public void setContentScrimResource(int i) {
        setContentScrim(getContext().getDrawable(i));
    }

    public void setExpandedSubtitleColor(int i) {
        setExpandedSubtitleTextColor(ColorStateList.valueOf(i));
    }

    public void setExpandedSubtitleTextAppearance(int i) {
        this.J.w(i);
    }

    public void setExpandedSubtitleTextColor(ColorStateList colorStateList) {
        yk0 yk0Var = this.J;
        if (yk0Var.o != colorStateList) {
            yk0Var.o = colorStateList;
            yk0Var.l(false);
        }
    }

    public void setExpandedSubtitleTextSize(float f) {
        this.J.y(f);
    }

    public void setExpandedSubtitleTypeface(Typeface typeface) {
        yk0 yk0Var = this.J;
        if (yk0Var.z(typeface)) {
            yk0Var.l(false);
        }
    }

    public void setExpandedTitleColor(int i) {
        setExpandedTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setExpandedTitleGravity(int i) {
        this.I.x(i);
        this.J.x(i);
    }

    public void setExpandedTitleMarginBottom(int i) {
        this.F = i;
        requestLayout();
    }

    public void setExpandedTitleMarginEnd(int i) {
        this.E = i;
        requestLayout();
    }

    public void setExpandedTitleMarginStart(int i) {
        this.C = i;
        requestLayout();
    }

    public void setExpandedTitleMarginTop(int i) {
        this.D = i;
        requestLayout();
    }

    public void setExpandedTitleSpacing(int i) {
        this.G = i;
        requestLayout();
    }

    public void setExpandedTitleTextAppearance(int i) {
        this.I.w(i);
    }

    public void setExpandedTitleTextColor(ColorStateList colorStateList) {
        yk0 yk0Var = this.I;
        if (yk0Var.o != colorStateList) {
            yk0Var.o = colorStateList;
            yk0Var.l(false);
        }
    }

    public void setExpandedTitleTextSize(float f) {
        this.I.y(f);
    }

    public void setExpandedTitleTypeface(Typeface typeface) {
        yk0 yk0Var = this.I;
        if (yk0Var.z(typeface)) {
            yk0Var.l(false);
        }
    }

    public void setExtraMultilineHeightEnabled(boolean z) {
        this.j0 = z;
    }

    public void setForceApplySystemWindowInsetTop(boolean z) {
        this.g0 = z;
    }

    public void setHyphenationFrequency(int i) {
        this.I.s0 = i;
    }

    public void setLineSpacingAdd(float f) {
        this.I.q0 = f;
    }

    public void setLineSpacingMultiplier(float f) {
        this.I.r0 = f;
    }

    public void setMaxLines(int i) {
        this.I.v(i);
        this.J.v(i);
    }

    public void setRtlTextDirectionHeuristicsEnabled(boolean z) {
        this.I.K = z;
    }

    public void setScrimAlpha(int i) {
        ViewGroup viewGroup;
        if (i != this.Q) {
            if (this.O != null && (viewGroup = this.z) != null) {
                viewGroup.postInvalidateOnAnimation();
            }
            this.Q = i;
            postInvalidateOnAnimation();
        }
    }

    public void setScrimAnimationDuration(long j) {
        this.T = j;
    }

    public void setScrimVisibleHeightTrigger(int i) {
        if (this.W != i) {
            this.W = i;
            d();
        }
    }

    public void setScrimsShown(boolean z) {
        boolean z2 = isLaidOut() && !isInEditMode();
        if (this.R != z) {
            if (z2) {
                int i = z ? 255 : 0;
                a();
                ValueAnimator valueAnimator = this.S;
                if (valueAnimator == null) {
                    ValueAnimator valueAnimator2 = new ValueAnimator();
                    this.S = valueAnimator2;
                    valueAnimator2.setInterpolator(i > this.Q ? this.U : this.V);
                    this.S.addUpdateListener(new a40(1, this));
                } else if (valueAnimator.isRunning()) {
                    this.S.cancel();
                }
                this.S.setDuration(this.T);
                this.S.setIntValues(this.Q, i);
                this.S.start();
            } else {
                setScrimAlpha(z ? 255 : 0);
            }
            this.R = z;
        }
    }

    public void setStaticLayoutBuilderConfigurer(bl0 bl0Var) {
        yk0 yk0Var = this.I;
        yk0Var.getClass();
        if (bl0Var != null) {
            yk0Var.l(true);
        }
    }

    public void setStatusBarScrim(Drawable drawable) {
        Drawable drawable2 = this.P;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.P = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.P.setState(getDrawableState());
                }
                this.P.setLayoutDirection(getLayoutDirection());
                this.P.setVisible(getVisibility() == 0, false);
                this.P.setCallback(this);
                this.P.setAlpha(this.Q);
            }
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarScrimColor(int i) {
        setStatusBarScrim(new ColorDrawable(i));
    }

    public void setStatusBarScrimResource(int i) {
        setStatusBarScrim(getContext().getDrawable(i));
    }

    public void setSubtitle(CharSequence charSequence) {
        this.J.B(charSequence);
    }

    public void setTitle(CharSequence charSequence) {
        this.I.B(charSequence);
        setContentDescription(getTitle());
    }

    public void setTitleCollapseMode(int i) {
        this.d0 = i;
        boolean z = i == 1;
        this.I.c = z;
        this.J.c = z;
        ViewParent parent = getParent();
        if (parent instanceof oe) {
            oe oeVar = (oe) parent;
            if (this.d0 == 1) {
                oeVar.setLiftOnScroll(false);
            }
        }
        if (z && this.O == null) {
            setContentScrimColor(getDefaultContentScrimColorForTitleCollapseFadeMode());
        }
    }

    public void setTitleEllipsize(TextUtils.TruncateAt truncateAt) {
        yk0 yk0Var = this.I;
        yk0Var.G = truncateAt;
        yk0Var.l(false);
    }

    public void setTitleEnabled(boolean z) {
        if (z != this.L) {
            this.L = z;
            setContentDescription(getTitle());
            c();
            requestLayout();
        }
    }

    public void setTitlePositionInterpolator(TimeInterpolator timeInterpolator) {
        yk0 yk0Var = this.I;
        yk0Var.W = timeInterpolator;
        yk0Var.l(false);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.P;
        if (drawable != null && drawable.isVisible() != z) {
            this.P.setVisible(z, false);
        }
        Drawable drawable2 = this.O;
        if (drawable2 == null || drawable2.isVisible() == z) {
            return;
        }
        this.O.setVisible(z, false);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.O || drawable == this.P;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new zk0(-1);
    }

    public void setCollapsedSubtitleTextColor(ColorStateList colorStateList) {
        this.J.r(colorStateList);
    }

    public void setCollapsedTitleTextColor(ColorStateList colorStateList) {
        this.I.r(colorStateList);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        zk0 zk0Var = new zk0(layoutParams);
        zk0Var.a = 0;
        zk0Var.b = 0.5f;
        return zk0Var;
    }
}
