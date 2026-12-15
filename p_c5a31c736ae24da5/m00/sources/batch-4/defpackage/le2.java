package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class le2 extends ViewGroup implements js5 {
    public boolean A;
    public boolean B;
    public float C;
    public Integer D;
    public List E;
    public int F;
    public final fe2 G;
    public final je2 H;
    public final z75 I;
    public final z97 x;
    public final wl6 y;
    public me2 z;

    public le2(z97 z97Var) {
        super(z97Var);
        this.x = z97Var;
        this.y = new wl6(true);
        this.C = -1.0f;
        this.E = dr1.x;
        Context context = getContext();
        context.getClass();
        fe2 fe2Var = new fe2(context, new l82(1, this));
        this.G = fe2Var;
        Context context2 = getContext();
        context2.getClass();
        je2 je2Var = new je2(context2, fe2Var);
        this.H = je2Var;
        fe2Var.setContentSizeChangeDelegate$react_native_screens_release(je2Var.g);
        this.I = z75.y;
    }

    public final List<Double> getDetents$react_native_screens_release() {
        return this.E;
    }

    public final me2 getEventEmitter$react_native_screens_release() {
        me2 me2Var = this.z;
        if (me2Var != null) {
            return me2Var;
        }
        t73.J("eventEmitter");
        throw null;
    }

    public final int getInitialDetentIndex$react_native_screens_release() {
        return this.F;
    }

    public final Integer getNativeContainerBackgroundColor$react_native_screens_release() {
        return this.D;
    }

    public z75 getPointerEvents() {
        return this.I;
    }

    public final float getPreferredCornerRadius$react_native_screens_release() {
        return this.C;
    }

    public final boolean getPrefersGrabberVisible$react_native_screens_release() {
        return this.B;
    }

    public final z97 getReactContext() {
        return this.x;
    }

    public final int getReactSubviewCount$react_native_screens_release() {
        return this.G.getChildCount();
    }

    public final zz6 getStateWrapper$react_native_screens_release() {
        return (zz6) this.y.g;
    }

    public final void setDetents$react_native_screens_release(List<Double> list) {
        list.getClass();
        this.E = list;
    }

    public final void setEventEmitter$react_native_screens_release(me2 me2Var) {
        me2Var.getClass();
        this.z = me2Var;
    }

    public final void setInitialDetentIndex$react_native_screens_release(int i) {
        this.F = i;
    }

    public final void setNativeContainerBackgroundColor$react_native_screens_release(Integer num) {
        this.D = num;
    }

    public final void setOpen$react_native_screens_release(boolean z) {
        this.A = z;
    }

    public final void setPreferredCornerRadius$react_native_screens_release(float f) {
        this.C = f;
    }

    public final void setPrefersGrabberVisible$react_native_screens_release(boolean z) {
        this.B = z;
    }

    public final void setStateWrapper$react_native_screens_release(zz6 zz6Var) {
        this.y.g = zz6Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
