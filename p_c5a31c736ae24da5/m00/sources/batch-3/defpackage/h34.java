package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h34 implements lw4 {
    public final /* synthetic */ int A;
    public final /* synthetic */ int B;
    public final /* synthetic */ int x;
    public final /* synthetic */ View y;
    public final /* synthetic */ int z;

    public h34(View view, int i, int i2, int i3, int i4) {
        this.x = i;
        this.y = view;
        this.z = i2;
        this.A = i3;
        this.B = i4;
    }

    public final h48 c(View view, h48 h48Var) {
        n53 n53VarH = h48Var.a.h(519);
        View view2 = this.y;
        int i = this.x;
        if (i >= 0) {
            view2.getLayoutParams().height = i + n53VarH.b;
            view2.setLayoutParams(view2.getLayoutParams());
        }
        view2.setPadding(this.z + n53VarH.a, this.A + n53VarH.b, this.B + n53VarH.c, view2.getPaddingBottom());
        return h48Var;
    }
}
