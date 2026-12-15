package defpackage;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.swmansion.rnscreens.ScreenStackFragment;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qo6 extends d40 {
    public final /* synthetic */ int a;
    public final /* synthetic */ so6 b;

    public /* synthetic */ qo6(so6 so6Var, int i) {
        this.a = i;
        this.b = so6Var;
    }

    public final void b(View view, float f) {
        int i = this.a;
    }

    public final void c(View view, int i) {
        int i2 = this.a;
        int i3 = 0;
        so6 so6Var = this.b;
        switch (i2) {
            case 0:
                if (i == 4 && h48.g(null, view.getRootWindowInsets()).a.t(8)) {
                    view.requestFocus();
                    InputMethodManager inputMethodManagerB = so6Var.b();
                    if (inputMethodManagerB != null) {
                        inputMethodManagerB.hideSoftInputFromWindow(view.getWindowToken(), 0);
                    }
                    break;
                }
                break;
            default:
                fe6 fe6Var = so6Var.x;
                boolean z = i == 3 || i == 4 || i == 5 || i == 6;
                if (z) {
                    int size = fe6Var.getSheetDetents().a.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size != 3) {
                                p70.s(bv0.f("[RNScreens] Invalid state ", i, size, " for detentCount "));
                            } else if (i == 3) {
                                i3 = 2;
                            } else if (i != 4) {
                                if (i != 5) {
                                    if (i != 6) {
                                        p70.s(bv0.f("[RNScreens] Invalid state ", i, size, " for detentCount "));
                                    }
                                    i3 = 1;
                                } else {
                                    i3 = -1;
                                }
                            }
                        } else if (i == 3) {
                            i3 = 1;
                        } else if (i != 4) {
                            if (i != 5) {
                                p70.s(bv0.f("[RNScreens] Invalid state ", i, size, " for detentCount "));
                            }
                            i3 = -1;
                        }
                    } else if (i != 3) {
                        if (i != 5) {
                            p70.s(bv0.f("[RNScreens] Invalid state ", i, size, " for detentCount "));
                        }
                        i3 = -1;
                    }
                    so6Var.B = i3;
                }
                int i4 = so6Var.B;
                int iR = t73.r(fe6Var.C);
                EventDispatcher reactEventDispatcher = fe6Var.getReactEventDispatcher();
                if (reactEventDispatcher != null) {
                    reactEventDispatcher.e(new to6(iR, fe6Var.getId(), i4, z));
                }
                if (z) {
                    fe6Var.d();
                }
                pe6 pe6Var = fe6Var.F;
                if (!(pe6Var != null ? pe6Var instanceof jf6 : true)) {
                    a66.m("[RNScreens] Expected native stack screen.");
                } else {
                    jf6 jf6Var = (jf6) pe6Var;
                    if (jf6Var != null) {
                        jf6Var.l();
                    }
                    if (i == 5) {
                        uf2 fragment = fe6Var.getFragment();
                        fragment.getClass();
                        ((ScreenStackFragment) fragment).j0();
                    }
                }
                break;
        }
    }

    private final void d(View view, float f) {
    }

    private final void e(View view, float f) {
    }
}
