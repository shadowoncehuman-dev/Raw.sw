package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import io.sentry.a2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yn5 extends mm1 implements zq2 {
    public int f0;
    public int g0;
    public boolean h0;
    public Boolean i0;

    public Boolean getHasChildPressedStateDelay() {
        return this.i0;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        try {
            if (!super.onInterceptTouchEvent(motionEvent)) {
                return false;
            }
            hj7.C(this, motionEvent);
            this.h0 = true;
            return true;
        } catch (IllegalArgumentException e) {
            g12.t("ReactNative", "Error intercepting touch event.", e);
            return false;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (motionEvent.getActionMasked() == 1 && this.h0) {
            hj7.B(this, motionEvent);
            this.h0 = false;
        }
        super.onTouchEvent(motionEvent);
        return true;
    }

    public final void q() {
        int i = this.f0;
        View viewD = d(i);
        if (viewD != null) {
            b(viewD);
        } else {
            a2.i(mm1.h(i), "No drawer view found with gravity ");
        }
    }

    public final void r() {
        int i = this.f0;
        View viewD = d(i);
        if (viewD != null) {
            l(viewD);
        } else {
            a2.i(mm1.h(i), "No drawer view found with gravity ");
        }
    }

    public final void s() {
        if (getChildCount() == 2) {
            View childAt = getChildAt(1);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            layoutParams.getClass();
            jm1 jm1Var = (jm1) layoutParams;
            jm1Var.a = this.f0;
            ((ViewGroup.MarginLayoutParams) jm1Var).width = this.g0;
            childAt.setLayoutParams(jm1Var);
            childAt.setClickable(true);
        }
    }

    public final void setDrawerPosition$ReactAndroid(int i) {
        this.f0 = i;
        s();
    }

    public final void setDrawerWidth$ReactAndroid(int i) {
        this.g0 = i;
        s();
    }

    public void setHasChildPressedStateDelay(Boolean bool) {
        this.i0 = bool;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        Boolean hasChildPressedStateDelay = getHasChildPressedStateDelay();
        return hasChildPressedStateDelay != null ? hasChildPressedStateDelay.booleanValue() : super.shouldDelayChildPressedState();
    }
}
