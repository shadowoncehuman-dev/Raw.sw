package defpackage;

import android.content.Context;
import android.view.WindowInsets;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.swmansion.rnscreens.ScreenStackFragment;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yf6 extends CoordinatorLayout implements js5 {
    public final ScreenStackFragment U;
    public final yh1 V;
    public boolean W;
    public boolean a0;
    public final xf6 b0;

    public yf6(Context context, ScreenStackFragment screenStackFragment) {
        yh1 yh1Var = new yh1();
        super(context);
        this.U = screenStackFragment;
        this.V = yh1Var;
        this.b0 = new xf6(this, 0);
    }

    @Override // android.view.View
    public final void clearAnimation() {
        this.W = false;
        this.a0 = false;
        super.clearAnimation();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void clearFocus() {
        if (getVisibility() != 4) {
            super.clearFocus();
        }
    }

    public final boolean getBlockFrameworkTransitionFinalization$react_native_screens_release() {
        return this.W;
    }

    public final ScreenStackFragment getFragment$react_native_screens_release() {
        return this.U;
    }

    public final boolean getNeedsTransitionFinalization$react_native_screens_release() {
        return this.a0;
    }

    public z75 getPointerEvents() {
        return (z75) this.V.y;
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        WindowInsets windowInsetsOnApplyWindowInsets = super.onApplyWindowInsets(windowInsets);
        windowInsetsOnApplyWindowInsets.getClass();
        return windowInsetsOnApplyWindowInsets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ScreenStackFragment screenStackFragment = this.U;
        if (q23.M(screenStackFragment.e0())) {
            screenStackFragment.e0().c(z);
        }
    }

    public final void setBlockFrameworkTransitionFinalization$react_native_screens_release(boolean z) {
        this.W = z;
    }

    public final void setNeedsTransitionFinalization$react_native_screens_release(boolean z) {
        this.a0 = z;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return q23.M(this.U.e0());
    }

    @Override // android.view.View
    public final void startAnimation(Animation animation) {
        animation.getClass();
        ScreenStackFragment screenStackFragment = this.U;
        l47 l47Var = new l47(screenStackFragment);
        l47Var.setDuration(animation.getDuration());
        boolean z = ((uf2) screenStackFragment).I;
        if (z) {
            this.W = true;
        }
        boolean z2 = animation instanceof AnimationSet;
        xf6 xf6Var = this.b0;
        if (z2 && !z) {
            AnimationSet animationSet = (AnimationSet) animation;
            animationSet.addAnimation(l47Var);
            animationSet.setAnimationListener(xf6Var);
            super.startAnimation(animationSet);
            return;
        }
        AnimationSet animationSet2 = new AnimationSet(true);
        animationSet2.addAnimation(animation);
        animationSet2.addAnimation(l47Var);
        animationSet2.setAnimationListener(xf6Var);
        super.startAnimation(animationSet2);
    }
}
