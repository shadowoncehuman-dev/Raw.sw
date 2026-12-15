package defpackage;

import java.util.Objects;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qe8 extends cf8 {
    public final /* synthetic */ int B;
    public final /* synthetic */ String C;
    public final /* synthetic */ hf8 D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qe8(hf8 hf8Var, String str) {
        super(hf8Var, true);
        this.B = 0;
        this.C = str;
        Objects.requireNonNull(hf8Var);
        this.D = hf8Var;
    }

    public final void a() {
        switch (this.B) {
            case 0:
                sd8 sd8Var = this.D.e;
                lq7.l(sd8Var);
                sd8Var.setUserId(this.C, ((cf8) this).x);
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                sd8 sd8Var2 = this.D.e;
                lq7.l(sd8Var2);
                sd8Var2.beginAdUnitExposure(this.C, ((cf8) this).y);
                break;
            default:
                sd8 sd8Var3 = this.D.e;
                lq7.l(sd8Var3);
                sd8Var3.endAdUnitExposure(this.C, ((cf8) this).y);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qe8(hf8 hf8Var, String str, int i) {
        super(hf8Var, true);
        this.B = i;
        this.C = str;
        this.D = hf8Var;
    }
}
