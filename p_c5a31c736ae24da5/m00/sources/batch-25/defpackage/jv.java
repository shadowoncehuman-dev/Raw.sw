package defpackage;

import java.io.IOException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class jv implements y, w33 {
    public final /* synthetic */ int x;
    public qi2 y;

    public jv(qi2 qi2Var) {
        this.x = 2;
        this.y = qi2Var;
    }

    public static m01 e(qi2 qi2Var) throws b0 {
        try {
            w01 w01Var = new w01(qi2Var.U(), 1);
            w01Var.z = -1;
            return new m01(w01Var);
        } catch (IllegalArgumentException e) {
            throw new b0(e, e.getMessage());
        }
    }

    public final l0 b() {
        switch (this.x) {
            case 0:
                try {
                    return new iv(this.y.U());
                } catch (IOException e) {
                    a66.m(e.getMessage());
                    return null;
                }
            case 1:
                try {
                    return new kv(this.y.U());
                } catch (IOException e2) {
                    throw new k0(e2.getMessage(), e2);
                }
            case 2:
                try {
                    return e(this.y);
                } catch (IOException e3) {
                    throw new k0("unable to get DER object", e3);
                } catch (IllegalArgumentException e4) {
                    throw new k0("unable to get DER object", e4);
                }
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                try {
                    return f();
                } catch (IOException e5) {
                    a66.m(e5.getMessage());
                    return null;
                }
            default:
                try {
                    return f();
                } catch (IOException e6) {
                    throw new k0(e6.getMessage(), e6);
                }
        }
    }

    public final l0 f() {
        switch (this.x) {
            case 0:
                return new iv(this.y.U());
            case 1:
                return new kv(this.y.U());
            case 2:
                return e(this.y);
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                return g11.a(this.y.U());
            default:
                return g11.b(this.y.U());
        }
    }

    public /* synthetic */ jv(int i) {
        this.x = i;
    }
}
