package defpackage;

import android.view.View;
import androidx.appcompat.view.menu.ActionMenuItemView;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class p6 extends cf2 {
    public final /* synthetic */ int G = 0;
    public final /* synthetic */ View H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p6(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.H = actionMenuItemView;
    }

    public final bp6 b() {
        r6 r6Var;
        int i = this.G;
        View view = this.H;
        switch (i) {
            case 0:
                q6 q6Var = ((ActionMenuItemView) view).J;
                if (q6Var == null || (r6Var = ((s6) q6Var).a.R) == null) {
                    return null;
                }
                return r6Var.a();
            default:
                r6 r6Var2 = ((t6) view).A.Q;
                if (r6Var2 == null) {
                    return null;
                }
                return r6Var2.a();
        }
    }

    public final boolean c() {
        bp6 bp6VarB;
        int i = this.G;
        View view = this.H;
        switch (i) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) view;
                ib4 ib4Var = actionMenuItemView.H;
                return ib4Var != null && ib4Var.a(actionMenuItemView.E) && (bp6VarB = b()) != null && bp6VarB.a();
            default:
                ((t6) view).A.n();
                return true;
        }
    }

    public boolean d() {
        switch (this.G) {
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                v6 v6Var = ((t6) this.H).A;
                if (v6Var.S != null) {
                    return false;
                }
                v6Var.d();
                return true;
            default:
                return super.d();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p6(t6 t6Var, t6 t6Var2) {
        super(t6Var2);
        this.H = t6Var;
    }
}
