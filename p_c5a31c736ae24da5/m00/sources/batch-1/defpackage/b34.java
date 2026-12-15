package defpackage;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b34 extends fx5 {
    public final /* synthetic */ gg4 a;
    public final /* synthetic */ c34 b;

    public b34(c34 c34Var, gg4 gg4Var) {
        this.b = c34Var;
        this.a = gg4Var;
    }

    @Override // defpackage.fx5
    public final void a(RecyclerView recyclerView, int i) {
        c34 c34Var;
        a05 a05Var;
        View viewC;
        RecyclerView recyclerView2;
        if (i != 0 || (a05Var = (c34Var = this.b).H0) == null) {
            return;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) c34Var.A0.getLayoutManager();
        if (linearLayoutManager.e()) {
            viewC = a05.c(linearLayoutManager, a05Var.e(linearLayoutManager));
        } else {
            viewC = linearLayoutManager.d() ? a05.c(linearLayoutManager, a05Var.d(linearLayoutManager)) : null;
        }
        if (viewC != null) {
            rx5 rx5VarJ = RecyclerView.J(viewC);
            int iG = (rx5VarJ == null || (recyclerView2 = rx5VarJ.r) == null) ? -1 : recyclerView2.G(rx5VarJ);
            if (iG != -1) {
                gg4 gg4Var = this.a;
                c34Var.w0 = gg4Var.e(iG);
                c34Var.F0.setText(gg4Var.e(iG).c());
                c34Var.g0(iG);
            }
        }
        c34Var.f0();
    }

    @Override // defpackage.fx5
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int iM0;
        c34 c34Var = this.b;
        RecyclerView recyclerView2 = c34Var.A0;
        if (i < 0) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView2.getLayoutManager();
            View viewO0 = linearLayoutManager.O0(0, linearLayoutManager.v(), false);
            iM0 = viewO0 == null ? -1 : cx5.H(viewO0);
        } else {
            iM0 = ((LinearLayoutManager) recyclerView2.getLayoutManager()).M0();
        }
        a05 a05Var = c34Var.H0;
        gg4 gg4Var = this.a;
        if (a05Var == null) {
            c34Var.w0 = gg4Var.e(iM0);
        }
        c34Var.F0.setText(gg4Var.e(iM0).c());
        c34Var.g0(iM0);
    }
}
