package defpackage;

import android.animation.ValueAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class je implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ CoordinatorLayout a;
    public final /* synthetic */ oe b;
    public final /* synthetic */ AppBarLayout.BaseBehavior c;

    public je(oe oeVar, CoordinatorLayout coordinatorLayout, AppBarLayout.BaseBehavior baseBehavior) {
        this.c = baseBehavior;
        this.a = coordinatorLayout;
        this.b = oeVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.c.F(this.a, this.b, ((Integer) valueAnimator.getAnimatedValue()).intValue());
    }
}
