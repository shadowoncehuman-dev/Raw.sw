package defpackage;

import java.util.ArrayList;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class qy1 implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ wy1 y;

    public /* synthetic */ qy1(wy1 wy1Var, int i) {
        this.x = i;
        this.y = wy1Var;
    }

    public final Object invoke() {
        int i = this.x;
        wy1 wy1Var = this.y;
        switch (i) {
            case 0:
                xv4 xv4VarA = zv4.b(wy1Var.a()).a();
                ha0 ha0Var = new ha0(wy1Var.a());
                ArrayList arrayList = xv4VarA.c;
                arrayList.add(ha0Var);
                arrayList.add(wo0.d);
                return new yv4(xv4VarA);
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                wy1Var.a();
                return new ze2();
            case 2:
                du0 du0Var = ((yv4) wy1Var.a.getValue()).G;
                du0Var.getClass();
                return (eu0) du0Var;
            default:
                return zj4.c(wy1Var.getAppContext().g.x.plus(new jv0("expo.modules.fetch.CoroutineScope")));
        }
    }
}
