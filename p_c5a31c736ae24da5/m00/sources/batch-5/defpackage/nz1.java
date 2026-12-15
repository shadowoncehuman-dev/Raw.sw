package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nz1 extends AnimatorListenerAdapter {
    public boolean a;
    public final /* synthetic */ l4 b;
    public final /* synthetic */ lz1 c;
    public final /* synthetic */ r23 d;
    public final /* synthetic */ long e;

    public nz1(l4 l4Var, lz1 lz1Var, r23 r23Var, long j) {
        this.b = l4Var;
        this.c = lz1Var;
        this.d = r23Var;
        this.e = j;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        animator.getClass();
        onAnimationEnd(animator);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        animator.getClass();
        if (this.a) {
            return;
        }
        this.a = true;
        lz1 lz1Var = this.c;
        this.b.invoke((lz1Var.B == this.d && lz1Var.A == this.e) ? lz1Var.e() : null);
    }
}
