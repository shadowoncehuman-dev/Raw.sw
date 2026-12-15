package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class no6 extends AnimatorListenerAdapter {
    public final /* synthetic */ BottomSheetBehavior a;
    public final /* synthetic */ int b;
    public final /* synthetic */ po6 c;

    public no6(BottomSheetBehavior bottomSheetBehavior, int i, po6 po6Var) {
        this.a = bottomSheetBehavior;
        this.b = i;
        this.c = po6Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        animator.getClass();
        po6 po6Var = this.c;
        po6Var.d = null;
        fe6 fe6VarB = po6Var.b();
        fe6VarB.getParent().requestLayout();
        fe6VarB.d();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        animator.getClass();
        BottomSheetBehavior bottomSheetBehavior = this.a;
        int i = this.b;
        bottomSheetBehavior.m = i;
        po6.c(this.c.b(), i);
    }
}
