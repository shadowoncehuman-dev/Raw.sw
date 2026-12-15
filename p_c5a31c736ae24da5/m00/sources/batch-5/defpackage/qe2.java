package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qe2 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ xf7 b;
    public final /* synthetic */ AnimatorSet c;

    public /* synthetic */ qe2(xf7 xf7Var, AnimatorSet animatorSet, int i) {
        this.a = i;
        this.b = xf7Var;
        this.c = animatorSet;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i = this.a;
        AnimatorSet animatorSet = this.c;
        xf7 xf7Var = this.b;
        animator.getClass();
        switch (i) {
            case 0:
                ((wq6) xf7Var.d).x = false;
                if (t73.d((AnimatorSet) xf7Var.i, animatorSet)) {
                    xf7Var.i = null;
                }
                if (((re2) xf7Var.g) == re2.A) {
                    xf7Var.g = re2.z;
                    me2 me2Var = (me2) xf7Var.f;
                    if (me2Var != null) {
                        me2Var.b();
                    }
                    xf7Var.g();
                }
                break;
            default:
                ((wq6) xf7Var.d).x = false;
                if (t73.d((AnimatorSet) xf7Var.i, animatorSet)) {
                    xf7Var.i = null;
                }
                View view = (View) xf7Var.c;
                BottomSheetBehavior bottomSheetBehaviorE = BottomSheetBehavior.E(view);
                Object parent = view.getParent();
                View view2 = parent instanceof View ? (View) parent : null;
                view.offsetTopAndBottom((view2 != null ? view2.getHeight() : view.getHeight()) - view.getTop());
                bottomSheetBehaviorE.S(5);
                ((ie2) xf7Var.b).dismiss();
                if (((re2) xf7Var.g) == re2.y) {
                    xf7Var.g = re2.x;
                    me2 me2Var2 = (me2) xf7Var.f;
                    if (me2Var2 != null) {
                        me2Var2.a();
                    }
                    xf7Var.g();
                }
                break;
        }
    }
}
