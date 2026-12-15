package defpackage;

import android.os.Bundle;
import java.util.Objects;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class oe8 extends cf8 {
    public final /* synthetic */ int B;
    public final /* synthetic */ Bundle C;
    public final /* synthetic */ hf8 D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oe8(hf8 hf8Var, Bundle bundle, int i) {
        super(hf8Var, true);
        this.B = i;
        switch (i) {
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                this.C = bundle;
                Objects.requireNonNull(hf8Var);
                this.D = hf8Var;
                super(hf8Var, true);
                break;
            case 2:
                this.C = bundle;
                Objects.requireNonNull(hf8Var);
                this.D = hf8Var;
                super(hf8Var, true);
                break;
            default:
                this.C = bundle;
                this.D = hf8Var;
                break;
        }
    }

    public final void a() {
        switch (this.B) {
            case 0:
                sd8 sd8Var = this.D.e;
                lq7.l(sd8Var);
                sd8Var.setConditionalUserProperty(this.C, ((cf8) this).x);
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                sd8 sd8Var2 = this.D.e;
                lq7.l(sd8Var2);
                sd8Var2.setConsentThirdParty(this.C, ((cf8) this).x);
                break;
            default:
                sd8 sd8Var3 = this.D.e;
                lq7.l(sd8Var3);
                sd8Var3.setDefaultEventParameters(this.C);
                break;
        }
    }
}
