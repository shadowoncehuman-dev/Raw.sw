package defpackage;

import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.testranker.android.R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ie2 extends sf {
    public BottomSheetBehavior C;
    public FrameLayout D;
    public CoordinatorLayout E;
    public FrameLayout F;
    public boolean G;
    public boolean H;
    public boolean I;
    public h40 J;
    public boolean K;
    public t58 L;
    public g40 M;

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
        if (this.C == null) {
            f();
        }
        super.cancel();
    }

    public final void f() {
        if (this.D == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), R.layout.design_bottom_sheet_dialog, null);
            this.D = frameLayout;
            this.E = (CoordinatorLayout) this.D.findViewById(R.id.coordinator);
            FrameLayout frameLayout2 = (FrameLayout) this.D.findViewById(R.id.design_bottom_sheet);
            this.F = frameLayout2;
            BottomSheetBehavior bottomSheetBehaviorE = BottomSheetBehavior.E(frameLayout2);
            this.C = bottomSheetBehaviorE;
            bottomSheetBehaviorE.x(this.M);
            this.C.Q(this.G);
            this.L = new t58(this.C, this.F);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0025 */
    public final void g() {
        boolean z;
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            if (this.K) {
                if (Color.alpha(Build.VERSION.SDK_INT < 35 ? window.getNavigationBarColor() : 0) < 255) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            FrameLayout frameLayout = this.D;
            if (frameLayout != null) {
                frameLayout.setFitsSystemWindows(!z);
            }
            CoordinatorLayout coordinatorLayout = this.E;
            if (coordinatorLayout != null) {
                coordinatorLayout.setFitsSystemWindows(!z);
            }
            zj4.D(window, !z);
            h40 h40Var = this.J;
            if (h40Var != null) {
                h40Var.e(window);
            }
        }
        t58 t58Var = this.L;
        if (t58Var == null) {
            return;
        }
        View view = (View) t58Var.A;
        boolean z2 = this.G;
        m24 m24Var = (m24) t58Var.y;
        if (z2) {
            if (m24Var != null) {
                m24Var.b((k24) t58Var.z, view, false);
            }
        } else if (m24Var != null) {
            m24Var.c(view);
        }
    }

    public final void i(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            if (Build.VERSION.SDK_INT < 35) {
                window.setStatusBarColor(0);
            }
            window.addFlags(Integer.MIN_VALUE);
            window.setLayout(-1, -1);
        }
    }

    public final FrameLayout k(View view, int i, ViewGroup.LayoutParams layoutParams) {
        f();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.D.findViewById(R.id.coordinator);
        if (i != 0 && view == null) {
            view = getLayoutInflater().inflate(i, (ViewGroup) coordinatorLayout, false);
        }
        int i2 = 2;
        if (this.K) {
            FrameLayout frameLayout = this.D;
            ie ieVar = new ie(i2, this);
            WeakHashMap weakHashMap = nw7.a;
            fw7.c(frameLayout, ieVar);
        }
        this.F.removeAllViews();
        FrameLayout frameLayout2 = this.F;
        if (layoutParams == null) {
            frameLayout2.addView(view);
        } else {
            frameLayout2.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(R.id.touch_outside).setOnClickListener(new i6(2, this));
        nw7.p(this.F, new vs5(2, this));
        this.F.setOnTouchListener(new xy(1));
        return this.D;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        g();
        Window window = getWindow();
        if (window == null) {
            return;
        }
        zj4.D(window, false);
        View viewFindViewById = findViewById(R.id.container);
        if (viewFindViewById != null) {
            viewFindViewById.setFitsSystemWindows(false);
        }
        View viewFindViewById2 = findViewById(R.id.coordinator);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setFitsSystemWindows(false);
        }
    }

    @Override // defpackage.sf, defpackage.wn0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        ViewGroup.LayoutParams layoutParams;
        i(bundle);
        Window window = getWindow();
        if (window != null) {
            window.clearFlags(2);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setWindowAnimations(0);
        }
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.design_bottom_sheet);
        if (frameLayout == null || (layoutParams = frameLayout.getLayoutParams()) == null) {
            return;
        }
        layoutParams.height = -1;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        m24 m24Var;
        h40 h40Var = this.J;
        if (h40Var != null) {
            h40Var.e(null);
        }
        t58 t58Var = this.L;
        if (t58Var == null || (m24Var = (m24) t58Var.y) == null) {
            return;
        }
        m24Var.c((View) t58Var.A);
    }

    @Override // defpackage.wn0, android.app.Dialog
    public final void onStart() {
        super.onStart();
        BottomSheetBehavior bottomSheetBehavior = this.C;
        if (bottomSheetBehavior == null || bottomSheetBehavior.O != 5) {
            return;
        }
        bottomSheetBehavior.S(4);
    }

    @Override // android.app.Dialog
    public final void setCancelable(boolean z) {
        t58 t58Var;
        super.setCancelable(z);
        if (this.G != z) {
            this.G = z;
            BottomSheetBehavior bottomSheetBehavior = this.C;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.Q(z);
            }
            if (getWindow() == null || (t58Var = this.L) == null) {
                return;
            }
            View view = (View) t58Var.A;
            boolean z2 = this.G;
            m24 m24Var = (m24) t58Var.y;
            if (z2) {
                if (m24Var != null) {
                    m24Var.b((k24) t58Var.z, view, false);
                }
            } else if (m24Var != null) {
                m24Var.c(view);
            }
        }
    }

    @Override // android.app.Dialog
    public final void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        if (z && !this.G) {
            this.G = true;
        }
        this.H = z;
        this.I = true;
    }

    @Override // defpackage.sf, defpackage.wn0, android.app.Dialog
    public final void setContentView(View view) {
        super.setContentView(k(view, 0, null));
    }

    @Override // defpackage.sf, defpackage.wn0, android.app.Dialog
    public final void setContentView(int i) {
        super.setContentView(k(null, i, null));
    }

    @Override // defpackage.sf, defpackage.wn0, android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(k(view, 0, layoutParams));
    }
}
