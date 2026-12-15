package defpackage;

import android.content.Context;
import android.view.View;
import com.testranker.android.R;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r6 extends tb4 {
    public final /* synthetic */ int m = 0;
    public final /* synthetic */ v6 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r6(v6 v6Var, Context context, f27 f27Var, View view) {
        super(R.attr.actionOverflowMenuStyle, 0, f27Var, context, view, false);
        this.n = v6Var;
        if ((f27Var.A.x & 32) != 32) {
            View view2 = v6Var.G;
            this.f = view2 == null ? (View) v6Var.E : view2;
        }
        j18 j18Var = v6Var.U;
        this.i = j18Var;
        rb4 rb4Var = this.j;
        if (rb4Var != null) {
            rb4Var.i(j18Var);
        }
    }

    @Override // defpackage.tb4
    public final void c() {
        int i = this.m;
        v6 v6Var = this.n;
        switch (i) {
            case 0:
                v6Var.R = null;
                v6Var.V = 0;
                super.c();
                break;
            default:
                jb4 jb4Var = v6Var.z;
                if (jb4Var != null) {
                    jb4Var.c(true);
                }
                v6Var.Q = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r6(v6 v6Var, Context context, jb4 jb4Var, View view) {
        super(R.attr.actionOverflowMenuStyle, 0, jb4Var, context, view, true);
        this.n = v6Var;
        this.g = 8388613;
        j18 j18Var = v6Var.U;
        this.i = j18Var;
        rb4 rb4Var = this.j;
        if (rb4Var != null) {
            rb4Var.i(j18Var);
        }
    }
}
