package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import com.swmansion.rnscreens.ScreenStackFragment;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class po6 {
    public final WeakReference a;
    public int b;
    public boolean c;
    public ValueAnimator d;
    public int e;
    public int f;
    public final Rect g = new Rect();
    public int h;

    public po6(fe6 fe6Var) {
        this.a = new WeakReference(fe6Var);
    }

    public static void c(fe6 fe6Var, int i) {
        fe6Var.layout(fe6Var.getLeft(), fe6Var.getBottom() - i, fe6Var.getRight(), fe6Var.getBottom());
    }

    public final void a(AnimatorSet animatorSet, boolean z, ScreenStackFragment screenStackFragment) {
        animatorSet.addListener(new ie6(screenStackFragment, new g36(b()), z ? ge6.x : ge6.y));
        animatorSet.addListener(new j6(7, this));
    }

    public final fe6 b() {
        Object obj = this.a.get();
        if (obj != null) {
            return (fe6) obj;
        }
        a66.m("[RNScreens] Screen has been destroyed and shouldn't be the subject of any animations");
        return null;
    }

    public final void d() {
        pe6 container = b().getContainer();
        if (container == null || !container.isLaidOut() || container.getHeight() <= 0) {
            return;
        }
        Rect rect = this.g;
        container.getGlobalVisibleRect(rect);
        this.f = Math.max(0, container.getRootView().getHeight() - rect.bottom);
    }

    public final void e(float f) {
        int iMin;
        so6 so6Var;
        fe6 fe6VarB = b();
        int iMax = Math.max(0, this.e - this.f);
        float fMax = 0.0f;
        if (iMax > 0) {
            uf2 fragment = b().getFragment();
            Integer numG = (fragment == null || (so6Var = ((ScreenStackFragment) fragment).L0) == null) ? null : so6Var.g();
            if (numG == null) {
                a66.m("[RNScreens] Failed to find window height during bottom sheet behaviour configuration");
                return;
            }
            if (q23.z(b())) {
                se6 contentWrapper = b().getContentWrapper();
                iMin = Math.min(Math.max(numG.intValue() - (contentWrapper != null ? contentWrapper.getHeight() : 0), 0), iMax);
            } else {
                iMin = Math.min(numG.intValue() - ((int) (j93.f(((Number) gl0.J0(b().getSheetDetents().a)).doubleValue()) * ((double) numG.intValue()))), iMax);
            }
            fMax = Math.max(0.0f, iMin - Math.max(0, this.h - this.f));
        }
        fe6VarB.setTranslationY(f - fMax);
    }
}
