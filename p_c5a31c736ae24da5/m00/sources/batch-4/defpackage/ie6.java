package defpackage;

import android.animation.Animator;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.swmansion.rnscreens.ScreenStackFragment;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ie6 implements Animator.AnimatorListener {
    public final ScreenStackFragment a;
    public final g36 b;
    public final ge6 c;
    public he6 d = he6.x;

    public ie6(ScreenStackFragment screenStackFragment, g36 g36Var, ge6 ge6Var) {
        this.a = screenStackFragment;
        this.b = g36Var;
        this.c = ge6Var;
    }

    public final void a() {
        he6 he6Var;
        int iOrdinal = this.d.ordinal();
        if (iOrdinal != 0) {
            he6Var = he6.z;
            if (iOrdinal != 1 && iOrdinal != 2) {
                c82.b();
                return;
            }
        } else {
            he6Var = he6.y;
        }
        this.d = he6Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        animator.getClass();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ge6 ge6Var = this.c;
        g36 g36Var = this.b;
        animator.getClass();
        if (this.d == he6.y) {
            a();
            animator.removeListener(this);
            int iOrdinal = ge6Var.ordinal();
            if (iOrdinal == 0) {
                fe6 fe6Var = (fe6) g36Var.x;
                EventDispatcher reactEventDispatcher = fe6Var.getReactEventDispatcher();
                if (reactEventDispatcher != null) {
                    reactEventDispatcher.e(new r20(t73.s(fe6Var), fe6Var.getId(), 16));
                }
            } else {
                if (iOrdinal != 1) {
                    c82.b();
                    return;
                }
                fe6 fe6Var2 = (fe6) g36Var.x;
                EventDispatcher reactEventDispatcher2 = fe6Var2.getReactEventDispatcher();
                if (reactEventDispatcher2 != null) {
                    reactEventDispatcher2.e(new r20(t73.s(fe6Var2), fe6Var2.getId(), 17));
                }
            }
            boolean z = ge6Var == ge6.y;
            g36Var.d(1.0f, z, z);
            fe6 fe6VarE0 = this.a.e0();
            if (fe6VarE0.P) {
                fe6VarE0.P = false;
                fe6VarE0.O = false;
                fe6.a(fe6VarE0);
            }
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        animator.getClass();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        g36 g36Var = this.b;
        fe6 fe6Var = (fe6) g36Var.x;
        animator.getClass();
        if (this.d == he6.x) {
            a();
            ge6 ge6Var = this.c;
            int iOrdinal = ge6Var.ordinal();
            if (iOrdinal == 0) {
                EventDispatcher reactEventDispatcher = fe6Var.getReactEventDispatcher();
                if (reactEventDispatcher != null) {
                    reactEventDispatcher.e(new r20(t73.s(fe6Var), fe6Var.getId(), 19));
                }
            } else if (iOrdinal != 1) {
                c82.b();
                return;
            } else {
                EventDispatcher reactEventDispatcher2 = fe6Var.getReactEventDispatcher();
                if (reactEventDispatcher2 != null) {
                    reactEventDispatcher2.e(new r20(t73.s(fe6Var), fe6Var.getId(), 20));
                }
            }
            boolean z = ge6Var == ge6.y;
            g36Var.d(0.0f, z, z);
        }
    }
}
