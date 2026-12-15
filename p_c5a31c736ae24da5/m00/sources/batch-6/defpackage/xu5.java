package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import com.testranker.android.R;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xu5 extends uu5 implements View.OnLayoutChangeListener {
    public cz7 A;
    public final Rect B;
    public final Rect C;
    public final Rect D;
    public int E;
    public int F;
    public boolean G;
    public iz7 x;
    public jz7 y;
    public lz7 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xu5(z97 z97Var) {
        super(z97Var);
        z97Var.getClass();
        this.z = lz7.x;
        this.B = new Rect();
        this.C = new Rect();
        this.D = new Rect();
    }

    private final cz7 getScrollView() {
        return k(true);
    }

    public Rect getContainerRelativeRect() {
        return this.D;
    }

    public final iz7 getMode$ReactAndroid() {
        return this.x;
    }

    public final jz7 getModeChangeEmitter$ReactAndroid() {
        return this.y;
    }

    public final String getNativeId$ReactAndroid() {
        Object tag = getTag(R.id.view_tag_native_id);
        if (tag instanceof String) {
            return (String) tag;
        }
        return null;
    }

    public final lz7 getRenderState$ReactAndroid() {
        return this.z;
    }

    public String getVirtualViewID() {
        String nativeId$ReactAndroid = getNativeId$ReactAndroid();
        if (nativeId$ReactAndroid == null) {
            nativeId$ReactAndroid = "unknown";
        }
        return nativeId$ReactAndroid + ":::" + getId();
    }

    public final void i(iz7 iz7Var, Rect rect) {
        jz7 jz7Var;
        jz7 jz7Var2;
        rect.getClass();
        if (this.y == null || this.A == null) {
            return;
        }
        iz7 iz7Var2 = iz7.y;
        if (iz7Var == iz7Var2) {
            updateClippingRect(null);
        }
        iz7 iz7Var3 = this.x;
        if (iz7Var == iz7Var3) {
            return;
        }
        this.x = iz7Var;
        if (iz7Var3 == iz7Var2) {
            updateClippingRect(null);
        }
        int iOrdinal = iz7Var.ordinal();
        iz7 iz7Var4 = iz7.A;
        if (iOrdinal == 0) {
            if ((iz7Var3 == null || iz7Var3 == iz7Var4 || this.z != lz7.y) && (jz7Var = this.y) != null) {
                ((qv4) jz7Var).d(iz7Var2, getContainerRelativeRect(), rect, true);
                return;
            }
            return;
        }
        if (iOrdinal == 1) {
            if (iz7Var3 == iz7Var2 || (jz7Var2 = this.y) == null) {
                return;
            }
            ((qv4) jz7Var2).d(iz7.z, getContainerRelativeRect(), rect, false);
            return;
        }
        if (iOrdinal != 2) {
            c82.b();
            return;
        }
        jz7 jz7Var3 = this.y;
        if (jz7Var3 != null) {
            ((qv4) jz7Var3).d(iz7Var4, getContainerRelativeRect(), rect, false);
        }
    }

    public final void j() {
        cz7 cz7Var;
        Rect containerRelativeRect = getContainerRelativeRect();
        Rect rect = this.B;
        if (t73.d(rect, containerRelativeRect) || (cz7Var = this.A) == null) {
            return;
        }
        dz7 virtualViewContainerState = cz7Var.getVirtualViewContainerState();
        if (virtualViewContainerState != null) {
            virtualViewContainerState.b(this);
        }
        rect.set(getContainerRelativeRect());
    }

    public final cz7 k(boolean z) {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof cz7) {
                return (cz7) parent;
            }
            if (parent instanceof ps5) {
                return null;
            }
            if (parent instanceof View) {
                View view = (View) parent;
                view.removeOnLayoutChangeListener(this);
                if (z) {
                    view.addOnLayoutChangeListener(this);
                }
            }
        }
        return null;
    }

    public final void l() {
        cz7 cz7Var = this.A;
        if (cz7Var == null) {
            return;
        }
        this.E = 0;
        this.F = 0;
        for (ViewParent parent = getParent(); parent != null && !parent.equals(cz7Var); parent = parent.getParent()) {
            if (parent instanceof View) {
                View view = (View) parent;
                this.E = view.getLeft() + this.E;
                this.F = view.getTop() + this.F;
            }
        }
        getContainerRelativeRect().set(getLeft() + this.E, getTop() + this.F, getRight() + this.E, getBottom() + this.F);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.A = getScrollView();
        if (this.G) {
            l();
            j();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        recycleView$ReactAndroid();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.G = true;
        if (z) {
            Rect containerRelativeRect = getContainerRelativeRect();
            int i5 = this.E;
            int i6 = this.F;
            containerRelativeRect.set(i + i5, i2 + i6, i3 + i5, i4 + i6);
            j();
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i5 == i && i6 == i2) {
            return;
        }
        l();
        j();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        getContainerRelativeRect().set(getLeft() + this.E, getTop() + this.F, getRight() + this.E, getBottom() + this.F);
        j();
    }

    public final void recycleView$ReactAndroid() {
        dz7 virtualViewContainerState;
        k(false);
        cz7 cz7Var = this.A;
        if (cz7Var != null && (virtualViewContainerState = cz7Var.getVirtualViewContainerState()) != null) {
            virtualViewContainerState.c(this);
        }
        this.A = null;
        this.x = null;
        this.y = null;
        this.G = false;
        this.B.setEmpty();
        this.C.setEmpty();
        getContainerRelativeRect().setEmpty();
    }

    public final void setMode$ReactAndroid(iz7 iz7Var) {
        this.x = iz7Var;
    }

    public final void setModeChangeEmitter$ReactAndroid(jz7 jz7Var) {
        this.y = jz7Var;
    }

    public final void setRenderState$ReactAndroid(lz7 lz7Var) {
        lz7Var.getClass();
        this.z = lz7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void updateClippingRect(Set set) {
        if (get_removeClippedSubviews$ReactAndroid()) {
            if (this.A == null) {
                super.updateClippingRect(set);
                return;
            }
            Rect clippingRect$ReactAndroid = getClippingRect$ReactAndroid();
            if (clippingRect$ReactAndroid == null) {
                a66.m("Required value was null.");
                return;
            }
            cz7 cz7Var = this.A;
            if (cz7Var == null) {
                a66.m("Required value was null.");
                return;
            }
            ln5 ln5Var = (ln5) cz7Var;
            if (ln5Var.getRemoveClippedSubviews()) {
                ln5Var.getClippingRect(clippingRect$ReactAndroid);
            } else {
                ((View) ln5Var).getDrawingRect(clippingRect$ReactAndroid);
            }
            clippingRect$ReactAndroid.intersect(getContainerRelativeRect());
            clippingRect$ReactAndroid.offset(-getContainerRelativeRect().left, -getContainerRelativeRect().top);
            Rect rect = this.C;
            if (t73.d(rect, clippingRect$ReactAndroid)) {
                return;
            }
            updateClippingToRect$ReactAndroid(clippingRect$ReactAndroid, set);
            rect.set(clippingRect$ReactAndroid);
        }
    }
}
