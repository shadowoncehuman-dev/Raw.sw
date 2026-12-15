package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.timepicker.ClockHandView;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wh1 extends d40 {
    public final fe6 a;
    public final View b;
    public float c;
    public float d;
    public float e;
    public final ValueAnimator f;

    public wh1(fe6 fe6Var, vh1 vh1Var, float f) {
        vh1Var.getClass();
        this.a = fe6Var;
        this.b = vh1Var;
        this.c = d(fe6Var.getSheetLargestUndimmedDetentIndex());
        float fD = d(j93.h(fe6Var.getSheetLargestUndimmedDetentIndex() + 1, 0, fe6Var.getSheetDetents().a.size() - 1));
        this.d = fD;
        this.e = fD - this.c;
        final int i = 2;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, f);
        valueAnimatorOfFloat.setDuration(1L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: vj0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i2 = i;
                Object obj = this;
                switch (i2) {
                    case 0:
                        int i3 = ClockHandView.K;
                        ((ClockHandView) obj).b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    case 1:
                        ob1 ob1Var = (ob1) obj;
                        ob1Var.f0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        ob1Var.invalidate(ob1Var.x);
                        break;
                    case 2:
                        valueAnimator.getClass();
                        View view = ((wh1) obj).b;
                        Object animatedValue = valueAnimator.getAnimatedValue();
                        animatedValue.getClass();
                        view.setAlpha(((Float) animatedValue).floatValue());
                        break;
                    case 3:
                        ((gs1) ((tn1) obj)).d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    case 4:
                        oz3 oz3Var = (oz3) obj;
                        xm xmVar = oz3Var.k0;
                        if (xmVar == null) {
                            xmVar = xm.x;
                        }
                        if (xmVar != xm.y) {
                            qo0 qo0Var = oz3Var.N;
                            if (qo0Var != null) {
                                qo0Var.r(oz3Var.y.a());
                            }
                        } else {
                            oz3Var.invalidateSelf();
                        }
                        break;
                    default:
                        xh1 xh1Var = (xh1) obj;
                        valueAnimator.getClass();
                        Object animatedValue2 = valueAnimator.getAnimatedValue();
                        Float f2 = animatedValue2 instanceof Float ? (Float) animatedValue2 : null;
                        if (f2 != null) {
                            xh1Var.a.setAlpha(f2.floatValue());
                        }
                        break;
                }
            }
        });
        this.f = valueAnimatorOfFloat;
    }

    public final void b(View view, float f) {
        float f2 = this.c;
        if (f2 >= f || f >= this.d) {
            return;
        }
        this.f.setCurrentFraction((f - f2) / this.e);
    }

    public final void c(View view, int i) {
        if (i == 1 || i == 2) {
            fe6 fe6Var = this.a;
            this.c = d(fe6Var.getSheetLargestUndimmedDetentIndex());
            float fD = d(j93.h(fe6Var.getSheetLargestUndimmedDetentIndex() + 1, 0, fe6Var.getSheetDetents().a.size() - 1));
            this.d = fD;
            this.e = fD - this.c;
        }
    }

    public final float d(int i) {
        fe6 fe6Var = this.a;
        int size = fe6Var.getSheetDetents().a.size();
        if (size == 1) {
            return (i == -1 || i != 0) ? -1.0f : 1.0f;
        }
        if (size == 2) {
            if (i == -1) {
                return -1.0f;
            }
            if (i != 0) {
                return i != 1 ? -1.0f : 1.0f;
            }
            return 0.0f;
        }
        if (size != 3 || i == -1) {
            return -1.0f;
        }
        if (i == 0) {
            return 0.0f;
        }
        if (i != 1) {
            return i != 2 ? -1.0f : 1.0f;
        }
        BottomSheetBehavior sheetBehavior = fe6Var.getSheetBehavior();
        sheetBehavior.getClass();
        return sheetBehavior.G;
    }
}
