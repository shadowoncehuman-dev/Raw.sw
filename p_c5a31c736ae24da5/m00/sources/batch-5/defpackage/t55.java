package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.PopupWindow;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class t55 implements o55, View.OnClickListener, PopupWindow.OnDismissListener {
    public final /* synthetic */ e65 x;

    public t55(e65 e65Var) {
        this.x = e65Var;
    }

    public final void f(n55 n55Var) {
        ua2 ua2Var = n55Var.a;
        boolean zA = ua2Var.a(new int[]{4, 5, 13});
        e65 e65Var = this.x;
        if (zA) {
            e65Var.q();
        }
        if (ua2Var.a(new int[]{4, 5, 7, 13})) {
            e65Var.s();
        }
        if (ua2Var.a(new int[]{8, 13})) {
            e65Var.t();
        }
        if (ua2Var.a(new int[]{9, 13})) {
            e65Var.v();
        }
        if (ua2Var.a(new int[]{8, 9, 11, 0, 16, 17, 13})) {
            e65Var.p();
        }
        if (ua2Var.a(new int[]{11, 0, 13})) {
            e65Var.w();
        }
        if (ua2Var.a(new int[]{12, 13})) {
            e65Var.r();
        }
        if (ua2Var.a(new int[]{2, 13})) {
            e65Var.x();
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        e65 e65Var = this.x;
        ImageView imageView = e65Var.d0;
        View view2 = e65Var.i0;
        View view3 = e65Var.h0;
        View view4 = e65Var.g0;
        j65 j65Var = e65Var.x;
        q55 q55Var = e65Var.N0;
        if (q55Var == null) {
            return;
        }
        j65Var.g();
        if (e65Var.R == view) {
            if (q55Var.m0(9)) {
                q55Var.K0();
                return;
            }
            return;
        }
        if (e65Var.Q == view) {
            if (q55Var.m0(7)) {
                q55Var.Q();
                return;
            }
            return;
        }
        if (e65Var.T == view) {
            if (q55Var.b0() == 4 || !q55Var.m0(12)) {
                return;
            }
            q55Var.L0();
            return;
        }
        if (e65Var.U == view) {
            if (q55Var.m0(11)) {
                q55Var.N0();
                return;
            }
            return;
        }
        if (e65Var.S == view) {
            if (sq7.Y(q55Var, e65Var.S0)) {
                sq7.G(q55Var);
                return;
            } else {
                if (q55Var.m0(1)) {
                    q55Var.pause();
                    return;
                }
                return;
            }
        }
        if (e65Var.a0 == view) {
            if (q55Var.m0(15)) {
                int iX0 = q55Var.x0();
                int i = e65Var.Y0;
                for (int i2 = 1; i2 <= 2; i2++) {
                    int i3 = (iX0 + i2) % 3;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            if (i3 != 2 || (i & 2) == 0) {
                            }
                        } else if ((i & 1) == 0) {
                        }
                    }
                    iX0 = i3;
                }
                q55Var.n0(iX0);
                return;
            }
            return;
        }
        if (e65Var.b0 == view) {
            if (q55Var.m0(14)) {
                q55Var.p(!q55Var.F0());
                return;
            }
            return;
        }
        if (view4 == view) {
            j65Var.f();
            e65Var.e(e65Var.J, view4);
            return;
        }
        if (view3 == view) {
            j65Var.f();
            e65Var.e(e65Var.K, view3);
        } else if (view2 == view) {
            j65Var.f();
            e65Var.e(e65Var.M, view2);
        } else if (imageView == view) {
            j65Var.f();
            e65Var.e(e65Var.L, imageView);
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        e65 e65Var = this.x;
        if (e65Var.e1) {
            e65Var.x.g();
        }
    }
}
