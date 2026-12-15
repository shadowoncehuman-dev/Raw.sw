package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ab1 extends tt6 {
    public final ya1 c;
    public AnimatorSet d;

    public ab1(ya1 ya1Var) {
        this.c = ya1Var;
    }

    @Override // defpackage.tt6
    public final void b(ViewGroup viewGroup) {
        viewGroup.getClass();
        AnimatorSet animatorSet = this.d;
        ut6 ut6Var = (ut6) this.c.y;
        if (animatorSet == null) {
            ut6Var.c(this);
            return;
        }
        if (!ut6Var.g) {
            animatorSet.end();
        } else if (Build.VERSION.SDK_INT >= 26) {
            cb1.a.a(animatorSet);
        }
        if (kg2.L(2)) {
            StringBuilder sb = new StringBuilder("Animator from operation ");
            sb.append(ut6Var);
            sb.append(" has been canceled");
            sb.append(ut6Var.g ? " with seeking." : ".");
            sb.append(' ');
            Log.v("FragmentManager", sb.toString());
        }
    }

    @Override // defpackage.tt6
    public final void c(ViewGroup viewGroup) {
        viewGroup.getClass();
        ut6 ut6Var = (ut6) this.c.y;
        AnimatorSet animatorSet = this.d;
        if (animatorSet == null) {
            ut6Var.c(this);
            return;
        }
        animatorSet.start();
        if (kg2.L(2)) {
            Log.v("FragmentManager", "Animator from operation " + ut6Var + " has started.");
        }
    }

    @Override // defpackage.tt6
    public final void d(nv nvVar, ViewGroup viewGroup) {
        nvVar.getClass();
        viewGroup.getClass();
        ut6 ut6Var = (ut6) this.c.y;
        AnimatorSet animatorSet = this.d;
        if (animatorSet == null) {
            ut6Var.c(this);
            return;
        }
        if (Build.VERSION.SDK_INT < 34 || !ut6Var.c.J) {
            return;
        }
        if (kg2.L(2)) {
            Log.v("FragmentManager", "Adding BackProgressCallbacks for Animators to operation " + ut6Var);
        }
        long jA = bb1.a.a(animatorSet);
        long j = (long) (nvVar.c * jA);
        if (j == 0) {
            j = 1;
        }
        if (j == jA) {
            j = jA - 1;
        }
        if (kg2.L(2)) {
            Log.v("FragmentManager", "Setting currentPlayTime to " + j + " for Animator " + animatorSet + " on operation " + ut6Var);
        }
        cb1.a.b(animatorSet, j);
    }

    @Override // defpackage.tt6
    public final void e(ViewGroup viewGroup) {
        ab1 ab1Var;
        viewGroup.getClass();
        ya1 ya1Var = this.c;
        if (ya1Var.R0()) {
            return;
        }
        Context context = viewGroup.getContext();
        context.getClass();
        be1 be1VarH1 = ya1Var.h1(context);
        this.d = be1VarH1 != null ? (AnimatorSet) be1VarH1.z : null;
        ut6 ut6Var = (ut6) ya1Var.y;
        uf2 uf2Var = ut6Var.c;
        boolean z = ut6Var.a == 3;
        View view = uf2Var.e0;
        viewGroup.startViewTransition(view);
        AnimatorSet animatorSet = this.d;
        if (animatorSet != null) {
            ab1Var = this;
            animatorSet.addListener(new za1(viewGroup, view, z, ut6Var, ab1Var));
        } else {
            ab1Var = this;
        }
        AnimatorSet animatorSet2 = ab1Var.d;
        if (animatorSet2 != null) {
            animatorSet2.setTarget(view);
        }
    }
}
