package defpackage;

import android.view.MotionEvent;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vh1 extends ViewGroup implements on5, js5 {
    public final yh1 x;

    public vh1(z97 z97Var, float f) {
        z97Var.getClass();
        yh1 yh1Var = new yh1(3);
        yh1Var.y = null;
        super(z97Var);
        this.x = yh1Var;
        yh1Var.y = new yh1(this, 1);
        setFocusable(false);
        setBackgroundColor(-16777216);
        setAlpha(f);
    }

    public final boolean getBlockGestures$react_native_screens_release() {
        return !(Math.abs(getAlpha() - 0.0f) <= 1.0E-4f);
    }

    public z75 getPointerEvents() {
        return this.x.getPointerEvents();
    }

    public final boolean interceptsTouchEvent(float f, float f2) {
        return getBlockGestures$react_native_screens_release();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.x.y = null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (getBlockGestures$react_native_screens_release() && motionEvent != null && motionEvent.getActionMasked() == 1) {
            callOnClick();
        }
        return getBlockGestures$react_native_screens_release();
    }

    public final int reactTagForTouch(float f, float f2) {
        throw new IllegalStateException("[RNScreens] DimmingView should never be asked for the view tag!");
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
