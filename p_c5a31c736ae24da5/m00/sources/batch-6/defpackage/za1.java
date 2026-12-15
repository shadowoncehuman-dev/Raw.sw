package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class za1 extends AnimatorListenerAdapter {
    public final /* synthetic */ ViewGroup a;
    public final /* synthetic */ View b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ut6 d;
    public final /* synthetic */ ab1 e;

    public za1(ViewGroup viewGroup, View view, boolean z, ut6 ut6Var, ab1 ab1Var) {
        this.a = viewGroup;
        this.b = view;
        this.c = z;
        this.d = ut6Var;
        this.e = ab1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        animator.getClass();
        ViewGroup viewGroup = this.a;
        View view = this.b;
        viewGroup.endViewTransition(view);
        boolean z = this.c;
        ut6 ut6Var = this.d;
        if (z || ut6Var.a == 3) {
            int i = ut6Var.a;
            view.getClass();
            pa3.a(i, view, viewGroup);
        }
        ab1 ab1Var = this.e;
        ((ut6) ((ko8) ab1Var.c).y).c(ab1Var);
        if (kg2.L(2)) {
            Log.v("FragmentManager", "Animator from operation " + ut6Var + " has ended.");
        }
    }
}
