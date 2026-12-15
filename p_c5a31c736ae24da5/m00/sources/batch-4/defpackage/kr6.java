package defpackage;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kr6 extends zz7 {
    public static final DecelerateInterpolator f0 = new DecelerateInterpolator();
    public static final AccelerateInterpolator g0 = new AccelerateInterpolator();
    public static final hr6 h0 = new hr6(0);
    public static final hr6 i0 = new hr6(1);
    public static final ir6 j0 = new ir6(0);
    public static final hr6 k0 = new hr6(2);
    public static final hr6 l0 = new hr6(3);
    public static final ir6 m0 = new ir6(1);
    public final jr6 e0;

    public kr6(int i) {
        ir6 ir6Var = m0;
        this.e0 = ir6Var;
        if (i == 3) {
            this.e0 = h0;
        } else if (i == 5) {
            this.e0 = k0;
        } else if (i == 48) {
            this.e0 = j0;
        } else if (i == 80) {
            this.e0 = ir6Var;
        } else if (i == 8388611) {
            this.e0 = i0;
        } else {
            if (i != 8388613) {
                p70.s("Invalid slide direction");
                throw null;
            }
            this.e0 = l0;
        }
        fa2 fa2Var = new fa2();
        fa2Var.x = i;
        ((ze7) this).T = fa2Var;
    }

    @Override // defpackage.zz7
    public final ObjectAnimator S(ViewGroup viewGroup, View view, hf7 hf7Var, hf7 hf7Var2) {
        if (hf7Var2 == null) {
            return null;
        }
        int[] iArr = (int[]) hf7Var2.a.get("android:slide:screenPosition");
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        jr6 jr6Var = this.e0;
        return oc8.l(view, hf7Var2, iArr[0], iArr[1], jr6Var.b(viewGroup, view), jr6Var.a(viewGroup, view), translationX, translationY, f0, this);
    }

    @Override // defpackage.zz7
    public final ObjectAnimator T(ViewGroup viewGroup, View view, hf7 hf7Var, hf7 hf7Var2) {
        if (hf7Var == null) {
            return null;
        }
        int[] iArr = (int[]) hf7Var.a.get("android:slide:screenPosition");
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        jr6 jr6Var = this.e0;
        return oc8.l(view, hf7Var, iArr[0], iArr[1], translationX, translationY, jr6Var.b(viewGroup, view), jr6Var.a(viewGroup, view), g0, this);
    }

    @Override // defpackage.zz7
    public final void d(hf7 hf7Var) {
        zz7.Q(hf7Var);
        int[] iArr = new int[2];
        hf7Var.b.getLocationOnScreen(iArr);
        hf7Var.a.put("android:slide:screenPosition", iArr);
    }

    public final void g(hf7 hf7Var) {
        zz7.Q(hf7Var);
        int[] iArr = new int[2];
        hf7Var.b.getLocationOnScreen(iArr);
        hf7Var.a.put("android:slide:screenPosition", iArr);
    }

    public final boolean v() {
        return true;
    }
}
