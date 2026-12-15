package defpackage;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class z24 extends LinearLayoutManager {
    public final /* synthetic */ int E;
    public final /* synthetic */ c34 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z24(c34 c34Var, int i, int i2) {
        super(i);
        this.F = c34Var;
        this.E = i2;
    }

    public final void C0(nx5 nx5Var, int[] iArr) {
        c34 c34Var = this.F;
        RecyclerView recyclerView = c34Var.A0;
        if (this.E == 0) {
            iArr[0] = recyclerView.getWidth();
            iArr[1] = c34Var.A0.getWidth();
        } else {
            iArr[0] = recyclerView.getHeight();
            iArr[1] = c34Var.A0.getHeight();
        }
    }

    public final void z0(RecyclerView recyclerView, int i) {
        nd0 nd0Var = new nd0(recyclerView.getContext());
        ((zr3) nd0Var).a = i;
        A0(nd0Var);
    }
}
