package defpackage;

import android.animation.Animator;
import android.view.View;
import android.widget.FrameLayout;
import expo.modules.notifications.service.NotificationsService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gt5 implements Animator.AnimatorListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ View b;

    public /* synthetic */ gt5(View view, int i) {
        this.a = i;
        this.b = view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i = this.a;
        View view = this.b;
        animator.getClass();
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                ht5.c((FrameLayout) view, eg6.C, 0.0f, 0.0f, false);
                animator.removeListener(this);
                break;
            case NotificationsService.ERROR_CODE /* 1 */:
                FrameLayout frameLayout = (FrameLayout) view;
                ((bt5) frameLayout).getReactScrollViewScrollState().e = true;
                ht5.i(frameLayout);
                ht5.c(frameLayout, eg6.A, 0.0f, 0.0f, true);
                break;
            default:
                yh7.G((ry3) view, true);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i = this.a;
        View view = this.b;
        animator.getClass();
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                ht5.c((FrameLayout) view, eg6.C, 0.0f, 0.0f, false);
                animator.removeListener(this);
                break;
            case NotificationsService.ERROR_CODE /* 1 */:
                FrameLayout frameLayout = (FrameLayout) view;
                ((bt5) frameLayout).getReactScrollViewScrollState().f = true;
                ht5.i(frameLayout);
                ht5.n(frameLayout);
                ht5.c(frameLayout, eg6.A, 0.0f, 0.0f, true);
                break;
            default:
                yh7.G((ry3) view, false);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i = this.a;
        animator.getClass();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i = this.a;
        animator.getClass();
        switch (i) {
            case NotificationsService.ERROR_CODE /* 1 */:
                ft5 reactScrollViewScrollState = ((bt5) ((FrameLayout) this.b)).getReactScrollViewScrollState();
                reactScrollViewScrollState.e = false;
                reactScrollViewScrollState.f = false;
                break;
        }
    }
}
