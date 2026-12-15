package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import expo.modules.notifications.service.NotificationsService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class g65 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ j65 b;

    public /* synthetic */ g65(j65 j65Var, int i) {
        this.a = i;
        this.b = j65Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.a;
        j65 j65Var = this.b;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = j65Var.b;
                if (view != null) {
                    view.setAlpha(fFloatValue);
                }
                ViewGroup viewGroup = j65Var.c;
                if (viewGroup != null) {
                    viewGroup.setAlpha(fFloatValue);
                }
                ViewGroup viewGroup2 = j65Var.d;
                if (viewGroup2 != null) {
                    viewGroup2.setAlpha(fFloatValue);
                }
                ViewGroup viewGroup3 = j65Var.f;
                if (viewGroup3 != null) {
                    viewGroup3.setAlpha(fFloatValue);
                }
                break;
            case NotificationsService.ERROR_CODE /* 1 */:
                j65Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 2:
                j65Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = j65Var.b;
                if (view2 != null) {
                    view2.setAlpha(fFloatValue2);
                }
                ViewGroup viewGroup4 = j65Var.c;
                if (viewGroup4 != null) {
                    viewGroup4.setAlpha(fFloatValue2);
                }
                ViewGroup viewGroup5 = j65Var.d;
                if (viewGroup5 != null) {
                    viewGroup5.setAlpha(fFloatValue2);
                }
                ViewGroup viewGroup6 = j65Var.f;
                if (viewGroup6 != null) {
                    viewGroup6.setAlpha(fFloatValue2);
                }
                break;
        }
    }
}
