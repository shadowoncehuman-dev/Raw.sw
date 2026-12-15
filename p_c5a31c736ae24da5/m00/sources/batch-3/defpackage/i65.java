package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import expo.modules.notifications.service.NotificationsService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i65 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ e65 b;
    public final /* synthetic */ j65 c;

    public /* synthetic */ i65(j65 j65Var, e65 e65Var, int i) {
        this.a = i;
        this.c = j65Var;
        this.b = e65Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i = this.a;
        e65 e65Var = this.b;
        j65 j65Var = this.c;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                j65Var.i(1);
                if (j65Var.C) {
                    e65Var.post(j65Var.t);
                    j65Var.C = false;
                }
                break;
            case NotificationsService.ERROR_CODE /* 1 */:
                j65Var.i(2);
                if (j65Var.C) {
                    e65Var.post(j65Var.t);
                    j65Var.C = false;
                }
                break;
            default:
                j65Var.i(2);
                if (j65Var.C) {
                    e65Var.post(j65Var.t);
                    j65Var.C = false;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i = this.a;
        j65 j65Var = this.c;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                j65Var.i(3);
                break;
            case NotificationsService.ERROR_CODE /* 1 */:
                j65Var.i(3);
                break;
            default:
                j65Var.i(3);
                break;
        }
    }
}
