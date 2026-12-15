package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.res.ColorStateList;
import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.behavior.HideViewOnScrollBehavior;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j6 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j6(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) obj;
                actionBarOverlayLayout.T = null;
                actionBarOverlayLayout.G = false;
                break;
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                animator.getClass();
                ((po6) obj).c = false;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) obj;
                actionBarOverlayLayout.T = null;
                actionBarOverlayLayout.G = false;
                break;
            case 1:
                vb vbVar = (vb) obj;
                ArrayList arrayList = new ArrayList(vbVar.B);
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ColorStateList colorStateList = ((d34) arrayList.get(i2)).b.L;
                    if (colorStateList != null) {
                        vbVar.setTintList(colorStateList);
                    }
                }
                break;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) obj;
                bottomSheetBehavior.T(5);
                WeakReference weakReference = bottomSheetBehavior.X;
                if (weakReference != null && weakReference.get() != null) {
                    ((View) bottomSheetBehavior.X.get()).requestLayout();
                    break;
                }
                break;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                tn1 tn1Var = (tn1) obj;
                tn1Var.p();
                tn1Var.r.start();
                break;
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                ((HideBottomViewOnScrollBehavior) obj).k = null;
                break;
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                ((HideViewOnScrollBehavior) obj).k = null;
                break;
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                p24 p24Var = (p24) obj;
                p24Var.b.setTranslationY(0.0f);
                p24Var.b(0.0f);
                break;
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                animator.getClass();
                po6 po6Var = (po6) obj;
                po6Var.c = false;
                po6Var.b().d();
                break;
            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) obj;
                sideSheetBehavior.x(5);
                WeakReference weakReference2 = sideSheetBehavior.p;
                if (weakReference2 != null && weakReference2.get() != null) {
                    ((View) sideSheetBehavior.p.get()).requestLayout();
                    break;
                }
                break;
            default:
                ((ze7) obj).n();
                animator.removeListener(this);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 1:
                vb vbVar = (vb) obj;
                ArrayList arrayList = new ArrayList(vbVar.B);
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((d34) arrayList.get(i2)).a(vbVar);
                }
                break;
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                animator.getClass();
                po6 po6Var = (po6) obj;
                po6Var.c = true;
                po6Var.d();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
