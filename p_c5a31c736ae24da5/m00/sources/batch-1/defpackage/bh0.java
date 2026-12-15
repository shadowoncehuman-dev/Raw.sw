package defpackage;

import android.animation.Animator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bh0 implements Animator.AnimatorListener {
    public final /* synthetic */ ch0 a;
    public final /* synthetic */ dh0 b;

    public bh0(dh0 dh0Var, ch0 ch0Var) {
        this.b = dh0Var;
        this.a = ch0Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        dh0 dh0Var = this.b;
        ch0 ch0Var = this.a;
        dh0Var.a(1.0f, ch0Var, true);
        ch0Var.k = ch0Var.e;
        ch0Var.l = ch0Var.f;
        ch0Var.m = ch0Var.g;
        ch0Var.a((ch0Var.j + 1) % ch0Var.i.length);
        if (!dh0Var.C) {
            dh0Var.B += 1.0f;
            return;
        }
        dh0Var.C = false;
        animator.cancel();
        animator.setDuration(1332L);
        animator.start();
        if (ch0Var.n) {
            ch0Var.n = false;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.b.B = 0.0f;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
    }
}
