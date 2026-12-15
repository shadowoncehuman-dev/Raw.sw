package defpackage;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xa1 extends tt6 {
    public final ya1 c;

    public xa1(ya1 ya1Var) {
        this.c = ya1Var;
    }

    public final void b(ViewGroup viewGroup) {
        viewGroup.getClass();
        ut6 ut6Var = (ut6) ((ko8) this.c).y;
        View view = ut6Var.c.e0;
        view.clearAnimation();
        viewGroup.endViewTransition(view);
        ut6Var.c(this);
        if (kg2.L(2)) {
            Log.v("FragmentManager", "Animation from operation " + ut6Var + " has been cancelled.");
        }
    }

    public final void c(ViewGroup viewGroup) {
        viewGroup.getClass();
        ya1 ya1Var = this.c;
        ut6 ut6Var = (ut6) ((ko8) ya1Var).y;
        if (ya1Var.R0()) {
            ut6Var.c(this);
            return;
        }
        Context context = viewGroup.getContext();
        View view = ut6Var.c.e0;
        context.getClass();
        be1 be1VarH1 = ya1Var.h1(context);
        if (be1VarH1 == null) {
            a66.m("Required value was null.");
            return;
        }
        Animation animation = (Animation) be1VarH1.y;
        if (animation == null) {
            a66.m("Required value was null.");
            return;
        }
        if (ut6Var.a != 1) {
            view.startAnimation(animation);
            ut6Var.c(this);
            return;
        }
        viewGroup.startViewTransition(view);
        yf2 yf2Var = new yf2(animation, viewGroup, view);
        yf2Var.setAnimationListener(new wa1(ut6Var, viewGroup, view, this));
        view.startAnimation(yf2Var);
        if (kg2.L(2)) {
            Log.v("FragmentManager", "Animation from operation " + ut6Var + " has started.");
        }
    }
}
