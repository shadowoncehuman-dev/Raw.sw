package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.DialogInterface;
import android.util.Log;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.testranker.android.R;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class pe2 implements DialogInterface.OnShowListener {
    public final /* synthetic */ xf7 a;

    public /* synthetic */ pe2(xf7 xf7Var) {
        this.a = xf7Var;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        xf7 xf7Var = this.a;
        ((ie2) xf7Var.b).setOnShowListener(null);
        wq6 wq6Var = (wq6) xf7Var.d;
        uh1 uh1Var = (uh1) wq6Var.z;
        ie2 ie2Var = (ie2) wq6Var.y;
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) ie2Var.findViewById(R.id.coordinator);
        View viewFindViewById = ie2Var.findViewById(R.id.design_bottom_sheet);
        if (coordinatorLayout != null && uh1Var.getParent() == null && viewFindViewById != null) {
            int iIndexOfChild = coordinatorLayout.indexOfChild(viewFindViewById);
            if (iIndexOfChild >= 0) {
                coordinatorLayout.addView(uh1Var, iIndexOfChild);
            } else {
                Log.e("DimmingViewManager", "[RNScreens] BottomSheetView not found! Falling back to bottom index.");
                coordinatorLayout.addView(uh1Var, 0);
            }
        }
        View view = (View) xf7Var.c;
        if (view == null) {
            if (((re2) xf7Var.g) == re2.A) {
                xf7Var.g = re2.z;
                me2 me2Var = (me2) xf7Var.f;
                if (me2Var != null) {
                    me2Var.b();
                }
                xf7Var.g();
                return;
            }
            return;
        }
        AnimatorSet animatorSet = (AnimatorSet) xf7Var.i;
        boolean z = animatorSet != null && animatorSet.isRunning();
        AnimatorSet animatorSet2 = (AnimatorSet) xf7Var.i;
        if (animatorSet2 != null) {
            animatorSet2.removeAllListeners();
        }
        AnimatorSet animatorSet3 = (AnimatorSet) xf7Var.i;
        if (animatorSet3 != null) {
            animatorSet3.cancel();
        }
        wq6Var.x = true;
        k66 k66Var = (k66) xf7Var.h;
        wq6 wq6Var2 = (wq6) k66Var.x;
        float translationY = z ? view.getTranslationY() : view.getHeight();
        float alpha = z ? ((uh1) wq6Var2.z).getAlpha() : 0.0f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(translationY, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new xd2(view, 0));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(alpha, 0.3f);
        valueAnimatorOfFloat2.addUpdateListener(new yd2(k66Var, 0));
        AnimatorSet animatorSet4 = new AnimatorSet();
        animatorSet4.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet4.setDuration(250L);
        animatorSet4.addListener(new zd2(view, translationY));
        animatorSet4.addListener(new qe2(xf7Var, animatorSet4, 0));
        animatorSet4.start();
        xf7Var.i = animatorSet4;
    }
}
