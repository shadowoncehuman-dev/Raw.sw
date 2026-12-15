package defpackage;

import android.view.View;
import com.facebook.react.bridge.ReactContext;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xw6 extends uu5 implements zw6 {
    public static final /* synthetic */ wj3[] F = {iz5.a.d(new ji4(xw6.class, "collapseMode", "getCollapseMode()Lcom/swmansion/rnscreens/gamma/stack/header/subview/StackHeaderSubviewCollapseMode;", 0))};
    public final p30 A;
    public final xw6 B;
    public final wl6 C;
    public int D;
    public int E;
    public final ReactContext x;
    public WeakReference y;
    public ax6 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xw6(z97 z97Var) {
        super(z97Var);
        z97Var.getClass();
        this.x = z97Var;
        this.z = ax6.z;
        this.A = new p30(this);
        this.B = this;
        this.C = new wl6(false);
    }

    public yw6 getCollapseMode() {
        wj3 wj3Var = F[0];
        p30 p30Var = this.A;
        p30Var.getClass();
        wj3Var.getClass();
        return (yw6) ((bv4) p30Var).a;
    }

    public final WeakReference<qw6> getOnStackHeaderSubviewChangeListener$react_native_screens_release() {
        return this.y;
    }

    public final ReactContext getReactContext() {
        return this.x;
    }

    public final zz6 getStateWrapper$react_native_screens_release() {
        return (zz6) this.C.g;
    }

    public ax6 getType() {
        return this.z;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        int size;
        int size2;
        boolean z2 = true;
        if (View.MeasureSpec.getMode(i) != 1073741824 || (size2 = View.MeasureSpec.getSize(i)) == this.D) {
            z = false;
        } else {
            this.D = size2;
            z = true;
        }
        if (View.MeasureSpec.getMode(i2) != 1073741824 || (size = View.MeasureSpec.getSize(i2)) == this.E) {
            z2 = z;
        } else {
            this.E = size;
        }
        setMeasuredDimension(this.D, this.E);
        if (!z2 || isInLayout()) {
            return;
        }
        requestLayout();
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        super.requestLayout();
        forceLayout();
        Object parent = getParent();
        View view = parent instanceof View ? (View) parent : null;
        if (view != null) {
            view.requestLayout();
        }
    }

    public void setCollapseMode$react_native_screens_release(yw6 yw6Var) {
        yw6Var.getClass();
        this.A.c(F[0], yw6Var);
    }

    public final void setOnStackHeaderSubviewChangeListener$react_native_screens_release(WeakReference<qw6> weakReference) {
        this.y = weakReference;
    }

    public final void setStateWrapper$react_native_screens_release(zz6 zz6Var) {
        this.C.g = zz6Var;
    }

    public void setType$react_native_screens_release(ax6 ax6Var) {
        ax6Var.getClass();
        this.z = ax6Var;
    }

    public xw6 getView() {
        return this.B;
    }
}
