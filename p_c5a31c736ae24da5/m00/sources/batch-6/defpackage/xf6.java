package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import com.facebook.react.views.swiperefresh.SwipeRefreshLayoutManager;
import com.swmansion.rnscreens.ScreenStackFragment;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xf6 implements Animation.AnimationListener {
    public final /* synthetic */ int x;
    public final /* synthetic */ ViewGroup y;

    public /* synthetic */ xf6(ViewGroup viewGroup, int i) {
        this.x = i;
        this.y = viewGroup;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        p47 p47Var;
        switch (this.x) {
            case 0:
                animation.getClass();
                yf6 yf6Var = (yf6) this.y;
                if (yf6Var.getBlockFrameworkTransitionFinalization$react_native_screens_release()) {
                    yf6Var.setBlockFrameworkTransitionFinalization$react_native_screens_release(false);
                    yf6Var.setNeedsTransitionFinalization$react_native_screens_release(true);
                }
                ScreenStackFragment fragment$react_native_screens_release = yf6Var.getFragment$react_native_screens_release();
                fragment$react_native_screens_release.d0(true);
                View view = ((uf2) fragment$react_native_screens_release).e0;
                ViewParent parent = view != null ? view.getParent() : null;
                if (parent instanceof jf6) {
                    jf6 jf6Var = (jf6) parent;
                    yf6 yf6Var2 = fragment$react_native_screens_release.J0;
                    if (yf6Var2 == null) {
                        t73.J("coordinatorLayout");
                        throw null;
                    }
                    if (!jf6Var.K) {
                        jf6Var.k();
                    }
                    if (yf6Var2.getNeedsTransitionFinalization$react_native_screens_release()) {
                        if (yf6Var2.getBlockFrameworkTransitionFinalization$react_native_screens_release()) {
                            a66.m("[RNScreens] Attempt to finalize transition on view that blocks the action!");
                            return;
                        }
                        jf6Var.endViewTransition(yf6Var2);
                    }
                }
                fe6 fe6VarE0 = fragment$react_native_screens_release.e0();
                if (fe6VarE0.P) {
                    fe6VarE0.P = false;
                    fe6VarE0.O = false;
                    fe6.a(fe6VarE0);
                }
                yf6Var.setNeedsTransitionFinalization$react_native_screens_release(false);
                return;
            case 1:
                st5 st5Var = (st5) this.y;
                if (!((r47) st5Var).z) {
                    st5Var.l();
                    return;
                }
                ((r47) st5Var).W.setAlpha(255);
                ((r47) st5Var).W.start();
                if (((r47) st5Var).e0 && (p47Var = ((r47) st5Var).y) != null) {
                    m60 m60Var = (m60) p47Var;
                    SwipeRefreshLayoutManager.a((z97) m60Var.y, (st5) m60Var.z);
                }
                ((r47) st5Var).K = ((r47) st5Var).Q.getTop();
                return;
            default:
                r47 r47Var = (r47) this.y;
                l47 l47Var = new l47(r47Var, 1);
                r47Var.b0 = l47Var;
                l47Var.setDuration(150L);
                wg0 wg0Var = r47Var.Q;
                wg0Var.x = null;
                wg0Var.clearAnimation();
                r47Var.Q.startAnimation(r47Var.b0);
                return;
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        switch (this.x) {
            case 0:
                animation.getClass();
                break;
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        switch (this.x) {
            case 0:
                animation.getClass();
                ((yf6) this.y).getFragment$react_native_screens_release().d0(false);
                break;
        }
    }

    private final void a(Animation animation) {
    }

    private final void b(Animation animation) {
    }

    private final void c(Animation animation) {
    }

    private final void d(Animation animation) {
    }
}
