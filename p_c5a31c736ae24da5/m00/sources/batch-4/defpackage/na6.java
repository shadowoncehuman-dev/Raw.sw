package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class na6 extends oa6 {
    public final Path o;
    public final /* synthetic */ sa6 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public na6(sa6 sa6Var, Path path, float f) {
        super(sa6Var, f, 0.0f);
        this.p = sa6Var;
        this.o = path;
    }

    @Override // defpackage.oa6, defpackage.pb6
    public final void M(String str) {
        sa6 sa6Var = this.p;
        if (sa6Var.T0()) {
            qa6 qa6Var = (qa6) sa6Var.A;
            if (qa6Var.b) {
                ((Canvas) sa6Var.y).drawTextOnPath(str, this.o, this.l, this.m, qa6Var.d);
            }
            qa6 qa6Var2 = (qa6) sa6Var.A;
            if (qa6Var2.c) {
                ((Canvas) sa6Var.y).drawTextOnPath(str, this.o, this.l, this.m, qa6Var2.e);
            }
        }
        this.l = ((qa6) sa6Var.A).d.measureText(str) + this.l;
    }
}
