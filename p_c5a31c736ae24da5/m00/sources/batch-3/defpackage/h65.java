package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import expo.modules.notifications.service.NotificationsService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h65 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ j65 b;

    public /* synthetic */ h65(j65 j65Var, int i) {
        this.a = i;
        this.b = j65Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        int i = this.a;
        j65 j65Var = this.b;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                View view = j65Var.b;
                if (view != null) {
                    view.setVisibility(4);
                }
                ViewGroup viewGroup = j65Var.c;
                if (viewGroup != null) {
                    viewGroup.setVisibility(4);
                }
                ViewGroup viewGroup2 = j65Var.d;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(4);
                }
                ViewGroup viewGroup3 = j65Var.f;
                if (viewGroup3 != null) {
                    viewGroup3.setVisibility(4);
                }
                break;
            case NotificationsService.ERROR_CODE /* 1 */:
            default:
                super.onAnimationEnd(animator);
                break;
            case 2:
                j65Var.i(0);
                break;
            case 3:
                j65Var.i(0);
                break;
            case 4:
                ViewGroup viewGroup4 = j65Var.g;
                if (viewGroup4 != null) {
                    viewGroup4.setVisibility(4);
                }
                break;
            case 5:
                ViewGroup viewGroup5 = j65Var.i;
                if (viewGroup5 != null) {
                    viewGroup5.setVisibility(4);
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i = this.a;
        j65 j65Var = this.b;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                View view = j65Var.k;
                if ((view instanceof ob1) && !j65Var.B) {
                    ob1 ob1Var = (ob1) view;
                    ValueAnimator valueAnimator = ob1Var.e0;
                    if (valueAnimator.isStarted()) {
                        valueAnimator.cancel();
                    }
                    valueAnimator.setFloatValues(ob1Var.f0, 0.0f);
                    valueAnimator.setDuration(250L);
                    valueAnimator.start();
                    break;
                }
                break;
            case NotificationsService.ERROR_CODE /* 1 */:
                View view2 = j65Var.b;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                ViewGroup viewGroup = j65Var.c;
                if (viewGroup != null) {
                    viewGroup.setVisibility(0);
                }
                ViewGroup viewGroup2 = j65Var.d;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(0);
                }
                ViewGroup viewGroup3 = j65Var.f;
                if (viewGroup3 != null) {
                    viewGroup3.setVisibility(j65Var.B ? 0 : 4);
                }
                View view3 = j65Var.k;
                if ((view3 instanceof ob1) && !j65Var.B) {
                    ob1 ob1Var2 = (ob1) view3;
                    ValueAnimator valueAnimator2 = ob1Var2.e0;
                    if (valueAnimator2.isStarted()) {
                        valueAnimator2.cancel();
                    }
                    ob1Var2.g0 = false;
                    valueAnimator2.setFloatValues(ob1Var2.f0, 1.0f);
                    valueAnimator2.setDuration(250L);
                    valueAnimator2.start();
                    break;
                }
                break;
            case 2:
                j65Var.i(4);
                break;
            case 3:
                j65Var.i(4);
                break;
            case 4:
                ViewGroup viewGroup4 = j65Var.i;
                if (viewGroup4 != null) {
                    viewGroup4.setVisibility(0);
                    viewGroup4.setTranslationX(viewGroup4.getWidth());
                    viewGroup4.scrollTo(viewGroup4.getWidth(), 0);
                }
                break;
            default:
                ViewGroup viewGroup5 = j65Var.g;
                if (viewGroup5 != null) {
                    viewGroup5.setVisibility(0);
                }
                break;
        }
    }
}
