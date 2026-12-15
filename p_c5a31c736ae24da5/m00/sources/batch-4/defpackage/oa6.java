package defpackage;

import android.graphics.Canvas;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class oa6 extends pb6 {
    public float l;
    public float m;
    public final /* synthetic */ sa6 n;

    public oa6(sa6 sa6Var, float f, float f2) {
        this.n = sa6Var;
        this.l = f;
        this.m = f2;
    }

    @Override // defpackage.pb6
    public void M(String str) {
        sa6 sa6Var = this.n;
        Canvas canvas = (Canvas) sa6Var.y;
        if (sa6Var.T0()) {
            qa6 qa6Var = (qa6) sa6Var.A;
            if (qa6Var.b) {
                canvas.drawText(str, this.l, this.m, qa6Var.d);
            }
            qa6 qa6Var2 = (qa6) sa6Var.A;
            if (qa6Var2.c) {
                canvas.drawText(str, this.l, this.m, qa6Var2.e);
            }
        }
        this.l = ((qa6) sa6Var.A).d.measureText(str) + this.l;
    }
}
