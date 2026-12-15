package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k22 extends AnimatorListenerAdapter {
    public boolean a = false;
    public final /* synthetic */ l22 b;

    public k22(l22 l22Var) {
        this.b = l22Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.a) {
            this.a = false;
            return;
        }
        l22 l22Var = this.b;
        if (((Float) l22Var.z.getAnimatedValue()).floatValue() == 0.0f) {
            l22Var.A = 0;
            l22Var.f(0);
        } else {
            l22Var.A = 2;
            l22Var.s.invalidate();
        }
    }
}
