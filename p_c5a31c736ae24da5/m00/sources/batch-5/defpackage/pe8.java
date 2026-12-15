package defpackage;

import android.os.Bundle;
import java.util.Objects;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pe8 extends cf8 {
    public final /* synthetic */ int B;
    public final /* synthetic */ String C;
    public final /* synthetic */ String D;
    public final /* synthetic */ hf8 E;
    public final /* synthetic */ Object F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pe8(hf8 hf8Var, me8 me8Var, String str, String str2) {
        super(hf8Var, true);
        this.B = 2;
        this.F = me8Var;
        this.C = str;
        this.D = str2;
        Objects.requireNonNull(hf8Var);
        this.E = hf8Var;
    }

    public final void a() {
        switch (this.B) {
            case 0:
                sd8 sd8Var = this.E.e;
                lq7.l(sd8Var);
                sd8Var.clearConditionalUserProperty(this.C, this.D, (Bundle) this.F);
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                sd8 sd8Var2 = this.E.e;
                lq7.l(sd8Var2);
                sd8Var2.getConditionalUserProperties(this.C, this.D, (pd8) this.F);
                break;
            default:
                sd8 sd8Var3 = this.E.e;
                lq7.l(sd8Var3);
                sd8Var3.setCurrentScreenByScionActivityInfo((me8) this.F, this.C, this.D, ((cf8) this).x);
                break;
        }
    }

    public void b() {
        switch (this.B) {
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                ((pd8) this.F).w(null);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pe8(hf8 hf8Var, String str, String str2, Object obj, int i) {
        super(hf8Var, true);
        this.B = i;
        this.C = str;
        this.D = str2;
        this.F = obj;
        this.E = hf8Var;
    }
}
