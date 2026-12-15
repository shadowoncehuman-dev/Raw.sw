package defpackage;

import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class ti1 implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ wi1 y;

    public /* synthetic */ ti1(wi1 wi1Var, int i) {
        this.x = i;
        this.y = wi1Var;
    }

    public final Object invoke() {
        int i = this.x;
        wi1 wi1Var = this.y;
        switch (i) {
            case 0:
                return new vi1(wi1Var);
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                return wi1Var.a.u(wi1Var.e);
            default:
                return wi1Var.a.u(wi1Var.f);
        }
    }
}
