package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kr1 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ xc0 y;

    public /* synthetic */ kr1(xc0 xc0Var, int i) {
        this.x = i;
        this.y = xc0Var;
    }

    public final Object invoke(Object obj) {
        int i = this.x;
        xc0 xc0Var = this.y;
        switch (i) {
            case 0:
                xx2 xx2Var = (xx2) obj;
                xx2Var.getClass();
                xc0Var.resumeWith(xx2Var);
                return Unit.INSTANCE;
            case 1:
                dy2 dy2Var = (dy2) obj;
                dy2Var.getClass();
                xc0Var.resumeWith(dy2Var);
                return Unit.INSTANCE;
            default:
                Unit unit = Unit.INSTANCE;
                xc0Var.resumeWith(unit);
                return unit;
        }
    }
}
