package defpackage;

import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class al0 implements ne {
    public final /* synthetic */ cl0 a;

    public al0(cl0 cl0Var) {
        this.a = cl0Var;
    }

    @Override // defpackage.ne
    public final void a(int i) {
        cl0 cl0Var = this.a;
        yk0 yk0Var = cl0Var.J;
        yk0 yk0Var2 = cl0Var.I;
        cl0Var.b0 = i;
        h48 h48Var = cl0Var.e0;
        int iD = h48Var != null ? h48Var.d() : 0;
        int childCount = cl0Var.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = cl0Var.getChildAt(i2);
            zk0 zk0Var = (zk0) childAt.getLayoutParams();
            by7 by7VarB = cl0.b(childAt);
            int i3 = zk0Var.a;
            if (i3 == 1) {
                by7VarB.b(to.c(-i, 0, ((cl0Var.getHeight() - cl0.b(childAt).b) - childAt.getHeight()) - ((FrameLayout.LayoutParams) ((zk0) childAt.getLayoutParams())).bottomMargin));
            } else if (i3 == 2) {
                by7VarB.b(Math.round((-i) * zk0Var.b));
            }
        }
        cl0Var.d();
        if (cl0Var.P != null && iD > 0) {
            cl0Var.postInvalidateOnAnimation();
        }
        int height = cl0Var.getHeight();
        int minimumHeight = (height - cl0Var.getMinimumHeight()) - iD;
        int scrimVisibleHeightTrigger = height - cl0Var.getScrimVisibleHeightTrigger();
        int i4 = cl0Var.b0 + minimumHeight;
        float f = minimumHeight;
        float fAbs = Math.abs(i) / f;
        float f2 = scrimVisibleHeightTrigger / f;
        float fMin = Math.min(1.0f, f2);
        yk0Var2.d = fMin;
        yk0Var2.e = dr0.a(1.0f, fMin, 0.5f, fMin);
        yk0Var2.f = i4;
        yk0Var2.A(fAbs);
        float fMin2 = Math.min(1.0f, f2);
        yk0Var.d = fMin2;
        yk0Var.e = dr0.a(1.0f, fMin2, 0.5f, fMin2);
        yk0Var.f = i4;
        yk0Var.A(fAbs);
    }
}
