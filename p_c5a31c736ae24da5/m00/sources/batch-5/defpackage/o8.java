package defpackage;

import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o8 extends ad1 {
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o8(ax axVar, int i) {
        super(axVar);
        this.c = i;
    }

    public final void f(int i, Object obj) {
        int i2 = this.c;
        s71 s71VarQ = null;
        ax axVar = ((ad1) this).b;
        switch (i2) {
            case 0:
                or1 or1Var = (or1) obj;
                if (or1Var == null) {
                    axVar.e(i, null);
                    return;
                }
                if (!or1.G(or1Var)) {
                    or1Var.Z();
                }
                axVar.e(i, or1Var);
                return;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                s71 s71Var = (s71) obj;
                if ((i & 1) == 1) {
                    axVar.e(i, s71Var);
                    return;
                }
                return;
            case 2:
                or1 or1Var2 = (or1) obj;
                try {
                    if (or1.K(or1Var2) && or1Var2 != null) {
                        s71VarQ = s71.q(or1Var2.x);
                    }
                    axVar.e(i, s71VarQ);
                    return;
                } finally {
                    s71.w(s71VarQ);
                }
            default:
                if ((i & 1) == 1) {
                    axVar.e(i, null);
                    return;
                }
                return;
        }
    }
}
