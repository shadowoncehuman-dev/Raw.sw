package defpackage;

import android.animation.ValueAnimator;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class se6 extends uu5 {
    public re6 x;

    public final re6 getDelegate$react_native_screens_release() {
        return this.x;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        re6 re6Var = this.x;
        if (re6Var != null) {
            fe6 fe6Var = (fe6) re6Var;
            int i5 = i4 - i2;
            BottomSheetBehavior sheetBehavior = fe6Var.getSheetBehavior();
            if (q23.M(fe6Var) && q23.z(fe6Var) && sheetBehavior != null) {
                int i6 = sheetBehavior.m;
                boolean z2 = i6 == 0;
                if (i6 != i5) {
                    if (z2) {
                        sheetBehavior.K = true;
                        sheetBehavior.O(true);
                        sheetBehavior.S(3);
                        sheetBehavior.m = i5;
                        fe6Var.requestLayout();
                        return;
                    }
                    if (!fe6Var.c0) {
                        int iH = q23.H(fe6Var, i5, fe6Var.getTranslationY());
                        sheetBehavior.m = iH;
                        fe6Var.layout(fe6Var.getLeft(), fe6Var.getBottom() - iH, fe6Var.getRight(), fe6Var.getBottom());
                        fe6Var.getParent().requestLayout();
                        fe6Var.f(fe6Var.getWidth(), iH, fe6Var.getTop() + ((int) fe6Var.getTranslationY()));
                        return;
                    }
                    po6 sheetAnimationCoordinator$react_native_screens_release = fe6Var.getSheetAnimationCoordinator$react_native_screens_release();
                    sheetAnimationCoordinator$react_native_screens_release.getClass();
                    float translationY = sheetAnimationCoordinator$react_native_screens_release.b().getTranslationY();
                    int iH2 = q23.H(sheetAnimationCoordinator$react_native_screens_release.b(), i6, translationY);
                    int iH3 = q23.H(sheetAnimationCoordinator$react_native_screens_release.b(), i5, translationY);
                    if (sheetAnimationCoordinator$react_native_screens_release.c || sheetAnimationCoordinator$react_native_screens_release.b > 0) {
                        sheetBehavior.m = iH3;
                        po6.c(sheetAnimationCoordinator$react_native_screens_release.b(), iH3);
                        fe6 fe6VarB = sheetAnimationCoordinator$react_native_screens_release.b();
                        fe6VarB.getParent().requestLayout();
                        fe6VarB.d();
                        return;
                    }
                    float f = iH3 - iH2;
                    if (f == 0.0f) {
                        return;
                    }
                    if (f <= 0.0f) {
                        float f2 = translationY - f;
                        ValueAnimator valueAnimator = sheetAnimationCoordinator$react_native_screens_release.d;
                        if (valueAnimator != null) {
                            valueAnimator.removeAllListeners();
                        }
                        ValueAnimator valueAnimator2 = sheetAnimationCoordinator$react_native_screens_release.d;
                        if (valueAnimator2 != null) {
                            valueAnimator2.removeAllUpdateListeners();
                        }
                        ValueAnimator valueAnimator3 = sheetAnimationCoordinator$react_native_screens_release.d;
                        if (valueAnimator3 != null) {
                            valueAnimator3.cancel();
                        }
                        sheetAnimationCoordinator$react_native_screens_release.d = null;
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(translationY, f2);
                        valueAnimatorOfFloat.addListener(new oo6(sheetBehavior, iH3, sheetAnimationCoordinator$react_native_screens_release, translationY));
                        valueAnimatorOfFloat.addUpdateListener(new mo6(sheetAnimationCoordinator$react_native_screens_release, 1));
                        valueAnimatorOfFloat.start();
                        sheetAnimationCoordinator$react_native_screens_release.d = valueAnimatorOfFloat;
                        return;
                    }
                    fe6 fe6VarB2 = sheetAnimationCoordinator$react_native_screens_release.b();
                    fe6VarB2.setTranslationY(fe6VarB2.getTranslationY() + f);
                    ValueAnimator valueAnimator4 = sheetAnimationCoordinator$react_native_screens_release.d;
                    if (valueAnimator4 != null) {
                        valueAnimator4.removeAllListeners();
                    }
                    ValueAnimator valueAnimator5 = sheetAnimationCoordinator$react_native_screens_release.d;
                    if (valueAnimator5 != null) {
                        valueAnimator5.removeAllUpdateListeners();
                    }
                    ValueAnimator valueAnimator6 = sheetAnimationCoordinator$react_native_screens_release.d;
                    if (valueAnimator6 != null) {
                        valueAnimator6.cancel();
                    }
                    sheetAnimationCoordinator$react_native_screens_release.d = null;
                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(sheetAnimationCoordinator$react_native_screens_release.b().getTranslationY(), translationY);
                    valueAnimatorOfFloat2.addListener(new no6(sheetBehavior, iH3, sheetAnimationCoordinator$react_native_screens_release));
                    valueAnimatorOfFloat2.addUpdateListener(new mo6(sheetAnimationCoordinator$react_native_screens_release, 0));
                    valueAnimatorOfFloat2.start();
                    sheetAnimationCoordinator$react_native_screens_release.d = valueAnimatorOfFloat2;
                }
            }
        }
    }

    public final void setDelegate$react_native_screens_release(re6 re6Var) {
        this.x = re6Var;
    }
}
