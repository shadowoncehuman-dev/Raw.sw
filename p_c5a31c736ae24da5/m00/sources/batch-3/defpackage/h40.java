package defpackage;

import android.content.res.ColorStateList;
import android.os.Build;
import android.view.View;
import android.view.Window;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h40 extends d40 {
    public final Boolean a;
    public final h48 b;
    public Window c;
    public boolean d;

    public h40(View view, h48 h48Var) {
        this.b = h48Var;
        m34 m34Var = BottomSheetBehavior.E(view).j;
        ColorStateList backgroundTintList = m34Var != null ? m34Var.y.c : view.getBackgroundTintList();
        if (backgroundTintList != null) {
            this.a = Boolean.valueOf(qj8.p(backgroundTintList.getDefaultColor()));
            return;
        }
        ColorStateList colorStateListN = e74.n(view.getBackground());
        Integer numValueOf = colorStateListN != null ? Integer.valueOf(colorStateListN.getDefaultColor()) : null;
        if (numValueOf != null) {
            this.a = Boolean.valueOf(qj8.p(numValueOf.intValue()));
        } else {
            this.a = null;
        }
    }

    public final void a(View view) {
        d(view);
    }

    public final void b(View view, float f) {
        d(view);
    }

    public final void c(View view, int i) {
        d(view);
    }

    public final void d(View view) {
        qx4 j48Var;
        qx4 j48Var2;
        int top = view.getTop();
        h48 h48Var = this.b;
        if (top < h48Var.d()) {
            Window window = this.c;
            if (window != null) {
                Boolean bool = this.a;
                boolean zBooleanValue = bool == null ? this.d : bool.booleanValue();
                d66 d66Var = new d66(window.getDecorView());
                int i = Build.VERSION.SDK_INT;
                if (i >= 35) {
                    j48Var2 = new l48(window, d66Var);
                } else if (i >= 30) {
                    j48Var2 = new k48(window, d66Var);
                } else {
                    j48Var2 = i >= 26 ? new j48(window, d66Var) : new i48(window, d66Var);
                }
                j48Var2.K(zBooleanValue);
            }
            view.setPadding(view.getPaddingLeft(), h48Var.d() - view.getTop(), view.getPaddingRight(), view.getPaddingBottom());
            return;
        }
        if (view.getTop() != 0) {
            Window window2 = this.c;
            if (window2 != null) {
                boolean z = this.d;
                d66 d66Var2 = new d66(window2.getDecorView());
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 35) {
                    j48Var = new l48(window2, d66Var2);
                } else if (i2 >= 30) {
                    j48Var = new k48(window2, d66Var2);
                } else {
                    j48Var = i2 >= 26 ? new j48(window2, d66Var2) : new i48(window2, d66Var2);
                }
                j48Var.K(z);
            }
            view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
        }
    }

    public final void e(Window window) {
        if (this.c == window) {
            return;
        }
        this.c = window;
        if (window != null) {
            this.d = ((qx4) new o66(window, window.getDecorView()).y).H();
        }
    }
}
