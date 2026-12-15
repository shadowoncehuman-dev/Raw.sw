package defpackage;

import kotlin.Unit;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class ow4 implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ tw4 y;

    public /* synthetic */ ow4(tw4 tw4Var, int i) {
        this.x = i;
        this.y = tw4Var;
    }

    public final Object invoke() {
        int i = this.x;
        tw4 tw4Var = this.y;
        switch (i) {
            case 0:
                tw4Var.d();
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                tw4Var.c();
                break;
            default:
                tw4Var.d();
                break;
        }
        return Unit.INSTANCE;
    }
}
