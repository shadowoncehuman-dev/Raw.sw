package androidx.fragment.app;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.testranker.android.R;
import defpackage.a66;
import defpackage.ai5;
import defpackage.c82;
import defpackage.uf2;
import defpackage.xf2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class FragmentContainerView extends FrameLayout {
    public boolean A;
    public final ArrayList x;
    public final ArrayList y;
    public View.OnApplyWindowInsetsListener z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context, AttributeSet attributeSet, kg2 kg2Var) {
        View view;
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        kg2Var.getClass();
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.A = true;
        String classAttribute = attributeSet.getClassAttribute();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ai5.b, 0, 0);
        classAttribute = classAttribute == null ? typedArrayObtainStyledAttributes.getString(0) : classAttribute;
        String string = typedArrayObtainStyledAttributes.getString(1);
        typedArrayObtainStyledAttributes.recycle();
        int id = getId();
        uf2 uf2VarC = kg2Var.C(id);
        if (classAttribute != null && uf2VarC == null) {
            if (id == -1) {
                a66.m(dr0.j("FragmentContainerView must have an android:id to add Fragment ", classAttribute, string != null ? " with tag ".concat(string) : ""));
                throw null;
            }
            eg2 eg2VarI = kg2Var.I();
            context.getClassLoader();
            uf2 uf2VarA = eg2VarI.a(classAttribute);
            uf2VarA.getClass();
            uf2VarA.U = id;
            uf2VarA.V = id;
            uf2VarA.W = string;
            uf2VarA.Q = kg2Var;
            wf2 wf2Var = kg2Var.w;
            uf2VarA.R = wf2Var;
            uf2VarA.c0 = true;
            if ((wf2Var != null ? wf2Var.H : null) != null) {
                uf2VarA.c0 = true;
            }
            ov ovVar = new ov(kg2Var);
            ovVar.p = true;
            uf2VarA.d0 = this;
            uf2VarA.M = true;
            ovVar.h(getId(), uf2VarA, string, 1);
            ovVar.f();
        }
        for (ug2 ug2Var : kg2Var.c.A()) {
            uf2 uf2Var = ug2Var.c;
            if (uf2Var.V == getId() && (view = uf2Var.e0) != null && view.getParent() == null) {
                uf2Var.d0 = this;
                ug2Var.b();
                ug2Var.k();
            }
        }
    }

    public final void a(View view) {
        if (this.y.contains(view)) {
            this.x.add(view);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        Object tag = view.getTag(R.id.fragment_container_view_tag);
        if ((tag instanceof uf2 ? (uf2) tag : null) != null) {
            super.addView(view, i, layoutParams);
        } else {
            a66.l(view, " is not associated with a Fragment.", "Views added to a FragmentContainerView must be associated with a Fragment. View ");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        h48 h48VarK;
        windowInsets.getClass();
        h48 h48VarG = h48.g(null, windowInsets);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.z;
        if (onApplyWindowInsetsListener != null) {
            WindowInsets windowInsetsOnApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets);
            windowInsetsOnApplyWindowInsets.getClass();
            h48VarK = h48.g(null, windowInsetsOnApplyWindowInsets);
        } else {
            h48VarK = nw7.k(this, h48VarG);
        }
        if (!h48VarK.a.r()) {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                nw7.c(getChildAt(i), h48VarK);
            }
        }
        return windowInsets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        if (this.A) {
            Iterator it = this.x.iterator();
            while (it.hasNext()) {
                super.drawChild(canvas, (View) it.next(), getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        canvas.getClass();
        view.getClass();
        if (this.A) {
            ArrayList arrayList = this.x;
            if (!arrayList.isEmpty() && arrayList.contains(view)) {
                return false;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public final void endViewTransition(View view) {
        view.getClass();
        this.y.remove(view);
        if (this.x.remove(view)) {
            this.A = true;
        }
        super.endViewTransition(view);
    }

    public final <F extends uf2> F getFragment() {
        xf2 xf2Var;
        kg2 kg2VarO;
        uf2 uf2VarE = kg2.E(this);
        if (uf2VarE == null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    xf2Var = null;
                    break;
                }
                if (context instanceof xf2) {
                    xf2Var = (xf2) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (xf2Var == null) {
                c82.i(this, " is not within a subclass of FragmentActivity.", "View ");
                return null;
            }
            kg2VarO = xf2Var.o();
        } else {
            if (!uf2VarE.w()) {
                throw new IllegalStateException("The Fragment " + uf2VarE + " that owns View " + this + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
            }
            kg2VarO = uf2VarE.p();
        }
        return (F) kg2VarO.C(getId());
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        windowInsets.getClass();
        return windowInsets;
    }

    @Override // android.view.ViewGroup
    public final void removeAllViewsInLayout() {
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (-1 >= childCount) {
                super.removeAllViewsInLayout();
                return;
            } else {
                View childAt = getChildAt(childCount);
                childAt.getClass();
                a(childAt);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        view.getClass();
        a(view);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int i) {
        View childAt = getChildAt(i);
        childAt.getClass();
        a(childAt);
        super.removeViewAt(i);
    }

    @Override // android.view.ViewGroup
    public final void removeViewInLayout(View view) {
        view.getClass();
        a(view);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViews(int i, int i2) {
        int i3 = i + i2;
        for (int i4 = i; i4 < i3; i4++) {
            View childAt = getChildAt(i4);
            childAt.getClass();
            a(childAt);
        }
        super.removeViews(i, i2);
    }

    @Override // android.view.ViewGroup
    public final void removeViewsInLayout(int i, int i2) {
        int i3 = i + i2;
        for (int i4 = i; i4 < i3; i4++) {
            View childAt = getChildAt(i4);
            childAt.getClass();
            a(childAt);
        }
        super.removeViewsInLayout(i, i2);
    }

    public final void setDrawDisappearingViewsLast(boolean z) {
        this.A = z;
    }

    @Override // android.view.ViewGroup
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    @Override // android.view.View
    public void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        this.z = onApplyWindowInsetsListener;
    }

    @Override // android.view.ViewGroup
    public final void startViewTransition(View view) {
        view.getClass();
        if (view.getParent() == this) {
            this.y.add(view);
        }
        super.startViewTransition(view);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context) {
        super(context);
        context.getClass();
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.A = true;
    }

    public /* synthetic */ FragmentContainerView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context, AttributeSet attributeSet, int i) {
        String str;
        super(context, attributeSet, i);
        context.getClass();
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.A = true;
        if (attributeSet != null) {
            String classAttribute = attributeSet.getClassAttribute();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ai5.b, 0, 0);
            if (classAttribute == null) {
                classAttribute = typedArrayObtainStyledAttributes.getString(0);
                str = "android:name";
            } else {
                str = "class";
            }
            typedArrayObtainStyledAttributes.recycle();
            if (classAttribute == null || isInEditMode()) {
                return;
            }
            throw new UnsupportedOperationException("FragmentContainerView must be within a FragmentActivity to use " + str + "=\"" + classAttribute + '\"');
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }
}
