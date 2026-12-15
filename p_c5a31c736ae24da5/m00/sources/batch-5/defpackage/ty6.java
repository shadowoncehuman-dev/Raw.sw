package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.testranker.android.R;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ty6 extends rb4 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public final gb4 A;
    public final boolean B;
    public final int C;
    public final int D;
    public final int E;
    public final xb4 F;
    public PopupWindow.OnDismissListener I;
    public View J;
    public View K;
    public yb4 L;
    public ViewTreeObserver M;
    public boolean N;
    public boolean O;
    public int P;
    public boolean R;
    public final Context y;
    public final jb4 z;
    public final hg G = new hg(3, this);
    public final qd0 H = new qd0(5, this);
    public int Q = 0;

    public ty6(int i, int i2, jb4 jb4Var, Context context, View view, boolean z) {
        this.y = context;
        this.z = jb4Var;
        this.B = z;
        this.A = new gb4(jb4Var, LayoutInflater.from(context), z, R.layout.abc_popup_menu_item_layout);
        this.D = i;
        this.E = i2;
        Resources resources = context.getResources();
        this.C = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.J = view;
        this.F = new xb4(context, null, i, i2);
        jb4Var.b(this, context);
    }

    public final boolean a() {
        return !this.N && ((ct3) this.F).W.isShowing();
    }

    public final void b(jb4 jb4Var, boolean z) {
        if (jb4Var != this.z) {
            return;
        }
        dismiss();
        yb4 yb4Var = this.L;
        if (yb4Var != null) {
            yb4Var.b(jb4Var, z);
        }
    }

    public final void c(boolean z) {
        this.O = false;
        gb4 gb4Var = this.A;
        if (gb4Var != null) {
            gb4Var.notifyDataSetChanged();
        }
    }

    public final void d() {
        View view;
        if (a()) {
            return;
        }
        if (this.N || (view = this.J) == null) {
            a66.m("StandardMenuPopup cannot be used without an anchor");
            return;
        }
        this.K = view;
        xb4 xb4Var = this.F;
        ag agVar = ((ct3) xb4Var).W;
        ag agVar2 = ((ct3) xb4Var).W;
        agVar.setOnDismissListener(this);
        ((ct3) xb4Var).M = this;
        ((ct3) xb4Var).V = true;
        agVar2.setFocusable(true);
        View view2 = this.K;
        boolean z = this.M == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.M = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.G);
        }
        view2.addOnAttachStateChangeListener(this.H);
        ((ct3) xb4Var).L = view2;
        ((ct3) xb4Var).I = this.Q;
        boolean z2 = this.O;
        Context context = this.y;
        gb4 gb4Var = this.A;
        if (!z2) {
            this.P = rb4.o(gb4Var, context, this.C);
            this.O = true;
        }
        xb4Var.q(this.P);
        agVar2.setInputMethodMode(2);
        Rect rect = this.x;
        ((ct3) xb4Var).U = rect != null ? new Rect(rect) : null;
        xb4Var.d();
        gn1 gn1Var = ((ct3) xb4Var).z;
        gn1Var.setOnKeyListener(this);
        if (this.R) {
            jb4 jb4Var = this.z;
            if (jb4Var.m != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) gn1Var, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(jb4Var.m);
                }
                frameLayout.setEnabled(false);
                gn1Var.addHeaderView(frameLayout, null, false);
            }
        }
        xb4Var.o(gb4Var);
        xb4Var.d();
    }

    public final void dismiss() {
        if (a()) {
            this.F.dismiss();
        }
    }

    public final boolean e(f27 f27Var) {
        boolean z;
        if (f27Var.hasVisibleItems()) {
            tb4 tb4Var = new tb4(this.D, this.E, f27Var, this.y, this.K, this.B);
            yb4 yb4Var = this.L;
            tb4Var.i = yb4Var;
            rb4 rb4Var = tb4Var.j;
            if (rb4Var != null) {
                rb4Var.i(yb4Var);
            }
            int size = ((jb4) f27Var).f.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    z = false;
                    break;
                }
                MenuItem item = f27Var.getItem(i);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i++;
            }
            tb4Var.h = z;
            rb4 rb4Var2 = tb4Var.j;
            if (rb4Var2 != null) {
                rb4Var2.q(z);
            }
            tb4Var.k = this.I;
            this.I = null;
            this.z.c(false);
            xb4 xb4Var = this.F;
            int width = ((ct3) xb4Var).C;
            int iN = xb4Var.n();
            if ((Gravity.getAbsoluteGravity(this.Q, this.J.getLayoutDirection()) & 7) == 5) {
                width += this.J.getWidth();
            }
            if (!tb4Var.b()) {
                if (tb4Var.f != null) {
                    tb4Var.d(width, iN, true, true);
                }
            }
            yb4 yb4Var2 = this.L;
            if (yb4Var2 != null) {
                yb4Var2.Q(f27Var);
            }
            return true;
        }
        return false;
    }

    public final boolean f() {
        return false;
    }

    public final void i(yb4 yb4Var) {
        this.L = yb4Var;
    }

    public final gn1 k() {
        return ((ct3) this.F).z;
    }

    public final Parcelable m() {
        return null;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.N = true;
        this.z.c(true);
        ViewTreeObserver viewTreeObserver = this.M;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.M = this.K.getViewTreeObserver();
            }
            this.M.removeGlobalOnLayoutListener(this.G);
            this.M = null;
        }
        this.K.removeOnAttachStateChangeListener(this.H);
        PopupWindow.OnDismissListener onDismissListener = this.I;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // defpackage.rb4
    public final void p(View view) {
        this.J = view;
    }

    @Override // defpackage.rb4
    public final void q(boolean z) {
        this.A.z = z;
    }

    @Override // defpackage.rb4
    public final void r(int i) {
        this.Q = i;
    }

    @Override // defpackage.rb4
    public final void s(int i) {
        ((ct3) this.F).C = i;
    }

    @Override // defpackage.rb4
    public final void t(PopupWindow.OnDismissListener onDismissListener) {
        this.I = onDismissListener;
    }

    @Override // defpackage.rb4
    public final void u(boolean z) {
        this.R = z;
    }

    @Override // defpackage.rb4
    public final void v(int i) {
        this.F.j(i);
    }

    public final void h(Parcelable parcelable) {
    }

    @Override // defpackage.rb4
    public final void n(jb4 jb4Var) {
    }
}
