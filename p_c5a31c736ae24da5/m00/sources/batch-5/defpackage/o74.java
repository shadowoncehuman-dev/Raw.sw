package defpackage;

import android.os.Bundle;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class o74 implements w74 {
    public final /* synthetic */ int x;
    public final /* synthetic */ x74 y;

    public /* synthetic */ o74(x74 x74Var, sl5 sl5Var) {
        this.x = 1;
        this.y = x74Var;
    }

    public final void c(r64 r64Var) {
        int i = this.x;
        x74 x74Var = this.y;
        switch (i) {
            case 0:
                x74Var.g.n(r64Var);
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                l74 l74Var = x74Var.g;
                if (l74Var.t.V0() != null) {
                    wo4 wo4Var = l74Var.e;
                    l74Var.s(r64Var);
                    wo4Var.getClass();
                    vv.w(new vk6(-6));
                    break;
                }
                break;
            case 2:
                x74Var.g.t.Q();
                break;
            case 3:
                x74Var.g.t.x();
                break;
            case 4:
                x74Var.g.t.N0();
                break;
            case 5:
                x74Var.g.g(r64Var, true);
                break;
            case 6:
                x74Var.g.t.b();
                break;
            case 7:
                x74Var.g.t.stop();
                break;
            case 8:
                l74 l74Var2 = x74Var.g;
                p75 p75Var = l74Var2.t;
                if (!sq7.Y(p75Var, l74Var2.p)) {
                    if (p75Var != null && p75Var.m0(1)) {
                        p75Var.pause();
                        break;
                    }
                } else {
                    sq7.G(p75Var);
                    break;
                }
                break;
            case 9:
                x74Var.g.t.L0();
                break;
            case 10:
                x74Var.g.t.K0();
                break;
            case 11:
                x74Var.g.t.a0();
                break;
            default:
                p75 p75Var2 = x74Var.g.t;
                String str = sq7.a;
                if (p75Var2 != null && p75Var2.m0(1)) {
                    p75Var2.pause();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ o74(x74 x74Var, int i) {
        this.x = i;
        this.y = x74Var;
    }

    public /* synthetic */ o74(x74 x74Var, jk6 jk6Var, Bundle bundle) {
        this.x = 0;
        this.y = x74Var;
    }
}
