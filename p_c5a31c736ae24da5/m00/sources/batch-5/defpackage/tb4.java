package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import com.testranker.android.R;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class tb4 {
    public final Context a;
    public final jb4 b;
    public final boolean c;
    public final int d;
    public final int e;
    public View f;
    public boolean h;
    public yb4 i;
    public rb4 j;
    public PopupWindow.OnDismissListener k;
    public int g = 8388611;
    public final sb4 l = new sb4(this);

    public tb4(int i, int i2, jb4 jb4Var, Context context, View view, boolean z) {
        this.a = context;
        this.b = jb4Var;
        this.f = view;
        this.c = z;
        this.d = i;
        this.e = i2;
    }

    public final rb4 a() {
        rb4 ty6Var;
        if (this.j == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            int iMin = Math.min(point.x, point.y);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width);
            Context context2 = this.a;
            if (iMin >= dimensionPixelSize) {
                ty6Var = new td0(context2, this.f, this.d, this.e, this.c);
            } else {
                View view = this.f;
                ty6Var = new ty6(this.d, this.e, this.b, context2, view, this.c);
            }
            ty6Var.n(this.b);
            ty6Var.t(this.l);
            ty6Var.p(this.f);
            ty6Var.i(this.i);
            ty6Var.q(this.h);
            ty6Var.r(this.g);
            this.j = ty6Var;
        }
        return this.j;
    }

    public final boolean b() {
        rb4 rb4Var = this.j;
        return rb4Var != null && rb4Var.a();
    }

    public void c() {
        this.j = null;
        PopupWindow.OnDismissListener onDismissListener = this.k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        rb4 rb4VarA = a();
        rb4VarA.u(z2);
        if (z) {
            if ((Gravity.getAbsoluteGravity(this.g, this.f.getLayoutDirection()) & 7) == 5) {
                i -= this.f.getWidth();
            }
            rb4VarA.s(i);
            rb4VarA.v(i2);
            int i3 = (int) ((this.a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            rb4VarA.x = new Rect(i - i3, i2 - i3, i + i3, i2 + i3);
        }
        rb4VarA.d();
    }
}
