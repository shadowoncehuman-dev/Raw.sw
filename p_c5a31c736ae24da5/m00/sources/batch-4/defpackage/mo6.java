package defpackage;

import android.animation.ValueAnimator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class mo6 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ po6 b;

    public /* synthetic */ mo6(po6 po6Var, int i) {
        this.a = i;
        this.b = po6Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.a;
        po6 po6Var = this.b;
        switch (i) {
            case 0:
                valueAnimator.getClass();
                fe6 fe6VarB = po6Var.b();
                Object animatedValue = valueAnimator.getAnimatedValue();
                animatedValue.getClass();
                fe6VarB.setTranslationY(((Float) animatedValue).floatValue());
                break;
            case 1:
                valueAnimator.getClass();
                fe6 fe6VarB2 = po6Var.b();
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                animatedValue2.getClass();
                fe6VarB2.setTranslationY(((Float) animatedValue2).floatValue());
                break;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                valueAnimator.getClass();
                Object animatedValue3 = valueAnimator.getAnimatedValue();
                animatedValue3.getClass();
                po6Var.e(((Float) animatedValue3).floatValue());
                break;
            default:
                valueAnimator.getClass();
                Object animatedValue4 = valueAnimator.getAnimatedValue();
                animatedValue4.getClass();
                po6Var.e(((Float) animatedValue4).floatValue());
                break;
        }
    }
}
