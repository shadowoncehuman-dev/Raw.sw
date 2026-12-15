package defpackage;

import android.animation.ValueAnimator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ah0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ ch0 a;
    public final /* synthetic */ dh0 b;

    public ah0(dh0 dh0Var, ch0 ch0Var) {
        this.b = dh0Var;
        this.a = ch0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ch0 ch0Var = this.a;
        dh0.d(fFloatValue, ch0Var);
        dh0 dh0Var = this.b;
        dh0Var.a(fFloatValue, ch0Var, false);
        dh0Var.invalidateSelf();
    }
}
