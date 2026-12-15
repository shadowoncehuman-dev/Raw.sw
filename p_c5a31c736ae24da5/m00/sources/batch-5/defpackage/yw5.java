package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class yw5 {
    public z98 a;
    public ArrayList b;
    public long c;
    public long d;
    public long e;
    public long f;

    public static void b(rx5 rx5Var) {
        RecyclerView recyclerView;
        int i = rx5Var.j;
        if (rx5Var.f() || (i & 4) != 0 || (recyclerView = rx5Var.r) == null) {
            return;
        }
        recyclerView.G(rx5Var);
    }

    public abstract boolean a(rx5 rx5Var, rx5 rx5Var2, jl jlVar, jl jlVar2);

    public final void c(rx5 rx5Var) {
        z98 z98Var = this.a;
        if (z98Var != null) {
            RecyclerView recyclerView = (RecyclerView) z98Var.y;
            boolean z = true;
            rx5Var.n(true);
            View view = rx5Var.a;
            if (rx5Var.h != null && rx5Var.i == null) {
                rx5Var.h = null;
            }
            rx5Var.i = null;
            if ((rx5Var.j & 16) != 0) {
                return;
            }
            ox0 ox0Var = recyclerView.z;
            recyclerView.f0();
            t58 t58Var = recyclerView.C;
            eg0 eg0Var = (eg0) t58Var.z;
            rr5 rr5Var = (rr5) t58Var.y;
            int iIndexOfChild = ((RecyclerView) rr5Var.y).indexOfChild(view);
            if (iIndexOfChild == -1) {
                t58Var.V(view);
            } else if (eg0Var.C(iIndexOfChild)) {
                eg0Var.I(iIndexOfChild);
                t58Var.V(view);
                rr5Var.U(iIndexOfChild);
            } else {
                z = false;
            }
            if (z) {
                rx5 rx5VarJ = RecyclerView.J(view);
                ox0Var.m(rx5VarJ);
                ox0Var.j(rx5VarJ);
            }
            recyclerView.g0(!z);
            if (z || !rx5Var.j()) {
                return;
            }
            recyclerView.removeDetachedView(view, false);
        }
    }

    public abstract void d(rx5 rx5Var);

    public abstract void e();

    public abstract boolean f();
}
