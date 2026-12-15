package defpackage;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class u extends ko8 {
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u(int i, Class cls) {
        super(1, cls);
        this.z = i;
    }

    public l0 G0(n0 n0Var) {
        switch (this.z) {
            case 0:
                return n0Var.t();
            case 1:
            case 2:
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
            default:
                return super.G0(n0Var);
            case 4:
                return n0Var.u();
            case 5:
                return n0Var;
            case 6:
                return n0Var.v();
        }
    }

    public l0 H0(t01 t01Var) {
        switch (this.z) {
            case 0:
                return v.o(((i0) t01Var).x);
            case 1:
                return new p01(((i0) t01Var).x);
            case 2:
                return new e0(((i0) t01Var).x);
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                return h0.r(((i0) t01Var).x, false);
            case 4:
                return t01Var;
            default:
                return super.H0(t01Var);
        }
    }
}
