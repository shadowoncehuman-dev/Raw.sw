package defpackage;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j22 extends fx5 {
    public final /* synthetic */ l22 a;

    public j22(l22 l22Var) {
        this.a = l22Var;
    }

    public final void b(RecyclerView recyclerView, int i, int i2) {
        int iComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
        int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
        l22 l22Var = this.a;
        int i3 = l22Var.a;
        int iComputeVerticalScrollRange = l22Var.s.computeVerticalScrollRange();
        int i4 = l22Var.r;
        l22Var.t = iComputeVerticalScrollRange - i4 > 0 && i4 >= i3;
        int iComputeHorizontalScrollRange = l22Var.s.computeHorizontalScrollRange();
        int i5 = l22Var.q;
        boolean z = iComputeHorizontalScrollRange - i5 > 0 && i5 >= i3;
        l22Var.u = z;
        boolean z2 = l22Var.t;
        if (!z2 && !z) {
            if (l22Var.v != 0) {
                l22Var.f(0);
                return;
            }
            return;
        }
        if (z2) {
            float f = i4;
            l22Var.l = (int) ((((f / 2.0f) + iComputeVerticalScrollOffset) * f) / iComputeVerticalScrollRange);
            l22Var.k = Math.min(i4, (i4 * i4) / iComputeVerticalScrollRange);
        }
        if (l22Var.u) {
            float f2 = iComputeHorizontalScrollOffset;
            float f3 = i5;
            l22Var.o = (int) ((((f3 / 2.0f) + f2) * f3) / iComputeHorizontalScrollRange);
            l22Var.n = Math.min(i5, (i5 * i5) / iComputeHorizontalScrollRange);
        }
        int i6 = l22Var.v;
        if (i6 == 0 || i6 == 1) {
            l22Var.f(1);
        }
    }
}
